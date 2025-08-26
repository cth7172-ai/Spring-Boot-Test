package com.example.SpringBootMd290.repository;

import com.example.SpringBootMd290.dto.DetailItem;
import com.example.SpringBootMd290.dto.RevisionListItem;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.ArrayList; // <-- 이 부분이 필요합니다.

@Repository
public class Md290Repository {

    private final JdbcTemplate jdbcTemplate;

    public Md290Repository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 1) 좌측 리스트: TB_MD290_REV에서 yyyymm = ? 
    public List<RevisionListItem> findRevisionsByYyyymm(String yyyymm) {
        String sql = """
            SELECT TO_CHAR(rev_date,'YYYY-MM-DD') AS rev_date,
                   rev,
                   yyyymm
              FROM tb_md290_rev
             WHERE yyyymm = ?
             ORDER BY rev_date DESC, rev DESC
        """;
        return jdbcTemplate.query(
                sql,
                (rs, i) -> new RevisionListItem(
                        rs.getString("rev_date"),
                        rs.getInt("rev"),
                        rs.getString("yyyymm")
                ),
                yyyymm
        );
    }

    // 2) 우측 리스트: TB_MD290 상세
    public List<DetailItem> findDetails(String revDate, int rev, String yyyymm , String pumgyu , String spec) {
        String baseSql = """
	            SELECT jakbun,
	                   pumgyu,
	                   spec,
	                   TO_CHAR(end_date,'YYYY-MM-DD')   AS end_date,
	                   sulno,
	                   su_qty,
	                   gong,
	                   gong_seq,
	                   mchn,
	                   TO_CHAR(input_date,'YYYY-MM-DD') AS input_date,
	                   TO_CHAR(comp_date,'YYYY-MM-DD')  AS comp_date
	              FROM tb_md290
	             WHERE rev_date = TO_DATE(?, 'YYYY-MM-DD')
	               AND rev      = ?
	               AND yyyymm   = ?
	        """;


        // 동적 쿼리를 만들기 위한 준비
        StringBuilder sqlBuilder = new StringBuilder(baseSql);
        List<Object> params = new ArrayList<>();
        params.add(revDate);
        params.add(rev);
        params.add(yyyymm);

        // pumgyu 필터 값이 있으면, WHERE 조건에 추가
        if (pumgyu != null && !pumgyu.trim().isEmpty()) {
            sqlBuilder.append(" AND pumgyu LIKE ? ");
            params.add("%" + pumgyu + "%"); // 부분 일치 검색
        }

        // spec 필터 값이 있으면, WHERE 조건에 추가
        if (spec != null && !spec.trim().isEmpty()) {
            sqlBuilder.append(" AND spec LIKE ? ");
            params.add("%" + spec + "%"); // 부분 일치 검색
        }

        // 최종 정렬 조건 추가
        sqlBuilder.append(" ORDER BY jakbun ");

        String finalSql = sqlBuilder.toString();
        
        
        return jdbcTemplate.query(
                finalSql,
                (rs, i) -> new DetailItem(
                        rs.getString("jakbun"),
                        rs.getString("pumgyu"),
                        rs.getString("spec"),
                        rs.getString("end_date"),
                        rs.getString("sulno"),
                        rs.getBigDecimal("su_qty"),
                        rs.getString("gong"),
                        rs.getString("gong_seq"),
                        rs.getString("mchn"),
                        rs.getString("input_date"),
                        rs.getString("comp_date")
                ),
                // revDate, rev, yyyymm
                params.toArray()
        );
    }
}

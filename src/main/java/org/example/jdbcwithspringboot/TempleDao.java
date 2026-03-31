package org.example.jdbcwithspringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TempleDao {
    @Autowired
    private JdbcTemplate jdbcTemplate;

//    public int insert (Temple t)
//    {
//        String sql = "INSERT INTO TEMPLE (TID, TNAME) VALUES (?, ?)";
//        return jdbcTemplate.update(sql,t.getTid(),t.getTname());
//    }


//    public int update(Temple t,int id) {
//        String sql = "update temple set tname=? where tid=?";
//        return jdbcTemplate.update(sql,t.getTname(),id);
//
//    }

//    public int updatemethod(int i) {
//        String sql = "delete from temple  where tid=?";
//        return jdbcTemplate.update(sql,i);
//    }

    public List<Temple> getAll() {
        String sql="select * from Temple";
        return jdbcTemplate.query(sql,rowMapper);
    }
    private RowMapper<Temple> rowMapper=(rs, rowNum) -> {
        Temple t=new Temple();
        t.setTid(rs.getInt(1));
        t.setTname(rs.getString(2));
        return  t;
    };
}

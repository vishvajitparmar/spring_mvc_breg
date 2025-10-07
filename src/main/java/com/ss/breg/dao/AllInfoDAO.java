package com.ss.breg.dao;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import com.ss.breg.model.AllInfo;
import com.ss.breg.exception.ApplicationException;

@Repository
public class AllInfoDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean save(AllInfo aInfo) throws ApplicationException {
        String sql = "INSERT INTO register(fname, mname, lname, gender, address, city, state, country, phone, bname, accnum, ssn) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            int rows = jdbcTemplate.update(sql,
                    aInfo.getFname(),
                    aInfo.getMname(),
                    aInfo.getLname(),
                    aInfo.getGender(),
                    aInfo.getAddress(),
                    aInfo.getCity(),
                    aInfo.getState(),
                    aInfo.getCountry(),
                    aInfo.getPhone(),
                    aInfo.getBname(),
                    aInfo.getAccnum(),
                    aInfo.getSsn()
            );

            return rows > 0;
        } catch (Exception e) {
            throw new ApplicationException("Error saving data", e);
        }
    }
}

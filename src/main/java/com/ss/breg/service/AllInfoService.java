package com.ss.breg.service;

import com.ss.breg.dao.AllInfoDAO;
import com.ss.breg.exception.ApplicationException;
import com.ss.breg.model.AllInfo;
import com.ss.breg.validation.InputValidator;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class AllInfoService {
    @Autowired
    private AllInfoDAO dao;

     
    public boolean registerUser(AllInfo info) throws ApplicationException {
        if (InputValidator.hasEmpty(
                info.getFname(),
                info.getMname(),
                info.getLname(),
                info.getGender(),
                info.getAddress(),
                info.getCity(),
                info.getState(),
                info.getCountry(),
                info.getPhone(),
                info.getBname(),
                info.getAccnum(),
                info.getSsn()
        )) {
            throw new ApplicationException("All fields are required!");
        }

        try {
            return dao.save(info);
        } catch (Exception e) {
            throw new ApplicationException("Failed to register user", e);
        }
    }

}

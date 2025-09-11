package com.eazybytes.loans.service;

import com.eazybytes.loans.dto.LoansDto;

public interface ILoansService {

    void createLoan(String mobileNumber);

    LoansDto fetchLoans(String mobileNumber);

    boolean updateLoans(LoansDto loansDto);

    boolean deleteLoans(String mobileNumber);
}

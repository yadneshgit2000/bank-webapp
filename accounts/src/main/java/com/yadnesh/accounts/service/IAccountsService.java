package com.yadnesh.accounts.service;

import com.yadnesh.accounts.dto.CustomerDto;
import com.yadnesh.accounts.dto.ProfileDto;

public interface IAccountsService {

    void createAccount(CustomerDto customerDto);

    ProfileDto fetchCustomerProfile(String mobileNumber);

    boolean updateAccount(CustomerDto customerDto);

}

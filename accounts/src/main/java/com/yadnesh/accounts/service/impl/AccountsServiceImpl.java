package com.yadnesh.accounts.service.impl;

import com.yadnesh.accounts.constants.AccountConstants;
import com.yadnesh.accounts.dto.AccountsDto;
import com.yadnesh.accounts.dto.CustomerDto;
import com.yadnesh.accounts.dto.ProfileDto;
import com.yadnesh.accounts.entity.Accounts;
import com.yadnesh.accounts.entity.Customer;
import com.yadnesh.accounts.exception.CustomerAlreadyExistsException;
import com.yadnesh.accounts.exception.ResourceNotFoundException;
import com.yadnesh.accounts.mapper.AccountsMapper;
import com.yadnesh.accounts.mapper.CustomerMapper;
import com.yadnesh.accounts.repository.AccountsRepository;
import com.yadnesh.accounts.repository.CustomerRepository;
import com.yadnesh.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent()) {
            throw new CustomerAlreadyExistsException("Customer Already exists with mobile number: " +
                    customerDto.getMobileNumber());
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Unknown");
        Customer savedCustomer = customerRepository.save(customer);
        accountsRepository.save(createNewAccount(savedCustomer));
    }

    private Accounts createNewAccount(Customer customer) {
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountConstants.SAVINGS);
        newAccount.setBranchAddress(AccountConstants.ADDRESS);
        newAccount.setCreatedAt(LocalDateTime.now());
        newAccount.setCreatedBy("Unknown");
        return newAccount;
    }

    @Override
    public ProfileDto fetchCustomerProfile(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId",
                        String.valueOf(customer.getCustomerId()))
        );
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        AccountsDto accountsDto = AccountsMapper.mapToAccountsDto(accounts, new AccountsDto());
        ProfileDto profileDto = new ProfileDto();
        profileDto.setAccountsDto(accountsDto);
        profileDto.setCustomerDto(customerDto);

        return profileDto;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
//        boolean isUpdated = false;
//        AccountsDto accountsDto = customerDto.get
        return true; // clear
    }
}

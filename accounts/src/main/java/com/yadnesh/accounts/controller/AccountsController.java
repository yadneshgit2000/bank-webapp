package com.yadnesh.accounts.controller;

import com.yadnesh.accounts.constants.AccountConstants;
import com.yadnesh.accounts.dto.CustomerDto;
import com.yadnesh.accounts.dto.ProfileDto;
import com.yadnesh.accounts.dto.ResponseDto;
import com.yadnesh.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//@RestController
//@RequestMapping(path="/api", produces = { MediaType.APPLICATION_JSON_VALUE })
//@AllArgsConstructor

@RestController
public class AccountsController {

    private IAccountsService iAccountsService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@RequestBody CustomerDto customerDto) {
        iAccountsService.createAccount(customerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(AccountConstants.STATUS_201,
                AccountConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<ProfileDto> fetchAccountDetails(@RequestParam String mobileNumber) {
        ProfileDto profileDto = iAccountsService.fetchCustomerProfile(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(profileDto);
    }

}

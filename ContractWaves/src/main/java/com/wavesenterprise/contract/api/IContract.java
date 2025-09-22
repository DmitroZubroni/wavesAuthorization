package com.wavesenterprise.contract.api;

import com.wavesenterprise.contract.domain.User;
import com.wavesenterprise.sdk.contract.api.annotation.*;

public interface IContract {

    @ContractInit
    void init();

    @ContractAction
    void addUser(@InvokeParam(name = "addUser") User user);

    class Keys {
        public static final String USER_MAPPING_PREFIX = "USERS";
        public static final String CONTRACT_Creator = "CONTRACT_Creator";
    }
}

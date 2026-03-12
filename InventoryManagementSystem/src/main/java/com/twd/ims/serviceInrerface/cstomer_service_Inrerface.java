package com.twd.ims.serviceInrerface;

import com.twd.ims.bean.CustomerRegistrationBean;
import com.twd.ims.bean.serverResponse;

public interface cstomer_service_Inrerface {

	serverResponse CustomerRegistration(CustomerRegistrationBean cbean, serverResponse res);

}

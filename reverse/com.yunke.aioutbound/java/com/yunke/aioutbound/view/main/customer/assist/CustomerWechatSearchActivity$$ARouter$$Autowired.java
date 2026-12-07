package com.yunke.aioutbound.view.main.customer.assist;
public class CustomerWechatSearchActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public CustomerWechatSearchActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).getIntent().getExtras().getString("type", ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).mode);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).mode;
        }
        String v2_9;
        ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).mode = v2_4;
        if (((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).getIntent().getExtras() != null) {
            v2_9 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).getIntent().getExtras().getString("id", ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).customerId);
        } else {
            v2_9 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).customerId;
        }
        String v2_14;
        ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).customerId = v2_9;
        if (((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).getIntent().getExtras() != null) {
            v2_14 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).getIntent().getExtras().getString("phoneNumber", ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).phone);
        } else {
            v2_14 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).phone;
        }
        ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity) p3).phone = v2_14;
        return;
    }
}

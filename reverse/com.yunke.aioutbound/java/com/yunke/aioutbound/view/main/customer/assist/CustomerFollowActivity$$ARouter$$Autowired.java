package com.yunke.aioutbound.view.main.customer.assist;
public class CustomerFollowActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public CustomerFollowActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity) p3).getIntent().getExtras().getString("id", ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity) p3).customerId);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity) p3).customerId;
        }
        ((com.yunke.aioutbound.view.main.customer.assist.CustomerFollowActivity) p3).customerId = v2_4;
        return;
    }
}

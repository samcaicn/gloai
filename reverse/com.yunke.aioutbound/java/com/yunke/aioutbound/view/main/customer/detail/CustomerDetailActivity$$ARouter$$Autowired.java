package com.yunke.aioutbound.view.main.customer.detail;
public class CustomerDetailActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public CustomerDetailActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity) p3).getIntent().getExtras().getString("phoneNumber", ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity) p3).phoneNumber);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity) p3).phoneNumber;
        }
        ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity) p3).phoneNumber = v2_4;
        return;
    }
}

package com.yunke.aioutbound.view.main.customer;
public class CustomerListActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public CustomerListActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p4)
    {
        android.content.Intent v3_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).getIntent().getExtras() != null) {
            v3_4 = ((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).title);
        } else {
            v3_4 = ((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).title;
        }
        ((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).title = v3_4;
        ((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).seaId = ((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).getIntent().getLongExtra("seaId", ((com.yunke.aioutbound.view.main.customer.CustomerListActivity) p4).seaId);
        return;
    }
}

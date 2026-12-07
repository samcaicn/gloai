package com.yunke.aioutbound.view.main.customer.sea;
public class SeaActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public SeaActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.main.customer.sea.SeaActivity) p3).type = ((com.yunke.aioutbound.view.main.customer.sea.SeaActivity) p3).getIntent().getBooleanExtra("type", ((com.yunke.aioutbound.view.main.customer.sea.SeaActivity) p3).type);
        return;
    }
}

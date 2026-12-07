package com.yunke.aioutbound.view.setting;
public class SettingSmsActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public SettingSmsActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.setting.SettingSmsActivity) p3).callType = ((com.yunke.aioutbound.view.setting.SettingSmsActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.setting.SettingSmsActivity) p3).callType);
        return;
    }
}

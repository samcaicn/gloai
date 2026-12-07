package com.yunke.aioutbound.view.main.model;
public class ModelSettingActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public ModelSettingActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        int v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).mTitle);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).mTitle;
        }
        ((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).mTitle = v2_4;
        ((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).mCallType = ((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.main.model.ModelSettingActivity) p3).mCallType);
        return;
    }
}

package com.yunke.aioutbound.view.main.model;
public class ManagePersonalScriptActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public ManagePersonalScriptActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity) p3).mCallType = ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptActivity) p3).mCallType);
        return;
    }
}

package com.yunke.aioutbound.view.main.model.script;
public class LocalScriptActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public LocalScriptActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.main.model.script.LocalScriptActivity) p3).callType = ((com.yunke.aioutbound.view.main.model.script.LocalScriptActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.main.model.script.LocalScriptActivity) p3).callType);
        return;
    }
}

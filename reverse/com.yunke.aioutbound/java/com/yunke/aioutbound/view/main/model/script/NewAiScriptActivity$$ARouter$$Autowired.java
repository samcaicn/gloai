package com.yunke.aioutbound.view.main.model.script;
public class NewAiScriptActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public NewAiScriptActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity) p3).callType = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity) p3).callType);
        ((com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity) p3).scriptBean = ((com.yunke.module_api.bean.ScriptListApiBean) ((com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity) p3).getIntent().getSerializableExtra("script_bean"));
        return;
    }
}

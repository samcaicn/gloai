package com.yunke.aioutbound.view.main.model.script;
public class NewScriptDetailActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public NewScriptDetailActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p4)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity) p4).id = ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity) p4).getIntent().getLongExtra("id", ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity) p4).id);
        ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity) p4).hideCopy = ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity) p4).getIntent().getBooleanExtra("hideCopy", ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity) p4).hideCopy);
        return;
    }
}

package com.yunke.aioutbound.view.script;
public class ScriptDetailActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public ScriptDetailActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p4)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).groupBean = ((com.yunke.module_db.bean.ScriptGroupDbBean) ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).getIntent().getSerializableExtra("group_bean"));
        ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).id = ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).getIntent().getLongExtra("id", ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).id);
        ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).callType = ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).getIntent().getIntExtra("callType", ((com.yunke.aioutbound.view.script.ScriptDetailActivity) p4).callType);
        return;
    }
}

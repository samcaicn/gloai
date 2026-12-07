package com.yunke.aioutbound.view.script;
public class ScriptListActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public ScriptListActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.script.ScriptListActivity) p3).groupBean = ((com.yunke.module_db.bean.ScriptGroupDbBean) ((com.yunke.aioutbound.view.script.ScriptListActivity) p3).getIntent().getSerializableExtra("group_bean"));
        ((com.yunke.aioutbound.view.script.ScriptListActivity) p3).callType = ((com.yunke.aioutbound.view.script.ScriptListActivity) p3).getIntent().getIntExtra("callType", ((com.yunke.aioutbound.view.script.ScriptListActivity) p3).callType);
        return;
    }
}

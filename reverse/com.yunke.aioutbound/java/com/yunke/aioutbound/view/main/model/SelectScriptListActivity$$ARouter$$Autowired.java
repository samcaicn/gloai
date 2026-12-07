package com.yunke.aioutbound.view.main.model;
public class SelectScriptListActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public SelectScriptListActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.main.model.SelectScriptListActivity) p3).mCallType = ((com.yunke.aioutbound.view.main.model.SelectScriptListActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.main.model.SelectScriptListActivity) p3).mCallType);
        return;
    }
}

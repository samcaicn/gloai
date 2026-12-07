package com.yunke.aioutbound.view.timbre;
public class XiaoouTimbreActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public XiaoouTimbreActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity) p3).mCallType = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity) p3).mCallType);
        return;
    }
}

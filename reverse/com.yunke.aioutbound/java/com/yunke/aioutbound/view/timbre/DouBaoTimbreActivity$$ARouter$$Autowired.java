package com.yunke.aioutbound.view.timbre;
public class DouBaoTimbreActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public DouBaoTimbreActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_6;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).mCallType = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).mCallType);
        if (((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).getIntent().getExtras() != null) {
            v2_6 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).mTitle);
        } else {
            v2_6 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).mTitle;
        }
        ((com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity) p3).mTitle = v2_6;
        return;
    }
}

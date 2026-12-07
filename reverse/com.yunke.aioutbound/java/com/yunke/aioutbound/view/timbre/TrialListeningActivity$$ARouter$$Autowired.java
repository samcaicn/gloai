package com.yunke.aioutbound.view.timbre;
public class TrialListeningActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public TrialListeningActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        com.yunke.module_api.bean.TimbreBean v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.timbre.TrialListeningActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.timbre.TrialListeningActivity) p3).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.timbre.TrialListeningActivity) p3).mTitleType);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.timbre.TrialListeningActivity) p3).mTitleType;
        }
        ((com.yunke.aioutbound.view.timbre.TrialListeningActivity) p3).mTitleType = v2_4;
        ((com.yunke.aioutbound.view.timbre.TrialListeningActivity) p3).mTimbreBean = ((com.yunke.module_api.bean.TimbreBean) ((com.yunke.aioutbound.view.timbre.TrialListeningActivity) p3).getIntent().getSerializableExtra("timbreBean"));
        return;
    }
}

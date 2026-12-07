package com.yunke.aioutbound.view.main.intention;
public class IntentionActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public IntentionActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        int v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).pageTitle);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).pageTitle;
        }
        int v2_12;
        ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).pageTitle = v2_4;
        ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callStatusList = ((java.util.ArrayList) ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getSerializableExtra("callStatusList"));
        if (((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getExtras() != null) {
            v2_12 = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getExtras().getString("callDateStart", ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callDateStart);
        } else {
            v2_12 = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callDateStart;
        }
        int v2_17;
        ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callDateStart = v2_12;
        if (((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getExtras() != null) {
            v2_17 = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getExtras().getString("callDateEnd", ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callDateEnd);
        } else {
            v2_17 = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callDateEnd;
        }
        ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callDateEnd = v2_17;
        ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callSource = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getIntExtra("callSource", ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).callSource);
        ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).isAiAnswer = ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).getIntent().getIntExtra("isAiAnswer", ((com.yunke.aioutbound.view.main.intention.IntentionActivity) p3).isAiAnswer);
        return;
    }
}

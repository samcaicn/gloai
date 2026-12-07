package com.yunke.aioutbound.view.login.agreement;
public class AgreementWebActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public AgreementWebActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).getIntent().getExtras().getString("url", ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).url);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).url;
        }
        String v2_9;
        ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).url = v2_4;
        if (((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).getIntent().getExtras() != null) {
            v2_9 = ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).title);
        } else {
            v2_9 = ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).title;
        }
        ((com.yunke.aioutbound.view.login.agreement.AgreementWebActivity) p3).title = v2_9;
        return;
    }
}

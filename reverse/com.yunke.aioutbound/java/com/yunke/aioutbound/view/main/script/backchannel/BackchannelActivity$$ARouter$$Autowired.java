package com.yunke.aioutbound.view.main.script.backchannel;
public class BackchannelActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public BackchannelActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity) p3).callType = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity) p3).getIntent().getIntExtra("callType", ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity) p3).callType);
        return;
    }
}

package com.yunke.aioutbound.view.main.call;
public class CallDetailActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public CallDetailActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).getIntent().getExtras().getString("phoneNumber", ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).phone);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).phone;
        }
        String v2_9;
        ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).phone = v2_4;
        if (((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).getIntent().getExtras() != null) {
            v2_9 = ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).getIntent().getExtras().getString("taskId", ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).taskId);
        } else {
            v2_9 = ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).taskId;
        }
        ((com.yunke.aioutbound.view.main.call.CallDetailActivity) p3).taskId = v2_9;
        return;
    }
}

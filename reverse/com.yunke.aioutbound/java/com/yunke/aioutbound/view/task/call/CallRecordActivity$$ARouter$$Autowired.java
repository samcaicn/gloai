package com.yunke.aioutbound.view.task.call;
public class CallRecordActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public CallRecordActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p4)
    {
        String v3_5;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).id = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getLongExtra("id", ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).id);
        if (((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras() != null) {
            v3_5 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).title);
        } else {
            v3_5 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).title;
        }
        String v3_10;
        ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).title = v3_5;
        if (((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras() != null) {
            v3_10 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras().getString("taskId", ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).taskId);
        } else {
            v3_10 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).taskId;
        }
        String v3_15;
        ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).taskId = v3_10;
        if (((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras() != null) {
            v3_15 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras().getString("phoneNumber", ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).phone);
        } else {
            v3_15 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).phone;
        }
        String v3_20;
        ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).phone = v3_15;
        if (((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras() != null) {
            v3_20 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).getIntent().getExtras().getString("callActionId", ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).callActionId);
        } else {
            v3_20 = ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).callActionId;
        }
        ((com.yunke.aioutbound.view.task.call.CallRecordActivity) p4).callActionId = v3_20;
        return;
    }
}

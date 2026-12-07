package com.yunke.aioutbound.view.record.list;
public class RecordListActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public RecordListActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        int v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).getIntent().getExtras().getString("type", ((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).type);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).type;
        }
        ((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).type = v2_4;
        ((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).callType = ((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).getIntent().getIntExtra("callType", ((com.yunke.aioutbound.view.record.list.RecordListActivity) p3).callType);
        return;
    }
}

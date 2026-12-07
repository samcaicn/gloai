package com.yunke.aioutbound.view.task;
public class SearchListActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public SearchListActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        int v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.task.SearchListActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.task.SearchListActivity) p3).getIntent().getExtras().getString("taskId", ((com.yunke.aioutbound.view.task.SearchListActivity) p3).taskId);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.task.SearchListActivity) p3).taskId;
        }
        int v2_9;
        ((com.yunke.aioutbound.view.task.SearchListActivity) p3).taskId = v2_4;
        if (((com.yunke.aioutbound.view.task.SearchListActivity) p3).getIntent().getExtras() != null) {
            v2_9 = ((com.yunke.aioutbound.view.task.SearchListActivity) p3).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.task.SearchListActivity) p3).titleStr);
        } else {
            v2_9 = ((com.yunke.aioutbound.view.task.SearchListActivity) p3).titleStr;
        }
        ((com.yunke.aioutbound.view.task.SearchListActivity) p3).titleStr = v2_9;
        ((com.yunke.aioutbound.view.task.SearchListActivity) p3).taskStatus = ((com.yunke.aioutbound.view.task.SearchListActivity) p3).getIntent().getIntExtra("task_status", ((com.yunke.aioutbound.view.task.SearchListActivity) p3).taskStatus);
        return;
    }
}

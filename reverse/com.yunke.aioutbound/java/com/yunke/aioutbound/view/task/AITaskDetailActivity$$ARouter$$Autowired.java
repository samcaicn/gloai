package com.yunke.aioutbound.view.task;
public class AITaskDetailActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public AITaskDetailActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        boolean v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).titleStr);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).titleStr;
        }
        boolean v2_9;
        ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).titleStr = v2_4;
        if (((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).getIntent().getExtras() != null) {
            v2_9 = ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).getIntent().getExtras().getString("taskId", ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).taskId);
        } else {
            v2_9 = ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).taskId;
        }
        ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).taskId = v2_9;
        ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).isAutoExecuteTask = ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).getIntent().getBooleanExtra("is_auto_execute", ((com.yunke.aioutbound.view.task.AITaskDetailActivity) p3).isAutoExecuteTask);
        return;
    }
}

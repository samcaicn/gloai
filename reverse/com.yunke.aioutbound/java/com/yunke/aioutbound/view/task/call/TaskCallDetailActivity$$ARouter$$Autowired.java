package com.yunke.aioutbound.view.task.call;
public class TaskCallDetailActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public TaskCallDetailActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.task.call.TaskCallDetailActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.task.call.TaskCallDetailActivity) p3).getIntent().getExtras().getString("taskId", ((com.yunke.aioutbound.view.task.call.TaskCallDetailActivity) p3).taskId);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.task.call.TaskCallDetailActivity) p3).taskId;
        }
        ((com.yunke.aioutbound.view.task.call.TaskCallDetailActivity) p3).taskId = v2_4;
        return;
    }
}

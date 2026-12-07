package com.yunke.aioutbound.view.task.edit;
public class TaskEditActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public TaskEditActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.task.edit.TaskEditActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.task.edit.TaskEditActivity) p3).getIntent().getExtras().getString("id", ((com.yunke.aioutbound.view.task.edit.TaskEditActivity) p3).taskId);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.task.edit.TaskEditActivity) p3).taskId;
        }
        ((com.yunke.aioutbound.view.task.edit.TaskEditActivity) p3).taskId = v2_4;
        return;
    }
}

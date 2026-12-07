package com.yunke.aioutbound.view.main.task;
public class StatisticsReportActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public StatisticsReportActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.main.task.StatisticsReportActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.main.task.StatisticsReportActivity) p3).getIntent().getExtras().getString("taskId", ((com.yunke.aioutbound.view.main.task.StatisticsReportActivity) p3).taskId);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.main.task.StatisticsReportActivity) p3).taskId;
        }
        ((com.yunke.aioutbound.view.main.task.StatisticsReportActivity) p3).taskId = v2_4;
        return;
    }
}

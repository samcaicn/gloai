package com.yunke.aioutbound.view.task.create;
public class CreateTaskActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public CreateTaskActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p5)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).customerIds = ((java.util.ArrayList) ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getSerializableExtra("customerIds"));
        String v0_3 = this.serializationService;
        if (v0_3 == null) {
            android.util.Log.e("ARouter::", "You want automatic inject the field \'jingCluePhoneList\' in class \'CreateTaskActivity\' , then you should implement \'SerializationService\' to support object auto inject!");
        } else {
            ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).jingCluePhoneList = ((java.util.List) v0_3.parseObject(((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getStringExtra("jingCluePhoneList"), new up0().getType()));
        }
        String v0_7 = this.serializationService;
        if (v0_7 == null) {
            android.util.Log.e("ARouter::", "You want automatic inject the field \'jingClueCustomerList\' in class \'CreateTaskActivity\' , then you should implement \'SerializationService\' to support object auto inject!");
        } else {
            ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).jingClueCustomerList = ((java.util.List) v0_7.parseObject(((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getStringExtra("jingClueCustomerList"), new up0().getType()));
        }
        String v0_17;
        if (((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getExtras() != null) {
            v0_17 = ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getExtras().getString("name", ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).taskName);
        } else {
            v0_17 = ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).taskName;
        }
        String v0_22;
        ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).taskName = v0_17;
        if (((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getExtras() != null) {
            v0_22 = ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getExtras().getString("taskCustomerList", ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).taskCustomerListJson);
        } else {
            v0_22 = ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).taskCustomerListJson;
        }
        ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).taskCustomerListJson = v0_22;
        String v4_1 = this.serializationService;
        if (v4_1 == null) {
            android.util.Log.e("ARouter::", "You want automatic inject the field \'skbClueIdList\' in class \'CreateTaskActivity\' , then you should implement \'SerializationService\' to support object auto inject!");
            return;
        } else {
            ((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).skbClueIdList = ((java.util.List) v4_1.parseObject(((com.yunke.aioutbound.view.task.create.CreateTaskActivity) p5).getIntent().getStringExtra("skbClueIdList"), new up0().getType()));
            return;
        }
    }
}

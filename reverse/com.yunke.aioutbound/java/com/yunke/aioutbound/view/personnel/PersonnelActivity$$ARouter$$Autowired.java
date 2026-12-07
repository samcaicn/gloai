package com.yunke.aioutbound.view.personnel;
public class PersonnelActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public PersonnelActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).getIntent().getExtras().getString("id", ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).id);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).id;
        }
        String v2_9;
        ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).id = v2_4;
        if (((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).getIntent().getExtras() != null) {
            v2_9 = ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).getIntent().getExtras().getString("name", ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).name);
        } else {
            v2_9 = ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).name;
        }
        String v2_14;
        ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).name = v2_9;
        if (((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).getIntent().getExtras() != null) {
            v2_14 = ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).getIntent().getExtras().getString("type", ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).pickOnly);
        } else {
            v2_14 = ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).pickOnly;
        }
        ((com.yunke.aioutbound.view.personnel.PersonnelActivity) p3).pickOnly = v2_14;
        return;
    }
}

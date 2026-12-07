package com.yunke.aioutbound.view.prompt;
public class PromptWordActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public PromptWordActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p4)
    {
        int v3_5;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).id = ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).getIntent().getLongExtra("id", ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).id);
        if (((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).getIntent().getExtras() != null) {
            v3_5 = ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).getIntent().getExtras().getString("title", ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).title);
        } else {
            v3_5 = ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).title;
        }
        ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).title = v3_5;
        ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).callType = ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.prompt.PromptWordActivity) p4).callType);
        return;
    }
}

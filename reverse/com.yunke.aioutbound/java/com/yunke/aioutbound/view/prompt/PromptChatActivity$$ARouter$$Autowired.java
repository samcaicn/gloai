package com.yunke.aioutbound.view.prompt;
public class PromptChatActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public PromptChatActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p4)
    {
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        ((com.yunke.aioutbound.view.prompt.PromptChatActivity) p4).id = ((com.yunke.aioutbound.view.prompt.PromptChatActivity) p4).getIntent().getLongExtra("id", ((com.yunke.aioutbound.view.prompt.PromptChatActivity) p4).id);
        ((com.yunke.aioutbound.view.prompt.PromptChatActivity) p4).callType = ((com.yunke.aioutbound.view.prompt.PromptChatActivity) p4).getIntent().getIntExtra("type", ((com.yunke.aioutbound.view.prompt.PromptChatActivity) p4).callType);
        return;
    }
}

package com.yunke.aioutbound.view.timbre;
public class AudioClipActivity$$ARouter$$Autowired implements com.alibaba.android.arouter.facade.template.ISyringe {
    private com.alibaba.android.arouter.facade.service.SerializationService serializationService;

    public AudioClipActivity$$ARouter$$Autowired()
    {
        return;
    }

    public void inject(Object p3)
    {
        String v2_4;
        this.serializationService = ((com.alibaba.android.arouter.facade.service.SerializationService) com.alibaba.android.arouter.launcher.ARouter.getInstance().navigation(com.alibaba.android.arouter.facade.service.SerializationService));
        if (((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).getIntent().getExtras() != null) {
            v2_4 = ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).getIntent().getExtras().getString("audioFilePathLeft", ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).leftChannelPath);
        } else {
            v2_4 = ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).leftChannelPath;
        }
        String v2_9;
        ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).leftChannelPath = v2_4;
        if (((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).getIntent().getExtras() != null) {
            v2_9 = ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).getIntent().getExtras().getString("audioFilePathRight", ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).rightChannelPath);
        } else {
            v2_9 = ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).rightChannelPath;
        }
        ((com.yunke.aioutbound.view.timbre.AudioClipActivity) p3).rightChannelPath = v2_9;
        return;
    }
}

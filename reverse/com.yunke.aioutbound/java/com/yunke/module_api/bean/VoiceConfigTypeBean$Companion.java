package com.yunke.module_api.bean;
public final class VoiceConfigTypeBean$Companion {

    private VoiceConfigTypeBean$Companion()
    {
        return;
    }

    public synthetic VoiceConfigTypeBean$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.module_api.bean.VoiceConfigTypeBean empty()
    {
        return new com.yunke.module_api.bean.VoiceConfigTypeBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 512, 0);
    }

    public final com.yunke.module_api.bean.VoiceConfigTypeBean of(String p1, com.yunke.module_api.bean.VoiceConfigBean p2)
    {
        p2.getClass();
        com.yunke.module_api.bean.VoiceConfigTypeBean v0_1 = this.empty();
        v0_1.setByWorkModel(p1, p2);
        return v0_1;
    }
}

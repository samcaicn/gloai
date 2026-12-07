package com.yunke.module_api.bean;
public final class VoiceCloneTextBean implements java.io.Serializable {
    private final String voiceText;

    public VoiceCloneTextBean(String p1)
    {
        p1.getClass();
        this.voiceText = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.VoiceCloneTextBean copy$default(com.yunke.module_api.bean.VoiceCloneTextBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.voiceText;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.voiceText;
    }

    public final com.yunke.module_api.bean.VoiceCloneTextBean copy(String p1)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.VoiceCloneTextBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.VoiceCloneTextBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceText, ((com.yunke.module_api.bean.VoiceCloneTextBean) p4).voiceText)) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getVoiceText()
    {
        return this.voiceText;
    }

    public int hashCode()
    {
        return this.voiceText.hashCode();
    }

    public String toString()
    {
        return ee.i("VoiceCloneTextBean(voiceText=", this.voiceText, ")");
    }
}

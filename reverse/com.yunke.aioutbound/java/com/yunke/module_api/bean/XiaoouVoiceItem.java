package com.yunke.module_api.bean;
public final class XiaoouVoiceItem implements java.io.Serializable {
    private final String audioUrl;
    private final String createTime;
    private final boolean isSys;
    private final String provider;
    private final String targetModel;
    private final String voiceId;
    private final String voiceName;

    public XiaoouVoiceItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public XiaoouVoiceItem(String p1, String p2, String p3, String p4, String p5, boolean p6, String p7)
    {
        s12.A(p1, p2, p3, p4, p5);
        p7.getClass();
        this.voiceId = p1;
        this.voiceName = p2;
        this.provider = p3;
        this.targetModel = p4;
        this.createTime = p5;
        this.isSys = p6;
        this.audioUrl = p7;
        return;
    }

    public synthetic XiaoouVoiceItem(String p2, String p3, String p4, String p5, String p6, boolean p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = "";
        }
        if ((p9 & 2) != 0) {
            p3 = "";
        }
        if ((p9 & 4) != 0) {
            p4 = "";
        }
        if ((p9 & 8) != 0) {
            p5 = "";
        }
        if ((p9 & 16) != 0) {
            p6 = "";
        }
        if ((p9 & 32) != 0) {
            p7 = 1;
        }
        if ((p9 & 64) != 0) {
            p8 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.module_api.bean.XiaoouVoiceItem copy$default(com.yunke.module_api.bean.XiaoouVoiceItem p0, String p1, String p2, String p3, String p4, String p5, boolean p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.voiceId;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.voiceName;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.provider;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.targetModel;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.createTime;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.isSys;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.audioUrl;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.voiceId;
    }

    public final String component2()
    {
        return this.voiceName;
    }

    public final String component3()
    {
        return this.provider;
    }

    public final String component4()
    {
        return this.targetModel;
    }

    public final String component5()
    {
        return this.createTime;
    }

    public final boolean component6()
    {
        return this.isSys;
    }

    public final String component7()
    {
        return this.audioUrl;
    }

    public final com.yunke.module_api.bean.XiaoouVoiceItem copy(String p1, String p2, String p3, String p4, String p5, boolean p6, String p7)
    {
        s12.A(p1, p2, p3, p4, p5);
        p7.getClass();
        return new com.yunke.module_api.bean.XiaoouVoiceItem(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.XiaoouVoiceItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceId, ((com.yunke.module_api.bean.XiaoouVoiceItem) p5).voiceId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceName, ((com.yunke.module_api.bean.XiaoouVoiceItem) p5).voiceName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.provider, ((com.yunke.module_api.bean.XiaoouVoiceItem) p5).provider)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.targetModel, ((com.yunke.module_api.bean.XiaoouVoiceItem) p5).targetModel)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.XiaoouVoiceItem) p5).createTime)) {
                                    if (this.isSys == ((com.yunke.module_api.bean.XiaoouVoiceItem) p5).isSys) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioUrl, ((com.yunke.module_api.bean.XiaoouVoiceItem) p5).audioUrl)) {
                                            return 1;
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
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

    public final String getAudioUrl()
    {
        return this.audioUrl;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getProvider()
    {
        return this.provider;
    }

    public final String getTargetModel()
    {
        return this.targetModel;
    }

    public final String getVoiceId()
    {
        return this.voiceId;
    }

    public final String getVoiceName()
    {
        return this.voiceName;
    }

    public int hashCode()
    {
        return (this.audioUrl.hashCode() + qq0.c(ax3.b(ax3.b(ax3.b(ax3.b((this.voiceId.hashCode() * 31), 31, this.voiceName), 31, this.provider), 31, this.targetModel), 31, this.createTime), 31, this.isSys));
    }

    public final boolean isSys()
    {
        return this.isSys;
    }

    public String toString()
    {
        String v2_1 = this.provider;
        String v3 = this.targetModel;
        String v4 = this.createTime;
        boolean v5 = this.isSys;
        String v9_2 = this.audioUrl;
        StringBuilder v0_1 = qq0.m("XiaoouVoiceItem(voiceId=", this.voiceId, ", voiceName=", this.voiceName, ", provider=");
        qq0.x(v0_1, v2_1, ", targetModel=", v3, ", createTime=");
        qq0.y(v0_1, v4, ", isSys=", v5, ", audioUrl=");
        return ee.k(v0_1, v9_2, ")");
    }
}

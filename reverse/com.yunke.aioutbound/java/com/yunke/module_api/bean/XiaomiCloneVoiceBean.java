package com.yunke.module_api.bean;
public final class XiaomiCloneVoiceBean implements java.io.Serializable {
    private final String cloneVoiceId;
    private final String fileKey;
    private final int id;
    private final String model;
    private final String voice;
    private final String voiceName;

    public XiaomiCloneVoiceBean()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public XiaomiCloneVoiceBean(int p1, String p2, String p3, String p4, String p5, String p6)
    {
        s12.A(p2, p3, p4, p5, p6);
        this.id = p1;
        this.cloneVoiceId = p2;
        this.voice = p3;
        this.fileKey = p4;
        this.voiceName = p5;
        this.model = p6;
        return;
    }

    public synthetic XiaomiCloneVoiceBean(int p2, String p3, String p4, String p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = "";
        }
        com.yunke.module_api.bean.XiaomiCloneVoiceBean v3_1;
        int v6_1;
        int v4_1;
        String v8_2;
        String v9_3;
        com.yunke.module_api.bean.XiaomiCloneVoiceBean v5_1;
        String v7_1;
        if ((p8 & 32) == 0) {
            v9_3 = p7;
            v8_2 = p6;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        } else {
            v9_3 = "";
            v7_1 = p5;
            v8_2 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        }
        v3_1(v4_1, v5_1, v6_1, v7_1, v8_2, v9_3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.XiaomiCloneVoiceBean copy$default(com.yunke.module_api.bean.XiaomiCloneVoiceBean p0, int p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.cloneVoiceId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.voice;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.fileKey;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.voiceName;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.model;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.cloneVoiceId;
    }

    public final String component3()
    {
        return this.voice;
    }

    public final String component4()
    {
        return this.fileKey;
    }

    public final String component5()
    {
        return this.voiceName;
    }

    public final String component6()
    {
        return this.model;
    }

    public final com.yunke.module_api.bean.XiaomiCloneVoiceBean copy(int p1, String p2, String p3, String p4, String p5, String p6)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        return new com.yunke.module_api.bean.XiaomiCloneVoiceBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.XiaomiCloneVoiceBean)) {
                if (this.id == ((com.yunke.module_api.bean.XiaomiCloneVoiceBean) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cloneVoiceId, ((com.yunke.module_api.bean.XiaomiCloneVoiceBean) p5).cloneVoiceId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voice, ((com.yunke.module_api.bean.XiaomiCloneVoiceBean) p5).voice)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileKey, ((com.yunke.module_api.bean.XiaomiCloneVoiceBean) p5).fileKey)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceName, ((com.yunke.module_api.bean.XiaomiCloneVoiceBean) p5).voiceName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.module_api.bean.XiaomiCloneVoiceBean) p5).model)) {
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
            return 1;
        }
    }

    public final String getCloneVoiceId()
    {
        return this.cloneVoiceId;
    }

    public final String getFileKey()
    {
        return this.fileKey;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final String getVoice()
    {
        return this.voice;
    }

    public final String getVoiceName()
    {
        return this.voiceName;
    }

    public int hashCode()
    {
        return (this.model.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b((Integer.hashCode(this.id) * 31), 31, this.cloneVoiceId), 31, this.voice), 31, this.fileKey), 31, this.voiceName));
    }

    public String toString()
    {
        String v2_1 = this.voice;
        String v3 = this.fileKey;
        String v4 = this.voiceName;
        String v8_2 = this.model;
        StringBuilder v0_1 = ax3.t("XiaomiCloneVoiceBean(id=", this.id, ", cloneVoiceId=", this.cloneVoiceId, ", voice=");
        qq0.x(v0_1, v2_1, ", fileKey=", v3, ", voiceName=");
        return s12.l(v0_1, v4, ", model=", v8_2, ")");
    }
}

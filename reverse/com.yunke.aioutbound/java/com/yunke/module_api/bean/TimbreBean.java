package com.yunke.module_api.bean;
public final class TimbreBean implements java.io.Serializable {
    private Integer availableTrainingTimes;
    private int callType;
    private int endTime;
    private boolean isAudioAvailable;
    private boolean isPlaying;
    private boolean isSelected;
    private boolean isSys;
    private String name;
    private boolean pendingClone;
    private String remark;
    private final String resourceId;
    private int startTime;
    private final String type;
    private String url;
    private String voiceId;
    private final Integer voiceType;

    public TimbreBean(String p1, String p2, String p3, String p4, String p5, String p6, Integer p7)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        this.voiceId = p1;
        this.name = p2;
        this.type = p3;
        this.remark = p4;
        this.resourceId = p5;
        this.url = p6;
        this.voiceType = p7;
        this.isSys = 1;
        this.isAudioAvailable = 1;
        this.callType = com.yunke.module_api.bean.CallTypeEnum.COMMON.getType();
        return;
    }

    public synthetic TimbreBean(String p10, String p11, String p12, String p13, String p14, String p15, Integer p16, int p17, kotlin.jvm.internal.DefaultConstructorMarker p18)
    {
        Integer v8;
        if ((p17 & 64) == 0) {
            v8 = p16;
        } else {
            v8 = 0;
        }
        this(p10, p11, p12, p13, p14, p15, v8);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TimbreBean copy$default(com.yunke.module_api.bean.TimbreBean p0, String p1, String p2, String p3, String p4, String p5, String p6, Integer p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.voiceId;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.remark;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.resourceId;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.url;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.voiceType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.voiceId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.type;
    }

    public final String component4()
    {
        return this.remark;
    }

    public final String component5()
    {
        return this.resourceId;
    }

    public final String component6()
    {
        return this.url;
    }

    public final Integer component7()
    {
        return this.voiceType;
    }

    public final com.yunke.module_api.bean.TimbreBean copy(String p1, String p2, String p3, String p4, String p5, String p6, Integer p7)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        return new com.yunke.module_api.bean.TimbreBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TimbreBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceId, ((com.yunke.module_api.bean.TimbreBean) p5).voiceId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.TimbreBean) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.TimbreBean) p5).type)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_api.bean.TimbreBean) p5).remark)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.resourceId, ((com.yunke.module_api.bean.TimbreBean) p5).resourceId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.module_api.bean.TimbreBean) p5).url)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceType, ((com.yunke.module_api.bean.TimbreBean) p5).voiceType)) {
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

    public final Integer getAvailableTrainingTimes()
    {
        return this.availableTrainingTimes;
    }

    public final int getCallType()
    {
        return this.callType;
    }

    public final int getEndTime()
    {
        return this.endTime;
    }

    public final String getName()
    {
        return this.name;
    }

    public final boolean getPendingClone()
    {
        return this.pendingClone;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getResourceId()
    {
        return this.resourceId;
    }

    public final int getStartTime()
    {
        return this.startTime;
    }

    public final String getType()
    {
        return this.type;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final String getVoiceId()
    {
        return this.voiceId;
    }

    public final Integer getVoiceType()
    {
        return this.voiceType;
    }

    public int hashCode()
    {
        int v3_2;
        int v0_4 = ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.voiceId.hashCode() * 31), 31, this.name), 31, this.type), 31, this.remark), 31, this.resourceId), 31, this.url);
        int v3_1 = this.voiceType;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_4 + v3_2);
    }

    public final boolean isAudioAvailable()
    {
        return this.isAudioAvailable;
    }

    public final boolean isPlaying()
    {
        return this.isPlaying;
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final boolean isSys()
    {
        return this.isSys;
    }

    public final void setAudioAvailable(boolean p1)
    {
        this.isAudioAvailable = p1;
        return;
    }

    public final void setAvailableTrainingTimes(Integer p1)
    {
        this.availableTrainingTimes = p1;
        return;
    }

    public final void setCallType(int p1)
    {
        this.callType = p1;
        return;
    }

    public final void setEndTime(int p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setName(String p1)
    {
        p1.getClass();
        this.name = p1;
        return;
    }

    public final void setPendingClone(boolean p1)
    {
        this.pendingClone = p1;
        return;
    }

    public final void setPlaying(boolean p1)
    {
        this.isPlaying = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public final void setStartTime(int p1)
    {
        this.startTime = p1;
        return;
    }

    public final void setSys(boolean p1)
    {
        this.isSys = p1;
        return;
    }

    public final void setUrl(String p1)
    {
        p1.getClass();
        this.url = p1;
        return;
    }

    public final void setVoiceId(String p1)
    {
        p1.getClass();
        this.voiceId = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.type;
        String v3 = this.remark;
        String v4 = this.resourceId;
        String v5 = this.url;
        String v9_3 = this.voiceType;
        StringBuilder v0_1 = qq0.m("TimbreBean(voiceId=", this.voiceId, ", name=", this.name, ", type=");
        qq0.x(v0_1, v2_1, ", remark=", v3, ", resourceId=");
        qq0.x(v0_1, v4, ", url=", v5, ", voiceType=");
        v0_1.append(v9_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}

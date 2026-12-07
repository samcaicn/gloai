package com.yunke.repository.model;
public final class WechatSendMsgAllModel {
    private int fromIndex;
    private String label;
    private int labelMatchType;
    private int labelType;
    private java.util.List sendModel;
    private String taskKey;
    private long time;

    public WechatSendMsgAllModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public WechatSendMsgAllModel(long p2, java.util.List p4, int p5, int p6, String p7, int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "sendModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskKey");
        this.time = p2;
        this.sendModel = p4;
        this.labelType = p5;
        this.fromIndex = p6;
        this.label = p7;
        this.labelMatchType = p8;
        this.taskKey = p9;
        return;
    }

    public synthetic WechatSendMsgAllModel(long p10, java.util.List p12, int p13, int p14, String p15, int p16, String p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 1) != 0) {
            p10 = 0;
        }
        if ((p18 & 2) != 0) {
            p12 = new java.util.ArrayList();
        }
        int v4;
        if ((p18 & 4) == 0) {
            v4 = p13;
        } else {
            v4 = 0;
        }
        int v5;
        if ((p18 & 8) == 0) {
            v5 = p14;
        } else {
            v5 = 0;
        }
        String v6;
        if ((p18 & 16) == 0) {
            v6 = p15;
        } else {
            v6 = "";
        }
        int v7;
        if ((p18 & 32) == 0) {
            v7 = p16;
        } else {
            v7 = 0;
        }
        String v8;
        if ((p18 & 64) == 0) {
            v8 = p17;
        } else {
            v8 = "";
        }
        this(p10, p12, v4, v5, v6, v7, v8);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatSendMsgAllModel copy$default(com.yunke.repository.model.WechatSendMsgAllModel p9, long p10, java.util.List p12, int p13, int p14, String p15, int p16, String p17, int p18, Object p19)
    {
        if ((p18 & 1) != 0) {
            p10 = p9.time;
        }
        if ((p18 & 2) != 0) {
            p12 = p9.sendModel;
        }
        if ((p18 & 4) != 0) {
            p13 = p9.labelType;
        }
        if ((p18 & 8) != 0) {
            p14 = p9.fromIndex;
        }
        if ((p18 & 16) != 0) {
            p15 = p9.label;
        }
        int v7;
        if ((p18 & 32) == 0) {
            v7 = p16;
        } else {
            v7 = p9.labelMatchType;
        }
        String v8;
        if ((p18 & 64) == 0) {
            v8 = p17;
        } else {
            v8 = p9.taskKey;
        }
        return p9.copy(p10, p12, p13, p14, p15, v7, v8);
    }

    public final long component1()
    {
        return this.time;
    }

    public final java.util.List component2()
    {
        return this.sendModel;
    }

    public final int component3()
    {
        return this.labelType;
    }

    public final int component4()
    {
        return this.fromIndex;
    }

    public final String component5()
    {
        return this.label;
    }

    public final int component6()
    {
        return this.labelMatchType;
    }

    public final String component7()
    {
        return this.taskKey;
    }

    public final com.yunke.repository.model.WechatSendMsgAllModel copy(long p11, java.util.List p13, int p14, int p15, String p16, int p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "sendModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskKey");
        return new com.yunke.repository.model.WechatSendMsgAllModel(p11, p13, p14, p15, p16, p17, p18);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.model.WechatSendMsgAllModel)) {
                if (this.time == ((com.yunke.repository.model.WechatSendMsgAllModel) p8).time) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendModel, ((com.yunke.repository.model.WechatSendMsgAllModel) p8).sendModel)) {
                        if (this.labelType == ((com.yunke.repository.model.WechatSendMsgAllModel) p8).labelType) {
                            if (this.fromIndex == ((com.yunke.repository.model.WechatSendMsgAllModel) p8).fromIndex) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.repository.model.WechatSendMsgAllModel) p8).label)) {
                                    if (this.labelMatchType == ((com.yunke.repository.model.WechatSendMsgAllModel) p8).labelMatchType) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.WechatSendMsgAllModel) p8).taskKey)) {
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

    public final int getFromIndex()
    {
        return this.fromIndex;
    }

    public final String getLabel()
    {
        return this.label;
    }

    public final int getLabelMatchType()
    {
        return this.labelMatchType;
    }

    public final int getLabelType()
    {
        return this.labelType;
    }

    public final java.util.List getSendModel()
    {
        return this.sendModel;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final long getTime()
    {
        return this.time;
    }

    public int hashCode()
    {
        return ((((((((((((Long.hashCode(this.time) * 31) + this.sendModel.hashCode()) * 31) + Integer.hashCode(this.labelType)) * 31) + Integer.hashCode(this.fromIndex)) * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.labelMatchType)) * 31) + this.taskKey.hashCode());
    }

    public final void setFromIndex(int p1)
    {
        this.fromIndex = p1;
        return;
    }

    public final void setLabel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.label = p2;
        return;
    }

    public final void setLabelMatchType(int p1)
    {
        this.labelMatchType = p1;
        return;
    }

    public final void setLabelType(int p1)
    {
        this.labelType = p1;
        return;
    }

    public final void setSendModel(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendModel = p2;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }

    public final void setTime(long p1)
    {
        this.time = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.time;
        java.util.List v2 = this.sendModel;
        int v3 = this.labelType;
        int v4 = this.fromIndex;
        String v5 = this.label;
        int v6 = this.labelMatchType;
        String v7 = this.taskKey;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("WechatSendMsgAllModel(time=");
        v8_1.append(v0_0);
        v8_1.append(", sendModel=");
        v8_1.append(v2);
        v8_1.append(", labelType=");
        v8_1.append(v3);
        v8_1.append(", fromIndex=");
        v8_1.append(v4);
        v8_1.append(", label=");
        v8_1.append(v5);
        v8_1.append(", labelMatchType=");
        v8_1.append(v6);
        v8_1.append(", taskKey=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}

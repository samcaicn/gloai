package com.yunke.helper.script.entity;
public final class WechatSendFileEntity {
    public static final int $stable = 8;
    private String fileName;
    private String filePath;
    private String labelSelector;
    private String labels;
    private String message;
    private int startIndex;
    private int time;

    static WechatSendFileEntity()
    {
        return;
    }

    public WechatSendFileEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public WechatSendFileEntity(String p2, String p3, String p4, String p5, String p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "labelSelector");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "labels");
        this.message = p2;
        this.filePath = p3;
        this.fileName = p4;
        this.labelSelector = p5;
        this.labels = p6;
        this.startIndex = p7;
        this.time = p8;
        return;
    }

    public synthetic WechatSendFileEntity(String p2, String p3, String p4, String p5, String p6, int p7, int p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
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
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 5;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.helper.script.entity.WechatSendFileEntity copy$default(com.yunke.helper.script.entity.WechatSendFileEntity p0, String p1, String p2, String p3, String p4, String p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.message;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.filePath;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.fileName;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.labelSelector;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.labels;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.startIndex;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.time;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.message;
    }

    public final String component2()
    {
        return this.filePath;
    }

    public final String component3()
    {
        return this.fileName;
    }

    public final String component4()
    {
        return this.labelSelector;
    }

    public final String component5()
    {
        return this.labels;
    }

    public final int component6()
    {
        return this.startIndex;
    }

    public final int component7()
    {
        return this.time;
    }

    public final com.yunke.helper.script.entity.WechatSendFileEntity copy(String p10, String p11, String p12, String p13, String p14, int p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "labelSelector");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "labels");
        return new com.yunke.helper.script.entity.WechatSendFileEntity(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.entity.WechatSendFileEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.helper.script.entity.WechatSendFileEntity) p5).message)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.filePath, ((com.yunke.helper.script.entity.WechatSendFileEntity) p5).filePath)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.helper.script.entity.WechatSendFileEntity) p5).fileName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelSelector, ((com.yunke.helper.script.entity.WechatSendFileEntity) p5).labelSelector)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.labels, ((com.yunke.helper.script.entity.WechatSendFileEntity) p5).labels)) {
                                    if (this.startIndex == ((com.yunke.helper.script.entity.WechatSendFileEntity) p5).startIndex) {
                                        if (this.time == ((com.yunke.helper.script.entity.WechatSendFileEntity) p5).time) {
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

    public final String getFileName()
    {
        return this.fileName;
    }

    public final String getFilePath()
    {
        return this.filePath;
    }

    public final String getLabelSelector()
    {
        return this.labelSelector;
    }

    public final String getLabels()
    {
        return this.labels;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final int getStartIndex()
    {
        return this.startIndex;
    }

    public final int getTime()
    {
        return this.time;
    }

    public int hashCode()
    {
        return ((((((((((((this.message.hashCode() * 31) + this.filePath.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.labelSelector.hashCode()) * 31) + this.labels.hashCode()) * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.time));
    }

    public final void setFileName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileName = p2;
        return;
    }

    public final void setFilePath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.filePath = p2;
        return;
    }

    public final void setLabelSelector(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labelSelector = p2;
        return;
    }

    public final void setLabels(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labels = p2;
        return;
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setStartIndex(int p1)
    {
        this.startIndex = p1;
        return;
    }

    public final void setTime(int p1)
    {
        this.time = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.message;
        String v1 = this.filePath;
        String v2 = this.fileName;
        String v3 = this.labelSelector;
        String v4 = this.labels;
        int v5 = this.startIndex;
        int v6 = this.time;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("WechatSendFileEntity(message=");
        v7_1.append(v0_0);
        v7_1.append(", filePath=");
        v7_1.append(v1);
        v7_1.append(", fileName=");
        v7_1.append(v2);
        v7_1.append(", labelSelector=");
        v7_1.append(v3);
        v7_1.append(", labels=");
        v7_1.append(v4);
        v7_1.append(", startIndex=");
        v7_1.append(v5);
        v7_1.append(", time=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}

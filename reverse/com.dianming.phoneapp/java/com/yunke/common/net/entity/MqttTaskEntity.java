package com.yunke.common.net.entity;
public final class MqttTaskEntity {
    private String PushType;
    private String isCondition;
    private String taskKey;
    private String taskType;
    private String taskTypeQ;
    private String text;
    private String title;

    public MqttTaskEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public MqttTaskEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "PushType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "isCondition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskTypeQ");
        this.PushType = p2;
        this.taskType = p3;
        this.taskKey = p4;
        this.isCondition = p5;
        this.text = p6;
        this.title = p7;
        this.taskTypeQ = p8;
        return;
    }

    public synthetic MqttTaskEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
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
            p7 = "";
        }
        String v9_2;
        if ((p9 & 64) == 0) {
            v9_2 = p8;
        } else {
            v9_2 = "";
        }
        this(p2, p3, p4, p5, p6, p7, v9_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.MqttTaskEntity copy$default(com.yunke.common.net.entity.MqttTaskEntity p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.PushType;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.taskType;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.taskKey;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.isCondition;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.text;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.title;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.taskTypeQ;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.PushType;
    }

    public final String component2()
    {
        return this.taskType;
    }

    public final String component3()
    {
        return this.taskKey;
    }

    public final String component4()
    {
        return this.isCondition;
    }

    public final String component5()
    {
        return this.text;
    }

    public final String component6()
    {
        return this.title;
    }

    public final String component7()
    {
        return this.taskTypeQ;
    }

    public final com.yunke.common.net.entity.MqttTaskEntity copy(String p10, String p11, String p12, String p13, String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "PushType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "isCondition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "taskTypeQ");
        return new com.yunke.common.net.entity.MqttTaskEntity(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.MqttTaskEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.PushType, ((com.yunke.common.net.entity.MqttTaskEntity) p5).PushType)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.common.net.entity.MqttTaskEntity) p5).taskType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.common.net.entity.MqttTaskEntity) p5).taskKey)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCondition, ((com.yunke.common.net.entity.MqttTaskEntity) p5).isCondition)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.common.net.entity.MqttTaskEntity) p5).text)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.common.net.entity.MqttTaskEntity) p5).title)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskTypeQ, ((com.yunke.common.net.entity.MqttTaskEntity) p5).taskTypeQ)) {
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

    public final String getPushType()
    {
        return this.PushType;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final String getTaskTypeQ()
    {
        return this.taskTypeQ;
    }

    public final String getText()
    {
        return this.text;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return ((((((((((((this.PushType.hashCode() * 31) + this.taskType.hashCode()) * 31) + this.taskKey.hashCode()) * 31) + this.isCondition.hashCode()) * 31) + this.text.hashCode()) * 31) + this.title.hashCode()) * 31) + this.taskTypeQ.hashCode());
    }

    public final String isCondition()
    {
        return this.isCondition;
    }

    public final void setCondition(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.isCondition = p2;
        return;
    }

    public final void setPushType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.PushType = p2;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
        return;
    }

    public final void setTaskTypeQ(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskTypeQ = p2;
        return;
    }

    public final void setText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.text = p2;
        return;
    }

    public final void setTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.title = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("MqttTaskEntity(PushType=");
        v0_1.append(this.PushType);
        v0_1.append(", taskType=");
        v0_1.append(this.taskType);
        v0_1.append(", taskKey=");
        v0_1.append(this.taskKey);
        v0_1.append(", isCondition=");
        v0_1.append(this.isCondition);
        v0_1.append(", text=");
        v0_1.append(this.text);
        v0_1.append(", title=");
        v0_1.append(this.title);
        v0_1.append(", taskTypeQ=");
        v0_1.append(this.taskTypeQ);
        v0_1.append(41);
        return v0_1.toString();
    }
}

package com.yunke.helper.entity;
public final class PrivateSendMessageMqttItemEntity {
    public static final int $stable = 8;
    private String answer;
    private String answer_type;
    private String delay_seconds;

    static PrivateSendMessageMqttItemEntity()
    {
        return;
    }

    public PrivateSendMessageMqttItemEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public PrivateSendMessageMqttItemEntity(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "answer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "answer_type");
        this.answer = p2;
        this.answer_type = p3;
        this.delay_seconds = p4;
        return;
    }

    public synthetic PrivateSendMessageMqttItemEntity(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.entity.PrivateSendMessageMqttItemEntity copy$default(com.yunke.helper.entity.PrivateSendMessageMqttItemEntity p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.answer;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.answer_type;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.delay_seconds;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.answer;
    }

    public final String component2()
    {
        return this.answer_type;
    }

    public final String component3()
    {
        return this.delay_seconds;
    }

    public final com.yunke.helper.entity.PrivateSendMessageMqttItemEntity copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "answer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "answer_type");
        return new com.yunke.helper.entity.PrivateSendMessageMqttItemEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.entity.PrivateSendMessageMqttItemEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer, ((com.yunke.helper.entity.PrivateSendMessageMqttItemEntity) p5).answer)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer_type, ((com.yunke.helper.entity.PrivateSendMessageMqttItemEntity) p5).answer_type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.delay_seconds, ((com.yunke.helper.entity.PrivateSendMessageMqttItemEntity) p5).delay_seconds)) {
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
            return 1;
        }
    }

    public final String getAnswer()
    {
        return this.answer;
    }

    public final String getAnswer_type()
    {
        return this.answer_type;
    }

    public final String getDelay_seconds()
    {
        return this.delay_seconds;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_5 = (((this.answer.hashCode() * 31) + this.answer_type.hashCode()) * 31);
        int v1_3 = this.delay_seconds;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        return (v0_5 + v1_0);
    }

    public final void setAnswer(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.answer = p2;
        return;
    }

    public final void setAnswer_type(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.answer_type = p2;
        return;
    }

    public final void setDelay_seconds(String p1)
    {
        this.delay_seconds = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.answer;
        String v1 = this.answer_type;
        String v2 = this.delay_seconds;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PrivateSendMessageMqttItemEntity(answer=");
        v3_1.append(v0_0);
        v3_1.append(", answer_type=");
        v3_1.append(v1);
        v3_1.append(", delay_seconds=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}

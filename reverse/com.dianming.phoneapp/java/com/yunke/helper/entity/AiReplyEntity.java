package com.yunke.helper.entity;
public final class AiReplyEntity {
    public static final int $stable;
    private final String answer;
    private final int answer_type;
    private final int delay_seconds;

    static AiReplyEntity()
    {
        return;
    }

    public AiReplyEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public AiReplyEntity(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "answer");
        this.answer_type = p2;
        this.answer = p3;
        this.delay_seconds = p4;
        return;
    }

    public synthetic AiReplyEntity(int p2, String p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.entity.AiReplyEntity copy$default(com.yunke.helper.entity.AiReplyEntity p0, int p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.answer_type;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.answer;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.delay_seconds;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.answer_type;
    }

    public final String component2()
    {
        return this.answer;
    }

    public final int component3()
    {
        return this.delay_seconds;
    }

    public final com.yunke.helper.entity.AiReplyEntity copy(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "answer");
        return new com.yunke.helper.entity.AiReplyEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.entity.AiReplyEntity)) {
                if (this.answer_type == ((com.yunke.helper.entity.AiReplyEntity) p5).answer_type) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer, ((com.yunke.helper.entity.AiReplyEntity) p5).answer)) {
                        if (this.delay_seconds == ((com.yunke.helper.entity.AiReplyEntity) p5).delay_seconds) {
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

    public final int getAnswer_type()
    {
        return this.answer_type;
    }

    public final int getDelay_seconds()
    {
        return this.delay_seconds;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.answer_type) * 31) + this.answer.hashCode()) * 31) + Integer.hashCode(this.delay_seconds));
    }

    public String toString()
    {
        String v0_0 = this.answer_type;
        String v1 = this.answer;
        int v2 = this.delay_seconds;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AiReplyEntity(answer_type=");
        v3_1.append(v0_0);
        v3_1.append(", answer=");
        v3_1.append(v1);
        v3_1.append(", delay_seconds=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}

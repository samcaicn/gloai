package com.yunke.guitask.api;
public final class Choice {
    private final String finishReason;
    private final com.yunke.guitask.api.ResponseMessage message;

    public Choice(com.yunke.guitask.api.ResponseMessage p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.message = p2;
        this.finishReason = p3;
        return;
    }

    public synthetic Choice(com.yunke.guitask.api.ResponseMessage p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.guitask.api.Choice copy$default(com.yunke.guitask.api.Choice p0, com.yunke.guitask.api.ResponseMessage p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.message;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.finishReason;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.guitask.api.ResponseMessage component1()
    {
        return this.message;
    }

    public final String component2()
    {
        return this.finishReason;
    }

    public final com.yunke.guitask.api.Choice copy(com.yunke.guitask.api.ResponseMessage p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "message");
        com.yunke.guitask.api.Choice v0_1 = new com.yunke.guitask.api.Choice;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.Choice)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.guitask.api.Choice) p5).message)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.finishReason, ((com.yunke.guitask.api.Choice) p5).finishReason)) {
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
            return 1;
        }
    }

    public final String getFinishReason()
    {
        return this.finishReason;
    }

    public final com.yunke.guitask.api.ResponseMessage getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.message.hashCode() * 31);
        int v1_1 = this.finishReason;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.message;
        String v3_1 = this.finishReason;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Choice(message=");
        v1_1.append(v0_0);
        v1_1.append(", finishReason=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}

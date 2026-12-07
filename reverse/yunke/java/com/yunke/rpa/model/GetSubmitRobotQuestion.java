package com.yunke.rpa.model;
public final class GetSubmitRobotQuestion {
    private final String reply;

    public GetSubmitRobotQuestion()
    {
        this(0, 1, 0);
        return;
    }

    public GetSubmitRobotQuestion(String p1)
    {
        this.reply = p1;
        return;
    }

    public synthetic GetSubmitRobotQuestion(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.rpa.model.GetSubmitRobotQuestion copy$default(com.yunke.rpa.model.GetSubmitRobotQuestion p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.reply;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.reply;
    }

    public final com.yunke.rpa.model.GetSubmitRobotQuestion copy(String p1)
    {
        this = new com.yunke.rpa.model.GetSubmitRobotQuestion;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.rpa.model.GetSubmitRobotQuestion)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.rpa.model.GetSubmitRobotQuestion) p4).reply)) {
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

    public final String getReply()
    {
        return this.reply;
    }

    public int hashCode()
    {
        int v0_1 = this.reply;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.reply;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("GetSubmitRobotQuestion(reply=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}

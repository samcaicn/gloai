package com.yunke.rpa.model;
public final class SubmitRobotQuestion {
    private String question;
    private String replyLanguage;

    public SubmitRobotQuestion()
    {
        this(0, 0, 3, 0);
        return;
    }

    public SubmitRobotQuestion(String p1, String p2)
    {
        this.question = p1;
        this.replyLanguage = p2;
        return;
    }

    public synthetic SubmitRobotQuestion(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.rpa.model.SubmitRobotQuestion copy$default(com.yunke.rpa.model.SubmitRobotQuestion p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.question;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.replyLanguage;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.question;
    }

    public final String component2()
    {
        return this.replyLanguage;
    }

    public final com.yunke.rpa.model.SubmitRobotQuestion copy(String p1, String p2)
    {
        this = new com.yunke.rpa.model.SubmitRobotQuestion;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.SubmitRobotQuestion)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.question, ((com.yunke.rpa.model.SubmitRobotQuestion) p5).question)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyLanguage, ((com.yunke.rpa.model.SubmitRobotQuestion) p5).replyLanguage)) {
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

    public final String getQuestion()
    {
        return this.question;
    }

    public final String getReplyLanguage()
    {
        return this.replyLanguage;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.question;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.replyLanguage;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public final void setQuestion(String p1)
    {
        this.question = p1;
        return;
    }

    public final void setReplyLanguage(String p1)
    {
        this.replyLanguage = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.question;
        String v3_1 = this.replyLanguage;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("SubmitRobotQuestion(question=");
        v1_1.append(v0_0);
        v1_1.append(", replyLanguage=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}

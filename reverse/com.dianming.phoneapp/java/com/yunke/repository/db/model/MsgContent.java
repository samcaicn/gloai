package com.yunke.repository.db.model;
public final class MsgContent {
    private String answer;
    private String answerType;
    private String delaySeconds;
    private String file_url;
    private String remark;

    public MsgContent()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public MsgContent(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "answerType");
        this.answer = p2;
        this.answerType = p3;
        this.delaySeconds = p4;
        this.remark = p5;
        this.file_url = p6;
        return;
    }

    public synthetic MsgContent(String p2, String p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "";
        }
        if ((p7 & 2) != 0) {
            p3 = "1";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = "";
        }
        String v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = "";
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public static synthetic com.yunke.repository.db.model.MsgContent copy$default(com.yunke.repository.db.model.MsgContent p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.answer;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.answerType;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.delaySeconds;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.remark;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.file_url;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.answer;
    }

    public final String component2()
    {
        return this.answerType;
    }

    public final String component3()
    {
        return this.delaySeconds;
    }

    public final String component4()
    {
        return this.remark;
    }

    public final String component5()
    {
        return this.file_url;
    }

    public final com.yunke.repository.db.model.MsgContent copy(String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "answerType");
        return new com.yunke.repository.db.model.MsgContent(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.model.MsgContent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer, ((com.yunke.repository.db.model.MsgContent) p5).answer)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.answerType, ((com.yunke.repository.db.model.MsgContent) p5).answerType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.delaySeconds, ((com.yunke.repository.db.model.MsgContent) p5).delaySeconds)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.repository.db.model.MsgContent) p5).remark)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.file_url, ((com.yunke.repository.db.model.MsgContent) p5).file_url)) {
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
            return 1;
        }
    }

    public final String getAnswer()
    {
        return this.answer;
    }

    public final String getAnswerType()
    {
        return this.answerType;
    }

    public final String getDelaySeconds()
    {
        return this.delaySeconds;
    }

    public final String getFile_url()
    {
        return this.file_url;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.answer;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        String v2_1;
        int v0_2 = (((v0_8 * 31) + this.answerType.hashCode()) * 31);
        String v2_0 = this.delaySeconds;
        if (v2_0 != null) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        String v2_3;
        int v0_4 = ((v0_2 + v2_1) * 31);
        String v2_2 = this.remark;
        if (v2_2 != null) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v0_6 = ((v0_4 + v2_3) * 31);
        String v2_4 = this.file_url;
        if (v2_4 != null) {
            v1 = v2_4.hashCode();
        }
        return (v0_6 + v1);
    }

    public final void setAnswer(String p1)
    {
        this.answer = p1;
        return;
    }

    public final void setAnswerType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.answerType = p2;
        return;
    }

    public final void setDelaySeconds(String p1)
    {
        this.delaySeconds = p1;
        return;
    }

    public final void setFile_url(String p1)
    {
        this.file_url = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.answer;
        String v1 = this.answerType;
        String v2 = this.delaySeconds;
        String v3 = this.remark;
        String v4 = this.file_url;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("MsgContent(answer=");
        v5_1.append(v0_0);
        v5_1.append(", answerType=");
        v5_1.append(v1);
        v5_1.append(", delaySeconds=");
        v5_1.append(v2);
        v5_1.append(", remark=");
        v5_1.append(v3);
        v5_1.append(", file_url=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}

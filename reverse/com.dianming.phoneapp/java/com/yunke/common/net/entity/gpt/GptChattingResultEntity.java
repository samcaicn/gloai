package com.yunke.common.net.entity.gpt;
public final class GptChattingResultEntity implements x2.b {
    private String createTime;
    private String id;
    private String question;
    private int questionType;
    private String reply;
    private int status;
    private int subType;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String yxzChatRecordId;

    public GptChattingResultEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public GptChattingResultEntity(String p2, int p3, String p4, String p5, String p6, int p7, String p8, String p9, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "question");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "yxzChatRecordId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "thirdFriendNickName");
        this.id = p2;
        this.questionType = p3;
        this.question = p4;
        this.reply = p5;
        this.yxzChatRecordId = p6;
        this.status = p7;
        this.createTime = p8;
        this.thirdFriendId = p9;
        this.thirdFriendNickName = p10;
        this.subType = p11;
        return;
    }

    public synthetic GptChattingResultEntity(String p3, int p4, String p5, String p6, String p7, int p8, String p9, String p10, String p11, int p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p3 = "";
        }
        if ((p13 & 2) != 0) {
            p4 = 0;
        }
        if ((p13 & 4) != 0) {
            p5 = "";
        }
        if ((p13 & 8) != 0) {
            p6 = "";
        }
        if ((p13 & 16) != 0) {
            p7 = "";
        }
        if ((p13 & 32) != 0) {
            p8 = 0;
        }
        if ((p13 & 64) != 0) {
            p9 = "";
        }
        if ((p13 & 128) != 0) {
            p10 = "";
        }
        if ((p13 & 256) != 0) {
            p11 = "";
        }
        int v13_2;
        if ((p13 & 512) == 0) {
            v13_2 = p12;
        } else {
            v13_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, v13_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.gpt.GptChattingResultEntity copy$default(com.yunke.common.net.entity.gpt.GptChattingResultEntity p0, String p1, int p2, String p3, String p4, String p5, int p6, String p7, String p8, String p9, int p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.questionType;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.question;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.reply;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.yxzChatRecordId;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.status;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.createTime;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.thirdFriendId;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.thirdFriendNickName;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.subType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.subType;
    }

    public final int component2()
    {
        return this.questionType;
    }

    public final String component3()
    {
        return this.question;
    }

    public final String component4()
    {
        return this.reply;
    }

    public final String component5()
    {
        return this.yxzChatRecordId;
    }

    public final int component6()
    {
        return this.status;
    }

    public final String component7()
    {
        return this.createTime;
    }

    public final String component8()
    {
        return this.thirdFriendId;
    }

    public final String component9()
    {
        return this.thirdFriendNickName;
    }

    public final com.yunke.common.net.entity.gpt.GptChattingResultEntity copy(String p13, int p14, String p15, String p16, String p17, int p18, String p19, String p20, String p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "question");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "yxzChatRecordId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "thirdFriendNickName");
        return new com.yunke.common.net.entity.gpt.GptChattingResultEntity(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.gpt.GptChattingResultEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).id)) {
                    if (this.questionType == ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).questionType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.question, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).question)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).reply)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.yxzChatRecordId, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).yxzChatRecordId)) {
                                    if (this.status == ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).status) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).createTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).thirdFriendId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).thirdFriendNickName)) {
                                                    if (this.subType == ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p5).subType) {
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

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getQuestion()
    {
        return this.question;
    }

    public final int getQuestionType()
    {
        return this.questionType;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final int getSubType()
    {
        return this.subType;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
    }

    public final String getThirdFriendNickName()
    {
        return this.thirdFriendNickName;
    }

    public final String getYxzChatRecordId()
    {
        return this.yxzChatRecordId;
    }

    public int hashCode()
    {
        return ((((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.questionType)) * 31) + this.question.hashCode()) * 31) + this.reply.hashCode()) * 31) + this.yxzChatRecordId.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.createTime.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + Integer.hashCode(this.subType));
    }

    public final void setCreateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createTime = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setQuestion(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.question = p2;
        return;
    }

    public final void setQuestionType(int p1)
    {
        this.questionType = p1;
        return;
    }

    public final void setReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reply = p2;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setSubType(int p1)
    {
        this.subType = p1;
        return;
    }

    public final void setThirdFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendId = p2;
        return;
    }

    public final void setThirdFriendNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNickName = p2;
        return;
    }

    public final void setYxzChatRecordId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.yxzChatRecordId = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GptChattingResultEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", questionType=");
        v0_1.append(this.questionType);
        v0_1.append(", question=");
        v0_1.append(this.question);
        v0_1.append(", reply=");
        v0_1.append(this.reply);
        v0_1.append(", yxzChatRecordId=");
        v0_1.append(this.yxzChatRecordId);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(", createTime=");
        v0_1.append(this.createTime);
        v0_1.append(", thirdFriendId=");
        v0_1.append(this.thirdFriendId);
        v0_1.append(", thirdFriendNickName=");
        v0_1.append(this.thirdFriendNickName);
        v0_1.append(", subType=");
        v0_1.append(this.subType);
        v0_1.append(41);
        return v0_1.toString();
    }
}

package com.yunke.common.net.entity.gpt;
public final class GptChattingHistoryEntity implements x2.b {
    private String createTime;
    private String id;
    private int isRead;
    private int status;
    private int subType;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private int type;

    public GptChattingHistoryEntity(String p2, int p3, String p4, String p5, String p6, String p7, int p8, String p9, int p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "createTime");
        this.id = p2;
        this.type = p3;
        this.thirdUserId = p4;
        this.thirdUserNickName = p5;
        this.thirdFriendId = p6;
        this.thirdFriendNickName = p7;
        this.status = p8;
        this.createTime = p9;
        this.isRead = p10;
        this.subType = p11;
        return;
    }

    public synthetic GptChattingHistoryEntity(String p3, int p4, String p5, String p6, String p7, String p8, int p9, String p10, int p11, int p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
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
        if ((p13 & 64) != 0) {
            p9 = 0;
        }
        if ((p13 & 128) != 0) {
            p10 = "";
        }
        if ((p13 & 256) != 0) {
            p11 = 1;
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

    public static synthetic com.yunke.common.net.entity.gpt.GptChattingHistoryEntity copy$default(com.yunke.common.net.entity.gpt.GptChattingHistoryEntity p0, String p1, int p2, String p3, String p4, String p5, String p6, int p7, String p8, int p9, int p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.thirdUserId;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.thirdUserNickName;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.thirdFriendId;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.thirdFriendNickName;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.status;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.createTime;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.isRead;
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
        return this.type;
    }

    public final String component3()
    {
        return this.thirdUserId;
    }

    public final String component4()
    {
        return this.thirdUserNickName;
    }

    public final String component5()
    {
        return this.thirdFriendId;
    }

    public final String component6()
    {
        return this.thirdFriendNickName;
    }

    public final int component7()
    {
        return this.status;
    }

    public final String component8()
    {
        return this.createTime;
    }

    public final int component9()
    {
        return this.isRead;
    }

    public final com.yunke.common.net.entity.gpt.GptChattingHistoryEntity copy(String p13, int p14, String p15, String p16, String p17, String p18, int p19, String p20, int p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "createTime");
        return new com.yunke.common.net.entity.gpt.GptChattingHistoryEntity(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.gpt.GptChattingHistoryEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).id)) {
                    if (this.type == ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).type) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).thirdUserId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).thirdUserNickName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).thirdFriendId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).thirdFriendNickName)) {
                                        if (this.status == ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).status) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).createTime)) {
                                                if (this.isRead == ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).isRead) {
                                                    if (this.subType == ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p5).subType) {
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

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserNickName()
    {
        return this.thirdUserNickName;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.createTime.hashCode()) * 31) + Integer.hashCode(this.isRead)) * 31) + Integer.hashCode(this.subType));
    }

    public final int isRead()
    {
        return this.isRead;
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

    public final void setRead(int p1)
    {
        this.isRead = p1;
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

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserNickName = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GptChattingHistoryEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserNickName=");
        v0_1.append(this.thirdUserNickName);
        v0_1.append(", thirdFriendId=");
        v0_1.append(this.thirdFriendId);
        v0_1.append(", thirdFriendNickName=");
        v0_1.append(this.thirdFriendNickName);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(", createTime=");
        v0_1.append(this.createTime);
        v0_1.append(", isRead=");
        v0_1.append(this.isRead);
        v0_1.append(", subType=");
        v0_1.append(this.subType);
        v0_1.append(41);
        return v0_1.toString();
    }
}

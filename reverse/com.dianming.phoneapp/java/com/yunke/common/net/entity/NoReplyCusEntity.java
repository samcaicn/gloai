package com.yunke.common.net.entity;
public final class NoReplyCusEntity implements x2.b {
    private String cusWxAlias;
    private String cusWxId;
    private String cusWxNickName;
    private String cusWxRemark;
    private int id;
    private long lastChatTime;
    private String noReplyDurationText;
    private String userWxAlias;
    private String userWxId;
    private String userWxNickName;

    public NoReplyCusEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public NoReplyCusEntity(int p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, long p9, String p11)
    {
        this.id = p1;
        this.userWxId = p2;
        this.userWxAlias = p3;
        this.userWxNickName = p4;
        this.cusWxId = p5;
        this.cusWxAlias = p6;
        this.cusWxNickName = p7;
        this.cusWxRemark = p8;
        this.lastChatTime = p9;
        this.noReplyDurationText = p11;
        return;
    }

    public synthetic NoReplyCusEntity(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, long p10, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p2 = 0;
        }
        if ((p13 & 2) != 0) {
            p3 = 0;
        }
        if ((p13 & 4) != 0) {
            p4 = 0;
        }
        if ((p13 & 8) != 0) {
            p5 = 0;
        }
        if ((p13 & 16) != 0) {
            p6 = 0;
        }
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        String v14_8;
        if ((p13 & 512) == 0) {
            v14_8 = p12;
        } else {
            v14_8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, v14_8);
        return;
    }

    public static synthetic com.yunke.common.net.entity.NoReplyCusEntity copy$default(com.yunke.common.net.entity.NoReplyCusEntity p0, int p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, long p9, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.userWxId;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.userWxAlias;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.userWxNickName;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.cusWxId;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.cusWxAlias;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.cusWxNickName;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.cusWxRemark;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.lastChatTime;
        }
        if ((p12 & 512) != 0) {
            p11 = p0.noReplyDurationText;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p11);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.noReplyDurationText;
    }

    public final String component2()
    {
        return this.userWxId;
    }

    public final String component3()
    {
        return this.userWxAlias;
    }

    public final String component4()
    {
        return this.userWxNickName;
    }

    public final String component5()
    {
        return this.cusWxId;
    }

    public final String component6()
    {
        return this.cusWxAlias;
    }

    public final String component7()
    {
        return this.cusWxNickName;
    }

    public final String component8()
    {
        return this.cusWxRemark;
    }

    public final long component9()
    {
        return this.lastChatTime;
    }

    public final com.yunke.common.net.entity.NoReplyCusEntity copy(int p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, long p21, String p23)
    {
        return new com.yunke.common.net.entity.NoReplyCusEntity(p13, p14, p15, p16, p17, p18, p19, p20, p21, p23);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.NoReplyCusEntity)) {
                if (this.id == ((com.yunke.common.net.entity.NoReplyCusEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxId, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).userWxId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxAlias, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).userWxAlias)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxNickName, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).userWxNickName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxId, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).cusWxId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxAlias, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).cusWxAlias)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxNickName, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).cusWxNickName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxRemark, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).cusWxRemark)) {
                                                if (this.lastChatTime == ((com.yunke.common.net.entity.NoReplyCusEntity) p8).lastChatTime) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.noReplyDurationText, ((com.yunke.common.net.entity.NoReplyCusEntity) p8).noReplyDurationText)) {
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

    public final String getCusWxAlias()
    {
        return this.cusWxAlias;
    }

    public final String getCusWxId()
    {
        return this.cusWxId;
    }

    public final String getCusWxNickName()
    {
        return this.cusWxNickName;
    }

    public final String getCusWxRemark()
    {
        return this.cusWxRemark;
    }

    public final int getId()
    {
        return this.id;
    }

    public final long getLastChatTime()
    {
        return this.lastChatTime;
    }

    public final String getNoReplyDurationText()
    {
        return this.noReplyDurationText;
    }

    public final String getUserWxAlias()
    {
        return this.userWxAlias;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final String getUserWxNickName()
    {
        return this.userWxNickName;
    }

    public int hashCode()
    {
        String v1_15;
        int v0_8 = (Integer.hashCode(this.id) * 31);
        String v1_8 = this.userWxId;
        int v2 = 0;
        if (v1_8 != null) {
            v1_15 = v1_8.hashCode();
        } else {
            v1_15 = 0;
        }
        String v1_1;
        int v0_2 = ((v0_8 + v1_15) * 31);
        String v1_0 = this.userWxAlias;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        String v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        String v1_2 = this.userWxNickName;
        if (v1_2 != null) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        String v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        String v1_4 = this.cusWxId;
        if (v1_4 != null) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        String v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        String v1_6 = this.cusWxAlias;
        if (v1_6 != null) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        String v1_10;
        int v0_12 = ((v0_10 + v1_7) * 31);
        String v1_9 = this.cusWxNickName;
        if (v1_9 != null) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        String v1_12;
        int v0_14 = ((v0_12 + v1_10) * 31);
        String v1_11 = this.cusWxRemark;
        if (v1_11 != null) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v0_18 = ((((v0_14 + v1_12) * 31) + Long.hashCode(this.lastChatTime)) * 31);
        String v1_14 = this.noReplyDurationText;
        if (v1_14 != null) {
            v2 = v1_14.hashCode();
        }
        return (v0_18 + v2);
    }

    public final void setCusWxAlias(String p1)
    {
        this.cusWxAlias = p1;
        return;
    }

    public final void setCusWxId(String p1)
    {
        this.cusWxId = p1;
        return;
    }

    public final void setCusWxNickName(String p1)
    {
        this.cusWxNickName = p1;
        return;
    }

    public final void setCusWxRemark(String p1)
    {
        this.cusWxRemark = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setLastChatTime(long p1)
    {
        this.lastChatTime = p1;
        return;
    }

    public final void setNoReplyDurationText(String p1)
    {
        this.noReplyDurationText = p1;
        return;
    }

    public final void setUserWxAlias(String p1)
    {
        this.userWxAlias = p1;
        return;
    }

    public final void setUserWxId(String p1)
    {
        this.userWxId = p1;
        return;
    }

    public final void setUserWxNickName(String p1)
    {
        this.userWxNickName = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("NoReplyCusEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", userWxId=");
        v0_1.append(this.userWxId);
        v0_1.append(", userWxAlias=");
        v0_1.append(this.userWxAlias);
        v0_1.append(", userWxNickName=");
        v0_1.append(this.userWxNickName);
        v0_1.append(", cusWxId=");
        v0_1.append(this.cusWxId);
        v0_1.append(", cusWxAlias=");
        v0_1.append(this.cusWxAlias);
        v0_1.append(", cusWxNickName=");
        v0_1.append(this.cusWxNickName);
        v0_1.append(", cusWxRemark=");
        v0_1.append(this.cusWxRemark);
        v0_1.append(", lastChatTime=");
        v0_1.append(this.lastChatTime);
        v0_1.append(", noReplyDurationText=");
        v0_1.append(this.noReplyDurationText);
        v0_1.append(41);
        return v0_1.toString();
    }
}

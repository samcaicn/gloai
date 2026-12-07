package com.yunke.repository.db.table;
public final class NotificationMessagePendingReplyModel {
    private long createTime;
    private String defReplyId;
    private java.util.Set exactKeywords;
    private java.util.Set fuzzyKeywords;
    private final int id;
    private boolean isCloneApp;
    private boolean isMatchKeyword;
    private int msgCount;
    private String replyId;
    private String senderName;
    private long updateTime;
    private String userId;

    public NotificationMessagePendingReplyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public NotificationMessagePendingReplyModel(int p2, String p3, String p4, boolean p5, boolean p6, java.util.Set p7, java.util.Set p8, long p9, long p11, int p13, String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "senderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "fuzzyKeywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "exactKeywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "replyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "defReplyId");
        this.id = p2;
        this.userId = p3;
        this.senderName = p4;
        this.isCloneApp = p5;
        this.isMatchKeyword = p6;
        this.fuzzyKeywords = p7;
        this.exactKeywords = p8;
        this.createTime = p9;
        this.updateTime = p11;
        this.msgCount = p13;
        this.replyId = p14;
        this.defReplyId = p15;
        return;
    }

    public synthetic NotificationMessagePendingReplyModel(int p16, String p17, String p18, boolean p19, boolean p20, java.util.Set p21, java.util.Set p22, long p23, long p25, int p27, String p28, String p29, int p30, kotlin.jvm.internal.DefaultConstructorMarker p31)
    {
        int v1_1;
        int v2 = 0;
        if ((p30 & 1) == 0) {
            v1_1 = p16;
        } else {
            v1_1 = 0;
        }
        String v3_0;
        if ((p30 & 2) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = "";
        }
        String v5_1;
        if ((p30 & 4) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = "";
        }
        boolean v6_1;
        if ((p30 & 8) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = 0;
        }
        boolean v7_1;
        if ((p30 & 16) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = 0;
        }
        java.util.Set v8_1;
        if ((p30 & 32) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = kotlin.collections.SetsKt.emptySet();
        }
        java.util.Set v9_1;
        if ((p30 & 64) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = kotlin.collections.SetsKt.emptySet();
        }
        long v10_1;
        if ((p30 & 128) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = System.currentTimeMillis();
        }
        long v12_1;
        if ((p30 & 256) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = System.currentTimeMillis();
        }
        if ((p30 & 512) == 0) {
            v2 = p27;
        }
        String v14_2;
        if ((p30 & 1024) == 0) {
            v14_2 = p28;
        } else {
            v14_2 = "";
        }
        String v30_1;
        if ((p30 & 2048) == 0) {
            v30_1 = p29;
        } else {
            v30_1 = "";
        }
        this(v1_1, v3_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v12_1, v2, v14_2, v30_1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.NotificationMessagePendingReplyModel copy$default(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p14, int p15, String p16, String p17, boolean p18, boolean p19, java.util.Set p20, java.util.Set p21, long p22, long p24, int p26, String p27, String p28, int p29, Object p30)
    {
        int v1_1;
        if ((p29 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.id;
        }
        String v2_1;
        if ((p29 & 2) == 0) {
            v2_1 = p16;
        } else {
            v2_1 = p14.userId;
        }
        String v3_0;
        if ((p29 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = p14.senderName;
        }
        boolean v4_1;
        if ((p29 & 8) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = p14.isCloneApp;
        }
        boolean v5_1;
        if ((p29 & 16) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.isMatchKeyword;
        }
        java.util.Set v6_1;
        if ((p29 & 32) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.fuzzyKeywords;
        }
        java.util.Set v7_1;
        if ((p29 & 64) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.exactKeywords;
        }
        long v8_1;
        if ((p29 & 128) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.createTime;
        }
        long v10_1;
        if ((p29 & 256) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.updateTime;
        }
        int v12_1;
        if ((p29 & 512) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = p14.msgCount;
        }
        String v13_1;
        if ((p29 & 1024) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = p14.replyId;
        }
        String v29_1;
        if ((p29 & 2048) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = p14.defReplyId;
        }
        return p14.copy(v1_1, v2_1, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v10_1, v12_1, v13_1, v29_1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.msgCount;
    }

    public final String component11()
    {
        return this.replyId;
    }

    public final String component12()
    {
        return this.defReplyId;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.senderName;
    }

    public final boolean component4()
    {
        return this.isCloneApp;
    }

    public final boolean component5()
    {
        return this.isMatchKeyword;
    }

    public final java.util.Set component6()
    {
        return this.fuzzyKeywords;
    }

    public final java.util.Set component7()
    {
        return this.exactKeywords;
    }

    public final long component8()
    {
        return this.createTime;
    }

    public final long component9()
    {
        return this.updateTime;
    }

    public final com.yunke.repository.db.table.NotificationMessagePendingReplyModel copy(int p17, String p18, String p19, boolean p20, boolean p21, java.util.Set p22, java.util.Set p23, long p24, long p26, int p28, String p29, String p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "senderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "fuzzyKeywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "exactKeywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "replyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "defReplyId");
        return new com.yunke.repository.db.table.NotificationMessagePendingReplyModel(p17, p18, p19, p20, p21, p22, p23, p24, p26, p28, p29, p30);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.NotificationMessagePendingReplyModel)) {
                if (this.id == ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.senderName, ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).senderName)) {
                            if (this.isCloneApp == ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).isCloneApp) {
                                if (this.isMatchKeyword == ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).isMatchKeyword) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fuzzyKeywords, ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).fuzzyKeywords)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.exactKeywords, ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).exactKeywords)) {
                                            if (this.createTime == ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).createTime) {
                                                if (this.updateTime == ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).updateTime) {
                                                    if (this.msgCount == ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).msgCount) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyId, ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).replyId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.defReplyId, ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) p8).defReplyId)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getDefReplyId()
    {
        return this.defReplyId;
    }

    public final java.util.Set getExactKeywords()
    {
        return this.exactKeywords;
    }

    public final java.util.Set getFuzzyKeywords()
    {
        return this.fuzzyKeywords;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getMsgCount()
    {
        return this.msgCount;
    }

    public final String getReplyId()
    {
        return this.replyId;
    }

    public final String getSenderName()
    {
        return this.senderName;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v0_1 = ((((Integer.hashCode(this.id) * 31) + this.userId.hashCode()) * 31) + this.senderName.hashCode());
        int v1_1 = this.isCloneApp;
        boolean v2 = 1;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        int v1_2 = this.isMatchKeyword;
        if (v1_2 == 0) {
            v2 = v1_2;
        }
        return ((((((((((((((((((v0_1 * 31) + v1_1) * 31) + v2) * 31) + this.fuzzyKeywords.hashCode()) * 31) + this.exactKeywords.hashCode()) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.updateTime)) * 31) + Integer.hashCode(this.msgCount)) * 31) + this.replyId.hashCode()) * 31) + this.defReplyId.hashCode());
    }

    public final boolean isCloneApp()
    {
        return this.isCloneApp;
    }

    public final boolean isMatchKeyword()
    {
        return this.isMatchKeyword;
    }

    public final void setCloneApp(boolean p1)
    {
        this.isCloneApp = p1;
        return;
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setDefReplyId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.defReplyId = p2;
        return;
    }

    public final void setExactKeywords(java.util.Set p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.exactKeywords = p2;
        return;
    }

    public final void setFuzzyKeywords(java.util.Set p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fuzzyKeywords = p2;
        return;
    }

    public final void setMatchKeyword(boolean p1)
    {
        this.isMatchKeyword = p1;
        return;
    }

    public final void setMsgCount(int p1)
    {
        this.msgCount = p1;
        return;
    }

    public final void setReplyId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyId = p2;
        return;
    }

    public final void setSenderName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.senderName = p2;
        return;
    }

    public final void setUpdateTime(long p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }

    public String toString()
    {
        int v1 = this.id;
        String v2 = this.userId;
        String v3 = this.senderName;
        boolean v4 = this.isCloneApp;
        boolean v5 = this.isMatchKeyword;
        java.util.Set v6 = this.fuzzyKeywords;
        java.util.Set v7 = this.exactKeywords;
        long v8 = this.createTime;
        long v10 = this.updateTime;
        int v12 = this.msgCount;
        String v13 = this.replyId;
        String v14 = this.defReplyId;
        StringBuilder v15_1 = new StringBuilder();
        v15_1.append("NotificationMessagePendingReplyModel(id=");
        v15_1.append(v1);
        v15_1.append(", userId=");
        v15_1.append(v2);
        v15_1.append(", senderName=");
        v15_1.append(v3);
        v15_1.append(", isCloneApp=");
        v15_1.append(v4);
        v15_1.append(", isMatchKeyword=");
        v15_1.append(v5);
        v15_1.append(", fuzzyKeywords=");
        v15_1.append(v6);
        v15_1.append(", exactKeywords=");
        v15_1.append(v7);
        v15_1.append(", createTime=");
        v15_1.append(v8);
        v15_1.append(", updateTime=");
        v15_1.append(v10);
        v15_1.append(", msgCount=");
        v15_1.append(v12);
        v15_1.append(", replyId=");
        v15_1.append(v13);
        v15_1.append(", defReplyId=");
        v15_1.append(v14);
        v15_1.append(")");
        return v15_1.toString();
    }
}

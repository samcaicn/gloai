package com.yunke.repository.db.table;
public final class TiktokVideoCommentAggregateChatModel {
    private String businessToolName;
    private int businessToolStatus;
    private final int chatId;
    private String comment;
    private String commentReply;
    private int failuresNumber;
    private int followFrequency;
    private String id;
    private int index;
    private int isFollow;
    private int isLike;
    private boolean isSend;
    private int likeFrequency;
    private String msgId;
    private int oneClickLeadStatus;
    private String privateReply;
    private int replyFrequency;
    private int sendStatus;
    private String taskKey;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private java.util.Date updateTime;
    private String userId;
    private String videoName;

    public TiktokVideoCommentAggregateChatModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 67108863, 0);
        return;
    }

    public TiktokVideoCommentAggregateChatModel(int p9, String p10, String p11, String p12, String p13, int p14, boolean p15, int p16, java.util.Date p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, int p26, int p27, int p28, int p29, String p30, int p31, int p32, int p33, int p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "businessToolName");
        this.chatId = p9;
        this.userId = p10;
        this.id = p11;
        this.taskKey = p12;
        this.msgId = p13;
        this.index = p14;
        this.isSend = p15;
        this.sendStatus = p16;
        this.updateTime = p17;
        this.videoName = p18;
        this.thirdUserId = p19;
        this.thirdUserNickName = p20;
        this.thirdFriendId = p21;
        this.thirdFriendNickName = p22;
        this.comment = p23;
        this.privateReply = p24;
        this.commentReply = p25;
        this.isLike = p26;
        this.isFollow = p27;
        this.oneClickLeadStatus = p28;
        this.businessToolStatus = p29;
        this.businessToolName = p30;
        this.failuresNumber = p31;
        this.likeFrequency = p32;
        this.replyFrequency = p33;
        this.followFrequency = p34;
        return;
    }

    public synthetic TiktokVideoCommentAggregateChatModel(int p27, String p28, String p29, String p30, String p31, int p32, boolean p33, int p34, java.util.Date p35, String p36, String p37, String p38, String p39, String p40, String p41, String p42, String p43, int p44, int p45, int p46, int p47, String p48, int p49, int p50, int p51, int p52, int p53, kotlin.jvm.internal.DefaultConstructorMarker p54)
    {
        String v1_1;
        if ((p53 & 1) == 0) {
            v1_1 = p27;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        String v4 = "";
        if ((p53 & 2) == 0) {
            v3_1 = p28;
        } else {
            v3_1 = "";
        }
        String v5_1;
        if ((p53 & 4) == 0) {
            v5_1 = p29;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p53 & 8) == 0) {
            v6_1 = p30;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p53 & 16) == 0) {
            v7_1 = p31;
        } else {
            v7_1 = "";
        }
        int v8_1;
        if ((p53 & 32) == 0) {
            v8_1 = p32;
        } else {
            v8_1 = 0;
        }
        boolean v9_1;
        if ((p53 & 64) == 0) {
            v9_1 = p33;
        } else {
            v9_1 = 0;
        }
        int v10_1;
        if ((p53 & 128) == 0) {
            v10_1 = p34;
        } else {
            v10_1 = 0;
        }
        java.util.Date v11_1;
        if ((p53 & 256) == 0) {
            v11_1 = p35;
        } else {
            v11_1 = new java.util.Date();
        }
        String v12_1;
        if ((p53 & 512) == 0) {
            v12_1 = p36;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p53 & 1024) == 0) {
            v13_1 = p37;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p53 & 2048) == 0) {
            v14_1 = p38;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p53 & 4096) == 0) {
            v15_1 = p39;
        } else {
            v15_1 = "";
        }
        String v2_1;
        if ((p53 & 8192) == 0) {
            v2_1 = p40;
        } else {
            v2_1 = "";
        }
        String v1_3;
        if ((p53 & 16384) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = "";
        }
        String v16_2;
        String v17 = 0;
        if ((p53 & 32768) == 0) {
            v16_2 = p42;
        } else {
            v16_2 = 0;
        }
        if ((p53 & 65536) == 0) {
            v17 = p43;
        }
        int v18_4;
        if ((p53 & 131072) == 0) {
            v18_4 = p44;
        } else {
            v18_4 = 0;
        }
        int v19_2;
        if ((p53 & 262144) == 0) {
            v19_2 = p45;
        } else {
            v19_2 = 0;
        }
        int v20_2;
        if ((p53 & 524288) == 0) {
            v20_2 = p46;
        } else {
            v20_2 = 0;
        }
        int v21_2;
        if ((p53 & 1048576) == 0) {
            v21_2 = p47;
        } else {
            v21_2 = 0;
        }
        if ((p53 & 2097152) == 0) {
            v4 = p48;
        }
        int v22_0;
        if ((p53 & 4194304) == 0) {
            v22_0 = p49;
        } else {
            v22_0 = 0;
        }
        int v23_2;
        if ((p53 & 8388608) == 0) {
            v23_2 = p50;
        } else {
            v23_2 = 2;
        }
        int v24_2;
        if ((p53 & 16777216) == 0) {
            v24_2 = p51;
        } else {
            v24_2 = 1;
        }
        int v53_1;
        if ((p53 & 33554432) == 0) {
            v53_1 = p52;
        } else {
            v53_1 = 3;
        }
        this(v1_1, v3_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v1_3, v16_2, v17, v18_4, v19_2, v20_2, v21_2, v4, v22_0, v23_2, v24_2, v53_1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel copy$default(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel p17, int p18, String p19, String p20, String p21, String p22, int p23, boolean p24, int p25, java.util.Date p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, int p35, int p36, int p37, int p38, String p39, int p40, int p41, int p42, int p43, int p44, Object p45)
    {
        String v2_1;
        if ((p44 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.chatId;
        }
        String v3_1;
        if ((p44 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.userId;
        }
        String v4_1;
        if ((p44 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.id;
        }
        String v5_1;
        if ((p44 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.taskKey;
        }
        String v6_1;
        if ((p44 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.msgId;
        }
        int v7_1;
        if ((p44 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.index;
        }
        boolean v8_1;
        if ((p44 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.isSend;
        }
        int v9_1;
        if ((p44 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.sendStatus;
        }
        java.util.Date v10_1;
        if ((p44 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.updateTime;
        }
        String v11_1;
        if ((p44 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.videoName;
        }
        String v12_1;
        if ((p44 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.thirdUserId;
        }
        String v13_1;
        if ((p44 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.thirdUserNickName;
        }
        String v14_1;
        if ((p44 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.thirdFriendId;
        }
        String v15_1;
        if ((p44 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.thirdFriendNickName;
        }
        String v2_3;
        if ((p44 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.comment;
        }
        int v1_6;
        if ((p44 & 32768) == 0) {
            v1_6 = p33;
        } else {
            v1_6 = p17.privateReply;
        }
        int v1_7;
        if ((p44 & 65536) == 0) {
            v1_7 = p34;
        } else {
            v1_7 = p17.commentReply;
        }
        int v1_8;
        if ((p44 & 131072) == 0) {
            v1_8 = p35;
        } else {
            v1_8 = p17.isLike;
        }
        int v1_9;
        if ((p44 & 262144) == 0) {
            v1_9 = p36;
        } else {
            v1_9 = p17.isFollow;
        }
        int v1_10;
        if ((p44 & 524288) == 0) {
            v1_10 = p37;
        } else {
            v1_10 = p17.oneClickLeadStatus;
        }
        int v1_11;
        if ((p44 & 1048576) == 0) {
            v1_11 = p38;
        } else {
            v1_11 = p17.businessToolStatus;
        }
        int v1_1;
        if ((p44 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.businessToolName;
        }
        int v1_2;
        if ((p44 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.failuresNumber;
        }
        int v1_3;
        if ((p44 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.likeFrequency;
        }
        int v1_4;
        if ((p44 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.replyFrequency;
        }
        int v44_1;
        int v43_1;
        if ((p44 & 33554432) == 0) {
            v44_1 = p43;
            v43_1 = v1_4;
        } else {
            v43_1 = v1_4;
            v44_1 = p17.followFrequency;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_6, v1_7, v1_8, v1_9, v1_10, v1_11, v1_1, v1_2, v1_3, v43_1, v44_1);
    }

    public final int component1()
    {
        return this.chatId;
    }

    public final String component10()
    {
        return this.videoName;
    }

    public final String component11()
    {
        return this.thirdUserId;
    }

    public final String component12()
    {
        return this.thirdUserNickName;
    }

    public final String component13()
    {
        return this.thirdFriendId;
    }

    public final String component14()
    {
        return this.thirdFriendNickName;
    }

    public final String component15()
    {
        return this.comment;
    }

    public final String component16()
    {
        return this.privateReply;
    }

    public final String component17()
    {
        return this.commentReply;
    }

    public final int component18()
    {
        return this.isLike;
    }

    public final int component19()
    {
        return this.isFollow;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final int component20()
    {
        return this.oneClickLeadStatus;
    }

    public final int component21()
    {
        return this.businessToolStatus;
    }

    public final String component22()
    {
        return this.businessToolName;
    }

    public final int component23()
    {
        return this.failuresNumber;
    }

    public final int component24()
    {
        return this.likeFrequency;
    }

    public final int component25()
    {
        return this.replyFrequency;
    }

    public final int component26()
    {
        return this.followFrequency;
    }

    public final String component3()
    {
        return this.id;
    }

    public final String component4()
    {
        return this.taskKey;
    }

    public final String component5()
    {
        return this.msgId;
    }

    public final int component6()
    {
        return this.index;
    }

    public final boolean component7()
    {
        return this.isSend;
    }

    public final int component8()
    {
        return this.sendStatus;
    }

    public final java.util.Date component9()
    {
        return this.updateTime;
    }

    public final com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel copy(int p29, String p30, String p31, String p32, String p33, int p34, boolean p35, int p36, java.util.Date p37, String p38, String p39, String p40, String p41, String p42, String p43, String p44, String p45, int p46, int p47, int p48, int p49, String p50, int p51, int p52, int p53, int p54)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "businessToolName");
        return new com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel(p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel)) {
                if (this.chatId == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).chatId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).taskKey)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).msgId)) {
                                    if (this.index == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).index) {
                                        if (this.isSend == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).isSend) {
                                            if (this.sendStatus == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).sendStatus) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).updateTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoName, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).videoName)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).thirdUserId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).thirdUserNickName)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).thirdFriendId)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).thirdFriendNickName)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).comment)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.privateReply, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).privateReply)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentReply, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).commentReply)) {
                                                                                    if (this.isLike == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).isLike) {
                                                                                        if (this.isFollow == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).isFollow) {
                                                                                            if (this.oneClickLeadStatus == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).oneClickLeadStatus) {
                                                                                                if (this.businessToolStatus == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).businessToolStatus) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessToolName, ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).businessToolName)) {
                                                                                                        if (this.failuresNumber == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).failuresNumber) {
                                                                                                            if (this.likeFrequency == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).likeFrequency) {
                                                                                                                if (this.replyFrequency == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).replyFrequency) {
                                                                                                                    if (this.followFrequency == ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) p5).followFrequency) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getBusinessToolName()
    {
        return this.businessToolName;
    }

    public final int getBusinessToolStatus()
    {
        return this.businessToolStatus;
    }

    public final int getChatId()
    {
        return this.chatId;
    }

    public final String getComment()
    {
        return this.comment;
    }

    public final String getCommentReply()
    {
        return this.commentReply;
    }

    public final int getFailuresNumber()
    {
        return this.failuresNumber;
    }

    public final int getFollowFrequency()
    {
        return this.followFrequency;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final int getLikeFrequency()
    {
        return this.likeFrequency;
    }

    public final String getMsgId()
    {
        return this.msgId;
    }

    public final int getOneClickLeadStatus()
    {
        return this.oneClickLeadStatus;
    }

    public final String getPrivateReply()
    {
        return this.privateReply;
    }

    public final int getReplyFrequency()
    {
        return this.replyFrequency;
    }

    public final int getSendStatus()
    {
        return this.sendStatus;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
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

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getVideoName()
    {
        return this.videoName;
    }

    public int hashCode()
    {
        int v0_21 = ((((((((((Integer.hashCode(this.chatId) * 31) + this.userId.hashCode()) * 31) + this.id.hashCode()) * 31) + this.taskKey.hashCode()) * 31) + this.msgId.hashCode()) * 31) + Integer.hashCode(this.index));
        int v1_21 = this.isSend;
        if (v1_21 != 0) {
            v1_21 = 1;
        }
        int v1_26;
        int v0_27 = (((((v0_21 * 31) + v1_21) * 31) + Integer.hashCode(this.sendStatus)) * 31);
        int v1_24 = this.updateTime;
        int v2 = 0;
        if (v1_24 != 0) {
            v1_26 = v1_24.hashCode();
        } else {
            v1_26 = 0;
        }
        int v1_41;
        int v0_42 = ((((((((((((((v0_27 + v1_26) * 31) + this.videoName.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.comment.hashCode()) * 31);
        int v1_40 = this.privateReply;
        if (v1_40 != 0) {
            v1_41 = v1_40.hashCode();
        } else {
            v1_41 = 0;
        }
        int v0_45 = ((v0_42 + v1_41) * 31);
        int v1_42 = this.commentReply;
        if (v1_42 != 0) {
            v2 = v1_42.hashCode();
        }
        return (((((((((((((((((((v0_45 + v2) * 31) + Integer.hashCode(this.isLike)) * 31) + Integer.hashCode(this.isFollow)) * 31) + Integer.hashCode(this.oneClickLeadStatus)) * 31) + Integer.hashCode(this.businessToolStatus)) * 31) + this.businessToolName.hashCode()) * 31) + Integer.hashCode(this.failuresNumber)) * 31) + Integer.hashCode(this.likeFrequency)) * 31) + Integer.hashCode(this.replyFrequency)) * 31) + Integer.hashCode(this.followFrequency));
    }

    public final int isFollow()
    {
        return this.isFollow;
    }

    public final int isLike()
    {
        return this.isLike;
    }

    public final boolean isSend()
    {
        return this.isSend;
    }

    public final void setBusinessToolName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.businessToolName = p2;
        return;
    }

    public final void setBusinessToolStatus(int p1)
    {
        this.businessToolStatus = p1;
        return;
    }

    public final void setComment(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comment = p2;
        return;
    }

    public final void setCommentReply(String p1)
    {
        this.commentReply = p1;
        return;
    }

    public final void setFailuresNumber(int p1)
    {
        this.failuresNumber = p1;
        return;
    }

    public final void setFollow(int p1)
    {
        this.isFollow = p1;
        return;
    }

    public final void setFollowFrequency(int p1)
    {
        this.followFrequency = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setIndex(int p1)
    {
        this.index = p1;
        return;
    }

    public final void setLike(int p1)
    {
        this.isLike = p1;
        return;
    }

    public final void setLikeFrequency(int p1)
    {
        this.likeFrequency = p1;
        return;
    }

    public final void setMsgId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgId = p2;
        return;
    }

    public final void setOneClickLeadStatus(int p1)
    {
        this.oneClickLeadStatus = p1;
        return;
    }

    public final void setPrivateReply(String p1)
    {
        this.privateReply = p1;
        return;
    }

    public final void setReplyFrequency(int p1)
    {
        this.replyFrequency = p1;
        return;
    }

    public final void setSend(boolean p1)
    {
        this.isSend = p1;
        return;
    }

    public final void setSendStatus(int p1)
    {
        this.sendStatus = p1;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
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

    public final void setUpdateTime(java.util.Date p1)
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

    public final void setVideoName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoName = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.chatId;
        String v2 = this.userId;
        String v3 = this.id;
        String v4 = this.taskKey;
        String v5 = this.msgId;
        int v6 = this.index;
        boolean v7 = this.isSend;
        int v8 = this.sendStatus;
        java.util.Date v9 = this.updateTime;
        String v10 = this.videoName;
        String v11 = this.thirdUserId;
        String v12 = this.thirdUserNickName;
        String v13 = this.thirdFriendId;
        String v14 = this.thirdFriendNickName;
        String v16 = this.comment;
        String v17 = this.privateReply;
        String v18 = this.commentReply;
        int v19 = this.isLike;
        int v20 = this.isFollow;
        int v21 = this.oneClickLeadStatus;
        int v22 = this.businessToolStatus;
        String v23 = this.businessToolName;
        int v24 = this.failuresNumber;
        int v25 = this.likeFrequency;
        int v26 = this.replyFrequency;
        String v15_11 = this.followFrequency;
        String v0_3 = new StringBuilder();
        int v27 = v15_11;
        v0_3.append("TiktokVideoCommentAggregateChatModel(chatId=");
        v0_3.append(v1_0);
        v0_3.append(", userId=");
        v0_3.append(v2);
        v0_3.append(", id=");
        v0_3.append(v3);
        v0_3.append(", taskKey=");
        v0_3.append(v4);
        v0_3.append(", msgId=");
        v0_3.append(v5);
        v0_3.append(", index=");
        v0_3.append(v6);
        v0_3.append(", isSend=");
        v0_3.append(v7);
        v0_3.append(", sendStatus=");
        v0_3.append(v8);
        v0_3.append(", updateTime=");
        v0_3.append(v9);
        v0_3.append(", videoName=");
        v0_3.append(v10);
        v0_3.append(", thirdUserId=");
        v0_3.append(v11);
        v0_3.append(", thirdUserNickName=");
        v0_3.append(v12);
        v0_3.append(", thirdFriendId=");
        v0_3.append(v13);
        v0_3.append(", thirdFriendNickName=");
        v0_3.append(v14);
        v0_3.append(", comment=");
        v0_3.append(v16);
        v0_3.append(", privateReply=");
        v0_3.append(v17);
        v0_3.append(", commentReply=");
        v0_3.append(v18);
        v0_3.append(", isLike=");
        v0_3.append(v19);
        v0_3.append(", isFollow=");
        v0_3.append(v20);
        v0_3.append(", oneClickLeadStatus=");
        v0_3.append(v21);
        v0_3.append(", businessToolStatus=");
        v0_3.append(v22);
        v0_3.append(", businessToolName=");
        v0_3.append(v23);
        v0_3.append(", failuresNumber=");
        v0_3.append(v24);
        v0_3.append(", likeFrequency=");
        v0_3.append(v25);
        v0_3.append(", replyFrequency=");
        v0_3.append(v26);
        v0_3.append(", followFrequency=");
        v0_3.append(v27);
        v0_3.append(")");
        return v0_3.toString();
    }
}

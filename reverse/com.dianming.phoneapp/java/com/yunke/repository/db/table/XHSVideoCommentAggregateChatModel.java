package com.yunke.repository.db.table;
public final class XHSVideoCommentAggregateChatModel {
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
    private String platform;
    private String privateReply;
    private String replyCommentPmContent;
    private int replyCommentPmEnabled;
    private int replyCommentPmType;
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

    public XHSVideoCommentAggregateChatModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073741823, 0);
        return;
    }

    public XHSVideoCommentAggregateChatModel(int p15, String p16, String p17, String p18, String p19, int p20, boolean p21, int p22, java.util.Date p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, int p33, int p34, int p35, String p36, int p37, int p38, int p39, int p40, String p41, int p42, int p43, String p44)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "businessToolName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "replyCommentPmContent");
        this.chatId = p15;
        this.userId = p16;
        this.id = p17;
        this.taskKey = p18;
        this.msgId = p19;
        this.index = p20;
        this.isSend = p21;
        this.sendStatus = p22;
        this.updateTime = p23;
        this.videoName = p24;
        this.thirdUserId = p25;
        this.thirdUserNickName = p26;
        this.thirdFriendId = p27;
        this.thirdFriendNickName = p28;
        this.comment = p29;
        this.privateReply = p30;
        this.commentReply = p31;
        this.isLike = p32;
        this.isFollow = p33;
        this.oneClickLeadStatus = p34;
        this.businessToolStatus = p35;
        this.businessToolName = p36;
        this.failuresNumber = p37;
        this.likeFrequency = p38;
        this.replyFrequency = p39;
        this.followFrequency = p40;
        this.platform = p41;
        this.replyCommentPmEnabled = p42;
        this.replyCommentPmType = p43;
        this.replyCommentPmContent = p44;
        return;
    }

    public synthetic XHSVideoCommentAggregateChatModel(int p32, String p33, String p34, String p35, String p36, int p37, boolean p38, int p39, java.util.Date p40, String p41, String p42, String p43, String p44, String p45, String p46, String p47, String p48, int p49, int p50, int p51, int p52, String p53, int p54, int p55, int p56, int p57, String p58, int p59, int p60, String p61, int p62, kotlin.jvm.internal.DefaultConstructorMarker p63)
    {
        String v1_1;
        if ((p62 & 1) == 0) {
            v1_1 = p32;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p62 & 2) == 0) {
            v3_1 = p33;
        } else {
            v3_1 = "";
        }
        String v5_1;
        if ((p62 & 4) == 0) {
            v5_1 = p34;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p62 & 8) == 0) {
            v6_1 = p35;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p62 & 16) == 0) {
            v7_1 = p36;
        } else {
            v7_1 = "";
        }
        int v8_1;
        if ((p62 & 32) == 0) {
            v8_1 = p37;
        } else {
            v8_1 = 0;
        }
        boolean v9_1;
        if ((p62 & 64) == 0) {
            v9_1 = p38;
        } else {
            v9_1 = 0;
        }
        int v10_1;
        if ((p62 & 128) == 0) {
            v10_1 = p39;
        } else {
            v10_1 = 0;
        }
        java.util.Date v11_1;
        if ((p62 & 256) == 0) {
            v11_1 = p40;
        } else {
            v11_1 = new java.util.Date();
        }
        String v12_1;
        if ((p62 & 512) == 0) {
            v12_1 = p41;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p62 & 1024) == 0) {
            v13_1 = p42;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p62 & 2048) == 0) {
            v14_1 = p43;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p62 & 4096) == 0) {
            v15_1 = p44;
        } else {
            v15_1 = "";
        }
        String v2_1;
        if ((p62 & 8192) == 0) {
            v2_1 = p45;
        } else {
            v2_1 = "";
        }
        String v1_3;
        if ((p62 & 16384) == 0) {
            v1_3 = p46;
        } else {
            v1_3 = "";
        }
        String v16_2;
        String v17 = 0;
        if ((p62 & 32768) == 0) {
            v16_2 = p47;
        } else {
            v16_2 = 0;
        }
        if ((p62 & 65536) == 0) {
            v17 = p48;
        }
        int v18_4;
        if ((p62 & 131072) == 0) {
            v18_4 = p49;
        } else {
            v18_4 = 0;
        }
        int v19_2;
        if ((p62 & 262144) == 0) {
            v19_2 = p50;
        } else {
            v19_2 = 0;
        }
        int v20_2;
        if ((p62 & 524288) == 0) {
            v20_2 = p51;
        } else {
            v20_2 = 0;
        }
        int v21_2;
        if ((p62 & 1048576) == 0) {
            v21_2 = p52;
        } else {
            v21_2 = 0;
        }
        String v22_2;
        if ((p62 & 2097152) == 0) {
            v22_2 = p53;
        } else {
            v22_2 = "";
        }
        int v23_1;
        if ((p62 & 4194304) == 0) {
            v23_1 = p54;
        } else {
            v23_1 = 0;
        }
        int v24_2;
        if ((p62 & 8388608) == 0) {
            v24_2 = p55;
        } else {
            v24_2 = 2;
        }
        int v25_2;
        if ((p62 & 16777216) == 0) {
            v25_2 = p56;
        } else {
            v25_2 = 1;
        }
        int v26_2;
        if ((p62 & 33554432) == 0) {
            v26_2 = p57;
        } else {
            v26_2 = 3;
        }
        String v27_2;
        if ((p62 & 67108864) == 0) {
            v27_2 = p58;
        } else {
            v27_2 = "xhs";
        }
        int v28_2;
        if ((p62 & 134217728) == 0) {
            v28_2 = p59;
        } else {
            v28_2 = 0;
        }
        int v29_2;
        if ((p62 & 268435456) == 0) {
            v29_2 = p60;
        } else {
            v29_2 = 0;
        }
        String v62_1;
        if ((p62 & 536870912) == 0) {
            v62_1 = p61;
        } else {
            v62_1 = "";
        }
        this(v1_1, v3_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v1_3, v16_2, v17, v18_4, v19_2, v20_2, v21_2, v22_2, v23_1, v24_2, v25_2, v26_2, v27_2, v28_2, v29_2, v62_1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel copy$default(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel p17, int p18, String p19, String p20, String p21, String p22, int p23, boolean p24, int p25, java.util.Date p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, int p35, int p36, int p37, int p38, String p39, int p40, int p41, int p42, int p43, String p44, int p45, int p46, String p47, int p48, Object p49)
    {
        String v2_1;
        if ((p48 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.chatId;
        }
        String v3_1;
        if ((p48 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.userId;
        }
        String v4_1;
        if ((p48 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.id;
        }
        String v5_1;
        if ((p48 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.taskKey;
        }
        String v6_1;
        if ((p48 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.msgId;
        }
        int v7_1;
        if ((p48 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.index;
        }
        boolean v8_1;
        if ((p48 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.isSend;
        }
        int v9_1;
        if ((p48 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.sendStatus;
        }
        java.util.Date v10_1;
        if ((p48 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.updateTime;
        }
        String v11_1;
        if ((p48 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.videoName;
        }
        String v12_1;
        if ((p48 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.thirdUserId;
        }
        String v13_1;
        if ((p48 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.thirdUserNickName;
        }
        String v14_1;
        if ((p48 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.thirdFriendId;
        }
        String v15_1;
        if ((p48 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.thirdFriendNickName;
        }
        String v2_3;
        if ((p48 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.comment;
        }
        String v1_10;
        if ((p48 & 32768) == 0) {
            v1_10 = p33;
        } else {
            v1_10 = p17.privateReply;
        }
        String v1_11;
        if ((p48 & 65536) == 0) {
            v1_11 = p34;
        } else {
            v1_11 = p17.commentReply;
        }
        String v1_12;
        if ((p48 & 131072) == 0) {
            v1_12 = p35;
        } else {
            v1_12 = p17.isLike;
        }
        String v1_13;
        if ((p48 & 262144) == 0) {
            v1_13 = p36;
        } else {
            v1_13 = p17.isFollow;
        }
        String v1_14;
        if ((p48 & 524288) == 0) {
            v1_14 = p37;
        } else {
            v1_14 = p17.oneClickLeadStatus;
        }
        String v1_15;
        if ((p48 & 1048576) == 0) {
            v1_15 = p38;
        } else {
            v1_15 = p17.businessToolStatus;
        }
        String v1_1;
        if ((p48 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.businessToolName;
        }
        String v1_2;
        if ((p48 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.failuresNumber;
        }
        String v1_3;
        if ((p48 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.likeFrequency;
        }
        String v1_4;
        if ((p48 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.replyFrequency;
        }
        String v1_5;
        if ((p48 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.followFrequency;
        }
        String v1_6;
        if ((p48 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.platform;
        }
        String v1_7;
        if ((p48 & 134217728) == 0) {
            v1_7 = p45;
        } else {
            v1_7 = p17.replyCommentPmEnabled;
        }
        String v1_8;
        if ((p48 & 268435456) == 0) {
            v1_8 = p46;
        } else {
            v1_8 = p17.replyCommentPmType;
        }
        int v48_1;
        String v47_1;
        if ((p48 & 536870912) == 0) {
            v48_1 = p47;
            v47_1 = v1_8;
        } else {
            v47_1 = v1_8;
            v48_1 = p17.replyCommentPmContent;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v47_1, v48_1);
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

    public final String component27()
    {
        return this.platform;
    }

    public final int component28()
    {
        return this.replyCommentPmEnabled;
    }

    public final int component29()
    {
        return this.replyCommentPmType;
    }

    public final String component3()
    {
        return this.id;
    }

    public final String component30()
    {
        return this.replyCommentPmContent;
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

    public final com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel copy(int p33, String p34, String p35, String p36, String p37, int p38, boolean p39, int p40, java.util.Date p41, String p42, String p43, String p44, String p45, String p46, String p47, String p48, String p49, int p50, int p51, int p52, int p53, String p54, int p55, int p56, int p57, int p58, String p59, int p60, int p61, String p62)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "businessToolName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p59, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p62, "replyCommentPmContent");
        return new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p60, p61, p62);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel)) {
                if (this.chatId == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).chatId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).taskKey)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).msgId)) {
                                    if (this.index == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).index) {
                                        if (this.isSend == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).isSend) {
                                            if (this.sendStatus == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).sendStatus) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).updateTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoName, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).videoName)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).thirdUserId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).thirdUserNickName)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).thirdFriendId)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).thirdFriendNickName)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).comment)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.privateReply, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).privateReply)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentReply, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).commentReply)) {
                                                                                    if (this.isLike == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).isLike) {
                                                                                        if (this.isFollow == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).isFollow) {
                                                                                            if (this.oneClickLeadStatus == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).oneClickLeadStatus) {
                                                                                                if (this.businessToolStatus == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).businessToolStatus) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessToolName, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).businessToolName)) {
                                                                                                        if (this.failuresNumber == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).failuresNumber) {
                                                                                                            if (this.likeFrequency == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).likeFrequency) {
                                                                                                                if (this.replyFrequency == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).replyFrequency) {
                                                                                                                    if (this.followFrequency == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).followFrequency) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).platform)) {
                                                                                                                            if (this.replyCommentPmEnabled == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).replyCommentPmEnabled) {
                                                                                                                                if (this.replyCommentPmType == ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).replyCommentPmType) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyCommentPmContent, ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) p5).replyCommentPmContent)) {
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

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getPrivateReply()
    {
        return this.privateReply;
    }

    public final String getReplyCommentPmContent()
    {
        return this.replyCommentPmContent;
    }

    public final int getReplyCommentPmEnabled()
    {
        return this.replyCommentPmEnabled;
    }

    public final int getReplyCommentPmType()
    {
        return this.replyCommentPmType;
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
        int v0_29 = ((((((((((Integer.hashCode(this.chatId) * 31) + this.userId.hashCode()) * 31) + this.id.hashCode()) * 31) + this.taskKey.hashCode()) * 31) + this.msgId.hashCode()) * 31) + Integer.hashCode(this.index));
        int v1_29 = this.isSend;
        if (v1_29 != 0) {
            v1_29 = 1;
        }
        int v1_34;
        int v0_35 = (((((v0_29 * 31) + v1_29) * 31) + Integer.hashCode(this.sendStatus)) * 31);
        int v1_32 = this.updateTime;
        int v2 = 0;
        if (v1_32 != 0) {
            v1_34 = v1_32.hashCode();
        } else {
            v1_34 = 0;
        }
        int v1_49;
        int v0_50 = ((((((((((((((v0_35 + v1_34) * 31) + this.videoName.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.comment.hashCode()) * 31);
        int v1_48 = this.privateReply;
        if (v1_48 != 0) {
            v1_49 = v1_48.hashCode();
        } else {
            v1_49 = 0;
        }
        int v0_53 = ((v0_50 + v1_49) * 31);
        int v1_50 = this.commentReply;
        if (v1_50 != 0) {
            v2 = v1_50.hashCode();
        }
        return (((((((((((((((((((((((((((v0_53 + v2) * 31) + Integer.hashCode(this.isLike)) * 31) + Integer.hashCode(this.isFollow)) * 31) + Integer.hashCode(this.oneClickLeadStatus)) * 31) + Integer.hashCode(this.businessToolStatus)) * 31) + this.businessToolName.hashCode()) * 31) + Integer.hashCode(this.failuresNumber)) * 31) + Integer.hashCode(this.likeFrequency)) * 31) + Integer.hashCode(this.replyFrequency)) * 31) + Integer.hashCode(this.followFrequency)) * 31) + this.platform.hashCode()) * 31) + Integer.hashCode(this.replyCommentPmEnabled)) * 31) + Integer.hashCode(this.replyCommentPmType)) * 31) + this.replyCommentPmContent.hashCode());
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

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setPrivateReply(String p1)
    {
        this.privateReply = p1;
        return;
    }

    public final void setReplyCommentPmContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyCommentPmContent = p2;
        return;
    }

    public final void setReplyCommentPmEnabled(int p1)
    {
        this.replyCommentPmEnabled = p1;
        return;
    }

    public final void setReplyCommentPmType(int p1)
    {
        this.replyCommentPmType = p1;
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
        int v27 = this.followFrequency;
        String v28 = this.platform;
        int v29 = this.replyCommentPmEnabled;
        int v30 = this.replyCommentPmType;
        String v15_15 = this.replyCommentPmContent;
        String v0_3 = new StringBuilder();
        String v31 = v15_15;
        v0_3.append("XHSVideoCommentAggregateChatModel(chatId=");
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
        v0_3.append(", platform=");
        v0_3.append(v28);
        v0_3.append(", replyCommentPmEnabled=");
        v0_3.append(v29);
        v0_3.append(", replyCommentPmType=");
        v0_3.append(v30);
        v0_3.append(", replyCommentPmContent=");
        v0_3.append(v31);
        v0_3.append(")");
        return v0_3.toString();
    }
}

package com.yunke.repository.model;
public final class TiktokGrowUpLookVideoHistoryModel {
    private String batchId;
    private String collectNumber;
    private int collection;
    private String commentNumber;
    private String createTime;
    private String endTime;
    private String followTime;
    private String id;
    private boolean isOpenFollowType;
    private boolean isOpenPrivateMsgType;
    private int isReply;
    private String key;
    private int like;
    private String likeNumber;
    private String platform;
    private String publicationTime;
    private String publisher;
    private String reply;
    private String sendPrivateMsgMsg;
    private String sendPrivateMsgTime;
    private String startTime;
    private String title;
    private int type;

    public TiktokGrowUpLookVideoHistoryModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
        return;
    }

    public TiktokGrowUpLookVideoHistoryModel(String p17, String p18, String p19, int p20, String p21, String p22, String p23, String p24, int p25, int p26, int p27, String p28, String p29, String p30, String p31, boolean p32, String p33, boolean p34, String p35, String p36, String p37, String p38, String p39)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "publisher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "followTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "sendPrivateMsgTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "sendPrivateMsgMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "likeNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "collectNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "commentNumber");
        com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v0_17 = ;
v0_17.id = p17;
        v0_17.batchId = p18;
        v0_17.platform = p19;
        v0_17.type = p20;
        v0_17.key = p21;
        v0_17.publisher = p22;
        v0_17.title = p23;
        v0_17.publicationTime = p24;
        v0_17.like = p25;
        v0_17.collection = p26;
        v0_17.isReply = p27;
        v0_17.reply = p28;
        v0_17.startTime = p29;
        v0_17.endTime = p30;
        v0_17.createTime = p31;
        v0_17.isOpenFollowType = p32;
        v0_17.followTime = p33;
        v0_17.isOpenPrivateMsgType = p34;
        v0_17.sendPrivateMsgTime = p35;
        v0_17.sendPrivateMsgMsg = p36;
        v0_17.likeNumber = p37;
        v0_17.collectNumber = p38;
        v0_17.commentNumber = p39;
        return;
    }

    public synthetic TiktokGrowUpLookVideoHistoryModel(String p25, String p26, String p27, int p28, String p29, String p30, String p31, String p32, int p33, int p34, int p35, String p36, String p37, String p38, String p39, boolean p40, String p41, boolean p42, String p43, String p44, String p45, String p46, String p47, int p48, kotlin.jvm.internal.DefaultConstructorMarker p49)
    {
        String v1_1;
        String v2 = "";
        if ((p48 & 1) == 0) {
            v1_1 = p25;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p48 & 2) == 0) {
            v3_1 = p26;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p48 & 4) == 0) {
            v4_1 = p27;
        } else {
            v4_1 = "";
        }
        int v5_1;
        if ((p48 & 8) == 0) {
            v5_1 = p28;
        } else {
            v5_1 = 1;
        }
        String v6_1;
        if ((p48 & 16) == 0) {
            v6_1 = p29;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p48 & 32) == 0) {
            v7_1 = p30;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p48 & 64) == 0) {
            v8_1 = p31;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p48 & 128) == 0) {
            v9_1 = p32;
        } else {
            v9_1 = "";
        }
        int v10_1;
        if ((p48 & 256) == 0) {
            v10_1 = p33;
        } else {
            v10_1 = 0;
        }
        int v12_1;
        if ((p48 & 512) == 0) {
            v12_1 = p34;
        } else {
            v12_1 = 0;
        }
        int v13_1;
        if ((p48 & 1024) == 0) {
            v13_1 = p35;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p48 & 2048) == 0) {
            v14_1 = p36;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p48 & 4096) == 0) {
            v15_1 = p37;
        } else {
            v15_1 = "";
        }
        String v11_1;
        if ((p48 & 8192) == 0) {
            v11_1 = p38;
        } else {
            v11_1 = "";
        }
        String v1_3;
        if ((p48 & 16384) == 0) {
            v1_3 = p39;
        } else {
            v1_3 = "";
        }
        boolean v16_2;
        if ((p48 & 32768) == 0) {
            v16_2 = p40;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p48 & 65536) == 0) {
            v17_2 = p41;
        } else {
            v17_2 = "";
        }
        boolean v18_2;
        if ((p48 & 131072) == 0) {
            v18_2 = p42;
        } else {
            v18_2 = 0;
        }
        String v19_2;
        if ((p48 & 262144) == 0) {
            v19_2 = p43;
        } else {
            v19_2 = "";
        }
        if ((p48 & 524288) == 0) {
            v2 = p44;
        }
        String v20_4;
        if ((p48 & 1048576) == 0) {
            v20_4 = p45;
        } else {
            v20_4 = "0";
        }
        String v22_2;
        if ((p48 & 2097152) == 0) {
            v22_2 = p46;
        } else {
            v22_2 = "0";
        }
        String v48_1;
        if ((p48 & 4194304) == 0) {
            v48_1 = p47;
        } else {
            v48_1 = "0";
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v12_1, v13_1, v14_1, v15_1, v11_1, v1_3, v16_2, v17_2, v18_2, v19_2, v2, v20_4, v22_2, v48_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel copy$default(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p17, String p18, String p19, String p20, int p21, String p22, String p23, String p24, String p25, int p26, int p27, int p28, String p29, String p30, String p31, String p32, boolean p33, String p34, boolean p35, String p36, String p37, String p38, String p39, String p40, int p41, Object p42)
    {
        String v2_1;
        if ((p41 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p41 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.batchId;
        }
        String v4_1;
        if ((p41 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.platform;
        }
        int v5_1;
        if ((p41 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.type;
        }
        String v6_1;
        if ((p41 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.key;
        }
        String v7_1;
        if ((p41 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.publisher;
        }
        String v8_1;
        if ((p41 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.title;
        }
        String v9_1;
        if ((p41 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.publicationTime;
        }
        int v10_1;
        if ((p41 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.like;
        }
        int v11_1;
        if ((p41 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.collection;
        }
        int v12_1;
        if ((p41 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isReply;
        }
        String v13_1;
        if ((p41 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.reply;
        }
        String v14_1;
        if ((p41 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.startTime;
        }
        String v15_1;
        if ((p41 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.endTime;
        }
        String v2_3;
        if ((p41 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.createTime;
        }
        String v1_3;
        if ((p41 & 32768) == 0) {
            v1_3 = p33;
        } else {
            v1_3 = p17.isOpenFollowType;
        }
        String v1_4;
        if ((p41 & 65536) == 0) {
            v1_4 = p34;
        } else {
            v1_4 = p17.followTime;
        }
        String v1_5;
        if ((p41 & 131072) == 0) {
            v1_5 = p35;
        } else {
            v1_5 = p17.isOpenPrivateMsgType;
        }
        String v1_6;
        if ((p41 & 262144) == 0) {
            v1_6 = p36;
        } else {
            v1_6 = p17.sendPrivateMsgTime;
        }
        String v1_7;
        if ((p41 & 524288) == 0) {
            v1_7 = p37;
        } else {
            v1_7 = p17.sendPrivateMsgMsg;
        }
        String v1_8;
        if ((p41 & 1048576) == 0) {
            v1_8 = p38;
        } else {
            v1_8 = p17.likeNumber;
        }
        String v1_1;
        if ((p41 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.collectNumber;
        }
        String v40_1;
        String v41_1;
        if ((p41 & 4194304) == 0) {
            v41_1 = p40;
            v40_1 = v1_1;
        } else {
            v40_1 = v1_1;
            v41_1 = p17.commentNumber;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v40_1, v41_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.collection;
    }

    public final int component11()
    {
        return this.isReply;
    }

    public final String component12()
    {
        return this.reply;
    }

    public final String component13()
    {
        return this.startTime;
    }

    public final String component14()
    {
        return this.endTime;
    }

    public final String component15()
    {
        return this.createTime;
    }

    public final boolean component16()
    {
        return this.isOpenFollowType;
    }

    public final String component17()
    {
        return this.followTime;
    }

    public final boolean component18()
    {
        return this.isOpenPrivateMsgType;
    }

    public final String component19()
    {
        return this.sendPrivateMsgTime;
    }

    public final String component2()
    {
        return this.batchId;
    }

    public final String component20()
    {
        return this.sendPrivateMsgMsg;
    }

    public final String component21()
    {
        return this.likeNumber;
    }

    public final String component22()
    {
        return this.collectNumber;
    }

    public final String component23()
    {
        return this.commentNumber;
    }

    public final String component3()
    {
        return this.platform;
    }

    public final int component4()
    {
        return this.type;
    }

    public final String component5()
    {
        return this.key;
    }

    public final String component6()
    {
        return this.publisher;
    }

    public final String component7()
    {
        return this.title;
    }

    public final String component8()
    {
        return this.publicationTime;
    }

    public final int component9()
    {
        return this.like;
    }

    public final com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel copy(String p26, String p27, String p28, int p29, String p30, String p31, String p32, String p33, int p34, int p35, int p36, String p37, String p38, String p39, String p40, boolean p41, String p42, boolean p43, String p44, String p45, String p46, String p47, String p48)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "publisher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "followTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "sendPrivateMsgTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "sendPrivateMsgMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "likeNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "collectNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "commentNumber");
        return new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).batchId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).platform)) {
                            if (this.type == ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).type) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).key)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.publisher, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).publisher)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).title)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.publicationTime, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).publicationTime)) {
                                                if (this.like == ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).like) {
                                                    if (this.collection == ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).collection) {
                                                        if (this.isReply == ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).isReply) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).reply)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).startTime)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).endTime)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).createTime)) {
                                                                            if (this.isOpenFollowType == ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).isOpenFollowType) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.followTime, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).followTime)) {
                                                                                    if (this.isOpenPrivateMsgType == ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).isOpenPrivateMsgType) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendPrivateMsgTime, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).sendPrivateMsgTime)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendPrivateMsgMsg, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).sendPrivateMsgMsg)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeNumber, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).likeNumber)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.collectNumber, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).collectNumber)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentNumber, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) p5).commentNumber)) {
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
            return 1;
        }
    }

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final String getCollectNumber()
    {
        return this.collectNumber;
    }

    public final int getCollection()
    {
        return this.collection;
    }

    public final String getCommentNumber()
    {
        return this.commentNumber;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final String getFollowTime()
    {
        return this.followTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final int getLike()
    {
        return this.like;
    }

    public final String getLikeNumber()
    {
        return this.likeNumber;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getPublicationTime()
    {
        return this.publicationTime;
    }

    public final String getPublisher()
    {
        return this.publisher;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final String getSendPrivateMsgMsg()
    {
        return this.sendPrivateMsgMsg;
    }

    public final String getSendPrivateMsgTime()
    {
        return this.sendPrivateMsgTime;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_33 = ((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.batchId.hashCode()) * 31) + this.platform.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.key.hashCode()) * 31) + this.publisher.hashCode()) * 31) + this.title.hashCode()) * 31) + this.publicationTime.hashCode()) * 31) + Integer.hashCode(this.like)) * 31) + Integer.hashCode(this.collection)) * 31) + Integer.hashCode(this.isReply)) * 31) + this.reply.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.createTime.hashCode());
        int v1_33 = this.isOpenFollowType;
        boolean v2 = 1;
        if (v1_33 != 0) {
            v1_33 = 1;
        }
        int v0_38 = ((((v0_33 * 31) + v1_33) * 31) + this.followTime.hashCode());
        int v1_36 = this.isOpenPrivateMsgType;
        if (v1_36 == 0) {
            v2 = v1_36;
        }
        return ((((((((((((v0_38 * 31) + v2) * 31) + this.sendPrivateMsgTime.hashCode()) * 31) + this.sendPrivateMsgMsg.hashCode()) * 31) + this.likeNumber.hashCode()) * 31) + this.collectNumber.hashCode()) * 31) + this.commentNumber.hashCode());
    }

    public final boolean isOpenFollowType()
    {
        return this.isOpenFollowType;
    }

    public final boolean isOpenPrivateMsgType()
    {
        return this.isOpenPrivateMsgType;
    }

    public final int isReply()
    {
        return this.isReply;
    }

    public final void setBatchId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.batchId = p2;
        return;
    }

    public final void setCollectNumber(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.collectNumber = p2;
        return;
    }

    public final void setCollection(int p1)
    {
        this.collection = p1;
        return;
    }

    public final void setCommentNumber(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentNumber = p2;
        return;
    }

    public final void setCreateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createTime = p2;
        return;
    }

    public final void setEndTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.endTime = p2;
        return;
    }

    public final void setFollowTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.followTime = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public final void setLike(int p1)
    {
        this.like = p1;
        return;
    }

    public final void setLikeNumber(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.likeNumber = p2;
        return;
    }

    public final void setOpenFollowType(boolean p1)
    {
        this.isOpenFollowType = p1;
        return;
    }

    public final void setOpenPrivateMsgType(boolean p1)
    {
        this.isOpenPrivateMsgType = p1;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setPublicationTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.publicationTime = p2;
        return;
    }

    public final void setPublisher(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.publisher = p2;
        return;
    }

    public final void setReply(int p1)
    {
        this.isReply = p1;
        return;
    }

    public final void setReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reply = p2;
        return;
    }

    public final void setSendPrivateMsgMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendPrivateMsgMsg = p2;
        return;
    }

    public final void setSendPrivateMsgTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendPrivateMsgTime = p2;
        return;
    }

    public final void setStartTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.startTime = p2;
        return;
    }

    public final void setTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.title = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.batchId;
        String v3 = this.platform;
        int v4 = this.type;
        String v5 = this.key;
        String v6 = this.publisher;
        String v7 = this.title;
        String v8 = this.publicationTime;
        int v9 = this.like;
        int v10 = this.collection;
        int v11 = this.isReply;
        String v12 = this.reply;
        String v13 = this.startTime;
        String v14 = this.endTime;
        String v16 = this.createTime;
        boolean v17 = this.isOpenFollowType;
        String v18 = this.followTime;
        boolean v19 = this.isOpenPrivateMsgType;
        String v20 = this.sendPrivateMsgTime;
        String v21 = this.sendPrivateMsgMsg;
        String v22 = this.likeNumber;
        String v23 = this.collectNumber;
        String v15_8 = this.commentNumber;
        String v0_3 = new StringBuilder();
        String v24 = v15_8;
        v0_3.append("TiktokGrowUpLookVideoHistoryModel(id=");
        v0_3.append(v1_0);
        v0_3.append(", batchId=");
        v0_3.append(v2);
        v0_3.append(", platform=");
        v0_3.append(v3);
        v0_3.append(", type=");
        v0_3.append(v4);
        v0_3.append(", key=");
        v0_3.append(v5);
        v0_3.append(", publisher=");
        v0_3.append(v6);
        v0_3.append(", title=");
        v0_3.append(v7);
        v0_3.append(", publicationTime=");
        v0_3.append(v8);
        v0_3.append(", like=");
        v0_3.append(v9);
        v0_3.append(", collection=");
        v0_3.append(v10);
        v0_3.append(", isReply=");
        v0_3.append(v11);
        v0_3.append(", reply=");
        v0_3.append(v12);
        v0_3.append(", startTime=");
        v0_3.append(v13);
        v0_3.append(", endTime=");
        v0_3.append(v14);
        v0_3.append(", createTime=");
        v0_3.append(v16);
        v0_3.append(", isOpenFollowType=");
        v0_3.append(v17);
        v0_3.append(", followTime=");
        v0_3.append(v18);
        v0_3.append(", isOpenPrivateMsgType=");
        v0_3.append(v19);
        v0_3.append(", sendPrivateMsgTime=");
        v0_3.append(v20);
        v0_3.append(", sendPrivateMsgMsg=");
        v0_3.append(v21);
        v0_3.append(", likeNumber=");
        v0_3.append(v22);
        v0_3.append(", collectNumber=");
        v0_3.append(v23);
        v0_3.append(", commentNumber=");
        v0_3.append(v24);
        v0_3.append(")");
        return v0_3.toString();
    }
}

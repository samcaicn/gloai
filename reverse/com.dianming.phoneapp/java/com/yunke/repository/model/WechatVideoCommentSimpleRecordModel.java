package com.yunke.repository.model;
public final class WechatVideoCommentSimpleRecordModel {
    private String comment;
    private String platform;
    private String taskKey;
    private String taskType;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private String videoName;
    private String videoOwnerNickName;

    public WechatVideoCommentSimpleRecordModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public WechatVideoCommentSimpleRecordModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "videoOwnerNickName");
        this.platform = p2;
        this.videoName = p3;
        this.thirdUserId = p4;
        this.thirdUserNickName = p5;
        this.thirdFriendId = p6;
        this.thirdFriendNickName = p7;
        this.comment = p8;
        this.taskKey = p9;
        this.taskType = p10;
        this.videoOwnerNickName = p11;
        return;
    }

    public synthetic WechatVideoCommentSimpleRecordModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p2 = "wechat";
        }
        if ((p12 & 2) != 0) {
            p3 = "";
        }
        if ((p12 & 4) != 0) {
            p4 = "";
        }
        if ((p12 & 8) != 0) {
            p5 = "";
        }
        if ((p12 & 16) != 0) {
            p6 = "";
        }
        if ((p12 & 32) != 0) {
            p7 = "";
        }
        if ((p12 & 64) != 0) {
            p8 = "";
        }
        if ((p12 & 128) != 0) {
            p9 = "";
        }
        if ((p12 & 256) != 0) {
            p10 = "";
        }
        String v8_1;
        String v10_1;
        String v7_1;
        String v11_1;
        String v12_2;
        String v4_1;
        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v5_1;
        String v13_8;
        String v9_1;
        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_1;
        String v6_1;
        if ((p12 & 512) == 0) {
            v13_8 = p11;
            v12_2 = p10;
            v10_1 = p8;
            v11_1 = p9;
            v8_1 = p6;
            v9_1 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        } else {
            v13_8 = "";
            v11_1 = p9;
            v12_2 = p10;
            v9_1 = p7;
            v10_1 = p8;
            v7_1 = p5;
            v8_1 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        }
        v3_1(v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_2, v13_8);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatVideoCommentSimpleRecordModel copy$default(com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.platform;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.videoName;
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
            p7 = p0.comment;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.taskKey;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.taskType;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.videoOwnerNickName;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final String component10()
    {
        return this.videoOwnerNickName;
    }

    public final String component2()
    {
        return this.videoName;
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

    public final String component7()
    {
        return this.comment;
    }

    public final String component8()
    {
        return this.taskKey;
    }

    public final String component9()
    {
        return this.taskType;
    }

    public final com.yunke.repository.model.WechatVideoCommentSimpleRecordModel copy(String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "videoOwnerNickName");
        return new com.yunke.repository.model.WechatVideoCommentSimpleRecordModel(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatVideoCommentSimpleRecordModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).platform)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoName, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).videoName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).thirdUserId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).thirdUserNickName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).thirdFriendId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).thirdFriendNickName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).comment)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).taskKey)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).taskType)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoOwnerNickName, ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) p5).videoOwnerNickName)) {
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

    public final String getComment()
    {
        return this.comment;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskType()
    {
        return this.taskType;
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

    public final String getVideoName()
    {
        return this.videoName;
    }

    public final String getVideoOwnerNickName()
    {
        return this.videoOwnerNickName;
    }

    public int hashCode()
    {
        return ((((((((((((((((((this.platform.hashCode() * 31) + this.videoName.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.comment.hashCode()) * 31) + this.taskKey.hashCode()) * 31) + this.taskType.hashCode()) * 31) + this.videoOwnerNickName.hashCode());
    }

    public final void setComment(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comment = p2;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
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

    public final void setVideoName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoName = p2;
        return;
    }

    public final void setVideoOwnerNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoOwnerNickName = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.platform;
        String v1 = this.videoName;
        String v2 = this.thirdUserId;
        String v3 = this.thirdUserNickName;
        String v4 = this.thirdFriendId;
        String v5 = this.thirdFriendNickName;
        String v6 = this.comment;
        String v7 = this.taskKey;
        String v8 = this.taskType;
        String v9 = this.videoOwnerNickName;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("WechatVideoCommentSimpleRecordModel(platform=");
        v10_1.append(v0_0);
        v10_1.append(", videoName=");
        v10_1.append(v1);
        v10_1.append(", thirdUserId=");
        v10_1.append(v2);
        v10_1.append(", thirdUserNickName=");
        v10_1.append(v3);
        v10_1.append(", thirdFriendId=");
        v10_1.append(v4);
        v10_1.append(", thirdFriendNickName=");
        v10_1.append(v5);
        v10_1.append(", comment=");
        v10_1.append(v6);
        v10_1.append(", taskKey=");
        v10_1.append(v7);
        v10_1.append(", taskType=");
        v10_1.append(v8);
        v10_1.append(", videoOwnerNickName=");
        v10_1.append(v9);
        v10_1.append(")");
        return v10_1.toString();
    }
}

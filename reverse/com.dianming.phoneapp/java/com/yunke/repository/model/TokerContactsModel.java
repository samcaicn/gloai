package com.yunke.repository.model;
public final class TokerContactsModel {
    private String avatar;
    private String comment;
    private String commentTime;
    private int customerType;
    private String directMsg;
    private String directMsgTime;
    private boolean follow;
    private String followTime;
    private String follower;
    private String following;
    private String keywords;
    private String labels;
    private String like;
    private String nickName;
    private String reply;
    private String replyTime;
    private String thirdUserId;

    public TokerContactsModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        return;
    }

    public TokerContactsModel(int p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, boolean p32, String p33)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "like");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "following");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "commentTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "replyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "directMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "directMsgTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "followTime");
        com.yunke.repository.model.TokerContactsModel v0_15 = ;
v0_15.customerType = p17;
        v0_15.thirdUserId = p18;
        v0_15.nickName = p19;
        v0_15.avatar = p20;
        v0_15.like = p21;
        v0_15.following = p22;
        v0_15.follower = p23;
        v0_15.labels = p24;
        v0_15.comment = p25;
        v0_15.commentTime = p26;
        v0_15.keywords = p27;
        v0_15.reply = p28;
        v0_15.replyTime = p29;
        v0_15.directMsg = p30;
        v0_15.directMsgTime = p31;
        v0_15.follow = p32;
        v0_15.followTime = p33;
        return;
    }

    public synthetic TokerContactsModel(int p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, boolean p34, String p35, int p36, kotlin.jvm.internal.DefaultConstructorMarker p37)
    {
        String v1_1;
        if ((p36 & 1) == 0) {
            v1_1 = p19;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p20;
        } else {
            v3_1 = "";
        }
        String v5_1;
        if ((p36 & 4) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p36 & 8) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = "";
        }
        String v7_1;
        String v8 = "0";
        if ((p36 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = "0";
        }
        String v9_1;
        if ((p36 & 32) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = "0";
        }
        if ((p36 & 64) == 0) {
            v8 = p25;
        }
        String v10_2;
        if ((p36 & 128) == 0) {
            v10_2 = p26;
        } else {
            v10_2 = "";
        }
        String v11_1;
        if ((p36 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p36 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p36 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p36 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p36 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = "";
        }
        String v2_1;
        if ((p36 & 8192) == 0) {
            v2_1 = p32;
        } else {
            v2_1 = "";
        }
        String v1_3;
        if ((p36 & 16384) == 0) {
            v1_3 = p33;
        } else {
            v1_3 = "";
        }
        boolean v16_2;
        if ((p36 & 32768) == 0) {
            v16_2 = p34;
        } else {
            v16_2 = 0;
        }
        String v36_1;
        if ((p36 & 65536) == 0) {
            v36_1 = p35;
        } else {
            v36_1 = "";
        }
        this(v1_1, v3_1, v5_1, v6_1, v7_1, v9_1, v8, v10_2, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v1_3, v16_2, v36_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerContactsModel copy$default(com.yunke.repository.model.TokerContactsModel p17, int p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, boolean p33, String p34, int p35, Object p36)
    {
        String v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.customerType;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.thirdUserId;
        }
        String v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.nickName;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.avatar;
        }
        String v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.like;
        }
        String v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.following;
        }
        String v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.follower;
        }
        String v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.labels;
        }
        String v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.comment;
        }
        String v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.commentTime;
        }
        String v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.keywords;
        }
        String v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.reply;
        }
        String v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.replyTime;
        }
        String v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.directMsg;
        }
        String v2_3;
        com.yunke.repository.model.TokerContactsModel v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.directMsgTime;
        }
        String v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.follow;
        }
        String v20_1;
        String v32_1;
        String v25_1;
        String v21_1;
        com.yunke.repository.model.TokerContactsModel v18_1;
        String v33_1;
        String v26_1;
        String v22_1;
        String v34_1;
        String v27_1;
        String v30_1;
        String v23_1;
        com.yunke.repository.model.TokerContactsModel v19_1;
        boolean v35_1;
        String v28_1;
        String v31_1;
        String v24_1;
        String v29_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.followTime;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final int component1()
    {
        return this.customerType;
    }

    public final String component10()
    {
        return this.commentTime;
    }

    public final String component11()
    {
        return this.keywords;
    }

    public final String component12()
    {
        return this.reply;
    }

    public final String component13()
    {
        return this.replyTime;
    }

    public final String component14()
    {
        return this.directMsg;
    }

    public final String component15()
    {
        return this.directMsgTime;
    }

    public final boolean component16()
    {
        return this.follow;
    }

    public final String component17()
    {
        return this.followTime;
    }

    public final String component2()
    {
        return this.thirdUserId;
    }

    public final String component3()
    {
        return this.nickName;
    }

    public final String component4()
    {
        return this.avatar;
    }

    public final String component5()
    {
        return this.like;
    }

    public final String component6()
    {
        return this.following;
    }

    public final String component7()
    {
        return this.follower;
    }

    public final String component8()
    {
        return this.labels;
    }

    public final String component9()
    {
        return this.comment;
    }

    public final com.yunke.repository.model.TokerContactsModel copy(int p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, boolean p35, String p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "like");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "following");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "commentTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "replyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "directMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "directMsgTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "followTime");
        return new com.yunke.repository.model.TokerContactsModel(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerContactsModel)) {
                if (this.customerType == ((com.yunke.repository.model.TokerContactsModel) p5).customerType) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.TokerContactsModel) p5).thirdUserId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.repository.model.TokerContactsModel) p5).nickName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatar, ((com.yunke.repository.model.TokerContactsModel) p5).avatar)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.like, ((com.yunke.repository.model.TokerContactsModel) p5).like)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.following, ((com.yunke.repository.model.TokerContactsModel) p5).following)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.follower, ((com.yunke.repository.model.TokerContactsModel) p5).follower)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.labels, ((com.yunke.repository.model.TokerContactsModel) p5).labels)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.repository.model.TokerContactsModel) p5).comment)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentTime, ((com.yunke.repository.model.TokerContactsModel) p5).commentTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.repository.model.TokerContactsModel) p5).keywords)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.repository.model.TokerContactsModel) p5).reply)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyTime, ((com.yunke.repository.model.TokerContactsModel) p5).replyTime)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.directMsg, ((com.yunke.repository.model.TokerContactsModel) p5).directMsg)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.directMsgTime, ((com.yunke.repository.model.TokerContactsModel) p5).directMsgTime)) {
                                                                            if (this.follow == ((com.yunke.repository.model.TokerContactsModel) p5).follow) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.followTime, ((com.yunke.repository.model.TokerContactsModel) p5).followTime)) {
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
            return 1;
        }
    }

    public final String getAvatar()
    {
        return this.avatar;
    }

    public final String getComment()
    {
        return this.comment;
    }

    public final String getCommentTime()
    {
        return this.commentTime;
    }

    public final int getCustomerType()
    {
        return this.customerType;
    }

    public final String getDirectMsg()
    {
        return this.directMsg;
    }

    public final String getDirectMsgTime()
    {
        return this.directMsgTime;
    }

    public final boolean getFollow()
    {
        return this.follow;
    }

    public final String getFollowTime()
    {
        return this.followTime;
    }

    public final String getFollower()
    {
        return this.follower;
    }

    public final String getFollowing()
    {
        return this.following;
    }

    public final String getKeywords()
    {
        return this.keywords;
    }

    public final String getLabels()
    {
        return this.labels;
    }

    public final String getLike()
    {
        return this.like;
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final String getReplyTime()
    {
        return this.replyTime;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public int hashCode()
    {
        int v0_28 = ((((((((((((((((((((((((((((Integer.hashCode(this.customerType) * 31) + this.thirdUserId.hashCode()) * 31) + this.nickName.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.like.hashCode()) * 31) + this.following.hashCode()) * 31) + this.follower.hashCode()) * 31) + this.labels.hashCode()) * 31) + this.comment.hashCode()) * 31) + this.commentTime.hashCode()) * 31) + this.keywords.hashCode()) * 31) + this.reply.hashCode()) * 31) + this.replyTime.hashCode()) * 31) + this.directMsg.hashCode()) * 31) + this.directMsgTime.hashCode());
        int v1_27 = this.follow;
        if (v1_27 != 0) {
            v1_27 = 1;
        }
        return ((((v0_28 * 31) + v1_27) * 31) + this.followTime.hashCode());
    }

    public final void setAvatar(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.avatar = p2;
        return;
    }

    public final void setComment(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comment = p2;
        return;
    }

    public final void setCommentTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentTime = p2;
        return;
    }

    public final void setCustomerType(int p1)
    {
        this.customerType = p1;
        return;
    }

    public final void setDirectMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.directMsg = p2;
        return;
    }

    public final void setDirectMsgTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.directMsgTime = p2;
        return;
    }

    public final void setFollow(boolean p1)
    {
        this.follow = p1;
        return;
    }

    public final void setFollowTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.followTime = p2;
        return;
    }

    public final void setFollower(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.follower = p2;
        return;
    }

    public final void setFollowing(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.following = p2;
        return;
    }

    public final void setKeywords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keywords = p2;
        return;
    }

    public final void setLabels(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labels = p2;
        return;
    }

    public final void setLike(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.like = p2;
        return;
    }

    public final void setNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nickName = p2;
        return;
    }

    public final void setReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reply = p2;
        return;
    }

    public final void setReplyTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyTime = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.customerType;
        String v2 = this.thirdUserId;
        String v3 = this.nickName;
        String v4 = this.avatar;
        String v5 = this.like;
        String v6 = this.following;
        String v7 = this.follower;
        String v8 = this.labels;
        String v9 = this.comment;
        String v10 = this.commentTime;
        String v11 = this.keywords;
        String v12 = this.reply;
        String v13 = this.replyTime;
        String v14 = this.directMsg;
        String v16 = this.directMsgTime;
        boolean v17 = this.follow;
        String v15_2 = this.followTime;
        String v0_2 = new StringBuilder();
        String v18 = v15_2;
        v0_2.append("TokerContactsModel(customerType=");
        v0_2.append(v1_0);
        v0_2.append(", thirdUserId=");
        v0_2.append(v2);
        v0_2.append(", nickName=");
        v0_2.append(v3);
        v0_2.append(", avatar=");
        v0_2.append(v4);
        v0_2.append(", like=");
        v0_2.append(v5);
        v0_2.append(", following=");
        v0_2.append(v6);
        v0_2.append(", follower=");
        v0_2.append(v7);
        v0_2.append(", labels=");
        v0_2.append(v8);
        v0_2.append(", comment=");
        v0_2.append(v9);
        v0_2.append(", commentTime=");
        v0_2.append(v10);
        v0_2.append(", keywords=");
        v0_2.append(v11);
        v0_2.append(", reply=");
        v0_2.append(v12);
        v0_2.append(", replyTime=");
        v0_2.append(v13);
        v0_2.append(", directMsg=");
        v0_2.append(v14);
        v0_2.append(", directMsgTime=");
        v0_2.append(v16);
        v0_2.append(", follow=");
        v0_2.append(v17);
        v0_2.append(", followTime=");
        v0_2.append(v18);
        v0_2.append(")");
        return v0_2.toString();
    }
}

package com.yunke.repository.model;
public final class TiktokFollowersPushExecutorTaskModel {
    private String avatar;
    private String follower;
    private String following;
    private String friends;
    private String labels;
    private String like;
    private String nickName;
    private String sign;
    private String thirdUserId;

    public TiktokFollowersPushExecutorTaskModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public TiktokFollowersPushExecutorTaskModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "like");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "following");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "friends");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "sign");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "labels");
        this.thirdUserId = p2;
        this.nickName = p3;
        this.avatar = p4;
        this.like = p5;
        this.following = p6;
        this.follower = p7;
        this.friends = p8;
        this.sign = p9;
        this.labels = p10;
        return;
    }

    public synthetic TiktokFollowersPushExecutorTaskModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "";
        }
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = "";
        }
        if ((p11 & 8) != 0) {
            p5 = "";
        }
        if ((p11 & 16) != 0) {
            p6 = "";
        }
        if ((p11 & 32) != 0) {
            p7 = "";
        }
        if ((p11 & 64) != 0) {
            p8 = "";
        }
        if ((p11 & 128) != 0) {
            p9 = "";
        }
        String v11_2;
        if ((p11 & 256) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel copy$default(com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.thirdUserId;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.nickName;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.avatar;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.like;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.following;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.follower;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.friends;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.sign;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.labels;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.thirdUserId;
    }

    public final String component2()
    {
        return this.nickName;
    }

    public final String component3()
    {
        return this.avatar;
    }

    public final String component4()
    {
        return this.like;
    }

    public final String component5()
    {
        return this.following;
    }

    public final String component6()
    {
        return this.follower;
    }

    public final String component7()
    {
        return this.friends;
    }

    public final String component8()
    {
        return this.sign;
    }

    public final String component9()
    {
        return this.labels;
    }

    public final com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "like");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "following");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "friends");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "sign");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "labels");
        return new com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).thirdUserId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).nickName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatar, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).avatar)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.like, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).like)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.following, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).following)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.follower, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).follower)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.friends, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).friends)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sign, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).sign)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.labels, ((com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel) p5).labels)) {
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
            return 1;
        }
    }

    public final String getAvatar()
    {
        return this.avatar;
    }

    public final String getFollower()
    {
        return this.follower;
    }

    public final String getFollowing()
    {
        return this.following;
    }

    public final String getFriends()
    {
        return this.friends;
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

    public final String getSign()
    {
        return this.sign;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public int hashCode()
    {
        return ((((((((((((((((this.thirdUserId.hashCode() * 31) + this.nickName.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.like.hashCode()) * 31) + this.following.hashCode()) * 31) + this.follower.hashCode()) * 31) + this.friends.hashCode()) * 31) + this.sign.hashCode()) * 31) + this.labels.hashCode());
    }

    public final void setAvatar(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.avatar = p2;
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

    public final void setFriends(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friends = p2;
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

    public final void setSign(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sign = p2;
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
        String v0_0 = this.thirdUserId;
        String v1 = this.nickName;
        String v2 = this.avatar;
        String v3 = this.like;
        String v4 = this.following;
        String v5 = this.follower;
        String v6 = this.friends;
        String v7 = this.sign;
        String v8 = this.labels;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("TiktokFollowersPushExecutorTaskModel(thirdUserId=");
        v9_0.append(v0_0);
        v9_0.append(", nickName=");
        v9_0.append(v1);
        v9_0.append(", avatar=");
        v9_0.append(v2);
        v9_0.append(", like=");
        v9_0.append(v3);
        v9_0.append(", following=");
        v9_0.append(v4);
        v9_0.append(", follower=");
        v9_0.append(v5);
        v9_0.append(", friends=");
        v9_0.append(v6);
        v9_0.append(", sign=");
        v9_0.append(v7);
        v9_0.append(", labels=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}

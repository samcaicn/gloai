package com.yunke.repository.model;
public final class TokerWorksDetailsModel {
    private String avatar;
    private String follower;
    private String following;
    private String friends;
    private String labels;
    private String like;
    private String nickName;
    private String sign;
    private int source;
    private String thirdUserId;
    private java.util.List works;

    public TokerWorksDetailsModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public TokerWorksDetailsModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "like");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "following");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "friends");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "sign");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "works");
        this.source = p2;
        this.thirdUserId = p3;
        this.nickName = p4;
        this.avatar = p5;
        this.like = p6;
        this.following = p7;
        this.follower = p8;
        this.friends = p9;
        this.sign = p10;
        this.labels = p11;
        this.works = p12;
        return;
    }

    public synthetic TokerWorksDetailsModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, java.util.List p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p2 = 1;
        }
        if ((p13 & 2) != 0) {
            p3 = "";
        }
        if ((p13 & 4) != 0) {
            p4 = "";
        }
        if ((p13 & 8) != 0) {
            p5 = "";
        }
        if ((p13 & 16) != 0) {
            p6 = "";
        }
        if ((p13 & 32) != 0) {
            p7 = "";
        }
        if ((p13 & 64) != 0) {
            p8 = "";
        }
        if ((p13 & 128) != 0) {
            p9 = "";
        }
        if ((p13 & 256) != 0) {
            p10 = "";
        }
        if ((p13 & 512) != 0) {
            p11 = "";
        }
        if ((p13 & 1024) != 0) {
            p12 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerWorksDetailsModel copy$default(com.yunke.repository.model.TokerWorksDetailsModel p0, int p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, java.util.List p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.source;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.thirdUserId;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.nickName;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.avatar;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.like;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.following;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.follower;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.friends;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.sign;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.labels;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.works;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final int component1()
    {
        return this.source;
    }

    public final String component10()
    {
        return this.labels;
    }

    public final java.util.List component11()
    {
        return this.works;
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
        return this.friends;
    }

    public final String component9()
    {
        return this.sign;
    }

    public final com.yunke.repository.model.TokerWorksDetailsModel copy(int p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, java.util.List p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "like");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "following");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "friends");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "sign");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "works");
        return new com.yunke.repository.model.TokerWorksDetailsModel(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerWorksDetailsModel)) {
                if (this.source == ((com.yunke.repository.model.TokerWorksDetailsModel) p5).source) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).thirdUserId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).nickName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatar, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).avatar)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.like, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).like)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.following, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).following)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.follower, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).follower)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.friends, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).friends)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sign, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).sign)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.labels, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).labels)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.works, ((com.yunke.repository.model.TokerWorksDetailsModel) p5).works)) {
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

    public final int getSource()
    {
        return this.source;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final java.util.List getWorks()
    {
        return this.works;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((Integer.hashCode(this.source) * 31) + this.thirdUserId.hashCode()) * 31) + this.nickName.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.like.hashCode()) * 31) + this.following.hashCode()) * 31) + this.follower.hashCode()) * 31) + this.friends.hashCode()) * 31) + this.sign.hashCode()) * 31) + this.labels.hashCode()) * 31) + this.works.hashCode());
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

    public final void setSource(int p1)
    {
        this.source = p1;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setWorks(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.works = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.source;
        String v1 = this.thirdUserId;
        String v2 = this.nickName;
        String v3 = this.avatar;
        String v4 = this.like;
        String v5 = this.following;
        String v6 = this.follower;
        String v7 = this.friends;
        String v8 = this.sign;
        String v9 = this.labels;
        java.util.List v10 = this.works;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("TokerWorksDetailsModel(source=");
        v11_1.append(v0_0);
        v11_1.append(", thirdUserId=");
        v11_1.append(v1);
        v11_1.append(", nickName=");
        v11_1.append(v2);
        v11_1.append(", avatar=");
        v11_1.append(v3);
        v11_1.append(", like=");
        v11_1.append(v4);
        v11_1.append(", following=");
        v11_1.append(v5);
        v11_1.append(", follower=");
        v11_1.append(v6);
        v11_1.append(", friends=");
        v11_1.append(v7);
        v11_1.append(", sign=");
        v11_1.append(v8);
        v11_1.append(", labels=");
        v11_1.append(v9);
        v11_1.append(", works=");
        v11_1.append(v10);
        v11_1.append(")");
        return v11_1.toString();
    }
}

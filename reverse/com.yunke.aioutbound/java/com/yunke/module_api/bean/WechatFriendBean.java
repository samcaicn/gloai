package com.yunke.module_api.bean;
public final class WechatFriendBean implements java.io.Serializable {
    private final String friendAlias;
    private final String friendId;
    private final String friendImg;
    private final String friendName;
    private final String friendNickName;
    private final String friendRemark;
    private final String friendWxId;
    private final String friendWxRemark;
    private final String isBinding;
    private final String refStatus;
    private final String wechatAlias;
    private final String wechatId;

    public WechatFriendBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public WechatFriendBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12)
    {
        this.wechatId = p1;
        this.wechatAlias = p2;
        this.friendId = p3;
        this.friendAlias = p4;
        this.friendName = p5;
        this.friendRemark = p6;
        this.friendImg = p7;
        this.friendNickName = p8;
        this.friendWxId = p9;
        this.friendWxRemark = p10;
        this.isBinding = p11;
        this.refStatus = p12;
        return;
    }

    public synthetic WechatFriendBean(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p2 = 0;
        }
        if ((p14 & 2) != 0) {
            p3 = 0;
        }
        if ((p14 & 4) != 0) {
            p4 = 0;
        }
        if ((p14 & 8) != 0) {
            p5 = 0;
        }
        if ((p14 & 16) != 0) {
            p6 = 0;
        }
        if ((p14 & 32) != 0) {
            p7 = 0;
        }
        if ((p14 & 64) != 0) {
            p8 = 0;
        }
        if ((p14 & 128) != 0) {
            p9 = 0;
        }
        if ((p14 & 256) != 0) {
            p10 = 0;
        }
        if ((p14 & 512) != 0) {
            p11 = 0;
        }
        if ((p14 & 1024) != 0) {
            p12 = 0;
        }
        if ((p14 & 2048) != 0) {
            p13 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.module_api.bean.WechatFriendBean copy$default(com.yunke.module_api.bean.WechatFriendBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.wechatId;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.wechatAlias;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.friendId;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.friendAlias;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.friendName;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.friendRemark;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.friendImg;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.friendNickName;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.friendWxId;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.friendWxRemark;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.isBinding;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.refStatus;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.wechatId;
    }

    public final String component10()
    {
        return this.friendWxRemark;
    }

    public final String component11()
    {
        return this.isBinding;
    }

    public final String component12()
    {
        return this.refStatus;
    }

    public final String component2()
    {
        return this.wechatAlias;
    }

    public final String component3()
    {
        return this.friendId;
    }

    public final String component4()
    {
        return this.friendAlias;
    }

    public final String component5()
    {
        return this.friendName;
    }

    public final String component6()
    {
        return this.friendRemark;
    }

    public final String component7()
    {
        return this.friendImg;
    }

    public final String component8()
    {
        return this.friendNickName;
    }

    public final String component9()
    {
        return this.friendWxId;
    }

    public final com.yunke.module_api.bean.WechatFriendBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12)
    {
        return new com.yunke.module_api.bean.WechatFriendBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.WechatFriendBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatId, ((com.yunke.module_api.bean.WechatFriendBean) p5).wechatId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatAlias, ((com.yunke.module_api.bean.WechatFriendBean) p5).wechatAlias)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendId, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendAlias, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendAlias)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendName, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendRemark, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendRemark)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendImg, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendImg)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendNickName, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendNickName)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendWxId, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendWxId)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendWxRemark, ((com.yunke.module_api.bean.WechatFriendBean) p5).friendWxRemark)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isBinding, ((com.yunke.module_api.bean.WechatFriendBean) p5).isBinding)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.refStatus, ((com.yunke.module_api.bean.WechatFriendBean) p5).refStatus)) {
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

    public final String getFriendAlias()
    {
        return this.friendAlias;
    }

    public final String getFriendId()
    {
        return this.friendId;
    }

    public final String getFriendImg()
    {
        return this.friendImg;
    }

    public final String getFriendName()
    {
        return this.friendName;
    }

    public final String getFriendNickName()
    {
        return this.friendNickName;
    }

    public final String getFriendRemark()
    {
        return this.friendRemark;
    }

    public final String getFriendWxId()
    {
        return this.friendWxId;
    }

    public final String getFriendWxRemark()
    {
        return this.friendWxRemark;
    }

    public final String getRefStatus()
    {
        return this.refStatus;
    }

    public final String getWechatAlias()
    {
        return this.wechatAlias;
    }

    public final String getWechatId()
    {
        return this.wechatId;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.wechatId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.wechatAlias;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.friendId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.friendAlias;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.friendName;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.friendRemark;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.friendImg;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.friendNickName;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.friendWxId;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.friendWxRemark;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        int v2_18 = this.isBinding;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v0_22 = ((v0_20 + v2_19) * 31);
        String v3_1 = this.refStatus;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_22 + v1);
    }

    public final String isBinding()
    {
        return this.isBinding;
    }

    public String toString()
    {
        String v2_0 = this.friendId;
        String v3 = this.friendAlias;
        String v4 = this.friendName;
        String v5 = this.friendRemark;
        String v6 = this.friendImg;
        String v7 = this.friendNickName;
        String v8 = this.friendWxId;
        String v9 = this.friendWxRemark;
        String v10 = this.isBinding;
        String v14_1 = this.refStatus;
        StringBuilder v0_1 = qq0.m("WechatFriendBean(wechatId=", this.wechatId, ", wechatAlias=", this.wechatAlias, ", friendId=");
        qq0.x(v0_1, v2_0, ", friendAlias=", v3, ", friendName=");
        qq0.x(v0_1, v4, ", friendRemark=", v5, ", friendImg=");
        qq0.x(v0_1, v6, ", friendNickName=", v7, ", friendWxId=");
        qq0.x(v0_1, v8, ", friendWxRemark=", v9, ", isBinding=");
        return s12.l(v0_1, v10, ", refStatus=", v14_1, ")");
    }
}

package com.yunke.rpa.model;
public final class UploadUserDataRequest {
    private final String headImgUrl;
    private final String liveTaskId;
    private final String nickName;
    private final String roomName;
    private final String sourceType;
    private final String wechatNumbers;

    public UploadUserDataRequest(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wechatNumbers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "headImgUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "roomName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sourceType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "liveTaskId");
        this.nickName = p2;
        this.wechatNumbers = p3;
        this.headImgUrl = p4;
        this.roomName = p5;
        this.sourceType = p6;
        this.liveTaskId = p7;
        return;
    }

    public static synthetic com.yunke.rpa.model.UploadUserDataRequest copy$default(com.yunke.rpa.model.UploadUserDataRequest p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.nickName;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.wechatNumbers;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.headImgUrl;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.roomName;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.sourceType;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.liveTaskId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.nickName;
    }

    public final String component2()
    {
        return this.wechatNumbers;
    }

    public final String component3()
    {
        return this.headImgUrl;
    }

    public final String component4()
    {
        return this.roomName;
    }

    public final String component5()
    {
        return this.sourceType;
    }

    public final String component6()
    {
        return this.liveTaskId;
    }

    public final com.yunke.rpa.model.UploadUserDataRequest copy(String p8, String p9, String p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatNumbers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "headImgUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "roomName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "sourceType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "liveTaskId");
        return new com.yunke.rpa.model.UploadUserDataRequest(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UploadUserDataRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.rpa.model.UploadUserDataRequest) p5).nickName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatNumbers, ((com.yunke.rpa.model.UploadUserDataRequest) p5).wechatNumbers)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.headImgUrl, ((com.yunke.rpa.model.UploadUserDataRequest) p5).headImgUrl)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomName, ((com.yunke.rpa.model.UploadUserDataRequest) p5).roomName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sourceType, ((com.yunke.rpa.model.UploadUserDataRequest) p5).sourceType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTaskId, ((com.yunke.rpa.model.UploadUserDataRequest) p5).liveTaskId)) {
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
            return 1;
        }
    }

    public final String getHeadImgUrl()
    {
        return this.headImgUrl;
    }

    public final String getLiveTaskId()
    {
        return this.liveTaskId;
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final String getRoomName()
    {
        return this.roomName;
    }

    public final String getSourceType()
    {
        return this.sourceType;
    }

    public final String getWechatNumbers()
    {
        return this.wechatNumbers;
    }

    public int hashCode()
    {
        return (this.liveTaskId.hashCode() + b.a.a(b.a.a(b.a.a(b.a.a((this.nickName.hashCode() * 31), this.wechatNumbers, 31), this.headImgUrl, 31), this.roomName, 31), this.sourceType, 31));
    }

    public String toString()
    {
        String v0_0 = this.nickName;
        String v1 = this.wechatNumbers;
        String v2 = this.headImgUrl;
        String v3 = this.roomName;
        String v4 = this.sourceType;
        String v7_3 = this.liveTaskId;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("UploadUserDataRequest(nickName=");
        v5_1.append(v0_0);
        v5_1.append(", wechatNumbers=");
        v5_1.append(v1);
        v5_1.append(", headImgUrl=");
        v5_1.append(v2);
        v5_1.append(", roomName=");
        v5_1.append(v3);
        v5_1.append(", sourceType=");
        v5_1.append(v4);
        v5_1.append(", liveTaskId=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}

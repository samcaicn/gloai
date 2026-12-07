package com.yunke.repository.model;
public final class BtyxErrorLogBody {
    private String exceptionDesc;
    private String exceptionType;
    private int processStatus;
    private java.util.List relatedUser;
    private String wechatGroup;

    public BtyxErrorLogBody(String p2, String p3, java.util.List p4, String p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exceptionType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wechatGroup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "relatedUser");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "exceptionDesc");
        this.exceptionType = p2;
        this.wechatGroup = p3;
        this.relatedUser = p4;
        this.exceptionDesc = p5;
        this.processStatus = p6;
        return;
    }

    public synthetic BtyxErrorLogBody(String p7, String p8, java.util.List p9, String p10, int p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.repository.model.BtyxErrorLogBody copy$default(com.yunke.repository.model.BtyxErrorLogBody p0, String p1, String p2, java.util.List p3, String p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.exceptionType;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.wechatGroup;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.relatedUser;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.exceptionDesc;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.processStatus;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.exceptionType;
    }

    public final String component2()
    {
        return this.wechatGroup;
    }

    public final java.util.List component3()
    {
        return this.relatedUser;
    }

    public final String component4()
    {
        return this.exceptionDesc;
    }

    public final int component5()
    {
        return this.processStatus;
    }

    public final com.yunke.repository.model.BtyxErrorLogBody copy(String p8, String p9, java.util.List p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "exceptionType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "wechatGroup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "relatedUser");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "exceptionDesc");
        return new com.yunke.repository.model.BtyxErrorLogBody(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.BtyxErrorLogBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.exceptionType, ((com.yunke.repository.model.BtyxErrorLogBody) p5).exceptionType)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatGroup, ((com.yunke.repository.model.BtyxErrorLogBody) p5).wechatGroup)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.relatedUser, ((com.yunke.repository.model.BtyxErrorLogBody) p5).relatedUser)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.exceptionDesc, ((com.yunke.repository.model.BtyxErrorLogBody) p5).exceptionDesc)) {
                                if (this.processStatus == ((com.yunke.repository.model.BtyxErrorLogBody) p5).processStatus) {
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
            return 1;
        }
    }

    public final String getExceptionDesc()
    {
        return this.exceptionDesc;
    }

    public final String getExceptionType()
    {
        return this.exceptionType;
    }

    public final int getProcessStatus()
    {
        return this.processStatus;
    }

    public final java.util.List getRelatedUser()
    {
        return this.relatedUser;
    }

    public final String getWechatGroup()
    {
        return this.wechatGroup;
    }

    public int hashCode()
    {
        return ((((((((this.exceptionType.hashCode() * 31) + this.wechatGroup.hashCode()) * 31) + this.relatedUser.hashCode()) * 31) + this.exceptionDesc.hashCode()) * 31) + Integer.hashCode(this.processStatus));
    }

    public final void setExceptionDesc(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.exceptionDesc = p2;
        return;
    }

    public final void setExceptionType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.exceptionType = p2;
        return;
    }

    public final void setProcessStatus(int p1)
    {
        this.processStatus = p1;
        return;
    }

    public final void setRelatedUser(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.relatedUser = p2;
        return;
    }

    public final void setWechatGroup(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wechatGroup = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.exceptionType;
        String v1 = this.wechatGroup;
        java.util.List v2 = this.relatedUser;
        String v3 = this.exceptionDesc;
        int v4 = this.processStatus;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("BtyxErrorLogBody(exceptionType=");
        v5_1.append(v0_0);
        v5_1.append(", wechatGroup=");
        v5_1.append(v1);
        v5_1.append(", relatedUser=");
        v5_1.append(v2);
        v5_1.append(", exceptionDesc=");
        v5_1.append(v3);
        v5_1.append(", processStatus=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}

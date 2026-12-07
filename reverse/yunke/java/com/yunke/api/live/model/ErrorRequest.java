package com.yunke.api.live.model;
public final class ErrorRequest {
    private final String errorTime;
    private final String errorType;
    private final String imageUrl;
    private final String imei;
    private final String message;
    private final String platform;
    private final String taskId;

    public ErrorRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "errorTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "errorType");
        this.taskId = p2;
        this.errorTime = p3;
        this.platform = p4;
        this.errorType = p5;
        this.imei = p6;
        this.message = p7;
        this.imageUrl = p8;
        return;
    }

    public synthetic ErrorRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 16) != 0) {
            p6 = "";
        }
        if ((p9 & 32) != 0) {
            p7 = "";
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.api.live.model.ErrorRequest copy$default(com.yunke.api.live.model.ErrorRequest p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.taskId;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.errorTime;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.platform;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.errorType;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.imei;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.message;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.imageUrl;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.taskId;
    }

    public final String component2()
    {
        return this.errorTime;
    }

    public final String component3()
    {
        return this.platform;
    }

    public final String component4()
    {
        return this.errorType;
    }

    public final String component5()
    {
        return this.imei;
    }

    public final String component6()
    {
        return this.message;
    }

    public final String component7()
    {
        return this.imageUrl;
    }

    public final com.yunke.api.live.model.ErrorRequest copy(String p9, String p10, String p11, String p12, String p13, String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "errorTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "errorType");
        return new com.yunke.api.live.model.ErrorRequest(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.ErrorRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.api.live.model.ErrorRequest) p5).taskId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.errorTime, ((com.yunke.api.live.model.ErrorRequest) p5).errorTime)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.api.live.model.ErrorRequest) p5).platform)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.errorType, ((com.yunke.api.live.model.ErrorRequest) p5).errorType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.imei, ((com.yunke.api.live.model.ErrorRequest) p5).imei)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.api.live.model.ErrorRequest) p5).message)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.imageUrl, ((com.yunke.api.live.model.ErrorRequest) p5).imageUrl)) {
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
            return 1;
        }
    }

    public final String getErrorTime()
    {
        return this.errorTime;
    }

    public final String getErrorType()
    {
        return this.errorType;
    }

    public final String getImageUrl()
    {
        return this.imageUrl;
    }

    public final String getImei()
    {
        return this.imei;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        int v0_11;
        int v0_0 = this.taskId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_11 = v0_0.hashCode();
        } else {
            v0_11 = 0;
        }
        int v2_5;
        int v0_6 = (((((((v0_11 * 31) + this.errorTime.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.errorType.hashCode()) * 31);
        int v2_4 = this.imei;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_8 = ((v0_6 + v2_5) * 31);
        int v2_6 = this.message;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v0_10 = ((v0_8 + v2_7) * 31);
        String v3_1 = this.imageUrl;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_10 + v1);
    }

    public String toString()
    {
        String v0_0 = this.taskId;
        String v1 = this.errorTime;
        String v2 = this.platform;
        String v3 = this.errorType;
        String v4 = this.imei;
        String v5 = this.message;
        String v8_3 = this.imageUrl;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ErrorRequest(taskId=");
        v6_1.append(v0_0);
        v6_1.append(", errorTime=");
        v6_1.append(v1);
        v6_1.append(", platform=");
        v6_1.append(v2);
        v6_1.append(", errorType=");
        v6_1.append(v3);
        v6_1.append(", imei=");
        v6_1.append(v4);
        v6_1.append(", message=");
        v6_1.append(v5);
        v6_1.append(", imageUrl=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}

package com.yunke.base.model;
public final class STSCredentials {
    private final String AccessKeyId;
    private final String AccessKeySecret;
    private final String Expiration;
    private final String SecurityToken;
    private final String bucket;
    private final String region;

    public STSCredentials(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bucket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "SecurityToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "AccessKeyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "AccessKeySecret");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "Expiration");
        this.region = p2;
        this.bucket = p3;
        this.SecurityToken = p4;
        this.AccessKeyId = p5;
        this.AccessKeySecret = p6;
        this.Expiration = p7;
        return;
    }

    public static synthetic com.yunke.base.model.STSCredentials copy$default(com.yunke.base.model.STSCredentials p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.region;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.bucket;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.SecurityToken;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.AccessKeyId;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.AccessKeySecret;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.Expiration;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.region;
    }

    public final String component2()
    {
        return this.bucket;
    }

    public final String component3()
    {
        return this.SecurityToken;
    }

    public final String component4()
    {
        return this.AccessKeyId;
    }

    public final String component5()
    {
        return this.AccessKeySecret;
    }

    public final String component6()
    {
        return this.Expiration;
    }

    public final com.yunke.base.model.STSCredentials copy(String p8, String p9, String p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "bucket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "SecurityToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "AccessKeyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "AccessKeySecret");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "Expiration");
        return new com.yunke.base.model.STSCredentials(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.STSCredentials)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.region, ((com.yunke.base.model.STSCredentials) p5).region)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.bucket, ((com.yunke.base.model.STSCredentials) p5).bucket)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.SecurityToken, ((com.yunke.base.model.STSCredentials) p5).SecurityToken)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.AccessKeyId, ((com.yunke.base.model.STSCredentials) p5).AccessKeyId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.AccessKeySecret, ((com.yunke.base.model.STSCredentials) p5).AccessKeySecret)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.Expiration, ((com.yunke.base.model.STSCredentials) p5).Expiration)) {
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

    public final String getAccessKeyId()
    {
        return this.AccessKeyId;
    }

    public final String getAccessKeySecret()
    {
        return this.AccessKeySecret;
    }

    public final String getBucket()
    {
        return this.bucket;
    }

    public final String getExpiration()
    {
        return this.Expiration;
    }

    public final long getExpirationTs()
    {
        return com.yunke.base.utils.t.a(this.Expiration);
    }

    public final String getRegion()
    {
        return this.region;
    }

    public final String getSecurityToken()
    {
        return this.SecurityToken;
    }

    public int hashCode()
    {
        return ((((((((((this.region.hashCode() * 31) + this.bucket.hashCode()) * 31) + this.SecurityToken.hashCode()) * 31) + this.AccessKeyId.hashCode()) * 31) + this.AccessKeySecret.hashCode()) * 31) + this.Expiration.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.region;
        String v1 = this.bucket;
        String v2 = this.SecurityToken;
        String v3 = this.AccessKeyId;
        String v4 = this.AccessKeySecret;
        String v7_3 = this.Expiration;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("STSCredentials(region=");
        v5_1.append(v0_0);
        v5_1.append(", bucket=");
        v5_1.append(v1);
        v5_1.append(", SecurityToken=");
        v5_1.append(v2);
        v5_1.append(", AccessKeyId=");
        v5_1.append(v3);
        v5_1.append(", AccessKeySecret=");
        v5_1.append(v4);
        v5_1.append(", Expiration=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}

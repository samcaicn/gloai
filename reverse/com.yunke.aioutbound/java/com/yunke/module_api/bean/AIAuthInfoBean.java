package com.yunke.module_api.bean;
public final class AIAuthInfoBean implements java.io.Serializable {
    private final String companyCode;
    private final String expireTime;
    private final long id;
    private final String productId;
    private final String productName;
    private final String userId;

    public AIAuthInfoBean(long p1, String p3, String p4, String p5, String p6, String p7)
    {
        this.id = p1;
        this.companyCode = p3;
        this.productId = p4;
        this.productName = p5;
        this.expireTime = p6;
        this.userId = p7;
        return;
    }

    public static synthetic com.yunke.module_api.bean.AIAuthInfoBean copy$default(com.yunke.module_api.bean.AIAuthInfoBean p8, long p9, String p11, String p12, String p13, String p14, String p15, int p16, Object p17)
    {
        if ((p16 & 1) != 0) {
            p9 = p8.id;
        }
        if ((p16 & 2) != 0) {
            p11 = p8.companyCode;
        }
        if ((p16 & 4) != 0) {
            p12 = p8.productId;
        }
        if ((p16 & 8) != 0) {
            p13 = p8.productName;
        }
        if ((p16 & 16) != 0) {
            p14 = p8.expireTime;
        }
        if ((p16 & 32) != 0) {
            p15 = p8.userId;
        }
        return p8.copy(p9, p11, p12, p13, p14, p15);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final String component3()
    {
        return this.productId;
    }

    public final String component4()
    {
        return this.productName;
    }

    public final String component5()
    {
        return this.expireTime;
    }

    public final String component6()
    {
        return this.userId;
    }

    public final com.yunke.module_api.bean.AIAuthInfoBean copy(long p1, String p3, String p4, String p5, String p6, String p7)
    {
        return new com.yunke.module_api.bean.AIAuthInfoBean(p1, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.AIAuthInfoBean)) {
                if (this.id == ((com.yunke.module_api.bean.AIAuthInfoBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.AIAuthInfoBean) p8).companyCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.productId, ((com.yunke.module_api.bean.AIAuthInfoBean) p8).productId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.productName, ((com.yunke.module_api.bean.AIAuthInfoBean) p8).productName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.expireTime, ((com.yunke.module_api.bean.AIAuthInfoBean) p8).expireTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.AIAuthInfoBean) p8).userId)) {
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

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getExpireTime()
    {
        return this.expireTime;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getProductId()
    {
        return this.productId;
    }

    public final String getProductName()
    {
        return this.productName;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v1_7;
        int v0_8 = (Long.hashCode(this.id) * 31);
        int v1_6 = this.companyCode;
        int v2 = 0;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_7) * 31);
        int v1_0 = this.productId;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.productName;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.expireTime;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v0_10 = ((v0_7 + v1_5) * 31);
        String v3_1 = this.userId;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_10 + v2);
    }

    public String toString()
    {
        String v3 = this.productId;
        String v4 = this.productName;
        String v5 = this.expireTime;
        String v8_3 = this.userId;
        StringBuilder v0_1 = s12.n(this.id, "AIAuthInfoBean(id=", ", companyCode=", this.companyCode);
        qq0.x(v0_1, ", productId=", v3, ", productName=", v4);
        qq0.x(v0_1, ", expireTime=", v5, ", userId=", v8_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}

package com.yunke.module_api.bean;
public final class CallProxyAxbBindTelXData implements java.io.Serializable {
    private final Integer code;
    private final String message;
    private final com.yunke.module_api.bean.CallProxyAxbBindTelXObj obj;
    private final String recordFrom;

    public CallProxyAxbBindTelXData()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public CallProxyAxbBindTelXData(com.yunke.module_api.bean.CallProxyAxbBindTelXObj p1, String p2, Integer p3, String p4)
    {
        this.obj = p1;
        this.recordFrom = p2;
        this.code = p3;
        this.message = p4;
        return;
    }

    public synthetic CallProxyAxbBindTelXData(com.yunke.module_api.bean.CallProxyAxbBindTelXObj p2, String p3, Integer p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallProxyAxbBindTelXData copy$default(com.yunke.module_api.bean.CallProxyAxbBindTelXData p0, com.yunke.module_api.bean.CallProxyAxbBindTelXObj p1, String p2, Integer p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.obj;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.recordFrom;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.code;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.message;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final com.yunke.module_api.bean.CallProxyAxbBindTelXObj component1()
    {
        return this.obj;
    }

    public final String component2()
    {
        return this.recordFrom;
    }

    public final Integer component3()
    {
        return this.code;
    }

    public final String component4()
    {
        return this.message;
    }

    public final com.yunke.module_api.bean.CallProxyAxbBindTelXData copy(com.yunke.module_api.bean.CallProxyAxbBindTelXObj p1, String p2, Integer p3, String p4)
    {
        this = new com.yunke.module_api.bean.CallProxyAxbBindTelXData;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallProxyAxbBindTelXData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.obj, ((com.yunke.module_api.bean.CallProxyAxbBindTelXData) p5).obj)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordFrom, ((com.yunke.module_api.bean.CallProxyAxbBindTelXData) p5).recordFrom)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_api.bean.CallProxyAxbBindTelXData) p5).code)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.CallProxyAxbBindTelXData) p5).message)) {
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
            return 1;
        }
    }

    public final Integer getCode()
    {
        return this.code;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final com.yunke.module_api.bean.CallProxyAxbBindTelXObj getObj()
    {
        return this.obj;
    }

    public final String getRecordFrom()
    {
        return this.recordFrom;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.obj;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.recordFrom;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.code;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.message;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.obj;
        String v1 = this.recordFrom;
        Integer v2 = this.code;
        String v5_3 = this.message;
        StringBuilder v3_1 = new StringBuilder("CallProxyAxbBindTelXData(obj=");
        v3_1.append(v0_0);
        v3_1.append(", recordFrom=");
        v3_1.append(v1);
        v3_1.append(", code=");
        v3_1.append(v2);
        v3_1.append(", message=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}

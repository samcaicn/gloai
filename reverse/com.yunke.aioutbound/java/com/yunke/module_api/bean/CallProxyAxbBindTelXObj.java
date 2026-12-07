package com.yunke.module_api.bean;
public final class CallProxyAxbBindTelXObj implements java.io.Serializable {
    private final String bindId;
    private final int code;
    private final String message;
    private final String telX;

    public CallProxyAxbBindTelXObj()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public CallProxyAxbBindTelXObj(int p1, String p2, String p3, String p4)
    {
        this.code = p1;
        this.telX = p2;
        this.message = p3;
        this.bindId = p4;
        return;
    }

    public synthetic CallProxyAxbBindTelXObj(int p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = -1;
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

    public static synthetic com.yunke.module_api.bean.CallProxyAxbBindTelXObj copy$default(com.yunke.module_api.bean.CallProxyAxbBindTelXObj p0, int p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.telX;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.message;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.bindId;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.telX;
    }

    public final String component3()
    {
        return this.message;
    }

    public final String component4()
    {
        return this.bindId;
    }

    public final com.yunke.module_api.bean.CallProxyAxbBindTelXObj copy(int p1, String p2, String p3, String p4)
    {
        this = new com.yunke.module_api.bean.CallProxyAxbBindTelXObj;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallProxyAxbBindTelXObj)) {
                if (this.code == ((com.yunke.module_api.bean.CallProxyAxbBindTelXObj) p5).code) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.telX, ((com.yunke.module_api.bean.CallProxyAxbBindTelXObj) p5).telX)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.CallProxyAxbBindTelXObj) p5).message)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.bindId, ((com.yunke.module_api.bean.CallProxyAxbBindTelXObj) p5).bindId)) {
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

    public final String getBindId()
    {
        return this.bindId;
    }

    public final int getCode()
    {
        return this.code;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getTelX()
    {
        return this.telX;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_7 = (Integer.hashCode(this.code) * 31);
        int v1_2 = this.telX;
        int v2 = 0;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_7 + v1_3) * 31);
        int v1_0 = this.message;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_4 = ((v0_2 + v1_1) * 31);
        String v3_1 = this.bindId;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_4 + v2);
    }

    public String toString()
    {
        return s12.l(ax3.t("CallProxyAxbBindTelXObj(code=", this.code, ", telX=", this.telX, ", message="), this.message, ", bindId=", this.bindId, ")");
    }
}

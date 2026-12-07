package com.yunke.module_api.bean;
public final class KhbResult$Failure extends com.yunke.module_api.bean.KhbResult {
    private final String code;
    private final String error;
    private final int httpCode;

    public KhbResult$Failure(int p2, String p3, String p4)
    {
        p3.getClass();
        p4.getClass();
        super(0);
        super.httpCode = p2;
        super.error = p3;
        super.code = p4;
        return;
    }

    public synthetic KhbResult$Failure(int p1, String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.KhbResult$Failure copy$default(com.yunke.module_api.bean.KhbResult$Failure p0, int p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.httpCode;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.error;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.code;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.httpCode;
    }

    public final String component2()
    {
        return this.error;
    }

    public final String component3()
    {
        return this.code;
    }

    public final com.yunke.module_api.bean.KhbResult$Failure copy(int p1, String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        this = new com.yunke.module_api.bean.KhbResult$Failure;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.KhbResult$Failure)) {
                if (this.httpCode == ((com.yunke.module_api.bean.KhbResult$Failure) p5).httpCode) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.yunke.module_api.bean.KhbResult$Failure) p5).error)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_api.bean.KhbResult$Failure) p5).code)) {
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
            return 1;
        }
    }

    public final String getCode()
    {
        return this.code;
    }

    public final String getError()
    {
        return this.error;
    }

    public final int getHttpCode()
    {
        return this.httpCode;
    }

    public int hashCode()
    {
        return (this.code.hashCode() + ax3.b((Integer.hashCode(this.httpCode) * 31), 31, this.error));
    }

    public final boolean isGone()
    {
        return com.yunke.module_api.bean.KhbResult.access$getGONE_CODES$cp().contains(this.code);
    }

    public final boolean isNetworkError()
    {
        if (this.httpCode != -1) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        return ee.k(ax3.t("Failure(httpCode=", this.httpCode, ", error=", this.error, ", code="), this.code, ")");
    }
}

package com.yunke.auxiliary.http.bean;
public final class ResultBean implements java.io.Serializable {
    private String code;
    private Object data;
    private Integer dataTotal;
    private String message;
    private boolean success;

    public ResultBean()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public ResultBean(String p2, String p3, boolean p4, Object p5, Integer p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "code");
        this.code = p2;
        this.message = p3;
        this.success = p4;
        this.data = p5;
        this.dataTotal = p6;
        return;
    }

    public synthetic ResultBean(String p3, String p4, boolean p5, Object p6, Integer p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = "";
        }
        if ((p8 & 2) != 0) {
            p4 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = 0;
        }
        if ((p8 & 8) != 0) {
            p6 = 0;
        }
        if ((p8 & 16) != 0) {
            p7 = Integer.valueOf(0);
        }
        this(p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.ResultBean copy$default(com.yunke.auxiliary.http.bean.ResultBean p0, String p1, String p2, boolean p3, Object p4, Integer p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.success;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.data;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.dataTotal;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.message;
    }

    public final boolean component3()
    {
        return this.success;
    }

    public final Object component4()
    {
        return this.data;
    }

    public final Integer component5()
    {
        return this.dataTotal;
    }

    public final com.yunke.auxiliary.http.bean.ResultBean copy(String p8, String p9, boolean p10, Object p11, Integer p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "code");
        return new com.yunke.auxiliary.http.bean.ResultBean(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.ResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.auxiliary.http.bean.ResultBean) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.auxiliary.http.bean.ResultBean) p5).message)) {
                        if (this.success == ((com.yunke.auxiliary.http.bean.ResultBean) p5).success) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.auxiliary.http.bean.ResultBean) p5).data)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataTotal, ((com.yunke.auxiliary.http.bean.ResultBean) p5).dataTotal)) {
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

    public final String getCode()
    {
        return this.code;
    }

    public final Object getData()
    {
        return this.data;
    }

    public final Integer getDataTotal()
    {
        return this.dataTotal;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        Integer v1_6;
        int v0_9 = (this.code.hashCode() * 31);
        Integer v1_5 = this.message;
        int v2 = 0;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        Integer v1_3;
        int v0_4 = ((((v0_9 + v1_6) * 31) + Boolean.hashCode(this.success)) * 31);
        Integer v1_2 = this.data;
        if (v1_2 != null) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v0_7 = ((v0_4 + v1_3) * 31);
        Integer v1_4 = this.dataTotal;
        if (v1_4 != null) {
            v2 = v1_4.hashCode();
        }
        return (v0_7 + v2);
    }

    public final void setCode(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.code = p2;
        return;
    }

    public final void setData(Object p1)
    {
        this.data = p1;
        return;
    }

    public final void setDataTotal(Integer p1)
    {
        this.dataTotal = p1;
        return;
    }

    public final void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public final void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }

    public String toString()
    {
        return new StringBuilder("ResultBean(code=").append(this.code).append(", message=").append(this.message).append(", success=").append(this.success).append(", data=").append(this.data).append(", dataTotal=").append(this.dataTotal).append(")").toString();
    }
}

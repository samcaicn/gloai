package com.yunke.lib_http.bean;
public final class ResultBean implements java.io.Serializable {
    private String code;
    private Object data;
    private Integer dataTotal;
    private final int httpCode;
    private String message;
    private String msg;
    private final String requestId;
    private boolean success;

    public ResultBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public ResultBean(String p1, String p2, boolean p3, Object p4, Integer p5, String p6, int p7, String p8)
    {
        p1.getClass();
        this.code = p1;
        this.message = p2;
        this.success = p3;
        this.data = p4;
        this.dataTotal = p5;
        this.msg = p6;
        this.httpCode = p7;
        this.requestId = p8;
        return;
    }

    public synthetic ResultBean(String p3, String p4, boolean p5, Object p6, Integer p7, String p8, int p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = "";
        }
        if ((p11 & 2) != 0) {
            p4 = 0;
        }
        if ((p11 & 4) != 0) {
            p5 = 0;
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = Integer.valueOf(0);
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p9 = 200;
        }
        Integer v11_2;
        String v7_1;
        int v10_1;
        com.yunke.lib_http.bean.ResultBean v6_1;
        com.yunke.lib_http.bean.ResultBean v4_1;
        int v9_1;
        String v5_1;
        int v8_1;
        int v12_5;
        if ((p11 & 128) == 0) {
            v12_5 = p10;
            v11_2 = p9;
            v9_1 = p7;
            v10_1 = p8;
            v7_1 = p5;
            v8_1 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v4_1 = this;
        } else {
            v12_5 = 0;
            v10_1 = p8;
            v11_2 = p9;
            v8_1 = p6;
            v9_1 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = this;
            v5_1 = p3;
        }
        v4_1(v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_2, v12_5);
        return;
    }

    public static synthetic com.yunke.lib_http.bean.ResultBean copy$default(com.yunke.lib_http.bean.ResultBean p0, String p1, String p2, boolean p3, Object p4, Integer p5, String p6, int p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.success;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.data;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.dataTotal;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.msg;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.httpCode;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.requestId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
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

    public final String component6()
    {
        return this.msg;
    }

    public final int component7()
    {
        return this.httpCode;
    }

    public final String component8()
    {
        return this.requestId;
    }

    public final com.yunke.lib_http.bean.ResultBean copy(String p1, String p2, boolean p3, Object p4, Integer p5, String p6, int p7, String p8)
    {
        p1.getClass();
        return new com.yunke.lib_http.bean.ResultBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_http.bean.ResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.lib_http.bean.ResultBean) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.lib_http.bean.ResultBean) p5).message)) {
                        if (this.success == ((com.yunke.lib_http.bean.ResultBean) p5).success) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.lib_http.bean.ResultBean) p5).data)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataTotal, ((com.yunke.lib_http.bean.ResultBean) p5).dataTotal)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.lib_http.bean.ResultBean) p5).msg)) {
                                        if (this.httpCode == ((com.yunke.lib_http.bean.ResultBean) p5).httpCode) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.requestId, ((com.yunke.lib_http.bean.ResultBean) p5).requestId)) {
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

    public final int getHttpCode()
    {
        return this.httpCode;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getMsg()
    {
        return this.msg;
    }

    public final String getRequestId()
    {
        return this.requestId;
    }

    public final boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_12 = (this.code.hashCode() * 31);
        int v2_9 = this.message;
        int v3 = 0;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_3;
        int v0_3 = qq0.c(((v0_12 + v2_0) * 31), 31, this.success);
        int v2_2 = this.data;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_6 = ((v0_3 + v2_3) * 31);
        int v2_4 = this.dataTotal;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_8 = ((v0_6 + v2_5) * 31);
        int v2_6 = this.msg;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v0_11 = s12.c(this.httpCode, ((v0_8 + v2_7) * 31), 31);
        String v4_1 = this.requestId;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_11 + v3);
    }

    public final boolean isHttpSuccessful()
    {
        int v2_1 = this.httpCode;
        if ((200 > v2_1) || (v2_1 >= 300)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void setCode(String p1)
    {
        p1.getClass();
        this.code = p1;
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

    public final void setMsg(String p1)
    {
        this.msg = p1;
        return;
    }

    public final void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }

    public String toString()
    {
        String v2_0 = this.success;
        Object v3 = this.data;
        Integer v4 = this.dataTotal;
        String v5 = this.msg;
        int v6 = this.httpCode;
        String v10_3 = this.requestId;
        StringBuilder v0_1 = qq0.m("ResultBean(code=", this.code, ", message=", this.message, ", success=");
        v0_1.append(v2_0);
        v0_1.append(", data=");
        v0_1.append(v3);
        v0_1.append(", dataTotal=");
        qq0.u(v0_1, v4, ", msg=", v5, ", httpCode=");
        v0_1.append(v6);
        v0_1.append(", requestId=");
        v0_1.append(v10_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}

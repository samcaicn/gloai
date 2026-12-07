package com.yunke.module_auxiliary.http.bean;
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

    public synthetic ResultBean(String p4, String p5, boolean p6, Object p7, Integer p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p4 = "";
        }
        Integer v10_3;
        Object v0 = 0;
        if ((p9 & 2) == 0) {
            v10_3 = p5;
        } else {
            v10_3 = 0;
        }
        boolean v2;
        if ((p9 & 4) == 0) {
            v2 = p6;
        } else {
            v2 = 0;
        }
        if ((p9 & 8) == 0) {
            v0 = p7;
        }
        if ((p9 & 16) != 0) {
            p8 = Integer.valueOf(0);
        }
        this(p4, v10_3, v2, v0, p8);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.ResultBean copy$default(com.yunke.module_auxiliary.http.bean.ResultBean p3, String p4, String p5, boolean p6, Object p7, Integer p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p4 = p3.code;
        }
        if ((p9 & 2) != 0) {
            p5 = p3.message;
        }
        if ((p9 & 4) != 0) {
            p6 = p3.success;
        }
        if ((p9 & 8) != 0) {
            p7 = p3.data;
        }
        if ((p9 & 16) != 0) {
            p8 = p3.dataTotal;
        }
        return p3.copy(p4, p5, p6, p7, p8);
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

    public final com.yunke.module_auxiliary.http.bean.ResultBean copy(String p8, String p9, boolean p10, Object p11, Integer p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "code");
        com.yunke.module_auxiliary.http.bean.ResultBean v0_1 = new com.yunke.module_auxiliary.http.bean.ResultBean;
        v0_1(p8, p9, p10, p11, p12);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.ResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).message)) {
                        if (this.success == ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).success) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).data)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataTotal, ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).dataTotal)) {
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
        int v1_8;
        Integer v0_7 = (this.code.hashCode() * 31);
        int v1_7 = this.message;
        int v2 = 0;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        Integer v0_5;
        int v1_3 = ((Boolean.hashCode(this.success) + ((v0_7 + v1_8) * 31)) * 31);
        Integer v0_3 = this.data;
        if (v0_3 != null) {
            v0_5 = v0_3.hashCode();
        } else {
            v0_5 = 0;
        }
        int v1_5 = ((v1_3 + v0_5) * 31);
        Integer v0_6 = this.dataTotal;
        if (v0_6 != null) {
            v2 = v0_6.hashCode();
        }
        return (v1_5 + v2);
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
        boolean v2 = this.success;
        Object v3 = this.data;
        Integer v4 = this.dataTotal;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("ResultBean(code=", this.code, ", message=", this.message, ", success=");
        v0_2.append(v2);
        v0_2.append(", data=");
        v0_2.append(v3);
        v0_2.append(", dataTotal=");
        v0_2.append(v4);
        v0_2.append(")");
        return v0_2.toString();
    }
}

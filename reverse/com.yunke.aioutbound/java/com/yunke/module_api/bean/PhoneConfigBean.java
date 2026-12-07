package com.yunke.module_api.bean;
public final class PhoneConfigBean implements java.io.Serializable {
    private final String ai_dont_pop_call_result;
    private final Integer dong_yun_monthly_rate;
    private final String hide_phone;
    private final String regular_expression_hide_phone;
    private final String shan_xin;

    public PhoneConfigBean(String p1, Integer p2, String p3, String p4, String p5)
    {
        this.ai_dont_pop_call_result = p1;
        this.dong_yun_monthly_rate = p2;
        this.hide_phone = p3;
        this.regular_expression_hide_phone = p4;
        this.shan_xin = p5;
        return;
    }

    public static synthetic com.yunke.module_api.bean.PhoneConfigBean copy$default(com.yunke.module_api.bean.PhoneConfigBean p0, String p1, Integer p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.ai_dont_pop_call_result;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.dong_yun_monthly_rate;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.hide_phone;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.regular_expression_hide_phone;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.shan_xin;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.ai_dont_pop_call_result;
    }

    public final Integer component2()
    {
        return this.dong_yun_monthly_rate;
    }

    public final String component3()
    {
        return this.hide_phone;
    }

    public final String component4()
    {
        return this.regular_expression_hide_phone;
    }

    public final String component5()
    {
        return this.shan_xin;
    }

    public final com.yunke.module_api.bean.PhoneConfigBean copy(String p1, Integer p2, String p3, String p4, String p5)
    {
        return new com.yunke.module_api.bean.PhoneConfigBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PhoneConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ai_dont_pop_call_result, ((com.yunke.module_api.bean.PhoneConfigBean) p5).ai_dont_pop_call_result)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.dong_yun_monthly_rate, ((com.yunke.module_api.bean.PhoneConfigBean) p5).dong_yun_monthly_rate)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.hide_phone, ((com.yunke.module_api.bean.PhoneConfigBean) p5).hide_phone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.regular_expression_hide_phone, ((com.yunke.module_api.bean.PhoneConfigBean) p5).regular_expression_hide_phone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.shan_xin, ((com.yunke.module_api.bean.PhoneConfigBean) p5).shan_xin)) {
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

    public final String getAi_dont_pop_call_result()
    {
        return this.ai_dont_pop_call_result;
    }

    public final Integer getDong_yun_monthly_rate()
    {
        return this.dong_yun_monthly_rate;
    }

    public final String getHide_phone()
    {
        return this.hide_phone;
    }

    public final String getRegular_expression_hide_phone()
    {
        return this.regular_expression_hide_phone;
    }

    public final String getShan_xin()
    {
        return this.shan_xin;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.ai_dont_pop_call_result;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.dong_yun_monthly_rate;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.hide_phone;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.regular_expression_hide_phone;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.shan_xin;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v0_0 = this.ai_dont_pop_call_result;
        String v1_0 = this.dong_yun_monthly_rate;
        String v2 = this.hide_phone;
        String v3 = this.regular_expression_hide_phone;
        String v6_2 = this.shan_xin;
        StringBuilder v4_1 = new StringBuilder("PhoneConfigBean(ai_dont_pop_call_result=");
        v4_1.append(v0_0);
        v4_1.append(", dong_yun_monthly_rate=");
        v4_1.append(v1_0);
        v4_1.append(", hide_phone=");
        qq0.x(v4_1, v2, ", regular_expression_hide_phone=", v3, ", shan_xin=");
        return ee.k(v4_1, v6_2, ")");
    }
}

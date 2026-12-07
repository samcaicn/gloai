package com.yunke.helper.jq;
public final class JQAiUtils {
    public static final com.yunke.helper.jq.JQAiUtils a;
    public static final int b;

    static JQAiUtils()
    {
        com.yunke.helper.jq.JQAiUtils.a = new com.yunke.helper.jq.JQAiUtils();
        return;
    }

    private JQAiUtils()
    {
        return;
    }

    public final void a()
    {
        if (com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.m()) {
                retrofit2.Call v0_1 = com.yunke.login.l0.C().userId;
                com.yunke.helper.jq.JQAiUtils$getJq$2 v1_0 = "";
                if (v0_1 == null) {
                    v0_1 = "";
                }
                kotlin.Pair v2_1 = com.yunke.login.l0.C().token;
                if (v2_1 == null) {
                    v2_1 = "";
                }
                com.yunke.common.net.o v3_1 = com.yunke.login.l0.C().companyCode;
                if (v3_1 != null) {
                    v1_0 = v3_1;
                }
                if (!android.text.TextUtils.isEmpty(v1_0)) {
                    com.yunke.common.net.o v3_3 = com.yunke.common.net.d.d();
                    kotlin.Pair v4_1 = new StringBuilder();
                    v4_1.append("H.getMProbeBaseUrl()=");
                    v4_1.append(v3_3);
                    com.yunke.util.j.a("鉴权url", v4_1.toString());
                    com.yunke.common.net.d.z().g(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("captcha", v2_1), kotlin.TuplesKt.to("user_id", v0_1), kotlin.TuplesKt.to("source", Integer.valueOf(3)), kotlin.TuplesKt.to("company_code", v1_0)}))).enqueue(new com.yunke.helper.jq.JQAiUtils$getJq$2());
                    return;
                }
            } else {
                com.yunke.common.net.d.H().m().enqueue(new com.yunke.helper.jq.JQAiUtils$getJq$1());
                return;
            }
        }
        return;
    }

    public final String b()
    {
        String v0 = "JQAiUtils";
        String v2_5 = com.yunke.common.utils.b0.h("key_szyg_2_0_jq", "");
        if (!android.text.TextUtils.isEmpty(v2_5)) {
            String v2_1 = ((com.yunke.repository.model.SZYGTWOKEYModel) com.yunke.util.GsonUtils.a.a(v2_5, com.yunke.repository.model.SZYGTWOKEYModel));
            if (v2_1 != null) {
                if (!android.text.TextUtils.isEmpty(v2_1.getKey())) {
                    String v3_2 = v2_1.getKey();
                    StringBuilder v4_1 = new StringBuilder();
                    v4_1.append("获取本地鉴权key成功");
                    v4_1.append(v3_2);
                    com.yunke.util.j.c("JQAiUtils", v4_1.toString());
                    v0 = v2_1.getKey();
                    return v0;
                } else {
                }
            }
            com.yunke.util.j.c("JQAiUtils", "解析鉴权信息失败或key为空");
            this.a();
            return "";
        } else {
            com.yunke.util.j.c("JQAiUtils", "本地无鉴权信息，调用接口获取");
            this.a();
            return "";
        }
    }

    public final void c()
    {
        String v1_9 = com.yunke.common.utils.b0.h("key_szyg_2_0_jq", "");
        if (!android.text.TextUtils.isEmpty(v1_9)) {
            String v1_7 = ((com.yunke.repository.model.SZYGTWOKEYModel) com.yunke.util.GsonUtils.a.a(v1_9, com.yunke.repository.model.SZYGTWOKEYModel));
            if (v1_7 != null) {
                if (!android.text.TextUtils.isEmpty(v1_7.getExpires_at())) {
                    StringBuilder v2_7 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", java.util.Locale.getDefault()).parse(v1_7.getExpires_at());
                    if (v2_7 != null) {
                        String v3_3 = System.currentTimeMillis();
                        long v5 = v2_7.getTime();
                        long v7_0 = (v5 - v3_3);
                        if (v3_3 < v5) {
                            if (v7_0 > 900000) {
                                long v7_1 = (v7_0 / ((long) 60000));
                                String v1_10 = v1_7.getExpires_at();
                                StringBuilder v2_13 = new StringBuilder();
                                v2_13.append("鉴权未过期，剩余");
                                v2_13.append(v7_1);
                                v2_13.append("分钟。过期时间: ");
                                v2_13.append(v1_10);
                                com.yunke.util.j.c("JQAiUtils", v2_13.toString());
                                return;
                            } else {
                                long v7_2 = (v7_0 / ((long) 60000));
                                String v1_12 = v1_7.getExpires_at();
                                StringBuilder v2_17 = new StringBuilder();
                                v2_17.append("鉴权临近过期（剩余");
                                v2_17.append(v7_2);
                                v2_17.append("分钟），提前获取新的鉴权。过期时间: ");
                                v2_17.append(v1_12);
                                com.yunke.util.j.c("JQAiUtils", v2_17.toString());
                                this.a();
                                return;
                            }
                        } else {
                            String v1_14 = v1_7.getExpires_at();
                            StringBuilder v2_19 = new java.util.Date(v3_3);
                            String v3_10 = new StringBuilder();
                            v3_10.append("鉴权已过期，清空并重新获取。过期时间: ");
                            v3_10.append(v1_14);
                            v3_10.append(", 当前时间: ");
                            v3_10.append(v2_19);
                            com.yunke.util.j.c("JQAiUtils", v3_10.toString());
                            this.d();
                            this.a();
                            return;
                        }
                    } else {
                        String v1_17 = v1_7.getExpires_at();
                        StringBuilder v2_22 = new StringBuilder();
                        v2_22.append("解析过期时间失败: ");
                        v2_22.append(v1_17);
                        v2_22.append("，清空并重新获取");
                        com.yunke.util.j.c("JQAiUtils", v2_22.toString());
                        this.d();
                        this.a();
                        return;
                    }
                } else {
                }
            }
            com.yunke.util.j.c("JQAiUtils", "解析鉴权信息失败或过期时间为空，清空并重新获取");
            this.d();
            this.a();
            return;
        } else {
            com.yunke.util.j.c("JQAiUtils", "本地无鉴权信息，调用接口获取");
            this.a();
            return;
        }
    }

    public final void d()
    {
        com.yunke.common.utils.b0.s("key_szyg_2_0_jq", "");
        com.yunke.util.j.c("JQAiUtils", "清空");
        com.yunke.common.utils.b0.s("key_szyg_2_0_business_id", "");
        return;
    }
}

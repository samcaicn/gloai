package com.yunke.base.model;
public final class ServerEnvironment {
    private final String aiToken;
    private final String baseUrl;
    private final int env;
    private final String mqttAccount;
    private final String mqttPassword;
    private final String mqttUrl;
    private final String name;
    private final String newAiApi;
    private String wssUrl;
    private final String wxzCrmUrl;
    private final String yxzLoginUrl;
    private final String yxzUrl;

    public ServerEnvironment(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "baseUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wssUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "yxzUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "yxzLoginUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "wxzCrmUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newAiApi");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "mqttUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "mqttAccount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "mqttPassword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "aiToken");
        this.env = p2;
        this.name = p3;
        this.baseUrl = p4;
        this.wssUrl = p5;
        this.yxzUrl = p6;
        this.yxzLoginUrl = p7;
        this.wxzCrmUrl = p8;
        this.newAiApi = p9;
        this.mqttUrl = p10;
        this.mqttAccount = p11;
        this.mqttPassword = p12;
        this.aiToken = p13;
        return;
    }

    public static synthetic com.yunke.base.model.ServerEnvironment copy$default(com.yunke.base.model.ServerEnvironment p0, int p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.env;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.baseUrl;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.wssUrl;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.yxzUrl;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.yxzLoginUrl;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.wxzCrmUrl;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.newAiApi;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.mqttUrl;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.mqttAccount;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.mqttPassword;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.aiToken;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final int component1()
    {
        return this.env;
    }

    public final String component10()
    {
        return this.mqttAccount;
    }

    public final String component11()
    {
        return this.mqttPassword;
    }

    public final String component12()
    {
        return this.aiToken;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.baseUrl;
    }

    public final String component4()
    {
        return this.wssUrl;
    }

    public final String component5()
    {
        return this.yxzUrl;
    }

    public final String component6()
    {
        return this.yxzLoginUrl;
    }

    public final String component7()
    {
        return this.wxzCrmUrl;
    }

    public final String component8()
    {
        return this.newAiApi;
    }

    public final String component9()
    {
        return this.mqttUrl;
    }

    public final com.yunke.base.model.ServerEnvironment copy(int p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "baseUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "wssUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "yxzUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "yxzLoginUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "wxzCrmUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "newAiApi");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "mqttUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "mqttAccount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "mqttPassword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "aiToken");
        return new com.yunke.base.model.ServerEnvironment(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.ServerEnvironment)) {
                if (this.env == ((com.yunke.base.model.ServerEnvironment) p5).env) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.base.model.ServerEnvironment) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.baseUrl, ((com.yunke.base.model.ServerEnvironment) p5).baseUrl)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wssUrl, ((com.yunke.base.model.ServerEnvironment) p5).wssUrl)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.yxzUrl, ((com.yunke.base.model.ServerEnvironment) p5).yxzUrl)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.yxzLoginUrl, ((com.yunke.base.model.ServerEnvironment) p5).yxzLoginUrl)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxzCrmUrl, ((com.yunke.base.model.ServerEnvironment) p5).wxzCrmUrl)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.newAiApi, ((com.yunke.base.model.ServerEnvironment) p5).newAiApi)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.mqttUrl, ((com.yunke.base.model.ServerEnvironment) p5).mqttUrl)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.mqttAccount, ((com.yunke.base.model.ServerEnvironment) p5).mqttAccount)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.mqttPassword, ((com.yunke.base.model.ServerEnvironment) p5).mqttPassword)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiToken, ((com.yunke.base.model.ServerEnvironment) p5).aiToken)) {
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

    public final String getAiToken()
    {
        return this.aiToken;
    }

    public final String getBaseUrl()
    {
        return this.baseUrl;
    }

    public final int getEnv()
    {
        return this.env;
    }

    public final String getMqttAccount()
    {
        return this.mqttAccount;
    }

    public final String getMqttPassword()
    {
        return this.mqttPassword;
    }

    public final String getMqttUrl()
    {
        return this.mqttUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getNewAiApi()
    {
        return this.newAiApi;
    }

    public final String getWssUrl()
    {
        return this.wssUrl;
    }

    public final String getWxzCrmUrl()
    {
        return this.wxzCrmUrl;
    }

    public final String getYxzLoginUrl()
    {
        return this.yxzLoginUrl;
    }

    public final String getYxzUrl()
    {
        return this.yxzUrl;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((Integer.hashCode(this.env) * 31) + this.name.hashCode()) * 31) + this.baseUrl.hashCode()) * 31) + this.wssUrl.hashCode()) * 31) + this.yxzUrl.hashCode()) * 31) + this.yxzLoginUrl.hashCode()) * 31) + this.wxzCrmUrl.hashCode()) * 31) + this.newAiApi.hashCode()) * 31) + this.mqttUrl.hashCode()) * 31) + this.mqttAccount.hashCode()) * 31) + this.mqttPassword.hashCode()) * 31) + this.aiToken.hashCode());
    }

    public final void setWssUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wssUrl = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.env;
        String v1 = this.name;
        String v2 = this.baseUrl;
        String v3 = this.wssUrl;
        String v4 = this.yxzUrl;
        String v5 = this.yxzLoginUrl;
        String v6 = this.wxzCrmUrl;
        String v7 = this.newAiApi;
        String v8 = this.mqttUrl;
        String v9 = this.mqttAccount;
        String v10 = this.mqttPassword;
        String v13_1 = this.aiToken;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("ServerEnvironment(env=");
        v11_1.append(v0_0);
        v11_1.append(", name=");
        v11_1.append(v1);
        v11_1.append(", baseUrl=");
        v11_1.append(v2);
        v11_1.append(", wssUrl=");
        v11_1.append(v3);
        v11_1.append(", yxzUrl=");
        v11_1.append(v4);
        v11_1.append(", yxzLoginUrl=");
        v11_1.append(v5);
        v11_1.append(", wxzCrmUrl=");
        v11_1.append(v6);
        v11_1.append(", newAiApi=");
        v11_1.append(v7);
        v11_1.append(", mqttUrl=");
        v11_1.append(v8);
        v11_1.append(", mqttAccount=");
        v11_1.append(v9);
        v11_1.append(", mqttPassword=");
        v11_1.append(v10);
        v11_1.append(", aiToken=");
        v11_1.append(v13_1);
        v11_1.append(")");
        return v11_1.toString();
    }
}

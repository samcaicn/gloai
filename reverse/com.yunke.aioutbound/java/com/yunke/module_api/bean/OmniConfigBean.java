package com.yunke.module_api.bean;
public final class OmniConfigBean implements java.io.Serializable {
    private final String apiKey;
    private final String baseUrl;
    private final String beijingUrl;
    private final String model;
    private final String qwenAudioModel;
    private final String singaporeKey;
    private final String singaporeUrl;

    public OmniConfigBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public OmniConfigBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.baseUrl = p1;
        this.apiKey = p2;
        this.singaporeUrl = p3;
        this.singaporeKey = p4;
        this.beijingUrl = p5;
        this.model = p6;
        this.qwenAudioModel = p7;
        return;
    }

    public synthetic OmniConfigBean(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = 0;
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.module_api.bean.OmniConfigBean copy$default(com.yunke.module_api.bean.OmniConfigBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.baseUrl;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.apiKey;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.singaporeUrl;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.singaporeKey;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.beijingUrl;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.model;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.qwenAudioModel;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.baseUrl;
    }

    public final String component2()
    {
        return this.apiKey;
    }

    public final String component3()
    {
        return this.singaporeUrl;
    }

    public final String component4()
    {
        return this.singaporeKey;
    }

    public final String component5()
    {
        return this.beijingUrl;
    }

    public final String component6()
    {
        return this.model;
    }

    public final String component7()
    {
        return this.qwenAudioModel;
    }

    public final com.yunke.module_api.bean.OmniConfigBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        return new com.yunke.module_api.bean.OmniConfigBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.OmniConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.baseUrl, ((com.yunke.module_api.bean.OmniConfigBean) p5).baseUrl)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.apiKey, ((com.yunke.module_api.bean.OmniConfigBean) p5).apiKey)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.singaporeUrl, ((com.yunke.module_api.bean.OmniConfigBean) p5).singaporeUrl)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.singaporeKey, ((com.yunke.module_api.bean.OmniConfigBean) p5).singaporeKey)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.beijingUrl, ((com.yunke.module_api.bean.OmniConfigBean) p5).beijingUrl)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.module_api.bean.OmniConfigBean) p5).model)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.qwenAudioModel, ((com.yunke.module_api.bean.OmniConfigBean) p5).qwenAudioModel)) {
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
            return 1;
        }
    }

    public final String getApiKey()
    {
        return this.apiKey;
    }

    public final String getBaseUrl()
    {
        return this.baseUrl;
    }

    public final String getBeijingUrl()
    {
        return this.beijingUrl;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final String getQwenAudioModel()
    {
        return this.qwenAudioModel;
    }

    public final String getSingaporeKey()
    {
        return this.singaporeKey;
    }

    public final String getSingaporeUrl()
    {
        return this.singaporeUrl;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.baseUrl;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_13 = (v0_9 * 31);
        int v2_9 = this.apiKey;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        int v2_1 = this.singaporeUrl;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.singaporeKey;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.beijingUrl;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.model;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        String v3_1 = this.qwenAudioModel;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_11 + v1);
    }

    public String toString()
    {
        String v2_1 = this.singaporeUrl;
        String v3 = this.singaporeKey;
        String v4 = this.beijingUrl;
        String v5 = this.model;
        String v9_2 = this.qwenAudioModel;
        StringBuilder v0_1 = qq0.m("OmniConfigBean(baseUrl=", this.baseUrl, ", apiKey=", this.apiKey, ", singaporeUrl=");
        qq0.x(v0_1, v2_1, ", singaporeKey=", v3, ", beijingUrl=");
        qq0.x(v0_1, v4, ", model=", v5, ", qwenAudioModel=");
        return ee.k(v0_1, v9_2, ")");
    }
}

package com.yunke.home.model.request;
public final class CreateAgentRequest {
    private String avatar;
    private String business_id;
    private java.util.List dataset_ids;
    private String description;
    private Boolean enable_fallback;
    private String fallback_response;
    private Integer max_length;
    private String model_id;
    private String name;
    private String prompt;
    private String source;
    private boolean status;
    private Float temperature;
    private Integer type;
    private String user_id;
    private String user_name;
    private java.util.List variables;

    public CreateAgentRequest()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        return;
    }

    public CreateAgentRequest(String p2, String p3, String p4, String p5, String p6, String p7, java.util.List p8, Boolean p9, String p10, Integer p11, boolean p12, Float p13, Integer p14, String p15, String p16, String p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model_id");
        this.name = p2;
        this.model_id = p3;
        this.prompt = p4;
        this.avatar = p5;
        this.description = p6;
        this.business_id = p7;
        this.dataset_ids = p8;
        this.enable_fallback = p9;
        this.fallback_response = p10;
        this.max_length = p11;
        this.status = p12;
        this.temperature = p13;
        this.type = p14;
        this.user_id = p15;
        this.user_name = p16;
        this.source = p17;
        this.variables = p18;
        return;
    }

    public synthetic CreateAgentRequest(String p19, String p20, String p21, String p22, String p23, String p24, java.util.List p25, Boolean p26, String p27, Integer p28, boolean p29, Float p30, Integer p31, String p32, String p33, String p34, java.util.List p35, int p36, kotlin.jvm.internal.DefaultConstructorMarker p37)
    {
        String v1_1;
        String v2 = "";
        if ((p36 & 1) == 0) {
            v1_1 = p19;
        } else {
            v1_1 = "";
        }
        if ((p36 & 2) == 0) {
            v2 = p20;
        }
        String v3_0;
        if ((p36 & 4) == 0) {
            v3_0 = p21;
        } else {
            v3_0 = 0;
        }
        String v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p22;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p23;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p24;
        } else {
            v7_1 = 0;
        }
        java.util.List v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p25;
        } else {
            v8_1 = 0;
        }
        Boolean v9_1;
        if ((p36 & 128) == 0) {
            v9_1 = p26;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p36 & 256) == 0) {
            v10_1 = p27;
        } else {
            v10_1 = 0;
        }
        Integer v11_1;
        if ((p36 & 512) == 0) {
            v11_1 = p28;
        } else {
            v11_1 = 0;
        }
        boolean v12_1;
        if ((p36 & 1024) == 0) {
            v12_1 = p29;
        } else {
            v12_1 = 1;
        }
        Float v13_1;
        if ((p36 & 2048) == 0) {
            v13_1 = p30;
        } else {
            v13_1 = Float.valueOf(1060320051);
        }
        Integer v14_1;
        if ((p36 & 4096) == 0) {
            v14_1 = p31;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p36 & 8192) == 0) {
            v15_1 = p32;
        } else {
            v15_1 = 0;
        }
        String v4_1;
        if ((p36 & 16384) == 0) {
            v4_1 = p33;
        } else {
            v4_1 = 0;
        }
        String v16_2;
        if ((p36 & 32768) == 0) {
            v16_2 = p34;
        } else {
            v16_2 = 0;
        }
        java.util.List v36_1;
        if ((p36 & 65536) == 0) {
            v36_1 = p35;
        } else {
            v36_1 = 0;
        }
        this(v1_1, v2, v3_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v4_1, v16_2, v36_1);
        return;
    }

    public static synthetic com.yunke.home.model.request.CreateAgentRequest copy$default(com.yunke.home.model.request.CreateAgentRequest p17, String p18, String p19, String p20, String p21, String p22, String p23, java.util.List p24, Boolean p25, String p26, Integer p27, boolean p28, Float p29, Integer p30, String p31, String p32, String p33, java.util.List p34, int p35, Object p36)
    {
        String v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.name;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.model_id;
        }
        String v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.prompt;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.avatar;
        }
        String v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.description;
        }
        String v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.business_id;
        }
        java.util.List v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.dataset_ids;
        }
        Boolean v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.enable_fallback;
        }
        String v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.fallback_response;
        }
        Integer v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.max_length;
        }
        boolean v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.status;
        }
        Float v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.temperature;
        }
        Integer v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.type;
        }
        String v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.user_id;
        }
        String v2_3;
        com.yunke.home.model.request.CreateAgentRequest v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.user_name;
        }
        java.util.List v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.source;
        }
        String v20_1;
        String v21_1;
        Integer v31_1;
        String v27_1;
        String v35_1;
        Float v30_1;
        com.yunke.home.model.request.CreateAgentRequest v19_1;
        String v32_1;
        boolean v29_1;
        java.util.List v34_1;
        String v22_1;
        java.util.List v25_1;
        com.yunke.home.model.request.CreateAgentRequest v18_1;
        String v33_1;
        Integer v28_1;
        Boolean v26_1;
        String v23_1;
        String v24_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.variables;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final String component1()
    {
        return this.name;
    }

    public final Integer component10()
    {
        return this.max_length;
    }

    public final boolean component11()
    {
        return this.status;
    }

    public final Float component12()
    {
        return this.temperature;
    }

    public final Integer component13()
    {
        return this.type;
    }

    public final String component14()
    {
        return this.user_id;
    }

    public final String component15()
    {
        return this.user_name;
    }

    public final String component16()
    {
        return this.source;
    }

    public final java.util.List component17()
    {
        return this.variables;
    }

    public final String component2()
    {
        return this.model_id;
    }

    public final String component3()
    {
        return this.prompt;
    }

    public final String component4()
    {
        return this.avatar;
    }

    public final String component5()
    {
        return this.description;
    }

    public final String component6()
    {
        return this.business_id;
    }

    public final java.util.List component7()
    {
        return this.dataset_ids;
    }

    public final Boolean component8()
    {
        return this.enable_fallback;
    }

    public final String component9()
    {
        return this.fallback_response;
    }

    public final com.yunke.home.model.request.CreateAgentRequest copy(String p20, String p21, String p22, String p23, String p24, String p25, java.util.List p26, Boolean p27, String p28, Integer p29, boolean p30, Float p31, Integer p32, String p33, String p34, String p35, java.util.List p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "model_id");
        return new com.yunke.home.model.request.CreateAgentRequest(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.CreateAgentRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.CreateAgentRequest) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_id, ((com.yunke.home.model.request.CreateAgentRequest) p5).model_id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.home.model.request.CreateAgentRequest) p5).prompt)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatar, ((com.yunke.home.model.request.CreateAgentRequest) p5).avatar)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.home.model.request.CreateAgentRequest) p5).description)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.home.model.request.CreateAgentRequest) p5).business_id)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_ids, ((com.yunke.home.model.request.CreateAgentRequest) p5).dataset_ids)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.enable_fallback, ((com.yunke.home.model.request.CreateAgentRequest) p5).enable_fallback)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.fallback_response, ((com.yunke.home.model.request.CreateAgentRequest) p5).fallback_response)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.max_length, ((com.yunke.home.model.request.CreateAgentRequest) p5).max_length)) {
                                                        if (this.status == ((com.yunke.home.model.request.CreateAgentRequest) p5).status) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.temperature, ((com.yunke.home.model.request.CreateAgentRequest) p5).temperature)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.home.model.request.CreateAgentRequest) p5).type)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.home.model.request.CreateAgentRequest) p5).user_id)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_name, ((com.yunke.home.model.request.CreateAgentRequest) p5).user_name)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.request.CreateAgentRequest) p5).source)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.home.model.request.CreateAgentRequest) p5).variables)) {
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

    public final String getAvatar()
    {
        return this.avatar;
    }

    public final String getBusiness_id()
    {
        return this.business_id;
    }

    public final java.util.List getDataset_ids()
    {
        return this.dataset_ids;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final Boolean getEnable_fallback()
    {
        return this.enable_fallback;
    }

    public final String getFallback_response()
    {
        return this.fallback_response;
    }

    public final Integer getMax_length()
    {
        return this.max_length;
    }

    public final String getModel_id()
    {
        return this.model_id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPrompt()
    {
        return this.prompt;
    }

    public final String getSource()
    {
        return this.source;
    }

    public final boolean getStatus()
    {
        return this.status;
    }

    public final Float getTemperature()
    {
        return this.temperature;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public final String getUser_name()
    {
        return this.user_name;
    }

    public final java.util.List getVariables()
    {
        return this.variables;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_27 = (((this.name.hashCode() * 31) + this.model_id.hashCode()) * 31);
        int v1_26 = this.prompt;
        int v2 = 0;
        if (v1_26 != 0) {
            v1_1 = v1_26.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_5 = ((v0_27 + v1_1) * 31);
        int v1_2 = this.avatar;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_8 = ((v0_5 + v1_3) * 31);
        int v1_4 = this.description;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_11 = ((v0_8 + v1_5) * 31);
        int v1_6 = this.business_id;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_10;
        int v0_13 = ((v0_11 + v1_7) * 31);
        int v1_8 = this.dataset_ids;
        if (v1_8 != 0) {
            v1_10 = v1_8.hashCode();
        } else {
            v1_10 = 0;
        }
        int v1_12;
        int v0_15 = ((v0_13 + v1_10) * 31);
        int v1_11 = this.enable_fallback;
        if (v1_11 != 0) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v1_14;
        int v0_17 = ((v0_15 + v1_12) * 31);
        int v1_13 = this.fallback_response;
        if (v1_13 != 0) {
            v1_14 = v1_13.hashCode();
        } else {
            v1_14 = 0;
        }
        int v1_17;
        int v0_19 = ((v0_17 + v1_14) * 31);
        int v1_15 = this.max_length;
        if (v1_15 != 0) {
            v1_17 = v1_15.hashCode();
        } else {
            v1_17 = 0;
        }
        int v1_21;
        int v0_24 = ((((v0_19 + v1_17) * 31) + Boolean.hashCode(this.status)) * 31);
        int v1_20 = this.temperature;
        if (v1_20 != 0) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        int v1_23;
        int v0_26 = ((v0_24 + v1_21) * 31);
        int v1_22 = this.type;
        if (v1_22 != 0) {
            v1_23 = v1_22.hashCode();
        } else {
            v1_23 = 0;
        }
        int v1_25;
        int v0_29 = ((v0_26 + v1_23) * 31);
        int v1_24 = this.user_id;
        if (v1_24 != 0) {
            v1_25 = v1_24.hashCode();
        } else {
            v1_25 = 0;
        }
        int v1_28;
        int v0_31 = ((v0_29 + v1_25) * 31);
        int v1_27 = this.user_name;
        if (v1_27 != 0) {
            v1_28 = v1_27.hashCode();
        } else {
            v1_28 = 0;
        }
        int v1_0;
        int v0_33 = ((v0_31 + v1_28) * 31);
        int v1_29 = this.source;
        if (v1_29 != 0) {
            v1_0 = v1_29.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_33 + v1_0) * 31);
        java.util.List v3_1 = this.variables;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public final void setAvatar(String p1)
    {
        this.avatar = p1;
        return;
    }

    public final void setBusiness_id(String p1)
    {
        this.business_id = p1;
        return;
    }

    public final void setDataset_ids(java.util.List p1)
    {
        this.dataset_ids = p1;
        return;
    }

    public final void setDescription(String p1)
    {
        this.description = p1;
        return;
    }

    public final void setEnable_fallback(Boolean p1)
    {
        this.enable_fallback = p1;
        return;
    }

    public final void setFallback_response(String p1)
    {
        this.fallback_response = p1;
        return;
    }

    public final void setMax_length(Integer p1)
    {
        this.max_length = p1;
        return;
    }

    public final void setModel_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_id = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setPrompt(String p1)
    {
        this.prompt = p1;
        return;
    }

    public final void setSource(String p1)
    {
        this.source = p1;
        return;
    }

    public final void setStatus(boolean p1)
    {
        this.status = p1;
        return;
    }

    public final void setTemperature(Float p1)
    {
        this.temperature = p1;
        return;
    }

    public final void setType(Integer p1)
    {
        this.type = p1;
        return;
    }

    public final void setUser_id(String p1)
    {
        this.user_id = p1;
        return;
    }

    public final void setUser_name(String p1)
    {
        this.user_name = p1;
        return;
    }

    public final void setVariables(java.util.List p1)
    {
        this.variables = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.name;
        String v2 = this.model_id;
        String v3 = this.prompt;
        String v4 = this.avatar;
        String v5 = this.description;
        String v6 = this.business_id;
        java.util.List v7 = this.dataset_ids;
        Boolean v8 = this.enable_fallback;
        String v9 = this.fallback_response;
        Integer v10 = this.max_length;
        boolean v11 = this.status;
        Float v12 = this.temperature;
        Integer v13 = this.type;
        String v14 = this.user_id;
        String v16 = this.user_name;
        String v15_1 = this.source;
        java.util.List v18_1 = this.variables;
        String v0_3 = new StringBuilder();
        String v17 = v15_1;
        v0_3.append("CreateAgentRequest(name=");
        v0_3.append(v1_0);
        v0_3.append(", model_id=");
        v0_3.append(v2);
        v0_3.append(", prompt=");
        v0_3.append(v3);
        v0_3.append(", avatar=");
        v0_3.append(v4);
        v0_3.append(", description=");
        v0_3.append(v5);
        v0_3.append(", business_id=");
        v0_3.append(v6);
        v0_3.append(", dataset_ids=");
        v0_3.append(v7);
        v0_3.append(", enable_fallback=");
        v0_3.append(v8);
        v0_3.append(", fallback_response=");
        v0_3.append(v9);
        v0_3.append(", max_length=");
        v0_3.append(v10);
        v0_3.append(", status=");
        v0_3.append(v11);
        v0_3.append(", temperature=");
        v0_3.append(v12);
        v0_3.append(", type=");
        v0_3.append(v13);
        v0_3.append(", user_id=");
        v0_3.append(v14);
        v0_3.append(", user_name=");
        v0_3.append(v16);
        v0_3.append(", source=");
        v0_3.append(v17);
        v0_3.append(", variables=");
        v0_3.append(v18_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}

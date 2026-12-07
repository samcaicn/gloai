package com.yunke.repository.model;
public final class CreateAgentBodyModel implements java.io.Serializable {
    private String business_id;
    private Boolean create_knowledge_base;
    private java.util.List dataset_ids;
    private String description;
    private java.util.List documents;
    private Boolean enable_fallback;
    private String fallback_response;
    private Integer max_length;
    private String model_id;
    private String name;
    private String prompt;
    private String source;
    private Boolean status;
    private Float temperature;
    private Integer type;
    private String user_id;
    private String user_name;
    private java.util.List variables;

    public CreateAgentBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
        return;
    }

    public CreateAgentBodyModel(String p2, java.util.List p3, java.util.List p4, String p5, Boolean p6, String p7, Integer p8, String p9, String p10, String p11, Boolean p12, Boolean p13, Float p14, Integer p15, String p16, String p17, String p18, java.util.List p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        this.business_id = p2;
        this.dataset_ids = p3;
        this.documents = p4;
        this.description = p5;
        this.enable_fallback = p6;
        this.fallback_response = p7;
        this.max_length = p8;
        this.model_id = p9;
        this.name = p10;
        this.prompt = p11;
        this.status = p12;
        this.create_knowledge_base = p13;
        this.temperature = p14;
        this.type = p15;
        this.user_id = p16;
        this.user_name = p17;
        this.source = p18;
        this.variables = p19;
        return;
    }

    public synthetic CreateAgentBodyModel(String p20, java.util.List p21, java.util.List p22, String p23, Boolean p24, String p25, Integer p26, String p27, String p28, String p29, Boolean p30, Boolean p31, Float p32, Integer p33, String p34, String p35, String p36, java.util.List p37, int p38, kotlin.jvm.internal.DefaultConstructorMarker p39)
    {
        String v1_1;
        if ((p38 & 1) == 0) {
            v1_1 = p20;
        } else {
            v1_1 = 0;
        }
        java.util.List v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p21;
        } else {
            v3_1 = 0;
        }
        java.util.List v4_0;
        if ((p38 & 4) == 0) {
            v4_0 = p22;
        } else {
            v4_0 = 0;
        }
        String v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = 0;
        }
        Boolean v6_1;
        if ((p38 & 16) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p38 & 32) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = 0;
        }
        Integer v8_1;
        if ((p38 & 64) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        String v10 = "";
        if ((p38 & 128) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = "";
        }
        if ((p38 & 256) == 0) {
            v10 = p28;
        }
        String v11_2;
        if ((p38 & 512) == 0) {
            v11_2 = p29;
        } else {
            v11_2 = 0;
        }
        Boolean v12_1;
        if ((p38 & 1024) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = 0;
        }
        Boolean v13_1;
        if ((p38 & 2048) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = 0;
        }
        Float v14_1;
        if ((p38 & 4096) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = 0;
        }
        Integer v15_1;
        if ((p38 & 8192) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = 0;
        }
        String v2_1;
        if ((p38 & 16384) == 0) {
            v2_1 = p34;
        } else {
            v2_1 = 0;
        }
        String v16_2;
        if ((p38 & 32768) == 0) {
            v16_2 = p35;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p38 & 65536) == 0) {
            v17_2 = p36;
        } else {
            v17_2 = 0;
        }
        java.util.List v38_1;
        if ((p38 & 131072) == 0) {
            v38_1 = p37;
        } else {
            v38_1 = 0;
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10, v11_2, v12_1, v13_1, v14_1, v15_1, v2_1, v16_2, v17_2, v38_1);
        return;
    }

    public static synthetic com.yunke.repository.model.CreateAgentBodyModel copy$default(com.yunke.repository.model.CreateAgentBodyModel p17, String p18, java.util.List p19, java.util.List p20, String p21, Boolean p22, String p23, Integer p24, String p25, String p26, String p27, Boolean p28, Boolean p29, Float p30, Integer p31, String p32, String p33, String p34, java.util.List p35, int p36, Object p37)
    {
        String v2_1;
        if ((p36 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.business_id;
        }
        java.util.List v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.dataset_ids;
        }
        java.util.List v4_1;
        if ((p36 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.documents;
        }
        String v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.description;
        }
        Boolean v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.enable_fallback;
        }
        String v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.fallback_response;
        }
        Integer v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.max_length;
        }
        String v9_1;
        if ((p36 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.model_id;
        }
        String v10_1;
        if ((p36 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.name;
        }
        String v11_1;
        if ((p36 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.prompt;
        }
        Boolean v12_1;
        if ((p36 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.status;
        }
        Boolean v13_1;
        if ((p36 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.create_knowledge_base;
        }
        Float v14_1;
        if ((p36 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.temperature;
        }
        Integer v15_1;
        if ((p36 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.type;
        }
        String v2_3;
        if ((p36 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.user_id;
        }
        java.util.List v1_1;
        if ((p36 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.user_name;
        }
        java.util.List v1_2;
        if ((p36 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.source;
        }
        String v36_1;
        java.util.List v35_1;
        if ((p36 & 131072) == 0) {
            v36_1 = p35;
            v35_1 = v1_2;
        } else {
            v35_1 = v1_2;
            v36_1 = p17.variables;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v35_1, v36_1);
    }

    public final String component1()
    {
        return this.business_id;
    }

    public final String component10()
    {
        return this.prompt;
    }

    public final Boolean component11()
    {
        return this.status;
    }

    public final Boolean component12()
    {
        return this.create_knowledge_base;
    }

    public final Float component13()
    {
        return this.temperature;
    }

    public final Integer component14()
    {
        return this.type;
    }

    public final String component15()
    {
        return this.user_id;
    }

    public final String component16()
    {
        return this.user_name;
    }

    public final String component17()
    {
        return this.source;
    }

    public final java.util.List component18()
    {
        return this.variables;
    }

    public final java.util.List component2()
    {
        return this.dataset_ids;
    }

    public final java.util.List component3()
    {
        return this.documents;
    }

    public final String component4()
    {
        return this.description;
    }

    public final Boolean component5()
    {
        return this.enable_fallback;
    }

    public final String component6()
    {
        return this.fallback_response;
    }

    public final Integer component7()
    {
        return this.max_length;
    }

    public final String component8()
    {
        return this.model_id;
    }

    public final String component9()
    {
        return this.name;
    }

    public final com.yunke.repository.model.CreateAgentBodyModel copy(String p21, java.util.List p22, java.util.List p23, String p24, Boolean p25, String p26, Integer p27, String p28, String p29, String p30, Boolean p31, Boolean p32, Float p33, Integer p34, String p35, String p36, String p37, java.util.List p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "name");
        return new com.yunke.repository.model.CreateAgentBodyModel(p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.CreateAgentBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.CreateAgentBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_ids, ((com.yunke.repository.model.CreateAgentBodyModel) p5).dataset_ids)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.documents, ((com.yunke.repository.model.CreateAgentBodyModel) p5).documents)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.repository.model.CreateAgentBodyModel) p5).description)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.enable_fallback, ((com.yunke.repository.model.CreateAgentBodyModel) p5).enable_fallback)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fallback_response, ((com.yunke.repository.model.CreateAgentBodyModel) p5).fallback_response)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.max_length, ((com.yunke.repository.model.CreateAgentBodyModel) p5).max_length)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_id, ((com.yunke.repository.model.CreateAgentBodyModel) p5).model_id)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.CreateAgentBodyModel) p5).name)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.repository.model.CreateAgentBodyModel) p5).prompt)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.repository.model.CreateAgentBodyModel) p5).status)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.create_knowledge_base, ((com.yunke.repository.model.CreateAgentBodyModel) p5).create_knowledge_base)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.temperature, ((com.yunke.repository.model.CreateAgentBodyModel) p5).temperature)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.CreateAgentBodyModel) p5).type)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.repository.model.CreateAgentBodyModel) p5).user_id)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_name, ((com.yunke.repository.model.CreateAgentBodyModel) p5).user_name)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.repository.model.CreateAgentBodyModel) p5).source)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.repository.model.CreateAgentBodyModel) p5).variables)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getBusiness_id()
    {
        return this.business_id;
    }

    public final Boolean getCreate_knowledge_base()
    {
        return this.create_knowledge_base;
    }

    public final java.util.List getDataset_ids()
    {
        return this.dataset_ids;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final java.util.List getDocuments()
    {
        return this.documents;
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

    public final Boolean getStatus()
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
        int v0_15;
        int v0_0 = this.business_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_15 = v0_0.hashCode();
        } else {
            v0_15 = 0;
        }
        java.util.List v2_0;
        int v0_24 = (v0_15 * 31);
        java.util.List v2_24 = this.dataset_ids;
        if (v2_24 != null) {
            v2_0 = v2_24.hashCode();
        } else {
            v2_0 = 0;
        }
        java.util.List v2_7;
        int v0_8 = ((v0_24 + v2_0) * 31);
        java.util.List v2_6 = this.documents;
        if (v2_6 != null) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        java.util.List v2_9;
        int v0_10 = ((v0_8 + v2_7) * 31);
        java.util.List v2_8 = this.description;
        if (v2_8 != null) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        java.util.List v2_11;
        int v0_12 = ((v0_10 + v2_9) * 31);
        java.util.List v2_10 = this.enable_fallback;
        if (v2_10 != null) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        java.util.List v2_13;
        int v0_14 = ((v0_12 + v2_11) * 31);
        java.util.List v2_12 = this.fallback_response;
        if (v2_12 != null) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        java.util.List v2_15;
        int v0_17 = ((v0_14 + v2_13) * 31);
        java.util.List v2_14 = this.max_length;
        if (v2_14 != null) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        java.util.List v2_21;
        int v0_23 = ((((((v0_17 + v2_15) * 31) + this.model_id.hashCode()) * 31) + this.name.hashCode()) * 31);
        java.util.List v2_20 = this.prompt;
        if (v2_20 != null) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        java.util.List v2_23;
        int v0_26 = ((v0_23 + v2_21) * 31);
        java.util.List v2_22 = this.status;
        if (v2_22 != null) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        java.util.List v2_26;
        int v0_28 = ((v0_26 + v2_23) * 31);
        java.util.List v2_25 = this.create_knowledge_base;
        if (v2_25 != null) {
            v2_26 = v2_25.hashCode();
        } else {
            v2_26 = 0;
        }
        java.util.List v2_28;
        int v0_30 = ((v0_28 + v2_26) * 31);
        java.util.List v2_27 = this.temperature;
        if (v2_27 != null) {
            v2_28 = v2_27.hashCode();
        } else {
            v2_28 = 0;
        }
        java.util.List v2_30;
        int v0_32 = ((v0_30 + v2_28) * 31);
        java.util.List v2_29 = this.type;
        if (v2_29 != null) {
            v2_30 = v2_29.hashCode();
        } else {
            v2_30 = 0;
        }
        java.util.List v2_32;
        int v0_34 = ((v0_32 + v2_30) * 31);
        java.util.List v2_31 = this.user_id;
        if (v2_31 != null) {
            v2_32 = v2_31.hashCode();
        } else {
            v2_32 = 0;
        }
        java.util.List v2_2;
        int v0_1 = ((v0_34 + v2_32) * 31);
        java.util.List v2_1 = this.user_name;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        java.util.List v2_4;
        int v0_3 = ((v0_1 + v2_2) * 31);
        java.util.List v2_3 = this.source;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_5 = ((v0_3 + v2_4) * 31);
        java.util.List v2_5 = this.variables;
        if (v2_5 != null) {
            v1 = v2_5.hashCode();
        }
        return (v0_5 + v1);
    }

    public final void setBusiness_id(String p1)
    {
        this.business_id = p1;
        return;
    }

    public final void setCreate_knowledge_base(Boolean p1)
    {
        this.create_knowledge_base = p1;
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

    public final void setDocuments(java.util.List p1)
    {
        this.documents = p1;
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

    public final void setStatus(Boolean p1)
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
        String v1_0 = this.business_id;
        java.util.List v2 = this.dataset_ids;
        java.util.List v3 = this.documents;
        String v4 = this.description;
        Boolean v5 = this.enable_fallback;
        String v6 = this.fallback_response;
        Integer v7 = this.max_length;
        String v8 = this.model_id;
        String v9 = this.name;
        String v10 = this.prompt;
        Boolean v11 = this.status;
        Boolean v12 = this.create_knowledge_base;
        Float v13 = this.temperature;
        Integer v14 = this.type;
        String v16 = this.user_id;
        String v17 = this.user_name;
        String v18 = this.source;
        String v15_3 = this.variables;
        String v0_2 = new StringBuilder();
        java.util.List v19 = v15_3;
        v0_2.append("CreateAgentBodyModel(business_id=");
        v0_2.append(v1_0);
        v0_2.append(", dataset_ids=");
        v0_2.append(v2);
        v0_2.append(", documents=");
        v0_2.append(v3);
        v0_2.append(", description=");
        v0_2.append(v4);
        v0_2.append(", enable_fallback=");
        v0_2.append(v5);
        v0_2.append(", fallback_response=");
        v0_2.append(v6);
        v0_2.append(", max_length=");
        v0_2.append(v7);
        v0_2.append(", model_id=");
        v0_2.append(v8);
        v0_2.append(", name=");
        v0_2.append(v9);
        v0_2.append(", prompt=");
        v0_2.append(v10);
        v0_2.append(", status=");
        v0_2.append(v11);
        v0_2.append(", create_knowledge_base=");
        v0_2.append(v12);
        v0_2.append(", temperature=");
        v0_2.append(v13);
        v0_2.append(", type=");
        v0_2.append(v14);
        v0_2.append(", user_id=");
        v0_2.append(v16);
        v0_2.append(", user_name=");
        v0_2.append(v17);
        v0_2.append(", source=");
        v0_2.append(v18);
        v0_2.append(", variables=");
        v0_2.append(v19);
        v0_2.append(")");
        return v0_2.toString();
    }
}

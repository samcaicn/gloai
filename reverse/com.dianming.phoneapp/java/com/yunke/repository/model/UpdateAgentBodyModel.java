package com.yunke.repository.model;
public final class UpdateAgentBodyModel implements java.io.Serializable {
    private String business_id;
    private java.util.Map dataset_documents;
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

    public UpdateAgentBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
        return;
    }

    public UpdateAgentBodyModel(String p1, java.util.List p2, java.util.List p3, java.util.Map p4, String p5, String p6, Boolean p7, String p8, Integer p9, String p10, String p11, String p12, Boolean p13, Float p14, Integer p15, String p16, String p17, java.util.List p18)
    {
        this.business_id = p1;
        this.dataset_ids = p2;
        this.documents = p3;
        this.dataset_documents = p4;
        this.description = p5;
        this.source = p6;
        this.enable_fallback = p7;
        this.fallback_response = p8;
        this.max_length = p9;
        this.model_id = p10;
        this.name = p11;
        this.prompt = p12;
        this.status = p13;
        this.temperature = p14;
        this.type = p15;
        this.user_id = p16;
        this.user_name = p17;
        this.variables = p18;
        return;
    }

    public synthetic UpdateAgentBodyModel(String p20, java.util.List p21, java.util.List p22, java.util.Map p23, String p24, String p25, Boolean p26, String p27, Integer p28, String p29, String p30, String p31, Boolean p32, Float p33, Integer p34, String p35, String p36, java.util.List p37, int p38, kotlin.jvm.internal.DefaultConstructorMarker p39)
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
        java.util.Map v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = 0;
        }
        String v6_1;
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
        Boolean v8_1;
        if ((p38 & 64) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p38 & 128) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = 0;
        }
        Integer v10_1;
        if ((p38 & 256) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p38 & 512) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p38 & 1024) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p38 & 2048) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = 0;
        }
        Boolean v14_1;
        if ((p38 & 4096) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = 0;
        }
        Float v15_1;
        if ((p38 & 8192) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = 0;
        }
        Integer v2_1;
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
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v16_2, v17_2, v38_1);
        return;
    }

    public static synthetic com.yunke.repository.model.UpdateAgentBodyModel copy$default(com.yunke.repository.model.UpdateAgentBodyModel p17, String p18, java.util.List p19, java.util.List p20, java.util.Map p21, String p22, String p23, Boolean p24, String p25, Integer p26, String p27, String p28, String p29, Boolean p30, Float p31, Integer p32, String p33, String p34, java.util.List p35, int p36, Object p37)
    {
        Integer v2_1;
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
        java.util.Map v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.dataset_documents;
        }
        String v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.description;
        }
        String v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.source;
        }
        Boolean v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.enable_fallback;
        }
        String v9_1;
        if ((p36 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.fallback_response;
        }
        Integer v10_1;
        if ((p36 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.max_length;
        }
        String v11_1;
        if ((p36 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.model_id;
        }
        String v12_1;
        if ((p36 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.name;
        }
        String v13_1;
        if ((p36 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.prompt;
        }
        Boolean v14_1;
        if ((p36 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.status;
        }
        Float v15_1;
        if ((p36 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.temperature;
        }
        Integer v2_3;
        if ((p36 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.type;
        }
        java.util.List v1_1;
        if ((p36 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.user_id;
        }
        java.util.List v1_2;
        if ((p36 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.user_name;
        }
        java.util.List v35_1;
        String v36_1;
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
        return this.model_id;
    }

    public final String component11()
    {
        return this.name;
    }

    public final String component12()
    {
        return this.prompt;
    }

    public final Boolean component13()
    {
        return this.status;
    }

    public final Float component14()
    {
        return this.temperature;
    }

    public final Integer component15()
    {
        return this.type;
    }

    public final String component16()
    {
        return this.user_id;
    }

    public final String component17()
    {
        return this.user_name;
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

    public final java.util.Map component4()
    {
        return this.dataset_documents;
    }

    public final String component5()
    {
        return this.description;
    }

    public final String component6()
    {
        return this.source;
    }

    public final Boolean component7()
    {
        return this.enable_fallback;
    }

    public final String component8()
    {
        return this.fallback_response;
    }

    public final Integer component9()
    {
        return this.max_length;
    }

    public final com.yunke.repository.model.UpdateAgentBodyModel copy(String p20, java.util.List p21, java.util.List p22, java.util.Map p23, String p24, String p25, Boolean p26, String p27, Integer p28, String p29, String p30, String p31, Boolean p32, Float p33, Integer p34, String p35, String p36, java.util.List p37)
    {
        return new com.yunke.repository.model.UpdateAgentBodyModel(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.UpdateAgentBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).business_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_ids, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).dataset_ids)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.documents, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).documents)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataset_documents, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).dataset_documents)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).description)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).source)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.enable_fallback, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).enable_fallback)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fallback_response, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).fallback_response)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.max_length, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).max_length)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_id, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).model_id)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).name)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).prompt)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).status)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.temperature, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).temperature)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).type)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).user_id)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_name, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).user_name)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.repository.model.UpdateAgentBodyModel) p5).variables)) {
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

    public final java.util.Map getDataset_documents()
    {
        return this.dataset_documents;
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
        int v0_16;
        int v0_0 = this.business_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_16 = v0_0.hashCode();
        } else {
            v0_16 = 0;
        }
        java.util.List v2_0;
        int v0_23 = (v0_16 * 31);
        java.util.List v2_23 = this.dataset_ids;
        if (v2_23 != null) {
            v2_0 = v2_23.hashCode();
        } else {
            v2_0 = 0;
        }
        java.util.List v2_8;
        int v0_9 = ((v0_23 + v2_0) * 31);
        java.util.List v2_7 = this.documents;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        java.util.List v2_10;
        int v0_11 = ((v0_9 + v2_8) * 31);
        java.util.List v2_9 = this.dataset_documents;
        if (v2_9 != null) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        java.util.List v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        java.util.List v2_11 = this.description;
        if (v2_11 != null) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        java.util.List v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        java.util.List v2_13 = this.source;
        if (v2_13 != null) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        java.util.List v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        java.util.List v2_15 = this.enable_fallback;
        if (v2_15 != null) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        java.util.List v2_18;
        int v0_20 = ((v0_18 + v2_16) * 31);
        java.util.List v2_17 = this.fallback_response;
        if (v2_17 != null) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        java.util.List v2_20;
        int v0_22 = ((v0_20 + v2_18) * 31);
        java.util.List v2_19 = this.max_length;
        if (v2_19 != null) {
            v2_20 = v2_19.hashCode();
        } else {
            v2_20 = 0;
        }
        java.util.List v2_22;
        int v0_25 = ((v0_22 + v2_20) * 31);
        java.util.List v2_21 = this.model_id;
        if (v2_21 != null) {
            v2_22 = v2_21.hashCode();
        } else {
            v2_22 = 0;
        }
        java.util.List v2_25;
        int v0_27 = ((v0_25 + v2_22) * 31);
        java.util.List v2_24 = this.name;
        if (v2_24 != null) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        java.util.List v2_27;
        int v0_29 = ((v0_27 + v2_25) * 31);
        java.util.List v2_26 = this.prompt;
        if (v2_26 != null) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        java.util.List v2_29;
        int v0_31 = ((v0_29 + v2_27) * 31);
        java.util.List v2_28 = this.status;
        if (v2_28 != null) {
            v2_29 = v2_28.hashCode();
        } else {
            v2_29 = 0;
        }
        java.util.List v2_31;
        int v0_33 = ((v0_31 + v2_29) * 31);
        java.util.List v2_30 = this.temperature;
        if (v2_30 != null) {
            v2_31 = v2_30.hashCode();
        } else {
            v2_31 = 0;
        }
        java.util.List v2_1;
        int v0_35 = ((v0_33 + v2_31) * 31);
        java.util.List v2_32 = this.type;
        if (v2_32 != null) {
            v2_1 = v2_32.hashCode();
        } else {
            v2_1 = 0;
        }
        java.util.List v2_3;
        int v0_2 = ((v0_35 + v2_1) * 31);
        java.util.List v2_2 = this.user_id;
        if (v2_2 != null) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        java.util.List v2_5;
        int v0_4 = ((v0_2 + v2_3) * 31);
        java.util.List v2_4 = this.user_name;
        if (v2_4 != null) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v0_6 = ((v0_4 + v2_5) * 31);
        java.util.List v2_6 = this.variables;
        if (v2_6 != null) {
            v1 = v2_6.hashCode();
        }
        return (v0_6 + v1);
    }

    public final void setBusiness_id(String p1)
    {
        this.business_id = p1;
        return;
    }

    public final void setDataset_documents(java.util.Map p1)
    {
        this.dataset_documents = p1;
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

    public final void setModel_id(String p1)
    {
        this.model_id = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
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
        java.util.Map v4 = this.dataset_documents;
        String v5 = this.description;
        String v6 = this.source;
        Boolean v7 = this.enable_fallback;
        String v8 = this.fallback_response;
        Integer v9 = this.max_length;
        String v10 = this.model_id;
        String v11 = this.name;
        String v12 = this.prompt;
        Boolean v13 = this.status;
        Float v14 = this.temperature;
        Integer v16 = this.type;
        String v17 = this.user_id;
        String v18 = this.user_name;
        String v15_3 = this.variables;
        String v0_2 = new StringBuilder();
        java.util.List v19 = v15_3;
        v0_2.append("UpdateAgentBodyModel(business_id=");
        v0_2.append(v1_0);
        v0_2.append(", dataset_ids=");
        v0_2.append(v2);
        v0_2.append(", documents=");
        v0_2.append(v3);
        v0_2.append(", dataset_documents=");
        v0_2.append(v4);
        v0_2.append(", description=");
        v0_2.append(v5);
        v0_2.append(", source=");
        v0_2.append(v6);
        v0_2.append(", enable_fallback=");
        v0_2.append(v7);
        v0_2.append(", fallback_response=");
        v0_2.append(v8);
        v0_2.append(", max_length=");
        v0_2.append(v9);
        v0_2.append(", model_id=");
        v0_2.append(v10);
        v0_2.append(", name=");
        v0_2.append(v11);
        v0_2.append(", prompt=");
        v0_2.append(v12);
        v0_2.append(", status=");
        v0_2.append(v13);
        v0_2.append(", temperature=");
        v0_2.append(v14);
        v0_2.append(", type=");
        v0_2.append(v16);
        v0_2.append(", user_id=");
        v0_2.append(v17);
        v0_2.append(", user_name=");
        v0_2.append(v18);
        v0_2.append(", variables=");
        v0_2.append(v19);
        v0_2.append(")");
        return v0_2.toString();
    }
}

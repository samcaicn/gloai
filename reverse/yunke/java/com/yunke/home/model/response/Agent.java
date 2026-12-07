package com.yunke.home.model.response;
public final class Agent {
    private final String avatar;
    private final java.util.List datasets;
    private final String description;
    private boolean enable_fallback;
    private boolean enable_rewrite;
    private final String fallback_response;
    private float hybrid_weight;
    private final String id;
    private boolean include_qa_tags;
    private boolean isChoose;
    private boolean is_deleted;
    private String method;
    private final com.yunke.home.model.response.Model model;
    private final String model_id;
    private final String name;
    private final String prompt;
    private int rerank_top_k;
    private int rrf_top_k;
    private float threshold;
    private int top_k;
    private final int type;
    private boolean use_rrf;
    private java.util.List variables;

    public Agent(String p2, String p3, String p4, String p5, String p6, java.util.List p7, com.yunke.home.model.response.Model p8, int p9, String p10, String p11, boolean p12, boolean p13, int p14, int p15, float p16, String p17, boolean p18, int p19, boolean p20, float p21, boolean p22, java.util.List p23, boolean p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "prompt");
        this.id = p2;
        this.name = p3;
        this.description = p4;
        this.avatar = p5;
        this.model_id = p6;
        this.datasets = p7;
        this.model = p8;
        this.type = p9;
        this.prompt = p10;
        this.fallback_response = p11;
        this.enable_fallback = p12;
        this.enable_rewrite = p13;
        this.top_k = p14;
        this.rerank_top_k = p15;
        this.hybrid_weight = p16;
        this.method = p17;
        this.use_rrf = p18;
        this.rrf_top_k = p19;
        this.include_qa_tags = p20;
        this.threshold = p21;
        this.is_deleted = p22;
        this.variables = p23;
        this.isChoose = p24;
        return;
    }

    public synthetic Agent(String p28, String p29, String p30, String p31, String p32, java.util.List p33, com.yunke.home.model.response.Model p34, int p35, String p36, String p37, boolean p38, boolean p39, int p40, int p41, float p42, String p43, boolean p44, int p45, boolean p46, float p47, boolean p48, java.util.List p49, boolean p50, int p51, kotlin.jvm.internal.DefaultConstructorMarker p52)
    {
        boolean v14;
        if ((p51 & 1024) == 0) {
            v14 = p38;
        } else {
            v14 = 0;
        }
        boolean v15;
        if ((p51 & 2048) == 0) {
            v15 = p39;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p51 & 4096) == 0) {
            v16 = p40;
        } else {
            v16 = 20;
        }
        int v17;
        if ((p51 & 8192) == 0) {
            v17 = p41;
        } else {
            v17 = 5;
        }
        float v18;
        if ((p51 & 16384) == 0) {
            v18 = p42;
        } else {
            v18 = 1056964608;
        }
        String v19;
        if ((32768 & p51) == 0) {
            v19 = p43;
        } else {
            v19 = 0;
        }
        boolean v20;
        if ((65536 & p51) == 0) {
            v20 = p44;
        } else {
            v20 = 0;
        }
        int v21;
        if ((131072 & p51) == 0) {
            v21 = p45;
        } else {
            v21 = 10;
        }
        boolean v22;
        if ((262144 & p51) == 0) {
            v22 = p46;
        } else {
            v22 = 0;
        }
        float v23;
        if ((524288 & p51) == 0) {
            v23 = p47;
        } else {
            v23 = 1056964608;
        }
        boolean v24;
        if ((1048576 & p51) == 0) {
            v24 = p48;
        } else {
            v24 = 0;
        }
        java.util.List v25;
        if ((2097152 & p51) == 0) {
            v25 = p49;
        } else {
            v25 = 0;
        }
        boolean v26;
        if ((p51 & 4194304) == 0) {
            v26 = p50;
        } else {
            v26 = 0;
        }
        this(p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26);
        return;
    }

    public static synthetic com.yunke.home.model.response.Agent copy$default(com.yunke.home.model.response.Agent p17, String p18, String p19, String p20, String p21, String p22, java.util.List p23, com.yunke.home.model.response.Model p24, int p25, String p26, String p27, boolean p28, boolean p29, int p30, int p31, float p32, String p33, boolean p34, int p35, boolean p36, float p37, boolean p38, java.util.List p39, boolean p40, int p41, Object p42)
    {
        float v2_1;
        if ((p41 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p41 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.name;
        }
        String v4_1;
        if ((p41 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.description;
        }
        String v5_1;
        if ((p41 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.avatar;
        }
        String v6_1;
        if ((p41 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.model_id;
        }
        java.util.List v7_1;
        if ((p41 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.datasets;
        }
        com.yunke.home.model.response.Model v8_1;
        if ((p41 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.model;
        }
        int v9_1;
        if ((p41 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.type;
        }
        String v10_1;
        if ((p41 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.prompt;
        }
        String v11_1;
        if ((p41 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.fallback_response;
        }
        boolean v12_1;
        if ((p41 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.enable_fallback;
        }
        boolean v13_1;
        if ((p41 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.enable_rewrite;
        }
        int v14_1;
        if ((p41 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.top_k;
        }
        int v15_1;
        if ((p41 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.rerank_top_k;
        }
        float v2_3;
        if ((p41 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.hybrid_weight;
        }
        boolean v1_3;
        if ((p41 & 32768) == 0) {
            v1_3 = p33;
        } else {
            v1_3 = p17.method;
        }
        boolean v1_4;
        if ((p41 & 65536) == 0) {
            v1_4 = p34;
        } else {
            v1_4 = p17.use_rrf;
        }
        boolean v1_5;
        if ((p41 & 131072) == 0) {
            v1_5 = p35;
        } else {
            v1_5 = p17.rrf_top_k;
        }
        boolean v1_6;
        if ((p41 & 262144) == 0) {
            v1_6 = p36;
        } else {
            v1_6 = p17.include_qa_tags;
        }
        boolean v1_7;
        if ((p41 & 524288) == 0) {
            v1_7 = p37;
        } else {
            v1_7 = p17.threshold;
        }
        boolean v1_8;
        if ((p41 & 1048576) == 0) {
            v1_8 = p38;
        } else {
            v1_8 = p17.is_deleted;
        }
        boolean v1_1;
        if ((p41 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.variables;
        }
        boolean v40_1;
        java.util.List v41_1;
        if ((p41 & 4194304) == 0) {
            v41_1 = p40;
            v40_1 = v1_1;
        } else {
            v40_1 = v1_1;
            v41_1 = p17.isChoose;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v40_1, v41_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.fallback_response;
    }

    public final boolean component11()
    {
        return this.enable_fallback;
    }

    public final boolean component12()
    {
        return this.enable_rewrite;
    }

    public final int component13()
    {
        return this.top_k;
    }

    public final int component14()
    {
        return this.rerank_top_k;
    }

    public final float component15()
    {
        return this.hybrid_weight;
    }

    public final String component16()
    {
        return this.method;
    }

    public final boolean component17()
    {
        return this.use_rrf;
    }

    public final int component18()
    {
        return this.rrf_top_k;
    }

    public final boolean component19()
    {
        return this.include_qa_tags;
    }

    public final String component2()
    {
        return this.name;
    }

    public final float component20()
    {
        return this.threshold;
    }

    public final boolean component21()
    {
        return this.is_deleted;
    }

    public final java.util.List component22()
    {
        return this.variables;
    }

    public final boolean component23()
    {
        return this.isChoose;
    }

    public final String component3()
    {
        return this.description;
    }

    public final String component4()
    {
        return this.avatar;
    }

    public final String component5()
    {
        return this.model_id;
    }

    public final java.util.List component6()
    {
        return this.datasets;
    }

    public final com.yunke.home.model.response.Model component7()
    {
        return this.model;
    }

    public final int component8()
    {
        return this.type;
    }

    public final String component9()
    {
        return this.prompt;
    }

    public final com.yunke.home.model.response.Agent copy(String p26, String p27, String p28, String p29, String p30, java.util.List p31, com.yunke.home.model.response.Model p32, int p33, String p34, String p35, boolean p36, boolean p37, int p38, int p39, float p40, String p41, boolean p42, int p43, boolean p44, float p45, boolean p46, java.util.List p47, boolean p48)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "prompt");
        return new com.yunke.home.model.response.Agent(p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.Agent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.Agent) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.Agent) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.home.model.response.Agent) p5).description)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatar, ((com.yunke.home.model.response.Agent) p5).avatar)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_id, ((com.yunke.home.model.response.Agent) p5).model_id)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.datasets, ((com.yunke.home.model.response.Agent) p5).datasets)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.home.model.response.Agent) p5).model)) {
                                            if (this.type == ((com.yunke.home.model.response.Agent) p5).type) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.home.model.response.Agent) p5).prompt)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fallback_response, ((com.yunke.home.model.response.Agent) p5).fallback_response)) {
                                                        if (this.enable_fallback == ((com.yunke.home.model.response.Agent) p5).enable_fallback) {
                                                            if (this.enable_rewrite == ((com.yunke.home.model.response.Agent) p5).enable_rewrite) {
                                                                if (this.top_k == ((com.yunke.home.model.response.Agent) p5).top_k) {
                                                                    if (this.rerank_top_k == ((com.yunke.home.model.response.Agent) p5).rerank_top_k) {
                                                                        if (Float.compare(this.hybrid_weight, ((com.yunke.home.model.response.Agent) p5).hybrid_weight) == 0) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.method, ((com.yunke.home.model.response.Agent) p5).method)) {
                                                                                if (this.use_rrf == ((com.yunke.home.model.response.Agent) p5).use_rrf) {
                                                                                    if (this.rrf_top_k == ((com.yunke.home.model.response.Agent) p5).rrf_top_k) {
                                                                                        if (this.include_qa_tags == ((com.yunke.home.model.response.Agent) p5).include_qa_tags) {
                                                                                            if (Float.compare(this.threshold, ((com.yunke.home.model.response.Agent) p5).threshold) == 0) {
                                                                                                if (this.is_deleted == ((com.yunke.home.model.response.Agent) p5).is_deleted) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.home.model.response.Agent) p5).variables)) {
                                                                                                        if (this.isChoose == ((com.yunke.home.model.response.Agent) p5).isChoose) {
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

    public final java.util.List getDatasets()
    {
        return this.datasets;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final boolean getEnable_fallback()
    {
        return this.enable_fallback;
    }

    public final boolean getEnable_rewrite()
    {
        return this.enable_rewrite;
    }

    public final String getFallback_response()
    {
        return this.fallback_response;
    }

    public final float getHybrid_weight()
    {
        return this.hybrid_weight;
    }

    public final String getId()
    {
        return this.id;
    }

    public final boolean getInclude_qa_tags()
    {
        return this.include_qa_tags;
    }

    public final String getMethod()
    {
        return this.method;
    }

    public final com.yunke.home.model.response.Model getModel()
    {
        return this.model;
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

    public final int getRerank_top_k()
    {
        return this.rerank_top_k;
    }

    public final int getRrf_top_k()
    {
        return this.rrf_top_k;
    }

    public final float getThreshold()
    {
        return this.threshold;
    }

    public final int getTop_k()
    {
        return this.top_k;
    }

    public final int getType()
    {
        return this.type;
    }

    public final boolean getUse_rrf()
    {
        return this.use_rrf;
    }

    public final java.util.List getVariables()
    {
        return this.variables;
    }

    public int hashCode()
    {
        java.util.List v1_7;
        int v0_37 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        java.util.List v1_36 = this.description;
        int v2 = 0;
        if (v1_36 != null) {
            v1_7 = v1_36.hashCode();
        } else {
            v1_7 = 0;
        }
        java.util.List v1_9;
        int v0_11 = ((v0_37 + v1_7) * 31);
        java.util.List v1_8 = this.avatar;
        if (v1_8 != null) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        java.util.List v1_13;
        int v0_16 = ((((v0_11 + v1_9) * 31) + this.model_id.hashCode()) * 31);
        java.util.List v1_12 = this.datasets;
        if (v1_12 != null) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        java.util.List v1_22;
        int v0_25 = ((((((((v0_16 + v1_13) * 31) + this.model.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.prompt.hashCode()) * 31);
        java.util.List v1_21 = this.fallback_response;
        if (v1_21 != null) {
            v1_22 = v1_21.hashCode();
        } else {
            v1_22 = 0;
        }
        java.util.List v1_35;
        int v0_39 = ((((((((((((v0_25 + v1_22) * 31) + Boolean.hashCode(this.enable_fallback)) * 31) + Boolean.hashCode(this.enable_rewrite)) * 31) + Integer.hashCode(this.top_k)) * 31) + Integer.hashCode(this.rerank_top_k)) * 31) + Float.hashCode(this.hybrid_weight)) * 31);
        java.util.List v1_34 = this.method;
        if (v1_34 != null) {
            v1_35 = v1_34.hashCode();
        } else {
            v1_35 = 0;
        }
        int v0_6 = ((((((((((((v0_39 + v1_35) * 31) + Boolean.hashCode(this.use_rrf)) * 31) + Integer.hashCode(this.rrf_top_k)) * 31) + Boolean.hashCode(this.include_qa_tags)) * 31) + Float.hashCode(this.threshold)) * 31) + Boolean.hashCode(this.is_deleted)) * 31);
        java.util.List v1_6 = this.variables;
        if (v1_6 != null) {
            v2 = v1_6.hashCode();
        }
        return (((v0_6 + v2) * 31) + Boolean.hashCode(this.isChoose));
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final boolean is_deleted()
    {
        return this.is_deleted;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setEnable_fallback(boolean p1)
    {
        this.enable_fallback = p1;
        return;
    }

    public final void setEnable_rewrite(boolean p1)
    {
        this.enable_rewrite = p1;
        return;
    }

    public final void setHybrid_weight(float p1)
    {
        this.hybrid_weight = p1;
        return;
    }

    public final void setInclude_qa_tags(boolean p1)
    {
        this.include_qa_tags = p1;
        return;
    }

    public final void setMethod(String p1)
    {
        this.method = p1;
        return;
    }

    public final void setRerank_top_k(int p1)
    {
        this.rerank_top_k = p1;
        return;
    }

    public final void setRrf_top_k(int p1)
    {
        this.rrf_top_k = p1;
        return;
    }

    public final void setThreshold(float p1)
    {
        this.threshold = p1;
        return;
    }

    public final void setTop_k(int p1)
    {
        this.top_k = p1;
        return;
    }

    public final void setUse_rrf(boolean p1)
    {
        this.use_rrf = p1;
        return;
    }

    public final void setVariables(java.util.List p1)
    {
        this.variables = p1;
        return;
    }

    public final void set_deleted(boolean p1)
    {
        this.is_deleted = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.name;
        String v3 = this.description;
        String v4 = this.avatar;
        String v5 = this.model_id;
        java.util.List v6 = this.datasets;
        com.yunke.home.model.response.Model v7 = this.model;
        int v8 = this.type;
        String v9 = this.prompt;
        String v10 = this.fallback_response;
        boolean v11 = this.enable_fallback;
        boolean v12 = this.enable_rewrite;
        int v13 = this.top_k;
        int v14 = this.rerank_top_k;
        float v16 = this.hybrid_weight;
        String v17 = this.method;
        boolean v18 = this.use_rrf;
        int v19 = this.rrf_top_k;
        boolean v20 = this.include_qa_tags;
        float v21 = this.threshold;
        boolean v22 = this.is_deleted;
        String v15_7 = this.variables;
        boolean v24_1 = this.isChoose;
        String v0_4 = new StringBuilder();
        java.util.List v23 = v15_7;
        v0_4.append("Agent(id=");
        v0_4.append(v1_0);
        v0_4.append(", name=");
        v0_4.append(v2);
        v0_4.append(", description=");
        v0_4.append(v3);
        v0_4.append(", avatar=");
        v0_4.append(v4);
        v0_4.append(", model_id=");
        v0_4.append(v5);
        v0_4.append(", datasets=");
        v0_4.append(v6);
        v0_4.append(", model=");
        v0_4.append(v7);
        v0_4.append(", type=");
        v0_4.append(v8);
        v0_4.append(", prompt=");
        v0_4.append(v9);
        v0_4.append(", fallback_response=");
        v0_4.append(v10);
        v0_4.append(", enable_fallback=");
        v0_4.append(v11);
        v0_4.append(", enable_rewrite=");
        v0_4.append(v12);
        v0_4.append(", top_k=");
        v0_4.append(v13);
        v0_4.append(", rerank_top_k=");
        v0_4.append(v14);
        v0_4.append(", hybrid_weight=");
        v0_4.append(v16);
        v0_4.append(", method=");
        v0_4.append(v17);
        v0_4.append(", use_rrf=");
        v0_4.append(v18);
        v0_4.append(", rrf_top_k=");
        v0_4.append(v19);
        v0_4.append(", include_qa_tags=");
        v0_4.append(v20);
        v0_4.append(", threshold=");
        v0_4.append(v21);
        v0_4.append(", is_deleted=");
        v0_4.append(v22);
        v0_4.append(", variables=");
        v0_4.append(v23);
        v0_4.append(", isChoose=");
        v0_4.append(v24_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}

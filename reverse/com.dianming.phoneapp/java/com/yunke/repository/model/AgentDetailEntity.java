package com.yunke.repository.model;
public final class AgentDetailEntity implements java.io.Serializable {
    private com.yunke.repository.model.AgentBusinessInfo business;
    private com.yunke.repository.model.AgentCompanyInfo company;
    private String created_at;
    private java.util.List datasets;
    private String description;
    private boolean enable_fallback;
    private boolean enable_rewrite;
    private String fallback_response;
    private float hybrid_weight;
    private String id;
    private boolean include_qa_tags;
    private boolean is_deleted;
    private boolean knowledge_base_status;
    private int max_length;
    private String method;
    private com.yunke.repository.model.AgentModelInfo model;
    private String model_id;
    private String name;
    private String prompt;
    private int rerank_top_k;
    private int rrf_top_k;
    private boolean status;
    private float temperature;
    private float threshold;
    private int top_k;
    private int type;
    private String updated_at;
    private boolean use_rrf;
    private String user_id;
    private String user_name;
    private java.util.List variables;

    public AgentDetailEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2147483647, 0);
        return;
    }

    public AgentDetailEntity(String p4, String p5, String p6, String p7, String p8, String p9, String p10, boolean p11, float p12, int p13, int p14, boolean p15, String p16, boolean p17, int p18, int p19, float p20, String p21, boolean p22, int p23, boolean p24, float p25, boolean p26, boolean p27, String p28, String p29, com.yunke.repository.model.AgentBusinessInfo p30, com.yunke.repository.model.AgentCompanyInfo p31, java.util.List p32, com.yunke.repository.model.AgentModelInfo p33, java.util.List p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "created_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "updated_at");
        this.id = p4;
        this.name = p5;
        this.description = p6;
        this.prompt = p7;
        this.model_id = p8;
        this.user_id = p9;
        this.user_name = p10;
        this.status = p11;
        this.temperature = p12;
        this.max_length = p13;
        this.type = p14;
        this.enable_fallback = p15;
        this.fallback_response = p16;
        this.enable_rewrite = p17;
        this.top_k = p18;
        this.rerank_top_k = p19;
        this.hybrid_weight = p20;
        this.method = p21;
        this.use_rrf = p22;
        this.rrf_top_k = p23;
        this.include_qa_tags = p24;
        this.threshold = p25;
        this.is_deleted = p26;
        this.knowledge_base_status = p27;
        this.created_at = p28;
        this.updated_at = p29;
        this.business = p30;
        this.company = p31;
        this.datasets = p32;
        this.model = p33;
        this.variables = p34;
        return;
    }

    public synthetic AgentDetailEntity(String p32, String p33, String p34, String p35, String p36, String p37, String p38, boolean p39, float p40, int p41, int p42, boolean p43, String p44, boolean p45, int p46, int p47, float p48, String p49, boolean p50, int p51, boolean p52, float p53, boolean p54, boolean p55, String p56, String p57, com.yunke.repository.model.AgentBusinessInfo p58, com.yunke.repository.model.AgentCompanyInfo p59, java.util.List p60, com.yunke.repository.model.AgentModelInfo p61, java.util.List p62, int p63, kotlin.jvm.internal.DefaultConstructorMarker p64)
    {
        int v1_1;
        String v2 = "";
        if ((p63 & 1) == 0) {
            v1_1 = p32;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p63 & 2) == 0) {
            v3_1 = p33;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p63 & 4) == 0) {
            v4_1 = p34;
        } else {
            v4_1 = 0;
        }
        String v6_1;
        if ((p63 & 8) == 0) {
            v6_1 = p35;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p63 & 16) == 0) {
            v7_1 = p36;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p63 & 32) == 0) {
            v8_1 = p37;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p63 & 64) == 0) {
            v9_1 = p38;
        } else {
            v9_1 = 0;
        }
        boolean v10_1;
        int v11 = 1;
        if ((p63 & 128) == 0) {
            v10_1 = p39;
        } else {
            v10_1 = 1;
        }
        float v12_1;
        if ((p63 & 256) == 0) {
            v12_1 = p40;
        } else {
            v12_1 = 1060320051;
        }
        int v13_1;
        if ((p63 & 512) == 0) {
            v13_1 = p41;
        } else {
            v13_1 = 10;
        }
        if ((p63 & 1024) == 0) {
            v11 = p42;
        }
        boolean v15_2;
        boolean v16 = 0;
        if ((p63 & 2048) == 0) {
            v15_2 = p43;
        } else {
            v15_2 = 0;
        }
        String v5_1;
        if ((p63 & 4096) == 0) {
            v5_1 = p44;
        } else {
            v5_1 = 0;
        }
        boolean v14_1;
        if ((p63 & 8192) == 0) {
            v14_1 = p45;
        } else {
            v14_1 = 0;
        }
        int v1_3;
        if ((p63 & 16384) == 0) {
            v1_3 = p46;
        } else {
            v1_3 = 20;
        }
        int v17_2;
        if ((p63 & 32768) == 0) {
            v17_2 = p47;
        } else {
            v17_2 = 5;
        }
        float v18_2;
        float v19 = 1056964608;
        if ((p63 & 65536) == 0) {
            v18_2 = p48;
        } else {
            v18_2 = 1056964608;
        }
        String v20_2;
        if ((p63 & 131072) == 0) {
            v20_2 = p49;
        } else {
            v20_2 = 0;
        }
        boolean v21_2;
        if ((p63 & 262144) == 0) {
            v21_2 = p50;
        } else {
            v21_2 = 0;
        }
        int v22_2;
        if ((p63 & 524288) == 0) {
            v22_2 = p51;
        } else {
            v22_2 = 10;
        }
        boolean v23_2;
        if ((p63 & 1048576) == 0) {
            v23_2 = p52;
        } else {
            v23_2 = 0;
        }
        if ((p63 & 2097152) == 0) {
            v19 = p53;
        }
        boolean v24_1;
        if ((p63 & 4194304) == 0) {
            v24_1 = p54;
        } else {
            v24_1 = 0;
        }
        if ((p63 & 8388608) == 0) {
            v16 = p55;
        }
        String v25_4;
        if ((p63 & 16777216) == 0) {
            v25_4 = p56;
        } else {
            v25_4 = "";
        }
        if ((p63 & 33554432) == 0) {
            v2 = p57;
        }
        com.yunke.repository.model.AgentBusinessInfo v26_4;
        if ((p63 & 67108864) == 0) {
            v26_4 = p58;
        } else {
            v26_4 = 0;
        }
        com.yunke.repository.model.AgentCompanyInfo v27_2;
        if ((p63 & 134217728) == 0) {
            v27_2 = p59;
        } else {
            v27_2 = 0;
        }
        java.util.List v28_2;
        if ((p63 & 268435456) == 0) {
            v28_2 = p60;
        } else {
            v28_2 = 0;
        }
        com.yunke.repository.model.AgentModelInfo v29_2;
        if ((p63 & 536870912) == 0) {
            v29_2 = p61;
        } else {
            v29_2 = 0;
        }
        java.util.List v63_1;
        if ((p63 & 1073741824) == 0) {
            v63_1 = p62;
        } else {
            v63_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v6_1, v7_1, v8_1, v9_1, v10_1, v12_1, v13_1, v11, v15_2, v5_1, v14_1, v1_3, v17_2, v18_2, v20_2, v21_2, v22_2, v23_2, v19, v24_1, v16, v25_4, v2, v26_4, v27_2, v28_2, v29_2, v63_1);
        return;
    }

    public static synthetic com.yunke.repository.model.AgentDetailEntity copy$default(com.yunke.repository.model.AgentDetailEntity p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, boolean p25, float p26, int p27, int p28, boolean p29, String p30, boolean p31, int p32, int p33, float p34, String p35, boolean p36, int p37, boolean p38, float p39, boolean p40, boolean p41, String p42, String p43, com.yunke.repository.model.AgentBusinessInfo p44, com.yunke.repository.model.AgentCompanyInfo p45, java.util.List p46, com.yunke.repository.model.AgentModelInfo p47, java.util.List p48, int p49, Object p50)
    {
        int v2_1;
        if ((p49 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p49 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.name;
        }
        String v4_1;
        if ((p49 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.description;
        }
        String v5_1;
        if ((p49 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.prompt;
        }
        String v6_1;
        if ((p49 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.model_id;
        }
        String v7_1;
        if ((p49 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.user_id;
        }
        String v8_1;
        if ((p49 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.user_name;
        }
        boolean v9_1;
        if ((p49 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.status;
        }
        float v10_1;
        if ((p49 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.temperature;
        }
        int v11_1;
        if ((p49 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.max_length;
        }
        int v12_1;
        if ((p49 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.type;
        }
        boolean v13_1;
        if ((p49 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.enable_fallback;
        }
        String v14_1;
        if ((p49 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.fallback_response;
        }
        boolean v15_1;
        if ((p49 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.enable_rewrite;
        }
        int v2_3;
        if ((p49 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.top_k;
        }
        java.util.List v1_11;
        if ((p49 & 32768) == 0) {
            v1_11 = p33;
        } else {
            v1_11 = p17.rerank_top_k;
        }
        java.util.List v1_12;
        if ((p49 & 65536) == 0) {
            v1_12 = p34;
        } else {
            v1_12 = p17.hybrid_weight;
        }
        java.util.List v1_13;
        if ((p49 & 131072) == 0) {
            v1_13 = p35;
        } else {
            v1_13 = p17.method;
        }
        java.util.List v1_14;
        if ((p49 & 262144) == 0) {
            v1_14 = p36;
        } else {
            v1_14 = p17.use_rrf;
        }
        java.util.List v1_15;
        if ((p49 & 524288) == 0) {
            v1_15 = p37;
        } else {
            v1_15 = p17.rrf_top_k;
        }
        java.util.List v1_16;
        if ((p49 & 1048576) == 0) {
            v1_16 = p38;
        } else {
            v1_16 = p17.include_qa_tags;
        }
        java.util.List v1_1;
        if ((p49 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.threshold;
        }
        java.util.List v1_2;
        if ((p49 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.is_deleted;
        }
        java.util.List v1_3;
        if ((p49 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.knowledge_base_status;
        }
        java.util.List v1_4;
        if ((p49 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.created_at;
        }
        java.util.List v1_5;
        if ((p49 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.updated_at;
        }
        java.util.List v1_6;
        if ((p49 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.business;
        }
        java.util.List v1_7;
        if ((p49 & 134217728) == 0) {
            v1_7 = p45;
        } else {
            v1_7 = p17.company;
        }
        java.util.List v1_8;
        if ((p49 & 268435456) == 0) {
            v1_8 = p46;
        } else {
            v1_8 = p17.datasets;
        }
        java.util.List v1_9;
        if ((p49 & 536870912) == 0) {
            v1_9 = p47;
        } else {
            v1_9 = p17.model;
        }
        com.yunke.repository.model.AgentModelInfo v49_1;
        java.util.List v48_1;
        if ((p49 & 1073741824) == 0) {
            v49_1 = p48;
            v48_1 = v1_9;
        } else {
            v48_1 = v1_9;
            v49_1 = p17.variables;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_11, v1_12, v1_13, v1_14, v1_15, v1_16, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v48_1, v49_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.max_length;
    }

    public final int component11()
    {
        return this.type;
    }

    public final boolean component12()
    {
        return this.enable_fallback;
    }

    public final String component13()
    {
        return this.fallback_response;
    }

    public final boolean component14()
    {
        return this.enable_rewrite;
    }

    public final int component15()
    {
        return this.top_k;
    }

    public final int component16()
    {
        return this.rerank_top_k;
    }

    public final float component17()
    {
        return this.hybrid_weight;
    }

    public final String component18()
    {
        return this.method;
    }

    public final boolean component19()
    {
        return this.use_rrf;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component20()
    {
        return this.rrf_top_k;
    }

    public final boolean component21()
    {
        return this.include_qa_tags;
    }

    public final float component22()
    {
        return this.threshold;
    }

    public final boolean component23()
    {
        return this.is_deleted;
    }

    public final boolean component24()
    {
        return this.knowledge_base_status;
    }

    public final String component25()
    {
        return this.created_at;
    }

    public final String component26()
    {
        return this.updated_at;
    }

    public final com.yunke.repository.model.AgentBusinessInfo component27()
    {
        return this.business;
    }

    public final com.yunke.repository.model.AgentCompanyInfo component28()
    {
        return this.company;
    }

    public final java.util.List component29()
    {
        return this.datasets;
    }

    public final String component3()
    {
        return this.description;
    }

    public final com.yunke.repository.model.AgentModelInfo component30()
    {
        return this.model;
    }

    public final java.util.List component31()
    {
        return this.variables;
    }

    public final String component4()
    {
        return this.prompt;
    }

    public final String component5()
    {
        return this.model_id;
    }

    public final String component6()
    {
        return this.user_id;
    }

    public final String component7()
    {
        return this.user_name;
    }

    public final boolean component8()
    {
        return this.status;
    }

    public final float component9()
    {
        return this.temperature;
    }

    public final com.yunke.repository.model.AgentDetailEntity copy(String p34, String p35, String p36, String p37, String p38, String p39, String p40, boolean p41, float p42, int p43, int p44, boolean p45, String p46, boolean p47, int p48, int p49, float p50, String p51, boolean p52, int p53, boolean p54, float p55, boolean p56, boolean p57, String p58, String p59, com.yunke.repository.model.AgentBusinessInfo p60, com.yunke.repository.model.AgentCompanyInfo p61, java.util.List p62, com.yunke.repository.model.AgentModelInfo p63, java.util.List p64)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "created_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p59, "updated_at");
        return new com.yunke.repository.model.AgentDetailEntity(p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p60, p61, p62, p63, p64);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AgentDetailEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.AgentDetailEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.AgentDetailEntity) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.repository.model.AgentDetailEntity) p5).description)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.repository.model.AgentDetailEntity) p5).prompt)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_id, ((com.yunke.repository.model.AgentDetailEntity) p5).model_id)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.repository.model.AgentDetailEntity) p5).user_id)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_name, ((com.yunke.repository.model.AgentDetailEntity) p5).user_name)) {
                                            if (this.status == ((com.yunke.repository.model.AgentDetailEntity) p5).status) {
                                                if (Float.compare(this.temperature, ((com.yunke.repository.model.AgentDetailEntity) p5).temperature) == 0) {
                                                    if (this.max_length == ((com.yunke.repository.model.AgentDetailEntity) p5).max_length) {
                                                        if (this.type == ((com.yunke.repository.model.AgentDetailEntity) p5).type) {
                                                            if (this.enable_fallback == ((com.yunke.repository.model.AgentDetailEntity) p5).enable_fallback) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.fallback_response, ((com.yunke.repository.model.AgentDetailEntity) p5).fallback_response)) {
                                                                    if (this.enable_rewrite == ((com.yunke.repository.model.AgentDetailEntity) p5).enable_rewrite) {
                                                                        if (this.top_k == ((com.yunke.repository.model.AgentDetailEntity) p5).top_k) {
                                                                            if (this.rerank_top_k == ((com.yunke.repository.model.AgentDetailEntity) p5).rerank_top_k) {
                                                                                if (Float.compare(this.hybrid_weight, ((com.yunke.repository.model.AgentDetailEntity) p5).hybrid_weight) == 0) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.method, ((com.yunke.repository.model.AgentDetailEntity) p5).method)) {
                                                                                        if (this.use_rrf == ((com.yunke.repository.model.AgentDetailEntity) p5).use_rrf) {
                                                                                            if (this.rrf_top_k == ((com.yunke.repository.model.AgentDetailEntity) p5).rrf_top_k) {
                                                                                                if (this.include_qa_tags == ((com.yunke.repository.model.AgentDetailEntity) p5).include_qa_tags) {
                                                                                                    if (Float.compare(this.threshold, ((com.yunke.repository.model.AgentDetailEntity) p5).threshold) == 0) {
                                                                                                        if (this.is_deleted == ((com.yunke.repository.model.AgentDetailEntity) p5).is_deleted) {
                                                                                                            if (this.knowledge_base_status == ((com.yunke.repository.model.AgentDetailEntity) p5).knowledge_base_status) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.created_at, ((com.yunke.repository.model.AgentDetailEntity) p5).created_at)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updated_at, ((com.yunke.repository.model.AgentDetailEntity) p5).updated_at)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.business, ((com.yunke.repository.model.AgentDetailEntity) p5).business)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.repository.model.AgentDetailEntity) p5).company)) {
                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.datasets, ((com.yunke.repository.model.AgentDetailEntity) p5).datasets)) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.repository.model.AgentDetailEntity) p5).model)) {
                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.repository.model.AgentDetailEntity) p5).variables)) {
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

    public final com.yunke.repository.model.AgentBusinessInfo getBusiness()
    {
        return this.business;
    }

    public final com.yunke.repository.model.AgentCompanyInfo getCompany()
    {
        return this.company;
    }

    public final String getCreated_at()
    {
        return this.created_at;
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

    public final boolean getKnowledge_base_status()
    {
        return this.knowledge_base_status;
    }

    public final int getMax_length()
    {
        return this.max_length;
    }

    public final String getMethod()
    {
        return this.method;
    }

    public final com.yunke.repository.model.AgentModelInfo getModel()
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

    public final boolean getStatus()
    {
        return this.status;
    }

    public final float getTemperature()
    {
        return this.temperature;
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

    public final String getUpdated_at()
    {
        return this.updated_at;
    }

    public final boolean getUse_rrf()
    {
        return this.use_rrf;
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
        java.util.List v1_9;
        int v0_54 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        java.util.List v1_48 = this.description;
        int v2 = 0;
        if (v1_48 != null) {
            v1_9 = v1_48.hashCode();
        } else {
            v1_9 = 0;
        }
        java.util.List v1_24;
        int v0_24 = ((v0_54 + v1_9) * 31);
        java.util.List v1_22 = this.prompt;
        if (v1_22 != null) {
            v1_24 = v1_22.hashCode();
        } else {
            v1_24 = 0;
        }
        java.util.List v1_28;
        int v0_34 = ((((v0_24 + v1_24) * 31) + this.model_id.hashCode()) * 31);
        java.util.List v1_27 = this.user_id;
        if (v1_27 != null) {
            v1_28 = v1_27.hashCode();
        } else {
            v1_28 = 0;
        }
        java.util.List v1_30;
        int v0_37 = ((v0_34 + v1_28) * 31);
        java.util.List v1_29 = this.user_name;
        if (v1_29 != null) {
            v1_30 = v1_29.hashCode();
        } else {
            v1_30 = 0;
        }
        java.util.List v1_32 = this.status;
        boolean v3 = 1;
        if (v1_32 != null) {
            v1_32 = 1;
        }
        int v0_46 = (((((((((v0_37 + v1_30) * 31) + v1_32) * 31) + Float.hashCode(this.temperature)) * 31) + Integer.hashCode(this.max_length)) * 31) + Integer.hashCode(this.type));
        java.util.List v1_40 = this.enable_fallback;
        if (v1_40 != null) {
            v1_40 = 1;
        }
        java.util.List v1_42;
        int v0_49 = (((v0_46 * 31) + v1_40) * 31);
        java.util.List v1_41 = this.fallback_response;
        if (v1_41 != null) {
            v1_42 = v1_41.hashCode();
        } else {
            v1_42 = 0;
        }
        java.util.List v1_43 = this.enable_rewrite;
        if (v1_43 != null) {
            v1_43 = 1;
        }
        java.util.List v1_0;
        int v0_61 = ((((((((((v0_49 + v1_42) * 31) + v1_43) * 31) + Integer.hashCode(this.top_k)) * 31) + Integer.hashCode(this.rerank_top_k)) * 31) + Float.hashCode(this.hybrid_weight)) * 31);
        java.util.List v1_51 = this.method;
        if (v1_51 != null) {
            v1_0 = v1_51.hashCode();
        } else {
            v1_0 = 0;
        }
        java.util.List v1_1 = this.use_rrf;
        if (v1_1 != null) {
            v1_1 = 1;
        }
        int v0_5 = (((((v0_61 + v1_0) * 31) + v1_1) * 31) + Integer.hashCode(this.rrf_top_k));
        java.util.List v1_4 = this.include_qa_tags;
        if (v1_4 != null) {
            v1_4 = 1;
        }
        int v0_9 = ((((v0_5 * 31) + v1_4) * 31) + Float.hashCode(this.threshold));
        java.util.List v1_7 = this.is_deleted;
        if (v1_7 != null) {
            v1_7 = 1;
        }
        java.util.List v1_8 = this.knowledge_base_status;
        if (v1_8 == null) {
            v3 = v1_8;
        }
        java.util.List v1_15;
        int v0_18 = (((((((((v0_9 * 31) + v1_7) * 31) + v3) * 31) + this.created_at.hashCode()) * 31) + this.updated_at.hashCode()) * 31);
        java.util.List v1_14 = this.business;
        if (v1_14 != null) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        java.util.List v1_17;
        int v0_20 = ((v0_18 + v1_15) * 31);
        java.util.List v1_16 = this.company;
        if (v1_16 != null) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        java.util.List v1_19;
        int v0_23 = ((v0_20 + v1_17) * 31);
        java.util.List v1_18 = this.datasets;
        if (v1_18 != null) {
            v1_19 = v1_18.hashCode();
        } else {
            v1_19 = 0;
        }
        java.util.List v1_21;
        int v0_26 = ((v0_23 + v1_19) * 31);
        java.util.List v1_20 = this.model;
        if (v1_20 != null) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        int v0_28 = ((v0_26 + v1_21) * 31);
        java.util.List v1_23 = this.variables;
        if (v1_23 != null) {
            v2 = v1_23.hashCode();
        }
        return (v0_28 + v2);
    }

    public final boolean is_deleted()
    {
        return this.is_deleted;
    }

    public final void setBusiness(com.yunke.repository.model.AgentBusinessInfo p1)
    {
        this.business = p1;
        return;
    }

    public final void setCompany(com.yunke.repository.model.AgentCompanyInfo p1)
    {
        this.company = p1;
        return;
    }

    public final void setCreated_at(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.created_at = p2;
        return;
    }

    public final void setDatasets(java.util.List p1)
    {
        this.datasets = p1;
        return;
    }

    public final void setDescription(String p1)
    {
        this.description = p1;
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

    public final void setFallback_response(String p1)
    {
        this.fallback_response = p1;
        return;
    }

    public final void setHybrid_weight(float p1)
    {
        this.hybrid_weight = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setInclude_qa_tags(boolean p1)
    {
        this.include_qa_tags = p1;
        return;
    }

    public final void setKnowledge_base_status(boolean p1)
    {
        this.knowledge_base_status = p1;
        return;
    }

    public final void setMax_length(int p1)
    {
        this.max_length = p1;
        return;
    }

    public final void setMethod(String p1)
    {
        this.method = p1;
        return;
    }

    public final void setModel(com.yunke.repository.model.AgentModelInfo p1)
    {
        this.model = p1;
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

    public final void setStatus(boolean p1)
    {
        this.status = p1;
        return;
    }

    public final void setTemperature(float p1)
    {
        this.temperature = p1;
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

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void setUpdated_at(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.updated_at = p2;
        return;
    }

    public final void setUse_rrf(boolean p1)
    {
        this.use_rrf = p1;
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
        String v4 = this.prompt;
        String v5 = this.model_id;
        String v6 = this.user_id;
        String v7 = this.user_name;
        boolean v8 = this.status;
        float v9 = this.temperature;
        int v10 = this.max_length;
        int v11 = this.type;
        boolean v12 = this.enable_fallback;
        String v13 = this.fallback_response;
        boolean v14 = this.enable_rewrite;
        int v16 = this.top_k;
        int v17 = this.rerank_top_k;
        float v18 = this.hybrid_weight;
        String v19 = this.method;
        boolean v20 = this.use_rrf;
        int v21 = this.rrf_top_k;
        boolean v22 = this.include_qa_tags;
        float v23 = this.threshold;
        boolean v24 = this.is_deleted;
        boolean v25 = this.knowledge_base_status;
        String v26 = this.created_at;
        String v27 = this.updated_at;
        com.yunke.repository.model.AgentBusinessInfo v28 = this.business;
        com.yunke.repository.model.AgentCompanyInfo v29 = this.company;
        java.util.List v30 = this.datasets;
        com.yunke.repository.model.AgentModelInfo v31 = this.model;
        String v15_16 = this.variables;
        String v0_3 = new StringBuilder();
        java.util.List v32 = v15_16;
        v0_3.append("AgentDetailEntity(id=");
        v0_3.append(v1_0);
        v0_3.append(", name=");
        v0_3.append(v2);
        v0_3.append(", description=");
        v0_3.append(v3);
        v0_3.append(", prompt=");
        v0_3.append(v4);
        v0_3.append(", model_id=");
        v0_3.append(v5);
        v0_3.append(", user_id=");
        v0_3.append(v6);
        v0_3.append(", user_name=");
        v0_3.append(v7);
        v0_3.append(", status=");
        v0_3.append(v8);
        v0_3.append(", temperature=");
        v0_3.append(v9);
        v0_3.append(", max_length=");
        v0_3.append(v10);
        v0_3.append(", type=");
        v0_3.append(v11);
        v0_3.append(", enable_fallback=");
        v0_3.append(v12);
        v0_3.append(", fallback_response=");
        v0_3.append(v13);
        v0_3.append(", enable_rewrite=");
        v0_3.append(v14);
        v0_3.append(", top_k=");
        v0_3.append(v16);
        v0_3.append(", rerank_top_k=");
        v0_3.append(v17);
        v0_3.append(", hybrid_weight=");
        v0_3.append(v18);
        v0_3.append(", method=");
        v0_3.append(v19);
        v0_3.append(", use_rrf=");
        v0_3.append(v20);
        v0_3.append(", rrf_top_k=");
        v0_3.append(v21);
        v0_3.append(", include_qa_tags=");
        v0_3.append(v22);
        v0_3.append(", threshold=");
        v0_3.append(v23);
        v0_3.append(", is_deleted=");
        v0_3.append(v24);
        v0_3.append(", knowledge_base_status=");
        v0_3.append(v25);
        v0_3.append(", created_at=");
        v0_3.append(v26);
        v0_3.append(", updated_at=");
        v0_3.append(v27);
        v0_3.append(", business=");
        v0_3.append(v28);
        v0_3.append(", company=");
        v0_3.append(v29);
        v0_3.append(", datasets=");
        v0_3.append(v30);
        v0_3.append(", model=");
        v0_3.append(v31);
        v0_3.append(", variables=");
        v0_3.append(v32);
        v0_3.append(")");
        return v0_3.toString();
    }
}

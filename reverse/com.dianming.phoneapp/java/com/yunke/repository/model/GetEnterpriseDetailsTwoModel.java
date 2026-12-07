package com.yunke.repository.model;
public final class GetEnterpriseDetailsTwoModel implements java.io.Serializable {
    private String avatar;
    private com.yunke.repository.model.YxzCompanyInfo company;
    private String company_code;
    private String created_at;
    private final java.util.List datasets;
    private String description;
    private boolean enable_fallback;
    private boolean enable_rewrite;
    private float hybrid_weight;
    private String id;
    private boolean include_qa_tags;
    private boolean is_deleted;
    private boolean knowledge_base_status;
    private int max_length;
    private String method;
    private com.yunke.repository.model.YxzModelInfo model;
    private String model_id;
    private String name;
    private String prompt;
    private int rerank_top_k;
    private boolean status;
    private com.yunke.repository.model.YxzSubAccountInfo sub_account;
    private String sub_account_id;
    private float temperature;
    private int top_k;
    private String updated_at;
    private boolean use_rrf;
    private String user_id;

    public GetEnterpriseDetailsTwoModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
        return;
    }

    public GetEnterpriseDetailsTwoModel(String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, boolean p22, boolean p23, boolean p24, float p25, int p26, int p27, int p28, float p29, String p30, boolean p31, boolean p32, boolean p33, boolean p34, String p35, String p36, java.util.List p37, com.yunke.repository.model.YxzModelInfo p38, com.yunke.repository.model.YxzCompanyInfo p39, com.yunke.repository.model.YxzSubAccountInfo p40)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "sub_account_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "created_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "updated_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "datasets");
        this.id = p13;
        this.avatar = p14;
        this.name = p15;
        this.description = p16;
        this.prompt = p17;
        this.model_id = p18;
        this.user_id = p19;
        this.company_code = p20;
        this.sub_account_id = p21;
        this.status = p22;
        this.knowledge_base_status = p23;
        this.is_deleted = p24;
        this.temperature = p25;
        this.top_k = p26;
        this.rerank_top_k = p27;
        this.max_length = p28;
        this.hybrid_weight = p29;
        this.method = p30;
        this.enable_rewrite = p31;
        this.enable_fallback = p32;
        this.use_rrf = p33;
        this.include_qa_tags = p34;
        this.created_at = p35;
        this.updated_at = p36;
        this.datasets = p37;
        this.model = p38;
        this.company = p39;
        this.sub_account = p40;
        return;
    }

    public synthetic GetEnterpriseDetailsTwoModel(String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, boolean p39, boolean p40, boolean p41, float p42, int p43, int p44, int p45, float p46, String p47, boolean p48, boolean p49, boolean p50, boolean p51, String p52, String p53, java.util.List p54, com.yunke.repository.model.YxzModelInfo p55, com.yunke.repository.model.YxzCompanyInfo p56, com.yunke.repository.model.YxzSubAccountInfo p57, int p58, kotlin.jvm.internal.DefaultConstructorMarker p59)
    {
        int v1_1;
        String v2 = "";
        if ((p58 & 1) == 0) {
            v1_1 = p30;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p58 & 2) == 0) {
            v3_1 = p31;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p58 & 4) == 0) {
            v4_1 = p32;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p58 & 8) == 0) {
            v5_1 = p33;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p58 & 16) == 0) {
            v6_1 = p34;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p58 & 32) == 0) {
            v7_1 = p35;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p58 & 64) == 0) {
            v8_1 = p36;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p58 & 128) == 0) {
            v9_1 = p37;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p58 & 256) == 0) {
            v10_1 = p38;
        } else {
            v10_1 = "";
        }
        boolean v11_1;
        if ((p58 & 512) == 0) {
            v11_1 = p39;
        } else {
            v11_1 = 1;
        }
        boolean v12_1;
        if ((p58 & 1024) == 0) {
            v12_1 = p40;
        } else {
            v12_1 = 0;
        }
        boolean v14_1;
        if ((p58 & 2048) == 0) {
            v14_1 = p41;
        } else {
            v14_1 = 0;
        }
        float v15_1;
        if ((p58 & 4096) == 0) {
            v15_1 = p42;
        } else {
            v15_1 = 1060320051;
        }
        int v13_1;
        if ((p58 & 8192) == 0) {
            v13_1 = p43;
        } else {
            v13_1 = 20;
        }
        int v1_3;
        p59 = v1_1;
        if ((p58 & 16384) == 0) {
            v1_3 = p44;
        } else {
            v1_3 = 5;
        }
        int v16_2;
        if ((p58 & 32768) == 0) {
            v16_2 = p45;
        } else {
            v16_2 = 10;
        }
        float v17_2;
        if ((p58 & 65536) == 0) {
            v17_2 = p46;
        } else {
            v17_2 = 1056964608;
        }
        String v18_2;
        if ((p58 & 131072) == 0) {
            v18_2 = p47;
        } else {
            v18_2 = "";
        }
        boolean v19_2;
        if ((p58 & 262144) == 0) {
            v19_2 = p48;
        } else {
            v19_2 = 0;
        }
        boolean v20_2;
        if ((p58 & 524288) == 0) {
            v20_2 = p49;
        } else {
            v20_2 = 0;
        }
        boolean v21_2;
        if ((p58 & 1048576) == 0) {
            v21_2 = p50;
        } else {
            v21_2 = 0;
        }
        boolean v22_2;
        if ((p58 & 2097152) == 0) {
            v22_2 = p51;
        } else {
            v22_2 = 0;
        }
        String v23_0;
        if ((p58 & 4194304) == 0) {
            v23_0 = p52;
        } else {
            v23_0 = "";
        }
        if ((p58 & 8388608) == 0) {
            v2 = p53;
        }
        java.util.List v24_4;
        if ((p58 & 16777216) == 0) {
            v24_4 = p54;
        } else {
            v24_4 = new java.util.ArrayList();
        }
        com.yunke.repository.model.YxzModelInfo v25_2;
        if ((p58 & 33554432) == 0) {
            v25_2 = p55;
        } else {
            v25_2 = 0;
        }
        com.yunke.repository.model.YxzCompanyInfo v27_2;
        if ((p58 & 67108864) == 0) {
            v27_2 = p56;
        } else {
            v27_2 = 0;
        }
        com.yunke.repository.model.YxzSubAccountInfo v58_1;
        if ((p58 & 134217728) == 0) {
            v58_1 = p57;
        } else {
            v58_1 = 0;
        }
        this(p59, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v14_1, v15_1, v13_1, v1_3, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v22_2, v23_0, v2, v24_4, v25_2, v27_2, v58_1);
        return;
    }

    public static synthetic com.yunke.repository.model.GetEnterpriseDetailsTwoModel copy$default(com.yunke.repository.model.GetEnterpriseDetailsTwoModel p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, boolean p27, boolean p28, boolean p29, float p30, int p31, int p32, int p33, float p34, String p35, boolean p36, boolean p37, boolean p38, boolean p39, String p40, String p41, java.util.List p42, com.yunke.repository.model.YxzModelInfo p43, com.yunke.repository.model.YxzCompanyInfo p44, com.yunke.repository.model.YxzSubAccountInfo p45, int p46, Object p47)
    {
        int v2_1;
        if ((p46 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p46 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.avatar;
        }
        String v4_1;
        if ((p46 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.name;
        }
        String v5_1;
        if ((p46 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.description;
        }
        String v6_1;
        if ((p46 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.prompt;
        }
        String v7_1;
        if ((p46 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.model_id;
        }
        String v8_1;
        if ((p46 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.user_id;
        }
        String v9_1;
        if ((p46 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.company_code;
        }
        String v10_1;
        if ((p46 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.sub_account_id;
        }
        boolean v11_1;
        if ((p46 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.status;
        }
        boolean v12_1;
        if ((p46 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.knowledge_base_status;
        }
        boolean v13_1;
        if ((p46 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.is_deleted;
        }
        float v14_1;
        if ((p46 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.temperature;
        }
        int v15_1;
        if ((p46 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.top_k;
        }
        int v2_3;
        if ((p46 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.rerank_top_k;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_8;
        if ((p46 & 32768) == 0) {
            v1_8 = p33;
        } else {
            v1_8 = p17.max_length;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_9;
        if ((p46 & 65536) == 0) {
            v1_9 = p34;
        } else {
            v1_9 = p17.hybrid_weight;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_10;
        if ((p46 & 131072) == 0) {
            v1_10 = p35;
        } else {
            v1_10 = p17.method;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_11;
        if ((p46 & 262144) == 0) {
            v1_11 = p36;
        } else {
            v1_11 = p17.enable_rewrite;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_12;
        if ((p46 & 524288) == 0) {
            v1_12 = p37;
        } else {
            v1_12 = p17.enable_fallback;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_13;
        if ((p46 & 1048576) == 0) {
            v1_13 = p38;
        } else {
            v1_13 = p17.use_rrf;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_1;
        if ((p46 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.include_qa_tags;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_2;
        if ((p46 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.created_at;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_3;
        if ((p46 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.updated_at;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_4;
        if ((p46 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.datasets;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_5;
        if ((p46 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.model;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_6;
        if ((p46 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.company;
        }
        com.yunke.repository.model.YxzSubAccountInfo v45_1;
        com.yunke.repository.model.YxzCompanyInfo v46_1;
        if ((p46 & 134217728) == 0) {
            v46_1 = p45;
            v45_1 = v1_6;
        } else {
            v45_1 = v1_6;
            v46_1 = p17.sub_account;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_1, v1_2, v1_3, v1_4, v1_5, v45_1, v46_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final boolean component10()
    {
        return this.status;
    }

    public final boolean component11()
    {
        return this.knowledge_base_status;
    }

    public final boolean component12()
    {
        return this.is_deleted;
    }

    public final float component13()
    {
        return this.temperature;
    }

    public final int component14()
    {
        return this.top_k;
    }

    public final int component15()
    {
        return this.rerank_top_k;
    }

    public final int component16()
    {
        return this.max_length;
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
        return this.enable_rewrite;
    }

    public final String component2()
    {
        return this.avatar;
    }

    public final boolean component20()
    {
        return this.enable_fallback;
    }

    public final boolean component21()
    {
        return this.use_rrf;
    }

    public final boolean component22()
    {
        return this.include_qa_tags;
    }

    public final String component23()
    {
        return this.created_at;
    }

    public final String component24()
    {
        return this.updated_at;
    }

    public final java.util.List component25()
    {
        return this.datasets;
    }

    public final com.yunke.repository.model.YxzModelInfo component26()
    {
        return this.model;
    }

    public final com.yunke.repository.model.YxzCompanyInfo component27()
    {
        return this.company;
    }

    public final com.yunke.repository.model.YxzSubAccountInfo component28()
    {
        return this.sub_account;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.description;
    }

    public final String component5()
    {
        return this.prompt;
    }

    public final String component6()
    {
        return this.model_id;
    }

    public final String component7()
    {
        return this.user_id;
    }

    public final String component8()
    {
        return this.company_code;
    }

    public final String component9()
    {
        return this.sub_account_id;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsTwoModel copy(String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, boolean p40, boolean p41, boolean p42, float p43, int p44, int p45, int p46, float p47, String p48, boolean p49, boolean p50, boolean p51, boolean p52, String p53, String p54, java.util.List p55, com.yunke.repository.model.YxzModelInfo p56, com.yunke.repository.model.YxzCompanyInfo p57, com.yunke.repository.model.YxzSubAccountInfo p58)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "avatar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "model_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "sub_account_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "created_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "updated_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "datasets");
        return new com.yunke.repository.model.GetEnterpriseDetailsTwoModel(p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetEnterpriseDetailsTwoModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatar, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).avatar)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).description)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).prompt)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_id, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).model_id)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).user_id)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).company_code)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sub_account_id, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).sub_account_id)) {
                                                    if (this.status == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).status) {
                                                        if (this.knowledge_base_status == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).knowledge_base_status) {
                                                            if (this.is_deleted == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).is_deleted) {
                                                                if (Float.compare(this.temperature, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).temperature) == 0) {
                                                                    if (this.top_k == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).top_k) {
                                                                        if (this.rerank_top_k == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).rerank_top_k) {
                                                                            if (this.max_length == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).max_length) {
                                                                                if (Float.compare(this.hybrid_weight, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).hybrid_weight) == 0) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.method, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).method)) {
                                                                                        if (this.enable_rewrite == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).enable_rewrite) {
                                                                                            if (this.enable_fallback == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).enable_fallback) {
                                                                                                if (this.use_rrf == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).use_rrf) {
                                                                                                    if (this.include_qa_tags == ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).include_qa_tags) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.created_at, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).created_at)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updated_at, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).updated_at)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.datasets, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).datasets)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).model)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).company)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sub_account, ((com.yunke.repository.model.GetEnterpriseDetailsTwoModel) p5).sub_account)) {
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
            return 1;
        }
    }

    public final String getAvatar()
    {
        return this.avatar;
    }

    public final com.yunke.repository.model.YxzCompanyInfo getCompany()
    {
        return this.company;
    }

    public final String getCompany_code()
    {
        return this.company_code;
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

    public final com.yunke.repository.model.YxzModelInfo getModel()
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

    public final boolean getStatus()
    {
        return this.status;
    }

    public final com.yunke.repository.model.YxzSubAccountInfo getSub_account()
    {
        return this.sub_account;
    }

    public final String getSub_account_id()
    {
        return this.sub_account_id;
    }

    public final float getTemperature()
    {
        return this.temperature;
    }

    public final int getTop_k()
    {
        return this.top_k;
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

    public int hashCode()
    {
        int v0_30 = ((((((((((((((((this.id.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.prompt.hashCode()) * 31) + this.model_id.hashCode()) * 31) + this.user_id.hashCode()) * 31) + this.company_code.hashCode()) * 31) + this.sub_account_id.hashCode());
        com.yunke.repository.model.YxzSubAccountInfo v1_27 = this.status;
        int v2_0 = 1;
        if (v1_27 != null) {
            v1_27 = 1;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_28 = this.knowledge_base_status;
        if (v1_28 != null) {
            v1_28 = 1;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_29 = this.is_deleted;
        if (v1_29 != null) {
            v1_29 = 1;
        }
        int v0_50 = ((((((((((((((((((v0_30 * 31) + v1_27) * 31) + v1_28) * 31) + v1_29) * 31) + Float.hashCode(this.temperature)) * 31) + Integer.hashCode(this.top_k)) * 31) + Integer.hashCode(this.rerank_top_k)) * 31) + Integer.hashCode(this.max_length)) * 31) + Float.hashCode(this.hybrid_weight)) * 31) + this.method.hashCode());
        com.yunke.repository.model.YxzSubAccountInfo v1_44 = this.enable_rewrite;
        if (v1_44 != null) {
            v1_44 = 1;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_45 = this.enable_fallback;
        if (v1_45 != null) {
            v1_45 = 1;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_0 = this.use_rrf;
        if (v1_0 != null) {
            v1_0 = 1;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_1 = this.include_qa_tags;
        if (v1_1 == null) {
            v2_0 = v1_1;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_10;
        int v0_11 = (((((((((((((((v0_50 * 31) + v1_44) * 31) + v1_45) * 31) + v1_0) * 31) + v2_0) * 31) + this.created_at.hashCode()) * 31) + this.updated_at.hashCode()) * 31) + this.datasets.hashCode()) * 31);
        com.yunke.repository.model.YxzSubAccountInfo v1_9 = this.model;
        int v2_1 = 0;
        if (v1_9 != null) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        com.yunke.repository.model.YxzSubAccountInfo v1_12;
        int v0_14 = ((v0_11 + v1_10) * 31);
        com.yunke.repository.model.YxzSubAccountInfo v1_11 = this.company;
        if (v1_11 != null) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v0_16 = ((v0_14 + v1_12) * 31);
        com.yunke.repository.model.YxzSubAccountInfo v1_14 = this.sub_account;
        if (v1_14 != null) {
            v2_1 = v1_14.hashCode();
        }
        return (v0_16 + v2_1);
    }

    public final boolean is_deleted()
    {
        return this.is_deleted;
    }

    public final void setAvatar(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.avatar = p2;
        return;
    }

    public final void setCompany(com.yunke.repository.model.YxzCompanyInfo p1)
    {
        this.company = p1;
        return;
    }

    public final void setCompany_code(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.company_code = p2;
        return;
    }

    public final void setCreated_at(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.created_at = p2;
        return;
    }

    public final void setDescription(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.description = p2;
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

    public final void setMethod(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.method = p2;
        return;
    }

    public final void setModel(com.yunke.repository.model.YxzModelInfo p1)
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

    public final void setPrompt(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.prompt = p2;
        return;
    }

    public final void setRerank_top_k(int p1)
    {
        this.rerank_top_k = p1;
        return;
    }

    public final void setStatus(boolean p1)
    {
        this.status = p1;
        return;
    }

    public final void setSub_account(com.yunke.repository.model.YxzSubAccountInfo p1)
    {
        this.sub_account = p1;
        return;
    }

    public final void setSub_account_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sub_account_id = p2;
        return;
    }

    public final void setTemperature(float p1)
    {
        this.temperature = p1;
        return;
    }

    public final void setTop_k(int p1)
    {
        this.top_k = p1;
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

    public final void setUser_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.user_id = p2;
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
        String v2 = this.avatar;
        String v3 = this.name;
        String v4 = this.description;
        String v5 = this.prompt;
        String v6 = this.model_id;
        String v7 = this.user_id;
        String v8 = this.company_code;
        String v9 = this.sub_account_id;
        boolean v10 = this.status;
        boolean v11 = this.knowledge_base_status;
        boolean v12 = this.is_deleted;
        float v13 = this.temperature;
        int v14 = this.top_k;
        int v16 = this.rerank_top_k;
        int v17 = this.max_length;
        float v18 = this.hybrid_weight;
        String v19 = this.method;
        boolean v20 = this.enable_rewrite;
        boolean v21 = this.enable_fallback;
        boolean v22 = this.use_rrf;
        boolean v23 = this.include_qa_tags;
        String v24 = this.created_at;
        String v25 = this.updated_at;
        java.util.List v26 = this.datasets;
        com.yunke.repository.model.YxzModelInfo v27 = this.model;
        com.yunke.repository.model.YxzCompanyInfo v28 = this.company;
        String v15_13 = this.sub_account;
        String v0_3 = new StringBuilder();
        com.yunke.repository.model.YxzSubAccountInfo v29 = v15_13;
        v0_3.append("GetEnterpriseDetailsTwoModel(id=");
        v0_3.append(v1_0);
        v0_3.append(", avatar=");
        v0_3.append(v2);
        v0_3.append(", name=");
        v0_3.append(v3);
        v0_3.append(", description=");
        v0_3.append(v4);
        v0_3.append(", prompt=");
        v0_3.append(v5);
        v0_3.append(", model_id=");
        v0_3.append(v6);
        v0_3.append(", user_id=");
        v0_3.append(v7);
        v0_3.append(", company_code=");
        v0_3.append(v8);
        v0_3.append(", sub_account_id=");
        v0_3.append(v9);
        v0_3.append(", status=");
        v0_3.append(v10);
        v0_3.append(", knowledge_base_status=");
        v0_3.append(v11);
        v0_3.append(", is_deleted=");
        v0_3.append(v12);
        v0_3.append(", temperature=");
        v0_3.append(v13);
        v0_3.append(", top_k=");
        v0_3.append(v14);
        v0_3.append(", rerank_top_k=");
        v0_3.append(v16);
        v0_3.append(", max_length=");
        v0_3.append(v17);
        v0_3.append(", hybrid_weight=");
        v0_3.append(v18);
        v0_3.append(", method=");
        v0_3.append(v19);
        v0_3.append(", enable_rewrite=");
        v0_3.append(v20);
        v0_3.append(", enable_fallback=");
        v0_3.append(v21);
        v0_3.append(", use_rrf=");
        v0_3.append(v22);
        v0_3.append(", include_qa_tags=");
        v0_3.append(v23);
        v0_3.append(", created_at=");
        v0_3.append(v24);
        v0_3.append(", updated_at=");
        v0_3.append(v25);
        v0_3.append(", datasets=");
        v0_3.append(v26);
        v0_3.append(", model=");
        v0_3.append(v27);
        v0_3.append(", company=");
        v0_3.append(v28);
        v0_3.append(", sub_account=");
        v0_3.append(v29);
        v0_3.append(")");
        return v0_3.toString();
    }
}

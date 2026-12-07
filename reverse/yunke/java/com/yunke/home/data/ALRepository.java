package com.yunke.home.data;
public final class ALRepository {
    public static final com.yunke.home.data.ALRepository$Companion b;
    public final kotlin.c a;

    static ALRepository()
    {
        com.yunke.home.data.ALRepository.b = new com.yunke.home.data.ALRepository$Companion(0);
        return;
    }

    public ALRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.ALRepository$alApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.a a(com.yunke.home.data.ALRepository p0)
    {
        return p0.n();
    }

    public static final synthetic com.yunke.home.model.request.ALDigitalEmployeeSaveRequest b(com.yunke.home.data.ALRepository p0, com.yunke.home.model.request.CreateAgentRequest p1, Long p2)
    {
        return p0.r(p1, p2);
    }

    public static final synthetic com.yunke.home.model.response.Agent c(com.yunke.home.data.ALRepository p0, com.yunke.home.model.request.CreateAgentRequest p1, String p2)
    {
        return p0.t(p1, p2);
    }

    public static final synthetic com.yunke.home.model.response.Agent d(com.yunke.home.data.ALRepository p0, com.yunke.home.model.response.ALDigitalEmployee p1, com.yunke.home.model.request.CreateAgentRequest p2)
    {
        return p0.u(p1, p2);
    }

    public static final synthetic com.yunke.home.model.response.Dataset e(com.yunke.home.data.ALRepository p0, com.yunke.home.model.response.ALBailianIndex p1)
    {
        return p0.w(p1);
    }

    public static final synthetic com.yunke.home.model.response.Document f(com.yunke.home.data.ALRepository p0, com.yunke.home.model.response.ALBailianDocument p1, String p2)
    {
        return p0.y(p1, p2);
    }

    public static synthetic com.yunke.home.model.request.ALDigitalEmployeeSaveRequest s(com.yunke.home.data.ALRepository p0, com.yunke.home.model.request.CreateAgentRequest p1, Long p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p2 = 0;
        }
        return p0.r(p1, p2);
    }

    public static synthetic com.yunke.home.model.response.Agent v(com.yunke.home.data.ALRepository p0, com.yunke.home.model.response.ALDigitalEmployee p1, com.yunke.home.model.request.CreateAgentRequest p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p2 = 0;
        }
        return p0.u(p1, p2);
    }

    public final Object g(com.yunke.home.model.request.CreateAgentRequest p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$createAgent$2(this, p4, 0), p5);
    }

    public final Object h(String p4, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$createDataset$2(this, p4, p5, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object i(String p9, String p10, String p11, String p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$createDocument$2(p11, p12, p9, p10, this, 0), p13);
    }

    public final Object j(String p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.data.ALRepository$deleteAgent$1 v0_2;
        if (!(p8 instanceof com.yunke.home.data.ALRepository$deleteAgent$1)) {
            v0_2 = new com.yunke.home.data.ALRepository$deleteAgent$1(this, p8);
        } else {
            v0_2 = ((com.yunke.home.data.ALRepository$deleteAgent$1) p8);
            Object v1_2 = ((com.yunke.home.data.ALRepository$deleteAgent$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.ALRepository$deleteAgent$1) p8).label = (v1_2 - -2147483648);
            }
        }
        Object v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.h0 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v8_1);
                kotlin.Result$Companion v7_1 = kotlin.text.s.n(p7);
                if (v7_1 == null) {
                    Object v6_1 = new IllegalArgumentException;
                    v6_1("新版数智员工ID无效");
                    return kotlin.Result.constructor-impl(kotlin.e.a(v6_1));
                } else {
                    kotlin.Result$Companion v7_3 = v7_1.longValue();
                    kotlinx.coroutines.h0 v2_1 = kotlinx.coroutines.x0.b();
                    com.yunke.home.data.ALRepository$deleteAgent$2 v4_1 = new com.yunke.home.data.ALRepository$deleteAgent$2(this, v7_3, 0);
                    v0_2.label = 1;
                    v8_1 = kotlinx.coroutines.g.e(v2_1, v4_1, v0_2);
                    if (v8_1 == v1_1) {
                        return v1_1;
                    }
                }
            } else {
                if (v2_0 != 1) {
                    Object v6_4 = new IllegalStateException;
                    v6_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_4;
                } else {
                    kotlin.e.b(v8_1);
                }
            }
        } catch (Object v6_5) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v6_5));
        }
        return ((kotlin.Result) v8_1).unbox-impl();
    }

    public final Object k(String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$deleteDataset$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object l(com.yunke.home.model.response.Document p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.ALRepository$deleteDocument$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.ALRepository$deleteDocument$1)) {
            v0_2 = new com.yunke.home.data.ALRepository$deleteDocument$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.ALRepository$deleteDocument$1) p7);
            Object v1_2 = ((com.yunke.home.data.ALRepository$deleteDocument$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.ALRepository$deleteDocument$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.ALRepository$deleteDocument$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlin.Result v7_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.ALRepository$deleteDocument$2 v2_2 = new com.yunke.home.data.ALRepository$deleteDocument$2(this, p6, 0);
                v0_2.label = 1;
                v7_1 = kotlinx.coroutines.g.e(v7_2, v2_2, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Object v5_2) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v5_2));
        }
        return ((kotlin.Result) v7_1).unbox-impl();
    }

    public final Object m(int p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$getAgentList$2(p5, p4, this, 0), p6);
    }

    public final com.yunke.home.data.a n()
    {
        return ((com.yunke.home.data.a) this.a.getValue());
    }

    public final Object o(int p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$getDatasets$2(p5, p4, this, 0), p6);
    }

    public final Object p(String p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$getDocumentList$2(p10, p9, this, p8, 0), p11);
    }

    public final Object q(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$listModels$2(this, 0), p4);
    }

    public final com.yunke.home.model.request.ALDigitalEmployeeSaveRequest r(com.yunke.home.model.request.CreateAgentRequest p8, Long p9)
    {
        return new com.yunke.home.model.request.ALDigitalEmployeeSaveRequest(p9, p8.getName(), p8.getModel_id(), p8.getPrompt(), p8.getDataset_ids(), p8.getDescription());
    }

    public final com.yunke.home.model.response.Agent t(com.yunke.home.model.request.CreateAgentRequest p27, String p28)
    {
        com.yunke.home.model.response.Agent v0_3 = new com.yunke.home.model.response.Model(p27.getModel_id(), p27.getModel_id(), "llm", "", "");
        String v2_0 = p27.getName();
        String v3_0 = p27.getDescription();
        String v4_0 = p27.getAvatar();
        String v5_0 = p27.getModel_id();
        String v1_0 = p27.getDataset_ids();
        if (v1_0 == null) {
            v1_0 = kotlin.collections.o.j();
        }
        java.util.ArrayList v6_1 = new java.util.ArrayList(kotlin.collections.p.t(v1_0, 10));
        String v1_2 = v1_0.iterator();
        while (v1_2.hasNext()) {
            String v9_2 = ((String) v1_2.next());
            v6_1.add(new com.yunke.home.model.response.Dataset(v9_2, v9_2, 0, "livem", "", ""));
        }
        String v1_4;
        String v1_3 = p27.getType();
        if (v1_3 == null) {
            v1_4 = 2;
        } else {
            v1_4 = v1_3.intValue();
        }
        int v8_0 = v1_4;
        String v1_5 = p27.getPrompt();
        if (v1_5 == null) {
            v1_5 = "";
        }
        return new com.yunke.home.model.response.Agent(p28, v2_0, v3_0, v4_0, v5_0, v6_1, v0_3, v8_0, v1_5, p27.getFallback_response(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8387584, 0);
    }

    public final com.yunke.home.model.response.Agent u(com.yunke.home.model.response.ALDigitalEmployee p30, com.yunke.home.model.request.CreateAgentRequest p31)
    {
        String v4_0;
        com.yunke.home.model.response.Agent v0_0 = p30.getModel();
        String v1 = 0;
        String v2 = "";
        if (v0_0 != null) {
            v4_0 = v0_0;
        } else {
            if (p31 == null) {
                v0_0 = 0;
            } else {
                v0_0 = p31.getModel_id();
            }
            if (v0_0 != null) {
            } else {
                v4_0 = "";
            }
        }
        com.yunke.home.model.response.Agent v0_1 = p30.getKnowledgeList();
        if (v0_1 == null) {
            v0_1 = kotlin.collections.o.j();
        }
        java.util.ArrayList v9_1 = new java.util.ArrayList(kotlin.collections.p.t(v0_1, 10));
        com.yunke.home.model.response.Agent v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            v9_1.add(this.x(((com.yunke.home.model.response.ALKnowledge) v0_2.next())));
        }
        int v11_0;
        com.yunke.home.model.response.Model v10_0 = String.valueOf(p30.getId());
        com.yunke.home.model.response.Agent v3_3 = p30.getName();
        if (v3_3 != null) {
            v11_0 = v3_3;
        } else {
            v11_0 = "";
        }
        String v12_0 = p30.getDescription();
        if (p31 != null) {
            v1 = p31.getAvatar();
        }
        com.yunke.home.model.response.Agent v3_5 = new com.yunke.home.model.response.Model(v4_0, v4_0, "llm", "", "");
        String v5_2 = p30.getPrompt();
        if (v5_2 != null) {
            v2 = v5_2;
        }
        return new com.yunke.home.model.response.Agent(v10_0, v11_0, v12_0, v1, v4_0, v9_1, v3_5, 2, v2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8387584, 0);
    }

    public final com.yunke.home.model.response.Dataset w(com.yunke.home.model.response.ALBailianIndex p8)
    {
        String v1 = p8.getIndexId();
        this = p8.getName();
        if (this == null) {
            this = "";
        }
        String v5;
        String v3 = p8.getDescription();
        String v4_0 = p8.getUpdateTime();
        if (v4_0 != null) {
            v5 = v4_0;
        } else {
            v5 = "";
        }
        String v6;
        String v8_1 = p8.getCreateTime();
        if (v8_1 != null) {
            v6 = v8_1;
        } else {
            v6 = "";
        }
        return new com.yunke.home.model.response.Dataset(v1, this, v3, "livem", v5, v6);
    }

    public final com.yunke.home.model.response.Dataset x(com.yunke.home.model.response.ALKnowledge p8)
    {
        String v1 = p8.getIndexId();
        this = p8.getName();
        if (this == null) {
            this = p8.getIndexName();
            if (this == null) {
                this = "";
            }
        }
        String v5;
        int v3_0 = p8.getUpdateTime();
        if (v3_0 != 0) {
            v5 = v3_0;
        } else {
            v5 = "";
        }
        String v6;
        String v8_1 = p8.getCreateTime();
        if (v8_1 != null) {
            v6 = v8_1;
        } else {
            v6 = "";
        }
        return new com.yunke.home.model.response.Dataset(v1, this, 0, "livem", v5, v6);
    }

    public final com.yunke.home.model.response.Document y(com.yunke.home.model.response.ALBailianDocument p11, String p12)
    {
        String v1 = p11.getDocumentId();
        this = p11.getDocumentType();
        if (this == null) {
            this = "";
        }
        String v4;
        String v3_1 = p11.getDocumentName();
        if (v3_1 != null) {
            v4 = v3_1;
        } else {
            v4 = "";
        }
        String v5;
        String v11_1 = p11.getStatus();
        if (v11_1 != null) {
            v5 = v11_1;
        } else {
            v5 = "";
        }
        return new com.yunke.home.model.response.Document(v1, this, p12, v4, v5, "", "", "", kotlin.collections.o.j());
    }

    public final Object z(String p9, com.yunke.home.model.request.CreateAgentRequest p10, kotlin.coroutines.c p11)
    {
        kotlinx.coroutines.h0 v0_0 = kotlin.text.s.n(p9);
        if (v0_0 == null) {
            IllegalArgumentException v8_2 = new IllegalArgumentException;
            v8_2("新版数智员工ID无效");
            throw v8_2;
        } else {
            return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.ALRepository$updateAgent$2(this, p10, p9, v0_0.longValue(), 0), p11);
        }
    }
}

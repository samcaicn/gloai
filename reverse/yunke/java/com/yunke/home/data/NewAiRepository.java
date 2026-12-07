package com.yunke.home.data;
public final class NewAiRepository {
    public static final com.yunke.home.data.NewAiRepository$Companion Companion;
    public final kotlin.c a;

    static NewAiRepository()
    {
        com.yunke.home.data.NewAiRepository.Companion = new com.yunke.home.data.NewAiRepository$Companion(0);
        return;
    }

    public NewAiRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.NewAiRepository$mNewAiApi$2.INSTANCE);
        return;
    }

    public static final synthetic String a(com.yunke.home.data.NewAiRepository p0)
    {
        return p0.l();
    }

    public static final synthetic com.yunke.home.data.k b(com.yunke.home.data.NewAiRepository p0)
    {
        return p0.o();
    }

    public final Object c(String p9, boolean p10, java.util.List p11, String p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$businessChat$2(this, p12, p11, p9, p10, 0), p13);
    }

    public final kotlinx.coroutines.flow.c d(java.util.List p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        return kotlinx.coroutines.flow.e.e(new com.yunke.home.data.NewAiRepository$businessChatStream$1(this, p9, p8, p10, 0));
    }

    public final Object e(com.yunke.home.model.request.DigitalEmployeeChatRequest p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$chatWithDigitalEmployee$2(this, p4, 0), p5);
    }

    public final Object f(String p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$createDataset$2(this, p4, p5, 0), p6);
    }

    public final Object g(String p11, String p12, java.util.List p13, String p14, boolean p15, String p16, kotlin.coroutines.c p17)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$createDocument$2(this, p11, p12, p15, p13, p14, p16, 0), p17);
    }

    public final Object h(String p11, int p12, String p13, kotlin.coroutines.c p14)
    {
        Exception v0_2;
        if (!(p14 instanceof com.yunke.home.data.NewAiRepository$deleteAgent$1)) {
            v0_2 = new com.yunke.home.data.NewAiRepository$deleteAgent$1(this, p14);
        } else {
            v0_2 = ((com.yunke.home.data.NewAiRepository$deleteAgent$1) p14);
            Object v1_2 = ((com.yunke.home.data.NewAiRepository$deleteAgent$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.NewAiRepository$deleteAgent$1) p14).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v14_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v14_1);
                kotlin.Result v14_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.NewAiRepository$deleteAgent$2 v4_1 = new com.yunke.home.data.NewAiRepository$deleteAgent$2(this, p11, p12, p13, 0);
                v0_2.label = 1;
                v14_1 = kotlinx.coroutines.g.e(v14_2, v4_1, v0_2);
                if (v14_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v10_1 = new IllegalStateException;
                    v10_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_1;
                } else {
                    kotlin.e.b(v14_1);
                }
            }
        } catch (Exception v0_3) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v0_3));
        }
        return ((kotlin.Result) v14_1).unbox-impl();
    }

    public final Object i(String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$deleteDataset$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object j(com.yunke.home.model.response.Document p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.NewAiRepository$deleteDocument$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.NewAiRepository$deleteDocument$1)) {
            v0_2 = new com.yunke.home.data.NewAiRepository$deleteDocument$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.NewAiRepository$deleteDocument$1) p7);
            Object v1_2 = ((com.yunke.home.data.NewAiRepository$deleteDocument$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.NewAiRepository$deleteDocument$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.NewAiRepository$deleteDocument$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlin.Result v7_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.NewAiRepository$deleteDocument$2 v2_2 = new com.yunke.home.data.NewAiRepository$deleteDocument$2(this, p6, 0);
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

    public final Object k(String p9, String p10, int p11, int p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$getChunks$2(this, p9, p10, p11, p12, 0), p13);
    }

    public final String l()
    {
        String v0_1 = com.yunke.base.data.d.a.l();
        if (v0_1 != null) {
            String v0_2 = v0_1.getCompany();
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return "";
    }

    public final Object m(int p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$getDatasets$2(this, p4, p5, 0), p6);
    }

    public final Object n(String p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$getDocumentList$2(this, p8, p9, p10, 0), p11);
    }

    public final com.yunke.home.data.k o()
    {
        return ((com.yunke.home.data.k) this.a.getValue());
    }

    public final Object p(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$getNumberPerson$2(this, 0), p4);
    }

    public final Object q(com.yunke.home.model.vo.PostInsertNumber p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$insertNumberPerson$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object r(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$listModels$2(this, 0), p4);
    }

    public final Object s(String p8, String p9, String p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.NewAiRepository$updateDataset$2(this, p8, p9, p10, 0), p11);
    }
}

package com.yunke.aioutbound.dialog;
public final class b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $page;
    final synthetic boolean $refresh;
    int label;
    final synthetic com.yunke.aioutbound.dialog.ModelTemplateSelectDialog this$0;

    public b(com.yunke.aioutbound.dialog.ModelTemplateSelectDialog p1, int p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.this$0 = p1;
        this.$page = p2;
        this.$refresh = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.aioutbound.dialog.b(this.this$0, this.$page, this.$refresh, p4);
    }

    public final Object invoke(Object p1, Object p2)
    {
        return ((com.yunke.aioutbound.dialog.b) this.create(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2))).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.aioutbound.dialog.ModelTemplateSelectDialog v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.label;
        String v2_1 = 0;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            String v11_5 = kotlinx.coroutines.Dispatchers.getIO();
            int v1_0 = new vo2(this.this$0, this.$page, 0);
            this.label = 1;
            p11 = kotlinx.coroutines.BuildersKt.withContext(v11_5, v1_0, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        String v11_4 = ((kotlin.Result) p11).unbox-impl();
        com.yunke.aioutbound.dialog.ModelTemplateSelectDialog v0_2 = this.this$0;
        v0_2.j = 0;
        boolean v4_1 = this.$refresh;
        int v5_1 = this.$page;
        if (kotlin.Result.isSuccess-impl(v11_4)) {
            int v6_2 = ((com.yunke.lib_http.bean.ResultBean) v11_4);
            if ((v6_2.getSuccess()) || (kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getCode(), com.yunke.lib_http.enums.Status.SUCCESS.getType()))) {
                java.util.List v7_3;
                int v6_4 = ((com.yunke.lib_http.bean.ListPageBean) v6_2.getData());
                if (v6_4 == 0) {
                    if (v6_4 != 0) {
                        v2_1 = v6_4.getData();
                    }
                    if (v2_1 != null) {
                        v7_3 = v2_1;
                    } else {
                        v7_3 = kotlin.collections.CollectionsKt.emptyList();
                    }
                } else {
                    v7_3 = v6_4.getList();
                    if (v7_3 == null) {
                    }
                }
                if (!v4_1) {
                    v0_2.d(v5_1, v7_3, 0);
                } else {
                    v0_2.d(1, v7_3, 1);
                }
                String v2_2;
                if (v6_4 == 0) {
                    v2_2 = 0;
                } else {
                    v2_2 = v6_4.getTotal();
                }
                int v5_3 = ((Iterable) v7_3);
                int v6_6 = new java.util.ArrayList();
                int v5_4 = v5_3.iterator();
                while (v5_4.hasNext()) {
                    Object v8_3 = v5_4.next();
                    int v9_3 = ((com.yunke.module_api.bean.TagTemplateBean) v8_3).getName();
                    if ((v9_3 != 0) && (v9_3.length() != 0)) {
                        v6_6.add(v8_3);
                    }
                }
                String v2_4;
                if (v6_6.size() >= 10) {
                    if (v2_2 <= null) {
                        if (v7_3.size() < 10) {
                            v2_4 = 0;
                            v0_2.i = v2_4;
                            v0_2.e(v4_1, 1, (v2_4 ^ 1));
                            com.yunke.aioutbound.dialog.ModelTemplateSelectDialog v0_1 = this.this$0;
                            kotlin.Unit v10_1 = this.$refresh;
                            String v11_1 = kotlin.Result.exceptionOrNull-impl(v11_4);
                            if (v11_1 != null) {
                                ec4.n("loadPage error: ", v11_1.getMessage(), "ModelTemplateSelectDialog");
                                v0_1.e(v10_1, 0, 0);
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        if (v0_2.a.getItemCount() >= v2_2) {
                        }
                    }
                    v2_4 = 1;
                }
            } else {
                v0_2.e(v4_1, 0, 0);
            }
        }
    }
}

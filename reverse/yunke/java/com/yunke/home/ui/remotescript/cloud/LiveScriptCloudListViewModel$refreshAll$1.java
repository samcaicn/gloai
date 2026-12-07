package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListViewModel$refreshAll$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Integer $preferCategoryId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel this$0;

    public LiveScriptCloudListViewModel$refreshAll$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p1, Integer p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$preferCategoryId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$refreshAll$1(this.this$0, this.$preferCategoryId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$refreshAll$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        p.c v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p8);
                com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.d(this.this$0).setValue(com.android.lib.base.data.a.a);
                int v8_5 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.c(this.this$0);
                this.label = 1;
                p8 = v8_5.Q(this);
                if (p8 != v0_0) {
                    int v8_7 = kotlin.collections.CollectionsKt___CollectionsKt.y0(((Iterable) p8), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$refreshAll$1$a());
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.d(this.this$0).setValue(new p.a(v8_7));
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v3_2 = 0;
                    if (!v8_7.isEmpty()) {
                        int v8_11;
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v1_9 = this.$preferCategoryId;
                        if (v1_9 == null) {
                            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v1_11 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.b(this.this$0);
                            if (v1_11 != null) {
                                int v4_1 = v1_11.intValue();
                                if (!v8_7.isEmpty()) {
                                    java.util.Iterator v5_3 = v8_7.iterator();
                                    while (v5_3.hasNext()) {
                                        if (((com.yunke.home.model.response.ScriptCategory) v5_3.next()).getId() == v4_1) {
                                            v3_2 = v1_11;
                                            break;
                                        }
                                    }
                                } else {
                                }
                            }
                            if (v3_2 == null) {
                                v8_11 = ((com.yunke.home.model.response.ScriptCategory) kotlin.collections.CollectionsKt___CollectionsKt.c0(v8_7)).getId();
                            } else {
                                v8_11 = v3_2.intValue();
                            }
                        } else {
                            int v4_0 = v1_9.intValue();
                            if (!v8_7.isEmpty()) {
                                java.util.Iterator v5_1 = v8_7.iterator();
                                while (v5_1.hasNext()) {
                                    if (((com.yunke.home.model.response.ScriptCategory) v5_1.next()).getId() == v4_0) {
                                    }
                                }
                                v1_9 = 0;
                            } else {
                            }
                            if (v1_9 == null) {
                            } else {
                                v8_11 = v1_9.intValue();
                            }
                        }
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.h(this.this$0, d4.a.c(v8_11));
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v1_13 = this.this$0;
                        this.label = 2;
                        if (com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.a(v1_13, v8_11, this) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.h(this.this$0, 0);
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.g(this.this$0).setValue(new p.c());
                        this = kotlin.l.a;
                        return this;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_3 == 1) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_3 != 2) {
                        Object v7_1 = new IllegalStateException;
                        v7_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v7_1;
                    } else {
                        kotlin.e.b(p8);
                    }
                }
            }
        } catch (int v8_3) {
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel v1_2 = new Object[0];
            timber.log.Timber.a.t(v8_3, "load script categories failed", v1_2);
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.d(this.this$0).setValue(new p.b(v8_3));
        }
        return kotlin.l.a;
    }
}

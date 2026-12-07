package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudPickViewModel$refreshAll$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel this$0;

    public LiveScriptCloudPickViewModel$refreshAll$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$refreshAll$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$refreshAll$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        p.c v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.g(this.this$0).setValue(com.android.lib.base.data.a.a);
                int v8_2 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.d(this.this$0);
                this.label = 1;
                p8 = v8_2.Q(this);
                if (p8 != v0_0) {
                    int v8_4 = kotlin.collections.CollectionsKt___CollectionsKt.y0(((Iterable) p8), new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$refreshAll$1$a());
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.g(this.this$0).setValue(new p.a(v8_4));
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel v3_2 = 0;
                    if (!v8_4.isEmpty()) {
                        int v8_7;
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel v1_8 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.c(this.this$0);
                        if (v1_8 == null) {
                            v8_7 = ((com.yunke.home.model.response.ScriptCategory) kotlin.collections.CollectionsKt___CollectionsKt.c0(v8_4)).getId();
                        } else {
                            int v4 = v1_8.intValue();
                            if (!v8_4.isEmpty()) {
                                java.util.Iterator v5_1 = v8_4.iterator();
                                while (v5_1.hasNext()) {
                                    if (((com.yunke.home.model.response.ScriptCategory) v5_1.next()).getId() == v4) {
                                        v3_2 = v1_8;
                                        break;
                                    }
                                }
                            } else {
                            }
                            if (v3_2 == null) {
                            } else {
                                v8_7 = v3_2.intValue();
                            }
                        }
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.j(this.this$0, d4.a.c(v8_7));
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel v1_10 = this.this$0;
                        this.label = 2;
                        if (com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.b(v1_10, v8_7, this) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.j(this.this$0, 0);
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.i(this.this$0).setValue(new p.c());
                        this = kotlin.l.a;
                        return this;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_1 != 2) {
                        Object v7_3 = new IllegalStateException;
                        v7_3("call to \'resume\' before \'invoke\' with coroutine");
                        throw v7_3;
                    } else {
                        kotlin.e.b(p8);
                    }
                }
            }
        } catch (int v8_14) {
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel v1_12 = new Object[0];
            timber.log.Timber.a.t(v8_14, "load script categories failed", v1_12);
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.g(this.this$0).setValue(new p.b(v8_14));
        }
        return kotlin.l.a;
    }
}

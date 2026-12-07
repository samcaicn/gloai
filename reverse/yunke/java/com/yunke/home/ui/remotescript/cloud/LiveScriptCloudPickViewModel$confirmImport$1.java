package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudPickViewModel$confirmImport$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $items;
    final synthetic String $roomId;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel this$0;

    public LiveScriptCloudPickViewModel$confirmImport$1(java.util.List p1, com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel p2, String p3, kotlin.coroutines.c p4)
    {
        this.$items = p1;
        this.this$0 = p2;
        this.$roomId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$confirmImport$1(this.$items, this.this$0, this.$roomId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$confirmImport$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        int v7_0;
        String v14_6;
        String v9_7;
        String v8_0;
        String v14_3;
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$a v1_1;
        String v8_1;
        int v7_1;
        p.a v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$a v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p14);
                v7_0 = this.$items.iterator();
                v1_1 = 0;
                v8_0 = "";
                if (!v7_0.hasNext()) {
                    if (v1_1 != null) {
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.e(this.this$0).clear();
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.a(this.this$0);
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.h(this.this$0).setValue(new p.a(new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$a(this.$roomId, v8_0)));
                    } else {
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.h(this.this$0).setValue(new p.b(new IllegalStateException("所选剧本内容均为空")));
                        this = kotlin.l.a;
                        return this;
                    }
                } else {
                    v14_3 = ((com.yunke.home.model.response.ScriptLibrary) v7_0.next());
                    String v9_0 = v14_3.getContent();
                    if (v9_0 != null) {
                        if (!kotlin.text.StringsKt__StringsKt.W(v9_0)) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v14_3);
                            String v9_4 = v14_3.getContent();
                            if (v9_4 == null) {
                                v9_4 = "";
                            }
                            String v9_6 = kotlin.text.StringsKt__StringsKt.T0(v9_4).toString();
                            if (!kotlin.text.StringsKt__StringsKt.W(v9_6)) {
                                com.yunke.home.data.StudioRepository v10_3 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.f(this.this$0);
                                String v11 = this.$roomId;
                                String v14_5 = v14_3.getGoodsId();
                                this.L$0 = v8_0;
                                this.L$1 = v7_0;
                                this.L$2 = v9_6;
                                this.I$0 = v1_1;
                                this.label = 2;
                                v14_6 = v10_3.q(v11, v9_6, v14_5, this);
                                if (v14_6 != v0_0) {
                                    v8_1 = v7_0;
                                    v7_1 = v9_6;
                                    v9_7 = v8_0;
                                    kotlin.e.b(v14_6);
                                    v1_1++;
                                    if (v9_7.length() != 0) {
                                        v7_0 = v8_1;
                                        v8_0 = v9_7;
                                    } else {
                                        String v14_14 = new kotlin.text.Regex("[。！？\\n]").split(v7_1, 0).iterator();
                                        while (v14_14.hasNext()) {
                                            int v7_5 = v14_14.next();
                                            if (!kotlin.text.StringsKt__StringsKt.W(((String) v7_5))) {
                                            }
                                            String v14_15;
                                            int v7_6 = ((String) v7_5);
                                            if (v7_6 == 0) {
                                                v14_15 = 0;
                                            } else {
                                                v14_15 = kotlin.text.StringsKt__StringsKt.T0(v7_6).toString();
                                            }
                                            if (v14_15 == null) {
                                                v14_15 = "";
                                            }
                                            v7_0 = v8_1;
                                            v8_0 = v14_15;
                                        }
                                        v7_5 = 0;
                                    }
                                } else {
                                    return v0_0;
                                }
                            }
                        } else {
                        }
                    }
                    String v9_3 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.d(this.this$0);
                    com.yunke.home.data.StudioRepository v10_0 = v14_3.getId();
                    this.L$0 = v8_0;
                    this.L$1 = v7_0;
                    this.L$2 = 0;
                    this.I$0 = v1_1;
                    this.label = 1;
                    p14 = v9_3.R(v10_0, this);
                    if (p14 != v0_0) {
                        v14_3 = ((com.yunke.home.model.response.ScriptLibrary) p14);
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_3 == 1) {
                    v1_1 = this.I$0;
                    v7_0 = ((java.util.Iterator) this.L$1);
                    v8_0 = ((String) this.L$0);
                    kotlin.e.b(p14);
                } else {
                    if (v1_3 != 2) {
                        kotlin.l v13_4 = new IllegalStateException;
                        v13_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_4;
                    } else {
                        v1_1 = this.I$0;
                        v7_1 = ((String) this.L$2);
                        v8_1 = ((java.util.Iterator) this.L$1);
                        v9_7 = ((String) this.L$0);
                        kotlin.e.b(p14);
                        v14_6 = ((kotlin.Result) p14).unbox-impl();
                    }
                }
            }
        } catch (String v14_7) {
            String v2_0 = new Object[0];
            timber.log.Timber.a.t(v14_7, "batch import cloud script failed", v2_0);
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel.h(this.this$0).setValue(new p.b(v14_7));
        }
        return kotlin.l.a;
    }
}

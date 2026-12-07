package com.yunke.home.ui;
final class MainViewModel$bindSessionIfNeeded$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.MainViewModel this$0;

    public MainViewModel$bindSessionIfNeeded$1(com.yunke.home.ui.MainViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource v1_4 = this.label;
        Object v4 = 0;
        try {
            if (v1_4 == null) {
                kotlin.e.b(p8);
                com.yunke.base.YKAppContext v8_6 = kotlinx.coroutines.x0.b();
                com.android.lib.base.data.Resource v1_3 = new com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1$sessionId$1(0);
                this.label = 1;
                p8 = kotlinx.coroutines.g.e(v8_6, v1_3, this);
                if (p8 != v0_0) {
                    if ((((String) p8) != null) && (((String) p8).length() != 0)) {
                        return kotlin.l.a;
                    } else {
                        com.yunke.base.YKAppContext v8_14 = com.yunke.home.ui.MainViewModel.b(this.this$0);
                        this.label = 2;
                        p8 = v8_14.m(this);
                        if (p8 != v0_0) {
                            if (((String) p8) != null) {
                                if (!kotlin.text.StringsKt__StringsKt.W(((String) p8))) {
                                    com.android.lib.base.data.Resource v1_6 = kotlinx.coroutines.x0.b();
                                    com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1$1 v3_2 = new com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1$1(((String) p8), 0);
                                    this.label = 3;
                                    if (kotlinx.coroutines.g.e(v1_6, v3_2, this) != v0_0) {
                                        if (com.yunke.home.ui.MainViewModel.d(this.this$0)) {
                                            com.yunke.home.ui.MainViewModel.o(this.this$0, 0);
                                            j2.a.a.j(com.yunke.base.YKAppContext.Companion.getContext());
                                        }
                                    } else {
                                        return v0_0;
                                    }
                                } else {
                                }
                            }
                        } else {
                            return v0_0;
                        }
                    }
                }
            } else {
                if (v1_4 == 1) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_4 == 2) {
                        kotlin.e.b(p8);
                    } else {
                        if (v1_4 != 3) {
                            com.yunke.home.ui.MainViewModel v7_4 = new IllegalStateException;
                            v7_4("call to \'resume\' before \'invoke\' with coroutine");
                            throw v7_4;
                        } else {
                            kotlin.e.b(p8);
                        }
                    }
                }
            }
        } catch (com.yunke.base.YKAppContext v8_21) {
            String v0_4 = j2.a.a;
            if (!v0_4.c(v8_21.getCode())) {
                String v0_5 = v8_21.getCode();
                com.android.lib.base.data.Resource v1_11 = new StringBuilder();
                v1_11.append("认领会话代次失败 code=");
                v1_11.append(v0_5);
                com.android.lib.base.data.Resource v1_12 = new Object[0];
                timber.log.Timber.a.t(v8_21, v1_11.toString(), v1_12);
            } else {
                com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1$1 v3_3 = new Object[0];
                timber.log.Timber.a.t(v8_21, "账号正在直播，拒绝认领会话", v3_3);
                com.yunke.home.ui.MainViewModel.o(this.this$0, 1);
                com.yunke.base.YKAppContext v8_22 = v8_21.getMessage();
                if (v8_22 == null) {
                    v4 = "该账号正在直播";
                } else {
                    if (!kotlin.text.StringsKt__StringsKt.W(v8_22)) {
                        v4 = v8_22;
                    }
                    if (v4 == null) {
                    }
                }
                com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(v4);
                com.yunke.home.ui.MainViewModel.g(this.this$0).setValue(v4);
                com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
                v0_4.k(com.yunke.base.YKAppContext.Companion.getContext());
                com.yunke.home.ui.MainViewModel.p(this.this$0, 0);
            }
        } catch (com.yunke.home.ui.MainViewModel v7_5) {
            com.android.lib.base.data.Resource v1_7 = new Object[0];
            timber.log.Timber.a.t(v7_5, "认领会话代次失败", v1_7);
        }
        return kotlin.l.a;
    }
}

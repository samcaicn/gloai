package com.yunke.home.ui;
final class MainViewModel$login$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $force;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.MainViewModel this$0;

    public MainViewModel$login$1(com.yunke.home.ui.MainViewModel p1, boolean p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$force = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.MainViewModel$login$1(this.this$0, this.$force, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$login$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v1_1;
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_6 = this.label;
        int v4 = 1;
        try {
            if (v1_6 == null) {
                kotlin.e.b(p12);
                if (com.yunke.base.data.d.a.r()) {
                    if (com.android.sdk.net.NetContext.Companion.get().isConnected()) {
                        com.android.lib.base.data.Resource v12_22 = kotlinx.coroutines.x0.b();
                        Object v1_9 = new com.yunke.home.ui.MainViewModel$login$1$token$1(0);
                        this.label = 1;
                        p12 = kotlinx.coroutines.g.e(v12_22, v1_9, this);
                        if (p12 != v0_0) {
                            v1_1 = ((String) p12);
                            if ((((String) p12) != null) && (((String) p12).length() != 0)) {
                                if ((this.$force) || ((System.currentTimeMillis() - com.yunke.home.ui.MainViewModel.c(this.this$0)) >= 30000)) {
                                    com.android.lib.base.data.Resource v12_56 = com.yunke.home.ui.MainViewModel.b(this.this$0);
                                    this.L$0 = ((String) p12);
                                    this.label = 2;
                                    p12 = v12_56.I(this);
                                    if (p12 != v0_0) {
                                        com.yunke.home.ui.MainViewModel.n(this.this$0, System.currentTimeMillis());
                                        com.yunke.base.data.d.a.E(((com.yunke.base.model.account.LoginStatusResponse) p12).getName(), ((com.yunke.base.model.account.LoginStatusResponse) p12).getPhone(), ((com.yunke.base.model.account.LoginStatusResponse) p12).getCompanyCode(), ((com.yunke.base.model.account.LoginStatusResponse) p12).getCompanyName());
                                        com.yunke.home.ui.MainViewModel.q(this.this$0, 0);
                                        com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
                                        com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                                        this.this$0.s();
                                    } else {
                                        return v0_0;
                                    }
                                } else {
                                    com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                                    return kotlin.l.a;
                                }
                            } else {
                                com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
                                com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
                        com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
                        com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "网络未链接");
                        return kotlin.l.a;
                    }
                } else {
                    com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
                    com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
                    return kotlin.l.a;
                }
            } else {
                if (v1_6 == 1) {
                    kotlin.e.b(p12);
                } else {
                    if (v1_6 == 2) {
                        v1_1 = ((String) this.L$0);
                        kotlin.e.b(p12);
                    } else {
                        if (v1_6 != 3) {
                            androidx.lifecycle.MutableLiveData v11_11 = new IllegalStateException;
                            v11_11("call to \'resume\' before \'invoke\' with coroutine");
                            throw v11_11;
                        } else {
                            Boolean v0_11 = ((com.android.sdk.net.core.exception.ApiErrorException) this.L$0);
                            kotlin.e.b(p12);
                            com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
                            com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
                            if ((j2.a.a.d(v0_11.getCode())) && (!com.yunke.home.ui.MainViewModel.e(this.this$0))) {
                                com.yunke.home.ui.MainViewModel.q(this.this$0, 1);
                                com.android.lib.base.data.Resource v12_40 = com.yunke.base.YKAppContext.Companion.getContext();
                                Boolean v0_13 = v0_11.getMessage();
                                if (v0_13 == null) {
                                    v0_13 = "账号不存在，请重新登录";
                                }
                                com.android.lib.base.utils.l.a.d(v12_40, v0_13);
                            }
                        }
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v12_13) {
            com.yunke.home.ui.MainViewModel$login$1$1 v3_1 = v12_13.getCode();
            long v7_1 = new StringBuilder();
            v7_1.append("登录态检查失败 code=");
            v7_1.append(v3_1);
            long v7_2 = new Object[0];
            timber.log.Timber.a.t(v12_13, v7_1.toString(), v7_2);
            com.yunke.home.ui.MainViewModel.n(this.this$0, 0);
            Object v1_4 = j2.a.a;
            if (!v1_4.g(v12_13.getCode())) {
                if (!v1_4.f(v12_13.getCode())) {
                    com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                } else {
                    Boolean v0_9 = com.yunke.home.ui.MainViewModel.h(this.this$0);
                    com.android.lib.base.data.Resource v12_18 = v12_13.getMessage();
                    if (v12_18 == null) {
                        v12_18 = "账号不可用，请联系管理员";
                    }
                    v0_9.setValue(v12_18);
                    com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
                }
            } else {
                Object v1_5 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.MainViewModel$login$1$1 v3_6 = new com.yunke.home.ui.MainViewModel$login$1$1(0);
                this.L$0 = v12_13;
                this.label = 3;
                if (kotlinx.coroutines.g.e(v1_5, v3_6, this) != v0_0) {
                    v0_11 = v12_13;
                }
            }
        } catch (com.android.lib.base.data.Resource v12_7) {
            com.yunke.home.ui.MainViewModel$login$1$1 v3_0 = new Object[0];
            timber.log.Timber.a.t(v12_7, "登录态检查网络异常", v3_0);
            com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
            androidx.lifecycle.MutableLiveData v11_6 = com.yunke.home.ui.MainViewModel.i(this.this$0);
            if (v1_1.length() <= 0) {
                v4 = 0;
            }
            v11_6.setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(v4)));
        }
        return kotlin.l.a;
    }
}

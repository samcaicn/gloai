package com.yunke.home.ui;
final class MainActivity$realInstallApk$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.VersionInfo $versionInfo;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.MainActivity this$0;

    public MainActivity$realInstallApk$1(com.yunke.home.model.response.VersionInfo p1, com.yunke.home.ui.MainActivity p2, kotlin.coroutines.c p3)
    {
        this.$versionInfo = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.home.ui.MainActivity$realInstallApk$1 v0_1 = new com.yunke.home.ui.MainActivity$realInstallApk$1(this.$versionInfo, this.this$0, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainActivity$realInstallApk$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlinx.coroutines.m0 v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p6);
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                if (kotlinx.coroutines.n0.e(v1_1)) {
                    this.L$0 = v1_1;
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(5000, this) == v0_0) {
                        return v0_0;
                    } else {
                        com.yunke.base.YKAppContext v6_3 = this.$versionInfo.getPackageName();
                        if (v6_3 == null) {
                        } else {
                            com.yunke.home.ui.MainActivity v4 = this.this$0;
                            if (com.android.lib.base.utils.a.c(v6_3) != this.$versionInfo.getVersionCode()) {
                            } else {
                                kotlin.l v5_2 = com.yunke.home.ui.MainActivity.p(v4);
                                if (v5_2 != null) {
                                    v5_2.p();
                                }
                                com.yunke.home.ui.MainActivity.s(v4).v();
                                com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "安装成功");
                                return kotlin.l.a;
                            }
                        }
                    }
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }
}

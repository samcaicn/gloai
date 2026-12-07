package com.yunke.home.ui.settings;
final class MoreSettingsActivity$performLogout$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.settings.MoreSettingsActivity this$0;

    public MoreSettingsActivity$performLogout$1(com.yunke.home.ui.settings.MoreSettingsActivity p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.settings.MoreSettingsActivity$performLogout$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.settings.MoreSettingsActivity$performLogout$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.home.ui.settings.MoreSettingsActivity v0_0 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                com.android.lib.base.utils.l v6_9 = new com.yunke.home.data.HomeRepository();
                this.label = 1;
                if (v6_9.f0(this) != v0_0) {
                    com.android.lib.base.utils.l v6_3 = kotlinx.coroutines.x0.b();
                    timber.log.Timber$a v1_3 = new com.yunke.home.ui.settings.MoreSettingsActivity$performLogout$1$1(0);
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v6_3, v1_3, this) == v0_0) {
                        return v0_0;
                    }
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p6);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v5_1 = new IllegalStateException;
                        v5_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v5_1;
                    } else {
                        kotlin.e.b(p6);
                    }
                }
            }
        } catch (com.android.lib.base.utils.l v6_2) {
            Object[] v3_1 = new Object[0];
            timber.log.Timber.a.t(v6_2, "退出登录失败", v3_1);
        }
        j2.a.a.k(this.this$0);
        com.yunke.home.ui.settings.MoreSettingsActivity v0_2 = this.this$0;
        timber.log.Timber$a v1_5 = v0_2.getString(com.yunke.home.R$string.logout_success);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "getString(...)");
        com.android.lib.base.utils.l.a.d(v0_2, v1_5);
        this.this$0.finish();
        return kotlin.l.a;
    }
}

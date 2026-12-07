package com.yunke.home.ui.unlogin;
final class UnLoginFragment$sendCode$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $phone;
    int label;
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$sendCode$1(com.yunke.home.ui.unlogin.UnLoginFragment p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$phone = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.unlogin.UnLoginFragment$sendCode$1(this.this$0, this.$phone, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.unlogin.UnLoginFragment$sendCode$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.android.lib.base.utils.l v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.content.Context v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p7);
                String v7_1 = com.yunke.home.ui.unlogin.UnLoginFragment.G(this.this$0);
                android.content.Context v1_0 = this.$phone;
                this.label = 1;
                if (v7_1.q0(v1_0, "login", this) != v0_0) {
                    if (this.this$0.isAdded()) {
                        com.android.lib.base.utils.l v0_2 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                        android.content.Context v1_3 = this.this$0.getString(com.yunke.home.R$string.login_send_code_success);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
                        com.android.lib.base.utils.l.a.d(v0_2, v1_3);
                        com.yunke.home.ui.unlogin.UnLoginFragment.R(this.this$0);
                    } else {
                        this = kotlin.l.a;
                        return this;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    com.yunke.home.ui.unlogin.UnLoginFragment v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (String v7_8) {
            timber.log.Timber.a.s(v7_8);
            if (this.this$0.isAdded()) {
                com.yunke.home.ui.unlogin.UnLoginFragment.M(this.this$0, 1);
                android.content.Context v1_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
                String v7_9 = v7_8.getMessage();
                if (v7_9 == null) {
                    v7_9 = this.this$0.getString(com.yunke.home.R$string.login_failed);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "getString(...)");
                }
                com.android.lib.base.utils.l.a.d(v1_5, v7_9);
            } else {
                return kotlin.l.a;
            }
        }
        return kotlin.l.a;
    }
}

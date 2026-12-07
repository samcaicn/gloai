package com.yunke.home.ui.unlogin;
final class UnLoginFragment$startCountdown$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int I$0;
    int label;
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$startCountdown$1(com.yunke.home.ui.unlogin.UnLoginFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.unlogin.UnLoginFragment$startCountdown$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.unlogin.UnLoginFragment$startCountdown$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        int v1_0;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p7);
            v1_0 = 60;
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_4 = new IllegalStateException;
                v6_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_4;
            } else {
                v1_0 = this.I$0;
                kotlin.e.b(p7);
                v1_0--;
            }
        }
        if (v1_0 <= 0) {
            ((com.yunke.home.databinding.ActivitySplashBinding) this.this$0.getVb()).tvSendCode.setText(this.this$0.getString(com.yunke.home.R$string.login_send_code));
            com.yunke.home.ui.unlogin.UnLoginFragment.M(this.this$0, 1);
            return kotlin.l.a;
        } else {
            if (this.this$0.isAdded()) {
                ((com.yunke.home.databinding.ActivitySplashBinding) this.this$0.getVb()).tvSendCode.setText(this.this$0.getString(com.yunke.home.R$string.login_send_code_countdown, new Object[] {d4.a.c(v1_0)})));
                this.I$0 = v1_0;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1000, this) != v0_0) {
                } else {
                    return v0_0;
                }
            } else {
                return kotlin.l.a;
            }
        }
    }
}

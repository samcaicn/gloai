package com.yunke.rpa.business.interaction.dataengine;
final class KSInteractionDataEngine$requestWssInfo$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomNumber;
    int label;

    public KSInteractionDataEngine$requestWssInfo$1$1(String p1, kotlin.coroutines.c p2)
    {
        this.$roomNumber = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$requestWssInfo$1$1(this.$roomNumber, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$requestWssInfo$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            android.view.View v5_2 = new IllegalStateException;
            v5_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_2;
        } else {
            kotlin.e.b(p6);
            android.view.View v6_1 = com.yunke.base.YKAppContext.Companion.getContext();
            android.view.View v5_1 = this.$roomNumber;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_1, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_1, "roomUrl");
            if (com.yunke.rpa.windows.r.a == null) {
                String v0_5 = v6_1.getSystemService("window");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type android.view.WindowManager");
                String v0_6 = ((android.view.WindowManager) v0_5);
                e1.g v3_2 = new android.util.DisplayMetrics();
                v0_6.getDefaultDisplay().getMetrics(v3_2);
                String v0_8 = v3_2.widthPixels;
                e1.g v3_3 = v6_1.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3, "null cannot be cast to non-null type android.app.Application");
                e1.g v3_5 = e1.g.a0(((android.app.Application) v3_3));
                android.view.View v6_4 = com.yunke.live.databinding.LayoutKsFloatWindowBinding.inflate(android.view.LayoutInflater.from(v6_1), 0, 0);
                com.yunke.rpa.windows.r.b = v6_4;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4);
                v3_5.I(v6_4.getRoot());
                v3_5.S("ks_wss_setting");
                v3_5.N(1);
                v3_5.L(8388659);
                v3_5.W(0);
                v3_5.X(100);
                v3_5.T(v0_8);
                com.yunke.rpa.windows.r.a = v3_5;
                android.view.View v6_9 = com.yunke.rpa.windows.r.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_9);
                com.yunke.rpa.windows.r.c(v6_9, v5_1);
            }
            android.view.View v5_3 = com.yunke.rpa.windows.r.a;
            if ((v5_3 == null) || (v5_3.t() != 1)) {
                android.view.View v5_5 = com.yunke.rpa.windows.r.a;
                if (v5_5 != null) {
                    android.view.View v6_10 = v5_5.m();
                    if (v6_10 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_10);
                        android.view.View v5_6 = v5_5.k();
                        if (v5_6 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_6);
                        }
                    }
                }
                android.view.View v5_7 = com.yunke.rpa.windows.r.a;
                if (v5_7 != null) {
                    v5_7.Y();
                }
            } else {
                android.view.View v6_11 = new Object[0];
                timber.log.Timber.a.r("悬浮窗已经显示", v6_11);
            }
            return kotlin.l.a;
        }
    }
}

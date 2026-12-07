package com.yunke.home.ui;
final class MainActivity$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.MainActivity this$0;

    public MainActivity$subscribe$1(com.yunke.home.ui.MainActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p9)
    {
        if ((!(p9 instanceof p.b)) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p9, com.android.lib.base.data.a.a)) && ((p9 instanceof p.a)))) {
            if (!((Boolean) ((p.a) p9).c()).booleanValue()) {
                androidx.fragment.app.FragmentTransaction v9_8 = ((String) com.yunke.home.ui.MainActivity.s(this.this$0).x().getValue());
                if ((v9_8 != null) && (!kotlin.text.StringsKt__StringsKt.W(v9_8))) {
                    if (!(com.yunke.home.ui.MainActivity.n(this.this$0) instanceof com.yunke.home.ui.blocked.BlockedFragment)) {
                        com.yunke.home.ui.MainActivity v8_1 = this.this$0;
                        androidx.fragment.app.FragmentTransaction v9_14 = v8_1.getSupportFragmentManager().beginTransaction();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_14, "beginTransaction(...)");
                        androidx.fragment.app.FragmentManager v1_1 = v8_1.getSupportFragmentManager();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getSupportFragmentManager(...)");
                        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_1, v9_14);
                        com.yunke.home.ui.blocked.BlockedFragment v3_1 = new com.yunke.home.ui.blocked.BlockedFragment();
                        com.yunke.home.ui.MainActivity.v(v8_1, v3_1);
                        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_1, v3_1, 0, 0, 6, 0);
                        v9_14.commit();
                        return;
                    }
                } else {
                    if (!(com.yunke.home.ui.MainActivity.n(this.this$0) instanceof com.yunke.home.ui.unlogin.UnLoginFragment)) {
                        com.yunke.home.ui.MainActivity v8_2 = this.this$0;
                        androidx.fragment.app.FragmentTransaction v9_19 = v8_2.getSupportFragmentManager().beginTransaction();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_19, "beginTransaction(...)");
                        androidx.fragment.app.FragmentManager v1_2 = v8_2.getSupportFragmentManager();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getSupportFragmentManager(...)");
                        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_3 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_2, v9_19);
                        com.yunke.home.ui.blocked.BlockedFragment v3_3 = new com.yunke.home.ui.unlogin.UnLoginFragment();
                        com.yunke.home.ui.MainActivity.v(v8_2, v3_3);
                        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_3, v3_3, 0, 0, 6, 0);
                        v9_19.commit();
                    }
                }
            } else {
                com.yunke.home.ui.MainActivity.u(this.this$0);
                if (!(com.yunke.home.ui.MainActivity.n(this.this$0) instanceof com.yunke.home.ui.main.MainFragment)) {
                    com.yunke.home.ui.MainActivity v8_3 = this.this$0;
                    androidx.fragment.app.FragmentTransaction v9_26 = v8_3.getSupportFragmentManager().beginTransaction();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_26, "beginTransaction(...)");
                    androidx.fragment.app.FragmentManager v1_3 = v8_3.getSupportFragmentManager();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getSupportFragmentManager(...)");
                    com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_5 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v9_26);
                    com.yunke.home.ui.blocked.BlockedFragment v3_5 = new com.yunke.home.ui.main.MainFragment();
                    com.yunke.home.ui.MainActivity.v(v8_3, v3_5);
                    com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_5, v3_5, 0, 0, 6, 0);
                    v9_26.commit();
                    return;
                }
            }
        }
        return;
    }
}

package com.yunke.rpa.business.scripts;
final class CommonScript$forceStopApp$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic j4.a $onComplete;
    final synthetic String $pkg;

    public CommonScript$forceStopApp$1(String p1, j4.a p2)
    {
        this.$pkg = p1;
        this.$onComplete = p2;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        String v9_0;
        com.yunke.rpa.util.BySelector v0_0 = com.yunke.base.YKAppContext.Companion;
        String v1_0 = v0_0.getContext();
        com.yunke.rpa.util.d.e(v0_0.getContext(), this.$pkg);
        com.yunke.rpa.util.BySelector v0_2 = com.yunke.rpa.util.By.a;
        v0_2.v(1000);
        com.yunke.rpa.model.UiObject v4_1 = v1_0.getString(com.yunke.guitask.R$string.rpa_force_stop);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        kotlin.l v8 = 0;
        com.yunke.rpa.model.UiObject v4_2 = com.yunke.rpa.util.By.k(v0_2, v4_1, 0, 2, 0);
        if (v4_2 != null) {
            v9_0 = 0;
        } else {
            v9_0 = 1;
        }
        if (v4_2 != null) {
            v4_2.clicks();
            v8 = kotlin.l.a;
        }
        com.yunke.rpa.model.UiObject v4_4 = new StringBuilder();
        v4_4.append("forceStopNode=");
        v4_4.append(v9_0);
        v4_4.append(" click=");
        v4_4.append(v8);
        long v6_1 = new Object[0];
        timber.log.Timber.a.a(v4_4.toString(), v6_1);
        v0_2.v(1000);
        com.yunke.rpa.model.UiObject v4_7 = v1_0.getString(com.yunke.guitask.R$string.rpa_force_stop);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "getString(...)");
        com.yunke.rpa.model.UiObject v4_9 = v0_2.x(v4_7).s(500);
        if (v4_9 != null) {
            v4_9.click();
        }
        v0_2.v(1000);
        com.yunke.rpa.model.UiObject v2_2 = v1_0.getString(com.yunke.guitask.R$string.rpa_sure);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        com.yunke.rpa.model.UiObject v2_4 = v0_2.x(v2_2).s(500);
        if (v2_4 == null) {
            com.yunke.rpa.model.UiObject v2_6 = v1_0.getString(com.yunke.guitask.R$string.rpa_ok);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "getString(...)");
            v2_4 = v0_2.x(v2_6).s(500);
        }
        if (v2_4 == null) {
            String v1_1 = v1_0.getString(com.yunke.guitask.R$string.rpa_force_stop);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getString(...)");
            v2_4 = v0_2.x(v1_1).s(500);
        }
        if (v2_4 != null) {
            v2_4.clicks();
        }
        j4.a v11_1 = this.$onComplete;
        if (v11_1 != null) {
            v11_1.invoke();
        }
        return;
    }
}

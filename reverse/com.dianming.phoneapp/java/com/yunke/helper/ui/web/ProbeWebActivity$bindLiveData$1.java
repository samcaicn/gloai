package com.yunke.helper.ui.web;
final class ProbeWebActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.web.ProbeWebActivity a;

    ProbeWebActivity$bindLiveData$1(com.yunke.helper.ui.web.ProbeWebActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("------文章详情-onc221");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.just.agentweb.IUrlLoader v0_3 = com.yunke.helper.ui.web.ProbeWebActivity.K(this.a);
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                v0_3 = 0;
            }
            v0_3.getUrlLoader().loadUrl(p4);
        }
        return;
    }
}

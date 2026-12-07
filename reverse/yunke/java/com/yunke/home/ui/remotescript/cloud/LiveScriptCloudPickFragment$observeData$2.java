package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudPickFragment$observeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment this$0;

    public LiveScriptCloudPickFragment$observeData$2(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof p.a)) {
            if ((p3 instanceof p.b)) {
                android.content.Context v2_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "requireContext(...)");
                String v3_3 = ((p.b) p3).a().getMessage();
                if (v3_3 == null) {
                    v3_3 = "加载分类失败";
                }
                com.android.lib.base.utils.l.a.d(v2_4, v3_3);
            }
            return;
        } else {
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.J(this.this$0).b(((java.util.List) ((p.a) p3).c()));
            return;
        }
    }
}

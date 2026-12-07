package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListFragment$observeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment this$0;

    public LiveScriptCloudListFragment$observeData$2(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1)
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
                android.content.Context v2_6 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireContext(...)");
                String v3_3 = ((p.b) p3).a().getMessage();
                if (v3_3 == null) {
                    v3_3 = "加载分类失败";
                }
                com.android.lib.base.utils.l.a.d(v2_6, v3_3);
            }
            return;
        } else {
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.Q(this.this$0).b(((java.util.List) ((p.a) p3).c()));
            android.content.Context v2_4 = ((com.yunke.home.databinding.FragmentLiveScriptCloudListBinding) this.this$0.getVb()).btnAddScript;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "btnAddScript");
            x.c.s(v2_4, (((java.util.Collection) ((p.a) p3).c()).isEmpty() ^ 1));
            return;
        }
    }
}

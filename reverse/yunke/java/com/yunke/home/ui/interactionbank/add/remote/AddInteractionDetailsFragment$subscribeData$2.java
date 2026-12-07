package com.yunke.home.ui.interactionbank.add.remote;
final class AddInteractionDetailsFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment this$0;

    public AddInteractionDetailsFragment$subscribeData$2(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.android.lib.base.data.a.a)) {
                if (!(p4 instanceof p.a)) {
                    if ((p4 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.S(this.this$0, ((kotlin.Pair) ((p.a) p4).c()));
                    com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.V(this.this$0);
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            android.content.Context v1_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            boolean v4_6 = ((p.b) p4).a().getMessage();
            if (!v4_6) {
                v4_6 = "操作失败";
            }
            com.android.lib.base.utils.l.a.d(v1_1, v4_6);
            this.this$0.dismissLoadingDialog();
            return;
        }
    }
}

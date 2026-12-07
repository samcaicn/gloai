package com.yunke.home.ui.interactionbank.remote;
final class RemoteInteractionFragment$subscribeData$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment this$0;

    public RemoteInteractionFragment$subscribeData$3(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p1)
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
        if (!(p3 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment.L(this.this$0).notifyItemChanged(((Number) ((p.a) p3).c()).intValue());
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment v2_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireContext(...)");
            boolean v3_7 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p3).a());
            if (!v3_7) {
                v3_7 = "删除试试吧";
            }
            com.android.lib.base.utils.l.a.d(v2_6, v3_7);
            return;
        }
    }
}

package com.yunke.home.ui.interactionbank.add.remote;
final class AddInteractionDetailsFragment$subscribeData$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment this$0;

    public AddInteractionDetailsFragment$subscribeData$4(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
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
                    androidx.fragment.app.FragmentActivity v0_3 = this.this$0.requireActivity();
                    android.content.Intent v1_1 = new android.content.Intent();
                    v1_1.putExtra("RETURN_DATA", ((android.os.Parcelable) ((p.a) p4).c()));
                    v0_3.setResult(-1, v1_1);
                    this.this$0.requireActivity().finish();
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            android.content.Intent v1_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
            boolean v4_7 = ((p.b) p4).a().getMessage();
            if (!v4_7) {
                v4_7 = "操作失败";
            }
            com.android.lib.base.utils.l.a.d(v1_3, v4_7);
            this.this$0.dismissLoadingDialog();
            return;
        }
    }
}

package com.yunke.home.ui.interactionbank.remote;
final class RemoteInteractionTypeFragment$onViewCreated$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment this$0;

    public RemoteInteractionTypeFragment$onViewCreated$1(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "it");
        String v9_6 = this.this$0.getParentFragment();
        if ((!(v9_6 instanceof com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment)) || (((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment) v9_6).H() != 0)) {
            String v9_3 = com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment.C(this.this$0);
            if (v9_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
                v9_3 = 0;
            }
            String v4;
            android.content.Context v3_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            android.content.Intent v8_2 = com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment.B(this.this$0);
            if (v8_2 != null) {
                v4 = v8_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
                v4 = 0;
            }
            v9_3.launch(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity$Companion.addRemoteInteraction$default(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity.Companion, v3_1, v4, 0, 4, 0));
            return;
        } else {
            android.content.Intent v8_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v8_6, "请先添加分组");
            return;
        }
    }
}

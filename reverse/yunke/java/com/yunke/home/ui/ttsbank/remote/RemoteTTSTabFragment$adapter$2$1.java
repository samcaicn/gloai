package com.yunke.home.ui.ttsbank.remote;
final class RemoteTTSTabFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment this$0;

    public RemoteTTSTabFragment$adapter$2$1(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p10)
    {
        String v10_3 = ((com.yunke.home.model.response.TTSInfo) com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment.L(this.this$0).getItem(p10));
        if (v10_3 != null) {
            com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$Companion v9_4 = this.this$0.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v0_3 = v9_4.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "beginTransaction(...)");
            com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$Companion v9_1 = v9_4.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v0_3), 0, com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.Companion.newInstance(v10_3.getUuid(), v10_3.getPackageName()), 0, 0, 13, 0);
            v0_3.commit();
            return;
        } else {
            return;
        }
    }
}

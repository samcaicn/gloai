package com.yunke.home.ui.pasterbank.add.local.new;
public final class LocalPasterByGroupNewFragment$b implements com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment a;

    public LocalPasterByGroupNewFragment$b(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p9)
    {
        int v0_1 = com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.O(this.a);
        String v1 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v0_1 = 0;
        }
        android.content.Context v3_0 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "requireContext(...)");
        android.content.Intent v8_2 = com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.N(this.a);
        if (v8_2 != null) {
            v1 = v8_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
        }
        v0_1.launch(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity.Companion.buildForEdit(v3_0, 0, Long.parseLong(v1), p9));
        return;
    }
}

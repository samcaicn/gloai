package com.yunke.home.ui.remotescript.create;
final class LiveScriptPromptFragment$setupButton$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $prompt;
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment this$0;

    public LiveScriptPromptFragment$setupButton$1$1(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1, String p2)
    {
        this.this$0 = p1;
        this.$prompt = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Long) p1));
        return kotlin.l.a;
    }

    public final void invoke(Long p12)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$Companion v0_3 = this.this$0.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireActivity(...)");
        String v1_1 = this.$prompt;
        Integer v11_2 = this.this$0;
        androidx.fragment.app.FragmentTransaction v2_0 = v0_3.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "beginTransaction(...)");
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$Companion v0_1 = v0_3.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v2_0), 0, com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.Companion.newInstance(v1_1, p12, com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.E(v11_2)), 0, 0, 13, 0);
        v2_0.commit();
        return;
    }
}

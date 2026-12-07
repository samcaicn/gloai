package com.yunke.home.ui.remotescript.create;
final class LiveScriptPromptFragment$observeViewModel$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment this$0;

    public LiveScriptPromptFragment$observeViewModel$3(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1));
        return kotlin.l.a;
    }

    public final void invoke(Boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p4);
        if (!p4.booleanValue()) {
            com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.I(this.this$0, 0);
            com.lihang.ShadowLayout v3_3 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).slBtnRetry;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "slBtnRetry");
            x.c.e(v3_3);
            return;
        } else {
            com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.I(this.this$0, 1);
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).tvBtn.setText("下一步：生成剧本");
            com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment v4_10 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).slBtnRetry;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "slBtnRetry");
            x.c.r(v4_10);
            com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.G(this.this$0, 1);
            return;
        }
    }
}

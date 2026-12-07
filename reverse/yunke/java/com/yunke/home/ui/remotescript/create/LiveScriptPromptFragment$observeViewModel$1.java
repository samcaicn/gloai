package com.yunke.home.ui.remotescript.create;
final class LiveScriptPromptFragment$observeViewModel$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment this$0;

    public LiveScriptPromptFragment$observeViewModel$1(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1)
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

    public final void invoke(Boolean p3)
    {
        int v1_1;
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).slBtn.setEnabled((p3.booleanValue() ^ 1));
        int v0_3 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).slBtn;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        if (!p3.booleanValue()) {
            v1_1 = 1065353216;
        } else {
            v1_1 = 1056964608;
        }
        v0_3.setAlpha(v1_1);
        if (!p3.booleanValue()) {
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).progressBar.setVisibility(8);
            return;
        } else {
            com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.H(this.this$0, 0);
            com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.I(this.this$0, 0);
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).clResultArea.setVisibility(0);
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).progressBar.setVisibility(0);
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).tvPromptResult.setText("");
            return;
        }
    }
}

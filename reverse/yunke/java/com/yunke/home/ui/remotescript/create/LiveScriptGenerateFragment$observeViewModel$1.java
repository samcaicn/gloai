package com.yunke.home.ui.remotescript.create;
final class LiveScriptGenerateFragment$observeViewModel$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment this$0;

    public LiveScriptGenerateFragment$observeViewModel$1(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1)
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

    public final void invoke(Boolean p5)
    {
        int v1_1;
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtn.setEnabled((p5.booleanValue() ^ 1));
        String v0_3 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtn;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
        int v2 = 1065353216;
        if (!p5.booleanValue()) {
            v1_1 = 1065353216;
        } else {
            v1_1 = 1056964608;
        }
        v0_3.setAlpha(v1_1);
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setEnabled((p5.booleanValue() ^ 1));
        if (p5.booleanValue()) {
            v2 = 1056964608;
        }
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setAlpha(v2);
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).clParamsArea.setEnabled((p5.booleanValue() ^ 1));
        if (!p5.booleanValue()) {
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).progressBar.setVisibility(8);
            return;
        } else {
            com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.L(this.this$0, 0);
            com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.M(this.this$0, 0);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).clResultArea.setVisibility(0);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).progressBar.setVisibility(0);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvScriptResult.setText("");
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvWordCount.setText("约 0 字");
            return;
        }
    }
}

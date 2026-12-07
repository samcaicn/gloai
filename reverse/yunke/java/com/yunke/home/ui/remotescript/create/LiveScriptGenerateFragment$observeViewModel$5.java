package com.yunke.home.ui.remotescript.create;
final class LiveScriptGenerateFragment$observeViewModel$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment this$0;

    public LiveScriptGenerateFragment$observeViewModel$5(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof com.android.lib.base.data.a)) {
            if (!(p5 instanceof p.a)) {
                if ((p5 instanceof p.b)) {
                    String v1_4;
                    ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtn.setEnabled(1);
                    ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtn.setAlpha(1065353216);
                    ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setEnabled(1);
                    ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setAlpha(1065353216);
                    com.android.lib.base.utils.l v0_21 = this.this$0.getVb();
                    if (com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.I(this.this$0) == null) {
                        v1_4 = "保存并使用";
                    } else {
                        v1_4 = "保存";
                    }
                    ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) v0_21).tvBtn.setText(v1_4);
                    android.content.Context v4_7 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "requireContext(...)");
                    String v5_23 = ((p.b) p5).a().getMessage();
                    if (v5_23 == null) {
                        v5_23 = "保存剧本失败";
                    }
                    com.android.lib.base.utils.l.a.d(v4_7, v5_23);
                }
                return;
            } else {
                if (com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.I(this.this$0) == null) {
                    com.android.lib.base.utils.l v0_28 = new android.content.Intent();
                    v0_28.putExtra("script_id", ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$a) ((p.a) p5).c()).b());
                    v0_28.putExtra("script_first_sentence", ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$a) ((p.a) p5).c()).a());
                    this.this$0.requireActivity().setResult(-1, v0_28);
                    this.this$0.requireActivity().finish();
                    return;
                } else {
                    com.android.lib.base.utils.l v0_32 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_32, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v0_32, "保存成功");
                    this.this$0.requireActivity().getSupportFragmentManager().setFragmentResult("request_key_cloud_script_saved", android.os.Bundle.EMPTY);
                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    return;
                }
            }
        } else {
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtn.setEnabled(0);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtn.setAlpha(1056964608);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setEnabled(0);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setAlpha(1056964608);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvBtn.setText("保存中...");
            return;
        }
    }
}

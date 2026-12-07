package com.yunke.home.ui.remotescript.create;
final class LiveScriptGenerateFragment$observeViewModel$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment this$0;

    public LiveScriptGenerateFragment$observeViewModel$3(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1)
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
            com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.M(this.this$0, 0);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvBtn.setText("生成剧本");
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setVisibility(8);
            return;
        } else {
            String v2_2;
            com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.M(this.this$0, 1);
            if (com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.I(this.this$0) == null) {
                v2_2 = "保存并使用";
            } else {
                v2_2 = "保存";
            }
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvBtn.setText(v2_2);
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).slBtnRetry.setVisibility(0);
            if (com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.I(this.this$0) != null) {
                android.widget.EditText v4_20 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvScriptTitleLabel;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_20, "tvScriptTitleLabel");
                x.c.r(v4_20);
                android.widget.EditText v4_24 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).etScriptTitle;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_24, "etScriptTitle");
                x.c.r(v4_24);
            }
            com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.K(this.this$0, 1);
            return;
        }
    }
}

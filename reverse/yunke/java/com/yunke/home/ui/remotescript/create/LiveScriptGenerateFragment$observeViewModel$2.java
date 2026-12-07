package com.yunke.home.ui.remotescript.create;
final class LiveScriptGenerateFragment$observeViewModel$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment this$0;

    public LiveScriptGenerateFragment$observeViewModel$2(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p5)
    {
        int v1_5;
        if (p5 != 0) {
            v1_5 = p5;
        } else {
            v1_5 = "";
        }
        int v1_3;
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvScriptResult.setText(v1_5);
        int v0_3 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.this$0.getVb()).tvWordCount;
        if ((p5 != 0) && (p5.length() != 0)) {
            int v1_1 = p5.length();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("约 ");
            v2_1.append(v1_1);
            v2_1.append(" 字");
            v1_3 = v2_1.toString();
        } else {
            v1_3 = "约 0 字";
        }
        v0_3.setText(v1_3);
        if ((p5 != 0) && (p5.length() != 0)) {
            com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.Q(this.this$0, 0, 1, 0);
        }
        return;
    }
}

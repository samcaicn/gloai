package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingAiReplyViewModel$orderReplyList$$inlined$thenBy$1 implements java.util.Comparator {
    final synthetic java.util.Comparator a;
    final synthetic java.util.List b;

    public HostingAiReplyViewModel$orderReplyList$$inlined$thenBy$1(java.util.Comparator p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        java.util.List v0_2 = this.a.compare(p2, p3);
        if (v0_2 == null) {
            return kotlin.comparisons.ComparisonsKt.compareValues(Integer.valueOf(this.b.indexOf(((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) p2))), Integer.valueOf(this.b.indexOf(((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) p3))));
        } else {
            return v0_2;
        }
    }
}

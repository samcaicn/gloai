package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1 implements java.util.Comparator {
    final synthetic java.util.Map a;

    public HostingAiReplyViewModel$orderReplyList$$inlined$compareBy$1(java.util.Map p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p4, Object p5)
    {
        int v4_6;
        java.util.Map v0_0 = ((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) p4).j();
        int v1 = 2147483647;
        Integer v2 = Integer.valueOf(2147483647);
        if (v0_0 == null) {
            v4_6 = v2;
        } else {
            int v4_5;
            int v4_4 = ((Integer) this.a.get(((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) p4).h()));
            if (v4_4 == 0) {
                v4_5 = 2147483647;
            } else {
                v4_5 = v4_4.intValue();
            }
            v4_6 = Integer.valueOf(v4_5);
        }
        if (((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) p5).j()) {
            Integer v5_4 = ((Integer) this.a.get(((com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel) p5).h()));
            if (v5_4 != null) {
                v1 = v5_4.intValue();
            }
            v2 = Integer.valueOf(v1);
        }
        return kotlin.comparisons.ComparisonsKt.compareValues(v4_6, v2);
    }
}

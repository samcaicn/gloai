package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiNetModel$orderReplyList$$inlined$compareBy$1 implements java.util.Comparator {
    final synthetic java.util.Map a;

    public AiNetModel$orderReplyList$$inlined$compareBy$1(java.util.Map p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p4, Object p5)
    {
        int v4_6;
        java.util.Map v0_0 = ((com.yunke.repository.model.GetNumberChooseReplyModel) p4).isChoose();
        int v1 = 2147483647;
        Integer v2 = Integer.valueOf(2147483647);
        if (v0_0 == null) {
            v4_6 = v2;
        } else {
            int v4_5;
            int v4_4 = ((Integer) this.a.get(((com.yunke.repository.model.GetNumberChooseReplyModel) p4).getType()));
            if (v4_4 == 0) {
                v4_5 = 2147483647;
            } else {
                v4_5 = v4_4.intValue();
            }
            v4_6 = Integer.valueOf(v4_5);
        }
        if (((com.yunke.repository.model.GetNumberChooseReplyModel) p5).isChoose()) {
            Integer v5_4 = ((Integer) this.a.get(((com.yunke.repository.model.GetNumberChooseReplyModel) p5).getType()));
            if (v5_4 != null) {
                v1 = v5_4.intValue();
            }
            v2 = Integer.valueOf(v1);
        }
        return kotlin.comparisons.ComparisonsKt.compareValues(v4_6, v2);
    }
}

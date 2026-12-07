package com.yunke.helper.assistreply;
public final class AssistReplyManager$queryMatchRows$$inlined$thenBy$1 implements java.util.Comparator {
    final synthetic java.util.Comparator a;

    public AssistReplyManager$queryMatchRows$$inlined$thenBy$1(java.util.Comparator p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        int v0_1 = this.a.compare(p2, p3);
        if (v0_1 == 0) {
            return kotlin.comparisons.ComparisonsKt.compareValues(((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p2).n(), ((com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel) p3).n());
        } else {
            return v0_1;
        }
    }
}

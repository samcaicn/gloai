package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiFileDetailsActivity$showContent$$inlined$sortedBy$1 implements java.util.Comparator {

    public AiFileDetailsActivity$showContent$$inlined$sortedBy$1()
    {
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        int v2_4;
        int v2_3 = ((com.yunke.repository.model.GetAiFileDetails) p2).getText_order();
        Integer v0 = 0;
        if (v2_3 == 0) {
            v2_4 = 0;
        } else {
            v2_4 = kotlin.text.StringsKt.toIntOrNull(v2_3);
        }
        String v3_1 = ((com.yunke.repository.model.GetAiFileDetails) p3).getText_order();
        if (v3_1 != null) {
            v0 = kotlin.text.StringsKt.toIntOrNull(v3_1);
        }
        return kotlin.comparisons.ComparisonsKt.compareValues(v2_4, v0);
    }
}

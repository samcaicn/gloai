package com.yunke.helper.ui.newMain.material.repository;
public final class MaterialLocalStore$matchInternal$$inlined$thenBy$2 implements java.util.Comparator {
    final synthetic java.util.Comparator a;
    final synthetic java.util.Map b;

    public MaterialLocalStore$matchInternal$$inlined$thenBy$2(java.util.Comparator p1, java.util.Map p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final int compare(Object p4, Object p5)
    {
        int v0_2 = this.a.compare(p4, p5);
        if (v0_2 == 0) {
            int v4_4;
            int v4_1 = ((com.yunke.repository.db.table.NewPhraseryMaterialModel) this.b.get(((kotlin.Pair) p4).getFirst()));
            int v0_1 = 0;
            if (v4_1 == 0) {
                v4_4 = 0;
            } else {
                int v4_2 = v4_1.getPhraseryType();
                if ((v4_2 == 0) || (v4_2.intValue() != 1)) {
                } else {
                    v4_4 = 1;
                }
            }
            int v4_5 = Boolean.valueOf(v4_4);
            int v5_4 = ((com.yunke.repository.db.table.NewPhraseryMaterialModel) this.b.get(((kotlin.Pair) p5).getFirst()));
            if (v5_4 != 0) {
                int v5_5 = v5_4.getPhraseryType();
                if ((v5_5 != 0) && (v5_5.intValue() == 1)) {
                    v0_1 = 1;
                }
            }
            return kotlin.comparisons.ComparisonsKt.compareValues(v4_5, Boolean.valueOf(v0_1));
        } else {
            return v0_2;
        }
    }
}

package com.yunke.helper.ui.newMain.material.repository;
public final class MaterialLocalStore$matchInternal$$inlined$thenBy$1 implements java.util.Comparator {
    final synthetic java.util.Comparator a;

    public MaterialLocalStore$matchInternal$$inlined$thenBy$1(java.util.Comparator p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        int v0_1 = this.a.compare(p2, p3);
        if (v0_1 == 0) {
            return kotlin.comparisons.ComparisonsKt.compareValues(((Comparable) ((kotlin.Pair) p2).getFirst()), ((Comparable) ((kotlin.Pair) p3).getFirst()));
        } else {
            return v0_1;
        }
    }
}

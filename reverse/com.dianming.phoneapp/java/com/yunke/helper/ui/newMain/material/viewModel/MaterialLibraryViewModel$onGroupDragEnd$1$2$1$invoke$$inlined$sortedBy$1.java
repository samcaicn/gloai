package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialLibraryViewModel$onGroupDragEnd$1$2$1$invoke$$inlined$sortedBy$1 implements java.util.Comparator {
    final synthetic java.util.Map a;

    public MaterialLibraryViewModel$onGroupDragEnd$1$2$1$invoke$$inlined$sortedBy$1(java.util.Map p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        return kotlin.comparisons.ComparisonsKt.compareValues(((Integer) kotlin.collections.MapsKt.getValue(this.a, Integer.valueOf(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) p2).g()))), ((Integer) kotlin.collections.MapsKt.getValue(this.a, Integer.valueOf(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) p3).g()))));
    }
}

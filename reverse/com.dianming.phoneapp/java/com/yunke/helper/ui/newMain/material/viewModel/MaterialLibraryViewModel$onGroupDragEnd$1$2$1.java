package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$onGroupDragEnd$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.Map a;

    MaterialLibraryViewModel$onGroupDragEnd$1$2$1(java.util.Map p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((java.util.List) p1));
    }

    public final java.util.List invoke(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "chips");
        java.util.List v0_3 = this.a;
        java.util.Map v1_2 = new java.util.ArrayList();
        java.util.ArrayList v2_4 = p6.iterator();
        while (v2_4.hasNext()) {
            Object v3_2 = v2_4.next();
            if (v0_3.containsKey(Integer.valueOf(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v3_2).g()))) {
                v1_2.add(v3_2);
            }
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.sortedWith(v1_2, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1$2$1$invoke$$inlined$sortedBy$1(this.a));
        java.util.Map v1_0 = this.a;
        java.util.ArrayList v2_3 = new java.util.ArrayList();
        java.util.List v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            Object v3_1 = v6_1.next();
            if (!v1_0.containsKey(Integer.valueOf(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v3_1).g()))) {
                v2_3.add(v3_1);
            }
        }
        return kotlin.collections.CollectionsKt.plus(v0_2, v2_3);
    }
}

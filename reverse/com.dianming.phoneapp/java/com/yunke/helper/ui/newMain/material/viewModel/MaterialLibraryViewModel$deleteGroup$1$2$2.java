package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$deleteGroup$1$2$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int a;

    MaterialLibraryViewModel$deleteGroup$1$2$2(int p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((java.util.List) p1));
    }

    public final java.util.List invoke(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        int v0_1 = this.a;
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            Object v2_0 = v5_1.next();
            if (((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v2_0).g() != v0_1) {
                v1_1.add(v2_0);
            }
        }
        return v1_1;
    }
}

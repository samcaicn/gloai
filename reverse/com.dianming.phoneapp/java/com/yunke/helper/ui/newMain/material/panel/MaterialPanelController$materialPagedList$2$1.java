package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelController$materialPagedList$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic Integer a;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType b;

    MaterialPanelController$materialPagedList$2$1(Integer p1, com.yunke.helper.ui.newMain.material.model.MaterialViewType p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        com.yunke.helper.ui.newMain.material.repository.MaterialRepository v1 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b();
        Integer v2_0 = this.a;
        if (v2_0 == null) {
            v2_0 = this.b.d();
        }
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource(v1, v2_0, this.b.e(), 0, 0, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$materialPagedList$2$1$1(this.a), 24, 0);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

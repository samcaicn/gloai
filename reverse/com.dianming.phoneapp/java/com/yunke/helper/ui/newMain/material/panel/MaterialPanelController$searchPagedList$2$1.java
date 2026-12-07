package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelController$searchPagedList$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;

    MaterialPanelController$searchPagedList$2$1(String p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b(), 0, 0, this.a, 0, 0, 52, 0);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

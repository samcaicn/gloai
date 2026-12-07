package com.yunke.helper.ui.newMain.material;
final class MaterialLibraryActivity$setContentId$view$1$1$onDownloadMaterial$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.MaterialLibraryActivity a;

    MaterialLibraryActivity$setContentId$view$1$1$onDownloadMaterial$1$1(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "row");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.k(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a, this.a, p9.p(), p9.q(), 0, 8, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}

package com.yunke.helper.ui.newMain.material;
final class MaterialLibraryActivity$setContentId$view$1$1$onForwardMaterial$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.newMain.material.MaterialLibraryActivity b;

    MaterialLibraryActivity$setContentId$view$1$1$onForwardMaterial$1$1(boolean p1, com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "row");
        if (!this.a) {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.l(this.b, p6.p(), p6.q());
            return;
        } else {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.p(this.b, p6.p(), p6.q(), new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1$onForwardMaterial$1$1$1(this.b));
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}

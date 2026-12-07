package com.yunke.helper.ui.newMain.material;
final class MaterialLibraryActivity$setContentId$view$1$1$onShareMoments$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.MaterialLibraryActivity a;

    MaterialLibraryActivity$setContentId$view$1$1$onShareMoments$1$1(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "row");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.r(this.a, p4.p(), p4.q());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}

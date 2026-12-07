package com.yunke.helper.ui.newMain.material;
final class MaterialLibraryActivity$setContentId$view$1$1$onEditMaterial$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.MaterialLibraryActivity a;

    MaterialLibraryActivity$setContentId$view$1$1$onEditMaterial$1$1(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.J(this.a).launch(com.yunke.helper.ui.newMain.material.MaterialEditActivity.b.a(this.a, p4));
        return;
    }
}

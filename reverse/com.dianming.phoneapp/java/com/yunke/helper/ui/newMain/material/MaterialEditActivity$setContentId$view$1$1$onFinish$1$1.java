package com.yunke.helper.ui.newMain.material;
final class MaterialEditActivity$setContentId$view$1$1$onFinish$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.MaterialEditActivity a;

    MaterialEditActivity$setContentId$view$1$1$onFinish$1$1(com.yunke.helper.ui.newMain.material.MaterialEditActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean p2)
    {
        if (p2 != null) {
            this.a.setResult(-1);
        }
        this.a.finish();
        return;
    }
}

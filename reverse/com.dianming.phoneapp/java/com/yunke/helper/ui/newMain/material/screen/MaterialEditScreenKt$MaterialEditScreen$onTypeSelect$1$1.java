package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditScreen$onTypeSelect$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel a;
    final synthetic com.yunke.helper.compose.components.MediaPicker b;

    MaterialEditScreenKt$MaterialEditScreen$onTypeSelect$1$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, com.yunke.helper.compose.components.MediaPicker p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialMsgType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        this.a.t();
        com.yunke.helper.compose.components.MediaPicker v2_7 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$onTypeSelect$1$1$WhenMappings.a[p2.ordinal()];
        if (v2_7 == 1) {
            this.a.L();
            return;
        } else {
            if (v2_7 == 2) {
                this.a.N();
                return;
            } else {
                if (v2_7 == 3) {
                    this.b.b();
                    return;
                } else {
                    if (v2_7 == 4) {
                        this.b.c();
                        return;
                    } else {
                        if (v2_7 == 5) {
                            String[] v0_7 = new String[0];
                            this.b.a(v0_7);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialMsgType) p1));
        return kotlin.Unit.INSTANCE;
    }
}

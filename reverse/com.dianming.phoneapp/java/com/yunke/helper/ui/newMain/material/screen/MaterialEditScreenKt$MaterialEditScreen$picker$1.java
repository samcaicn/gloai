package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditScreen$picker$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel a;

    MaterialEditScreenKt$MaterialEditScreen$picker$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.compose.components.PickedMedia p5)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "media");
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_1 = this.a;
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType v1_3 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt$MaterialEditScreen$picker$1$WhenMappings.a[p5.h().ordinal()];
        if (v1_3 == 1) {
            v1_0 = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d;
        } else {
            if (v1_3 == 2) {
                v1_0 = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e;
            } else {
                if (v1_3 != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    v1_0 = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f;
                }
            }
        }
        String v2_5 = android.net.Uri.fromFile(new java.io.File(p5.i())).toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "fromFile(File(media.path)).toString()");
        v0_1.l(v1_0, v2_5, p5.g(), p5.j());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.compose.components.PickedMedia) p1));
        return kotlin.Unit.INSTANCE;
    }
}

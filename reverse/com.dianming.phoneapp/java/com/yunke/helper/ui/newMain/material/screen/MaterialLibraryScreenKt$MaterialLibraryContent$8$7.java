package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$8$7 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function2 d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic kotlin.jvm.functions.Function2 f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function0 h;
    final synthetic kotlin.jvm.functions.Function0 i;
    final synthetic int j;
    final synthetic kotlin.jvm.functions.Function0 k;
    final synthetic int l;
    final synthetic int m;

    MaterialLibraryScreenKt$MaterialLibraryContent$8$7(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function2 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function2 p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function0 p8, kotlin.jvm.functions.Function0 p9, int p10, kotlin.jvm.functions.Function0 p11, int p12, int p13)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        this.l = p12;
        this.m = p13;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p20, int p21)
    {
        if (((p21 & 11) == 2) && (p20.getSkipping())) {
            p20.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-306873079, p21, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryContent.<anonymous>.<anonymous> (MaterialLibraryScreen.kt:726)");
            }
            boolean v1_4 = this.l;
            java.util.List v2_4 = this.m;
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet(this.a.t(), this.a.w(), this.a.u(), this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, p20, ((((((((v1_4 << 9) & 7168) | 8) | ((v2_4 >> 3) & 57344)) | ((v2_4 >> 3) & 458752)) | ((v2_4 >> 3) & 29360128)) | ((v2_4 >> 3) & 234881024)) | ((v2_4 << 21) & 1879048192)), ((((v2_4 >> 3) & 14) | (v1_4 & 112)) | (v1_4 & 896)), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}

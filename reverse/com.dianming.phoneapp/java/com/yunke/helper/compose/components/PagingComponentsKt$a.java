package com.yunke.helper.compose.components;
final class PagingComponentsKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 a;

    PagingComponentsKt$a(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p27, androidx.compose.runtime.Composer p28, int p29)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "$this$item");
        if (((p29 & 81) == 16) && (p28.getSkipping())) {
            p28.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-649857762, p29, -1, "com.yunke.helper.compose.components.pagingAppendFooter.<anonymous> (PagingComponents.kt:63)");
            }
            boolean v0_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.material.TextKt.Text--4IGK_g("加载失败，点击重试", androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 0, 0, this.a, 7, 0), v0_2.Xe()), com.yunke.helper.compose.theme.AppColors.a.I0(), v0_2.wg(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, p28, 3462, 0, 130544);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}

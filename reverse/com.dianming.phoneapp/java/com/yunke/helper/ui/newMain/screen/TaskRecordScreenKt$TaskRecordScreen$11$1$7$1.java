package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$7$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.paging.compose.LazyPagingItems a;

    TaskRecordScreenKt$TaskRecordScreen$11$1$7$1(androidx.paging.compose.LazyPagingItems p1)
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1945207258, p29, -1, "com.yunke.helper.ui.newMain.screen.TaskRecordScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskRecordScreen.kt:317)");
            }
            boolean v0_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.material.TextKt.Text--4IGK_g("网络异常，点击重试", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 0, 0, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$7$1$1(this.a), 7, 0), 0, v0_2.Xe(), 1, 0), com.yunke.helper.compose.theme.AppColors.a.J3(), v0_2.wg(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, p28, 3462, 0, 130544);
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

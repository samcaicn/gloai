package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AssistEmployeeCard$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    AssistReplySettingScreenKt$AssistEmployeeCard$2(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.access$AssistEmployeeCard(this.a, this.b, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.c | 1)));
        return;
    }
}

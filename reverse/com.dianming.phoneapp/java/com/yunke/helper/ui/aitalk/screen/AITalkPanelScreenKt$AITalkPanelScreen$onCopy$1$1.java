package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkPanelScreen$onCopy$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.content.Context a;

    AITalkPanelScreenKt$AITalkPanelScreen$onCopy$1$1(android.content.Context p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.aitalk.model.AITalkItemUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_3 = this.a.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((android.content.ClipboardManager) v0_3).setPrimaryClip(android.content.ClipData.newPlainText("aitalk", p3.g()));
        com.yunke.common.util.a.b(this.a, "已复制，去粘贴吧");
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.aitalk.model.AITalkItemUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}

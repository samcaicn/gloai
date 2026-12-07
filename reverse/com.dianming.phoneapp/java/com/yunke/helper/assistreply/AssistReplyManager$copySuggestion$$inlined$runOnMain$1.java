package com.yunke.helper.assistreply;
public final class AssistReplyManager$copySuggestion$$inlined$runOnMain$1 implements java.lang.Runnable {
    final synthetic android.content.Context a;
    final synthetic String b;

    public AssistReplyManager$copySuggestion$$inlined$runOnMain$1(android.content.Context p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        try {
            String v0_10 = this.a.getSystemService("clipboard");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((android.content.ClipboardManager) v0_10).setPrimaryClip(android.content.ClipData.newPlainText("assist_reply", this.b));
            com.yunke.common.util.a.c(this.a, "已复制，请确认后发送");
            String v0_2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (String v0_4) {
            v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
        }
        String v0_6 = kotlin.Result.exceptionOrNull-impl(v0_2);
        if (v0_6 != null) {
            String v1_5 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v0_6.getClass()).getSimpleName();
            String v0_7 = v0_6.getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("AssistReply [COPY] failed: ");
            v2_2.append(v1_5);
            v2_2.append(": ");
            v2_2.append(v0_7);
            v2_2.append("（产品§十：不清空建议）");
            com.yunke.util.j.d(v2_2.toString());
        }
        return;
    }
}

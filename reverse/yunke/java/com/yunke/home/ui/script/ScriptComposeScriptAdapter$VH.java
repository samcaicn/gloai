package com.yunke.home.ui.script;
public final class ScriptComposeScriptAdapter$VH extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    public final com.yunke.home.databinding.ItemScriptComposeScriptBinding a;
    public final synthetic com.yunke.home.ui.script.ScriptComposeScriptAdapter b;

    public ScriptComposeScriptAdapter$VH(com.yunke.home.ui.script.ScriptComposeScriptAdapter p3, com.yunke.home.databinding.ItemScriptComposeScriptBinding p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "vb");
        this.b = p3;
        super(p4.getRoot());
        super.a = p4;
        p4.getRoot().setOnClickListener(new com.yunke.home.ui.script.p(super, p3));
        p4.ivMore.setOnClickListener(new com.yunke.home.ui.script.q(super, p3));
        return;
    }

    public static synthetic void a(com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH p0, com.yunke.home.ui.script.ScriptComposeScriptAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH.d(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH p0, com.yunke.home.ui.script.ScriptComposeScriptAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH.c(p0, p1, p2);
        return;
    }

    public static final void c(com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH p0, com.yunke.home.ui.script.ScriptComposeScriptAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$1");
        com.yunke.home.model.ScriptItem v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 >= null) && (v0_2 < p1.getItemCount())) {
            j4.l v2_1 = com.yunke.home.ui.script.ScriptComposeScriptAdapter.f(p1);
            com.yunke.home.model.ScriptItem v0_1 = com.yunke.home.ui.script.ScriptComposeScriptAdapter.e(p1, v0_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "access$getItem(...)");
            v2_1.invoke(v0_1);
        }
        return;
    }

    public static final void d(com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH p0, com.yunke.home.ui.script.ScriptComposeScriptAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$1");
        com.yunke.home.model.ScriptItem v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 >= null) && (v0_2 < p1.getItemCount())) {
            j4.l v2_1 = com.yunke.home.ui.script.ScriptComposeScriptAdapter.g(p1);
            com.yunke.home.model.ScriptItem v0_1 = com.yunke.home.ui.script.ScriptComposeScriptAdapter.e(p1, v0_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "access$getItem(...)");
            v2_1.invoke(v0_1);
        }
        return;
    }

    public final void e(com.yunke.home.model.ScriptItem p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        StringBuilder v0_1 = kotlin.text.v.d1(kotlin.text.StringsKt__StringsKt.T0(p5.getContent()).toString(), 50);
        android.widget.TextView v1_1 = this.a.tvPreview;
        if (v0_1.length() < p5.getContent().length()) {
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v0_1);
            v2_2.append("...");
            v0_1 = v2_2.toString();
        }
        v1_1.setText(v0_1);
        android.widget.TextView v4_2 = this.a.tvWordCount;
        String v5_1 = p5.getWordCount();
        StringBuilder v0_5 = new StringBuilder();
        v0_5.append(v5_1);
        v0_5.append(" 字");
        v4_2.setText(v0_5.toString());
        return;
    }
}

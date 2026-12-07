package com.yunke.home.ui.script;
public final class ScriptComposeScriptAdapter$a extends androidx.recyclerview.widget.DiffUtil$ItemCallback {
    public static final com.yunke.home.ui.script.ScriptComposeScriptAdapter$a a;

    static ScriptComposeScriptAdapter$a()
    {
        com.yunke.home.ui.script.ScriptComposeScriptAdapter$a.a = new com.yunke.home.ui.script.ScriptComposeScriptAdapter$a();
        return;
    }

    private ScriptComposeScriptAdapter$a()
    {
        return;
    }

    public boolean a(com.yunke.home.model.ScriptItem p1, com.yunke.home.model.ScriptItem p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "a");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "b");
        return kotlin.jvm.internal.Intrinsics.areEqual(p1, p2);
    }

    public bridge synthetic boolean areContentsTheSame(Object p1, Object p2)
    {
        return this.a(((com.yunke.home.model.ScriptItem) p1), ((com.yunke.home.model.ScriptItem) p2));
    }

    public bridge synthetic boolean areItemsTheSame(Object p1, Object p2)
    {
        return this.b(((com.yunke.home.model.ScriptItem) p1), ((com.yunke.home.model.ScriptItem) p2));
    }

    public boolean b(com.yunke.home.model.ScriptItem p3, com.yunke.home.model.ScriptItem p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "a");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "b");
        if (p3.getId() != p4.getId()) {
            return 0;
        } else {
            return 1;
        }
    }
}

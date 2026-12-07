package com.yunke.helper.script;
final class Script$l implements q3.g {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic String b;

    Script$l(kotlin.jvm.functions.Function2 p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(Throwable p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "throwable");
        if (!(p9 instanceof InterruptedException)) {
            String v0_5 = com.yunke.helper.script.Script.d();
            int v9_6 = p9.getMessage();
            Boolean v1_3 = new StringBuilder();
            v1_3.append("Script run 发生错误: ");
            v1_3.append(v9_6);
            com.yunke.util.j.c(v0_5, v1_3.toString());
            this.a.invoke(this.b, Boolean.FALSE);
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.d(), "Script run 任务被中断");
            this.a.invoke(this.b, Boolean.TRUE);
        }
        com.yunke.helper.script.Script v2_1 = com.yunke.helper.script.Script.a;
        com.yunke.helper.script.Script.a0(v2_1, this.b, Boolean.FALSE, 0, 4, 0);
        v2_1.U(0);
        return;
    }

    public bridge synthetic void accept(Object p1)
    {
        this.a(((Throwable) p1));
        return;
    }
}

package com.yunke.helper.script;
final class Script$k implements q3.g {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function2 b;

    Script$k(String p1, kotlin.jvm.functions.Function2 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void accept(Object p9)
    {
        int v0_0 = com.yunke.helper.script.Script.d();
        String v1_1 = com.blankj.utilcode.util.k0.v(p9);
        com.yunke.helper.script.Script v2_2 = new StringBuilder();
        v2_2.append("Script run 任务完成");
        v2_2.append(v1_1);
        com.yunke.util.j.a(v0_0, v2_2.toString());
        com.yunke.helper.script.Script v2_0 = com.yunke.helper.script.Script.a;
        if (v2_0.u().get()) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.d(), "当前是中断返回回来的，不去处理");
            com.yunke.common.utils.b0.q("key_old_task", -1);
            return;
        } else {
            com.yunke.helper.script.Script.a0(v2_0, this.a, p9, 0, 4, 0);
            this.b.invoke(p9, this.a);
            return;
        }
    }
}

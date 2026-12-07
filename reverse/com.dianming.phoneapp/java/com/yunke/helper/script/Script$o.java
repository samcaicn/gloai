package com.yunke.helper.script;
final class Script$o extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;

    Script$o(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "tag");
        com.yunke.helper.script.Script v0_11 = new StringBuilder();
        v0_11.append("---成功处理结果--");
        v0_11.append(p5);
        v0_11.append("--tag--");
        v0_11.append(p6);
        com.yunke.util.j.c(p6, v0_11.toString());
        if ((p5.length() <= 0) || (kotlin.text.StringsKt.contains$default(p5, "手机号", 0, 2, 0))) {
            com.yunke.util.j.c(p6, "---成功处理结果--222");
            com.yunke.helper.script.Script v0_7 = com.yunke.helper.script.Script.a;
            v0_7.P(0);
            v0_7.V(p5, p6);
            return;
        } else {
            com.yunke.util.j.c(p6, "---成功处理结果--111");
            com.yunke.helper.script.Script v0_9 = com.yunke.helper.script.Script.a;
            if (!v0_9.k(p6, android.text.TextUtils.isEmpty(p5))) {
                com.yunke.util.j.c(p6, "---成功处理结果--重试");
                v0_9.M(this.a, p6);
            }
            return;
        }
    }
}

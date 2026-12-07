package com.yunke.helper.script;
final class StepExecutionEngine$a$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int a;

    StepExecutionEngine$a$c(int p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean invoke(int p2)
    {
        Boolean v2_1;
        if (p2 >= this.a) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        return Boolean.valueOf(v2_1);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Number) p1).intValue());
    }
}

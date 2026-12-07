package com.yunke.auxiliary.activity;
final synthetic class AuxiliaryActivity$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.Observer, kotlin.jvm.internal.FunctionAdapter {
    private final synthetic kotlin.jvm.functions.Function1 function;

    AuxiliaryActivity$sam$androidx_lifecycle_Observer$0(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "function");
        this.function = p2;
        return;
    }

    public final boolean equals(Object p3)
    {
        if ((!(p3 instanceof androidx.lifecycle.Observer)) || (!(p3 instanceof kotlin.jvm.internal.FunctionAdapter))) {
            return 0;
        } else {
            return kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.jvm.internal.FunctionAdapter) this).getFunctionDelegate(), ((kotlin.jvm.internal.FunctionAdapter) p3).getFunctionDelegate());
        }
    }

    public final kotlin.Function getFunctionDelegate()
    {
        return ((kotlin.Function) this.function);
    }

    public final int hashCode()
    {
        return ((kotlin.jvm.internal.FunctionAdapter) this).getFunctionDelegate().hashCode();
    }

    public final synthetic void onChanged(Object p2)
    {
        this.function.invoke(p2);
        return;
    }
}

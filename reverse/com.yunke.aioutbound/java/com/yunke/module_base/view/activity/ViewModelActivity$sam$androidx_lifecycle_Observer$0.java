package com.yunke.module_base.view.activity;
final synthetic class ViewModelActivity$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.Observer, kotlin.jvm.internal.FunctionAdapter {
    private final synthetic kotlin.jvm.functions.Function1 function;

    public ViewModelActivity$sam$androidx_lifecycle_Observer$0(kotlin.jvm.functions.Function1 p1)
    {
        p1.getClass();
        this.function = p1;
        return;
    }

    public final boolean equals(Object p3)
    {
        if ((!(p3 instanceof androidx.lifecycle.Observer)) || (!(p3 instanceof kotlin.jvm.internal.FunctionAdapter))) {
            return 0;
        } else {
            return kotlin.jvm.internal.Intrinsics.areEqual(this.getFunctionDelegate(), ((kotlin.jvm.internal.FunctionAdapter) p3).getFunctionDelegate());
        }
    }

    public final kotlin.Function getFunctionDelegate()
    {
        return this.function;
    }

    public final int hashCode()
    {
        return this.getFunctionDelegate().hashCode();
    }

    public final synthetic void onChanged(Object p1)
    {
        this.function.invoke(p1);
        return;
    }
}

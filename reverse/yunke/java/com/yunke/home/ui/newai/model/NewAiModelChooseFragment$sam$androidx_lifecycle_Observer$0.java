package com.yunke.home.ui.newai.model;
final synthetic class NewAiModelChooseFragment$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.Observer, kotlin.jvm.internal.FunctionAdapter {
    private final synthetic j4.l function;

    public NewAiModelChooseFragment$sam$androidx_lifecycle_Observer$0(j4.l p2)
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
            return kotlin.jvm.internal.Intrinsics.areEqual(this.getFunctionDelegate(), ((kotlin.jvm.internal.FunctionAdapter) p3).getFunctionDelegate());
        }
    }

    public final kotlin.b getFunctionDelegate()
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

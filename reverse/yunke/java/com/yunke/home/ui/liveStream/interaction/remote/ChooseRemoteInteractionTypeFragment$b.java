package com.yunke.home.ui.liveStream.interaction.remote;
public final synthetic class ChooseRemoteInteractionTypeFragment$b implements androidx.lifecycle.Observer, kotlin.jvm.internal.FunctionAdapter {
    public final synthetic j4.l a;

    public ChooseRemoteInteractionTypeFragment$b(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "function");
        this.a = p2;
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
        return this.a;
    }

    public final int hashCode()
    {
        return this.getFunctionDelegate().hashCode();
    }

    public final synthetic void onChanged(Object p1)
    {
        this.a.invoke(p1);
        return;
    }
}

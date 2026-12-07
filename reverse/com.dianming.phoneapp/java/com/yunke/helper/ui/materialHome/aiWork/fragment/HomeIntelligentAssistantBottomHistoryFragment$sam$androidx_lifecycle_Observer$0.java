package com.yunke.helper.ui.materialHome.aiWork.fragment;
final synthetic class HomeIntelligentAssistantBottomHistoryFragment$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.Observer, kotlin.jvm.internal.FunctionAdapter {
    private final synthetic kotlin.jvm.functions.Function1 a;

    HomeIntelligentAssistantBottomHistoryFragment$sam$androidx_lifecycle_Observer$0(kotlin.jvm.functions.Function1 p2)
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

    public final kotlin.Function getFunctionDelegate()
    {
        return this.a;
    }

    public final int hashCode()
    {
        return this.getFunctionDelegate().hashCode();
    }

    public final synthetic void onChanged(Object p2)
    {
        this.a.invoke(p2);
        return;
    }
}

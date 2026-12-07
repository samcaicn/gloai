package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class HomeIntelligentAssistantBottomHistoryFragment$special$$inlined$activityViewModels$default$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.fragment.app.Fragment a;

    public HomeIntelligentAssistantBottomHistoryFragment$special$$inlined$activityViewModels$default$1(androidx.fragment.app.Fragment p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final androidx.lifecycle.ViewModelStore invoke()
    {
        androidx.lifecycle.ViewModelStore v0_2 = this.a.requireActivity().getViewModelStore();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireActivity().viewModelStore");
        return v0_2;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

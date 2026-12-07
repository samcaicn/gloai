package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationAnswerSchemeFragment$special$$inlined$viewModels$default$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic androidx.fragment.app.Fragment b;

    public WindowNotificationAnswerSchemeFragment$special$$inlined$viewModels$default$3(kotlin.jvm.functions.Function0 p1, androidx.fragment.app.Fragment p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invoke()
    {
        String v0_4;
        String v0_3 = this.a.invoke();
        androidx.lifecycle.ViewModelProvider$Factory v2 = 0;
        if (!(v0_3 instanceof androidx.lifecycle.HasDefaultViewModelProviderFactory)) {
            v0_4 = 0;
        } else {
            v0_4 = ((androidx.lifecycle.HasDefaultViewModelProviderFactory) v0_3);
        }
        if (v0_4 != null) {
            v2 = v0_4.getDefaultViewModelProviderFactory();
        }
        if (v2 == null) {
            v2 = this.b.getDefaultViewModelProviderFactory();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "(ownerProducer() as? Has…tViewModelProviderFactory");
        return v2;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

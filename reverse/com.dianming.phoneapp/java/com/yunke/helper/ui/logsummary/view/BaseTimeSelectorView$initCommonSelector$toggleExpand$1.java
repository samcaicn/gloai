package com.yunke.helper.ui.logsummary.view;
final class BaseTimeSelectorView$initCommonSelector$toggleExpand$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView a;

    BaseTimeSelectorView$initCommonSelector$toggleExpand$1(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView.l(v0_0, (com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView.k(v0_0) ^ 1));
        if (!com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView.k(this.a)) {
            this.a.getBinding().flTimeContent.setVisibility(8);
            this.a.getBinding().llBottomCollapse.setVisibility(8);
            return;
        } else {
            this.a.getBinding().flTimeContent.setVisibility(0);
            this.a.getBinding().llBottomCollapse.setVisibility(0);
            return;
        }
    }
}

package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class GreenMattingParamsHelper$bind$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.api.studio.model.BaseComponent $component;
    final synthetic j4.a $onParamsChanged;
    final synthetic android.widget.TextView $tvLevel;

    public GreenMattingParamsHelper$bind$2(android.widget.TextView p1, com.yunke.api.studio.model.BaseComponent p2, j4.a p3)
    {
        this.$tvLevel = p1;
        this.$component = p2;
        this.$onParamsChanged = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3)
    {
        this.$tvLevel.setText(String.valueOf(p3));
        this.$component.setGreenMattingLevel(p3);
        j4.a v2_1 = this.$onParamsChanged;
        if (v2_1 != null) {
            v2_1.invoke();
        }
        return;
    }
}

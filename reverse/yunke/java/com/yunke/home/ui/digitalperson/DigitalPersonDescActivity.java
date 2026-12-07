package com.yunke.home.ui.digitalperson;
public final class DigitalPersonDescActivity extends com.android.lib.base.activity.BaseUIActivity {
    public static final com.yunke.home.ui.digitalperson.DigitalPersonDescActivity$Companion Companion;

    static DigitalPersonDescActivity()
    {
        com.yunke.home.ui.digitalperson.DigitalPersonDescActivity.Companion = new com.yunke.home.ui.digitalperson.DigitalPersonDescActivity$Companion(0);
        return;
    }

    public DigitalPersonDescActivity()
    {
        return;
    }

    public void setupViews(android.os.Bundle p7)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        android.widget.Button v0_0 = ((com.yunke.home.databinding.ActivityDigitalDescBinding) this.n()).btnPay;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "btnPay");
        x.c.n(v0_0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonDescActivity$setupViews$1(this), 1, 0);
        return;
    }
}

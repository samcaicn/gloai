package com.yunke.home.ui.liveStream.quicklive;
final class AddDigitalPersonDialog$initListeners$4$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog this$0;

    public AddDigitalPersonDialog$initListeners$4$1(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "scannedResult");
        android.content.Context v1_1 = this.this$0.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getContext(...)");
        String v2_3 = new StringBuilder();
        v2_3.append("扫描结果：");
        v2_3.append(p5);
        com.android.lib.base.utils.l.a.d(v1_1, v2_3.toString());
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog v0_2 = com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.R(this.this$0);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etStreamUrl");
            v0_2 = 0;
        }
        int v5_2;
        v0_2.setText(p5);
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.S(this.this$0);
        if (p5.length() <= 0) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.T(this.this$0, v5_2);
        return;
    }
}

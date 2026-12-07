package com.yunke.home.ui.qr;
public final class QRScanActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final com.yunke.home.ui.qr.QRScanActivity$Companion Companion;
    public com.yunke.home.databinding.ActivityQrScanBinding a;
    public com.journeyapps.barcodescanner.CaptureManager b;

    static QRScanActivity()
    {
        com.yunke.home.ui.qr.QRScanActivity.Companion = new com.yunke.home.ui.qr.QRScanActivity$Companion(0);
        return;
    }

    public QRScanActivity()
    {
        return;
    }

    public static synthetic void m(com.yunke.home.ui.qr.QRScanActivity p0, com.journeyapps.barcodescanner.BarcodeResult p1)
    {
        com.yunke.home.ui.qr.QRScanActivity.p(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.home.ui.qr.QRScanActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.qr.QRScanActivity.r(p0, p1);
        return;
    }

    public static final void p(com.yunke.home.ui.qr.QRScanActivity p5, com.journeyapps.barcodescanner.BarcodeResult p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        com.android.lib.base.utils.l v6_5 = p6.getText();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
        if (kotlin.text.StringsKt__StringsKt.W(v6_5)) {
            com.android.lib.base.utils.l.a.d(p5, "扫描失败，请重试");
            return;
        } else {
            String v3_1 = new StringBuilder();
            v3_1.append("扫描结果: ");
            v3_1.append(v6_5);
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.a(v3_1.toString(), v4_1);
            timber.log.Timber$a v2_2 = new android.content.Intent();
            v2_2.putExtra("scan_result", v6_5);
            p5.setResult(-1, v2_2);
            p5.finish();
            return;
        }
    }

    private final void q()
    {
        String v0_0 = this.a;
        com.yunke.home.databinding.ActivityQrScanBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.toolbar.setNavigationOnClickListener(new w2.b(this));
        String v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvTitle.setText("扫描二维码");
        android.widget.TextView v4_1 = this.a;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvHint.setText("将二维码放入框内，即可自动扫描");
        return;
    }

    public static final void r(com.yunke.home.ui.qr.QRScanActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    public final void o(android.os.Bundle p5)
    {
        android.content.Intent v1_0 = this.a;
        com.yunke.home.databinding.ActivityQrScanBinding v2 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        w2.a v0_4 = new com.journeyapps.barcodescanner.CaptureManager(this, v1_0.barcodeScanner);
        this.b = v0_4;
        v0_4.initializeFromIntent(this.getIntent(), p5);
        com.journeyapps.barcodescanner.DecoratedBarcodeView v5_1 = this.b;
        if (v5_1 != null) {
            v5_1.decode();
        }
        com.journeyapps.barcodescanner.DecoratedBarcodeView v5_2 = this.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        v5_2.barcodeScanner.setStatusText("将二维码放入框内，即可自动扫描");
        com.journeyapps.barcodescanner.DecoratedBarcodeView v5_4 = this.a;
        if (v5_4 != null) {
            v2 = v5_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.barcodeScanner.decodeContinuous(new w2.a(this));
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = com.yunke.home.databinding.ActivityQrScanBinding.inflate(this.getLayoutInflater());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "inflate(...)");
        this.a = v0_0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        this.setContentView(v0_0.getRoot());
        this.q();
        this.o(p3);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.journeyapps.barcodescanner.CaptureManager v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.onDestroy();
        }
        return;
    }

    public void onPause()
    {
        super.onPause();
        com.journeyapps.barcodescanner.CaptureManager v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.onPause();
        }
        return;
    }

    public void onRequestPermissionsResult(int p2, String[] p3, int[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "permissions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "grantResults");
        super.onRequestPermissionsResult(p2, p3, p4);
        com.journeyapps.barcodescanner.CaptureManager v1_1 = this.b;
        if (v1_1 != null) {
            v1_1.onRequestPermissionsResult(p2, p3, p4);
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.journeyapps.barcodescanner.CaptureManager v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.onResume();
        }
        return;
    }

    public void onSaveInstanceState(android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "outState");
        super.onSaveInstanceState(p2);
        com.journeyapps.barcodescanner.CaptureManager v1_1 = this.b;
        if (v1_1 != null) {
            v1_1.onSaveInstanceState(p2);
        }
        return;
    }
}

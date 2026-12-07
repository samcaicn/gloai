package com.yunke.aioutbound.view.setting.outbound;
public final class KhbScanActivity extends te {
    public static final synthetic int c;
    public com.yunke.aioutbound.databinding.ActivityKhbScanBinding a;
    public id0 b;

    public KhbScanActivity()
    {
        return;
    }

    public final void onCreate(android.os.Bundle p6)
    {
        super.onCreate(p6);
        com.journeyapps.barcodescanner.BarcodeView v0_6 = com.yunke.aioutbound.databinding.ActivityKhbScanBinding.inflate(this.getLayoutInflater());
        v0_6.getClass();
        this.a = v0_6;
        this.setContentView(v0_6.getRoot());
        com.journeyapps.barcodescanner.BarcodeView v0_0 = this.a;
        int v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvBack.setOnClickListener(new t01(this, 10));
        int v3_2 = this.a;
        if (v3_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        com.journeyapps.barcodescanner.BarcodeView v0_4 = new id0(this, v3_2.zxingBarcodeScanner);
        this.b = v0_4;
        v0_4.c(this.getIntent(), p6);
        int v5_1 = this.b;
        if (v5_1 != 0) {
            v2_0 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("capture");
        }
        int v5_3 = v2_0.b;
        com.journeyapps.barcodescanner.BarcodeView v0_5 = v5_3.a;
        sb3 v1_4 = new sb3(v5_3, v2_0.l, 12, 0);
        v0_5.B = 2;
        v0_5.C = v1_4;
        v0_5.k();
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        android.os.Handler v2_1 = this.b;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("capture");
            v2_1 = 0;
        }
        v2_1.g = 1;
        v2_1.h.a();
        v2_1.j.removeCallbacksAndMessages(0);
        return;
    }

    public final void onPause()
    {
        super.onPause();
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("capture");
            v0_1 = 0;
        }
        v0_1.d();
        return;
    }

    public final void onRequestPermissionsResult(int p1, String[] p2, int[] p3)
    {
        p2.getClass();
        p3.getClass();
        super.onRequestPermissionsResult(p1, p2, p3);
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("capture");
            v0_1 = 0;
        }
        v0_1.e(p1, p3);
        return;
    }

    public final void onResume()
    {
        super.onResume();
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("capture");
            v0_1 = 0;
        }
        v0_1.f();
        return;
    }

    public final void onSaveInstanceState(android.os.Bundle p2)
    {
        p2.getClass();
        super.onSaveInstanceState(p2);
        int v1_1 = this.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("capture");
            v1_1 = 0;
        }
        p2.putInt("SAVED_ORIENTATION_LOCK", v1_1.c);
        return;
    }
}

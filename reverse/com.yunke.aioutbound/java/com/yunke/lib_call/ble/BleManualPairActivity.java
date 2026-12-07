package com.yunke.lib_call.ble;
public final class BleManualPairActivity extends te {
    public static final synthetic int f;
    public com.yunke.module_call.databinding.ActivityBleManualPairBinding a;
    public pq b;
    public ev c;
    public boolean d;
    public final u7 e;

    public BleManualPairActivity()
    {
        u7 v0_2 = this.registerForActivityResult(new t7(2), new de(this, 1));
        v0_2.getClass();
        this.e = v0_2;
        return;
    }

    public final void g()
    {
        na v0_1 = new na(this);
        v0_1.setTitle(this.getString(com.yunke.lib_common.R$string.ble_manual_need_bluetooth));
        v0_1.setMessage(this.getString(com.yunke.lib_common.R$string.ble_manual_enable_bluetooth_message));
        v0_1.setPositiveButton(this.getString(com.yunke.lib_common.R$string.ble_login_go_enable), new gv(this, 0));
        v0_1.setNegativeButton(this.getString(com.yunke.lib_common.R$string.ble_cancel), 0);
        v0_1.show();
        return;
    }

    public final void h()
    {
        com.yunke.lib_common.util.LogUtil.i("BleManualPairActivity", "停止扫描");
        this.d = 0;
        android.widget.LinearLayout v0_1 = this.b;
        int v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_1 = 0;
        }
        v0_1.a.y0();
        android.widget.LinearLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.btnScan.setText(this.getString(com.yunke.lib_common.R$string.ble_manual_scan));
        android.widget.LinearLayout v0_5 = this.a;
        if (v0_5 != null) {
            v1_1 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.llScanStatus.setVisibility(8);
        this.i();
        return;
    }

    public final void i()
    {
        int v0_0 = this.c;
        android.widget.TextView v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v0_0 = 0;
        }
        int v0_1;
        int v2 = 0;
        if (v0_0.getItemCount() != 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        String v3_0 = this.a;
        if (v3_0 != null) {
            v1_0 = v3_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if ((v0_1 == 0) || (this.d)) {
            v2 = 8;
        }
        v1_0.tvEmpty.setVisibility(v2);
        return;
    }

    public final void onCreate(android.os.Bundle p18)
    {
        super.onCreate(p18);
        android.widget.Button v1_12 = com.yunke.module_call.databinding.ActivityBleManualPairBinding.inflate(this.getLayoutInflater());
        v1_12.getClass();
        this.a = v1_12;
        this.setContentView(v1_12.getRoot());
        android.widget.Button v1_0 = this.getSupportActionBar();
        if (v1_0 != null) {
            v1_0.f();
        }
        this.b = pq.o.l(this);
        android.widget.Button v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.ivBack.setOnClickListener(new fv(this, 0));
        this.c = new ev(new j0(this, 13));
        android.widget.Button v1_8 = this.a;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        v1_8.rvDevices.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        android.widget.Button v1_10 = this.a;
        if (v1_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_10 = 0;
        }
        android.widget.Button v1_11 = v1_10.rvDevices;
        androidx.lifecycle.LifecycleCoroutineScope v4_6 = this.c;
        if (v4_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v4_6 = 0;
        }
        v1_11.setAdapter(v4_6);
        android.widget.Button v1_13 = this.a;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_13 = 0;
        }
        v1_13.btnScan.setOnClickListener(new fv(this, 1));
        this.i();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new iv(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new kv(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new mv(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new ov(this, 0), 3, 0);
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        if (this.d) {
            rs v1_1 = this.b;
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
                v1_1 = 0;
            }
            v1_1.a.y0();
        }
        return;
    }

    public final void onRequestPermissionsResult(int p5, String[] p6, int[] p7)
    {
        p6.getClass();
        p7.getClass();
        super.onRequestPermissionsResult(p5, p6, p7);
        if (p5 == 1001) {
            int v1_2 = 0;
            while(true) {
                String v2 = 0;
                if (v1_2 >= p7.length) {
                    break;
                }
                if (p7[v1_2] != null) {
                    gv v7_1 = 0;
                    while (v7_1 < p6.length) {
                        int v1_0 = p6[v7_1];
                        if ((af2.g0(this, v1_0)) || (af2.m(this, v1_0) == 0)) {
                            v7_1++;
                        } else {
                            na v5_9 = new na(this);
                            v5_9.setTitle(this.getString(com.yunke.lib_common.R$string.ble_login_permission_denied_title));
                            v5_9.setMessage(this.getString(com.yunke.lib_common.R$string.ble_login_permission_denied_message));
                            v5_9.setPositiveButton(this.getString(com.yunke.lib_common.R$string.ble_login_go_settings), new gv(this, 1));
                            v5_9.setNegativeButton(this.getString(com.yunke.lib_common.R$string.ble_cancel), 0);
                            v5_9.show();
                            return;
                        }
                    }
                    android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.ble_manual_need_permission), 0).show();
                    return;
                } else {
                    v1_2++;
                }
            }
            na v5_1 = this.b;
            if (v5_1 != null) {
                v2 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            }
            if (!v2.a.P()) {
                this.g();
            } else {
                this.startScan();
                return;
            }
        }
        return;
    }

    public final void startScan()
    {
        com.yunke.lib_common.util.LogUtil.i("BleManualPairActivity", "开始扫描");
        this.d = 1;
        int v0_1 = this.b;
        com.yunke.module_call.databinding.ActivityBleManualPairBinding v1_1 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bleAudioBridge");
            v0_1 = 0;
        }
        v0_1.a.w0();
        int v0_3 = this.a;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.btnScan.setText(this.getString(com.yunke.lib_common.R$string.ble_manual_stop_scan));
        int v0_5 = this.a;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.llScanStatus.setVisibility(0);
        int v0_8 = this.a;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.tvScanStatus.setText(this.getString(com.yunke.lib_common.R$string.ble_manual_scanning));
        android.widget.TextView v4_1 = this.a;
        if (v4_1 != null) {
            v1_1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.tvEmpty.setVisibility(8);
        return;
    }
}

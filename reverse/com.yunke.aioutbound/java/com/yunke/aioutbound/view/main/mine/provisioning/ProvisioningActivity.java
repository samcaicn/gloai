package com.yunke.aioutbound.view.main.mine.provisioning;
public final class ProvisioningActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements lw {
    public static final nm3 Companion = None;
    private static final int REQUEST_PERMISSIONS = 20481;
    private final om3 deviceAdapter;
    private boolean hasScanned;
    private ww manager;
    private boolean navigated;

    static ProvisioningActivity()
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity.Companion = new nm3();
        return;
    }

    public ProvisioningActivity()
    {
        this.deviceAdapter = new om3(new eb3(this, 3));
        return;
    }

    private final boolean checkPermissions()
    {
        String[] v0_1 = new java.util.ArrayList();
        if (android.os.Build$VERSION.SDK_INT >= 31) {
            if (af2.m(this, "android.permission.BLUETOOTH_SCAN") != 0) {
                v0_1.add("android.permission.BLUETOOTH_SCAN");
            }
            if (af2.m(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                v0_1.add("android.permission.BLUETOOTH_CONNECT");
            }
        }
        if (af2.m(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            v0_1.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (v0_1.isEmpty()) {
            return 1;
        } else {
            int v2_2 = new String[0];
            af2.e0(this, ((String[]) v0_1.toArray(v2_2)), 20481);
            return 0;
        }
    }

    private static final kotlin.Unit deviceAdapter$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity p5, kw p6)
    {
        p6.getClass();
        kotlin.Unit v5_1 = p5.manager;
        if (v5_1 != null) {
            android.bluetooth.BluetoothDevice v0 = p6.a;
            android.bluetooth.BluetoothGatt v6_3 = p6.b;
            v0.getClass();
            v5_1.j();
            v5_1.a();
            v5_1.m = v6_3;
            v5_1.e(s12.k("connecting to ", v6_3, " (", v0.getAddress(), ")"));
            v5_1.h(new pw(v6_3));
            v5_1.e = v0.connectGatt(v5_1.a, 0, v5_1.D, 2);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void l(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity p0, kw p1)
    {
        return com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity.deviceAdapter$lambda$0(p0, p1);
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity p1, android.view.View p2)
    {
        boolean v2_0 = p1.manager;
        if (v2_0) {
            boolean v2_3 = v2_0.d;
            if ((v2_3) && (v2_3.isEnabled() == 1)) {
                if (p1.checkPermissions()) {
                    p1.hasScanned = 1;
                    ww v1_1 = p1.manager;
                    if (v1_1 != null) {
                        v1_1.i();
                    }
                }
                return;
            }
        }
        boolean v2_1 = p1.getString(com.yunke.lib_common.R$string.ble_please_enable_bluetooth);
        v2_1.getClass();
        p1.toast(v2_1);
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity p1, android.view.View p2)
    {
        String v2_0 = p1.manager;
        if ((v2_0 != null) && ((v2_0.l == 1) && (!p1.navigated))) {
            p1.navigated = 1;
            ee.z(p1.getContext(), "/App/ProvisioningDetailActivity", 0, p1.getContext());
        }
        return;
    }

    private final void toast(String p2)
    {
        android.widget.Toast.makeText(this.getContext(), p2, 0).show();
        return;
    }

    private final void updateEmptyState(boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityProvisioningBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
        if (v0_1 != null) {
            int v2;
            if (p4 == null) {
                v2 = 8;
            } else {
                v2 = 0;
            }
            v0_1.llEmpty.setVisibility(v2);
            if (p4 != null) {
                int v3_2;
                if (!this.hasScanned) {
                    v3_2 = com.yunke.lib_common.R$string.prov_scan_hint;
                } else {
                    v3_2 = com.yunke.lib_common.R$string.prov_no_devices;
                }
                v0_1.tvEmptyHint.setText(v3_2);
            }
        }
        return;
    }

    public void initData()
    {
        ww v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        ww v0_13 = this.getToolBarView();
        if (v0_13 != null) {
            String v1_0 = this.getString(com.yunke.lib_common.R$string.prov_assistant_detail);
            v1_0.getClass();
            v0_13.setTitleText(v1_0);
        }
        ww v0_2 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
        if (v0_2 != null) {
            ww v0_3 = v0_2.rvDevices;
            if (v0_3 != null) {
                v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        ww v0_5 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
        if (v0_5 != null) {
            ww v0_6 = v0_5.rvDevices;
            if (v0_6 != null) {
                v0_6.setAdapter(this.deviceAdapter);
            }
        }
        ww v0_8 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
        if (v0_8 != null) {
            ww v0_9 = v0_8.tvState;
            if (v0_9 != null) {
                v0_9.setText(this.getString(com.yunke.lib_common.R$string.prov_state_idle));
            }
        }
        this.updateEmptyState(1);
        ww v0_11 = this.getApplicationContext();
        v0_11.getClass();
        this.manager = ww.E.n(v0_11);
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onDestroy()
    {
        if (this.isFinishing()) {
            ww v0_1 = this.manager;
            if (v0_1 != null) {
                if (v0_1.b == this) {
                    v0_1.b = 0;
                }
                v0_1.j();
                v0_1.a();
            }
        }
        this.manager = 0;
        super.onDestroy();
        return;
    }

    public void onDeviceInfo(xs p1)
    {
        p1.getClass();
        return;
    }

    public void onDiagList(java.util.List p1)
    {
        p1.getClass();
        return;
    }

    public void onEvent(bs2 p1)
    {
        p1.getClass();
        return;
    }

    public void onLog(String p1)
    {
        p1.getClass();
        return;
    }

    public void onRequestPermissionsResult(int p3, String[] p4, int[] p5)
    {
        p4.getClass();
        p5.getClass();
        super.onRequestPermissionsResult(p3, p4, p5);
        if (p3 == 20481) {
            String v3_1;
            int v4_1 = 0;
            if (p5.length != 0) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            if (v3_1 == null) {
                while (v4_1 < p5.length) {
                    if (p5[v4_1] == 0) {
                        v4_1++;
                    }
                }
                this.hasScanned = 1;
                ww v2_1 = this.manager;
                if (v2_1 == null) {
                    return;
                } else {
                    v2_1.i();
                    return;
                }
            }
            String v3_4 = this.getString(com.yunke.lib_common.R$string.ble_need_bluetooth_permission);
            v3_4.getClass();
            this.toast(v3_4);
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.navigated = 0;
        int v0_6 = this.manager;
        if (v0_6 != 0) {
            v0_6.b = this;
        }
        if (v0_6 != 0) {
            android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
            if (v1_2 != null) {
                android.widget.TextView v1_0 = v1_2.tvState;
                if (v1_0 != null) {
                    String v3_1;
                    if (!v0_6.l) {
                        if (!v0_6.n) {
                            v3_1 = this.getString(com.yunke.lib_common.R$string.prov_state_idle);
                        } else {
                            v3_1 = this.getString(com.yunke.lib_common.R$string.prov_state_connected, new Object[] {v0_6.m}));
                        }
                    } else {
                        v3_1 = this.getString(com.yunke.lib_common.R$string.prov_state_authenticated, new Object[] {v0_6.m}));
                    }
                    v1_0.setText(v3_1);
                }
            }
        }
        return;
    }

    public void onSavedList(java.util.List p1)
    {
        p1.getClass();
        return;
    }

    public void onScanResults(java.util.List p4)
    {
        p4.getClass();
        om3 v0 = this.deviceAdapter;
        v0.getClass();
        p4.getClass();
        java.util.ArrayList v1 = v0.b;
        v1.clear();
        v1.addAll(((java.util.Collection) p4));
        v0.notifyDataSetChanged();
        this.updateEmptyState(p4.isEmpty());
        return;
    }

    public void onStateChanged(tw p4)
    {
        p4.getClass();
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
        if (v0_1 != 0) {
            String v1_5;
            int v0_2 = v0_1.tvState;
            if (!(p4 instanceof rw)) {
                if (!(p4 instanceof sw)) {
                    if (!(p4 instanceof pw)) {
                        if (!(p4 instanceof ow)) {
                            if (!(p4 instanceof nw)) {
                                if (!(p4 instanceof qw)) {
                                    wq1.q();
                                    return;
                                } else {
                                    v1_5 = this.getString(com.yunke.lib_common.R$string.prov_state_failed, new Object[] {((qw) p4).a}));
                                }
                            } else {
                                v1_5 = this.getString(com.yunke.lib_common.R$string.prov_state_authenticated, new Object[] {((nw) p4).a}));
                            }
                        } else {
                            v1_5 = this.getString(com.yunke.lib_common.R$string.prov_state_connected, new Object[] {((ow) p4).a}));
                        }
                    } else {
                        v1_5 = this.getString(com.yunke.lib_common.R$string.prov_state_connecting, new Object[] {((pw) p4).a}));
                    }
                } else {
                    v1_5 = this.getString(com.yunke.lib_common.R$string.prov_state_scanning);
                }
            } else {
                v1_5 = this.getString(com.yunke.lib_common.R$string.prov_state_idle);
            }
            v0_2.setText(v1_5);
            if (((p4 instanceof nw)) && (!this.navigated)) {
                this.navigated = 1;
                ee.z(this.getContext(), "/App/ProvisioningDetailActivity", 0, this.getContext());
            }
        }
        return;
    }

    public void onWifiList(java.util.List p1)
    {
        p1.getClass();
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.btnScan;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new mm3(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityProvisioningBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvState;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new mm3(this, 1));
            }
        }
        return;
    }
}

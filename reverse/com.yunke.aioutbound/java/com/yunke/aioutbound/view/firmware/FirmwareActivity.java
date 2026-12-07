package com.yunke.aioutbound.view.firmware;
public final class FirmwareActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private boolean isBluetoothMode;

    public FirmwareActivity()
    {
        return;
    }

    private final void exitApp()
    {
        String v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "exitApp  退出app");
        x6.b = "";
        x6.c = "";
        x6.d = "";
        x6.e = "";
        String v0_2 = this.getSystemService("activity");
        v0_2.getClass();
        ((android.app.ActivityManager) v0_2).killBackgroundProcesses(this.getPackageName());
        android.os.Process.killProcess(android.os.Process.myPid());
        System.exit(0);
        RuntimeException v2_4 = new RuntimeException;
        v2_4("System.exit returned normally, while it was supposed to halt JVM.");
        throw v2_4;
    }

    public static synthetic void l(com.yunke.aioutbound.view.firmware.FirmwareActivity p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.aioutbound.view.firmware.FirmwareActivity.setListener$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.firmware.FirmwareActivity p0)
    {
        return com.yunke.aioutbound.view.firmware.FirmwareActivity.setListener$lambda$1(p0);
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.firmware.FirmwareActivity p0, android.widget.RadioGroup p1, int p2)
    {
        int v1_6 = ((com.yunke.aioutbound.databinding.ActivityFirmwareBinding) p0.viewBinding());
        if (v1_6 != 0) {
            int v1_8 = v1_6.rbBlue;
            if ((v1_8 != 0) && (p2 == v1_8.getId())) {
                p0.isBluetoothMode = 1;
                return;
            }
        }
        int v1_2 = ((com.yunke.aioutbound.databinding.ActivityFirmwareBinding) p0.viewBinding());
        if (v1_2 != 0) {
            int v1_3 = v1_2.rbWifi;
            if ((v1_3 != 0) && (p2 == v1_3.getId())) {
                p0.isBluetoothMode = 0;
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.firmware.FirmwareActivity p3)
    {
        if (!p3.isBluetoothMode) {
            androidx.lifecycle.MutableLiveData v0_6 = p3.getTAG();
            v0_6.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_6, "手动切换工作手机版本");
            com.yunke.lib_common.util.SharedManage.INSTANCE.putInt("key_ai_device_mode", com.yunke.lib_http.account.AccountManage$DeviceModeEnum.PHONE_BRIDGE.getType());
        } else {
            androidx.lifecycle.MutableLiveData v0_1 = p3.getTAG();
            v0_1.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_1, "手动切换蓝牙版本");
            com.yunke.lib_common.util.SharedManage.INSTANCE.putInt("key_ai_device_mode", com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH.getType());
        }
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.firmware.FirmwareViewModel) p3.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.getToastLd();
            if (v0_5 != null) {
                v0_5.postValue(p3.getString(com.yunke.lib_common.R$string.please_restart_phone));
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        boolean v0_0 = this.getToolBarView();
        if (v0_0) {
            int v1_3 = this.getString(com.yunke.lib_common.R$string.ble_audio);
            v1_3.getClass();
            v0_0.setTitleText(v1_3);
        }
        boolean v0_3 = this.getToolBarView();
        if (v0_3) {
            v0_3.setMenuLayoutVisibility(8);
        }
        boolean v0_2 = com.yunke.lib_http.account.AccountManage.INSTANCE.isBluetoothMode();
        this.isBluetoothMode = v0_2;
        if (!v0_2) {
            android.widget.RadioButton v2_2 = ((com.yunke.aioutbound.databinding.ActivityFirmwareBinding) this.viewBinding());
            if (v2_2 != null) {
                android.widget.RadioButton v2_3 = v2_2.rbWifi;
                if (v2_3 != null) {
                    v2_3.setChecked(1);
                }
            }
        } else {
            android.widget.RadioButton v2_5 = ((com.yunke.aioutbound.databinding.ActivityFirmwareBinding) this.viewBinding());
            if (v2_5 != null) {
                android.widget.RadioButton v2_6 = v2_5.rbBlue;
                if (v2_6 != null) {
                    v2_6.setChecked(1);
                    return;
                }
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        com.yunke.lib_common.listener.ViewClick v0_2 = ((com.yunke.aioutbound.databinding.ActivityFirmwareBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.lib_common.listener.ViewClick v0_3 = v0_2.rgSelect;
            if (v0_3 != null) {
                v0_3.setOnCheckedChangeListener(new ph(this, 1));
            }
        }
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityFirmwareBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvStart;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_2, new f(this, 25));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        return;
    }
}

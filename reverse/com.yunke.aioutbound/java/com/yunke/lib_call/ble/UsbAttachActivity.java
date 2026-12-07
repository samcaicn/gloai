package com.yunke.lib_call.ble;
public final class UsbAttachActivity extends te {

    public UsbAttachActivity()
    {
        return;
    }

    public final void onCreate(android.os.Bundle p10)
    {
        super.onCreate(p10);
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isBleOutbotAudioMode()) {
            com.yunke.lib_common.util.LogUtil.i("UsbAttachActivity", "USB插入触发，开始自动连接蓝牙");
            String v0_1 = com.yunke.lib_call.ble.UsbAttachActivity.getName();
            kotlinx.coroutines.CoroutineScope v3_4;
            kotlinx.coroutines.CoroutineScope v3_3 = this.getSystemService("activity");
            if (!(v3_3 instanceof android.app.ActivityManager)) {
                v3_4 = 0;
            } else {
                v3_4 = ((android.app.ActivityManager) v3_3);
            }
            kotlinx.coroutines.CoroutineScope v3_5;
            if (v3_4 == null) {
                v3_5 = 0;
            } else {
                v3_5 = v3_4.getAppTasks();
            }
            boolean v4_3 = ((java.util.Collection) v3_5);
            if (!v4_3) {
                try {
                    String v10_25 = this.getPackageManager().getLaunchIntentForPackage(this.getPackageName());
                } catch (Exception) {
                    v10_25 = 0;
                }
                if (v10_25 == null) {
                    try {
                        com.yunke.lib_common.util.LogUtil.i("UsbAttachActivity", "startActivity: fallback LaunchPageActivity by className");
                        String v10_28 = new android.content.Intent();
                        v10_28.setClassName(this.getPackageName(), "com.yunke.aioutbound.view.LaunchPageActivity");
                        v10_28.addFlags(874512384);
                        this.startActivity(v10_28);
                    } catch (String v0_8) {
                        ec4.n("fallback bringToFront failed: ", v0_8.getMessage(), "UsbAttachActivity");
                    }
                    hu4.a.c(this);
                    if (lt4.c != null) {
                        String v10_5 = lt4.c;
                        if (v10_5 == null) {
                            br2.j("UsbAudioBridge未初始化，请先在Application中调用 UsbAudioBridge.init(context)");
                            return;
                        } else {
                            v10_5.a.k();
                        }
                    }
                    String v10_10 = pq.o.l(this).a.O0;
                    if (v10_10 != null) {
                        v10_10.f();
                    }
                    if (hu4.b) {
                        hu4.b(this);
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("UsbBleAutoConnector", "未初始化，无法触发自动连接");
                    }
                    kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.MainScope(), 0, 0, new kt4(this, 0), 3, 0);
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.i("UsbAttachActivity", "startActivity: launchIntent");
                    v10_25.addFlags(874512384);
                    this.startActivity(v10_25);
                }
            } else {
                if (!v4_3.isEmpty()) {
                    boolean v4_5 = v3_5.size();
                    int v5_2 = new StringBuilder("moveToFront: found ");
                    v5_2.append(v4_5);
                    v5_2.append(" appTasks");
                    com.yunke.lib_common.util.LogUtil.i("UsbAttachActivity", v5_2.toString());
                    String v10_17 = ((Iterable) v3_5).iterator();
                    while (v10_17.hasNext()) {
                        kotlinx.coroutines.CoroutineScope v3_8 = v10_17.next();
                        boolean v4_11;
                        boolean v4_9 = hu1.f(((android.app.ActivityManager$AppTask) v3_8).getTaskInfo());
                        if (!v4_9) {
                            v4_11 = 0;
                        } else {
                            boolean v4_10 = v4_9.getComponent();
                            if (!v4_10) {
                            } else {
                                v4_11 = v4_10.getClassName();
                            }
                        }
                        if ((v4_11) && (!kotlin.jvm.internal.Intrinsics.areEqual(v4_11, v0_1))) {
                        }
                        kotlinx.coroutines.CoroutineScope v3_9 = ((android.app.ActivityManager$AppTask) v3_8);
                        if (v3_9 == null) {
                            com.yunke.lib_common.util.LogUtil.i("UsbAttachActivity", "moveToFront: only trampoline task found, will start launcher instead");
                        } else {
                            com.yunke.lib_common.util.LogUtil.i("UsbAttachActivity", "moveToFront: bring existing task to front");
                            v3_9.moveToFront();
                        }
                    }
                    v3_8 = 0;
                } else {
                }
            }
        } else {
            com.yunke.lib_common.util.LogUtil.i("UsbAttachActivity", "非外呼宝音频模式，忽略USB插入事件");
            this.finish();
            return;
        }
    }
}

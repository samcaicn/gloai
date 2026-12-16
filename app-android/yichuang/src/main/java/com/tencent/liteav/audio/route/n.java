package com.tencent.liteav.audio.route;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class n extends BroadcastReceiver {
    public final Context a;
    public b b = null;
    private final a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a {
        public void onBluetoothConnectionChanged(boolean z) {
        }

        public void onBluetoothSCOConnected(boolean z) {
        }

        public void onWiredHeadsetConnectionChanged(boolean z) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b implements BluetoothProfile.ServiceListener {
        public final BluetoothAdapter a;
        public BluetoothProfile b = null;
        public final Object c = new Object();
        private final Context d;

        public b(Context context) {
            this.d = context;
            BluetoothAdapter c = c();
            this.a = c;
            if (c != null) {
                try {
                    c.getProfileProxy(context, this, 1);
                    return;
                } catch (Throwable th) {
                    Log.w("AudioSystemBroadcastReceiver", "getProfileProxy " + th.getMessage(), new Object[0]);
                    return;
                }
            }
            Log.i("AudioSystemBroadcastReceiver", "bluetooth adapter is null", new Object[0]);
        }

        private static BluetoothAdapter c() {
            try {
                return BluetoothAdapter.getDefaultAdapter();
            } catch (Throwable th) {
                Log.w("AudioSystemBroadcastReceiver", "getDefaultAdapter exception " + th.getMessage(), new Object[0]);
                return null;
            }
        }

        private List<BluetoothDevice> d() {
            try {
                return this.b.getConnectedDevices();
            } catch (Throwable th) {
                Log.w("AudioSystemBroadcastReceiver", "getConnectedDevices exception " + th.getMessage(), new Object[0]);
                return null;
            }
        }

        private boolean e() {
            try {
                return this.a.isEnabled();
            } catch (Throwable th) {
                Log.w("AudioSystemBroadcastReceiver", "isEnabled exception " + th.getMessage(), new Object[0]);
                return false;
            }
        }

        public final boolean a() {
            boolean z = false;
            if (this.a == null || !e()) {
                return false;
            }
            synchronized (this.c) {
                if (this.b == null) {
                    try {
                        Log.i("AudioSystemBroadcastReceiver", "mBluetoothHeadsetProfile is null ,wait for 1000ms", new Object[0]);
                        this.c.wait(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if (this.b == null) {
                        return false;
                    }
                    Log.i("AudioSystemBroadcastReceiver", "mBluetoothHeadsetProfile service is connected now", new Object[0]);
                }
                try {
                    List<BluetoothDevice> d = n.a(this.d) ? d() : null;
                    if (d != null) {
                        if (d.size() > 0) {
                            z = true;
                        }
                    }
                } catch (Exception e2) {
                    Log.e("AudioSystemBroadcastReceiver", "get connected bluetooth devices failed." + e2.getMessage(), new Object[0]);
                }
                return z;
            }
        }

        public final void b() {
            try {
                this.a.closeProfileProxy(1, this.b);
            } catch (Throwable th) {
                Log.w("AudioSystemBroadcastReceiver", "closeProfileProxy exception " + th.getMessage(), new Object[0]);
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            BluetoothProfile bluetoothProfile2;
            if (i != 1) {
                return;
            }
            synchronized (this.c) {
                if (this.a != null && (bluetoothProfile2 = this.b) != null) {
                    Log.i("AudioSystemBroadcastReceiver", "BluetoohHeadset proxy changed from %s to %s", bluetoothProfile2, bluetoothProfile);
                    b();
                    this.b = null;
                }
                this.b = bluetoothProfile;
                this.c.notifyAll();
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public final void onServiceDisconnected(int i) {
            if (i != 1) {
                return;
            }
            synchronized (this.c) {
                if (this.a != null && this.b != null) {
                    b();
                    this.b = null;
                }
            }
        }
    }

    public n(Context context, a aVar) {
        this.a = context;
        this.c = aVar;
    }

    private static int a(Intent intent, String str, int i) {
        try {
            return intent.getIntExtra(str, i);
        } catch (Exception e) {
            LiteavLog.e("AudioSystemBroadcastReceiver", "getIntentIntExtra ".concat(String.valueOf(e)));
            return i;
        }
    }

    private static String a(int i) {
        switch (i) {
            case 10:
                return "STATE_OFF";
            case 11:
                return "STATE_TURNING_ON";
            case 12:
                return "STATE_ON";
            case 13:
                return "STATE_TURNING_OFF";
            default:
                return "unknown";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        char c;
        if (intent != null && context != null) {
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            Log.i("AudioSystemBroadcastReceiver", "receive Action: %s", action);
            action.hashCode();
            switch (action.hashCode()) {
                case -1676458352:
                    if (action.equals("android.intent.action.HEADSET_PLUG")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1530327060:
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1435586571:
                    if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 545516589:
                    if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    int a2 = a(intent, "state", -1);
                    if (a2 == -1) {
                        Log.e("AudioSystemBroadcastReceiver", "unknown headset state, ignore...", new Object[0]);
                        return;
                    } else {
                        this.c.onWiredHeadsetConnectionChanged(a2 != 0);
                        return;
                    }
                case 1:
                    int a3 = a(intent, "android.bluetooth.adapter.extra.STATE", 0);
                    Log.i("AudioSystemBroadcastReceiver", "receive ACTION_STATE_CHANGED, EXTRA_STATE: %s, EXTRA_PREVIOUS_STATE: %s", a(a3), a(a(intent, "android.bluetooth.adapter.extra.PREVIOUS_STATE", 0)));
                    if (a3 == 10) {
                        this.c.onBluetoothConnectionChanged(false);
                        return;
                    }
                    return;
                case 2:
                    int a4 = a(intent, "android.bluetooth.profile.extra.STATE", 10);
                    if (a4 == 12) {
                        Log.i("AudioSystemBroadcastReceiver", "receive bluetooth audio state changed to STATE_AUDIO_CONNECTED", new Object[0]);
                        this.c.onBluetoothSCOConnected(true);
                        return;
                    } else {
                        if (a4 == 10) {
                            Log.i("AudioSystemBroadcastReceiver", "receive bluetooth audio state changed to STATE_AUDIO_DISCONNECTED", new Object[0]);
                            this.c.onBluetoothSCOConnected(false);
                            return;
                        }
                        return;
                    }
                case 3:
                    int a5 = a(intent, "android.bluetooth.profile.extra.STATE", -1);
                    Object[] objArr = new Object[1];
                    objArr[0] = a5 != 0 ? a5 != 1 ? a5 != 2 ? a5 != 3 ? "unknown" : "STATE_DISCONNECTING" : "STATE_CONNECTED" : "STATE_CONNECTING" : "STATE_DISCONNECTED";
                    Log.i("AudioSystemBroadcastReceiver", "receive bluetooth headset connection state changed: %s", objArr);
                    if (a5 == 0) {
                        this.c.onBluetoothConnectionChanged(false);
                        return;
                    } else {
                        if (a5 != 2) {
                            return;
                        }
                        this.c.onBluetoothConnectionChanged(true);
                        return;
                    }
                default:
                    Log.w("AudioSystemBroadcastReceiver", "ignore unknow Action: %s", action);
                    return;
            }
        }
        Log.e("AudioSystemBroadcastReceiver", "onReceive intent or context is null!", new Object[0]);
    }

    public static /* synthetic */ boolean a(Context context) {
        return context == null || LiteavSystemInfo.getSystemOSVersionInt() < 31 || context.checkPermission("android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid()) == 0;
    }
}

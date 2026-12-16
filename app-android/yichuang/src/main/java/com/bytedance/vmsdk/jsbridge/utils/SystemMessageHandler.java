package com.bytedance.vmsdk.jsbridge.utils;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SystemMessageHandler extends Handler {
    private long a;
    private boolean b;
    private Method c;
    private boolean d = false;

    private native void nativeRunWork(long j);

    private SystemMessageHandler(long j) {
        this.a = 0L;
        this.b = false;
        this.a = j;
        this.b = true;
    }

    public static SystemMessageHandler create(long j) {
        return new SystemMessageHandler(j);
    }

    private void scheduleWork() {
        sendMessage(a(1));
    }

    private void stop() {
        this.b = false;
    }

    private void a() {
        if (this.d) {
            return;
        }
        if (Build.VERSION.SDK_INT < 22) {
            try {
                this.c = ZeusTransformUtils.forName("android.os.Message", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("setAsynchronous", Boolean.TYPE);
            } catch (ClassNotFoundException e) {
                Log.e("SystemMessageHandler", "Failed to find android.os.Message class:" + e);
            } catch (NoSuchMethodException e2) {
                Log.e("SystemMessageHandler", "Failed to load Message.setAsynchronous method:" + e2);
            } catch (RuntimeException e3) {
                Log.e("SystemMessageHandler", "Exception while loading Message.setAsynchronous method: " + e3);
            }
        }
        this.d = true;
    }

    private Message a(int i) {
        Message obtain = Message.obtain();
        obtain.what = i;
        if (Build.VERSION.SDK_INT >= 22) {
            obtain.setAsynchronous(true);
        } else {
            a();
            Method method = this.c;
            if (method != null) {
                try {
                    method.invoke(obtain, true);
                } catch (IllegalAccessException unused) {
                    Log.e("SystemMessageHandler", "Illegal access to asynchronous message creation, disabling.");
                    this.c = null;
                } catch (IllegalArgumentException unused2) {
                    Log.e("SystemMessageHandler", "Illegal argument for asynchronous message creation, disabling.");
                    this.c = null;
                } catch (RuntimeException unused3) {
                    Log.e("SystemMessageHandler", "Runtime exception during asynchronous message creation, disabling.");
                    this.c = null;
                } catch (InvocationTargetException unused4) {
                    Log.e("SystemMessageHandler", "Invocation exception during asynchronous message creation, disabling.");
                    this.c = null;
                }
            }
        }
        return obtain;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.b) {
            nativeRunWork(this.a);
        }
    }
}

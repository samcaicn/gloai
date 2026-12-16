package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.ICustomToast;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: SnackbarManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class b {
    private static b a;
    private final Object b = new Object();
    private final Handler c = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.b.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b.this.a((C0138b) ZeusTransformUtils.preCheckCast(message.obj, C0138b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return true;
        }
    });
    private C0138b d;
    private C0138b e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a();

        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b a() {
        if (a == null) {
            a = new b();
        }
        return a;
    }

    private b() {
    }

    public void a(a aVar, int i) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.b) {
            if (f(aVar2)) {
                a(this.d, i);
            } else if (g(aVar2)) {
                a(this.e, i);
            }
        }
    }

    public void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.b) {
            if (f(aVar2)) {
                this.d = null;
                if (this.e != null) {
                    b();
                }
            }
        }
    }

    public void b(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.b) {
            if (f(aVar2)) {
                b(this.d);
            }
        }
    }

    public void c(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.b) {
            if (f(aVar2) && !this.d.c) {
                this.d.c = true;
                this.c.removeCallbacksAndMessages(this.d);
            }
        }
    }

    public void d(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.b) {
            if (f(aVar2) && this.d.c) {
                this.d.c = false;
                b(this.d);
            }
        }
    }

    public boolean e(a aVar) {
        boolean z;
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.b) {
            z = f(aVar2) || g(aVar2);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0138b {
        final WeakReference<a> a;
        int b;
        boolean c;

        boolean a(a aVar) {
            a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return aVar2 != null && this.a.get() == aVar2;
        }
    }

    private void b() {
        C0138b c0138b = this.e;
        if (c0138b != null) {
            this.d = c0138b;
            this.e = null;
            a aVar = (a) ZeusTransformUtils.preCheckCast(c0138b.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar != null) {
                aVar.a();
            } else {
                this.d = null;
            }
        }
    }

    private boolean a(C0138b c0138b, int i) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(c0138b.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            return false;
        }
        this.c.removeCallbacksAndMessages(c0138b);
        aVar.a(i);
        return true;
    }

    private boolean f(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        C0138b c0138b = this.d;
        return c0138b != null && c0138b.a(aVar2);
    }

    private boolean g(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        C0138b c0138b = this.e;
        return c0138b != null && c0138b.a(aVar2);
    }

    private void b(C0138b c0138b) {
        if (c0138b.b == -2) {
            return;
        }
        int i = 2750;
        if (c0138b.b > 0) {
            i = c0138b.b;
        } else if (c0138b.b == -1) {
            i = ICustomToast.LENGTH_WITH_ICON;
        }
        this.c.removeCallbacksAndMessages(c0138b);
        Handler handler = this.c;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0138b), i);
    }

    void a(C0138b c0138b) {
        synchronized (this.b) {
            if (this.d == c0138b || this.e == c0138b) {
                a(c0138b, 2);
            }
        }
    }
}

package com.ss.android.videoshop.d.a;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: VideoScreenStateController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c extends PluginBroadcastReceiver {
    private final Context a;
    private final KeyguardManager b;
    private final PowerManager c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakReference<a> f392d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f393e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f394f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f395g;

    /* compiled from: VideoScreenStateController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a();

        void b();

        void c(boolean z);
    }

    public void b() {
    }

    private boolean d() {
        try {
            if (Build.VERSION.SDK_INT >= 20) {
                PowerManager powerManager = this.c;
                return powerManager == null || powerManager.isInteractive();
            }
            PowerManager powerManager2 = this.c;
            return powerManager2 == null || powerManager2.isScreenOn();
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean e() {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                KeyguardManager keyguardManager = this.b;
                if (keyguardManager != null) {
                    if (keyguardManager.isKeyguardLocked()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return true;
    }

    public void onReceive(Context context, Intent intent) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.f392d.get(), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            c();
            return;
        }
        String action = intent.getAction();
        if ("android.intent.action.SCREEN_OFF".equals(action)) {
            this.f394f = false;
            aVar.b();
            return;
        }
        if ("android.intent.action.SCREEN_ON".equals(action)) {
            aVar.a();
            if (this.f394f || e()) {
                return;
            }
            this.f394f = true;
            aVar.c(true);
            return;
        }
        if (!"android.intent.action.USER_PRESENT".equals(action) || this.f394f) {
            return;
        }
        this.f394f = true;
        aVar.c(false);
    }

    public c(Context context, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.f393e = false;
        this.f394f = false;
        this.f395g = false;
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.c = (PowerManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("power"), PowerManager.class, "com.byted.broadcast.lite");
        this.b = Build.VERSION.SDK_INT >= 16 ? (KeyguardManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("keyguard"), KeyguardManager.class, "com.byted.broadcast.lite") : null;
        this.f392d = new WeakReference<>(aVar2);
        f();
    }

    public void a() {
        boolean d2 = d();
        this.f393e = d2;
        this.f394f = d2 && e();
        f();
    }

    private void f() {
        try {
            if (this.f395g) {
                return;
            }
            this.f395g = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            ZeusTransformUtils.registerReceiver(this.a, this, intentFilter, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            this.f395g = false;
        }
    }

    public void c() {
        b();
    }
}

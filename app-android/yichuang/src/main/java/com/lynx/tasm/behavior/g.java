package com.lynx.tasm.behavior;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.UIBody;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: KeyboardEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private static int c;
    private WeakReference<j> a;
    private ViewTreeObserver.OnGlobalLayoutListener b;
    private float d;
    private boolean e;
    private i f;
    private int g;
    private int h;
    private Rect i;
    private int j;
    private int k;
    private WeakHashMap<Object, ViewTreeObserver.OnGlobalLayoutListener> l;

    public g(j jVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = null;
        this.b = null;
        this.e = false;
        this.j = 0;
        this.k = 0;
        this.l = new WeakHashMap<>();
        LLog.b("Lynx", "KeyboardEvent initialized.");
        this.a = new WeakReference<>(jVar2);
        this.d = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar2.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density;
        this.i = new Rect();
    }

    public void a() {
        j jVar = (j) ZeusTransformUtils.preCheckCast(this.a.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            LLog.b("Lynx", "KeyboardEvent can not start because context has been freed");
            return;
        }
        if (this.e) {
            LLog.b("Lynx", "KeyboardEvent for LynxView " + jVar.hashCode() + "already started");
            return;
        }
        if (!com.lynx.tasm.utils.k.a()) {
            com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.behavior.g.1
                @Override // java.lang.Runnable
                public void run() {
                    g.this.h();
                }
            });
        } else {
            h();
        }
        this.e = true;
    }

    public boolean b() {
        return this.e;
    }

    public i c() {
        j jVar = (j) ZeusTransformUtils.preCheckCast(this.a.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.f == null && jVar != null) {
            this.f = new i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return this.f;
    }

    public void a(Object obj, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = (ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.wrapperContextForParams(onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        j jVar = (j) ZeusTransformUtils.preCheckCast(this.a.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            LLog.b("Lynx", "KeyboardMonitor can not be created because context has been freed");
            return;
        }
        if (this.f == null) {
            this.f = new i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.l.put(obj, onGlobalLayoutListener2);
        a();
    }

    public void b(Object obj, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.wrapperContextForParams(onGlobalLayoutListener, ViewTreeObserver.OnGlobalLayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            try {
                if (this.f != null) {
                    this.l.remove(obj);
                }
            } catch (Exception unused) {
            }
        }
    }

    public ViewTreeObserver.OnGlobalLayoutListener a(Object obj) {
        return (ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this.l.get(obj), ViewTreeObserver.OnGlobalLayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void d() {
        com.lynx.tasm.core.a.a().execute(new Runnable() { // from class: com.lynx.tasm.behavior.g.2
            @Override // java.lang.Runnable
            public void run() {
                float f;
                float f2;
                try {
                    j jVar = (j) ZeusTransformUtils.preCheckCast(g.this.a.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (jVar == null) {
                        return;
                    }
                    View decorView = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDecorView();
                    boolean v = jVar.v();
                    WeakReference weakReference = new WeakReference(jVar.p().a());
                    g.this.f.a().getWindowVisibleDisplayFrame(g.this.i);
                    int i = g.this.i.bottom - g.this.i.top;
                    if (g.this.g == 0) {
                        g.this.g = decorView.getHeight();
                    }
                    if (g.this.h == 0) {
                        g gVar = g.this;
                        gVar.h = gVar.f.a().getHeight();
                    }
                    int i2 = g.this.g;
                    int i3 = g.this.h;
                    double d = i / i2;
                    if (d < 0.4d) {
                        g.this.f.a().requestLayout();
                        return;
                    }
                    int i4 = 0;
                    boolean z = d < 0.8d;
                    UIBody.a aVar = (UIBody.a) ZeusTransformUtils.preCheckCast(weakReference.get(), UIBody.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    int i5 = z ? (int) ((i2 - i) / g.this.d) : 0;
                    if (v && aVar != null) {
                        int[] iArr = new int[2];
                        aVar.getLocationInWindow(iArr);
                        f = (iArr[1] + aVar.getHeight()) - g.this.i.bottom;
                        f2 = g.this.d;
                    } else {
                        if (z) {
                            f = i3 - i;
                            f2 = g.this.d;
                        }
                        LLog.b("Lynx", "KeyboardEvent visible = " + z + ", height = " + i5 + ", compatHeight = " + i4);
                        if (i5 == g.this.j || (v && i4 != g.this.k)) {
                            g.this.a(z, i5, i4);
                            g.this.j = i5;
                            g.this.k = i4;
                        }
                        com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.behavior.g.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                g.this.j();
                            }
                        });
                    }
                    i4 = (int) (f / f2);
                    LLog.b("Lynx", "KeyboardEvent visible = " + z + ", height = " + i5 + ", compatHeight = " + i4);
                    if (i5 == g.this.j) {
                    }
                    g.this.a(z, i5, i4);
                    g.this.j = i5;
                    g.this.k = i4;
                    com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.behavior.g.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            g.this.j();
                        }
                    });
                } catch (Exception e) {
                    LLog.e("Lynx", e.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        j jVar = (j) ZeusTransformUtils.preCheckCast(this.a.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            LLog.b("Lynx", "KeyboardEvent can not start because context has been freed");
            return;
        }
        LLog.b("Lynx", "KeyboardEvent for LynxView " + jVar.hashCode() + "starting");
        if (this.f == null) {
            this.f = new i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(jVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.b = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lynx.tasm.behavior.g.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LLog.b("Lynx", "onGlobalLayout invoked.");
                g.this.d();
            }
        };
        if (Build.VERSION.SDK_INT >= 19 && this.f.a().isAttachedToWindow()) {
            this.f.a().getWindowVisibleDisplayFrame(this.i);
            this.h = this.f.a().getHeight();
            this.f.a(this.b);
            this.f.b();
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lynx.tasm.behavior.g.4
            @Override // java.lang.Runnable
            public void run() {
                g.this.f.a().getWindowVisibleDisplayFrame(g.this.i);
                g gVar = g.this;
                gVar.h = gVar.f.a().getHeight();
                g.this.f.a(g.this.b);
                g.this.f.b();
            }
        });
    }

    public void e() {
        if (this.e) {
            if (!com.lynx.tasm.utils.k.a()) {
                com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.behavior.g.5
                    @Override // java.lang.Runnable
                    public void run() {
                        g.this.i();
                    }
                });
            } else {
                i();
            }
            this.e = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        i iVar;
        j jVar = (j) ZeusTransformUtils.preCheckCast(this.a.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            LLog.b("Lynx", "The LynxView to which KeyboardEvent belongs has stopped");
            return;
        }
        LLog.b("Lynx", "KeyboardEvent for LynxView " + jVar.hashCode() + "stopping");
        try {
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.b;
            if (onGlobalLayoutListener == null || (iVar = this.f) == null) {
                return;
            }
            iVar.b(onGlobalLayoutListener);
            this.f.c();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, int i, int i2) {
        j jVar = (j) ZeusTransformUtils.preCheckCast(this.a.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null || jVar.j() == null) {
            return;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushString(z ? "on" : "off");
        javaOnlyArray.pushInt(i);
        javaOnlyArray.pushInt(i2);
        jVar.a("keyboardstatuschanged", javaOnlyArray);
    }

    public Rect f() {
        return this.i;
    }

    public int g() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Iterator<Map.Entry<Object, ViewTreeObserver.OnGlobalLayoutListener>> it = this.l.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (entry.getKey() != null) {
                ((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(entry.getValue(), ViewTreeObserver.OnGlobalLayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onGlobalLayout();
            }
        }
    }
}

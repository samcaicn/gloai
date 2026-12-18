package com.lynx.devtoolwrapper;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.jsbridge.LynxModuleManager;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.g;
import com.lynx.tasm.behavior.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: LynxDevtool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static final String a = "e";
    private b b;
    private d c;
    private g d;
    private WeakReference<LynxView> e;
    private WeakReference<LynxTemplateRender> f = null;
    private com.lynx.tasm.e g;
    private c h;

    public e(LynxView lynxView, LynxTemplateRender lynxTemplateRender) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        try {
            String str = a;
            LLog.c(str, "Initialize LynxDevtool, lynxDebugEnabled:" + LynxEnv.e().l());
            this.e = new WeakReference<>(lynxView);
            if (LynxEnv.e().l()) {
                LLog.c(str, "devtoolEnabled:" + LynxEnv.e().m() + ", redBoxEnabled:" + LynxEnv.e().n());
                Object newInstance = ZeusTransformUtils.forName("com.lynx.devtool.LynxDevtoolManager", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(LynxView.class).newInstance(lynxView);
                if (ZeusTransformUtils.instanceOf(newInstance, com.lynx.tasm.e_.class)) {
                    this.g = (com.lynx.tasm.e) ZeusTransformUtils.preCheckCast(newInstance, com.lynx.tasm.e_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (LynxEnv.e().m()) {
                    Object newInstance2 = ZeusTransformUtils.forName("com.lynx.devtool.LynxInspectorOwner", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(LynxView.class).newInstance(lynxView);
                    if (ZeusTransformUtils.instanceOf(newInstance2, a.class)) {
                        this.b = (b) ZeusTransformUtils.preCheckCast(newInstance2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                }
                if (LynxEnv.e().n()) {
                    Object newInstance3 = ZeusTransformUtils.forName("com.lynx.devtool.redbox.RedBoxManager", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(Context.class, LynxTemplateRender.class).newInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxTemplateRender.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lynxTemplateRender);
                    if (ZeusTransformUtils.instanceOf(newInstance3, d.class)) {
                        this.c = (d) ZeusTransformUtils.preCheckCast(newInstance3, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        b bVar = this.b;
                        if (bVar != null) {
                            bVar.a(new Runnable() { // from class: com.lynx.devtoolwrapper.e.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    e.this.c.a();
                                }
                            });
                        }
                    }
                }
                if (LynxEnv.e().o() && this.b != null) {
                    Object newInstance4 = ZeusTransformUtils.forName("com.lynx.devtool.monitor.FPSMonitorManager", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(Context.class, a.class).newInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxTemplateRender.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b);
                    if (ZeusTransformUtils.instanceOf(newInstance4, c.class)) {
                        c cVar = (c) ZeusTransformUtils.preCheckCast(newInstance4, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.h = cVar;
                        cVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxTemplateRender.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }
                DisplayMetrics c = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxTemplateRender.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
                a(c.widthPixels, c.heightPixels, c.density);
            }
            if (this.b != null || this.c != null) {
                this.d = new g(lynxTemplateRender);
            }
            b bVar2 = this.b;
            if (bVar2 != null) {
                bVar2.a(this.d);
            }
            d dVar = this.c;
            if (dVar != null) {
                dVar.a(this.d);
            }
        } catch (Exception e) {
            LLog.e(a, "failed to init LynxDevtool: " + e.toString());
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    public void a() {
        com.lynx.tasm.e eVar = this.g;
        if (eVar != null) {
            eVar.d();
            this.g = null;
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.e();
            this.b = null;
        }
        d dVar = this.c;
        if (dVar != null) {
            dVar.b();
            this.c = null;
        }
    }

    public void a(long j) {
        d dVar = this.c;
        if (dVar != null) {
            dVar.a(j);
        }
    }

    public void a(byte[] bArr, TemplateData templateData, String str) {
        g gVar = this.d;
        if (gVar != null) {
            gVar.a(bArr, templateData, str);
        }
        f();
    }

    public void a(String str, String str2, TemplateData templateData, Map<String, Object> map, String str3) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar = this.d;
        if (gVar != null) {
            gVar.a(str, templateData, map2, str3);
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(str2);
        }
        f();
    }

    public void a(MotionEvent motionEvent) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(motionEvent);
        }
    }

    public void b(long j) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(j);
        }
    }

    public void b() {
        c cVar;
        b bVar = this.b;
        if (bVar != null) {
            bVar.a();
        }
        com.lynx.tasm.e eVar = this.g;
        if (eVar != null) {
            eVar.b();
        }
        if (!LynxEnv.e().o() || (cVar = this.h) == null) {
            return;
        }
        cVar.a();
    }

    public void c() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.b();
        }
        com.lynx.tasm.e eVar = this.g;
        if (eVar != null) {
            eVar.c();
        }
        c cVar = this.h;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void a(String str, int i) {
        d dVar = this.c;
        if (dVar != null) {
            dVar.a(str, i);
        }
    }

    public void d() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.c();
        }
        com.lynx.tasm.e eVar = this.g;
        if (eVar != null) {
            eVar.a();
        }
    }

    public void a(LynxModuleManager lynxModuleManager) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(lynxModuleManager);
        }
    }

    public void a(TemplateData templateData) {
        g gVar = this.d;
        if (gVar != null) {
            gVar.update(templateData);
        }
    }

    public a e() {
        return this.b;
    }

    public void a(int i, int i2, float f) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(i, i2, f);
        }
    }

    public void f() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.h();
        }
    }

    public void a(boolean z, String str) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(z, str);
        }
    }

    public void g() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.i();
        }
    }

    public void h() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void i() {
        b bVar = this.b;
        if (bVar != null) {
            bVar.j();
        }
    }
}

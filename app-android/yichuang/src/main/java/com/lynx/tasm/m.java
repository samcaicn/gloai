package com.lynx.tasm;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.jsbridge.LynxModule;
import com.lynx.tasm.base.TraceEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LynxViewBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    static Float j;
    com.lynx.tasm.provider.a a;
    com.lynx.tasm.behavior.c b;
    List<com.lynx.jsbridge.d> c;
    l d;
    boolean e;
    boolean f;
    Float g;
    com.lynx.tasm.component.a h;
    String r;
    boolean s;
    int u;
    int v;
    final Map<String, com.lynx.tasm.provider.g> i = new HashMap();
    boolean k = true;
    boolean l = LynxEnv.e().q();
    boolean m = false;
    boolean n = false;
    boolean o = false;
    boolean p = true;
    boolean q = false;
    r t = r.ALL_ON_UI;
    int w = -1;
    int x = -1;
    float y = 1.0f;

    public m() {
        LynxEnv.e().b();
        this.b = new com.lynx.tasm.behavior.c(LynxEnv.e().f());
        this.a = LynxEnv.e().g();
        this.c = new ArrayList();
        this.g = null;
        Float f = j;
        if (f != null) {
            this.g = f;
        }
    }

    public m a(com.lynx.tasm.provider.a aVar) {
        this.a = aVar;
        return this;
    }

    public m a(List<com.lynx.tasm.behavior.a> list) {
        this.b.a((List<com.lynx.tasm.behavior.a>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return this;
    }

    public m a(int i, int i2) {
        this.v = i2;
        this.u = i;
        return this;
    }

    public m a(r rVar) {
        if (rVar != null) {
            this.t = rVar;
        }
        return this;
    }

    public m a(l lVar) {
        this.d = lVar;
        return this;
    }

    public void a(String str, Class<? extends LynxModule> cls, Object obj) {
        com.lynx.jsbridge.d dVar = new com.lynx.jsbridge.d();
        dVar.a(cls);
        dVar.a(obj);
        dVar.a(str);
        this.c.add(dVar);
    }

    public m a(boolean z) {
        this.m = z;
        return this;
    }

    public m a(com.lynx.tasm.component.a aVar) {
        this.h = (com.lynx.tasm.component.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.tasm.component.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public m a(String str, com.lynx.tasm.provider.g gVar) {
        this.i.put(str, gVar);
        return this;
    }

    public m a(float f) {
        this.y = f;
        return this;
    }

    public LynxView a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TraceEvent.a("CreateLynxView");
        com.lynx.tasm.d_.b b = com.lynx.tasm.d_.a.a().b();
        this.f = b != null && b.b();
        LynxView lynxView = new LynxView(context2, this);
        if (b != null) {
            b.c();
        }
        TraceEvent.b("CreateLynxView");
        return lynxView;
    }
}

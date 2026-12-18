package com.lynx.tasm.behavior;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpStatus;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.LynxGetUIResult;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.core.JSProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LynxContext.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class j extends ContextWrapper implements e {
    private boolean A;
    private boolean B;
    private f a;
    private f b;
    private JavaOnlyMap c;
    private final Map<String, ReadableMap> d;
    private com.lynx.tasm.c e;
    private r f;
    private com.lynx.tasm.g g;
    private WeakReference<JSProxy> h;
    private UIBody i;
    private Map<String, com.lynx.tasm.c_.a> j;
    private WeakReference<m> k;
    private WeakReference<l> l;
    private String m;
    private com.lynx.tasm.n n;
    private WeakReference<Context> o;
    private WeakReference<LynxView> p;
    private WeakReference<o> q;
    private DisplayMetrics r;
    private boolean s;
    private boolean t;
    private boolean u;
    private com.lynx.tasm.provider.b v;
    private List<n> w;
    private boolean x;
    private WeakReference<com.lynx.tasm.behavior.ui.b_.b> y;
    private final com.lynx.tasm.behavior.ui.f z;

    public abstract void a(Exception exc);

    public void a(Exception exc, int i, JSONObject jSONObject) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j(android.content.Context r3, android.util.DisplayMetrics r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            r0 = 0
            r2.c = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2.d = r1
            r2.f = r0
            r2.m = r0
            r2.n = r0
            r2.o = r0
            r2.p = r0
            r0 = 0
            r2.s = r0
            r2.t = r0
            r2.u = r0
            r2.x = r0
            r2.A = r0
            r2.B = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r2.o = r0
            android.util.DisplayMetrics r3 = new android.util.DisplayMetrics
            r3.<init>()
            r2.r = r3
            r3.setTo(r4)
            com.lynx.tasm.behavior.ui.f r3 = new com.lynx.tasm.behavior.ui.f
            r3.<init>()
            r2.z = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.j.<init>(android.content.Context, android.util.DisplayMetrics):void");
    }

    public void a(boolean z) {
        this.s = z;
    }

    public void b(boolean z) {
        this.t = z;
    }

    public void c(boolean z) {
        this.u = z;
    }

    public boolean a() {
        return this.u;
    }

    public boolean b() {
        return this.t;
    }

    public DisplayMetrics c() {
        return this.r;
    }

    public void a(int i, int i2) {
        this.r.widthPixels = i;
        this.r.heightPixels = i2;
    }

    public void a(f fVar) {
        this.a = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void b(f fVar) {
        this.b = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public f d() {
        return this.a;
    }

    public f e() {
        return this.b;
    }

    public void a(com.lynx.tasm.n nVar) {
        this.n = nVar;
    }

    public com.lynx.tasm.n f() {
        return this.n;
    }

    public void a(LynxView lynxView) {
        this.p = new WeakReference<>(lynxView);
    }

    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(this.o.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Deprecated
    public LynxView g() {
        return (LynxView) ZeusTransformUtils.preCheckCast(this.p.get(), LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(String str, String str2, String str3) {
        if (this.n != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("src", str);
                jSONObject.put("error_msg", str3);
                jSONObject.put("type", str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.n.a(new com.lynx.tasm.j(jSONObject.toString(), HttpStatus.SC_MOVED_PERMANENTLY));
        }
    }

    public void a(r rVar) {
        this.f = rVar;
    }

    public r h() {
        return this.f;
    }

    public void i() {
        r rVar = this.f;
        if (rVar != null) {
            rVar.a();
        }
    }

    public void a(LynxBaseUI lynxBaseUI) {
        r rVar = this.f;
        if (rVar != null) {
            rVar.a(lynxBaseUI);
        }
    }

    public void a(com.lynx.tasm.c cVar) {
        this.e = cVar;
    }

    public com.lynx.tasm.c j() {
        return this.e;
    }

    public com.lynx.tasm.g k() {
        return this.g;
    }

    public void a(com.lynx.tasm.g gVar) {
        this.g = gVar;
    }

    public void a(l lVar) {
        this.l = new WeakReference<>(lVar);
    }

    public l l() {
        return (l) ZeusTransformUtils.preCheckCast(this.l.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Long m() {
        JSProxy jSProxy = (JSProxy) ZeusTransformUtils.preCheckCast(this.h.get(), JSProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSProxy != null) {
            return Long.valueOf(jSProxy.a());
        }
        return null;
    }

    public void a(JSProxy jSProxy) {
        this.h = new WeakReference<>(jSProxy);
    }

    public com.lynx.jsbridge.b a(String str) {
        JSProxy jSProxy;
        WeakReference<JSProxy> weakReference = this.h;
        if (weakReference == null || (jSProxy = (JSProxy) ZeusTransformUtils.preCheckCast(weakReference.get(), JSProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        return jSProxy.a(str);
    }

    public void a(String str, JavaOnlyArray javaOnlyArray) {
        com.lynx.jsbridge.b a = a("GlobalEventEmitter");
        if (a == null) {
            return;
        }
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        javaOnlyArray2.pushString(str);
        javaOnlyArray2.pushArray(javaOnlyArray);
        if (a != null) {
            a.a("emit", javaOnlyArray2);
        } else {
            LLog.e("Lynx", "sendGlobalEvent error, can't get GlobalEventEmitter");
        }
    }

    public void a(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.c == null) {
            this.c = new JavaOnlyMap();
        }
        this.c.merge(readableMap2);
    }

    public void b(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap2 == null) {
            return;
        }
        synchronized (this.d) {
            ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                ReadableMap map = readableMap2.getMap(nextKey);
                if (map != null) {
                    this.d.put(nextKey, map);
                }
            }
        }
    }

    public ReadableMap b(String str) {
        JavaOnlyMap javaOnlyMap = this.c;
        if (javaOnlyMap != null && javaOnlyMap.hasKey(str)) {
            return this.c.getMap(str);
        }
        return null;
    }

    public Map c(String str) {
        synchronized (this.d) {
            ReadableMap readableMap = this.d.containsKey(str) ? (ReadableMap) ZeusTransformUtils.preCheckCast(this.d.get(str), ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (readableMap != null) {
                return readableMap.toArrayMap();
            }
            return null;
        }
    }

    public com.lynx.tasm.c_.a d(String str) {
        String a = com.lynx.tasm.utils.e.a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        synchronized (com.lynx.tasm.utils.e.class) {
            if (this.j == null) {
                this.j = new HashMap();
            }
            com.lynx.tasm.c_.a aVar = (com.lynx.tasm.c_.a) ZeusTransformUtils.preCheckCast(this.j.get(a), com.lynx.tasm.c_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar != null) {
                return aVar;
            }
            com.lynx.tasm.c_.a a2 = com.lynx.tasm.utils.e.a(this, a);
            if (a2 != null) {
                this.j.put(a, a2);
            }
            return a2;
        }
    }

    public String n() {
        return this.m;
    }

    public void e(String str) {
        LLog.e("LynxContext", "setTemplateUrl: " + str);
        this.m = str;
    }

    public void a(m mVar) {
        this.k = new WeakReference<>(mVar);
        this.z.a(mVar.i());
    }

    public m o() {
        return (m) ZeusTransformUtils.preCheckCast(this.k.get(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public UIBody p() {
        return this.i;
    }

    public void a(UIBody uIBody) {
        this.i = uIBody;
    }

    public LynxBaseUI a(String str, LynxBaseUI lynxBaseUI) {
        m mVar = (m) ZeusTransformUtils.preCheckCast(this.k.get(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mVar != null) {
            return mVar.b(str, lynxBaseUI);
        }
        return null;
    }

    public LynxBaseUI a(int i) {
        m mVar = (m) ZeusTransformUtils.preCheckCast(this.k.get(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mVar != null) {
            return mVar.b(i);
        }
        return null;
    }

    public LynxBaseUI b(int i) {
        m mVar = (m) ZeusTransformUtils.preCheckCast(this.k.get(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mVar != null) {
            return mVar.c(i);
        }
        return null;
    }

    public void a(int i, ReadableArray readableArray, String str, ReadableMap readableMap, Callback callback) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        m mVar = (m) ZeusTransformUtils.preCheckCast(this.k.get(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mVar != null) {
            mVar.a(i, readableArray2, str, readableMap2, callback2);
        }
    }

    public void a(int i, String str, ReadableMap readableMap, Callback callback) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        m mVar = (m) ZeusTransformUtils.preCheckCast(this.k.get(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (mVar != null) {
            mVar.a(i, str, readableMap2, callback2);
        }
    }

    public LynxGetUIResult a(String str, String str2, boolean z, boolean z2) {
        LynxView lynxView = (LynxView) ZeusTransformUtils.preCheckCast(this.p.get(), LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxView == null) {
            return null;
        }
        return lynxView.getLynxUIFromTasm(str, str2, z, z2);
    }

    public void a(o oVar) {
        this.q = new WeakReference<>(oVar);
    }

    public ShadowNode c(int i) {
        o oVar = (o) ZeusTransformUtils.preCheckCast(this.q.get(), o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (oVar != null) {
            return oVar.a(i);
        }
        return null;
    }

    public com.lynx.devtoolwrapper.a q() {
        if (this.p.get() != null) {
            return ((LynxView) ZeusTransformUtils.preCheckCast(this.p.get(), LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseInspectorOwner();
        }
        return null;
    }

    public void a(com.lynx.tasm.provider.b bVar) {
        this.v = bVar;
    }

    public com.lynx.tasm.provider.b r() {
        return this.v;
    }

    public com.lynx.tasm.h s() {
        if (this.p.get() != null) {
            return ((LynxView) ZeusTransformUtils.preCheckCast(this.p.get(), LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLynxConfigInfo();
        }
        return null;
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxView lynxView = (LynxView) ZeusTransformUtils.preCheckCast(this.p.get(), LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxView != null) {
            lynxView.runOnTasmThread(runnable2);
        }
    }

    public void a(n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (nVar2 == null) {
            return;
        }
        if (this.w == null) {
            this.w = new ArrayList();
        }
        this.w.add(nVar2);
    }

    public List<n> t() {
        return this.w;
    }

    public void a(com.lynx.tasm.behavior.ui.b_.b bVar) {
        this.y = new WeakReference<>(bVar);
    }

    public void d(boolean z) {
        this.x = z;
    }

    public boolean u() {
        return this.x;
    }

    public void e(boolean z) {
        this.A = z;
    }

    public boolean v() {
        return this.A;
    }

    public void f(boolean z) {
        this.B = z;
    }

    public boolean w() {
        return this.B;
    }

    public void x() {
        synchronized (this.d) {
            this.d.clear();
        }
        r rVar = this.f;
        if (rVar != null) {
            rVar.c();
        }
        com.lynx.tasm.behavior.ui.f fVar = this.z;
        if (fVar != null) {
            fVar.a();
        }
    }

    public void y() {
        com.lynx.tasm.behavior.ui.f fVar = this.z;
        if (fVar != null) {
            fVar.a();
        }
    }

    public void b(LynxBaseUI lynxBaseUI) {
        com.lynx.tasm.behavior.ui.f fVar = this.z;
        if (fVar == null) {
            LLog.e("LynxContext", "addUIToExposuredMap failed, since mExposure is null");
        } else {
            fVar.a(lynxBaseUI);
        }
    }

    public void c(LynxBaseUI lynxBaseUI) {
        com.lynx.tasm.behavior.ui.f fVar = this.z;
        if (fVar == null) {
            return;
        }
        fVar.b(lynxBaseUI);
    }
}

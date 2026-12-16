package com.lynx.tasm.navigator;

import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.b.b;
import com.lynx.tasm.n;
import com.lynx.tasm.navigator.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* compiled from: LynxCardManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements e.a {
    private WeakReference<b> a;
    private Stack<d> b;
    private WeakReference<LynxView> c;

    /* renamed from: d, reason: collision with root package name */
    private HashMap<String, Object> f60d;

    /* renamed from: e, reason: collision with root package name */
    private e f61e;

    public void a(ReadableMap readableMap) {
        this.f60d = ((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite")).toHashMap();
    }

    public void a(final String str, Map<String, Object> map) {
        final d dVar = new d(a(str), (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
        a(dVar, new g() { // from class: com.lynx.tasm.navigator.a.1
        });
    }

    public void b(final String str, Map<String, Object> map) {
        final d dVar = new d(a(str), (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
        a(dVar, new g() { // from class: com.lynx.tasm.navigator.a.2
        });
    }

    private String a(String str) {
        HashMap<String, Object> hashMap = this.f60d;
        if (hashMap == null) {
            return str;
        }
        Object obj = hashMap.get(str);
        return ZeusTransformUtils.instanceOf(obj, String.class) ? (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite") : str;
    }

    public void a() {
        if (!this.b.isEmpty()) {
            b((LynxView) ZeusTransformUtils.preCheckCast(this.f61e.remove((d) ZeusTransformUtils.preCheckCast(this.b.pop(), d.class, "com.byted.broadcast.lite")), LynxView.class, "com.byted.broadcast.lite"));
        } else {
            b c = c();
            if (c != null) {
                c.a();
            }
        }
    }

    private void a(d dVar, g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        b c = c();
        if (c != null) {
            c.a(dVar, new g(this, dVar, gVar2) { // from class: com.lynx.tasm.navigator.a.3
                final /* synthetic */ d a;
                final /* synthetic */ g b;
                final /* synthetic */ a c;

                {
                    g gVar3 = (g) ZeusTransformUtils.wrapperContextForParams(gVar2, g.class, "com.byted.broadcast.lite");
                    this.c = this;
                    this.b = gVar3;
                }
            });
        }
    }

    private void b(final LynxView lynxView) {
        if (lynxView == null) {
            return;
        }
        com.lynx.tasm.behavior.b.b.b().a(lynxView, new b.c() { // from class: com.lynx.tasm.navigator.a.4
            public void a() {
                b c = a.this.c();
                if (c != null) {
                    c.a(lynxView);
                }
                lynxView.destroy();
            }
        });
        b();
    }

    private void b() {
        if (!this.b.isEmpty()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.b.peek(), d.class, "com.byted.broadcast.lite");
            final LynxView lynxView = (LynxView) ZeusTransformUtils.preCheckCast(this.f61e.get(dVar), LynxView.class, "com.byted.broadcast.lite");
            if (lynxView != null) {
                if (lynxView.getParent() == null) {
                    b c = c();
                    if (c != null) {
                        c.a(lynxView, dVar.a());
                        lynxView.addLynxViewClient(new n() { // from class: com.lynx.tasm.navigator.a.5
                            public void a() {
                                com.lynx.tasm.behavior.b.b.b().a(lynxView);
                                lynxView.onEnterForeground();
                            }
                        });
                        return;
                    }
                    return;
                }
                com.lynx.tasm.behavior.b.b.b().a(lynxView);
                lynxView.onEnterForeground();
                return;
            }
            return;
        }
        LynxView d2 = d();
        if (d2 != null) {
            com.lynx.tasm.behavior.b.b.b().a(d2);
            d2.onEnterForeground();
        }
    }

    @Override // com.lynx.tasm.navigator.e.a
    public void a(LynxView lynxView) {
        b c = c();
        if (c != null) {
            c.a(lynxView);
        }
        lynxView.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b c() {
        WeakReference<b> weakReference = this.a;
        if (weakReference != null) {
            return (b) ZeusTransformUtils.preCheckCast(weakReference.get(), b.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private LynxView d() {
        WeakReference<LynxView> weakReference = this.c;
        if (weakReference != null) {
            return (LynxView) ZeusTransformUtils.preCheckCast(weakReference.get(), LynxView.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}

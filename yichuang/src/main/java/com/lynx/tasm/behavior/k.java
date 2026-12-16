package com.lynx.tasm.behavior;

import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: LynxIntersectionObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k {
    private int a;
    private WeakReference<l> b;
    private LynxBaseUI c;
    private LynxBaseUI d;
    private LynxBaseUI e;
    private float f;
    private float g;
    private float h;
    private float i;
    private ArrayList<Float> j;
    private float k;
    private boolean l;
    private ArrayList<b> m;
    private boolean n;

    public k(l lVar, int i, int i2, ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        WeakReference<l> weakReference = new WeakReference<>(lVar);
        this.b = weakReference;
        this.a = i;
        if (i2 != -1) {
            this.d = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((l) ZeusTransformUtils.preCheckCast(weakReference.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(i2);
        } else {
            this.d = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((l) ZeusTransformUtils.preCheckCast(weakReference.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p();
        }
        this.j = new ArrayList<>();
        ReadableArray array = readableMap2.getArray("thresholds");
        if (array != null) {
            for (int i3 = 0; i3 < array.size(); i3++) {
                this.j.add(Float.valueOf((float) array.getDouble(i3)));
            }
        } else {
            this.j.add(Float.valueOf(0.0f));
        }
        this.k = (float) readableMap2.getDouble("initialRatio", 0.0d);
        this.l = readableMap2.getBoolean("observeAll", false);
        this.m = new ArrayList<>();
        this.n = false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public k(com.lynx.tasm.behavior.l r8, com.lynx.react.bridge.ReadableMap r9, com.lynx.tasm.behavior.ui.LynxBaseUI r10) {
        /*
            r7 = this;
            java.lang.Class<com.lynx.react.bridge.ReadableMap> r0 = com.lynx.react.bridge.ReadableMap.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            com.lynx.react.bridge.ReadableMap r9 = (com.lynx.react.bridge.ReadableMap) r9
            r0 = -1
            r7.<init>(r8, r0, r0, r9)
            r7.c = r10
            java.lang.String r8 = "relativeToIdSelector"
            r0 = 0
            java.lang.String r8 = r9.getString(r8, r0)
            java.lang.String r2 = "marginLeft"
            r3 = 0
            double r5 = r9.getDouble(r2, r3)
            float r2 = (float) r5
            r7.f = r2
            java.lang.String r2 = "marginRight"
            double r5 = r9.getDouble(r2, r3)
            float r2 = (float) r5
            r7.g = r2
            java.lang.String r2 = "marginTop"
            double r5 = r9.getDouble(r2, r3)
            float r2 = (float) r5
            r7.h = r2
            java.lang.String r2 = "marginBottom"
            double r2 = r9.getDouble(r2, r3)
            float r9 = (float) r2
            r7.i = r9
            r9 = 1
            if (r8 == 0) goto L76
            java.lang.String r2 = "#"
            boolean r2 = r8.startsWith(r2)
            if (r2 == 0) goto L76
            java.lang.ref.WeakReference<com.lynx.tasm.behavior.l> r2 = r7.b
            java.lang.Object r2 = r2.get()
            java.lang.Class<com.lynx.tasm.behavior.l> r3 = com.lynx.tasm.behavior.l.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            com.lynx.tasm.behavior.l r2 = (com.lynx.tasm.behavior.l) r2
            com.lynx.tasm.behavior.j r2 = r2.getContext()
            android.content.Context r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r2, r1)
            java.lang.Class<com.lynx.tasm.behavior.j> r3 = com.lynx.tasm.behavior.j.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            com.lynx.tasm.behavior.j r1 = (com.lynx.tasm.behavior.j) r1
            com.lynx.tasm.behavior.m r1 = r1.o()
            java.lang.String r8 = r8.substring(r9)
            com.lynx.tasm.behavior.ui.LynxBaseUI r2 = r7.c
            com.lynx.tasm.behavior.ui.LynxBaseUI r8 = r1.a(r8, r2)
            r7.e = r8
        L76:
            r7.n = r9
            com.lynx.tasm.behavior.k$b r8 = new com.lynx.tasm.behavior.k$b
            r8.<init>()
            r8.a = r10
            java.util.ArrayList<com.lynx.tasm.behavior.k$b> r10 = r7.m
            r10.add(r8)
            android.graphics.Rect r10 = r7.e()
            r7.a(r8, r10, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.k.<init>(com.lynx.tasm.behavior.l, com.lynx.react.bridge.ReadableMap, com.lynx.tasm.behavior.ui.LynxBaseUI):void");
    }

    public LynxBaseUI a() {
        return this.c;
    }

    public int b() {
        return this.a;
    }

    public void a(String str, ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str.startsWith("#")) {
            this.e = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((l) ZeusTransformUtils.preCheckCast(this.b.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str.substring(1), this.d);
            b(readableMap2);
        }
    }

    public void a(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = null;
        b(readableMap2);
    }

    public void a(String str, int i) {
        LynxBaseUI a2;
        if (str.startsWith("#") && (a2 = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((l) ZeusTransformUtils.preCheckCast(this.b.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str.substring(1), this.d)) != null) {
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                if (((b) ZeusTransformUtils.preCheckCast(this.m.get(i2), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a == a2) {
                    return;
                }
            }
            b bVar = new b();
            bVar.a = a2;
            bVar.b = i;
            this.m.add(bVar);
            a(bVar, e(), true);
        }
    }

    public void c() {
        this.m.clear();
        ((l) ZeusTransformUtils.preCheckCast(this.b.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.a);
    }

    private void b(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (float) readableMap2.getDouble("left", 0.0d);
        this.g = (float) readableMap2.getDouble("right", 0.0d);
        this.h = (float) readableMap2.getDouble("top", 0.0d);
        this.i = (float) readableMap2.getDouble("bottom", 0.0d);
    }

    public void d() {
        if (this.m.size() == 0) {
            return;
        }
        Rect e = e();
        Iterator<b> it = this.m.iterator();
        while (it.hasNext()) {
            a((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), e, false);
        }
    }

    private void a(b bVar, Rect rect, boolean z) {
        boolean a2;
        l lVar = (l) ZeusTransformUtils.preCheckCast(this.b.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b == null) {
            return;
        }
        Rect boundingClientRect = bVar.a.getBoundingClientRect();
        Rect a3 = a(bVar.a, boundingClientRect, rect);
        a aVar = new a();
        aVar.b = boundingClientRect;
        aVar.a = rect;
        aVar.c = a3;
        aVar.e = 0.0d;
        aVar.f = (bVar.a == null || bVar.a.getIdSelector() == null) ? "" : bVar.a.getIdSelector();
        aVar.update();
        a aVar2 = bVar.c;
        bVar.c = aVar;
        int i = bVar.b;
        if (z) {
            a2 = this.k < aVar.d;
        } else {
            a2 = a(aVar2, aVar);
        }
        if (a2) {
            if (this.n) {
                lVar.a(this.c.getSign(), aVar.a());
            } else {
                lVar.a(this.a, i, aVar.a());
            }
        }
    }

    private boolean a(a aVar, a aVar2) {
        float f = (aVar == null || aVar.c == null) ? -1.0f : aVar.d;
        float f2 = aVar2.c != null ? aVar2.d : -1.0f;
        if (f == f2) {
            return false;
        }
        Iterator<Float> it = this.j.iterator();
        while (it.hasNext()) {
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(it.next(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            if (floatValue != f && floatValue != f2) {
                if ((floatValue < f) != (floatValue < f2)) {
                }
            }
            return true;
        }
        return false;
    }

    private Rect a(LynxBaseUI lynxBaseUI, Rect rect, Rect rect2) {
        Rect boundingClientRect;
        if (!lynxBaseUI.getVisibility()) {
            return null;
        }
        boolean z = false;
        for (LynxBaseUI lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI.getParent(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME); !z && lynxBaseUI2 != null; lynxBaseUI2 = (LynxBaseUI) ZeusTransformUtils.preCheckCast(lynxBaseUI2.getParent(), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            if (!lynxBaseUI2.getVisibility()) {
                return null;
            }
            if (lynxBaseUI2 == this.e) {
                z = true;
                boundingClientRect = rect2;
            } else {
                boundingClientRect = lynxBaseUI2.getOverflow() == 0 ? lynxBaseUI2.getBoundingClientRect() : null;
            }
            if (boundingClientRect != null) {
                rect = boundingClientRect.intersects(rect.left, rect.top, rect.right, rect.bottom) ? new Rect(Math.max(boundingClientRect.left, rect.left), Math.max(boundingClientRect.top, rect.top), Math.min(boundingClientRect.right, rect.right), Math.min(boundingClientRect.bottom, rect.bottom)) : null;
            }
            if (rect == null) {
                break;
            }
        }
        return rect;
    }

    private Rect e() {
        Rect boundingClientRect;
        LynxBaseUI lynxBaseUI = this.e;
        if (lynxBaseUI != null) {
            boundingClientRect = lynxBaseUI.getBoundingClientRect();
        } else {
            boundingClientRect = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((l) ZeusTransformUtils.preCheckCast(this.b.get(), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().getBoundingClientRect();
        }
        boundingClientRect.left = (int) (boundingClientRect.left - this.f);
        boundingClientRect.right = (int) (boundingClientRect.right + this.g);
        boundingClientRect.top = (int) (boundingClientRect.top - this.h);
        boundingClientRect.bottom = (int) (boundingClientRect.bottom + this.i);
        return boundingClientRect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxIntersectionObserver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public LynxBaseUI a;
        public int b;
        public a c;

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxIntersectionObserver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public Rect a;
        public Rect b;
        public Rect c;
        public float d;
        public double e;
        public String f;

        private a() {
        }

        public void update() {
            if (this.c == null) {
                this.d = 0.0f;
                return;
            }
            float width = this.b.width() * this.b.height();
            float width2 = this.c.width() * this.c.height();
            if (width > 0.0f) {
                this.d = width2 / width;
            } else {
                this.d = 0.0f;
            }
        }

        public JavaOnlyMap a() {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.putMap("relativeRect", a(this.a));
            javaOnlyMap.putMap("boundingClientRect", a(this.b));
            javaOnlyMap.putMap("intersectionRect", a(this.c));
            javaOnlyMap.putDouble("intersectionRatio", this.d);
            javaOnlyMap.putDouble("time", this.e);
            javaOnlyMap.putString("observerId", this.f);
            return javaOnlyMap;
        }

        private JavaOnlyMap a(Rect rect) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            if (rect != null) {
                javaOnlyMap.putDouble("left", Math.round(rect.left));
                javaOnlyMap.putDouble("right", Math.round(rect.right));
                javaOnlyMap.putDouble("top", Math.round(rect.top));
                javaOnlyMap.putDouble("bottom", Math.round(rect.bottom));
            } else {
                javaOnlyMap.putDouble("left", 0.0d);
                javaOnlyMap.putDouble("right", 0.0d);
                javaOnlyMap.putDouble("top", 0.0d);
                javaOnlyMap.putDouble("bottom", 0.0d);
            }
            return javaOnlyMap;
        }
    }
}

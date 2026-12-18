package com.lynx.tasm.behavior.c_.a_;

import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.c_.c;
import com.lynx.tasm.behavior.c_.d;
import com.lynx.tasm.behavior.c_.e;
import com.lynx.tasm.behavior.c_.g;
import com.lynx.tasm.behavior.c_.i;
import com.lynx.tasm.behavior.c_.j;
import com.lynx.tasm.behavior.c_.k;
import com.lynx.tasm.behavior.c_.l;
import com.lynx.tasm.behavior.c_.n;
import com.lynx.tasm.behavior.c_.o;
import com.lynx.tasm.behavior.c_.p;
import com.lynx.tasm.behavior.c_.q;
import com.lynx.tasm.behavior.c_.r;
import com.lynx.tasm.behavior.c_.s;
import com.lynx.tasm.behavior.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;

/* compiled from: UIOperationQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static final Set<String> b = new HashSet(Arrays.asList("x-overlay", "x-input", "input", "page"));
    protected final m a;
    private boolean c;
    private final boolean d;
    private final List<com.lynx.tasm.behavior.c_.m> e = new ArrayList();

    public void d() {
    }

    public a(m mVar, boolean z) {
        this.a = mVar;
        this.d = z;
    }

    public void a() {
        this.c = true;
    }

    public boolean b() {
        return this.c;
    }

    public final void a(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float[] fArr, float[] fArr2, float f17) {
        int i2;
        int i3;
        int i4;
        int i5;
        Rect rect;
        int i6 = (int) f;
        int i7 = (int) f2;
        int i8 = (int) f3;
        int i9 = (int) f4;
        int i10 = (int) f5;
        int i11 = (int) f6;
        int i12 = (int) f7;
        int i13 = (int) f8;
        int i14 = (int) f9;
        int i15 = (int) f10;
        int i16 = (int) f11;
        int i17 = (int) f12;
        int i18 = (int) f13;
        int i19 = (int) f14;
        int i20 = (int) f15;
        int i21 = (int) f16;
        if (fArr != null) {
            i2 = i19;
            i5 = i18;
            i4 = i17;
            i3 = i16;
            rect = new Rect((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        } else {
            i2 = i19;
            i3 = i16;
            i4 = i17;
            i5 = i18;
            rect = null;
        }
        a(new p(i, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i3, i4, i5, i2, i20, i21, rect, fArr2, f17));
    }

    public final void a(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, Rect rect, float[] fArr, float f17) {
        a(new p(i, (int) f, (int) f2, (int) f3, (int) f4, (int) f5, (int) f6, (int) f7, (int) f8, (int) f9, (int) f10, (int) f11, (int) f12, (int) f13, (int) f14, (int) f15, (int) f16, rect, fArr, f17));
    }

    public final void a(int i, boolean z, ReadableMap readableMap) {
        a(new q(i, z, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    public final void a(int i, String str, com.lynx.tasm.behavior.q qVar, Map<String, com.lynx.tasm.b_.a> map, boolean z) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TraceEvent.a("UIOperationQueue.createNode.enqueueCreateView");
        b(i, str, qVar, map2, z);
        TraceEvent.b("UIOperationQueue.createNode.enqueueCreateView");
    }

    public final void a(int i, int i2, int i3) {
        a(new e(i, i2, i3));
    }

    public final void a(int i, int i2) {
        a(new i(i, i2));
    }

    public final void b(int i, int i2) {
        a(new com.lynx.tasm.behavior.c_.b(i, i2));
    }

    public final void a(int i, boolean z) {
        a(new o(i, z));
    }

    public final void a(ReadableMap readableMap) {
        a(new k((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    public final void a(long j) {
        a(new d(j));
    }

    public final void a(long j, boolean z, boolean z2, String str) {
        a(new c(j, z, z2, str));
    }

    public void a(int i) {
        a(new s(i));
    }

    public final void a(int i, Object obj) {
        a(new r(i, obj));
    }

    public final void b(int i) {
        a(new g(i));
    }

    public void a(String str, long j, String str2) {
        a(new l(str, j, str2));
    }

    public void a(String str, String str2) {
        a(new j(str, str2));
    }

    public void c() {
        com.lynx.tasm.utils.k.b();
        if (b()) {
            return;
        }
        TraceEvent.a(1L, "UIOperationQueue.flush");
        ArrayList arrayList = new ArrayList(this.e);
        this.e.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.lynx.tasm.behavior.c_.m) ZeusTransformUtils.preCheckCast(it.next(), com.lynx.tasm.behavior.c_.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(this.a);
        }
        TraceEvent.b(1L, "UIOperationQueue.flush");
    }

    public void a(com.lynx.tasm.behavior.c_.m mVar) {
        com.lynx.tasm.utils.k.b();
        this.e.add(mVar);
    }

    private void b(int i, String str, com.lynx.tasm.behavior.q qVar, Map<String, com.lynx.tasm.b_.a> map, boolean z) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((!this.d && !this.a.l()) || b.contains(str)) {
            a(new com.lynx.tasm.behavior.c_.a(i, str, qVar, map2, z));
        } else {
            a(new n(this, i, 14, this.a.b(i, str, qVar, map2, z), str, i, qVar, map2, z) { // from class: com.lynx.tasm.behavior.c_.a_.a.1
                final /* synthetic */ Future a;
                final /* synthetic */ String b;
                final /* synthetic */ int c;
                final /* synthetic */ com.lynx.tasm.behavior.q d;
                final /* synthetic */ Map e;
                final /* synthetic */ boolean f;
                final /* synthetic */ a g;

                {
                    Future future = (Future) ZeusTransformUtils.wrapperContextForParams(r6, Future.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.g = this;
                    this.a = future;
                    this.b = str;
                    this.c = i;
                    this.d = qVar;
                    this.e = map3;
                    this.f = z;
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x0062  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0066  */
                @Override // com.lynx.tasm.behavior.c_.m
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void a(com.lynx.tasm.behavior.m r7) {
                    /*
                        r6 = this;
                        java.lang.String r7 = "com.byted.broadcast.lite"
                        java.util.concurrent.Future r0 = r6.a
                        boolean r0 = r0.isDone()
                        if (r0 != 0) goto L11
                        java.util.concurrent.Future r7 = r6.a
                        r0 = 1
                        r7.cancel(r0)
                        goto L5f
                    L11:
                        java.util.concurrent.Future r0 = r6.a     // Catch: java.util.concurrent.ExecutionException -> L20 java.lang.InterruptedException -> L22
                        java.lang.Object r0 = r0.get()     // Catch: java.util.concurrent.ExecutionException -> L20 java.lang.InterruptedException -> L22
                        java.lang.Class<java.lang.Runnable> r1 = java.lang.Runnable.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r7)     // Catch: java.util.concurrent.ExecutionException -> L20 java.lang.InterruptedException -> L22
                        java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.util.concurrent.ExecutionException -> L20 java.lang.InterruptedException -> L22
                        goto L60
                    L20:
                        r0 = move-exception
                        goto L23
                    L22:
                        r0 = move-exception
                    L23:
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        r1.<init>()
                        java.lang.String r2 = "createViewAsync failed, tagName:"
                        r1.append(r2)
                        java.lang.String r2 = r6.b
                        r1.append(r2)
                        java.lang.String r2 = ", error:"
                        r1.append(r2)
                        r1.append(r0)
                        java.lang.String r0 = r1.toString()
                        java.lang.String r1 = "lynx_UIOperationQueue"
                        com.lynx.tasm.base.LLog.e(r1, r0)
                        com.lynx.tasm.behavior.c_.a_.a r1 = r6.g
                        com.lynx.tasm.behavior.m r1 = r1.a
                        com.lynx.tasm.behavior.j r1 = r1.getContext()
                        android.content.Context r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r1, r7)
                        java.lang.Class<com.lynx.tasm.behavior.j> r2 = com.lynx.tasm.behavior.j.class
                        java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r7)
                        com.lynx.tasm.behavior.j r7 = (com.lynx.tasm.behavior.j) r7
                        java.lang.Exception r1 = new java.lang.Exception
                        r1.<init>(r0)
                        r7.a(r1)
                    L5f:
                        r0 = 0
                    L60:
                        if (r0 == 0) goto L66
                        r0.run()
                        goto L77
                    L66:
                        com.lynx.tasm.behavior.c_.a_.a r7 = r6.g
                        com.lynx.tasm.behavior.m r0 = r7.a
                        int r1 = r6.c
                        java.lang.String r2 = r6.b
                        com.lynx.tasm.behavior.q r3 = r6.d
                        java.util.Map r4 = r6.e
                        boolean r5 = r6.f
                        r0.a(r1, r2, r3, r4, r5)
                    L77:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.c_.a_.a.AnonymousClass1.a(com.lynx.tasm.behavior.m):void");
                }
            });
        }
    }
}

package com.lynx.tasm.behavior;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.c_;
import com.lynx.tasm.core.JSProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: LynxIntersectionObserverManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l implements c.b {
    private final ArrayList<k> a = new ArrayList<>();
    private final WeakReference<j> b;
    private final WeakReference<JSProxy> c;

    public l(j jVar, JSProxy jSProxy) {
        this.b = new WeakReference<>((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = new WeakReference<>(jSProxy);
    }

    public j getContext() {
        return (j) ZeusTransformUtils.preCheckCast(this.b.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(int i, JavaOnlyMap javaOnlyMap) {
        ((j) ZeusTransformUtils.preCheckCast(this.b.get(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().b(new com.lynx.tasm.b_.b(i, "intersection", javaOnlyMap));
    }

    public void a(int i, int i2, JavaOnlyMap javaOnlyMap) {
        JSProxy jSProxy = (JSProxy) ZeusTransformUtils.preCheckCast(this.c.get(), JSProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSProxy != null) {
            jSProxy.a(i, i2, javaOnlyMap);
        }
    }

    public void a(k kVar) {
        if (this.a.contains(kVar)) {
            return;
        }
        this.a.add(kVar);
    }

    public void a(int i) {
        Iterator<k> it = this.a.iterator();
        while (it.hasNext()) {
            k kVar = (k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kVar.b() == i) {
                this.a.remove(kVar);
                return;
            }
        }
    }

    public void a(LynxBaseUI lynxBaseUI) {
        Iterator<k> it = this.a.iterator();
        while (it.hasNext()) {
            k kVar = (k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kVar.a() == lynxBaseUI) {
                this.a.remove(kVar);
                return;
            }
        }
    }

    public k b(int i) {
        Iterator<k> it = this.a.iterator();
        while (it.hasNext()) {
            k kVar = (k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kVar.b() == i) {
                return kVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        if ("scrolltolower".equals(r4) == false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[RETURN] */
    @Override // com.lynx.tasm.c_.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.lynx.tasm.c_.EnumC0165c r4, com.lynx.tasm.b_.d r5) {
        /*
            r3 = this;
            java.util.ArrayList<com.lynx.tasm.behavior.k> r0 = r3.a
            int r0 = r0.size()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 0
            com.lynx.tasm.c$c r1 = com.lynx.tasm.c_.EnumC0165c.kLynxEventTypeLayoutEvent
            r2 = 1
            if (r4 != r1) goto L11
        Lf:
            r0 = 1
            goto L32
        L11:
            com.lynx.tasm.c$c r1 = com.lynx.tasm.c_.EnumC0165c.kLynxEventTypeCustomEvent
            if (r4 != r1) goto L32
            java.lang.String r4 = r5.d()
            java.lang.String r5 = "scroll"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lf
            java.lang.String r5 = "scrolltoupper"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Lf
            java.lang.String r5 = "scrolltolower"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L32
            goto Lf
        L32:
            if (r0 != 0) goto L35
            return
        L35:
            r3.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.l.a(com.lynx.tasm.c$c, com.lynx.tasm.b_.d):void");
    }

    public void a() {
        Iterator<k> it = this.a.iterator();
        while (it.hasNext()) {
            ((k) ZeusTransformUtils.preCheckCast(it.next(), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
        }
    }
}

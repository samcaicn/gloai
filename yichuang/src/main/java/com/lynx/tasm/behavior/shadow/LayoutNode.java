package com.lynx.tasm.behavior.shadow;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LayoutNode {
    private long a;
    private h e;
    private o g;
    private boolean b = false;
    private boolean c = false;
    private boolean d = true;
    private e f = null;

    private native int nativeGetFlexDirection(long j);

    private native float nativeGetHeight(long j);

    private native int[] nativeGetMargin(long j);

    private native int[] nativeGetPadding(long j);

    private native float nativeGetWidth(long j);

    private native boolean nativeIsDirty(long j);

    private native void nativeMarkDirty(long j);

    private native void nativeSetMeasureFunc(long j);

    public void f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public native void nativeAlignNativeNode(long j, float f, float f2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public native long nativeMeasureNativeNode(long j, float f, int i, float f2, int i2, boolean z);

    public void a(long j) {
        e eVar;
        h hVar;
        this.a = j;
        this.g = new o(this);
        if (!this.b && (hVar = this.e) != null) {
            a(hVar);
        } else {
            if (this.c || (eVar = this.f) == null) {
                return;
            }
            a(eVar);
        }
    }

    public void e() {
        this.a = 0L;
    }

    public void a(int i, int i2, int i3, int i4) {
        this.d = false;
    }

    public void a(h hVar) {
        this.e = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long j = this.a;
        if (j != 0) {
            this.b = true;
            nativeSetMeasureFunc(j);
        }
    }

    public void a(e eVar) {
        this.f = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long j = this.a;
        if (j != 0) {
            this.c = true;
            nativeSetMeasureFunc(j);
        }
    }

    public void g() {
        if (this.d) {
            return;
        }
        this.d = true;
        nativeMarkDirty(this.a);
    }

    public o h() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long i() {
        return this.a;
    }

    private void a() {
        LLog.e("LayoutNode", "A destroyed layout node is visited!!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        long j = this.a;
        if (j != 0) {
            return nativeGetWidth(j);
        }
        a();
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float k() {
        long j = this.a;
        if (j != 0) {
            return nativeGetHeight(j);
        }
        a();
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] l() {
        long j = this.a;
        if (j != 0) {
            return nativeGetMargin(j);
        }
        a();
        return new int[4];
    }

    private long measure(float f, int i, float f2, int i2, boolean z) {
        h hVar = this.e;
        if (hVar != null) {
            return hVar.a(this, f, i.a(i), f2, i.a(i2));
        }
        if (this.f != null) {
            g gVar = new g(z);
            k kVar = new k();
            kVar.a(f, i.a(i), f2, i.a(i2));
            l a = this.f.a(kVar, gVar);
            return j.a(a.a(), a.b());
        }
        return j.a(0, 0);
    }

    private void align() {
        if (this.f != null) {
            this.f.a(new b(), new a());
        }
    }
}

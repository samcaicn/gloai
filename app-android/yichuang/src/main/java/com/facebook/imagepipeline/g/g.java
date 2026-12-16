package com.facebook.imagepipeline.g;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImmutableQualityInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g implements i {
    public static final i a = a(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, true, true);
    int b;
    boolean c;
    boolean d;

    private g(int i, boolean z, boolean z2) {
        this.b = i;
        this.c = z;
        this.d = z2;
    }

    @Override // com.facebook.imagepipeline.g.i
    public int a() {
        return this.b;
    }

    @Override // com.facebook.imagepipeline.g.i
    public boolean b() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.g.i
    public boolean c() {
        return this.d;
    }

    public int hashCode() {
        return (this.b ^ (this.c ? 4194304 : 0)) ^ (this.d ? 8388608 : 0);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, g.class)) {
            return false;
        }
        g gVar = (g) ZeusTransformUtils.preCheckCast(obj, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.b == gVar.b && this.c == gVar.c && this.d == gVar.d;
    }

    public static i a(int i, boolean z, boolean z2) {
        return new g(i, z, z2);
    }
}

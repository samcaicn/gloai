package com.facebook.imagepipeline.common;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* compiled from: ResizeOptions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public final int a;
    public final int b;
    public final float c;
    public final float d;

    public d(int i, int i2) {
        this(i, i2, 2048.0f);
    }

    public d(int i, int i2, float f) {
        this(i, i2, f, 0.6666667f);
    }

    public d(int i, int i2, float f, float f2) {
        h.a(i > 0);
        h.a(i2 > 0);
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
    }

    public int hashCode() {
        return com.facebook.common.j.b.a(this.a, this.b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, d.class)) {
            return false;
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(obj, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.a == dVar.a && this.b == dVar.b;
    }

    public String toString() {
        return String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "%dx%d", Integer.valueOf(this.a), Integer.valueOf(this.b));
    }
}

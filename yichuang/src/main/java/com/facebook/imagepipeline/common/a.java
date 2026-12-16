package com.facebook.imagepipeline.common;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import javax.annotation.Nullable;

/* compiled from: BytesRange.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public final int a;
    public final int b;

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public boolean a(@Nullable a aVar) {
        return aVar != null && this.a <= aVar.a && this.b >= aVar.b;
    }

    public String toString() {
        return String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "%s-%s", c(this.a), c(this.b));
    }

    private static String c(int i) {
        return i == Integer.MAX_VALUE ? "" : Integer.toString(i);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, a.class)) {
            return false;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.a == aVar.a && this.b == aVar.b;
    }

    public int hashCode() {
        return com.facebook.common.j.b.a(this.a, this.b);
    }

    public static a a(int i) {
        h.a(i >= 0);
        return new a(i, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
    }

    public static a b(int i) {
        h.a(i > 0);
        return new a(0, i);
    }
}

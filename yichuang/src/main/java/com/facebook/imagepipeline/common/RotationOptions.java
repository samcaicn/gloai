package com.facebook.imagepipeline.common;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RotationOptions {
    private static final RotationOptions c = new RotationOptions(-1, false);
    private static final RotationOptions d = new RotationOptions(-2, false);
    private static final RotationOptions e = new RotationOptions(-1, true);
    private final int a;
    private final boolean b;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface RotationAngle {
    }

    public static RotationOptions a() {
        return c;
    }

    public static RotationOptions b() {
        return d;
    }

    public static RotationOptions c() {
        return e;
    }

    private RotationOptions(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public boolean d() {
        return this.a == -1;
    }

    public boolean e() {
        return this.a != -2;
    }

    public int f() {
        if (d()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return this.a;
    }

    public boolean g() {
        return this.b;
    }

    public int hashCode() {
        return com.facebook.common.j.b.a(Integer.valueOf(this.a), Boolean.valueOf(this.b));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, RotationOptions.class)) {
            return false;
        }
        RotationOptions rotationOptions = (RotationOptions) ZeusTransformUtils.preCheckCast(obj, RotationOptions.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.a == rotationOptions.a && this.b == rotationOptions.b;
    }

    public String toString() {
        return String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "%d defer:%b", Integer.valueOf(this.a), Boolean.valueOf(this.b));
    }
}

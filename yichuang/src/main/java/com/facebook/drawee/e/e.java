package com.facebook.drawee.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import javax.annotation.Nullable;

/* compiled from: RoundingParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private a a = a.BITMAP_ONLY;
    private boolean b = false;
    private float[] c = null;
    private int d = 0;
    private float e = 0.0f;
    private int f = 0;
    private float g = 0.0f;
    private boolean h = false;

    /* compiled from: RoundingParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        OVERLAY_COLOR,
        BITMAP_ONLY;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public e a(boolean z) {
        this.b = z;
        return this;
    }

    public boolean a() {
        return this.b;
    }

    public e a(float f) {
        Arrays.fill(i(), f);
        return this;
    }

    public e a(float f, float f2, float f3, float f4) {
        float[] i = i();
        i[1] = f;
        i[0] = f;
        i[3] = f2;
        i[2] = f2;
        i[5] = f3;
        i[4] = f3;
        i[7] = f4;
        i[6] = f4;
        return this;
    }

    public e a(float[] fArr) {
        h.a(fArr);
        h.a(fArr.length == 8, "radii should have exactly 8 values");
        System.arraycopy(fArr, 0, i(), 0, 8);
        return this;
    }

    public float[] b() {
        return this.c;
    }

    public e a(a aVar) {
        this.a = aVar;
        return this;
    }

    public a c() {
        return this.a;
    }

    public e a(int i) {
        this.d = i;
        this.a = a.OVERLAY_COLOR;
        return this;
    }

    public int d() {
        return this.d;
    }

    private float[] i() {
        if (this.c == null) {
            this.c = new float[8];
        }
        return this.c;
    }

    public static e b(float f) {
        return new e().a(f);
    }

    public static e b(float[] fArr) {
        return new e().a(fArr);
    }

    public e c(float f) {
        h.a(f >= 0.0f, "the border width cannot be < 0");
        this.e = f;
        return this;
    }

    public float e() {
        return this.e;
    }

    public e b(int i) {
        this.f = i;
        return this;
    }

    public int f() {
        return this.f;
    }

    public e a(int i, float f) {
        h.a(f >= 0.0f, "the border width cannot be < 0");
        this.e = f;
        this.f = i;
        return this;
    }

    public e d(float f) {
        h.a(f >= 0.0f, "the padding cannot be < 0");
        this.g = f;
        return this;
    }

    public float g() {
        return this.g;
    }

    public boolean h() {
        return this.h;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) ZeusTransformUtils.preCheckCast(obj, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b == eVar.b && this.d == eVar.d && Float.compare(eVar.e, this.e) == 0 && this.f == eVar.f && Float.compare(eVar.g, this.g) == 0 && this.a == eVar.a && this.h == eVar.h) {
            return Arrays.equals(this.c, eVar.c);
        }
        return false;
    }

    public int hashCode() {
        a aVar = this.a;
        int hashCode = (((aVar != null ? aVar.hashCode() : 0) * 31) + (this.b ? 1 : 0)) * 31;
        float[] fArr = this.c;
        int hashCode2 = (((hashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.d) * 31;
        float f = this.e;
        int floatToIntBits = (((hashCode2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f) * 31;
        float f2 = this.g;
        return ((floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31) + (this.h ? 1 : 0);
    }
}

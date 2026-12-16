package com.lynx.tasm.behavior.ui.utils;

import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.shadow.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BorderRadius.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static int a = 1;
    public static int b = 2;
    private float c = 0.0f;
    private float d = 0.0f;
    private int e = 0;
    private a[] f;
    private float[] g;

    /* compiled from: BorderRadius.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum c {
        NUMBER,
        PERCENTAGE;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: BorderRadius.java */
    /* renamed from: com.lynx.tasm.behavior.ui.utils.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0162b {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_RIGHT,
        BOTTOM_LEFT,
        TOP_START,
        TOP_END,
        BOTTOM_START,
        BOTTOM_END;

        public static EnumC0162b valueOf(String str) {
            return (EnumC0162b) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0162b.class, str), EnumC0162b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: BorderRadius.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public float a;
        public float b;
        public c c;
        public c d;

        public a() {
            a();
        }

        public void a() {
            this.b = 1.0E21f;
            this.a = 1.0E21f;
            c cVar = c.NUMBER;
            this.d = cVar;
            this.c = cVar;
        }

        public boolean a(a aVar) {
            return aVar != null && com.lynx.tasm.utils.d.a(this.a, aVar.a) && com.lynx.tasm.utils.d.a(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d;
        }

        public static a a(ReadableArray readableArray, int i) {
            ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a aVar = new a();
            aVar.a = (float) readableArray2.getDouble(i);
            aVar.c = readableArray2.getInt(i + 1) == 1 ? c.PERCENTAGE : c.NUMBER;
            aVar.b = (float) readableArray2.getDouble(i + 2);
            aVar.d = readableArray2.getInt(i + 3) == 1 ? c.PERCENTAGE : c.NUMBER;
            return aVar;
        }
    }

    public void a() {
        this.g = null;
    }

    public boolean a(int i) {
        if (this.e == i) {
            return this.g == null;
        }
        this.e = i;
        this.g = null;
        return true;
    }

    public boolean a(float f, float f2) {
        if (f < 0.0f || m.a(f)) {
            f = 0.0f;
        }
        if (f2 < 0.0f || m.a(f2)) {
            f2 = 0.0f;
        }
        if (com.lynx.tasm.utils.d.a(f, this.c) && com.lynx.tasm.utils.d.a(f2, this.d)) {
            return this.g == null;
        }
        this.c = f;
        this.d = f2;
        this.g = null;
        return true;
    }

    public boolean b() {
        return this.g != null;
    }

    public float[] c() {
        float[] fArr = this.g;
        if (fArr != null) {
            return fArr;
        }
        this.g = a(false, 0.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            e();
        }
        f();
        return this.g;
    }

    public boolean d() {
        a[] aVarArr = this.f;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                if (aVar != null) {
                    if (!m.a(aVar.a) && aVar.a > 0.0f) {
                        return true;
                    }
                    if (!m.a(aVar.b) && aVar.b > 0.0f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean a(int i, a aVar) {
        if (i >= 0 && i < 8) {
            if (this.f == null) {
                this.f = new a[8];
            }
            if (aVar == null) {
                aVar = new a();
            }
            if (!aVar.a(this.f[i])) {
                this.f[i] = aVar;
                return true;
            }
        }
        return false;
    }

    private float[] a(boolean z, float f) {
        float[] fArr = new float[8];
        int i = 0;
        if (this.f == null) {
            while (i < 8) {
                fArr[i] = f;
                i++;
            }
            return fArr;
        }
        EnumC0162b[] enumC0162bArr = z ? new EnumC0162b[]{EnumC0162b.TOP_START, EnumC0162b.TOP_END, EnumC0162b.BOTTOM_END, EnumC0162b.BOTTOM_START} : new EnumC0162b[]{EnumC0162b.TOP_LEFT, EnumC0162b.TOP_RIGHT, EnumC0162b.BOTTOM_RIGHT, EnumC0162b.BOTTOM_LEFT};
        while (i < enumC0162bArr.length) {
            a aVar = this.f[enumC0162bArr[i].ordinal()];
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (aVar == null) {
                fArr[i3] = f;
                fArr[i2] = f;
            } else {
                if (m.a(aVar.a)) {
                    fArr[i2] = f;
                } else if (aVar.c == c.PERCENTAGE) {
                    fArr[i2] = aVar.a * this.c * 0.01f;
                } else {
                    fArr[i2] = aVar.a;
                }
                if (m.a(aVar.b)) {
                    fArr[i3] = f;
                } else if (aVar.d == c.PERCENTAGE) {
                    fArr[i3] = aVar.b * this.d * 0.01f;
                } else {
                    fArr[i3] = aVar.b;
                }
            }
            i++;
        }
        return fArr;
    }

    private void e() {
        float[] a2 = a(true, 1.0E21f);
        int[] iArr = {2, 3, 0, 1, 6, 7, 4, 5};
        float[] fArr = this.g;
        int i = this.e;
        int i2 = 0;
        boolean z = (a & i) != 0;
        if ((i & b) == 0) {
            while (i2 < 8) {
                float f = a2[z ? iArr[i2] : i2];
                if (!m.a(f)) {
                    fArr[i2] = f;
                }
                i2++;
            }
            return;
        }
        for (int i3 = 0; i3 < 8; i3++) {
            if (m.a(a2[i3])) {
                a2[i3] = fArr[i3];
            }
        }
        while (i2 < 8) {
            fArr[i2] = a2[z ? iArr[i2] : i2];
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (r2 < 1.0f) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f() {
        /*
            r9 = this;
            float r0 = r9.c
            r1 = 0
            boolean r0 = com.lynx.tasm.utils.d.a(r0, r1)
            if (r0 != 0) goto L88
            float r0 = r9.d
            boolean r0 = com.lynx.tasm.utils.d.a(r0, r1)
            if (r0 == 0) goto L13
            goto L88
        L13:
            float[] r0 = r9.g
            r1 = 0
            r2 = r0[r1]
            r3 = 2
            r4 = r0[r3]
            float r2 = r2 + r4
            float r4 = r9.c
            r5 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L30
            r2 = r0[r1]
            r3 = r0[r3]
            float r2 = r2 + r3
            float r2 = r4 / r2
            int r3 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r3 >= 0) goto L30
            goto L32
        L30:
            r2 = 1065353216(0x3f800000, float:1.0)
        L32:
            r3 = 4
            r6 = r0[r3]
            r7 = 6
            r8 = r0[r7]
            float r6 = r6 + r8
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 <= 0) goto L48
            r3 = r0[r3]
            r6 = r0[r7]
            float r3 = r3 + r6
            float r4 = r4 / r3
            int r3 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r3 >= 0) goto L48
            r2 = r4
        L48:
            r3 = 1
            r4 = r0[r3]
            r6 = 7
            r7 = r0[r6]
            float r4 = r4 + r7
            float r7 = r9.d
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 <= 0) goto L61
            r3 = r0[r3]
            r4 = r0[r6]
            float r3 = r3 + r4
            float r3 = r7 / r3
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L61
            r2 = r3
        L61:
            r3 = 3
            r4 = r0[r3]
            r6 = 5
            r8 = r0[r6]
            float r4 = r4 + r8
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 <= 0) goto L77
            r3 = r0[r3]
            r4 = r0[r6]
            float r3 = r3 + r4
            float r7 = r7 / r3
            int r3 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r3 >= 0) goto L77
            r2 = r7
        L77:
            int r3 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r3 >= 0) goto L88
        L7b:
            r3 = 8
            if (r1 >= r3) goto L88
            r3 = r0[r1]
            float r3 = r3 * r2
            r0[r1] = r3
            int r1 = r1 + 1
            goto L7b
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.utils.b.f():void");
    }
}

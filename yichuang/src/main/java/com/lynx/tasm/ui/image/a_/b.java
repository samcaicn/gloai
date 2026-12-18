package com.lynx.tasm.ui.image.a_;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.facebook.cache.a.i;
import com.facebook.drawee.d.q;
import com.facebook.imagepipeline.b_.f;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.image.c;
import com.lynx.tasm.image.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseRoundedCornerPostprocessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends com.facebook.imagepipeline.k.a {
    private int a;
    private int b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f87d;

    /* renamed from: f, reason: collision with root package name */
    private int f88f;

    /* renamed from: g, reason: collision with root package name */
    private int f89g;
    private float[] h;
    private q.b i;
    private i j;
    private String[] k;
    private float l;
    private Bitmap.Config m;

    public b(String str, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, q.b bVar, String str2, String str3, Bitmap.Config config) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        this.m = null;
        this.i = bVar2;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.f89g = i4;
        this.f87d = i5;
        this.f88f = i6;
        this.h = fArr;
        d(str2);
        b(str3);
        this.m = config;
        a(str, fArr, bVar2);
        c();
    }

    private static float a(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            return 1.0f;
        }
        try {
            return Float.parseFloat(str);
        } catch (Throwable th) {
            LLog.d("BaseRoundedCornerPostprocessor", "initCapInsetsScale error " + th.getMessage());
            return 1.0f;
        }
    }

    private void b(String str) {
        this.l = a(str);
    }

    private static String[] c(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            return null;
        }
        String[] split = str.split(" ");
        if (split.length > 4) {
            return null;
        }
        boolean z = true;
        for (int i = 0; i < Math.min(split.length, 4); i++) {
            if (split[i].endsWith("px") || split[i].endsWith("%")) {
                if (split[i].endsWith("px")) {
                    if (split[i].length() > 2) {
                        z = split[i].substring(0, split[i].length() - 2).matches("[+]?[0-9]*\\.?[0-9]+");
                    }
                } else {
                    if (split[i].endsWith("%")) {
                        if (split[i].length() > 1) {
                            z = split[i].substring(0, split[i].length() - 1).matches("[+]?[0-9]*\\.?[0-9]+");
                        }
                    }
                }
            }
            z = false;
        }
        if (z) {
            return split;
        }
        return null;
    }

    private static float[] a(String[] strArr, int i, int i2) {
        if (strArr == null || strArr.length > 4) {
            return null;
        }
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (strArr[i3].endsWith("px")) {
                fArr[i3] = Float.parseFloat(strArr[i3].substring(0, strArr[i3].length() - 2));
            } else if (strArr[i3].endsWith("%")) {
                if (i3 == 0 || i3 == 2) {
                    fArr[i3] = Float.parseFloat(strArr[i3].substring(0, strArr[i3].length() - 2)) * i2;
                } else {
                    fArr[i3] = Float.parseFloat(strArr[i3].substring(0, strArr[i3].length() - 2)) * i;
                }
            }
        }
        return fArr;
    }

    private void d(String str) {
        this.k = c(str);
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, f fVar) {
        com.facebook.common.g.a aVar;
        Bitmap.Config config = this.m;
        if (config == null) {
            config = bitmap.getConfig();
        }
        try {
            int i = this.a;
            int i2 = this.b;
            if (config == null) {
                config = e;
            }
            aVar = fVar.a(i, i2, config);
            try {
                if (this.k == null) {
                    LLog.c("Lynx Image Processor", "process image from Fresco without cap-insets");
                    b((Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, "com.byted.broadcast.lite"), bitmap);
                } else {
                    LLog.c("Lynx Image Processor", "process image from Fresco with cap-insets");
                    c((Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, "com.byted.broadcast.lite"), bitmap);
                }
                return com.facebook.common.g.a.b(aVar);
            } catch (Throwable th) {
                th = th;
                try {
                    LLog.e("BaseRoundedCornerPostprocessor", "process image error " + th.getMessage());
                    if (aVar != null) {
                        com.facebook.common.g.a.c(aVar);
                    }
                    return null;
                } finally {
                    if (aVar != null) {
                        com.facebook.common.g.a.c(aVar);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
    }

    public void a(String str, float[] fArr, q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder("" + str);
        sb.append(bVar2);
        if (fArr != null) {
            for (float f2 : fArr) {
                sb.append(f2);
            }
        }
        sb.append(this.a);
        sb.append(this.b);
        sb.append(this.f88f);
        sb.append(this.f89g);
        sb.append(this.c);
        sb.append(this.f87d);
        sb.append(this.i);
        String[] strArr = this.k;
        if (strArr != null) {
            sb.append(strArr);
            sb.append(this.l);
        }
        sb.append(this.m);
        this.j = new i(sb.toString());
    }

    private void c() {
        int i = this.c;
        int i2 = this.f87d;
        int i3 = i + i2;
        int i4 = this.a;
        if (i3 > i4 && i4 > 0) {
            float f2 = i4 / (i + i2);
            this.c = (int) (i * f2);
            this.f87d = (int) (i2 * f2);
        }
        int i5 = this.f89g;
        int i6 = this.f88f;
        int i7 = i5 + i6;
        int i8 = this.b;
        if (i7 <= i8 || i8 <= 0) {
            return;
        }
        float f3 = i8 / (i5 + i6);
        this.f89g = (int) (i5 * f3);
        this.f88f = (int) (i6 * f3);
    }

    private Canvas a(Bitmap bitmap, int i, int i2) {
        Canvas canvas = new Canvas(bitmap);
        canvas.clipRect(this.c, this.f89g, i - this.f87d, i2 - this.f88f);
        canvas.drawARGB(0, 0, 0, 0);
        return canvas;
    }

    public static boolean a(int i, int i2, int i3, int i4, q.b bVar, String str, String str2, Canvas canvas, Bitmap bitmap) {
        return h.a(i, i2, i3, i4, a((q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite")), str, str2, canvas, bitmap);
    }

    private static c.b a(q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        c.b bVar3 = c.b.SCALE_TO_FILL;
        if (bVar2 == q.b.a) {
            return c.b.SCALE_TO_FILL;
        }
        if (bVar2 == q.b.c) {
            return c.b.ASPECT_FIT;
        }
        if (bVar2 == q.b.g) {
            return c.b.ASPECT_FILL;
        }
        return bVar2 == q.b.e ? c.b.CENTER : bVar3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(android.graphics.Bitmap r19, android.graphics.Bitmap r20) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.a_.b.b(android.graphics.Bitmap, android.graphics.Bitmap):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0139, code lost:
    
        r10 = r10 * r31;
        r11 = r11 + ((r3 - r10) / 2.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0149, code lost:
    
        if (r31 > r32) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x012f, code lost:
    
        if (r31 > r32) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0131, code lost:
    
        r8 = r8 * r32;
        r9 = r9 + ((r2 - r8) / 2.0f);
        r2 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(android.graphics.Bitmap r37, android.graphics.Bitmap r38) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.a_.b.c(android.graphics.Bitmap, android.graphics.Bitmap):void");
    }

    private float a(float f2) {
        return (float) Math.ceil(f2);
    }

    public com.facebook.cache.a.d b() {
        return this.j;
    }
}

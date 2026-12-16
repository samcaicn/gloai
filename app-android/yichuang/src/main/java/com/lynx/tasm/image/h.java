package com.lynx.tasm.image;

import android.graphics.Matrix;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.image.c;

/* compiled from: NinePatchHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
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

    private static String[] b(String str) {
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

    public static Matrix a(int i, int i2, int i3, int i4, c.b bVar) {
        TraceEvent.a("image.NinePatchHelper.getMatrix");
        Matrix matrix = new Matrix();
        float f2 = i;
        float f3 = i3;
        float f4 = (f2 * 1.0f) / f3;
        float f5 = i2;
        float f6 = i4;
        float f7 = (f5 * 1.0f) / f6;
        if (bVar == c.b.SCALE_TO_FILL) {
            matrix.preScale(f4, f7);
        } else if (bVar == c.b.ASPECT_FIT) {
            if (f4 > f7) {
                matrix.setScale(f7, f7);
                matrix.postTranslate((f2 - (f3 * f7)) / 2.0f, 0.0f);
            } else {
                matrix.setScale(f4, f4);
                matrix.postTranslate(0.0f, (f5 - (f6 * f4)) / 2.0f);
            }
        } else if (bVar != c.b.ASPECT_FILL) {
            float a = com.lynx.tasm.utils.h.a(1.0f);
            float round = Math.round((f2 - (f3 * a)) * 0.5f);
            float round2 = Math.round((f5 - (f6 * a)) * 0.5f);
            matrix.setScale(a, a);
            matrix.postTranslate(round, round2);
        } else if (f4 > f7) {
            matrix.setScale(f4, f4);
            matrix.postTranslate(0.0f, (f5 - (f6 * f4)) / 2.0f);
        } else {
            matrix.setScale(f7, f7);
            matrix.postTranslate((f2 - (f3 * f7)) / 2.0f, 0.0f);
        }
        TraceEvent.b("image.NinePatchHelper.getMatrix");
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x0007, B:5:0x0018, B:7:0x001c, B:9:0x0023, B:11:0x0029, B:13:0x0030, B:18:0x003d, B:22:0x004a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x0007, B:5:0x0018, B:7:0x001c, B:9:0x0023, B:11:0x0029, B:13:0x0030, B:18:0x003d, B:22:0x004a), top: B:2:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(int r13, int r14, int r15, int r16, com.lynx.tasm.image.c.b r17, java.lang.String r18, java.lang.String r19, android.graphics.Canvas r20, android.graphics.Bitmap r21) {
        /*
            java.lang.String r1 = "image.NinePatchHelper.drawNinePatch"
            com.lynx.tasm.base.TraceEvent.a(r1)
            r0 = 1
            r2 = 0
            java.lang.String[] r3 = b(r18)     // Catch: java.lang.Throwable -> L59
            r6 = r15
            r7 = r16
            float[] r9 = a(r3, r15, r7)     // Catch: java.lang.Throwable -> L59
            float r10 = a(r19)     // Catch: java.lang.Throwable -> L59
            if (r9 == 0) goto L3a
            int r3 = r9.length     // Catch: java.lang.Throwable -> L59
            r4 = 4
            if (r3 != r4) goto L3a
            r3 = r9[r2]     // Catch: java.lang.Throwable -> L59
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L38
            r3 = r9[r0]     // Catch: java.lang.Throwable -> L59
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L38
            r3 = 2
            r3 = r9[r3]     // Catch: java.lang.Throwable -> L59
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L38
            r3 = 3
            r3 = r9[r3]     // Catch: java.lang.Throwable -> L59
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L38
            goto L3a
        L38:
            r3 = 1
            goto L3b
        L3a:
            r3 = 0
        L3b:
            if (r3 != 0) goto L4a
            android.graphics.Matrix r3 = a(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L59
            r4 = 0
            r11 = r20
            r12 = r21
            r11.drawBitmap(r12, r3, r4)     // Catch: java.lang.Throwable -> L59
            goto L75
        L4a:
            r11 = r20
            r12 = r21
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            a(r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L59
            goto L75
        L59:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "process customDraw warn "
            r3.append(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "BaseRoundedCornerPostprocessor"
            com.lynx.tasm.base.LLog.d(r3, r0)
            r0 = 0
        L75:
            com.lynx.tasm.base.TraceEvent.b(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.image.h.a(int, int, int, int, com.lynx.tasm.image.c$b, java.lang.String, java.lang.String, android.graphics.Canvas, android.graphics.Bitmap):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00fc, code lost:
    
        r7 = r7 * r2;
        r1 = ((r8 - r7) / 2.0f) + 0.0f;
        r0 = 0.0f;
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x010d, code lost:
    
        if (r2 > r3) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x00f0, code lost:
    
        if (r2 > r3) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x00f2, code lost:
    
        r14 = r14 * r3;
        r0 = ((r6 - r14) / 2.0f) + 0.0f;
        r6 = r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(int r32, int r33, int r34, int r35, com.lynx.tasm.image.c.b r36, float[] r37, float r38, android.graphics.Canvas r39, android.graphics.Bitmap r40) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.image.h.a(int, int, int, int, com.lynx.tasm.image.c$b, float[], float, android.graphics.Canvas, android.graphics.Bitmap):void");
    }
}

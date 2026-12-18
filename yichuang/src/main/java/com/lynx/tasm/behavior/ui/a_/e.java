package com.lynx.tasm.behavior.ui.a_;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Shader;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BackgroundLinearGradientLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends com.lynx.tasm.behavior.ui.a_.a {
    private double h;
    private b i;
    private boolean j;

    /* compiled from: BackgroundLinearGradientLayer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum b {
        None,
        ToTop,
        ToBottom,
        ToLeft,
        ToRight,
        ToTopRight,
        ToTopLeft,
        ToBottomRight,
        ToBottomLeft,
        Angle;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public e(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = false;
        if (readableArray2 == null) {
            LLog.e("LinearGradient", "native parse error array is null");
        } else if (readableArray2.size() != 3) {
            LLog.e("LinearGradient", "native parse error, array.size must be 3");
        } else {
            this.h = readableArray2.getDouble(0);
            a(readableArray2.getArray(1), readableArray2.getArray(2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0241 A[Catch: Exception -> 0x026f, TryCatch #0 {Exception -> 0x026f, blocks: (B:15:0x0042, B:17:0x0065, B:20:0x006d, B:22:0x0078, B:25:0x0080, B:27:0x008b, B:30:0x0093, B:32:0x009e, B:35:0x00a6, B:37:0x00b1, B:40:0x00b9, B:42:0x00c4, B:45:0x00cc, B:47:0x00d7, B:50:0x00df, B:52:0x00ea, B:55:0x00f2, B:59:0x011d, B:60:0x014e, B:61:0x023b, B:63:0x0241, B:65:0x0245, B:66:0x0257, B:70:0x012c, B:75:0x0140, B:76:0x0149, B:77:0x0195, B:78:0x01b4, B:79:0x01cb, B:80:0x01e2, B:81:0x0200, B:82:0x020f, B:83:0x021e, B:84:0x022d), top: B:14:0x0042 }] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setBounds(android.graphics.Rect r15) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.a_.e.setBounds(android.graphics.Rect):void");
    }

    public b getType() {
        return this.i;
    }

    @Override // com.lynx.tasm.behavior.ui.a_.c
    public void a(boolean z) {
        this.j = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BackgroundLinearGradientLayer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        float a;
        float b;
        float c;
        float d;

        private a() {
            this.a = 0.0f;
            this.b = 0.0f;
            this.c = 0.0f;
            this.d = 0.0f;
        }

        void a(int i) {
            this.d = ((i >> 24) & 255) / 255.0f;
            this.a = ((i >> 16) & 255) / 255.0f;
            this.b = ((i >> 8) & 255) / 255.0f;
            this.c = (i & 255) / 255.0f;
        }

        void a(a aVar) {
            this.d = aVar.d;
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
        }
    }

    private static void a(a aVar, a aVar2, float f, int i, int[] iArr) {
        float f2 = 1.0f - f;
        int i2 = (int) (((aVar.a * f2) + (aVar2.a * f)) * 255.0f);
        int i3 = (int) (((aVar.b * f2) + (aVar2.b * f)) * 255.0f);
        iArr[i] = (((int) (((aVar.d * f2) + (aVar2.d * f)) * 255.0f)) << 24) | (i2 << 16) | (i3 << 8) | ((int) (((aVar.c * f2) + (aVar2.c * f)) * 255.0f));
    }

    private static void a(int[] iArr, float[] fArr, int i, int[] iArr2) {
        a aVar = new a();
        aVar.a(iArr[0]);
        a aVar2 = new a();
        int i2 = 1;
        aVar2.a(iArr[1]);
        float f = fArr[0];
        float f2 = fArr[1] - f;
        for (int i3 = 0; i3 < i; i3++) {
            float f3 = i3 / (i - 1.0f);
            if (f3 > fArr[i2]) {
                aVar.a(aVar2);
                f = fArr[i2];
                i2++;
                aVar2.a(iArr[i2]);
                f2 = fArr[i2] - f;
            }
            a(aVar, aVar2, (f3 - f) / f2, i3, iArr2);
        }
    }

    private void a(PointF pointF, PointF pointF2, int[] iArr, float[] fArr, float f) {
        float[] fArr2;
        int length = (int) PointF.length(pointF2.x - pointF.x, pointF2.y - pointF.y);
        if (length <= 0) {
            this.a = null;
            return;
        }
        int[] iArr2 = new int[length];
        if (fArr == null) {
            fArr2 = new float[iArr.length];
            if (iArr.length == 2) {
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
            } else if (iArr.length > 2) {
                for (int i = 0; i < iArr.length; i++) {
                    fArr2[i] = i / (iArr.length - 1);
                }
            }
        } else {
            fArr2 = fArr;
        }
        int i2 = fArr2[0] != 0.0f ? 1 : 0;
        int i3 = fArr2[fArr2.length - 1] != 1.0f ? 1 : 0;
        int length2 = fArr2.length + i2 + i3;
        if (length2 != fArr2.length) {
            int[] iArr3 = new int[length2];
            float[] fArr3 = new float[length2];
            if (i2 != 0) {
                iArr3[0] = iArr[0];
                fArr3[0] = 0.0f;
            }
            System.arraycopy(iArr, 0, iArr3, i2, iArr.length);
            System.arraycopy(fArr2, 0, fArr3, i2, fArr2.length);
            if (i3 != 0) {
                int i4 = length2 - 1;
                iArr3[i4] = iArr[iArr.length - 1];
                fArr3[i4] = 1.0f;
            }
            a(iArr3, fArr3, length, iArr2);
        } else {
            a(iArr, fArr2, length, iArr2);
        }
        this.a = new BitmapShader(Bitmap.createBitmap(iArr2, length, 1, Bitmap.Config.ARGB_8888), Shader.TileMode.CLAMP, Shader.TileMode.REPEAT);
        Matrix matrix = new Matrix();
        matrix.postRotate(f + 270.0f);
        matrix.postTranslate(pointF.x, pointF.y);
        this.a.setLocalMatrix(matrix);
    }
}

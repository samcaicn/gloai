package f.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j4 {
    public static void a(float[] fArr, float f2, float f3) {
        if (0.0f == f2) {
            s.d("orthographic Matrix is error. left ==right, value is 0.0");
            return;
        }
        if (0.0f == f3) {
            s.d("orthographic Matrix is error. bottom ==top, value is ".concat(String.valueOf(f3)));
            return;
        }
        float f4 = 1.0f / f2;
        float f5 = 1.0f / f3;
        fArr[0] = f4 * 2.0f;
        fArr[5] = 2.0f * f5;
        fArr[10] = -1.0f;
        fArr[12] = (-(f2 + 0.0f)) * f4;
        fArr[13] = (-(f3 + 0.0f)) * f5;
        fArr[14] = -0.0f;
        fArr[15] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[11] = 0.0f;
    }
}

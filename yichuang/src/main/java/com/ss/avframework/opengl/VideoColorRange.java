package com.ss.avframework.opengl;

import com.ss.avframework.utils.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoColorRange {
    private static int a = -1;
    private static int b = -1;

    private static native int nativeCheckYuv2RgbFormulaColorRange(int i);

    private static native int nativeCheckYuvFrameColorRange(ByteBuffer byteBuffer, int i, int i2);

    public static int a(int i) {
        if (a == -1) {
            a = nativeCheckYuv2RgbFormulaColorRange(i);
        }
        return a;
    }

    public static int a() {
        int i = b;
        if (i != -1) {
            return i;
        }
        float[][] fArr = YuvConverter.a;
        if (((fArr[0][0] * 1.0f) + (fArr[0][1] * 1.0f) + (fArr[0][2] * 1.0f) + fArr[0][3]) * 255.0f > 245.0f) {
            b = 0;
        } else {
            b = 1;
        }
        return b;
    }
}

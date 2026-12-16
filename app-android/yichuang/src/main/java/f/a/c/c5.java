package f.a.c;

import android.hardware.Camera;
import android.os.Build;
import android.os.Environment;
import android.text.Layout;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import com.faceunity.wrapper.faceunity;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c5 {
    public static String a = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath();
    public static String b;

    static {
        String str;
        StringBuilder sb;
        String str2;
        String str3 = Build.FINGERPRINT;
        if (!str3.contains("Flyme")) {
            Pattern compile = Pattern.compile("Flyme", 2);
            String str4 = Build.DISPLAY;
            if (!compile.matcher(str4).find()) {
                String str5 = Build.MANUFACTURER;
                if (!str5.contains("Meizu") && !str5.contains("MeiZu")) {
                    if (!str3.contains("vivo") && !Pattern.compile("vivo", 2).matcher(str4).find() && !str5.contains("vivo") && !str5.contains("Vivo")) {
                        sb = new StringBuilder();
                        sb.append(a);
                        str = File.separator;
                        sb.append(str);
                        sb.append("Camera");
                        sb.append(str);
                        b = sb.toString();
                        String str6 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + "/lansong";
                        new AtomicBoolean(false);
                        new AtomicBoolean(false);
                        Float.floatToRawIntBits(-0.0f);
                        Double.doubleToRawLongBits(-0.0d);
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                    sb = new StringBuilder();
                    sb.append(Environment.getExternalStoragePublicDirectory(BuildConfig.FLAVOR));
                    str = File.separator;
                    sb.append(str);
                    str2 = "相机";
                    sb.append(str2);
                    sb.append(str);
                    b = sb.toString();
                    String str62 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + "/lansong";
                    new AtomicBoolean(false);
                    new AtomicBoolean(false);
                    Float.floatToRawIntBits(-0.0f);
                    Double.doubleToRawLongBits(-0.0d);
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a);
        str = File.separator;
        sb2.append(str);
        sb2.append("Camera");
        sb2.append(str);
        sb = new StringBuilder();
        sb.append(a);
        sb.append(str);
        str2 = "Video";
        sb.append(str2);
        sb.append(str);
        b = sb.toString();
        String str622 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + "/lansong";
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        Float.floatToRawIntBits(-0.0f);
        Double.doubleToRawLongBits(-0.0d);
        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_CENTER;
    }

    public static int a(int i) {
        return i % 4 == 0 ? i : (i / 4) << 2;
    }

    public static long b(float f2) {
        float round = Math.round(f2);
        if (round < 1.0f) {
            return 0L;
        }
        double d2 = round;
        long floor = (long) Math.floor(Math.sqrt(Math.pow(d2, 2.0d) * (-2.0d) * Math.log(Math.sqrt(Math.pow(d2, 2.0d) * 6.283185307179586d) * 0.00390625d)));
        return floor + (floor % 2);
    }

    public static Camera.Size c(int i, int i2, List<Camera.Size> list) {
        Camera.Size size = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (Camera.Size size2 : list) {
            if (size2.width == 1920 && size2.height == 1080) {
                return size2;
            }
        }
        s.f("not found camera 1920x1080...");
        Iterator<Camera.Size> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            if (next.width == 1280 && next.height == 720) {
                size = next;
                break;
            }
        }
        float f2 = i2 / i;
        if (size == null) {
            for (Camera.Size size3 : list) {
                float f3 = size3.height;
                int i3 = size3.width;
                if (f3 / i3 == f2 && i >= i3) {
                    size = size3;
                }
            }
        }
        if (size != null) {
            return size;
        }
        for (Camera.Size size4 : list) {
            if (size4.width <= i && size4.height <= i2) {
                return size4;
            }
        }
        return size;
    }

    public static l2 d(int i, int i2, int i3, int i4) {
        return new l2(LSONativeShaderLib.imageSPad2(i, i2, i3, i4), LSONativeShaderLib.imageSPad4());
    }

    public static String e(int i, float f2) {
        if (i <= 0) {
            return null;
        }
        int i2 = i + 1;
        float[] fArr = new float[i2];
        float f3 = 0.0f;
        int i3 = 0;
        while (i3 < i2) {
            double d2 = f2;
            fArr[i3] = (float) ((1.0d / Math.sqrt(Math.pow(d2, 2.0d) * 6.28000020980835d)) * Math.exp((-Math.pow(i3, 2.0d)) / (Math.pow(d2, 2.0d) * 2.0d)));
            f3 = i3 == 0 ? f3 + fArr[i3] : (float) (f3 + (fArr[i3] * 2.0d));
            i3++;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            fArr[i4] = fArr[i4] / f3;
        }
        int i5 = (i / 2) + (i % 2);
        int min = Math.min(i5, 7);
        String str = String.format(Locale.getDefault(), "uniform highp float texelWidthOffset;\nuniform highp float texelHeightOffset;\nvarying highp vec2 blurCoordinates[%d];\nvoid main()\n{\nlowp vec4 sum = vec4(0.0);\n", Integer.valueOf((min << 1) + 1)) + String.format(Locale.getDefault(), "sum += texture2D(inputImageTexture, blurCoordinates[0]) * %f;\n", Float.valueOf(fArr[0]));
        for (int i6 = 0; i6 < min; i6++) {
            int i7 = i6 << 1;
            int i8 = i7 + 1;
            int i9 = i7 + 2;
            float f4 = fArr[i8] + fArr[i9];
            str = (str + String.format(Locale.getDefault(), "sum += texture2D(inputImageTexture, blurCoordinates[%d]) * %f;\n", Integer.valueOf(i8), Float.valueOf(f4))) + String.format(Locale.getDefault(), "sum += texture2D(inputImageTexture, blurCoordinates[%d]) * %f;\n", Integer.valueOf(i9), Float.valueOf(f4));
        }
        if (i5 > min) {
            str = str + "highp vec2 singleStepOffset = vec2(texelWidthOffset, texelHeightOffset);\n";
            while (min < i5) {
                int i10 = min << 1;
                int i11 = i10 + 1;
                float f5 = fArr[i11];
                int i12 = i10 + 2;
                float f6 = fArr[i12];
                float f7 = f5 + f6;
                float f8 = ((f5 * i11) + (f6 * i12)) / f7;
                str = (str + String.format(Locale.getDefault(), "sum += texture2D(inputImageTexture, blurCoordinates[0] + singleStepOffset * %f) * %f;\n", Float.valueOf(f8), Float.valueOf(f7))) + String.format(Locale.getDefault(), "sum += texture2D(inputImageTexture, blurCoordinates[0] - singleStepOffset * %f) * %f;\n", Float.valueOf(f8), Float.valueOf(f7));
                min++;
            }
        }
        return str + "gl_FragColor = sum;}";
    }

    public static String f(long j, float f2) {
        long j2;
        long j3 = 1;
        if (j < 1) {
            return null;
        }
        float[] fArr = new float[((int) j) + 1];
        float f3 = 0.0f;
        int i = 0;
        while (true) {
            j2 = j + j3;
            if (i >= j2) {
                break;
            }
            double d2 = f2;
            fArr[i] = (float) ((1.0d / Math.sqrt(Math.pow(d2, 2.0d) * 6.28000020980835d)) * Math.exp((-Math.pow(i, 2.0d)) / (Math.pow(d2, 2.0d) * 2.0d)));
            f3 = i == 0 ? f3 + fArr[i] : (float) (f3 + (fArr[i] * 2.0d));
            i++;
            j3 = 1;
        }
        for (int i2 = 0; i2 < j2; i2++) {
            fArr[i2] = fArr[i2] / f3;
        }
        int min = (int) Math.min((j / 2) + (j % 2), 7L);
        float[] fArr2 = new float[min];
        for (int i3 = 0; i3 < min; i3++) {
            int i4 = i3 << 1;
            int i5 = i4 + 1;
            float f4 = fArr[i5];
            int i6 = i4 + 2;
            float f5 = fArr[i6];
            fArr2[i3] = ((f4 * i5) + (f5 * i6)) / (f4 + f5);
        }
        String str = String.format(Locale.getDefault(), "attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nuniform float texelWidthOffset;\nuniform float texelHeightOffset;\nvarying vec2 blurCoordinates[%d];\nvoid main()\n{\ngl_Position = position;\nvec2 singleStepOffset = vec2(texelWidthOffset, texelHeightOffset);\n", Integer.valueOf((min << 1) + 1)) + "blurCoordinates[0] = inputTextureCoordinate.xy;\n";
        for (int i7 = 0; i7 < min; i7++) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            int i8 = i7 << 1;
            sb.append(String.format(Locale.getDefault(), "blurCoordinates[%d] = inputTextureCoordinate.xy + singleStepOffset * %f;\nblurCoordinates[%d] = inputTextureCoordinate.xy - singleStepOffset * %f;\n", Long.valueOf(i8 + 1), Float.valueOf(fArr2[i7]), Long.valueOf(i8 + 2), Float.valueOf(fArr2[i7])));
            str = sb.toString();
        }
        return str + "}";
    }

    public static void g(String str) {
        s.d(str + "link texture Id is -1");
    }

    public static boolean h() {
        return LSONativeShaderLib.layers12(0.0f, 0.0f, 0.0f, 0.0f) == 0;
    }

    public static int i(int i) {
        return ((i + 3) / 4) << 2;
    }

    public static Camera.Size j(int i, int i2, List<Camera.Size> list) {
        Camera.Size size = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (Camera.Size size2 : list) {
            if (size2.width == 1280 && size2.height == 720) {
                return size2;
            }
        }
        float f2 = i2 / i;
        for (Camera.Size size3 : list) {
            float f3 = size3.height;
            int i3 = size3.width;
            if (f3 / i3 == f2 && i >= i3 && i3 <= 1280) {
                size = size3;
            }
        }
        if (size != null) {
            return size;
        }
        for (Camera.Size size4 : list) {
            int i4 = size4.width;
            if (i4 <= i && size4.height <= i2 && i4 <= 640) {
                return size4;
            }
        }
        return size;
    }

    public static l2 k(int i, int i2, int i3, int i4) {
        l2 l2Var = new l2(0, 0);
        float f2 = i3;
        float f3 = i4;
        float f4 = f2 / f3;
        float f5 = i;
        float f6 = i2;
        float f7 = f5 / f6;
        if (f4 > f7) {
            float f8 = f3 * 0.6f;
            l2Var.b = f8;
            l2Var.a = f5 * (f8 / f6);
        } else {
            float f9 = f2 * 0.6f;
            l2Var.a = f9;
            if (f4 < f7) {
                l2Var.b = f6 * (f9 / f5);
            } else {
                l2Var.b = f3 * 0.6f;
            }
        }
        return l2Var;
    }

    public static boolean l(String str) {
        return str != null && new File(str).exists();
    }

    public static Camera.Size m(int i, int i2, List<Camera.Size> list) {
        Camera.Size size = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        float f2 = i2 / i;
        Iterator<Camera.Size> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            if (next.width == 640 && next.height == 480) {
                size = next;
                break;
            }
        }
        if (size == null) {
            for (Camera.Size size2 : list) {
                float f3 = size2.height;
                int i3 = size2.width;
                if (f3 / i3 == f2 && i >= i3 && i3 <= 640) {
                    size = size2;
                }
            }
        }
        if (size != null) {
            return size;
        }
        for (Camera.Size size3 : list) {
            int i4 = size3.width;
            if (i4 <= i && size3.height <= i2 && i4 <= 640) {
                return size3;
            }
        }
        return size;
    }

    public static l2 n(int i, int i2, int i3, int i4) {
        return new l2(LSONativeShaderLib.imageSPad1(i, i2, i3, i4), LSONativeShaderLib.imageSPad4());
    }

    public static void o() {
        try {
            Thread.sleep(1L);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
    }

    public static boolean p(String str) {
        String w = w(str);
        return "jpg".equalsIgnoreCase(w) || "JPEG".equalsIgnoreCase(w) || "png".equalsIgnoreCase(w) || "heic".equalsIgnoreCase(w);
    }

    public static int q(int i) {
        if (i < 32) {
            return 32;
        }
        return ((i + 16) / 32) << 5;
    }

    public static long r() {
        return System.currentTimeMillis();
    }

    public static boolean s(String str) {
        return "gif".equalsIgnoreCase(w(str));
    }

    public static int t(int i) {
        return Math.max(0, i <= 230400 ? faceunity.FUAITYPE_HUMAN_PROCESSOR_SEGMENTATION : i <= 307200 ? 1572864 : i <= 384000 ? 1887436 : i <= 522240 ? 2621440 : i <= 921600 ? 3670016 : i <= 2088960 ? 5767168 : 6081741);
    }

    public static boolean u(String str) {
        String w = w(str);
        return "mp4".equalsIgnoreCase(w) || "mov".equalsIgnoreCase(w);
    }

    public static String v(String str) {
        int lastIndexOf;
        return (str != null && (lastIndexOf = str.lastIndexOf(46)) >= 0) ? str.substring(lastIndexOf + 1) : BuildConfig.FLAVOR;
    }

    public static String w(String str) {
        int lastIndexOf;
        return (str != null && (lastIndexOf = str.lastIndexOf(46)) >= 0) ? str.substring(lastIndexOf + 1) : BuildConfig.FLAVOR;
    }
}

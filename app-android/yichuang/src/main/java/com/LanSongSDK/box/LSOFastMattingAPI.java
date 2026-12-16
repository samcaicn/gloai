package com.LanSongSDK.box;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class LSOFastMattingAPI {
    public static String a = "media.service";
    public static int[] b;

    /* renamed from: c, reason: collision with root package name */
    public static byte[] f217c;

    static {
        System.loadLibrary("TenLineJniV2");
    }

    public static native int TL1(String str);

    public static native int TL10();

    public static native int TL2(String str);

    public static native int TL8(String str, String str2, String str3, String str4, boolean z);

    public static int a() {
        return TL1(a);
    }

    public static int b(String str, String str2, String str3) {
        return checkSupportGpu(str, str2, str3);
    }

    public static int c(String str, String str2, String str3, String str4) {
        return TL8(str, str2, str3, str4, true);
    }

    public static native int checkSupportGpu(String str, String str2, String str3);

    public static byte[] d(byte[] bArr) {
        if (b == null) {
            b = new int[TL1(a) * TL2(a)];
        }
        if (mattingOneFrame(bArr, b) <= 0) {
            return null;
        }
        if (f217c == null) {
            f217c = new byte[b.length];
        }
        int i = 0;
        while (true) {
            int[] iArr = b;
            if (i >= iArr.length) {
                return f217c;
            }
            f217c[i] = (byte) iArr[i];
            i++;
        }
    }

    public static int e() {
        return TL2(a);
    }

    public static int f() {
        return TL10();
    }

    public static native int mattingOneFrame(byte[] bArr, int[] iArr);
}

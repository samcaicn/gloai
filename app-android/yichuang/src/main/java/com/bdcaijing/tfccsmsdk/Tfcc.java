package com.bdcaijing.tfccsmsdk;

import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class Tfcc {

    /* renamed from: c, reason: collision with root package name */
    private static int f924c;

    /* renamed from: a, reason: collision with root package name */
    private int f925a;

    /* renamed from: b, reason: collision with root package name */
    private int f926b;

    private native String tfccDecrypt(int i, int i2, String str, String str2);

    private native String tfccDecryptSymmetric(int i, String str, String str2, int i2, int i3, String str3);

    private native String tfccDecryptWithSM(int i, int i2, String str, String str2);

    private native void tfccDestory(int i);

    private native String tfccEncrypt(int i, int i2, String str, String str2);

    private native String tfccEncryptSymmetric(int i, String str, String str2, int i2, int i3, String str3);

    private native String tfccEncryptWithSM(int i, int i2, String str, String str2);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        VXERR_OK(0),
        VXERR_INVAL_ARGS(-1),
        VXERR_DEC_RESPONSE(-3),
        VXERR_OUTOFMEMORY(-4),
        VXERR_NO_SYMKEY(-5),
        VXERR_SYMKEY_EXPIRED(-6),
        VXERR_CANCELED(-7),
        VXERR_NETQUERY(-8),
        VXERR_ENC_REQUEST_ASYMM(-9),
        VXERR_ENC_REQUEST_SYMM(-10),
        VXERR_DEC_DATA_FORMAT(-11),
        VXERR_ENC_REQUEST_PENDING(-12),
        VXERR_WRONG_THREAD(-13),
        VXERR_COMPRESS_DATA_FAILED(-20),
        VXERR_UNCOMPRESS_DATA_FAILED(-21),
        VXERR_UNKNOWN_EXCEPTION(-100);

        private int q;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.q = 0;
            this.q = i;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.valueOf(this.q);
        }

        public int a() {
            return this.q;
        }
    }

    static {
        com.bdcaijing.tfccsmsdk.a.a("cjtfccsm");
    }

    public Tfcc() {
        synchronized (Tfcc.class) {
            int i = f924c;
            f924c = i + 1;
            this.f926b = i;
        }
    }

    public String a(String str, String str2, int[] iArr) throws IllegalStateException {
        return a(1, str, str2, iArr);
    }

    public String a(int i, String str, String str2, int[] iArr) throws IllegalStateException {
        String tfccEncryptWithSM;
        if (str == null || str.isEmpty()) {
            iArr[0] = a.VXERR_INVAL_ARGS.a();
            return null;
        }
        if (!a()) {
            iArr[0] = a.VXERR_WRONG_THREAD.a();
            return null;
        }
        if (str2 != null) {
            try {
                tfccEncryptWithSM = tfccEncryptWithSM(this.f926b, i, str, str2);
            } catch (Throwable unused) {
                iArr[0] = a.VXERR_UNKNOWN_EXCEPTION.a();
                return null;
            }
        } else {
            tfccEncryptWithSM = null;
        }
        if (iArr != null && iArr.length > 0) {
            iArr[0] = this.f925a;
        }
        this.f925a = 0;
        return tfccEncryptWithSM;
    }

    public String b(String str, String str2, int[] iArr) throws IllegalStateException {
        return b(1, str, str2, iArr);
    }

    public String b(int i, String str, String str2, int[] iArr) throws IllegalStateException {
        String tfccDecryptWithSM;
        if (str == null || str.isEmpty()) {
            iArr[0] = a.VXERR_INVAL_ARGS.a();
            return null;
        }
        if (!a()) {
            iArr[0] = a.VXERR_WRONG_THREAD.a();
            return null;
        }
        if (str2 != null) {
            try {
                tfccDecryptWithSM = tfccDecryptWithSM(this.f926b, i, str, str2);
            } catch (Throwable unused) {
                iArr[0] = a.VXERR_UNKNOWN_EXCEPTION.a();
                return null;
            }
        } else {
            tfccDecryptWithSM = null;
        }
        if (iArr != null && iArr.length > 0) {
            iArr[0] = this.f925a;
        }
        this.f925a = 0;
        return tfccDecryptWithSM;
    }

    private static boolean a() throws IllegalStateException {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public void finalize() throws Throwable {
        tfccDestory(this.f926b);
        super.finalize();
    }
}

package com.android.org.bouncycastle.crypto.digests;

import com.android.org.bouncycastle.crypto.ExtendedDigest;
import com.android.org.bouncycastle.crypto.digests.OpenSSLDigest;
import java.security.Security;
import java.util.Locale;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class AndroidDigestFactory {
    public static final AndroidDigestFactoryBouncyCastle BC = null;
    public static final AndroidDigestFactoryOpenSSL CONSCRYPT;

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, com.android.org.bouncycastle.crypto.digests.AndroidDigestFactoryOpenSSL] */
    static {
        if (Security.getProvider("AndroidOpenSSL") != null) {
            CONSCRYPT = new Object();
        } else {
            if (!System.getProperty("java.vendor", "").toLowerCase(Locale.US).contains("android")) {
                CONSCRYPT = null;
                return;
            }
            throw new AssertionError("Provider AndroidOpenSSL must exist");
        }
    }

    public static ExtendedDigest getMD5() {
        if (CONSCRYPT != null) {
            try {
                return new OpenSSLDigest.MD5();
            } catch (Exception unused) {
            }
        }
        return new MD5Digest();
    }

    public static ExtendedDigest getSHA1() {
        if (CONSCRYPT != null) {
            try {
                return new OpenSSLDigest.SHA1();
            } catch (Exception unused) {
            }
        }
        return new SHA1Digest();
    }

    public static ExtendedDigest getSHA224() {
        if (CONSCRYPT != null) {
            try {
                return new OpenSSLDigest.SHA224();
            } catch (Exception unused) {
            }
        }
        return new SHA224Digest();
    }

    public static ExtendedDigest getSHA256() {
        if (CONSCRYPT != null) {
            try {
                return new OpenSSLDigest.SHA256();
            } catch (Exception unused) {
            }
        }
        return new SHA256Digest();
    }

    public static ExtendedDigest getSHA384() {
        if (CONSCRYPT != null) {
            try {
                return new OpenSSLDigest.SHA384();
            } catch (Exception unused) {
            }
        }
        return new SHA384Digest();
    }

    public static ExtendedDigest getSHA512() {
        if (CONSCRYPT != null) {
            try {
                return new OpenSSLDigest.SHA512();
            } catch (Exception unused) {
            }
        }
        return new SHA512Digest();
    }
}

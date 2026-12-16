package f.a0.a.p;

import android.content.pm.Signature;
import android.os.Build;
import androidx.annotation.RequiresApi;
import com.volcengine.zeus.g.c;
import com.volcengine.zeus.g.q;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;

@RequiresApi(api = 21)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c {
    public static m a(String str) {
        int[] iArr;
        RandomAccessFile randomAccessFile = null;
        Signature[] signatureArr = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                try {
                    try {
                        e.f(str, randomAccessFile2, -262969152, 1896449818);
                        try {
                            try {
                                l lVar = e.a.get(str).get(-262969152);
                                if (lVar != null) {
                                    c.C0000c b = com.volcengine.zeus.g.c.b(randomAccessFile2, lVar);
                                    Signature[] b2 = b(new Certificate[][]{b.a});
                                    c.b bVar = b.b;
                                    if (bVar != null) {
                                        int size = bVar.a.size();
                                        Signature[] signatureArr2 = new Signature[size];
                                        iArr = new int[b.b.b.size()];
                                        for (int i2 = 0; i2 < size; i2++) {
                                            signatureArr2[i2] = new Signature(b.b.a.get(i2).getEncoded());
                                            iArr[i2] = b.b.b.get(i2).intValue();
                                        }
                                        signatureArr = signatureArr2;
                                    } else {
                                        iArr = null;
                                    }
                                    m mVar = new m(b2, 3, signatureArr, iArr);
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused) {
                                    }
                                    return mVar;
                                }
                                throw new com.volcengine.zeus.g.n("findVerifiedSigner, No APK Signature Scheme v3 signature in package");
                            } catch (com.volcengine.zeus.g.n unused2) {
                                l lVar2 = e.a.get(str).get(1896449818);
                                if (lVar2 != null) {
                                    m mVar2 = new m(b(b.a(randomAccessFile2, lVar2).a));
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused3) {
                                    }
                                    return mVar2;
                                }
                                throw new com.volcengine.zeus.g.n("findVerifiedSigner, No APK Signature Scheme v2 signature in package");
                            } catch (Exception e) {
                                throw new q(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v3", e);
                            }
                        } catch (com.volcengine.zeus.g.n unused4) {
                            m a = a.a(str);
                            try {
                                randomAccessFile2.close();
                            } catch (Exception unused5) {
                            }
                            return a;
                        } catch (Exception e2) {
                            throw new q(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v2", e2);
                        }
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused6) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    throw new q(4, "Failed to collect certificates from " + str + " when findSignatureInfo at once", e3);
                }
            } catch (Exception unused7) {
                throw new q(6, "failed to read apk file, minSignatureSchemeVersion : 1, apkPath : ".concat(String.valueOf(str)));
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Signature[] b(Certificate[][] certificateArr) {
        Signature[] signatureArr = new Signature[certificateArr.length];
        for (int i2 = 0; i2 < certificateArr.length; i2++) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 21 && i3 <= 28) {
                Constructor a = f.a0.a.e.b.a.a(Signature.class, Certificate[].class);
                if (a != null) {
                    a.setAccessible(true);
                }
                if (a != null && a.isAccessible()) {
                    try {
                        signatureArr[i2] = (Signature) a.newInstance(certificateArr[i2]);
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InstantiationException e2) {
                        e2.printStackTrace();
                    } catch (InvocationTargetException e3) {
                        e3.printStackTrace();
                    }
                }
            } else {
                signatureArr[i2] = new Signature(certificateArr[i2][0].getEncoded());
            }
        }
        return signatureArr;
    }
}

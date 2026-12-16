package WV;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ps, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1697ps {
    public static C1697ps a;

    public static boolean a(PackageInfo packageInfo) {
        boolean z;
        AbstractBinderC1249is b;
        LK lk;
        LK lk2;
        ApplicationInfo applicationInfo;
        if (packageInfo != null && (("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) && ((applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 129) == 0))) {
            z = false;
        } else {
            z = true;
        }
        if (packageInfo == null) {
            return false;
        }
        try {
            if (z) {
                lk = AbstractC1377ks.c;
            } else {
                lk = AbstractC1377ks.b;
            }
            if (packageInfo == null) {
                C0047Bv c0047Bv = AbstractC0125Ev.b;
                lk2 = LK.e;
            } else {
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo != null && !signingInfo.hasMultipleSigners() && signingInfo.getSigningCertificateHistory() != null) {
                    C0021Av j = AbstractC0125Ev.j();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        j.a(signature.toByteArray());
                    }
                    lk2 = j.e();
                }
                C0047Bv c0047Bv2 = AbstractC0125Ev.b;
                lk2 = LK.e;
            }
            if (!lk2.isEmpty()) {
                C0047Bv listIterator = lk2.o().listIterator(0);
                while (listIterator.hasNext()) {
                    byte[] bArr = (byte[]) listIterator.next();
                    Iterator it = lk.iterator();
                    while (it.hasNext()) {
                        if (Arrays.equals(bArr, (byte[]) it.next())) {
                            return true;
                        }
                    }
                }
                return false;
            }
            throw new IllegalArgumentException("Unable to obtain package certificate history.");
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            if (z) {
                b = b(packageInfo, AbstractC1377ks.a);
            } else {
                b = b(packageInfo, AbstractC1377ks.a[0]);
            }
            if (b == null) {
                return false;
            }
            return true;
        }
    }

    public static AbstractBinderC1249is b(PackageInfo packageInfo, AbstractBinderC1249is... abstractBinderC1249isArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC1313js binderC1313js = new BinderC1313js(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < abstractBinderC1249isArr.length; i++) {
                if (abstractBinderC1249isArr[i].equals(binderC1313js)) {
                    return abstractBinderC1249isArr[i];
                }
            }
        }
        return null;
    }
}

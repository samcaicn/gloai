package WV;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SQ extends AbstractRunnableC2240yM {
    public final /* synthetic */ Context b;
    public final /* synthetic */ XQ c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SQ(XQ xq, C2183xT c2183xT, Context context) {
        super(c2183xT);
        this.b = context;
        this.c = xq;
    }

    @Override // WV.AbstractRunnableC2240yM
    public final void b() {
        String str;
        C2183xT c2183xT = this.c.c;
        Context context = this.b;
        GA ga = RH.a;
        int i = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && applicationInfo.enabled) {
                Signature[] signatureArr = packageInfo.signatures;
                GA ga2 = RH.a;
                if (signatureArr != null && signatureArr.length != 0) {
                    ArrayList arrayList = new ArrayList();
                    for (Signature signature : signatureArr) {
                        byte[] byteArray = signature.toByteArray();
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            messageDigest.update(byteArray);
                            str = Base64.encodeToString(messageDigest.digest(), 11);
                        } catch (NoSuchAlgorithmException unused) {
                            str = "";
                        }
                        arrayList.add(str);
                        if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(str)) {
                            String str2 = Build.TAGS;
                            if ((!str2.contains("dev-keys") && !str2.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(str)) {
                            }
                        }
                        i = packageInfo.versionCode;
                        break;
                    }
                    String a = AbstractC1915tH.a("Play Store package certs are not valid. Found these sha256 certs: [", String.join(", ", arrayList), "].");
                    Object[] objArr = new Object[0];
                    ga2.getClass();
                    if (Log.isLoggable("PlayCore", 5)) {
                        Log.w("PlayCore", GA.c(ga2.a, a, objArr));
                    }
                } else {
                    Object[] objArr2 = new Object[0];
                    ga2.getClass();
                    if (Log.isLoggable("PlayCore", 5)) {
                        Log.w("PlayCore", GA.c(ga2.a, "Play Store package is not signed -- possibly self-built package. Could not verify.", objArr2));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        c2183xT.a.n(Integer.valueOf(i));
    }
}

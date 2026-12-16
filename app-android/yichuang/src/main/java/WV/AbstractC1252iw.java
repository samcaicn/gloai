package WV;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1252iw {
    public static ComponentName a;
    public static final Object b = new Object();

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r4 != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Intent r6) {
        /*
            java.lang.String r0 = r6.getPackage()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            org.chromium.base.BuildInfo r1 = WV.AbstractC0468Sb.a
            java.lang.String r1 = r1.b
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L1c
            java.lang.String r4 = r6.getPackage()
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L1c
            r4 = r3
            goto L1d
        L1c:
            r4 = r2
        L1d:
            android.content.ComponentName r5 = r6.getComponent()
            if (r5 == 0) goto L33
            java.lang.String r5 = r5.getPackageName()
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L33
            if (r0 != 0) goto L31
            r2 = r4
            goto L36
        L31:
            r2 = r3
            goto L36
        L33:
            if (r4 == 0) goto L36
            goto L31
        L36:
            if (r2 != 0) goto L39
            return
        L39:
            java.lang.String r0 = "trusted_application_code_extra"
            android.app.PendingIntent r1 = b()
            r6.putExtra(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC1252iw.a(android.content.Intent):void");
    }

    public static PendingIntent b() {
        Intent intent = new Intent();
        Context context = AbstractC0721ah.a;
        String packageName = context.getPackageName();
        synchronized (b) {
            try {
                if (a == null) {
                    a = new ComponentName(packageName, "FakeClass");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        intent.setComponent(a);
        return PendingIntent.getActivity(context, 0, intent, 67108864);
    }

    public static Parcelable c(Intent intent, String str) {
        try {
            return intent.getParcelableExtra(str);
        } catch (Throwable unused) {
            Log.e("cr_IntentUtils", "getParcelableExtra failed on intent ".concat(String.valueOf(intent)));
            return null;
        }
    }
}

package WV;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.UserManager;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class I8 extends AbstractC2044vI {
    public final Context c;
    public final C0869d d = new C0869d(this);
    public final UserManager e;

    public I8(Context context) {
        this.c = context;
        this.e = (UserManager) context.getSystemService("user");
    }

    @Override // WV.AbstractC2044vI
    public final void a(Bundle bundle) {
        Bundle bundle2;
        if (bundle != null) {
            bundle2 = new Bundle();
            for (String str : bundle.keySet()) {
                if (str.startsWith("com.android.browser:")) {
                    bundle2.putSerializable(str.substring(20), bundle.getSerializable(str));
                }
            }
        } else {
            bundle2 = null;
        }
        super.a(bundle2);
    }

    @Override // WV.AbstractC2044vI
    public final void b() {
        Bundle bundle;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            bundle = this.e.getApplicationRestrictions(this.c.getPackageName());
            Log.i("cr_AppResProvider", "#getApplicationRestrictionsFromUserManager() ".concat(String.valueOf(bundle)));
        } catch (SecurityException e) {
            Log.i("cr_AppResProvider", "#getApplicationRestrictionsFromUserManager() " + e.getMessage());
            bundle = new Bundle();
        }
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        a(bundle);
    }
}

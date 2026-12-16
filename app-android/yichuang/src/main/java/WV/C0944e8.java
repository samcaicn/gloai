package WV;

import android.content.SharedPreferences;
import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.e8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0944e8 {
    public final SharedPreferences a;

    public C0944e8(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public static String c(String str) {
        String str2 = (String) J.N.OO(24, str);
        if (str2.isEmpty()) {
            return null;
        }
        return "AwGeolocationPermissions%".concat(str2);
    }

    public final void a(String str) {
        String c = c(str);
        if (c != null) {
            this.a.edit().putBoolean(c, true).apply();
        }
    }

    public final void b() {
        SharedPreferences sharedPreferences = this.a;
        SharedPreferences.Editor editor = null;
        for (String str : sharedPreferences.getAll().keySet()) {
            if (str.startsWith("AwGeolocationPermissions%")) {
                if (editor == null) {
                    editor = sharedPreferences.edit();
                }
                editor.remove(str);
            }
        }
        if (editor != null) {
            editor.apply();
        }
    }

    public final void d(C1425lc c1425lc) {
        HashSet hashSet = new HashSet();
        for (String str : this.a.getAll().keySet()) {
            if (str.startsWith("AwGeolocationPermissions%")) {
                hashSet.add(str.substring(25));
            }
        }
        c1425lc.getClass();
        AbstractC2163x9.b(new RunnableC1361kc(c1425lc, hashSet));
    }
}

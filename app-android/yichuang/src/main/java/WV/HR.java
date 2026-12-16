package WV;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import java.util.ArrayList;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HR {
    public static final HR e = new HR();
    public String a;
    public Integer b;
    public int c;
    public final C1403lG d = new C1403lG();

    public HR() {
        ContentResolver contentResolver = AbstractC0721ah.a.getContentResolver();
        GR gr = new GR(this, ThreadUtils.b());
        ArrayList arrayList = new ArrayList();
        arrayList.add(Settings.Secure.getUriFor("default_input_method"));
        try {
            arrayList.add(Settings.System.getUriFor("direct_writing"));
        } catch (SecurityException unused) {
        }
        if (Build.VERSION.SDK_INT >= 34) {
            arrayList.add(Settings.Secure.getUriFor("stylus_handwriting_enabled"));
        } else {
            arrayList.add(Settings.Global.getUriFor("stylus_handwriting_enabled"));
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Uri uri = (Uri) obj;
            if (uri != null) {
                contentResolver.registerContentObserver(uri, false, gr);
            }
        }
        a();
    }

    public final void a() {
        ContentResolver contentResolver = AbstractC0721ah.a.getContentResolver();
        this.a = Settings.Secure.getString(contentResolver, "default_input_method");
        try {
            this.b = Integer.valueOf(Settings.System.getInt(contentResolver, "direct_writing"));
        } catch (Settings.SettingNotFoundException | SecurityException unused) {
            this.b = null;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            this.c = Settings.Secure.getInt(contentResolver, "stylus_handwriting_enabled", 1);
        } else {
            this.c = Settings.Global.getInt(contentResolver, "stylus_handwriting_enabled", -1);
        }
    }
}

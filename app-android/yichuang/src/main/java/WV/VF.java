package WV;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VF {
    public final Bundle a;
    public IconCompat b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final CharSequence f;
    public final PendingIntent g;

    public VF(int i, String str, PendingIntent pendingIntent) {
        IconCompat a;
        if (i == 0) {
            a = null;
        } else {
            a = IconCompat.a(i);
        }
        Bundle bundle = new Bundle();
        this.d = true;
        this.b = a;
        if (a != null) {
            int i2 = a.a;
            if ((i2 == -1 ? ((Icon) a.b).getType() : i2) == 2) {
                this.e = a.b();
            }
        }
        this.f = XF.a(str);
        this.g = pendingIntent;
        this.a = bundle;
        this.c = true;
        this.d = true;
    }
}

package WV;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XF {
    public Context a;
    public ArrayList b;
    public ArrayList c;
    public ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public int h;
    public boolean i;
    public WF j;
    public boolean k;
    public Bundle l;
    public String m;
    public boolean n;
    public Notification o;
    public ArrayList p;

    public static CharSequence a(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() > 5120) {
            return str.subSequence(0, 5120);
        }
        return str;
    }

    public final void b(WF wf) {
        if (this.j != wf) {
            this.j = wf;
            if (wf.a != this) {
                wf.a = this;
                b(wf);
            }
        }
    }
}

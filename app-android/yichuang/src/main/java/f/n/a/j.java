package f.n.a;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: NavigationBarObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class j extends ContentObserver {
    public ArrayList<o> a;
    public Application b;
    public Boolean c;

    /* compiled from: NavigationBarObserver.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final j a = new j();
    }

    public static j a() {
        return b.a;
    }

    public void b(Application application) {
        this.b = application;
        int i = Build.VERSION.SDK_INT;
        if (i < 17 || application == null || application.getContentResolver() == null || this.c.booleanValue()) {
            return;
        }
        Uri uri = null;
        if (l.l()) {
            uri = Settings.Global.getUriFor("force_fsg_nav_bar");
        } else if (l.f()) {
            if (!l.i() && i >= 21) {
                uri = Settings.Global.getUriFor("navigationbar_is_min");
            } else {
                uri = Settings.System.getUriFor("navigationbar_is_min");
            }
        }
        if (uri != null) {
            this.b.getContentResolver().registerContentObserver(uri, true, this);
            this.c = Boolean.TRUE;
        }
    }

    public void c(o oVar) {
        ArrayList<o> arrayList;
        if (oVar == null || (arrayList = this.a) == null) {
            return;
        }
        arrayList.remove(oVar);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<o> arrayList;
        int i;
        super.onChange(z);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 17 || (application = this.b) == null || application.getContentResolver() == null || (arrayList = this.a) == null || arrayList.isEmpty()) {
            return;
        }
        if (l.l()) {
            i = Settings.Global.getInt(this.b.getContentResolver(), "force_fsg_nav_bar", 0);
        } else if (!l.f()) {
            i = 0;
        } else if (!l.i() && i2 >= 21) {
            i = Settings.Global.getInt(this.b.getContentResolver(), "navigationbar_is_min", 0);
        } else {
            i = Settings.System.getInt(this.b.getContentResolver(), "navigationbar_is_min", 0);
        }
        Iterator<o> it = this.a.iterator();
        while (it.hasNext()) {
            o next = it.next();
            boolean z2 = true;
            if (i == 1) {
                z2 = false;
            }
            next.a(z2);
        }
    }

    public j() {
        super(new Handler(Looper.getMainLooper()));
        this.c = Boolean.FALSE;
    }
}

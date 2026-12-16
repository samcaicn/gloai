package WV;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1812rg implements InterfaceC1820ro {
    public static final Y3 h = new C2243yP(0);
    public static final String[] i = {"key", "value"};
    public final ContentResolver a;
    public final Uri b;
    public final Runnable c;
    public volatile Map f;
    public final Object e = new Object();
    public final ArrayList g = new ArrayList();
    public final C1749qg d = new C1749qg(this);

    public C1812rg(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        this.a = contentResolver;
        this.b = uri;
        this.c = runnable;
    }

    public static synchronized void c() {
        synchronized (C1812rg.class) {
            try {
                Iterator it = ((X3) h.values()).iterator();
                while (it.hasNext()) {
                    C1812rg c1812rg = (C1812rg) it.next();
                    c1812rg.a.unregisterContentObserver(c1812rg.d);
                }
                h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C1812rg d(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C1812rg c1812rg;
        synchronized (C1812rg.class) {
            Y3 y3 = h;
            c1812rg = (C1812rg) y3.get(uri);
            if (c1812rg == null) {
                try {
                    C1812rg c1812rg2 = new C1812rg(contentResolver, uri, runnable);
                    try {
                        contentResolver.registerContentObserver(uri, false, c1812rg2.d);
                        y3.put(uri, c1812rg2);
                    } catch (SecurityException unused) {
                    }
                    c1812rg = c1812rg2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c1812rg;
    }

    @Override // WV.InterfaceC1820ro
    public final Object a(String str) {
        Map map;
        Map map2 = this.f;
        if (map2 == null) {
            synchronized (this.e) {
                try {
                    map2 = this.f;
                    if (map2 == null) {
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            try {
                                map = (Map) InterfaceC1820ro.b(new C1685pg(this));
                            } catch (SQLiteException | IllegalStateException | SecurityException e) {
                                Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e);
                                map = Collections.EMPTY_MAP;
                            }
                            this.f = map;
                            map2 = map;
                        } finally {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    }
                } finally {
                }
            }
        }
        if (map2 == null) {
            map2 = Collections.EMPTY_MAP;
        }
        return (String) map2.get(str);
    }
}

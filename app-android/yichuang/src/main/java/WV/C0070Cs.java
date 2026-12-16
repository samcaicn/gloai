package WV;

import android.content.ContentResolver;
import com.google.android.gsf.GservicesQueryCachingDelegate$QueryDelegateException;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0070Cs {
    public final AtomicBoolean a = new AtomicBoolean();
    public HashMap b = null;
    public final HashMap c = new HashMap(16, 1.0f);
    public final HashMap d = new HashMap(16, 1.0f);
    public final HashMap e = new HashMap(16, 1.0f);
    public final HashMap f = new HashMap(16, 1.0f);
    public Object g = null;
    public boolean h = false;
    public final String[] i = new String[0];
    public final C0044Bs j = new Object();

    /* JADX WARN: Type inference failed for: r1v0, types: [WV.zs, java.lang.Object] */
    public final void a(ContentResolver contentResolver, String[] strArr) {
        try {
            C0044Bs c0044Bs = this.j;
            ?? obj = new Object();
            c0044Bs.getClass();
            HashMap b = C0044Bs.b(contentResolver, strArr, obj);
            if (!b.isEmpty()) {
                Set keySet = b.keySet();
                keySet.removeAll(this.c.keySet());
                keySet.removeAll(this.d.keySet());
                keySet.removeAll(this.e.keySet());
                keySet.removeAll(this.f.keySet());
            }
            if (!b.isEmpty()) {
                if (this.b.isEmpty()) {
                    this.b = b;
                } else {
                    this.b.putAll(b);
                }
            }
            this.h = true;
        } catch (GservicesQueryCachingDelegate$QueryDelegateException unused) {
        }
    }

    public final void b(ContentResolver contentResolver) {
        HashMap hashMap = this.b;
        AtomicBoolean atomicBoolean = this.a;
        if (hashMap == null) {
            atomicBoolean.set(false);
            this.b = new HashMap(16, 1.0f);
            this.g = new Object();
            contentResolver.registerContentObserver(AbstractC2080vs.a, true, new C0018As(this));
            return;
        }
        if (atomicBoolean.getAndSet(false)) {
            this.b.clear();
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g = new Object();
            this.h = false;
        }
    }

    public final String c(ContentResolver contentResolver, String str) {
        String a;
        if (contentResolver != null) {
            synchronized (this) {
                try {
                    b(contentResolver);
                    Object obj = this.g;
                    String str2 = null;
                    if (this.b.containsKey(str)) {
                        String str3 = (String) this.b.get(str);
                        if (str3 != null) {
                            str2 = str3;
                        }
                        return str2;
                    }
                    for (String str4 : this.i) {
                        if (str.startsWith(str4)) {
                            if (!this.h) {
                                a(contentResolver, this.i);
                                if (this.b.containsKey(str)) {
                                    String str5 = (String) this.b.get(str);
                                    if (str5 != null) {
                                        str2 = str5;
                                    }
                                    return str2;
                                }
                            }
                            return null;
                        }
                    }
                    try {
                        this.j.getClass();
                        a = C0044Bs.a(contentResolver, str);
                        if (a != null && a.equals(null)) {
                            a = null;
                        }
                        synchronized (this) {
                            try {
                                if (obj == this.g) {
                                    this.b.put(str, a);
                                }
                            } finally {
                            }
                        }
                    } catch (GservicesQueryCachingDelegate$QueryDelegateException unused) {
                    }
                    if (a == null) {
                        return null;
                    }
                    return a;
                } finally {
                }
            }
        }
        throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
    }
}

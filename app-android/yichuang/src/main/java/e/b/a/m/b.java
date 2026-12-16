package e.b.a.m;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: DataObserverHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements f.d.a.b {
    public static volatile ConcurrentHashMap<String, b> b = new ConcurrentHashMap<>();
    public final CopyOnWriteArraySet<f.d.a.b> a = new CopyOnWriteArraySet<>();

    public static b c(String str) {
        b bVar = b.get(str);
        if (bVar == null) {
            synchronized (b.class) {
                bVar = new b();
                b.put(str, bVar);
            }
        }
        return bVar;
    }

    @Override // f.d.a.b
    public void a(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<f.d.a.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(z, str, str2, str3, str4, str5, str6);
        }
    }

    @Override // f.d.a.b
    public void b(String str, String str2, String str3) {
        Iterator<f.d.a.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(str, str2, str3);
        }
    }

    public void d(f.d.a.b bVar) {
        if (bVar != null) {
            this.a.add(bVar);
        }
    }
}

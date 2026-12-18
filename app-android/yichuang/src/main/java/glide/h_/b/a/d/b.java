package glide.h_.b.a.d;

import android.text.TextUtils;
import com.bytedance.framwork.core.apm.SDKMonitor;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: CacheData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public final LinkedList<i> a = new LinkedList<>();
    public final LinkedList<c> b = new LinkedList<>();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList<glide.h_.b.a.d.a> f1359c = new LinkedList<>();

    /* renamed from: d, reason: collision with root package name */
    public int f1360d = 200;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1361e;

    /* compiled from: CacheData.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ SDKMonitor a;

        public a(SDKMonitor sDKMonitor) {
            this.a = sDKMonitor;
        }

        @Override // java.lang.Runnable
        public void run() {
            LinkedList linkedList;
            LinkedList linkedList2;
            LinkedList linkedList3;
            try {
                synchronized (b.this.a) {
                    linkedList = new LinkedList(b.this.a);
                    b.this.a.clear();
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    b.this.e(this.a, (i) it.next());
                }
                synchronized (b.this.b) {
                    linkedList2 = new LinkedList(b.this.b);
                    b.this.b.clear();
                }
                Iterator it2 = linkedList2.iterator();
                while (it2.hasNext()) {
                    b.this.d(this.a, (c) it2.next());
                }
                synchronized (b.this.f1359c) {
                    linkedList3 = new LinkedList(b.this.f1359c);
                    b.this.f1359c.clear();
                }
                Iterator it3 = linkedList3.iterator();
                while (it3.hasNext()) {
                    b.this.c(this.a, (glide.h_.b.a.d.a) it3.next());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void b(SDKMonitor sDKMonitor) {
        if (this.f1361e) {
            return;
        }
        this.f1361e = true;
        glide.h_.b.a.b.i.a.a().c(new a(sDKMonitor));
    }

    public final void c(SDKMonitor sDKMonitor, glide.h_.b.a.d.a aVar) {
        if (aVar == null || TextUtils.isEmpty(aVar.a)) {
            return;
        }
        if (aVar.a.equals("api_error")) {
            sDKMonitor.monitorApiError(aVar.b, aVar.f1355c, aVar.f1356d, aVar.f1357e, aVar.f1358f, aVar.g, aVar.h);
        } else if (aVar.a.equals("api_all")) {
            sDKMonitor.monitorSLA(aVar.b, aVar.f1355c, aVar.f1356d, aVar.f1357e, aVar.f1358f, aVar.g, aVar.h);
        }
    }

    public final void d(SDKMonitor sDKMonitor, c cVar) {
        if (cVar == null) {
            return;
        }
        sDKMonitor.monitorCommonLogInternal(cVar.a, cVar.b, cVar.f1362c);
    }

    public final void e(SDKMonitor sDKMonitor, i iVar) {
        if (iVar == null || TextUtils.isEmpty(iVar.a)) {
            return;
        }
        sDKMonitor.monitorService(iVar.a, iVar.b, iVar.f1367c, iVar.f1368d, iVar.f1369e, iVar.f1370f, iVar.g);
    }

    public void f(glide.h_.b.a.d.a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.f1359c) {
            if (this.f1359c.size() > this.f1360d) {
                this.f1359c.poll();
            }
            this.f1359c.add(aVar);
        }
    }

    public void j(c cVar) {
        if (cVar == null) {
            return;
        }
        synchronized (this.b) {
            if (this.b.size() > this.f1360d) {
                this.b.poll();
            }
            this.b.add(cVar);
        }
    }

    public void k(i iVar) {
        if (iVar == null) {
            return;
        }
        synchronized (this.a) {
            if (this.a.size() > this.f1360d) {
                this.a.poll();
            }
            this.a.add(iVar);
        }
    }
}

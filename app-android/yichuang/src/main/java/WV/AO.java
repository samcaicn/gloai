package WV;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.play.core.serviceconnection.ServiceUnavailableException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AO {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final GA b;
    public boolean g;
    public final Intent h;
    public final RQ i;
    public ServiceConnectionC2306zO m;
    public InterfaceC0201Ht n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final C2050vO k = new IBinder.DeathRecipient() { // from class: WV.vO
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            AO ao = AO.this;
            int i = 0;
            ao.b.b("reportBinderDeath", new Object[0]);
            if (ao.j.get() == null) {
                ao.b.b("%s : Binder has died.", ao.c);
                ArrayList arrayList = ao.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((AbstractRunnableC2240yM) obj).a(new RemoteException(ao.c + " : Binder has died."));
                }
                arrayList.clear();
                synchronized (ao.f) {
                    ao.b();
                }
                return;
            }
            throw new ClassCastException();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final String c = "ExpressIntegrityService";
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [WV.vO] */
    public AO(Context context, GA ga, Intent intent, RQ rq) {
        this.a = context;
        this.b = ga;
        this.h = intent;
        this.i = rq;
    }

    public static void a(AO ao, WQ wq) {
        InterfaceC0201Ht interfaceC0201Ht = ao.n;
        ArrayList arrayList = ao.d;
        GA ga = ao.b;
        int i = 0;
        if (interfaceC0201Ht == null && !ao.g) {
            ga.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(wq);
            ServiceConnectionC2306zO serviceConnectionC2306zO = new ServiceConnectionC2306zO(ao);
            ao.m = serviceConnectionC2306zO;
            ao.g = true;
            if (!ao.a.bindService(ao.h, serviceConnectionC2306zO, 1)) {
                ga.b("Failed to bind to the service.", new Object[0]);
                ao.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((AbstractRunnableC2240yM) obj).a(new ServiceUnavailableException());
                }
                arrayList.clear();
                return;
            }
            return;
        }
        if (ao.g) {
            ga.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(wq);
        } else {
            wq.run();
        }
    }

    public final void b() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C2183xT) it.next()).c(new RemoteException(this.c + " : Binder has died."));
        }
        hashSet.clear();
    }

    public final void c(AbstractRunnableC2240yM abstractRunnableC2240yM) {
        Handler handler;
        HashMap hashMap = o;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    hashMap.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(abstractRunnableC2240yM);
    }

    public final void d(C2183xT c2183xT) {
        synchronized (this.f) {
            this.e.remove(c2183xT);
        }
        c(new C2178xO(0, this));
    }
}

package glide.a0.a.a;

import glide.a0.a.h;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public final CountDownLatch a;
    public Throwable b;

    /* renamed from: glide.a0.a.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class RunnableC0006a implements Runnable {
        public final /* synthetic */ b a;

        public RunnableC0006a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.a.a();
            } catch (Throwable th) {
                a.this.b = th;
            }
            a.this.a.countDown();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface b {
        void a();
    }

    public a(b[] bVarArr) {
        this.a = new CountDownLatch(bVarArr.length);
        for (b bVar : bVarArr) {
            h.f.c(new RunnableC0006a(bVar));
        }
    }

    public static void a(b... bVarArr) {
        a aVar = new a(bVarArr);
        try {
            aVar.a.await();
            Throwable th = aVar.b;
            if (th != null) {
                throw th;
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

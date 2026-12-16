package yu.yu.yu.z;

import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a implements Runnable {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        yu.yu.yu.ab.d.a(2, "thread_start");
        b bVar = this.a;
        synchronized (bVar) {
            String b = ((yu.yu.yu.ab.b) bVar.a).b();
            while (true) {
                if (b == null) {
                    break;
                }
                if (bVar.a(b)) {
                    bVar.b = 0;
                } else {
                    bVar.b++;
                }
                if (bVar.b >= yu.yu.yu.ZP.a.a) {
                    yu.yu.yu.ab.d.a(5, "report tried timeout");
                    yu.yu.yu.ab.b bVar2 = (yu.yu.yu.ab.b) bVar.a;
                    while (bVar2.e.size() > 0) {
                        bVar2.b(bVar2.e.poll());
                    }
                } else {
                    try {
                        Thread.sleep((new Random(System.currentTimeMillis()).nextInt(6) * 1000) + 2000);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    b = ((yu.yu.yu.ab.b) bVar.a).b();
                }
            }
            bVar.b = 0;
            bVar.c.getAndSet(false);
            yu.yu.yu.ab.d.a(2, "thread_end");
        }
    }
}

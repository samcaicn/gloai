package yu.yu.yu.z;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class c implements Runnable {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        yu.yu.yu.ab.d.a(3, "timer run-begin");
        yu.yu.yu.ab.b bVar = (yu.yu.yu.ab.b) ((b) this.a.a).a;
        bVar.h = false;
        new Thread(new yu.yu.yu.yu.a(bVar, false)).start();
        yu.yu.yu.ab.d.a(3, "timer run-end");
    }
}

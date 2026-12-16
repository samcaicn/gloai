package f.a.a;

import android.content.Context;
import android.util.Log;
import f.a.c.s;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n implements Runnable {
    public /* synthetic */ Context a;

    public n(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            String a = b.a(this.a, "aiMatting_fast.dataProto");
            String a2 = b.a(this.a, "aiMatting_fast.dataModel");
            String a3 = b.a(this.a, "aiMattingv6.dataProto");
            String a4 = b.a(this.a, "aiMattingv6.dataModel");
            String a5 = b.a(this.a, "aiMattingV1Full.dataProto");
            String a6 = b.a(this.a, "aiMattingV1Full.dataModel");
            String a7 = b.a(this.a, "aiMattingV2.dataProto");
            String a8 = b.a(this.a, "aiMattingV2.dataModel");
            f.a.c.n nVar = new f.a.c.n();
            Thread thread = new Thread(nVar);
            nVar.b = thread;
            thread.start();
            try {
                nVar.b.join(3000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
                s.d("CheckGpuInfoThread catch exception " + e2.getLocalizedMessage());
            }
            s.f("CheckGpuInfoThread finish  isMaybeNpu is : ".concat(f.a.c.n.f500c ? "Yes" : "No"));
            l.b(this.a, a3, a4, a5, a6, a7, a8);
            m.a(this.a, a, a2);
            g gVar = new g();
            gVar.a();
            b.a = gVar;
            Log.i("LanSongSDK", "load model finish. time consumer:" + (System.currentTimeMillis() - currentTimeMillis) + "(ms)");
        } catch (Exception e3) {
            s.e("LSOMattingAuth loadModel error. model copy error. maybe not add LanSongAISDK module", e3);
        }
        b.b();
    }
}

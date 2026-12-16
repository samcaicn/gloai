package f.c.b.k;

import android.os.Handler;
import f.c.b.k.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements Runnable {
    public final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0027a alertDialogC0027a;
        a.AlertDialogC0027a alertDialogC0027a2;
        a.AlertDialogC0027a alertDialogC0027a3;
        Handler handler;
        a.AlertDialogC0027a alertDialogC0027a4;
        boolean z;
        alertDialogC0027a = this.a.a;
        if (alertDialogC0027a == null) {
            a aVar = this.a;
            a aVar2 = this.a;
            aVar.a = new a.AlertDialogC0027a(aVar2.b);
            alertDialogC0027a4 = this.a.a;
            z = this.a.f819d;
            alertDialogC0027a4.setCancelable(z);
        }
        try {
            alertDialogC0027a2 = this.a.a;
            if (alertDialogC0027a2.isShowing()) {
                return;
            }
            alertDialogC0027a3 = this.a.a;
            alertDialogC0027a3.show();
            handler = this.a.f820e;
            handler.sendEmptyMessageDelayed(1, 15000L);
        } catch (Exception e2) {
            f.c.b.j.d.b(e2);
        }
    }
}

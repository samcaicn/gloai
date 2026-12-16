package f.c.b.k;

import android.os.Handler;
import f.c.b.k.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c implements Runnable {
    public final /* synthetic */ a a;

    public c(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0027a alertDialogC0027a;
        a.AlertDialogC0027a alertDialogC0027a2;
        Handler handler;
        a.AlertDialogC0027a alertDialogC0027a3;
        alertDialogC0027a = this.a.a;
        if (alertDialogC0027a != null) {
            alertDialogC0027a2 = this.a.a;
            if (alertDialogC0027a2.isShowing()) {
                try {
                    handler = this.a.f820e;
                    handler.removeMessages(1);
                    alertDialogC0027a3 = this.a.a;
                    alertDialogC0027a3.dismiss();
                } catch (Exception e2) {
                    f.c.b.j.d.b(e2);
                }
            }
        }
    }
}

package f.c.b.a;

import android.content.DialogInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d implements DialogInterface.OnClickListener {
    public final /* synthetic */ c a;

    public d(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.f786c.b = true;
        f.c.b.a.k.a.c("net", "SSLProceed", "1");
        this.a.b.proceed();
        dialogInterface.dismiss();
    }
}

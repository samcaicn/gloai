package f.c.b.k;

import android.content.DialogInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l implements DialogInterface.OnClickListener {
    public final /* synthetic */ k a;

    public l(k kVar) {
        this.a = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        com.alipay.sdk.widget.j.s(this.a.b, true);
        f.c.b.a.k.a.c("net", "SSLProceed", "2");
        this.a.a.proceed();
        dialogInterface.dismiss();
    }
}

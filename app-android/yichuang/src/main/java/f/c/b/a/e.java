package f.c.b.a;

import android.content.DialogInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements DialogInterface.OnClickListener {
    public final /* synthetic */ c a;

    public e(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.b.cancel();
        this.a.f786c.b = false;
        f.c.b.a.k.a.c("net", "SSLDenied", "1");
        j.c(j.f());
        this.a.a.finish();
    }
}

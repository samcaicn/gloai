package f.c.b.k;

import android.content.DialogInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m implements DialogInterface.OnClickListener {
    public final /* synthetic */ k a;

    public m(k kVar) {
        this.a = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.a.cancel();
        com.alipay.sdk.widget.j.s(this.a.b, false);
        f.c.b.a.k.a.c("net", "SSLDenied", "2");
        f.c.b.a.j.c(f.c.b.a.j.f());
        ((com.alipay.sdk.widget.g) this.a.b).a.finish();
    }
}

package f.c.b.a.k;

import android.content.Context;
import android.text.TextUtils;
import f.c.b.j.j;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public b(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        f.c.b.f.f.c cVar = new f.c.b.f.f.c();
        try {
            String c2 = j.c(this.a, "alipay_cashier_statistic_record", null);
            if (!TextUtils.isEmpty(c2) && cVar.b(this.a, c2) != null) {
                j.d(this.a, "alipay_cashier_statistic_record");
            }
        } catch (Throwable unused) {
        }
        try {
            if (TextUtils.isEmpty(this.b)) {
                return;
            }
            cVar.b(this.a, this.b);
        } catch (IOException unused2) {
            j.b(this.a, "alipay_cashier_statistic_record", this.b);
        } catch (Throwable unused3) {
        }
    }
}

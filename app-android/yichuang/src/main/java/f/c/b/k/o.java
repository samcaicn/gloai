package f.c.b.k;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o implements Runnable {
    public final /* synthetic */ View a;

    public o(n nVar, View view) {
        this.a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.setEnabled(true);
    }
}

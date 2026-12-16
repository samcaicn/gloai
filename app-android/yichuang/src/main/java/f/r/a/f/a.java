package f.r.a.f;

import android.view.View;

/* compiled from: DoubleClickListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class a implements View.OnClickListener {
    public static long a;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - a < 300) {
            a(view);
        }
        a = currentTimeMillis;
    }
}

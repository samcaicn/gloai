package glide.d_.b.w;

import android.os.HandlerThread;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class r {
    public static volatile w a;

    public static HandlerThread a() {
        if (a == null) {
            synchronized (r.class) {
                if (a == null) {
                    a = new w("default_npth_thread");
                    a.i();
                }
            }
        }
        return a.l();
    }

    public static w b() {
        if (a == null) {
            a();
        }
        return a;
    }
}

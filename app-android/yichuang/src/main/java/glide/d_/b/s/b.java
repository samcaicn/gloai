package glide.d_.b.s;

import android.content.Context;
import android.os.Handler;
import glide.d_.b.n;
import glide.d_.b.w.r;
import glide.d_.b.w.u;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b extends glide.d_.b.s.a {

    /* renamed from: d, reason: collision with root package name */
    public static Runnable f938d = new a();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            r.b().a().removeCallbacks(this);
            r.b().e(new b(r.b().a(), 0L, 30000L, n.x()));
        }
    }

    public b(Handler handler, long j, long j2, Context context) {
        super(handler, j, j2);
    }

    public static void e() {
        r.b().f(f938d, 100L);
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> map;
        try {
            map = n.b().d();
        } catch (Throwable unused) {
            map = null;
        }
        try {
            u.b().f(map, glide.d_.b.k.b.l());
        } catch (Throwable unused2) {
        }
    }
}

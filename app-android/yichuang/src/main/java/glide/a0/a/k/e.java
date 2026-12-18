package glide.a0.a.k;

import android.os.SystemClock;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.log.ZeusLogger;
import glide.a0.a.h;
import glide.a0.a.z.l;
import glide.a0.a.z.o;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            SystemClock.sleep(GlobalParam.getInstance().getDexOptDelayTime());
            e.b();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements c {
        @Override // glide.a0.a.k.e.c
        public final boolean a(String str, int i2) {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface c {
        boolean a(String str, int i2);
    }

    public static void a() {
        if (GlobalParam.getInstance().isCloseBgDex2oat()) {
            return;
        }
        if ((l.g() || l.i() || l.d()) && h.e.c(Zeus.getAppApplication())) {
            h.f.c(new a());
        }
    }

    public static synchronized void b() {
        c bVar;
        synchronized (e.class) {
            Map<String, ?> all = glide.a0.a.k.b.a(Zeus.getAppApplication()).getAll();
            if (all.size() > 0) {
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat start:" + entry.getKey());
                    if (l.i()) {
                        bVar = new com.volcengine.zeus.e.e();
                    } else if (l.g()) {
                        bVar = new d();
                    } else if (l.d()) {
                        bVar = new glide.a0.a.k.c();
                    } else {
                        bVar = new b();
                    }
                    if (bVar.a(entry.getKey(), ((Integer) entry.getValue()).intValue())) {
                        glide.a0.a.k.b.a(Zeus.getAppApplication()).edit().remove(entry.getKey()).apply();
                        ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat success:" + entry.getKey());
                        o.b().j(entry.getKey(), ((Integer) entry.getValue()).intValue(), true);
                        ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat markDexOptState:" + entry.getKey());
                    } else {
                        ZeusLogger.i(ZeusLogger.TAG_LOAD, "fullDex2oat failed:" + entry.getKey());
                    }
                }
            }
        }
    }
}

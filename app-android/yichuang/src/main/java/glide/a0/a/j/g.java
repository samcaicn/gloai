package glide.a0.a.j;

import android.app.Activity;
import com.volcengine.zeus.Zeus;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g {
    public static volatile g b;
    public final List<String> a = new CopyOnWriteArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends glide.a0.a.b {
        public a() {
        }

        @Override // glide.a0.a.b, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Iterator it = g.this.a.iterator();
            while (it.hasNext()) {
                h.b().c((String) it.next());
            }
        }
    }

    public g() {
        Zeus.getAppApplication().registerActivityLifecycleCallbacks(new a());
    }

    public static g a() {
        if (b == null) {
            synchronized (g.class) {
                if (b == null) {
                    b = new g();
                }
            }
        }
        return b;
    }
}

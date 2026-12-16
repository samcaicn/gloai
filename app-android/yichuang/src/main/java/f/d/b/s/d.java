package f.d.b.s;

import android.content.Context;
import android.os.Handler;
import f.d.b.u.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d {
    public List<a> a = new ArrayList(3);

    public d(Handler handler, Context context) {
        if (f.d.b.u.a.i(context)) {
            this.a.add(new c(handler, 0L, 15000L));
        }
    }

    public static d a(Handler handler, Context context) {
        return new d(handler, context);
    }

    public void b() {
        p.a("[ScheduleTaskManager] execute, task size=" + this.a.size());
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                it.next().a();
            } catch (Throwable unused) {
            }
        }
    }
}

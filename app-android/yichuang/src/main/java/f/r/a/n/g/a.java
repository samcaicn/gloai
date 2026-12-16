package f.r.a.n.g;

import com.luxin.yichuang.template.db.ActivityNotifyEntityDao;
import com.luxin.yichuang.template.db.entity.ActivityNotifyEntity;

/* compiled from: ActivityNotifyManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static volatile a a;

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void b(ActivityNotifyEntity activityNotifyEntity) {
        try {
            d.b().a().b().w(activityNotifyEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ActivityNotifyEntity c(long j) {
        try {
            ActivityNotifyEntityDao b = d.b().a().b();
            b.m();
            q.a.b.j.f I = b.I();
            I.p(ActivityNotifyEntityDao.Properties.Id.a(Long.valueOf(j)), new q.a.b.j.h[0]);
            return (ActivityNotifyEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void d(ActivityNotifyEntity activityNotifyEntity) {
        try {
            d.b().a().b().L(activityNotifyEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

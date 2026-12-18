package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.SuoLueTuEntityDao;
import com.luxin.yichuang.template.db.entity.SuoLueTuEntity;

/* compiled from: SuoLueTuManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class r {
    public static volatile r a;

    public static r b() {
        if (a == null) {
            synchronized (r.class) {
                if (a == null) {
                    a = new r();
                }
            }
        }
        return a;
    }

    public void a(SuoLueTuEntity suoLueTuEntity) {
        try {
            d.b().a().p().g(suoLueTuEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void c(SuoLueTuEntity suoLueTuEntity) {
        try {
            SuoLueTuEntityDao p = d.b().a().p();
            if (p.f() >= 800) {
                q.a.b.j.f I = p.I();
                I.l(new q.a.b.f[]{SuoLueTuEntityDao.Properties.CreateTime});
                I.j(1);
                SuoLueTuEntity suoLueTuEntity2 = (SuoLueTuEntity) I.o();
                if (suoLueTuEntity2 != null) {
                    p.g(suoLueTuEntity2);
                    glide.w_.a.m.e.e(suoLueTuEntity2.getSltPath());
                }
            }
            p.w(suoLueTuEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public SuoLueTuEntity d(String str) {
        try {
            q.a.b.j.f I = d.b().a().p().I();
            I.p(SuoLueTuEntityDao.Properties.SltUrl.a(str), new q.a.b.j.h[0]);
            return (SuoLueTuEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

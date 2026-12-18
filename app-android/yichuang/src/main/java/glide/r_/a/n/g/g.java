package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.FenShenEntityDao;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import java.util.List;

/* compiled from: FenShenManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g {
    public static volatile g a;

    public static g c() {
        if (a == null) {
            synchronized (g.class) {
                if (a == null) {
                    a = new g();
                }
            }
        }
        return a;
    }

    public void a(FenShenEntity fenShenEntity) {
        try {
            d.b().a().f().g(fenShenEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String b() {
        return "自定分身";
    }

    public String d() {
        return "不用分身";
    }

    public void e(FenShenEntity fenShenEntity) {
        try {
            d.b().a().f().w(fenShenEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void f(List<FenShenEntity> list) {
        try {
            d.b().a().f().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<FenShenEntity> g() {
        try {
            FenShenEntityDao f2 = d.b().a().f();
            f2.m();
            q.a.b.j.f I = f2.I();
            I.l(new q.a.b.f[]{FenShenEntityDao.Properties.Px});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public FenShenEntity h(int i) {
        try {
            q.a.b.j.f I = d.b().a().f().I();
            I.p(FenShenEntityDao.Properties.FenShenType.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            return (FenShenEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public FenShenEntity i(long j) {
        try {
            q.a.b.j.f I = d.b().a().f().I();
            I.p(FenShenEntityDao.Properties.Id.a(Long.valueOf(j)), new q.a.b.j.h[0]);
            return (FenShenEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void j(FenShenEntity fenShenEntity) {
        try {
            d.b().a().f().L(fenShenEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

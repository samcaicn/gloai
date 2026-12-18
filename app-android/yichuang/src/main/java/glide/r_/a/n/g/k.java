package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.LocusEntityDao;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import java.util.List;

/* compiled from: LocusManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class k {
    public static volatile k a;

    public static k c() {
        if (a == null) {
            synchronized (k.class) {
                if (a == null) {
                    a = new k();
                }
            }
        }
        return a;
    }

    public void a(LocusEntity locusEntity) {
        try {
            d.b().a().j().g(locusEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String b() {
        return "新增轨迹";
    }

    public String d() {
        return "不用轨迹";
    }

    public void e(LocusEntity locusEntity) {
        try {
            d.b().a().j().w(locusEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void f(List<LocusEntity> list) {
        try {
            d.b().a().j().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<LocusEntity> g() {
        try {
            LocusEntityDao j = d.b().a().j();
            j.m();
            q.a.b.j.f I = j.I();
            I.l(new q.a.b.f[]{LocusEntityDao.Properties.Px});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void h(LocusEntity locusEntity) {
        try {
            d.b().a().j().L(locusEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

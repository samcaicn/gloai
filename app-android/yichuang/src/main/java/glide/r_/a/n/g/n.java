package glide.r_.a.n.g;

import android.text.TextUtils;
import com.luxin.yichuang.template.db.PendantCustomEntityDao;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PendantManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class n {
    public static volatile n a;

    public static n c() {
        if (a == null) {
            synchronized (n.class) {
                if (a == null) {
                    a = new n();
                }
            }
        }
        return a;
    }

    public void a(PendantCustomEntity pendantCustomEntity) {
        try {
            d.b().a().l().g(pendantCustomEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b(List<PendantCustomEntity> list) {
        try {
            d.b().a().l().k(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d(PendantCustomEntity pendantCustomEntity) {
        try {
            d.b().a().l().w(pendantCustomEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void e(List<PendantCustomEntity> list) {
        try {
            d.b().a().l().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<PendantCustomEntity> f() {
        try {
            PendantCustomEntityDao l = d.b().a().l();
            l.m();
            q.a.b.j.f I = l.I();
            I.l(new q.a.b.f[]{PendantCustomEntityDao.Properties.PendantOrder});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PendantCustomEntity> g(String str) {
        try {
            PendantCustomEntityDao l = d.b().a().l();
            l.m();
            q.a.b.j.f I = l.I();
            I.l(new q.a.b.f[]{PendantCustomEntityDao.Properties.PendantOrder});
            List<PendantCustomEntity> k = I.k();
            ArrayList arrayList = new ArrayList();
            for (PendantCustomEntity pendantCustomEntity : k) {
                String pendantBgPath = pendantCustomEntity.getPendantBgPath();
                if (!TextUtils.isEmpty(pendantBgPath) && !pendantBgPath.contains(str)) {
                    arrayList.add(pendantCustomEntity);
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public PendantCustomEntity h(long j) {
        try {
            PendantCustomEntityDao l = d.b().a().l();
            l.m();
            q.a.b.j.f I = l.I();
            I.p(PendantCustomEntityDao.Properties.CreateTime.a(Long.valueOf(j)), new q.a.b.j.h[0]);
            List k = I.k();
            if (k == null || k.size() <= 0) {
                return null;
            }
            return (PendantCustomEntity) k.get(0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public PendantCustomEntity i(long j) {
        try {
            PendantCustomEntityDao l = d.b().a().l();
            l.m();
            return (PendantCustomEntity) l.A(Long.valueOf(j));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public PendantCustomEntity j(int i) {
        try {
            q.a.b.j.f I = d.b().a().l().I();
            I.p(PendantCustomEntityDao.Properties.IsCustom.a(Boolean.FALSE), new q.a.b.j.h[]{PendantCustomEntityDao.Properties.PendantId.a(Integer.valueOf(i))});
            List k = I.k();
            if (k == null || k.size() <= 0) {
                return null;
            }
            return (PendantCustomEntity) k.get(0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PendantCustomEntity> k() {
        return new ArrayList();
    }

    public void l(PendantCustomEntity pendantCustomEntity) {
        try {
            d.b().a().l().L(pendantCustomEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

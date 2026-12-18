package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.RxTsEntityDao;
import com.luxin.yichuang.template.db.entity.RxTsEntity;
import java.util.List;

/* compiled from: RxTsManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class p {
    public static volatile p a;

    public static p b() {
        if (a == null) {
            synchronized (p.class) {
                if (a == null) {
                    a = new p();
                }
            }
        }
        return a;
    }

    public void a(RxTsEntity rxTsEntity) {
        try {
            d.b().a().n().g(rxTsEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void c(List<RxTsEntity> list) {
        try {
            d.b().a().n().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<RxTsEntity> d() {
        try {
            RxTsEntityDao n = d.b().a().n();
            n.m();
            q.a.b.j.f I = n.I();
            I.l(new q.a.b.f[]{RxTsEntityDao.Properties.Px});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void e(RxTsEntity rxTsEntity) {
        try {
            d.b().a().n().L(rxTsEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

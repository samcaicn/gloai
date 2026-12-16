package f.r.a.n.g;

import com.luxin.yichuang.template.db.GameAncientEntityDao;
import com.luxin.yichuang.template.db.entity.GameAncientEntity;
import java.util.List;

/* compiled from: GameAncientManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class h {
    public static volatile h a;

    public static h b() {
        if (a == null) {
            synchronized (h.class) {
                if (a == null) {
                    a = new h();
                }
            }
        }
        return a;
    }

    public void a() {
        try {
            d.b().a().g().h();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void c(List<GameAncientEntity> list) {
        try {
            d.b().a().g().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<GameAncientEntity> d(int i) {
        try {
            GameAncientEntityDao g = d.b().a().g();
            g.m();
            q.a.b.j.f I = g.I();
            I.p(GameAncientEntityDao.Properties.AncientType.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

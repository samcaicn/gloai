package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.GameEntityDao;
import com.luxin.yichuang.template.db.entity.GameEntity;
import java.util.List;

/* compiled from: GameManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i {
    public static volatile i a;

    public static i b() {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = new i();
                }
            }
        }
        return a;
    }

    public void a(GameEntity gameEntity) {
        try {
            d.b().a().h().g(gameEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c(GameEntity gameEntity) {
        try {
            d.b().a().h().w(gameEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<GameEntity> d(int i) {
        try {
            GameEntityDao h = d.b().a().h();
            h.m();
            q.a.b.j.f I = h.I();
            I.p(GameEntityDao.Properties.GameType.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            I.n(new q.a.b.f[]{GameEntityDao.Properties.CreateTime});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

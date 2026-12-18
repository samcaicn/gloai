package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.ThemeEntityDao;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import java.util.List;

/* compiled from: ThemeManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class t {
    public static volatile t a;

    public static t a() {
        if (a == null) {
            synchronized (t.class) {
                if (a == null) {
                    a = new t();
                }
            }
        }
        return a;
    }

    public void b(ThemeEntity themeEntity) {
        try {
            d.b().a().r().w(themeEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<ThemeEntity> c() {
        try {
            ThemeEntityDao r = d.b().a().r();
            r.m();
            return r.I().k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ThemeEntity d(int i) {
        try {
            q.a.b.j.f I = d.b().a().r().I();
            I.p(ThemeEntityDao.Properties.ThemeId.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            return (ThemeEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

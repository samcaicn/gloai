package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.SoundEffectEntityDao;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import java.util.List;

/* compiled from: SoundEffectManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class q {
    public static volatile q a;

    public static q b() {
        if (a == null) {
            synchronized (q.class) {
                if (a == null) {
                    a = new q();
                }
            }
        }
        return a;
    }

    public void a(SoundEffectEntity soundEffectEntity) {
        glide.w_.a.m.a.b("bbbb", "delete");
        try {
            d.b().a().o().g(soundEffectEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c(SoundEffectEntity soundEffectEntity) {
        try {
            d.b().a().o().w(soundEffectEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void d(List<SoundEffectEntity> list) {
        try {
            d.b().a().o().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<SoundEffectEntity> e() {
        try {
            SoundEffectEntityDao o = d.b().a().o();
            o.m();
            q.a.b.j.f I = o.I();
            q.a.b.f fVar = SoundEffectEntityDao.Properties.OrderTime;
            I.p(fVar.b(-100), new q.a.b.j.h[0]);
            I.n(new q.a.b.f[]{fVar});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public SoundEffectEntity f() {
        try {
            SoundEffectEntityDao o = d.b().a().o();
            o.m();
            q.a.b.j.f I = o.I();
            I.p(SoundEffectEntityDao.Properties.OrderTime.a(-100), new q.a.b.j.h[0]);
            return (SoundEffectEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public SoundEffectEntity g(Long l) {
        try {
            SoundEffectEntityDao o = d.b().a().o();
            o.m();
            q.a.b.j.f I = o.I();
            I.p(SoundEffectEntityDao.Properties.Id.a(l), new q.a.b.j.h[0]);
            List k = I.k();
            if (k == null || k.size() <= 0) {
                return null;
            }
            return (SoundEffectEntity) k.get(0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void h(SoundEffectEntity soundEffectEntity) {
        try {
            d.b().a().o().L(soundEffectEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

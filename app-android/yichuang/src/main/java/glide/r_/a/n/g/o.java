package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.PendantNetEntityDao;
import com.luxin.yichuang.template.db.entity.PendantNetEntity;
import java.util.List;

/* compiled from: PendantNetManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class o {
    public static volatile o a;

    public static o a() {
        if (a == null) {
            synchronized (o.class) {
                if (a == null) {
                    a = new o();
                }
            }
        }
        return a;
    }

    public void b(PendantNetEntity pendantNetEntity) {
        try {
            d.b().a().m().w(pendantNetEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<PendantNetEntity> c() {
        try {
            PendantNetEntityDao m = d.b().a().m();
            m.m();
            return m.I().k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public PendantNetEntity d(int i) {
        try {
            q.a.b.j.f I = d.b().a().m().I();
            I.p(PendantNetEntityDao.Properties.PendantId.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            return (PendantNetEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

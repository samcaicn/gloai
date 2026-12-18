package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.GamePhoneEntityDao;
import com.luxin.yichuang.template.db.entity.GamePhoneEntity;
import java.util.List;

/* compiled from: GamePhoneManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class j {
    public static volatile j a;

    public static j b() {
        if (a == null) {
            synchronized (j.class) {
                if (a == null) {
                    a = new j();
                }
            }
        }
        return a;
    }

    public void a() {
        try {
            d.b().a().i().h();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void c(List<GamePhoneEntity> list) {
        try {
            d.b().a().i().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public GamePhoneEntity d(String str) {
        try {
            q.a.b.j.f I = d.b().a().i().I();
            I.p(GamePhoneEntityDao.Properties.PhoneNum.a(str), new q.a.b.j.h[0]);
            return (GamePhoneEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

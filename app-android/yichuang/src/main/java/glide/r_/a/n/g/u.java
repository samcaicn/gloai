package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.TieZhiEntityDao;
import com.luxin.yichuang.template.db.entity.TieZhiEntity;
import java.util.List;

/* compiled from: TieZhiManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class u {
    public static volatile u a;

    public static u a() {
        if (a == null) {
            synchronized (u.class) {
                if (a == null) {
                    a = new u();
                }
            }
        }
        return a;
    }

    public void b(TieZhiEntity tieZhiEntity) {
        try {
            d.b().a().s().w(tieZhiEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TieZhiEntity c() {
        try {
            TieZhiEntityDao s = d.b().a().s();
            s.m();
            List k = s.I().k();
            if (k != null && k.size() > 0) {
                return (TieZhiEntity) k.get(0);
            }
            TieZhiEntity tieZhiEntity = new TieZhiEntity();
            b(tieZhiEntity);
            return tieZhiEntity;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void d(TieZhiEntity tieZhiEntity) {
        try {
            d.b().a().s().L(tieZhiEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.YunJinEntityDao;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import java.util.List;

/* compiled from: YunJinManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class v {
    public static volatile v b;
    public int a = 14;

    public static v e() {
        if (b == null) {
            synchronized (v.class) {
                if (b == null) {
                    b = new v();
                }
            }
        }
        return b;
    }

    public void a(YunJinEntity yunJinEntity) {
        try {
            d.b().a().t().g(yunJinEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String b() {
        return "新增运镜";
    }

    public String c() {
        return "Z字运镜";
    }

    public String d() {
        return "拉近推远";
    }

    public String f() {
        return "不用运镜";
    }

    public void g(YunJinEntity yunJinEntity) {
        try {
            d.b().a().t().w(yunJinEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void h(List<YunJinEntity> list) {
        try {
            d.b().a().t().x(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<YunJinEntity> i() {
        try {
            YunJinEntityDao t = d.b().a().t();
            t.m();
            q.a.b.j.f I = t.I();
            I.l(new q.a.b.f[]{YunJinEntityDao.Properties.Px});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void j(YunJinEntity yunJinEntity) {
        try {
            d.b().a().t().L(yunJinEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

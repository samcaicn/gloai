package glide.r_.a.n.g;

import android.text.TextUtils;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.template.db.DownloadedSceneEntityDao;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import java.io.File;
import java.util.List;

/* compiled from: DownloadedSceneManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    public static volatile f a;

    public static f b() {
        if (a == null) {
            synchronized (glide.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    public DownloadedSceneEntity a(int i) {
        try {
            DownloadedSceneEntityDao e = d.b().a().e();
            e.m();
            q.a.b.j.f I = e.I();
            I.p(DownloadedSceneEntityDao.Properties.Id.a(Integer.valueOf(i)), new q.a.b.j.h[0]);
            return (DownloadedSceneEntity) I.o();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void c(DownloadedSceneEntity downloadedSceneEntity) {
        try {
            d.b().a().e().w(downloadedSceneEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean d(MaterialHotListBean.HotListBean hotListBean) {
        BgBean bgBean;
        String[] split = hotListBean.getVideoUrl().split("\\.");
        String str = hotListBean.getName() + "." + split[split.length - 1];
        StringBuilder sb = new StringBuilder();
        String str2 = glide.w_.a.b.a.f415f;
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("template_material");
        sb.append(str3);
        sb.append(str);
        File file = new File(sb.toString());
        DownloadedSceneEntity downloadedSceneEntity = null;
        if (TextUtils.isEmpty(hotListBean.getBgBeanJson())) {
            bgBean = null;
        } else {
            BgBean bgBean2 = (BgBean) glide.w_.a.m.f.b(hotListBean.getBgBeanJson(), BgBean.class);
            DownloadedSceneEntity a2 = b().a(hotListBean.getId());
            bgBean2.setBgPath((str2 + str3 + "template_material" + str3) + glide.w_.a.m.c.q(bgBean2.getDownloadUrl()));
            downloadedSceneEntity = a2;
            bgBean = bgBean2;
        }
        if (downloadedSceneEntity != null && !TextUtils.equals(hotListBean.getBgBeanJson(), downloadedSceneEntity.getBgBeanJson())) {
            downloadedSceneEntity.setBgBeanJson(hotListBean.getBgBeanJson());
            f(downloadedSceneEntity);
        }
        return (file.exists() && (file.length() > 0L ? 1 : (file.length() == 0L ? 0 : -1)) > 0) || (!TextUtils.isEmpty(hotListBean.getBgBeanJson()) && downloadedSceneEntity != null && bgBean != null && new File(bgBean.getBgPath()).exists());
    }

    public List<DownloadedSceneEntity> e() {
        try {
            DownloadedSceneEntityDao e = d.b().a().e();
            e.m();
            q.a.b.j.f I = e.I();
            I.n(new q.a.b.f[]{DownloadedSceneEntityDao.Properties.Pid});
            return I.k();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void f(DownloadedSceneEntity downloadedSceneEntity) {
        try {
            d.b().a().e().L(downloadedSceneEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

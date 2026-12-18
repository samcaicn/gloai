package glide.r_.a.n.g;

import com.luxin.yichuang.template.db.DownloadForegroundEntityDao;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import java.util.List;

/* compiled from: DownloadForegroundManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    public static volatile e a;

    public static e b() {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e();
                }
            }
        }
        return a;
    }

    public DownloadForegroundEntity a(long j) {
        try {
            DownloadForegroundEntityDao d = d.b().a().d();
            d.m();
            q.a.b.j.f I = d.I();
            I.p(DownloadForegroundEntityDao.Properties.Service_id.a(Long.valueOf(j)), new q.a.b.j.h[0]);
            return (DownloadForegroundEntity) I.o();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void c(DownloadForegroundEntity downloadForegroundEntity) {
        try {
            d.b().a().d().w(downloadForegroundEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<DownloadForegroundEntity> d() {
        try {
            DownloadForegroundEntityDao d = d.b().a().d();
            d.m();
            q.a.b.j.f I = d.I();
            I.n(new q.a.b.f[]{DownloadForegroundEntityDao.Properties.Id});
            return I.k();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

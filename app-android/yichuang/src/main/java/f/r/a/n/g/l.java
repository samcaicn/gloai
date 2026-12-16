package f.r.a.n.g;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.luxin.yichuang.template.db.ActivityNotifyEntityDao;
import com.luxin.yichuang.template.db.ClockEntityDao;
import com.luxin.yichuang.template.db.DownloadForegroundEntityDao;
import com.luxin.yichuang.template.db.DownloadedSceneEntityDao;
import com.luxin.yichuang.template.db.FenShenEntityDao;
import com.luxin.yichuang.template.db.GameAncientEntityDao;
import com.luxin.yichuang.template.db.GameEntityDao;
import com.luxin.yichuang.template.db.GamePhoneEntityDao;
import com.luxin.yichuang.template.db.LocusEntityDao;
import com.luxin.yichuang.template.db.PendantClassifyEntityDao;
import com.luxin.yichuang.template.db.PendantCustomEntityDao;
import com.luxin.yichuang.template.db.ProspectEntityDao;
import com.luxin.yichuang.template.db.RxTsEntityDao;
import com.luxin.yichuang.template.db.SoundEffectEntityDao;
import com.luxin.yichuang.template.db.SuoLueTuEntityDao;
import com.luxin.yichuang.template.db.TemplateEntityDao;
import com.luxin.yichuang.template.db.ThemeEntityDao;
import com.luxin.yichuang.template.db.TieZhiEntityDao;
import com.luxin.yichuang.template.db.YunJinEntityDao;
import f.l.b.a.a.a;
import f.r.a.n.f.a;

/* compiled from: MySQLiteOpenHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class l extends a.AbstractC0196a {

    /* compiled from: MySQLiteOpenHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements a.a {
        public a(l lVar) {
        }

        public void a(q.a.b.g.a aVar, boolean z) {
            f.r.a.n.f.a.b(aVar, z);
            f.w.a.m.a.b("bbbb", "createAllTables");
        }

        public void b(q.a.b.g.a aVar, boolean z) {
            f.r.a.n.f.a.c(aVar, z);
            f.w.a.m.a.b("bbbb", "onDropAllTables");
        }
    }

    public l(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
        super(context, str, cursorFactory);
    }

    public void d(q.a.b.g.a aVar, int i, int i2) {
        f.w.a.m.a.b("bbbb", "oldVersion:" + i + ",newVersion:" + i2);
        q.a.a.c.c().l(new f.r.a.d.t(i, i2));
        f.l.b.a.a.a.g(aVar, new a(this), new Class[]{ActivityNotifyEntityDao.class, TemplateEntityDao.class, PendantCustomEntityDao.class, ProspectEntityDao.class, DownloadedSceneEntityDao.class, SoundEffectEntityDao.class, PendantClassifyEntityDao.class, ThemeEntityDao.class, DownloadForegroundEntityDao.class, TieZhiEntityDao.class, YunJinEntityDao.class, FenShenEntityDao.class, ClockEntityDao.class, GameEntityDao.class, GamePhoneEntityDao.class, GameAncientEntityDao.class, RxTsEntityDao.class, LocusEntityDao.class, SuoLueTuEntityDao.class});
    }
}

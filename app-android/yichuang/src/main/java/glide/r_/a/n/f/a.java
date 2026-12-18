package glide.r_.a.n.f;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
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
import com.luxin.yichuang.template.db.PendantNetEntityDao;
import com.luxin.yichuang.template.db.ProspectEntityDao;
import com.luxin.yichuang.template.db.RxTsEntityDao;
import com.luxin.yichuang.template.db.SoundEffectEntityDao;
import com.luxin.yichuang.template.db.SuoLueTuEntityDao;
import com.luxin.yichuang.template.db.TemplateEntityDao;
import com.luxin.yichuang.template.db.ThemeEntityDao;
import com.luxin.yichuang.template.db.TieZhiEntityDao;
import com.luxin.yichuang.template.db.YunJinEntityDao;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import q.a.b.g.f;

/* compiled from: DaoMaster.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends q.a.b.b {

    /* compiled from: DaoMaster.java */
    /* renamed from: glide.r_.a.n.f.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static abstract class AbstractC0196a extends q.a.b.g.b {
        public AbstractC0196a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 15);
        }

        public void a(q.a.b.g.a aVar) {
            Log.i("greenDAO", "Creating tables for schema version 15");
            a.b(aVar, false);
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this((q.a.b.g.a) new f(sQLiteDatabase));
    }

    public a(q.a.b.g.a aVar) {
        super(aVar, 15);
        a(ActivityNotifyEntityDao.class);
        a(ClockEntityDao.class);
        a(DownloadForegroundEntityDao.class);
        a(DownloadedSceneEntityDao.class);
        a(FenShenEntityDao.class);
        a(GameAncientEntityDao.class);
        a(GameEntityDao.class);
        a(GamePhoneEntityDao.class);
        a(LocusEntityDao.class);
        a(PendantClassifyEntityDao.class);
        a(PendantCustomEntityDao.class);
        a(PendantNetEntityDao.class);
        a(ProspectEntityDao.class);
        a(RxTsEntityDao.class);
        a(SoundEffectEntityDao.class);
        a(SuoLueTuEntityDao.class);
        a(TemplateEntityDao.class);
        a(ThemeEntityDao.class);
        a(TieZhiEntityDao.class);
        a(YunJinEntityDao.class);
    }

    public static void b(q.a.b.g.a aVar, boolean z) {
        ActivityNotifyEntityDao.S(aVar, z);
        ClockEntityDao.S(aVar, z);
        DownloadForegroundEntityDao.S(aVar, z);
        DownloadedSceneEntityDao.S(aVar, z);
        FenShenEntityDao.S(aVar, z);
        GameAncientEntityDao.S(aVar, z);
        GameEntityDao.S(aVar, z);
        GamePhoneEntityDao.S(aVar, z);
        LocusEntityDao.S(aVar, z);
        PendantClassifyEntityDao.S(aVar, z);
        PendantCustomEntityDao.S(aVar, z);
        PendantNetEntityDao.S(aVar, z);
        ProspectEntityDao.S(aVar, z);
        RxTsEntityDao.S(aVar, z);
        SoundEffectEntityDao.S(aVar, z);
        SuoLueTuEntityDao.S(aVar, z);
        TemplateEntityDao.S(aVar, z);
        ThemeEntityDao.S(aVar, z);
        TieZhiEntityDao.S(aVar, z);
        YunJinEntityDao.S(aVar, z);
    }

    public static void c(q.a.b.g.a aVar, boolean z) {
        ActivityNotifyEntityDao.T(aVar, z);
        ClockEntityDao.T(aVar, z);
        DownloadForegroundEntityDao.T(aVar, z);
        DownloadedSceneEntityDao.T(aVar, z);
        FenShenEntityDao.T(aVar, z);
        GameAncientEntityDao.T(aVar, z);
        GameEntityDao.T(aVar, z);
        GamePhoneEntityDao.T(aVar, z);
        LocusEntityDao.T(aVar, z);
        PendantClassifyEntityDao.T(aVar, z);
        PendantCustomEntityDao.T(aVar, z);
        PendantNetEntityDao.T(aVar, z);
        ProspectEntityDao.T(aVar, z);
        RxTsEntityDao.T(aVar, z);
        SoundEffectEntityDao.T(aVar, z);
        SuoLueTuEntityDao.T(aVar, z);
        TemplateEntityDao.T(aVar, z);
        ThemeEntityDao.T(aVar, z);
        TieZhiEntityDao.T(aVar, z);
        YunJinEntityDao.T(aVar, z);
    }

    public b d() {
        return new b(((q.a.b.b) this).a, IdentityScopeType.Session, ((q.a.b.b) this).b);
    }
}

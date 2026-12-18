package glide.r_.a.n.f;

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
import com.luxin.yichuang.template.db.entity.ActivityNotifyEntity;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import com.luxin.yichuang.template.db.entity.GameAncientEntity;
import com.luxin.yichuang.template.db.entity.GameEntity;
import com.luxin.yichuang.template.db.entity.GamePhoneEntity;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.PendantNetEntity;
import com.luxin.yichuang.template.db.entity.ProspectEntity;
import com.luxin.yichuang.template.db.entity.RxTsEntity;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.luxin.yichuang.template.db.entity.SuoLueTuEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.template.db.entity.TieZhiEntity;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import java.util.Map;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import q.a.b.c;

/* compiled from: DaoSession.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b extends c {
    public final FenShenEntityDao A;
    public final GameAncientEntityDao B;
    public final GameEntityDao C;
    public final GamePhoneEntityDao D;
    public final LocusEntityDao E;
    public final PendantClassifyEntityDao F;
    public final PendantCustomEntityDao G;
    public final PendantNetEntityDao H;
    public final ProspectEntityDao I;

    /* renamed from: J, reason: collision with root package name */
    public final RxTsEntityDao f80474J;
    public final SoundEffectEntityDao K;
    public final SuoLueTuEntityDao L;
    public final TemplateEntityDao M;
    public final ThemeEntityDao N;
    public final TieZhiEntityDao O;
    public final YunJinEntityDao P;

    /* renamed from: c, reason: collision with root package name */
    public final q.a.b.i.a f80475c;

    /* renamed from: d, reason: collision with root package name */
    public final q.a.b.i.a f80476d;

    /* renamed from: e, reason: collision with root package name */
    public final q.a.b.i.a f80477e;

    /* renamed from: f, reason: collision with root package name */
    public final q.a.b.i.a f80478f;

    /* renamed from: g, reason: collision with root package name */
    public final q.a.b.i.a f80479g;

    /* renamed from: h, reason: collision with root package name */
    public final q.a.b.i.a f80480h;

    /* renamed from: i, reason: collision with root package name */
    public final q.a.b.i.a f80481i;

    /* renamed from: j, reason: collision with root package name */
    public final q.a.b.i.a f80482j;

    /* renamed from: k, reason: collision with root package name */
    public final q.a.b.i.a f80483k;

    /* renamed from: l, reason: collision with root package name */
    public final q.a.b.i.a f80484l;

    /* renamed from: m, reason: collision with root package name */
    public final q.a.b.i.a f80485m;

    /* renamed from: n, reason: collision with root package name */
    public final q.a.b.i.a f80486n;

    /* renamed from: o, reason: collision with root package name */
    public final q.a.b.i.a f80487o;

    /* renamed from: p, reason: collision with root package name */
    public final q.a.b.i.a f80488p;

    /* renamed from: q, reason: collision with root package name */
    public final q.a.b.i.a f80489q;

    /* renamed from: r, reason: collision with root package name */
    public final q.a.b.i.a f80490r;

    /* renamed from: s, reason: collision with root package name */
    public final q.a.b.i.a f80491s;

    /* renamed from: t, reason: collision with root package name */
    public final q.a.b.i.a f80492t;
    public final q.a.b.i.a u;
    public final q.a.b.i.a v;
    public final ActivityNotifyEntityDao w;
    public final ClockEntityDao x;
    public final DownloadForegroundEntityDao y;
    public final DownloadedSceneEntityDao z;

    public b(q.a.b.g.a aVar, IdentityScopeType identityScopeType, Map<Class<? extends q.a.b.a<?, ?>>, q.a.b.i.a> map) {
        super(aVar);
        q.a.b.i.a clone = map.get(ActivityNotifyEntityDao.class).clone();
        this.f80475c = clone;
        clone.d(identityScopeType);
        q.a.b.i.a clone2 = map.get(ClockEntityDao.class).clone();
        this.f80476d = clone2;
        clone2.d(identityScopeType);
        q.a.b.i.a clone3 = map.get(DownloadForegroundEntityDao.class).clone();
        this.f80477e = clone3;
        clone3.d(identityScopeType);
        q.a.b.i.a clone4 = map.get(DownloadedSceneEntityDao.class).clone();
        this.f80478f = clone4;
        clone4.d(identityScopeType);
        q.a.b.i.a clone5 = map.get(FenShenEntityDao.class).clone();
        this.f80479g = clone5;
        clone5.d(identityScopeType);
        q.a.b.i.a clone6 = map.get(GameAncientEntityDao.class).clone();
        this.f80480h = clone6;
        clone6.d(identityScopeType);
        q.a.b.i.a clone7 = map.get(GameEntityDao.class).clone();
        this.f80481i = clone7;
        clone7.d(identityScopeType);
        q.a.b.i.a clone8 = map.get(GamePhoneEntityDao.class).clone();
        this.f80482j = clone8;
        clone8.d(identityScopeType);
        q.a.b.i.a clone9 = map.get(LocusEntityDao.class).clone();
        this.f80483k = clone9;
        clone9.d(identityScopeType);
        q.a.b.i.a clone10 = map.get(PendantClassifyEntityDao.class).clone();
        this.f80484l = clone10;
        clone10.d(identityScopeType);
        q.a.b.i.a clone11 = map.get(PendantCustomEntityDao.class).clone();
        this.f80485m = clone11;
        clone11.d(identityScopeType);
        q.a.b.i.a clone12 = map.get(PendantNetEntityDao.class).clone();
        this.f80486n = clone12;
        clone12.d(identityScopeType);
        q.a.b.i.a clone13 = map.get(ProspectEntityDao.class).clone();
        this.f80487o = clone13;
        clone13.d(identityScopeType);
        q.a.b.i.a clone14 = map.get(RxTsEntityDao.class).clone();
        this.f80488p = clone14;
        clone14.d(identityScopeType);
        q.a.b.i.a clone15 = map.get(SoundEffectEntityDao.class).clone();
        this.f80489q = clone15;
        clone15.d(identityScopeType);
        q.a.b.i.a clone16 = map.get(SuoLueTuEntityDao.class).clone();
        this.f80490r = clone16;
        clone16.d(identityScopeType);
        q.a.b.i.a clone17 = map.get(TemplateEntityDao.class).clone();
        this.f80491s = clone17;
        clone17.d(identityScopeType);
        q.a.b.i.a clone18 = map.get(ThemeEntityDao.class).clone();
        this.f80492t = clone18;
        clone18.d(identityScopeType);
        q.a.b.i.a clone19 = map.get(TieZhiEntityDao.class).clone();
        this.u = clone19;
        clone19.d(identityScopeType);
        q.a.b.i.a clone20 = map.get(YunJinEntityDao.class).clone();
        this.v = clone20;
        clone20.d(identityScopeType);
        ActivityNotifyEntityDao activityNotifyEntityDao = new ActivityNotifyEntityDao(clone, this);
        this.w = activityNotifyEntityDao;
        ClockEntityDao clockEntityDao = new ClockEntityDao(clone2, this);
        this.x = clockEntityDao;
        DownloadForegroundEntityDao downloadForegroundEntityDao = new DownloadForegroundEntityDao(clone3, this);
        this.y = downloadForegroundEntityDao;
        DownloadedSceneEntityDao downloadedSceneEntityDao = new DownloadedSceneEntityDao(clone4, this);
        this.z = downloadedSceneEntityDao;
        FenShenEntityDao fenShenEntityDao = new FenShenEntityDao(clone5, this);
        this.A = fenShenEntityDao;
        GameAncientEntityDao gameAncientEntityDao = new GameAncientEntityDao(clone6, this);
        this.B = gameAncientEntityDao;
        GameEntityDao gameEntityDao = new GameEntityDao(clone7, this);
        this.C = gameEntityDao;
        GamePhoneEntityDao gamePhoneEntityDao = new GamePhoneEntityDao(clone8, this);
        this.D = gamePhoneEntityDao;
        LocusEntityDao locusEntityDao = new LocusEntityDao(clone9, this);
        this.E = locusEntityDao;
        PendantClassifyEntityDao pendantClassifyEntityDao = new PendantClassifyEntityDao(clone10, this);
        this.F = pendantClassifyEntityDao;
        PendantCustomEntityDao pendantCustomEntityDao = new PendantCustomEntityDao(clone11, this);
        this.G = pendantCustomEntityDao;
        PendantNetEntityDao pendantNetEntityDao = new PendantNetEntityDao(clone12, this);
        this.H = pendantNetEntityDao;
        ProspectEntityDao prospectEntityDao = new ProspectEntityDao(clone13, this);
        this.I = prospectEntityDao;
        RxTsEntityDao rxTsEntityDao = new RxTsEntityDao(clone14, this);
        this.f80474J = rxTsEntityDao;
        SoundEffectEntityDao soundEffectEntityDao = new SoundEffectEntityDao(clone15, this);
        this.K = soundEffectEntityDao;
        SuoLueTuEntityDao suoLueTuEntityDao = new SuoLueTuEntityDao(clone16, this);
        this.L = suoLueTuEntityDao;
        TemplateEntityDao templateEntityDao = new TemplateEntityDao(clone17, this);
        this.M = templateEntityDao;
        ThemeEntityDao themeEntityDao = new ThemeEntityDao(clone18, this);
        this.N = themeEntityDao;
        TieZhiEntityDao tieZhiEntityDao = new TieZhiEntityDao(clone19, this);
        this.O = tieZhiEntityDao;
        YunJinEntityDao yunJinEntityDao = new YunJinEntityDao(clone20, this);
        this.P = yunJinEntityDao;
        a(ActivityNotifyEntity.class, activityNotifyEntityDao);
        a(ClockEntity.class, clockEntityDao);
        a(DownloadForegroundEntity.class, downloadForegroundEntityDao);
        a(DownloadedSceneEntity.class, downloadedSceneEntityDao);
        a(FenShenEntity.class, fenShenEntityDao);
        a(GameAncientEntity.class, gameAncientEntityDao);
        a(GameEntity.class, gameEntityDao);
        a(GamePhoneEntity.class, gamePhoneEntityDao);
        a(LocusEntity.class, locusEntityDao);
        a(PendantClassifyEntity.class, pendantClassifyEntityDao);
        a(PendantCustomEntity.class, pendantCustomEntityDao);
        a(PendantNetEntity.class, pendantNetEntityDao);
        a(ProspectEntity.class, prospectEntityDao);
        a(RxTsEntity.class, rxTsEntityDao);
        a(SoundEffectEntity.class, soundEffectEntityDao);
        a(SuoLueTuEntity.class, suoLueTuEntityDao);
        a(TemplateEntity.class, templateEntityDao);
        a(ThemeEntity.class, themeEntityDao);
        a(TieZhiEntity.class, tieZhiEntityDao);
        a(YunJinEntity.class, yunJinEntityDao);
    }

    public ActivityNotifyEntityDao b() {
        return this.w;
    }

    public ClockEntityDao c() {
        return this.x;
    }

    public DownloadForegroundEntityDao d() {
        return this.y;
    }

    public DownloadedSceneEntityDao e() {
        return this.z;
    }

    public FenShenEntityDao f() {
        return this.A;
    }

    public GameAncientEntityDao g() {
        return this.B;
    }

    public GameEntityDao h() {
        return this.C;
    }

    public GamePhoneEntityDao i() {
        return this.D;
    }

    public LocusEntityDao j() {
        return this.E;
    }

    public PendantClassifyEntityDao k() {
        return this.F;
    }

    public PendantCustomEntityDao l() {
        return this.G;
    }

    public PendantNetEntityDao m() {
        return this.H;
    }

    public RxTsEntityDao n() {
        return this.f80474J;
    }

    public SoundEffectEntityDao o() {
        return this.K;
    }

    public SuoLueTuEntityDao p() {
        return this.L;
    }

    public TemplateEntityDao q() {
        return this.M;
    }

    public ThemeEntityDao r() {
        return this.N;
    }

    public TieZhiEntityDao s() {
        return this.O;
    }

    public YunJinEntityDao t() {
        return this.P;
    }
}

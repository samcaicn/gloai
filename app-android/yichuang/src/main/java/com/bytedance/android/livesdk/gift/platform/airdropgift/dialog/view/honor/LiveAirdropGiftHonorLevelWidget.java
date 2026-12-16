package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.base.model.user.m;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorLevelWidget;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorProgressView;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftCoreStrategy;
import com.bytedance.android.livesdk.gift.platform.core.api.GradeApi;
import com.bytedance.android.livesdk.gift.platform.core.model.PrivilegeEntranceInfo;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.model.LiveHonorLevelSettings;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.n;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveAirdropGiftHonorLevelWidget extends LiveWidget {
    private m a;
    private TextView b;
    private LiveAirdropGiftHonorProgressView c;
    private TextView d;
    private TextView e;
    private TextView g;
    private HSImageView h;
    private View i;
    private LiveHonorLevelSettings j;
    private Disposable k;
    private Handler l;
    private ValueAnimator m;
    private ValueAnimator n;
    private View o;
    private c p;
    private boolean q;
    private User r;
    private Room s;
    private PrivilegeEntranceInfo t;
    private float w;
    private i x;
    private ILiveAirdropGiftHonorLevelResInterpolator y;
    private j z;
    private boolean f = false;
    private final CompositeDisposable u = new CompositeDisposable();
    private boolean v = false;

    public LiveAirdropGiftHonorLevelWidget() {
    }

    public LiveAirdropGiftHonorLevelWidget(i iVar) {
        this.x = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(int i) {
        float f = i;
        this.w = f;
        if (i <= 0 || this.a == null || this.f) {
            m mVar = this.a;
            if (mVar != null) {
                a(mVar.g());
                return;
            }
            return;
        }
        this.c.a(f / a(this.a.h(), this.a.i()));
        a(true);
        this.d.setText("+" + i);
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = ((y) ZeusTransformUtils.preCheckCast(Observable.just(1).delay(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$gQgHl75ZBCXL7usuWYaieM7xv-o
            public final void accept(Object obj) {
                LiveAirdropGiftHonorLevelWidget.this.a((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) throws Exception {
        if (this.a != null) {
            if (h()) {
                a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            } else {
                a(this.a.g());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.c.a();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.a != null) {
            if (h()) {
                a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            } else {
                a(this.a.g());
            }
        }
    }

    public int getLayoutId() {
        if (this.y == null) {
            this.y = (ILiveAirdropGiftHonorLevelResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveAirdropGiftHonorLevelResInterpolator.class), ILiveAirdropGiftHonorLevelResInterpolator.class, "com.byted.broadcast.lite");
        }
        return this.y.i();
    }

    public void onCreate() {
        m userHonor;
        super.onCreate();
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            this.q = true;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
            this.r = user;
            if (user != null) {
                userHonor = user.getUserHonor();
            }
            userHonor = null;
        } else {
            if (this.q) {
                userHonor = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getUserHonor();
            }
            userHonor = null;
        }
        if (ZeusTransformUtils.instanceOf(userHonor, m.class)) {
            this.a = (m) ZeusTransformUtils.preCheckCast(userHonor, m.class, "com.byted.broadcast.lite");
        }
        this.l = new Handler(Looper.getMainLooper());
        this.j = (LiveHonorLevelSettings) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_HONOR_LEVEL_SETTINGS_SETTING_KEY.getValue(), LiveHonorLevelSettings.class, "com.byted.broadcast.lite");
        this.s = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        b();
        i iVar = this.x;
        if (iVar != null) {
            iVar.a((LifecycleOwner) this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$n8V13yH5btrV9SgEXDv6CDdrFIY
                public final void onChanged(Object obj) {
                    LiveAirdropGiftHonorLevelWidget.this.a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c) obj);
                }
            });
            this.o.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
        if (cVar == null) {
            return;
        }
        int a = cVar.a();
        if (a == 1) {
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) null);
        } else if (a == 2) {
            a(cVar.b());
            return;
        }
        if (this.z != cVar.h()) {
            a(cVar.h());
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                e();
            } else {
                ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().j().subscribe(new g());
            }
            this.z = cVar.h();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r5) {
        /*
            r4 = this;
            android.os.Handler r0 = r4.l
            if (r0 != 0) goto L5
            return
        L5:
            if (r5 != 0) goto L10
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$E3rxhKInE3If1YAcpAdrp-T2rUs r5 = new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$E3rxhKInE3If1YAcpAdrp-T2rUs
            r5.<init>()
            r0.post(r5)
            return
        L10:
            java.lang.Object r0 = r5.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.c> r1 = com.bytedance.android.livesdk.gift.model.c.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r1)
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            if (r0 == 0) goto L33
            java.lang.Object r5 = r5.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.c> r0 = com.bytedance.android.livesdk.gift.model.c.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            com.bytedance.android.livesdk.gift.model.c r5 = (com.bytedance.android.livesdk.gift.model.c) r5
            if (r5 == 0) goto L50
            int r5 = r5.e()
        L31:
            r2 = r5
            goto L50
        L33:
            java.lang.Object r0 = r5.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r3 = com.bytedance.android.livesdk.gift.model.Prop.class
            boolean r0 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r3)
            if (r0 == 0) goto L50
            java.lang.Object r5 = r5.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r0 = com.bytedance.android.livesdk.gift.model.Prop.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            com.bytedance.android.livesdk.gift.model.Prop r5 = (com.bytedance.android.livesdk.gift.model.Prop) r5
            if (r5 == 0) goto L50
            int r5 = r5.diamond
            goto L31
        L50:
            if (r2 <= 0) goto L5d
            android.os.Handler r5 = r4.l
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$ce611hsUnt3p_BbxJyMoTbEVVrY r0 = new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$ce611hsUnt3p_BbxJyMoTbEVVrY
            r0.<init>()
            r5.post(r0)
            goto L67
        L5d:
            android.os.Handler r5 = r4.l
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$E3rxhKInE3If1YAcpAdrp-T2rUs r0 = new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$E3rxhKInE3If1YAcpAdrp-T2rUs
            r0.<init>()
            r5.post(r0)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorLevelWidget.a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b):void");
    }

    private void a(final j jVar) {
        Handler handler = this.l;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$oFfGOPaoc_bCsu--qA986_DA8rQ
            @Override // java.lang.Runnable
            public final void run() {
                LiveAirdropGiftHonorLevelWidget.this.b(jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(j jVar) {
        if (jVar == null || jVar.b == null || jVar.b.getPieces() == null) {
            return;
        }
        Iterator it = jVar.b.getPieces().iterator();
        while (it.hasNext()) {
            TextPiece textPiece = (TextPiece) ZeusTransformUtils.preCheckCast(it.next(), TextPiece.class, "com.byted.broadcast.lite");
            if (textPiece != null && textPiece.getUserValue() != null && textPiece.getUserValue().getUser() != null && textPiece.getUserValue().getUser().getUserHonor() != null) {
                a(textPiece.getUserValue().getUser().getUserHonor(), false);
            }
        }
    }

    private void b() {
        this.b = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(this.y.a()), TextView.class, "com.byted.broadcast.lite");
        f();
        c();
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$pr2pbFWAgdb9b_lIVfYD5h8AJQs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAirdropGiftHonorLevelWidget.this.a(view);
            }
        });
        this.i = this.containerView.findViewById(this.y.b());
        this.g = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.y.c()), TextView.class, "com.byted.broadcast.lite");
        this.c = (LiveAirdropGiftHonorProgressView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.y.d()), LiveAirdropGiftHonorProgressView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.y.e()), TextView.class, "com.byted.broadcast.lite");
        this.h = (HSImageView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.y.f()), HSImageView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.y.g()), TextView.class, "com.byted.broadcast.lite");
        this.o = this.containerView.findViewById(this.y.h());
        this.d.setAlpha(0.6f);
        this.c.setProgressAnimatorFinishCallBack(new LiveAirdropGiftHonorProgressView.a() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$jLFLjn1GxokpPv6EvfDROnnFviQ
            @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorProgressView.a
            public final void callback(float f) {
                LiveAirdropGiftHonorLevelWidget.this.a(f);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().l().observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$g4KIMEOqRT0sELLfOdm3laXrvzY
            public final void accept(Object obj) {
                LiveAirdropGiftHonorLevelWidget.this.a((h) obj);
            }
        });
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            e();
        } else if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().j().subscribe(new g());
            this.q = true;
        }
        a(this.a, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f) {
        m mVar;
        if (f >= 1.0f || (mVar = this.a) == null) {
            return;
        }
        a(mVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar) throws Exception {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (this.q) {
                return;
            }
            e();
            return;
        }
        a((hVar2 == null || !ZeusTransformUtils.instanceOf(hVar2.getUserHonor(), m.class)) ? null : (m) ZeusTransformUtils.preCheckCast(hVar2.getUserHonor(), m.class, "com.byted.broadcast.lite"), false);
    }

    private void c() {
        this.u.add(((GradeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GradeApi.class), GradeApi.class, "com.byted.broadcast.lite")).privilegeEntrance(Long.valueOf(this.s.getId()), 0, "").compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$vyOwLXrPtqovdTYc4uAwqC2fVac
            public final void accept(Object obj) {
                LiveAirdropGiftHonorLevelWidget.this.a((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$1bePlt0195gr7921oO3LruX2trs
            public final void accept(Object obj) {
                LiveAirdropGiftHonorLevelWidget.this.a((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) throws Exception {
        PrivilegeEntranceInfo privilegeEntranceInfo = (PrivilegeEntranceInfo) ZeusTransformUtils.preCheckCast(dVar.data, PrivilegeEntranceInfo.class, "com.byted.broadcast.lite");
        this.t = privilegeEntranceInfo;
        if (privilegeEntranceInfo == null || privilegeEntranceInfo.getUrl() == null) {
            return;
        }
        this.v = true;
        a(this.a, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        this.t = null;
        this.v = false;
    }

    private void d() {
        if (this.s == null) {
            return;
        }
        String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user() != null ? ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b() : "";
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", b);
        com.bytedance.android.livesdk.u.h.a().a("privilege_click", hashMap, new Object[]{new s(), Room.class});
        HashMap hashMap2 = new HashMap();
        PrivilegeEntranceInfo privilegeEntranceInfo = this.t;
        if (privilegeEntranceInfo != null) {
            hashMap2.put("privilege_from", String.valueOf(privilegeEntranceInfo.getEntranceType()));
        }
        String uri = Uri.parse("").buildUpon().appendQueryParameter("com.ss.android.ugc.live.intent.extra.ROOM_ID", String.valueOf(this.s.getId())).appendQueryParameter("com.ss.android.ugc.live.intent.extra.REQUEST_ID", this.s.getRequestId()).appendQueryParameter("com.ss.android.ugc.live.intent.extra.LOG_PB", this.s.getLog_pb()).appendQueryParameter("user_id", b).appendQueryParameter("request_page", "privilege_click").appendQueryParameter("privilege_from", (String) ZeusTransformUtils.preCheckCast(hashMap2.get("privilege_from"), String.class, "com.byted.broadcast.lite")).build().toString();
        com.bytedance.android.livesdk.u.h.a().a("livesdk_limitedprivilege_entrance_click", hashMap2, new Object[0]);
        ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(this.context, uri);
    }

    private void e() {
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user() == null || !((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            return;
        }
        this.q = true;
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (room == null) {
            return;
        }
        ((ac) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().c(), room.getId(), room.getOwnerUserId(), room.getOwnerUnionId()).map(new Function() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$8J5eFwGoZVTJwkzVfT1rbQpoqnk
            public final Object apply(Object obj) {
                User a;
                a = LiveAirdropGiftHonorLevelWidget.a((com.bytedance.android.live.network.response.b) obj);
                return a;
            }
        }).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$QbtC2oFHPO_J-mqat9rnc-BM3ec
            public final void accept(Object obj) {
                LiveAirdropGiftHonorLevelWidget.this.a((User) obj);
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ User a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(User user) {
        User user2;
        if (user == null || user.getUserHonor() == null) {
            return;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (user2 = this.r) != null) {
            user2.setUserHonor(user.getUserHonor());
        }
        a(user.getUserHonor(), this.r == null);
        m();
    }

    private void f() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_MARGIN, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.x == null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.b.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            marginLayoutParams.rightMargin = an.a(16.0f);
            this.b.setLayoutParams(marginLayoutParams);
        }
    }

    private void g() {
        PrivilegeEntranceInfo privilegeEntranceInfo = this.t;
        if (privilegeEntranceInfo == null || privilegeEntranceInfo.getUrl() == null) {
            return;
        }
        String string = this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_detail_nabob_text, "string", "ttlive_honor_detail_nabob_text"));
        Text text = this.t.getText();
        if (text != null && !TextUtils.isEmpty(text.getDefaultPattern())) {
            string = text.getDefaultPattern();
        }
        Text bubbleText = this.t.getBubbleText();
        this.b.setText(string);
        this.b.setTypeface(Typeface.DEFAULT_BOLD);
        this.b.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_bg_gift_honor_start, "color", "ttlive_bg_gift_honor_start")));
        if (bubbleText != null) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_gift_honor_level_popup_layout, "layout", "ttlive_gift_honor_level_popup_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
            ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.detail_popup_tv, "id", "detail_popup_tv")), TextView.class, "com.byted.broadcast.lite")).setText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(bubbleText, (e.a) null).a());
            c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.context).b(inflate), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            this.p = cVar;
            cVar.h().setAnimationStyle(ZeusTransformUtils.mapRes(R.style.ttlive_view_popup_left_style, "style", "ttlive_view_popup_left_style"));
            this.p.a(this.b, 0, 1, 0, 0);
            this.u.add(Single.timer(3000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$jdqIVfQLuacElLB1VYRHaxbE4IM
                public final void accept(Object obj) {
                    LiveAirdropGiftHonorLevelWidget.this.a((Long) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        c cVar = this.p;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.p.j();
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m.removeAllUpdateListeners();
            this.m.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.n;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.n.removeAllUpdateListeners();
            this.n.removeAllListeners();
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().j().subscribe(new g());
        i iVar = this.x;
        if (iVar != null) {
            iVar.a((LifecycleOwner) this);
        }
        LiveAirdropGiftHonorProgressView liveAirdropGiftHonorProgressView = this.c;
        if (liveAirdropGiftHonorProgressView != null) {
            liveAirdropGiftHonorProgressView.setProgressAnimatorFinishCallBack(null);
        }
        if (this.u.isDisposed()) {
            return;
        }
        this.u.dispose();
    }

    private boolean h() {
        if (this.a == null) {
            return false;
        }
        return ((IGiftCoreStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftCoreStrategy.class), IGiftCoreStrategy.class, "com.byted.broadcast.lite")).a(this.a);
    }

    private void i() {
        if (h()) {
            a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            return;
        }
        h a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (ZeusTransformUtils.instanceOf(a, User.class)) {
            ((User) ZeusTransformUtils.preCheckCast(a, User.class, "com.byted.broadcast.lite")).setUserHonor(this.a);
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
            this.r = user;
            if (user != null) {
                user.setUserHonor(this.a);
            }
        }
        String string = this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_update_level, "string", "ttlive_honor_update_level"));
        LiveHonorLevelSettings liveHonorLevelSettings = this.j;
        if (liveHonorLevelSettings != null && liveHonorLevelSettings.mNoticeList != null) {
            Iterator it = this.j.mNoticeList.iterator();
            while (it.hasNext()) {
                LiveHonorLevelSettings.LevelNotifyText levelNotifyText = (LiveHonorLevelSettings.LevelNotifyText) ZeusTransformUtils.preCheckCast(it.next(), LiveHonorLevelSettings.LevelNotifyText.class, "com.byted.broadcast.lite");
                if (levelNotifyText != null && this.a != null && levelNotifyText.mLevel == this.a.f()) {
                    string = levelNotifyText.mNoticeText;
                }
            }
        }
        this.g.setText(string);
        j();
    }

    private void a(m mVar, boolean z) {
        if (mVar == null) {
            return;
        }
        m mVar2 = this.a;
        this.a = mVar;
        if (this.v) {
            g();
        } else {
            TextView textView = this.b;
            LiveHonorLevelSettings liveHonorLevelSettings = this.j;
            textView.setText(liveHonorLevelSettings != null ? liveHonorLevelSettings.mDetail : this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_detail_text, "string", "ttlive_honor_detail_text")));
        }
        long b = ((IGiftCoreStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftCoreStrategy.class), IGiftCoreStrategy.class, "com.byted.broadcast.lite")).b(this.a);
        if (b < ((IGiftCoreStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftCoreStrategy.class), IGiftCoreStrategy.class, "com.byted.broadcast.lite")).b(mVar2)) {
            this.a = mVar2;
            return;
        }
        if (b == 0) {
            this.f = true;
            LiveHonorLevelSettings liveHonorLevelSettings2 = this.j;
            if (liveHonorLevelSettings2 != null) {
                this.e.setText(liveHonorLevelSettings2.mAdvertisement);
            }
            UIUtils.setViewVisibility(this.e, 0);
            UIUtils.setViewVisibility(this.h, 8);
            UIUtils.setViewVisibility(this.c, 8);
            UIUtils.setViewVisibility(this.d, 8);
            return;
        }
        if (h()) {
            UIUtils.setViewVisibility(this.e, 8);
            a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            UIUtils.setViewVisibility(this.h, 0);
            x.b(this.h, mVar.e());
            this.c.a(1.0f, false);
            return;
        }
        m mVar3 = this.a;
        if (mVar3 != null) {
            a(mVar3.g());
        }
        UIUtils.setViewVisibility(this.e, 8);
        UIUtils.setViewVisibility(this.h, 0);
        UIUtils.setViewVisibility(this.c, 0);
        this.f = false;
        long i = mVar.i();
        float f = (float) (b - i);
        float a = a(mVar.h(), i);
        float f2 = 0.0f;
        if (f > 0.0f && a > 0.0f) {
            f2 = f / a;
        }
        if (z || !this.q) {
            this.q = true;
            if (mVar.f() == 0) {
                this.h.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.h, mVar.e());
            }
            this.c.a(f2, false);
            return;
        }
        int f3 = mVar2 == null ? 0 : mVar2.f();
        int f4 = mVar.f();
        if (f3 == f4) {
            if (mVar.f() == 0) {
                this.h.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.h, mVar.e());
            }
            this.c.a(f2, true);
            return;
        }
        if (f3 < f4) {
            this.c.a(1.0f, false);
            i();
        } else {
            if (mVar.f() == 0) {
                this.h.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.h, mVar.e());
            }
            this.c.a(f2, false);
        }
    }

    private void j() {
        this.c.setAlpha(0.0f);
        this.d.setAlpha(0.0f);
        this.c.a(0.0f, false);
        m();
        m mVar = this.a;
        if (mVar != null) {
            if (mVar.f() == 0) {
                this.h.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.h, this.a.e());
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.m = ofFloat;
        Paint paint = new Paint();
        paint.setTextSize(UIUtils.sp2px(this.context, 10.0f));
        final float measureText = paint.measureText(this.g.getText().toString()) + UIUtils.dip2Px(this.context, 40.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$7LQV8tTw0vUNsaB-GcbyPrVhJgs
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LiveAirdropGiftHonorLevelWidget.this.a(measureText, valueAnimator);
            }
        });
        ofFloat.addListener(new AnonymousClass1());
        ofFloat.setDuration(500L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.width = (int) (f * floatValue);
        this.i.setLayoutParams(layoutParams);
        this.i.setAlpha(floatValue);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorLevelWidget$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 extends AnimatorListenerAdapter {
        AnonymousClass1() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ((y) ZeusTransformUtils.preCheckCast(Observable.just(1).delay(1500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(LiveAirdropGiftHonorLevelWidget.this.autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$1$dbFH0x93Omet697HwY5lZGp9RdM
                public final void accept(Object obj) {
                    LiveAirdropGiftHonorLevelWidget.AnonymousClass1.this.a((Integer) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Integer num) throws Exception {
            LiveAirdropGiftHonorLevelWidget.this.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n = ofFloat;
        final float width = this.i.getWidth();
        final float width2 = this.c.getWidth() + this.c.getX();
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorLevelWidget$gsaH3nY7LmQndoWt6DhzXY8gdjU
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LiveAirdropGiftHonorLevelWidget.this.a(width2, width, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorLevelWidget.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LiveAirdropGiftHonorLevelWidget.this.l();
            }
        });
        ofFloat.setDuration(200L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f, float f2, ValueAnimator valueAnimator) {
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.height = (int) ((((int) UIUtils.dip2Px(this.context, 10.0f)) * floatValue) + UIUtils.dip2Px(this.context, 4.0f));
        float f3 = 1.0f - floatValue;
        layoutParams.width = (int) (((((int) (f - UIUtils.dip2Px(this.context, 12.0f))) - f2) * f3) + f2);
        this.i.setLayoutParams(layoutParams);
        this.g.setAlpha(floatValue);
        this.i.setAlpha(floatValue);
        this.c.setAlpha(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.height = (int) UIUtils.dip2Px(this.context, 14.0f);
        this.i.setLayoutParams(layoutParams);
        this.g.setAlpha(1.0f);
        a(this.a, false);
        m mVar = this.a;
        if (mVar != null) {
            a(mVar.g());
        }
    }

    private void a(String str) {
        if (this.l != null) {
            this.d.setAlpha(0.6f);
            a(false);
            this.d.setText(str);
            UIUtils.setViewVisibility(this.d, this.f ? 8 : 0);
        }
    }

    private void a(boolean z) {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            n nVar = (n) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR_RES, new n(Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_level_honor_need_label_highlight, "color", "ttlive_level_honor_need_label_highlight")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_level_honor_need_label_normal, "color", "ttlive_level_honor_need_label_normal")))), n.class, "com.byted.broadcast.lite");
            a(z, ((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
        }
    }

    private void a(boolean z, int i, int i2) {
        if (z) {
            this.d.setAlpha(1.0f);
            this.d.setTextColor(an.b(i));
        } else {
            this.d.setTextColor(an.b(i2));
        }
    }

    private void m() {
        m mVar = this.a;
        if (mVar != null) {
            float a = a(this.a.h(), mVar.i());
            if (a <= 0.0f) {
                return;
            }
            this.c.a(this.w / a);
        }
    }

    private float a(long j, long j2) {
        float f = (float) (j - j2);
        return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? f + 1.0f : f;
    }
}

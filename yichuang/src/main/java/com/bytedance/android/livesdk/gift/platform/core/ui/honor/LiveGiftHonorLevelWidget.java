package com.bytedance.android.livesdk.gift.platform.core.ui.honor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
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
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftCoreStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftHonorLevelResInterpolator;
import com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorLevelWidget;
import com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorProgressView;
import com.bytedance.android.livesdk.gift.util.a;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.livesdkapi.model.LiveHonorLevelSettings;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.n;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftHonorLevelWidget extends LiveWidget {
    private m a;
    private LiveGiftHonorProgressView b;
    private TextView c;
    private TextView d;
    private boolean e = false;
    private TextView f;
    private HSImageView g;
    private View h;
    private LiveHonorLevelSettings i;
    private Disposable j;
    private Handler k;
    private ValueAnimator l;
    private ValueAnimator m;
    private View n;
    private boolean o;
    private User p;
    private float q;
    private r r;
    private ILiveGiftHonorLevelResInterpolator s;
    private j t;

    public LiveGiftHonorLevelWidget() {
    }

    public LiveGiftHonorLevelWidget(r rVar) {
        this.r = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(int i) {
        float f = i;
        this.q = f;
        if (i <= 0 || this.a == null || this.e) {
            m mVar = this.a;
            if (mVar != null) {
                a(mVar.g());
                return;
            }
            return;
        }
        this.b.a(f / a(this.a.h(), this.a.i()));
        a(true);
        this.c.setText("+" + i);
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = ((y) ZeusTransformUtils.preCheckCast(Observable.just(1).delay(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$B7dpECs4Iz7VmkXND_wgZ9IVMqs
            public final void accept(Object obj) {
                LiveGiftHonorLevelWidget.this.a((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) throws Exception {
        if (this.a != null) {
            if (d()) {
                a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            } else {
                a(this.a.g());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.b.a();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.a != null) {
            if (d()) {
                a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            } else {
                a(this.a.g());
            }
        }
    }

    public int getLayoutId() {
        if (this.s == null) {
            this.s = (ILiveGiftHonorLevelResInterpolator) ZeusTransformUtils.preCheckCast(a.c().a(ILiveGiftHonorLevelResInterpolator.class), ILiveGiftHonorLevelResInterpolator.class, "com.byted.broadcast.lite");
        }
        return this.s.i();
    }

    public void onCreate() {
        super.onCreate();
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            this.o = true;
        }
        m mVar = null;
        if (((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
            this.p = user;
            if (user != null) {
                mVar = user.getUserHonor();
            }
        } else if (this.o) {
            mVar = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getUserHonor();
        }
        if (ZeusTransformUtils.instanceOf(mVar, m.class)) {
            this.a = (m) ZeusTransformUtils.preCheckCast(mVar, m.class, "com.byted.broadcast.lite");
        }
        this.k = new Handler(Looper.getMainLooper());
        this.i = (LiveHonorLevelSettings) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_HONOR_LEVEL_SETTINGS_SETTING_KEY.getValue(), LiveHonorLevelSettings.class, "com.byted.broadcast.lite");
        b();
        r rVar = this.r;
        if (rVar != null) {
            rVar.a((LifecycleOwner) this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$mnbkbszBGJEnlLl3_iKhImBBJHQ
                public final void onChanged(Object obj) {
                    LiveGiftHonorLevelWidget.this.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) obj);
                }
            });
            this.n.setVisibility(8);
        }
        a.a("GifDialogViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$yqVNX1n_QiI4G9tfjj45mzL6IIg
            public final void onChanged(Object obj) {
                LiveGiftHonorLevelWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
        a.a("GiftTabViewModel", this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$yqVNX1n_QiI4G9tfjj45mzL6IIg
            public final void onChanged(Object obj) {
                LiveGiftHonorLevelWidget.this.a((GiftStateMachineConfig.g) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GiftStateMachineConfig.g gVar) {
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class)) {
            a(((GiftStateMachineConfig.a.d) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.d.class, "com.byted.broadcast.lite")).e());
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.h.a.class)) {
            a((b) null);
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.b.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.e.class) || ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class)) {
            if (((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).b() != null) {
                this.t = ((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).b();
            }
            if (this.t != null) {
                a(((GiftStateMachineConfig.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.class, "com.byted.broadcast.lite")).b());
                if (((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    c();
                } else {
                    ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().j().subscribe(new g());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        if (eVar == null) {
            return;
        }
        int a = eVar.a();
        if (a == 1) {
            a((b) null);
        } else if (a == 2) {
            a(eVar.b());
            return;
        }
        if (this.t != eVar.l()) {
            a(eVar.l());
            c();
            this.t = eVar.l();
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
            android.os.Handler r0 = r4.k
            if (r0 != 0) goto L5
            return
        L5:
            if (r5 != 0) goto L10
            com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$gzNVYcokUPnmx3cIrFu6bjuRPj4 r5 = new com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$gzNVYcokUPnmx3cIrFu6bjuRPj4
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
            android.os.Handler r5 = r4.k
            com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$8mbIsMtffAGwn_1OICRkB0lIoWA r0 = new com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$8mbIsMtffAGwn_1OICRkB0lIoWA
            r0.<init>()
            r5.post(r0)
            goto L67
        L5d:
            android.os.Handler r5 = r4.k
            com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$gzNVYcokUPnmx3cIrFu6bjuRPj4 r0 = new com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$gzNVYcokUPnmx3cIrFu6bjuRPj4
            r0.<init>()
            r5.post(r0)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorLevelWidget.a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b):void");
    }

    private void a(final j jVar) {
        Handler handler = this.k;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$TRrUnuERGQvcsBNjeCWmDZjHLKI
            @Override // java.lang.Runnable
            public final void run() {
                LiveGiftHonorLevelWidget.this.b(jVar);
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
        this.h = this.containerView.findViewById(this.s.a());
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.s.b()), TextView.class, "com.byted.broadcast.lite");
        this.b = (LiveGiftHonorProgressView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.s.c()), LiveGiftHonorProgressView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.s.d()), TextView.class, "com.byted.broadcast.lite");
        this.g = (HSImageView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.s.e()), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(this.s.f()), TextView.class, "com.byted.broadcast.lite");
        this.n = this.containerView.findViewById(this.s.g());
        this.c.setAlpha(0.6f);
        this.b.setProgressAnimatorFinishCallBack(new LiveGiftHonorProgressView.a() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$JprSqvLmBk-IXvfV9cN6_s4jyq0
            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorProgressView.a
            public final void callback(float f) {
                LiveGiftHonorLevelWidget.this.a(f);
            }
        });
        ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().l().observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$Snue8to5OYgHjNpVfLK5J1kbPBg
            public final void accept(Object obj) {
                LiveGiftHonorLevelWidget.this.a((h) obj);
            }
        });
        c();
        a(this.a, true);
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
        if (((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (this.o) {
                return;
            }
            c();
            return;
        }
        a((hVar2 == null || !ZeusTransformUtils.instanceOf(hVar2.getUserHonor(), m.class)) ? null : (m) ZeusTransformUtils.preCheckCast(hVar2.getUserHonor(), m.class, "com.byted.broadcast.lite"), false);
    }

    private void c() {
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user() == null || !((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            return;
        }
        this.o = true;
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (room == null) {
            return;
        }
        ((ac) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().c(), room.getId(), room.getOwnerUserId(), room.getOwnerUnionId()).map(new Function() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$Tu3x7SwuLmMNvWVSwmtECBQt2Pc
            public final Object apply(Object obj) {
                User a;
                a = LiveGiftHonorLevelWidget.a((com.bytedance.android.live.network.response.b) obj);
                return a;
            }
        }).as(d.a(this)), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$_PriGR1IKosdeXdY6dpv62hwrHs
            public final void accept(Object obj) {
                LiveGiftHonorLevelWidget.this.a((User) obj);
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
        if (((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (user2 = this.p) != null) {
            user2.setUserHonor(user.getUserHonor());
        }
        a(user.getUserHonor(), this.p == null);
        i();
    }

    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.l.removeAllUpdateListeners();
            this.l.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.m;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.m.removeAllUpdateListeners();
            this.m.removeAllListeners();
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().j().subscribe(new g());
        r rVar = this.r;
        if (rVar != null) {
            rVar.a((LifecycleOwner) this);
        }
        LiveGiftHonorProgressView liveGiftHonorProgressView = this.b;
        if (liveGiftHonorProgressView != null) {
            liveGiftHonorProgressView.setProgressAnimatorFinishCallBack(null);
        }
        a.a((LifecycleOwner) this);
    }

    private boolean d() {
        if (this.a == null) {
            return false;
        }
        return ((IGiftCoreStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftCoreStrategy.class), IGiftCoreStrategy.class, "com.byted.broadcast.lite")).a(this.a);
    }

    private void e() {
        if (d()) {
            a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            return;
        }
        h a = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (ZeusTransformUtils.instanceOf(a, User.class)) {
            ((User) ZeusTransformUtils.preCheckCast(a, User.class, "com.byted.broadcast.lite")).setUserHonor(this.a);
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
            this.p = user;
            if (user != null) {
                user.setUserHonor(this.a);
            }
        }
        String string = this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_update_level, "string", "ttlive_honor_update_level"));
        LiveHonorLevelSettings liveHonorLevelSettings = this.i;
        if (liveHonorLevelSettings != null && liveHonorLevelSettings.mNoticeList != null) {
            Iterator it = this.i.mNoticeList.iterator();
            while (it.hasNext()) {
                LiveHonorLevelSettings.LevelNotifyText levelNotifyText = (LiveHonorLevelSettings.LevelNotifyText) ZeusTransformUtils.preCheckCast(it.next(), LiveHonorLevelSettings.LevelNotifyText.class, "com.byted.broadcast.lite");
                if (levelNotifyText != null && this.a != null && levelNotifyText.mLevel == this.a.f()) {
                    string = levelNotifyText.mNoticeText;
                    a(a.getId(), levelNotifyText.mLevel, string);
                }
            }
        }
        this.f.setText(string);
        f();
    }

    private void a(String str, int i, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("user_id", str);
        hashMap.put("privilege_level", String.valueOf(i));
        hashMap.put("notice_text", str2);
        com.bytedance.android.livesdk.u.h.a().a("livesdk_gift_bar_show", hashMap, new Object[]{s.class, Room.class});
    }

    private void a(m mVar, boolean z) {
        if (mVar == null) {
            return;
        }
        m mVar2 = this.a;
        this.a = mVar;
        long b = ((IGiftCoreStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftCoreStrategy.class), IGiftCoreStrategy.class, "com.byted.broadcast.lite")).b(this.a);
        if (b < ((IGiftCoreStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftCoreStrategy.class), IGiftCoreStrategy.class, "com.byted.broadcast.lite")).b(mVar2)) {
            this.a = mVar2;
            return;
        }
        if (b == 0) {
            this.e = true;
            LiveHonorLevelSettings liveHonorLevelSettings = this.i;
            if (liveHonorLevelSettings != null) {
                this.d.setText(liveHonorLevelSettings.mAdvertisement);
            }
            UIUtils.setViewVisibility(this.d, 0);
            UIUtils.setViewVisibility(this.g, 8);
            UIUtils.setViewVisibility(this.b, 8);
            UIUtils.setViewVisibility(this.c, 8);
            return;
        }
        if (d()) {
            UIUtils.setViewVisibility(this.d, 8);
            a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_honor_level_full, "string", "ttlive_honor_level_full")));
            UIUtils.setViewVisibility(this.g, 0);
            x.b(this.g, mVar.e());
            this.b.a(1.0f, false);
            return;
        }
        m mVar3 = this.a;
        if (mVar3 != null) {
            a(mVar3.g());
        }
        UIUtils.setViewVisibility(this.d, 8);
        UIUtils.setViewVisibility(this.g, 0);
        UIUtils.setViewVisibility(this.b, 0);
        this.e = false;
        long i = mVar.i();
        float f = (float) (b - i);
        float a = a(mVar.h(), i);
        float f2 = 0.0f;
        if (f > 0.0f && a > 0.0f) {
            f2 = f / a;
        }
        if (z || !this.o) {
            this.o = true;
            if (mVar.f() == 0) {
                this.g.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.g, mVar.e());
            }
            this.b.a(f2, false);
            return;
        }
        int f3 = mVar2 == null ? 0 : mVar2.f();
        int f4 = mVar.f();
        if (f3 == f4) {
            if (mVar.f() == 0) {
                this.g.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.g, mVar.e());
            }
            this.b.a(f2, true);
            return;
        }
        if (f3 < f4) {
            this.b.a(1.0f, false);
            e();
        } else {
            if (mVar.f() == 0) {
                this.g.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.g, mVar.e());
            }
            this.b.a(f2, false);
        }
    }

    private void f() {
        this.b.setAlpha(0.0f);
        this.c.setAlpha(0.0f);
        this.b.a(0.0f, false);
        i();
        m mVar = this.a;
        if (mVar != null) {
            if (mVar.f() == 0) {
                this.g.setActualImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_zero_level, "drawable", "ttlive_zero_level"));
            } else {
                x.b(this.g, this.a.e());
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l = ofFloat;
        Paint paint = new Paint();
        paint.setTextSize(UIUtils.sp2px(this.context, 10.0f));
        final float measureText = paint.measureText(this.f.getText().toString()) + UIUtils.dip2Px(this.context, 40.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$456mNxzRtp5_TO1s2ZvYMpTfS5M
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LiveGiftHonorLevelWidget.this.a(measureText, valueAnimator);
            }
        });
        ofFloat.addListener(new AnonymousClass1());
        ofFloat.setDuration(500L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        layoutParams.width = (int) (f * floatValue);
        this.h.setLayoutParams(layoutParams);
        this.h.setAlpha(floatValue);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorLevelWidget$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 extends AnimatorListenerAdapter {
        AnonymousClass1() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ((y) ZeusTransformUtils.preCheckCast(Observable.just(1).delay(1500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(LiveGiftHonorLevelWidget.this.autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$1$8SloSaOmGC4C99RDU2AtmwH4kJA
                public final void accept(Object obj) {
                    LiveGiftHonorLevelWidget.AnonymousClass1.this.a((Integer) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Integer num) throws Exception {
            LiveGiftHonorLevelWidget.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.m = ofFloat;
        final float width = this.h.getWidth();
        final float width2 = this.b.getWidth() + this.b.getX();
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.-$$Lambda$LiveGiftHonorLevelWidget$q4VhFUqKrRDeHFLHudxDBKh4V7E
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LiveGiftHonorLevelWidget.this.a(width2, width, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorLevelWidget.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LiveGiftHonorLevelWidget.this.h();
            }
        });
        ofFloat.setDuration(200L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f, float f2, ValueAnimator valueAnimator) {
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        layoutParams.height = (int) ((((int) UIUtils.dip2Px(this.context, 10.0f)) * floatValue) + UIUtils.dip2Px(this.context, 4.0f));
        float f3 = 1.0f - floatValue;
        layoutParams.width = (int) (((((int) (f - UIUtils.dip2Px(this.context, 12.0f))) - f2) * f3) + f2);
        this.h.setLayoutParams(layoutParams);
        this.f.setAlpha(floatValue);
        this.h.setAlpha(floatValue);
        this.b.setAlpha(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.height = (int) UIUtils.dip2Px(this.context, 14.0f);
        this.h.setLayoutParams(layoutParams);
        this.f.setAlpha(1.0f);
        a(this.a, false);
        m mVar = this.a;
        if (mVar != null) {
            a(mVar.g());
        }
    }

    private void a(String str) {
        if (this.k != null) {
            this.c.setAlpha(0.6f);
            a(false);
            this.c.setText(str);
            UIUtils.setViewVisibility(this.c, this.e ? 8 : 0);
        }
    }

    private void a(boolean z) {
        if (((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            n nVar = (n) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR_RES, new n(Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_level_honor_need_label_highlight, "color", "ttlive_level_honor_need_label_highlight")), Integer.valueOf(ZeusTransformUtils.mapRes(R.color.ttlive_level_honor_need_label_normal, "color", "ttlive_level_honor_need_label_normal")))), n.class, "com.byted.broadcast.lite");
            a(z, ((Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
        }
    }

    private void a(boolean z, int i, int i2) {
        if (z) {
            this.c.setAlpha(1.0f);
            this.c.setTextColor(an.b(i));
        } else {
            this.c.setTextColor(an.b(i2));
        }
    }

    private void i() {
        m mVar = this.a;
        if (mVar != null) {
            float a = a(this.a.h(), mVar.i());
            if (a <= 0.0f) {
                return;
            }
            this.b.a(this.q / a);
        }
    }

    private float a(long j, long j2) {
        float f = (float) (j - j2);
        return ((Boolean) ZeusTransformUtils.preCheckCast(a.c().b(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? f + 1.0f : f;
    }
}

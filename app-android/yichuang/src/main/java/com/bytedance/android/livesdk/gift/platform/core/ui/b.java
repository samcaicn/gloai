package com.bytedance.android.livesdk.gift.platform.core.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftComboView;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.api.PropApi;
import com.bytedance.android.livesdk.gift.platform.core.h;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.manager.f;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.r;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: SpecialGiftCombDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends Dialog implements View.OnClickListener, WeakHandler.IHandler {
    private Activity a;
    private RelativeLayout b;
    private SpecialCombView c;
    private LiveGiftComboView d;
    private User e;
    private Room f;
    private boolean g;
    private boolean h;
    private j i;
    private int j;
    private String k;
    private String l;
    private com.bytedance.ies.sdk.widgets.a m;
    private c n;
    private final CompositeDisposable o;
    private Handler p;
    private ObjectAnimator q;
    private AnimatorSet r;
    private AnimatorSet s;
    private long t;
    private boolean u;
    private int v;
    private boolean w;
    private int x;

    /* compiled from: SpecialGiftCombDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        void onGiftSendFailure(Exception exc, Runnable runnable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.app.Activity r5, com.bytedance.android.livesdkapi.depend.model.live.Room r6, com.bytedance.android.live.base.model.user.User r7, boolean r8, boolean r9, com.bytedance.android.livesdk.gift.model.j r10, java.lang.String r11, int r12) {
        /*
            r4 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.app.Activity r5 = (android.app.Activity) r5
            java.lang.String r0 = "style"
            if (r9 == 0) goto L1c
            if (r8 != 0) goto L16
            boolean r2 = com.bytedance.android.live.core.utils.n.a(r5)
            if (r2 == 0) goto L1c
        L16:
            int r2 = com.byted.broadcast.lite.R.style.ttlive_special_comb_dialog_anchor
            java.lang.String r3 = "ttlive_special_comb_dialog_anchor"
            goto L21
        L1c:
            int r2 = com.byted.broadcast.lite.R.style.ttlive_special_comb_dialog
            java.lang.String r3 = "ttlive_special_comb_dialog"
        L21:
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r3)
            r4.<init>(r5, r0)
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r4.o = r0
            com.bytedance.android.livesdkapi.depend.handler.WeakHandler r0 = new com.bytedance.android.livesdkapi.depend.handler.WeakHandler
            r0.<init>(r4)
            r4.p = r0
            r0 = 0
            r4.u = r0
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r2 = com.bytedance.android.livesdk.config.ak.H
            java.lang.Object r2 = r2.getValue()
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4.x = r2
            android.app.Activity r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r5, r1)
            r4.a = r5
            r4.f = r6
            r4.e = r7
            r4.g = r8
            r4.h = r9
            r4.i = r10
            if (r7 != 0) goto L62
            int r5 = com.bytedance.android.livesdk.log.model.r.a
            goto L64
        L62:
            int r5 = com.bytedance.android.livesdk.log.model.r.b
        L64:
            r4.j = r5
            r4.l = r11
            r4.v = r12
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r5 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_GIFT_PANEL_FUNCTION
            java.lang.Object r5 = r5.getValue()
            java.lang.Class<java.lang.Integer> r6 = java.lang.Integer.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = 1
            r5 = r5 & r6
            if (r5 != r6) goto L81
            r0 = 1
        L81:
            r4.w = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.ui.b.<init>(android.app.Activity, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.live.base.model.user.User, boolean, boolean, com.bytedance.android.livesdk.gift.model.j, java.lang.String, int):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.requestFeature(1);
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setDimAmount(0.0f);
        }
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from(this.a), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_special_gift_comb, "layout", "ttlive_dialog_special_gift_comb"), (ViewGroup) null, "com.byted.broadcast.lite"));
        if (window != null) {
            if (!this.h || (!this.g && !n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")))) {
                window.addFlags(1024);
            } else {
                window.clearFlags(1024);
            }
            window.setLayout(-1, -1);
        }
        c();
        this.k = this.a.getSharedPreferences("feed_live_span", 0).getInt("span_count", 0) > 1 ? "live_small_picture" : "live_big_picture";
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.m = aVar;
    }

    public void a(c cVar) {
        this.n = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    public void a(long j) {
        this.t = j;
    }

    private void c() {
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.special_comb_layout, "id", "special_comb_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.b = relativeLayout;
        relativeLayout.setOnClickListener(this);
        SpecialCombView specialCombView = (SpecialCombView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.special_comb_view, "id", "special_comb_view")), SpecialCombView.class, "com.byted.broadcast.lite");
        this.c = specialCombView;
        specialCombView.setOnClickListener(this);
        this.c.setVisibility(4);
        this.c.setCountDownTime(this.x);
        LiveGiftComboView liveGiftComboView = (LiveGiftComboView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.special_comb_view2, "id", "special_comb_view2")), LiveGiftComboView.class, "com.byted.broadcast.lite");
        this.d = liveGiftComboView;
        liveGiftComboView.setOnClickListener(this);
        this.d.setVisibility(8);
        this.d.setCountDownTime(this.x * 1000);
        View findViewById = this.d.findViewById(ZeusTransformUtils.mapRes(R.id.combo_bg, "id", "combo_bg"));
        View findViewById2 = this.d.findViewById(ZeusTransformUtils.mapRes(R.id.combo_title, "id", "combo_title"));
        if (findViewById == null || findViewById2 == null) {
            return;
        }
        findViewById.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_combo_bg_new, "drawable", "ttlive_base_gift_combo_bg_new"));
        findViewById2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_base_gift_combo_title_new2, "drawable", "ttlive_base_gift_combo_title_new2"));
    }

    public void a() {
        View view;
        if (this.w) {
            this.c.setVisibility(8);
            view = this.d;
        } else {
            this.d.setVisibility(8);
            view = this.c;
        }
        view.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f).setDuration(200L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f).setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.r = animatorSet;
        animatorSet.playTogether(duration, duration2);
        this.r.addListener(new C0144b(a.enter));
        this.r.start();
    }

    public void b() {
        Object obj = this.w ? this.d : this.c;
        this.u = false;
        ObjectAnimator duration = ObjectAnimator.ofFloat(obj, "scaleX", 1.0f, 0.0f).setDuration(200L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(obj, "scaleY", 1.0f, 0.0f).setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.s = animatorSet;
        animatorSet.playTogether(duration, duration2);
        this.s.addListener(new C0144b(a.exit));
        this.s.start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.special_comb_layout, "id", "special_comb_layout")) {
            dismiss();
            return;
        }
        if ((view.getId() == ZeusTransformUtils.mapRes(R.id.special_comb_view, "id", "special_comb_view") || view.getId() == ZeusTransformUtils.mapRes(R.id.special_comb_view2, "id", "special_comb_view2")) && this.u) {
            if (this.i.m > 0) {
                a(this.f.getId(), this.i.m, 1);
            } else {
                b(this.f.getId(), this.i.d(), 1);
            }
        }
    }

    private void a(final long j, final long j2, int i) {
        final long uptimeMillis = SystemClock.uptimeMillis();
        Prop a2 = glide.a().a(j2);
        if (a2 == null) {
            return;
        }
        int d = com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1;
        PropApi propApi = (PropApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PropApi.class), PropApi.class, "com.byted.broadcast.lite");
        long j3 = a2.id;
        User user = this.e;
        propApi.sendProp(j3, j, i, user == null ? this.f.getOwnerUserId() : user.getId(), 0, d, a2.isAwemeFreeGift).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.-$$Lambda$b$85U9BnLg5vGwWq3nxUOfEOlQIZI
            public final void accept(Object obj) {
                b.this.a(j2, j, uptimeMillis, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.-$$Lambda$b$bxFVY-xCoWxDNNolnI040Qg0nF0
            public final void accept(Object obj) {
                b.this.a(j2, j, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, long j3, d dVar) throws Exception {
        j jVar = (j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite");
        jVar.a = dVar.logId;
        long j4 = ((Extra) dVar.extra).now;
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<Prop> it = jVar.o.iterator();
        while (it.hasNext()) {
            ((Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite")).setNowTimeDiff((j4 - currentTimeMillis) / 1000);
        }
        d(jVar);
        h.c(j, j2, dVar.logId, SystemClock.uptimeMillis() - j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, Throwable th) throws Exception {
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        }
        h.c(j, j2, th);
    }

    private void b(long j, final long j2, int i) {
        if (GiftManager.inst().findGiftById(j2) == null) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.a, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_gift, "string", "ttlive_login_dialog_2_1_live_gift"))).setFromType(1001).setEnterFrom("live_detail").setActionType("gift_send").setSource("gift").build()).subscribe(new g<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.b.1
                public void onSubscribe(Disposable disposable) {
                    Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                    super.onSubscribe(disposable2);
                    b.this.o.add(disposable2);
                }
            });
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.d)) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        final long uptimeMillis = SystemClock.uptimeMillis();
        int d = com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1;
        long id = this.f.getId();
        if (com.bytedance.android.livesdk.gift.util.a.b() != null && com.bytedance.android.livesdk.gift.util.a.b().c()) {
            id = this.e.getLiveRoomId();
        }
        long j3 = id;
        GiftRetrofitApi giftRetrofitApi = (GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite");
        User user = this.e;
        if (user == null) {
            user = this.f.getOwner();
        }
        giftRetrofitApi.send(j2, j, user.getId(), i, 0, d, j3).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.-$$Lambda$b$nLEV4hrbdv-fWtsKMe9gUJnG26w
            public final void accept(Object obj) {
                b.this.a(j2, uptimeMillis, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.-$$Lambda$b$XZwcm7Nrn7Dg1nxXEIhREvtsP5s
            public final void accept(Object obj) {
                b.this.a(j2, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, d dVar) throws Exception {
        ((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite")).a = dVar.logId;
        d((j) ZeusTransformUtils.preCheckCast(dVar.data, j.class, "com.byted.broadcast.lite"));
        h.a(j, this.f.getId(), dVar.logId, SystemClock.uptimeMillis() - j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, Throwable th) throws Exception {
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            a((Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        }
        h.a(j, this.f.getId(), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (!this.w) {
            ObjectAnimator objectAnimator = this.q;
            if (objectAnimator != null && objectAnimator.isStarted()) {
                this.q.cancel();
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.c, "progress", 360.0f, 0.0f).setDuration(this.x * 1000);
            this.q = duration;
            duration.start();
            this.c.startScaleAnim(this.x * 1000, null);
        } else if (z) {
            this.d.a((Runnable) null);
        } else {
            this.d.b((Runnable) null);
        }
        if (this.p.hasMessages(110)) {
            this.p.removeMessages(110);
        }
        this.p.sendEmptyMessageDelayed(110, this.x * 1000);
    }

    private void a(j jVar) {
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.m.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        User user = (User) ZeusTransformUtils.preCheckCast(this.m.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(this.f.getId(), jVar, this.e, user));
        }
        c(jVar);
        a(false);
        GiftLogUtils.a(GiftManager.inst().findGiftById(jVar.g), this.f, this.m);
    }

    private void a(Exception exc) {
        c cVar = this.n;
        if (cVar != null) {
            cVar.onGiftSendFailure(exc, new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.isShowing()) {
                        b.this.dismiss();
                    }
                }
            });
        }
    }

    private void b(j jVar) {
        if (jVar == null || jVar.d() == -1 || jVar.f() <= 0) {
            return;
        }
        int i = r.b;
        int i2 = this.j;
        HashMap hashMap = new HashMap();
        hashMap.put("is_combo", "first_combo");
        long j = this.t;
        if (j != 0) {
            hashMap.put("team_id", String.valueOf(j));
            User user = this.e;
            hashMap.put("top_anchor_id", user == null ? "" : user.getIdStr());
        }
        HashMap hashMap2 = new HashMap();
        if (jVar.m <= 0) {
            hashMap.put("growth_deepevent", String.valueOf(1));
            hashMap.put("gift_position", String.valueOf(this.v));
            hashMap2.put(Long.valueOf(jVar.d()), 1);
            hashMap.put("gift_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
        } else {
            hashMap2.put(Long.valueOf(jVar.m), 1);
            hashMap.put("prop_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
        }
        User user2 = this.e;
        if (user2 != null && !TextUtils.equals(user2.getId(), this.f.getOwnerUserId())) {
            hashMap.put("to_user_id", this.e.getId());
            hashMap.put("to_user_type", "guest");
        } else {
            hashMap.put("to_user_id", this.f.getOwnerUserId());
            hashMap.put("to_user_type", "anchor");
        }
        hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Integer) ZeusTransformUtils.preCheckCast(this.m.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()));
        hashMap.put("live_type", ar.a.a(this.f.getStreamType()));
        hashMap.putAll(ar.a.a(this.f));
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        String str = jVar.m > 0 ? "send_prop" : "send_gift";
        Object[] objArr = new Object[6];
        objArr[0] = p.class;
        objArr[1] = new s().a(this.g ? "live_take_detail" : "live_detail").c("bottom_tab").b("live_interact").f("other");
        objArr[2] = Room.class;
        objArr[3] = com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar);
        objArr[4] = ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog();
        objArr[5] = com.bytedance.android.livesdk.log.model.j.a();
        a2.a(str, hashMap, objArr);
    }

    private void c(j jVar) {
        if (jVar == null || jVar.d() == -1 || jVar.f() <= 0) {
            return;
        }
        jVar.v = this.j;
        User user = this.e;
        jVar.w = user == null ? "" : user.getId();
        HashMap hashMap = new HashMap();
        hashMap.put("is_combo", "click_combo");
        long j = this.t;
        if (j != 0) {
            hashMap.put("team_id", String.valueOf(j));
            User user2 = this.e;
            hashMap.put("top_anchor_id", user2 != null ? user2.getIdStr() : "");
        }
        HashMap hashMap2 = new HashMap();
        if (jVar.m <= 0) {
            hashMap.put("gift_position", String.valueOf(this.v));
            hashMap2.put(Long.valueOf(jVar.d()), 1);
            hashMap.put("gift_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
        } else {
            hashMap2.put(Long.valueOf(jVar.m), 1);
            hashMap.put("prop_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
        }
        hashMap.put("gift_cnt", String.valueOf(1));
        hashMap.put("money", String.valueOf(GiftManager.inst().findGiftById(jVar.d()).e()));
        User user3 = this.e;
        if (user3 != null && !TextUtils.equals(user3.getId(), this.f.getOwnerUserId())) {
            hashMap.put("to_user_id", this.e.getId());
        }
        if (jVar.m > 0) {
            hashMap2.put(Long.valueOf(jVar.m), 1);
            hashMap.put("prop_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
            com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
            Object[] objArr = new Object[7];
            objArr[0] = p.class;
            objArr[1] = new s().a(this.g ? "live_take_detail" : "live_detail").c("bottom_tab").b("live_interact").f("other");
            objArr[2] = Room.class;
            objArr[3] = com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar);
            objArr[4] = ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog();
            objArr[5] = new v();
            objArr[6] = com.bytedance.android.livesdk.log.model.j.a();
            a2.a("send_prop", hashMap, objArr);
            return;
        }
        hashMap.put("gift_position", String.valueOf(this.v));
        hashMap2.put(Long.valueOf(jVar.d()), 1);
        hashMap.put("gift_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
        hashMap.put("growth_deepevent", String.valueOf(1));
        User user4 = this.e;
        hashMap.put("to_user_id", user4 != null ? user4.getId() : this.f.getOwnerUserId());
        hashMap.put("room_orientation", String.valueOf(!this.h ? 1 : 0));
        hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Integer) ZeusTransformUtils.preCheckCast(this.m.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()));
        hashMap.put("live_type", ar.a.a(this.f.getStreamType()));
        hashMap.putAll(ar.a.a(this.f));
        LiveAccessibilityHelper.a(hashMap, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h a3 = com.bytedance.android.livesdk.log.h.a();
        Object[] objArr2 = new Object[8];
        objArr2[0] = p.class;
        objArr2[1] = new s().a(this.g ? "live_take_detail" : "live_detail").c("bottom_tab").b("live_interact").f("other");
        objArr2[2] = new o().a(this.f.getId());
        objArr2[3] = Room.class;
        objArr2[4] = com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar);
        objArr2[5] = ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog();
        objArr2[6] = u.class;
        objArr2[7] = com.bytedance.android.livesdk.log.model.j.a();
        a3.a("livesdk_send_gift", hashMap, objArr2);
    }

    private void d(j jVar) {
        a(jVar);
    }

    public void handleMsg(Message message) {
        if (message.what == 110) {
            b();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        a();
        b(this.i);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.p.removeCallbacksAndMessages(null);
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null && animatorSet.isStarted()) {
            this.r.removeAllListeners();
            this.r.cancel();
        }
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.q.removeAllListeners();
            this.q.cancel();
        }
        AnimatorSet animatorSet2 = this.s;
        if (animatorSet2 != null && animatorSet2.isStarted()) {
            this.s.removeAllListeners();
            this.s.cancel();
        }
        SpecialCombView specialCombView = this.c;
        if (specialCombView != null) {
            specialCombView.release();
        }
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpecialGiftCombDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        enter,
        exit;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpecialGiftCombDialog.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.ui.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class C0144b implements Animator.AnimatorListener {
        private a b;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C0144b(a aVar) {
            this.b = aVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int i = AnonymousClass3.a[this.b.ordinal()];
            if (i == 1) {
                b.this.u = true;
                b.this.a(true);
            } else {
                if (i != 2) {
                    return;
                }
                b.this.dismiss();
            }
        }
    }

    /* compiled from: SpecialGiftCombDialog.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.ui.b$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            a = iArr;
            try {
                iArr[a.enter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.exit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}

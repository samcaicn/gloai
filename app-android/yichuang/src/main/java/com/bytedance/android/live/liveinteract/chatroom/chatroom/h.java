package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.event.l;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.multianchor.dialog.AnchorLinkRandomMatchDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.ap;
import com.bytedance.android.livesdk.config.MultiAnchorAssetConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bt;
import com.bytedance.android.livesdk.message.model.cc;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattlePrecisionMatcher;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.PKIconBubble;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: ToolbarPkBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h implements n.b, com.ss.ugc.live.b.a.c.g {
    private TextView A;
    private a B;
    private LifecycleOwner C;
    private LinkAutoMatchModel D;
    private com.bytedance.android.live.liveinteract.multianchor.g.a E;
    private Disposable F;
    private Disposable G;
    private Disposable H;
    private Disposable I;
    private Disposable J;
    private Disposable K;
    private ObjectAnimator L;
    private ObjectAnimator M;
    private com.bytedance.android.live.liveinteract.pk.a.d N;
    private AnchorLinkRandomMatchDialog O;
    private int P;

    /* renamed from: a, reason: collision with root package name */
    private final int f4778a;

    /* renamed from: b, reason: collision with root package name */
    private int f4779b;

    /* renamed from: c, reason: collision with root package name */
    private int f4780c;
    private int d;
    private Context e;
    private LiveMode f;
    private boolean g;
    private Room h;
    private com.ss.ugc.live.b.a.c.d i;
    private com.bytedance.ies.sdk.widgets.a j;
    private boolean k;
    private int l;
    private boolean m;
    private boolean n;
    private com.bytedance.android.livesdk.popup.b o;
    private View p;
    private HSImageView q;
    private HSImageView r;
    private HSImageView s;
    private Animation t;
    private HSImageView u;
    private TextView v;
    private View w;
    private View x;
    private View y;
    private ImageView z;

    /* compiled from: ToolbarPkBehavior.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void d(int i);

        void j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.-CC.$default$a(this, aVar);
    }

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d dVar) {
        n.b.-CC.$default$a(this, dVar);
    }

    public /* synthetic */ void b(boolean z) {
        n.b.-CC.$default$b(this, z);
    }

    public h(a aVar, LifecycleOwner lifecycleOwner) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        this.f4778a = 1;
        this.f4779b = 0;
        this.f4780c = 0;
        this.d = 0;
        this.k = true;
        this.l = -1;
        this.m = true;
        this.n = false;
        this.P = 0;
        this.B = aVar2;
        this.C = lifecycleOwner2;
    }

    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        this.i = dVar;
        if (dVar != null) {
            dVar.a(MessageType.DAILY_RANK.getIntType(), this);
            this.i.a(MessageType.LINK_MIC_PK_ICON_BUBBLE.getIntType(), this);
        }
        this.j = aVar;
        this.p = view;
        this.e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.h = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.f = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite");
        this.s = (HSImageView) ZeusTransformUtils.preCheckCast(this.p.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_match_ring, "id", "iv_pk_match_ring")), HSImageView.class, "com.byted.broadcast.lite");
        this.u = (HSImageView) ZeusTransformUtils.preCheckCast(this.p.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_match_point, "id", "iv_pk_match_point")), HSImageView.class, "com.byted.broadcast.lite");
        this.q = (HSImageView) ZeusTransformUtils.preCheckCast(this.p.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk, "id", "iv_pk")), HSImageView.class, "com.byted.broadcast.lite");
        this.r = (HSImageView) ZeusTransformUtils.preCheckCast(this.p.findViewById(ZeusTransformUtils.mapRes(R.id.iv_follow_guide, "id", "iv_follow_guide")), HSImageView.class, "com.byted.broadcast.lite");
        this.v = (TextView) ZeusTransformUtils.preCheckCast(this.p.findViewById(ZeusTransformUtils.mapRes(R.id.tv_count, "id", "tv_count")), TextView.class, "com.byted.broadcast.lite");
        this.y = this.p.findViewById(ZeusTransformUtils.mapRes(R.id.ll_flash_random, "id", "ll_flash_random"));
        this.z = (ImageView) ZeusTransformUtils.preCheckCast(this.p.findViewById(ZeusTransformUtils.mapRes(R.id.iv_flash, "id", "iv_flash")), ImageView.class, "com.byted.broadcast.lite");
        this.A = (TextView) ZeusTransformUtils.preCheckCast(this.p.findViewById(ZeusTransformUtils.mapRes(R.id.tv_flash_count, "id", "tv_flash_count")), TextView.class, "com.byted.broadcast.lite");
        Observable.just("fonts/pk_random.ttf").subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$75rrEdtRjiPat2sDVWMi7tc1Tg0
            public final Object apply(Object obj) {
                Typeface c2;
                c2 = h.this.c((String) obj);
                return c2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$Ci7ID-2mAuPZNupK6Pf8PbVx_Qs
            public final void accept(Object obj) {
                h.this.a((Typeface) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$FscZc61ftXcFnVDOh-ZdpidHh9A
            public final void accept(Object obj) {
                h.a((Throwable) obj);
            }
        });
        this.w = this.p.findViewById(ZeusTransformUtils.mapRes(R.id.view_red_dot, "id", "view_red_dot"));
        this.x = this.p.findViewById(ZeusTransformUtils.mapRes(R.id.view_rank_label, "id", "view_rank_label"));
        Animation loadAnimation = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_pk_match_ring_rotate, "anim", "ttlive_pk_match_ring_rotate"));
        this.t = loadAnimation;
        loadAnimation.setInterpolator(new LinearInterpolator());
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(l.class).as(n()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$1pv-I-kbxmabIHScp3YxZUCVzL8
            public final void accept(Object obj) {
                h.this.a((l) obj);
            }
        });
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.d.a();
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Typeface c(String str) throws Exception {
        return Typeface.createFromAsset(this.e.getAssets(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Typeface typeface) throws Exception {
        TextView textView;
        if (typeface == null || (textView = this.v) == null) {
            return;
        }
        textView.setTypeface(typeface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(l lVar) throws Exception {
        a aVar;
        if (this.p.getVisibility() != 0 || (aVar = this.B) == null) {
            return;
        }
        aVar.j();
    }

    private void p() {
        View view;
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_TOOLBAR_RED_DOT_SETTING.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() <= ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cD.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() || (view = this.w) == null) {
            return;
        }
        UIUtils.setViewVisibility(view, 0);
    }

    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        com.ss.ugc.live.b.a.c.d dVar = this.i;
        if (dVar != null) {
            dVar.a(this);
            this.i = null;
        }
        d();
        e();
        f();
        m();
    }

    public void onClick(View view) {
        a aVar = this.B;
        if (aVar != null) {
            aVar.j();
        }
        q();
        a();
        r();
    }

    private void q() {
        com.bytedance.android.livesdk.ao.b.cD.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_TOOLBAR_RED_DOT_SETTING.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()));
        UIUtils.setViewVisibility(this.w, 8);
    }

    public void a() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            UIUtils.setViewVisibility(this.x, 8);
        }
    }

    private void r() {
        if (this.n) {
            this.r.setVisibility(8);
            m();
            this.n = false;
        }
    }

    public void a(int i) {
        if (com.bytedance.android.live.linkpk.c.h().N == 2 || this.p == null) {
            return;
        }
        if (i == 0) {
            m();
            b();
        } else if (i == 1) {
            this.k = false;
            this.m = false;
            UIUtils.setViewVisibility(this.x, 8);
            m();
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(1)) {
                a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_waiting, "string", "ttlive_interact_pk_waiting")));
            }
            this.s.setVisibility(0);
            int i2 = this.l;
            if (i2 != -1) {
                this.s.setPadding(i2, i2, i2, i2);
            }
            this.s.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_pk_close_broadcast, "drawable", "ttlive_ic_live_pk_close_broadcast"));
            User user = com.bytedance.android.live.linkpk.c.h().av;
            if (user != null && user.getAvatarThumb() != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, user.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_end_dialog_close, "drawable", "ttlive_pk_end_dialog_close"));
            }
        } else if (i == 2) {
            this.k = false;
            this.m = false;
            UIUtils.setViewVisibility(this.x, 8);
            m();
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2)) {
                a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_matching, "string", "ttlive_interact_pk_matching")));
            }
        } else if (i == 4) {
            b();
        } else if (i == 5) {
            this.k = false;
            this.m = false;
            UIUtils.setViewVisibility(this.x, 8);
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().c()) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
            }
            this.s.setController(null);
            this.s.setVisibility(8);
            b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_pk_close_broadcast, "drawable", "ttlive_ic_live_pk_close_broadcast"));
        }
        ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(n()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$7XbUfUylTxCFGhQOqMr7IyXeoL4
            public final void accept(Object obj) {
                h.this.j((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Long l) throws Exception {
        m();
    }

    public void b() {
        if (this.p == null || com.bytedance.android.live.linkpk.c.h().aX) {
            return;
        }
        HSImageView hSImageView = this.q;
        if (hSImageView != null) {
            hSImageView.clearAnimation();
        }
        this.q.setVisibility(0);
        b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
        this.s.setController(null);
        this.s.setVisibility(8);
        this.s.setRotation(0.0f);
        this.k = true;
        this.m = true;
        this.r.setVisibility(8);
    }

    public void a(final bt btVar) {
        if (this.p == null) {
            return;
        }
        this.f4779b = 0;
        this.v.setVisibility(0);
        if (String.valueOf(btVar.a.waitSeconds).length() <= 2) {
            this.v.setTextSize(1, 24.0f);
        } else {
            this.v.setTextSize(1, 18.0f);
        }
        this.v.setText(String.valueOf(btVar.a.waitSeconds));
        this.s.setVisibility(0);
        this.s.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_random_normal_circle, "drawable", "ttlive_ic_pk_random_normal_circle"));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.s, "rotation", 0.0f, 360.0f).setDuration(1000L);
        this.L = duration;
        duration.setRepeatMode(1);
        this.L.setRepeatCount(-1);
        if (Build.VERSION.SDK_INT >= 21) {
            this.L.setInterpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
        }
        this.L.start();
        if (this.F == null) {
            this.F = com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$Z_PfT1jFdd3E4rb6s2Y8jnohui4
                public final void accept(Object obj) {
                    h.this.a(btVar, (Long) obj);
                }
            });
        }
        if (this.I == null) {
            Iterator it = btVar.a.matcherList.iterator();
            while (it.hasNext()) {
                BattlePrecisionMatcher battlePrecisionMatcher = (BattlePrecisionMatcher) ZeusTransformUtils.preCheckCast(it.next(), BattlePrecisionMatcher.class, "com.byted.broadcast.lite");
                if (this.h.getOwner().getId() != battlePrecisionMatcher.userId) {
                    com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, battlePrecisionMatcher.room.getOwner().getAvatarThumb());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(bt btVar, Long l) throws Exception {
        int i = this.f4779b + 1;
        this.f4779b = i;
        if (this.v != null) {
            if (i < btVar.a.waitSeconds) {
                this.v.setText(String.valueOf(btVar.a.waitSeconds - this.f4779b));
            } else if (this.f4779b == btVar.a.waitSeconds) {
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.d.a().a(btVar.a.precisionMatchId);
            }
        }
    }

    public void c() {
        if (this.s == null) {
            return;
        }
        Disposable disposable = this.F;
        if (disposable != null && !disposable.isDisposed()) {
            this.F.dispose();
            this.F = null;
        }
        Disposable disposable2 = this.I;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.I.dispose();
            this.I = null;
        }
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.L = null;
        }
        this.s.setRotation(0.0f);
        this.u.setVisibility(8);
        this.u.clearAnimation();
        this.s.setVisibility(8);
        this.s.clearAnimation();
        this.v.setVisibility(8);
        b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
    }

    public void a(final LinkAutoMatchModel linkAutoMatchModel) {
        if (this.p == null) {
            return;
        }
        if (linkAutoMatchModel.getExpectTime() >= ap.a) {
            a(String.format(((ap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG.getValue(), ap.class, "com.byted.broadcast.lite")).f, String.valueOf(linkAutoMatchModel.getExpectTime())));
        } else {
            a(String.format(((ap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG.getValue(), ap.class, "com.byted.broadcast.lite")).g, String.valueOf(linkAutoMatchModel.getExpectTime())));
        }
        ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(n()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$Or3o0cEjLtyxEIpbN7ypTgSmJSY
            public final void accept(Object obj) {
                h.this.i((Long) obj);
            }
        });
        this.f4779b = 0;
        this.v.setVisibility(0);
        if (String.valueOf(linkAutoMatchModel.getExpectTime()).length() <= 2) {
            this.v.setTextSize(1, 24.0f);
        } else {
            this.v.setTextSize(1, 18.0f);
        }
        this.v.setText(String.valueOf(linkAutoMatchModel.getExpectTime()));
        this.D = linkAutoMatchModel;
        this.s.setVisibility(0);
        this.s.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_random_normal_circle, "drawable", "ttlive_ic_pk_random_normal_circle"));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.s, "rotation", 0.0f, 360.0f).setDuration(1000L);
        this.L = duration;
        duration.setRepeatMode(1);
        this.L.setRepeatCount(-1);
        if (Build.VERSION.SDK_INT >= 21) {
            this.L.setInterpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
        }
        this.L.start();
        if (this.F == null) {
            this.F = com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$aj8qzqIVsMBAUJWBNaEQKXWe4To
                public final void accept(Object obj) {
                    h.this.g((Long) obj);
                }
            });
        }
        if (this.I == null) {
            if (linkAutoMatchModel != null && !Lists.isEmpty(linkAutoMatchModel.getPreviewUserList())) {
                com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, ((com.bytedance.android.live.liveinteract.api.data.a) ZeusTransformUtils.preCheckCast(linkAutoMatchModel.getPreviewUserList().get(0), com.bytedance.android.live.liveinteract.api.data.a.class, "com.byted.broadcast.lite")).f4443b);
            }
            this.I = com.bytedance.android.livesdk.utils.c.b.a(2300L, TimeUnit.MILLISECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$_NpE7zXMDn6PC2qT9HoPlXRE6p0
                public final void accept(Object obj) {
                    h.this.b(linkAutoMatchModel, (Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Long l) throws Exception {
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Long l) throws Exception {
        this.f4779b++;
        com.bytedance.android.live.liveinteract.pk.a.d dVar = this.N;
        if (dVar != null && dVar.isShowing()) {
            this.N.c(this.f4779b);
        }
        if (this.D.getExpectTime() == this.f4779b) {
            a(((ap) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG.getValue(), ap.class, "com.byted.broadcast.lite")).h);
            ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(n()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$1UOg1KveEFgRe_BJXpd-f7VszdQ
                public final void accept(Object obj) {
                    h.this.h((Long) obj);
                }
            });
        }
        if (this.v != null) {
            if (this.D.getExpectTime() > this.f4779b) {
                this.v.setText(String.valueOf(this.D.getExpectTime() - this.f4779b));
                return;
            }
            this.v.setText("");
            if (this.u.getVisibility() != 0) {
                this.u.setVisibility(0);
                x.b(this.u, ZeusTransformUtils.mapRes(R.drawable.ttlive_anim_pk_random_point, "drawable", "ttlive_anim_pk_random_point"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Long l) throws Exception {
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(LinkAutoMatchModel linkAutoMatchModel, Long l) throws Exception {
        this.d++;
        if (linkAutoMatchModel == null || Lists.isEmpty(linkAutoMatchModel.getPreviewUserList())) {
            return;
        }
        List<com.bytedance.android.live.liveinteract.api.data.a> previewUserList = linkAutoMatchModel.getPreviewUserList();
        com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, ((com.bytedance.android.live.liveinteract.api.data.a) ZeusTransformUtils.preCheckCast(previewUserList.get(this.d % previewUserList.size()), com.bytedance.android.live.liveinteract.api.data.a.class, "com.byted.broadcast.lite")).f4443b);
    }

    public void b(final LinkAutoMatchModel linkAutoMatchModel) {
        if (this.p == null) {
            return;
        }
        this.u.setVisibility(8);
        this.u.clearAnimation();
        this.y.setVisibility(0);
        this.z.setVisibility(0);
        this.A.setVisibility(0);
        this.s.setVisibility(0);
        this.A.setText(String.valueOf(LiveConfigSettingKeys.LIVE_PK_SPEED_MATCH_WAIT_TIME.getValue()));
        this.f4780c = 0;
        this.s.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_random_flash_circle, "drawable", "ttlive_ic_pk_random_flash_circle"));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.s, "rotation", 0.0f, 360.0f).setDuration(1000L);
        this.M = duration;
        duration.setRepeatMode(1);
        this.M.setRepeatCount(-1);
        if (Build.VERSION.SDK_INT >= 21) {
            this.M.setInterpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
        }
        this.M.start();
        if (this.G == null) {
            this.G = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).compose(j.a()).as(n()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$7kLy72KJMd6ufH6d43Mle2xAg1E
                public final void accept(Object obj) {
                    h.this.f((Long) obj);
                }
            });
        }
        if (this.J == null) {
            if (linkAutoMatchModel != null && !Lists.isEmpty(linkAutoMatchModel.getPreviewUserList())) {
                com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, ((com.bytedance.android.live.liveinteract.api.data.a) ZeusTransformUtils.preCheckCast(linkAutoMatchModel.getPreviewUserList().get(0), com.bytedance.android.live.liveinteract.api.data.a.class, "com.byted.broadcast.lite")).f4443b);
            }
            this.d = 0;
            this.J = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(2300L, TimeUnit.MILLISECONDS).compose(j.a()).as(n()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$OxDlR8eTtLfMpYaBdyv8fS3HI_0
                public final void accept(Object obj) {
                    h.this.a(linkAutoMatchModel, (Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(Long l) throws Exception {
        int i = this.f4780c + 1;
        this.f4780c = i;
        if (this.A == null || i >= ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SPEED_MATCH_WAIT_TIME.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            return;
        }
        this.A.setText(String.valueOf(((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SPEED_MATCH_WAIT_TIME.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() - this.f4780c));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(21.6f, 18.0f);
        ofFloat.setDuration(200L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.h.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.this.A.setTextSize(1, ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        });
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LinkAutoMatchModel linkAutoMatchModel, Long l) throws Exception {
        this.d++;
        if (linkAutoMatchModel == null || Lists.isEmpty(linkAutoMatchModel.getPreviewUserList())) {
            return;
        }
        List<com.bytedance.android.live.liveinteract.api.data.a> previewUserList = linkAutoMatchModel.getPreviewUserList();
        com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, ((com.bytedance.android.live.liveinteract.api.data.a) ZeusTransformUtils.preCheckCast(previewUserList.get(this.d & previewUserList.size()), com.bytedance.android.live.liveinteract.api.data.a.class, "com.byted.broadcast.lite")).f4443b);
    }

    public void a(final com.bytedance.android.live.liveinteract.multianchor.g.a aVar) {
        if (this.p == null) {
            return;
        }
        this.f4779b = 0;
        this.v.setVisibility(0);
        if (String.valueOf(aVar.d).length() <= 2) {
            this.v.setTextSize(1, 24.0f);
        } else {
            this.v.setTextSize(1, 18.0f);
        }
        this.v.setText(String.valueOf(aVar.d));
        this.E = aVar;
        this.s.setVisibility(0);
        this.s.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_random_normal_circle, "drawable", "ttlive_ic_pk_random_normal_circle"));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.s, "rotation", 0.0f, 360.0f).setDuration(1000L);
        this.L = duration;
        duration.setRepeatMode(1);
        this.L.setRepeatCount(-1);
        if (Build.VERSION.SDK_INT >= 21) {
            this.L.setInterpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
        }
        this.L.start();
        if (this.H == null) {
            this.H = com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$UXK00yeSVU4s57H99n39_sPzocA
                public final void accept(Object obj) {
                    h.this.e((Long) obj);
                }
            });
        }
        if (this.K == null) {
            if (!Lists.isEmpty(aVar.f5651c)) {
                com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, ((com.bytedance.android.live.liveinteract.multianchor.g.b) ZeusTransformUtils.preCheckCast(aVar.f5651c.get(0), com.bytedance.android.live.liveinteract.multianchor.g.b.class, "com.byted.broadcast.lite")).f5653b);
            }
            this.K = com.bytedance.android.livesdk.utils.c.b.a(2300L, TimeUnit.MILLISECONDS).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$oYrYzGS81JR8iWudVFeqmdNbrH4
                public final void accept(Object obj) {
                    h.this.a(aVar, (Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Long l) throws Exception {
        this.f4779b++;
        AnchorLinkRandomMatchDialog anchorLinkRandomMatchDialog = this.O;
        if (anchorLinkRandomMatchDialog != null && anchorLinkRandomMatchDialog.isShowing()) {
            this.O.c(this.f4779b);
        }
        a aVar = this.B;
        if (aVar != null) {
            aVar.d(this.f4779b);
        }
        if (this.v != null) {
            if (this.E.d > this.f4779b) {
                this.v.setText(String.valueOf(this.E.d - this.f4779b));
                return;
            }
            this.v.setText("");
            if (this.u.getVisibility() != 0) {
                this.u.setVisibility(0);
                x.b(this.u, ZeusTransformUtils.mapRes(R.drawable.ttlive_anim_pk_random_point, "drawable", "ttlive_anim_pk_random_point"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.liveinteract.multianchor.g.a aVar, Long l) throws Exception {
        this.d++;
        if (Lists.isEmpty(aVar.f5651c)) {
            return;
        }
        List<com.bytedance.android.live.liveinteract.multianchor.g.b> list = aVar.f5651c;
        com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, ((com.bytedance.android.live.liveinteract.multianchor.g.b) ZeusTransformUtils.preCheckCast(list.get(this.d % list.size()), com.bytedance.android.live.liveinteract.multianchor.g.b.class, "com.byted.broadcast.lite")).f5653b);
    }

    public void d() {
        if (this.s == null) {
            return;
        }
        Disposable disposable = this.F;
        if (disposable != null && !disposable.isDisposed()) {
            this.F.dispose();
            this.F = null;
        }
        Disposable disposable2 = this.I;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.I.dispose();
            this.I = null;
        }
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.L = null;
        }
        this.s.setRotation(0.0f);
        this.u.setVisibility(8);
        this.u.clearAnimation();
        this.D = null;
        this.s.setVisibility(8);
        this.s.clearAnimation();
        this.v.setVisibility(8);
        b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
    }

    public void e() {
        if (this.s == null) {
            return;
        }
        Disposable disposable = this.G;
        if (disposable != null && !disposable.isDisposed()) {
            this.G.dispose();
            this.G = null;
        }
        Disposable disposable2 = this.J;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.J.dispose();
            this.J = null;
        }
        ObjectAnimator objectAnimator = this.M;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.M = null;
        }
        this.s.setRotation(0.0f);
        this.u.setVisibility(8);
        this.u.clearAnimation();
        this.s.setVisibility(8);
        this.s.clearAnimation();
        this.y.setVisibility(8);
        this.z.setVisibility(8);
        this.A.setVisibility(8);
        b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
    }

    public void f() {
        com.bytedance.android.live.linkpk.c.h().aX = false;
        AnchorLinkRandomMatchDialog anchorLinkRandomMatchDialog = this.O;
        if (anchorLinkRandomMatchDialog != null && anchorLinkRandomMatchDialog.isShowing()) {
            this.O.dismiss();
            if (this.O.getG() != null && this.O.getG().isShowing()) {
                this.O.getG().dismiss();
            }
        }
        if (this.s == null) {
            return;
        }
        Disposable disposable = this.H;
        if (disposable != null && !disposable.isDisposed()) {
            this.H.dispose();
            this.H = null;
        }
        Disposable disposable2 = this.K;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.K.dispose();
            this.K = null;
        }
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.L = null;
        }
        this.s.setRotation(0.0f);
        this.u.setVisibility(8);
        this.u.clearAnimation();
        this.E = null;
        this.s.setVisibility(8);
        this.s.clearAnimation();
        this.v.setVisibility(8);
        b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
    }

    public void g() {
        View view = this.p;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public com.bytedance.android.livesdk.LiveDialogFragment h() {
        this.N = new com.bytedance.android.live.liveinteract.pk.a.d();
        if (this.D == null) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_loading, "string", "ttlive_live_loading"));
            return this.N;
        }
        com.bytedance.android.live.liveinteract.pk.a.d dVar = new com.bytedance.android.live.liveinteract.pk.a.d();
        this.N = dVar;
        dVar.a(this.D);
        this.N.a(this.f4779b);
        this.N.a(this.j);
        this.N.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b(this.e), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "PkRandomMatchDialog");
        return this.N;
    }

    public com.bytedance.android.livesdk.LiveDialogFragment i() {
        if (this.E == null) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_loading, "string", "ttlive_live_loading"));
            AnchorLinkRandomMatchDialog anchorLinkRandomMatchDialog = new AnchorLinkRandomMatchDialog();
            this.O = anchorLinkRandomMatchDialog;
            return anchorLinkRandomMatchDialog;
        }
        AnchorLinkRandomMatchDialog anchorLinkRandomMatchDialog2 = this.O;
        if (anchorLinkRandomMatchDialog2 != null && anchorLinkRandomMatchDialog2.isShowing()) {
            this.O.dismiss();
            this.O = null;
        }
        AnchorLinkRandomMatchDialog anchorLinkRandomMatchDialog3 = new AnchorLinkRandomMatchDialog();
        this.O = anchorLinkRandomMatchDialog3;
        anchorLinkRandomMatchDialog3.a(this.E);
        this.O.a(this.f4779b);
        this.O.a(this.j);
        this.O.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b(this.e), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "AnchorLinkRandomMatchDialog");
        return this.O;
    }

    public int j() {
        return this.f4779b;
    }

    public void b(int i) {
        HSImageView hSImageView = this.q;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
            this.q.setImageResource(i);
        }
    }

    public int k() {
        return this.P;
    }

    public void c(int i) {
        if (this.g) {
            this.P = i;
            if (i == 1) {
                this.k = false;
                this.m = false;
                this.q.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(((ax) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_MULTI_ANCHOR_ICON_OPTIMIZE.getValue(), ax.class, "com.byted.broadcast.lite")).a()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
                this.q.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
                return;
            }
            if (i == 2) {
                this.k = false;
                this.m = false;
                this.q.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(((ax) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_MULTI_ANCHOR_ICON_OPTIMIZE.getValue(), ax.class, "com.byted.broadcast.lite")).b()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
                this.q.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
                return;
            }
            this.k = true;
            this.m = true;
            this.q.clearAnimation();
            b(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_pk, "drawable", "ttlive_selector_action_btn_pk"));
        }
    }

    public void l() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.m.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.g) {
            com.bytedance.android.livesdk.ao.b.m.setValue(false);
            a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_clean_tip, "string", "ttlive_live_interact_pk_clean_tip")));
            ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(n()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$p6HXwfDGlEg-FZWXVLQDP4cPyTw
                public final void accept(Object obj) {
                    h.this.d((Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Long l) throws Exception {
        m();
    }

    private void a(String str) {
        m();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.e), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_pk_tip, "layout", "ttlive_view_popup_pk_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
        textView.setText(str);
        com.bytedance.android.livesdk.popup.b c2 = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.e).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c();
        this.o = c2;
        c2.a(this.p, 1, 0, an.a(1.0f), an.a(-4.0f));
        UIUtils.updateLayoutMargin(findViewById, (int) (this.p.getX() + (this.p.getWidth() / 2)), -3, -3, -3);
    }

    private void b(String str) {
        m();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.e), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_pk_tip, "layout", "ttlive_view_popup_pk_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
        textView.setText(str);
        com.bytedance.android.livesdk.popup.b c2 = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.e).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(false), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).b(false), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c();
        this.o = c2;
        c2.g().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$-VCccLUKe2wOpjZZdzpS8bG0vkE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.this.a(view);
            }
        });
        this.o.a(this.p, 1, 0, an.a(1.0f), an.a(-4.0f));
        UIUtils.updateLayoutMargin(findViewById, (int) (this.p.getX() + (this.p.getWidth() / 2)), -3, -3, -3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        r();
    }

    public void m() {
        com.bytedance.android.livesdk.popup.b bVar = this.o;
        if (bVar == null || !bVar.i()) {
            return;
        }
        this.o.j();
    }

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> n() {
        return com.bytedance.android.live.core.rxutils.autodispose.d.a(this.C);
    }

    public void a(float f) {
        View view = this.p;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            if (ZeusTransformUtils.instanceOf(bVar2, DailyRankMessage.class)) {
                DailyRankMessage dailyRankMessage = (DailyRankMessage) ZeusTransformUtils.preCheckCast(bVar2, DailyRankMessage.class, "com.byted.broadcast.lite");
                if (dailyRankMessage.getRankMessageType() != 6 || dailyRankMessage.getRank() == 0 || dailyRankMessage.getRank() > 200) {
                    return;
                }
                o();
                return;
            }
            if (ZeusTransformUtils.instanceOf(bVar2, cc.class)) {
                cc ccVar = (cc) ZeusTransformUtils.preCheckCast(bVar2, cc.class, "com.byted.broadcast.lite");
                if (ccVar.a != null && ccVar.a.bubbleType == PKIconBubble.PKIconBubbleType.PKIconBubbleTypeStarActivity.ordinal()) {
                    a(ccVar.a);
                    return;
                }
                if (ccVar.a != null && ccVar.a.bubbleType == PKIconBubble.PKIconBubbleType.PKIconBubbleTypeFateMatch.ordinal()) {
                    b(ccVar.a);
                    return;
                }
                String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_followed_online_tips, "string", "ttlive_interact_pk_followed_online_tips"));
                if (ccVar.a.displayTest != PKIconBubble.EMPTY_TEXT) {
                    a2 = ccVar.a.displayTest.getDefaultPattern();
                }
                a(ccVar.a.getDisplayIcon(), a2);
            }
        }
    }

    public void o() {
        if (com.bytedance.android.live.core.utils.l.c(this.j)) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.j.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            if ((intValue == 0 || com.bytedance.android.live.liveinteract.api.l.b(intValue, 2)) && !this.k) {
            }
        }
    }

    public void a(ImageModel imageModel, String str) {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ENABLE_FOLLOWED_ONLINE_POPUP.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.j.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            if ((intValue == 0 || com.bytedance.android.live.liveinteract.api.l.b(intValue, 2)) && this.m && !this.n) {
                if (imageModel != null) {
                    a(imageModel);
                }
                if (str != null && !str.isEmpty()) {
                    b(str);
                } else {
                    b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_followed_online_tips, "string", "ttlive_interact_pk_followed_online_tips")));
                }
                this.n = true;
                ((ac) ZeusTransformUtils.preCheckCast(Single.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(n()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$fsEDSjyo5qEjZs9aY5rOIfT3L-s
                    public final void accept(Object obj) {
                        h.this.c((Long) obj);
                    }
                });
                com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_mutual_online_pop_show", new Object[]{Room.class, s.class});
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Long l) throws Exception {
        m();
        s();
        this.n = false;
    }

    public void a(final PKIconBubble pKIconBubble) {
        if (pKIconBubble == null) {
            return;
        }
        m();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.e), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_pk_tip, "layout", "ttlive_view_popup_pk_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_click_guide, "id", "ic_click_guide"));
        if (pKIconBubble.displayTest != null) {
            textView.setText(com.bytedance.android.livesdk.chatroom.l.e.a(pKIconBubble.displayTest));
        }
        this.o = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.e).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(false), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).b(false), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c();
        if (pKIconBubble.schema != null) {
            findViewById2.setVisibility(0);
            if (TTLiveService.getLiveService() != null) {
                this.o.g().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$VgNZVtlEq5epRsp6F_yOMXmlkgE
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        h.this.a(pKIconBubble, view);
                    }
                });
            }
        }
        this.o.a(this.p, 1, 3, 0, an.a(-4.0f));
        UIUtils.updateLayoutMargin(findViewById, an.a(12.0f), -3, -3, -3);
        ((ac) ZeusTransformUtils.preCheckCast(Single.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(n()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$21HUpLN6EYVDbx4lD8j4V7UCQyM
            public final void accept(Object obj) {
                h.this.b((Long) obj);
            }
        });
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_level_month_bubble_show", new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PKIconBubble pKIconBubble, View view) {
        TTLiveService.getLiveService().handleSchema(this.e, Uri.parse(pKIconBubble.schema));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_level_month_bubble_click", new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Long l) throws Exception {
        m();
    }

    private void b(PKIconBubble pKIconBubble) {
        if (pKIconBubble == null) {
            return;
        }
        m();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.e), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_pk_tip, "layout", "ttlive_view_popup_pk_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
        if (pKIconBubble.displayTest != null) {
            textView.setText(com.bytedance.android.livesdk.chatroom.l.e.a(pKIconBubble.displayTest));
        }
        com.bytedance.android.livesdk.popup.b c2 = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.e).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(false), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).b(false), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c();
        this.o = c2;
        c2.a(this.p, 1, 0, an.a(1.0f), an.a(-4.0f));
        UIUtils.updateLayoutMargin(findViewById, (int) (this.p.getX() + (this.p.getWidth() / 2)), -3, -3, -3);
        ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(n()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$h$nYqcm_-umWtbYccyPnPWvs25_0g
            public final void accept(Object obj) {
                h.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        m();
    }

    private void a(ImageModel imageModel) {
        com.bytedance.android.livesdk.chatroom.utils.l.b(this.r, imageModel);
        this.r.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.r, "scaleX", 0.5f, 1.0f), ObjectAnimator.ofFloat(this.r, "scaleY", 0.5f, 1.0f));
        animatorSet.setDuration(400L);
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet.setInterpolator(new PathInterpolator(0.26f, 1.0f, 0.48f, 1.0f));
        }
        animatorSet.start();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.r, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(150L);
        ofFloat.start();
    }

    private void s() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.r, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.start();
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.h.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                h.this.r.setVisibility(8);
            }
        });
    }
}

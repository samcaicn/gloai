package com.bytedance.android.livesdk.chatroom.end;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.media.Media;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ap;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.depend.Properties;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.api.BannerRetrofitApi;
import com.bytedance.android.livesdk.chatroom.end.TopFansLayout;
import com.bytedance.android.livesdk.chatroom.end.b;
import com.bytedance.android.livesdk.chatroom.model.z;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.utils.x;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.c.v;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.aj;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;

/* compiled from: LiveBroadcastEndFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends d implements com.bytedance.android.live.room.g, OnBackPressedListener, WeakHandler.IHandler {
    private static String e = "sslocal://webcast_webview?url=https%3A%2F%2Fwj.toutiao.com%2F6K0526Um%2F%3Fbanner_id%3D373&type=fullscreen&title=&hide_more=0&hide_nav_bar=0&hide_status_bar=0";
    private ImageView A;
    private ImageView B;
    private TextView C;
    private View D;
    private TextView E;
    private TextView F;
    private TextView G;
    private View H;
    private boolean I;
    private String J;
    private List<com.bytedance.android.live.base.model.media.e> K;
    private String L;
    private CharSequence M;
    private CharSequence N;
    private CharSequence O;
    private String P;
    private Activity T;
    private OnBackPressedListener U;
    private long V;
    private com.bytedance.android.live.broadcast.api.b W;
    private TextView X;
    private View Y;
    private ImageView Z;
    private ViewPropertyAnimator aa;
    private TopFansLayout ac;
    private View ad;
    private View ae;
    private TextView af;
    private Group ag;
    private View ah;
    private View ai;
    private boolean aj;
    private long ak;
    private float al;
    private long am;
    private float an;
    private TextView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private HSImageView k;
    private LinearLayout l;
    private LinearLayout m;
    private View n;
    private View o;
    private View p;
    private View q;
    private HSImageView r;
    private HSImageView s;
    private ImageView t;
    private ImageView u;
    private VHeadView v;
    private TextView w;
    private ImageView x;
    private TextView y;
    private TextView z;
    private boolean Q = false;
    private final CompositeDisposable R = new CompositeDisposable();
    private WeakHandler S = new WeakHandler(this);
    private boolean ab = true;
    private View.OnClickListener ao = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.end.b.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == ZeusTransformUtils.mapRes(R.id.back_to_main, "id", "back_to_main")) {
                b.this.g();
                return;
            }
            if (id == ZeusTransformUtils.mapRes(R.id.title_user_avatar, "id", "title_user_avatar")) {
                b.this.f();
                return;
            }
            if (id == ZeusTransformUtils.mapRes(R.id.first_video, "id", "first_video")) {
                b.this.a(0, "live_ending");
                return;
            }
            if (id == ZeusTransformUtils.mapRes(R.id.second_video, "id", "second_video")) {
                b.this.a(0, "anchor_live_ending");
                return;
            }
            if (id == ZeusTransformUtils.mapRes(R.id.third_video, "id", "third_video")) {
                b.this.a(1, "anchor_live_ending");
                return;
            }
            if (id == ZeusTransformUtils.mapRes(R.id.btn_record, "id", "btn_record")) {
                b.this.I = true;
                TTLiveSDKContext.getHostService().b().pref().setBoolean(Properties.CLICK_RECORD_BUTTON_IN_END_LIVE, b.this.I);
                b.this.y.setVisibility(8);
                if (b.this.W != null) {
                    b.this.W.a();
                }
                h.a().a("pm_live_take_video_add", new Object[]{new s().b("live_take").f("click").a("anchor_live_ending"), new v()});
                PluginType pluginType = PluginType.Camera;
                if (pluginType.isInstalled()) {
                    b.this.e();
                    return;
                } else {
                    pluginType.checkInstall((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "live_end", new AnonymousClass1());
                    return;
                }
            }
            if (id == ZeusTransformUtils.mapRes(R.id.cheats_layout, "id", "cheats_layout") || id == ZeusTransformUtils.mapRes(R.id.tv_cheats, "id", "tv_cheats") || id == ZeusTransformUtils.mapRes(R.id.live_cheats_detail, "id", "live_cheats_detail")) {
                HashMap hashMap = new HashMap();
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(b.this.a.getId()));
                hashMap.put("anchor_id", b.this.a.getOwner().getId());
                hashMap.put("event_page", "anchor_live_ending");
                h.a().a("livesdk_live_assit_guide_click", hashMap, new Object[0]);
                if (b.this.aj) {
                    com.bytedance.android.livesdk.al.h.k().i().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(new UrlBuilder(b.e).build()));
                    return;
                }
                return;
            }
            if (id != ZeusTransformUtils.mapRes(R.id.watch_user_layout, "id", "watch_user_layout")) {
                if (!view.equals(b.this.af)) {
                    if ((view.equals(b.this.ae) || view.equals(b.this.ad)) && b.this.isViewValid()) {
                        int i = b.this.ag.getVisibility() == 0 ? 8 : 0;
                        b.this.ag.setVisibility(i);
                        if (i == 0) {
                            b.this.ae.animate().rotation(180.0f).start();
                            return;
                        } else {
                            b.this.ae.animate().rotation(0.0f).start();
                            return;
                        }
                    }
                    return;
                }
                if (b.this.isViewValid()) {
                    ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).showOrders((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), b.this.P);
                    return;
                }
                return;
            }
            if (AppConstants.IS_I18N) {
                return;
            }
            h.a().a("pm_live_take_count_click", new Object[]{new s().b("live_take").f("click").a("anchor_live_ending"), new v()});
            b.this.D.setVisibility(0);
            b.this.D.setPivotY(0.0f);
            b bVar = b.this;
            bVar.aa = bVar.D.animate().scaleY(b.this.ab ? 0.0f : 1.0f).setDuration(200L).setListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.chatroom.end.b.2.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    b.this.Y.setClickable(true);
                }
            });
            b.this.l.animate().translationYBy(!b.this.ab ? UIUtils.dip2Px((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.T, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), 56.0f) : -UIUtils.dip2Px((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.T, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), 56.0f)).setDuration(200L).start();
            if (b.this.ah != null) {
                b.this.ah.animate().translationYBy(!b.this.ab ? UIUtils.dip2Px((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.T, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), 56.0f) : -UIUtils.dip2Px((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.T, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), 56.0f)).setDuration(200L).start();
            }
            b.this.aa.start();
            b.this.Z.animate().rotationBy(180.0f).setDuration(200L).start();
            b.this.Y.setClickable(false);
            b.this.ab = !r13.ab;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LiveBroadcastEndFragment.java */
        /* renamed from: com.bytedance.android.livesdk.chatroom.end.b$2$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public class AnonymousClass1 implements IHostPlugin.Callback {
            @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin.Callback
            public void onCancel(String str) {
            }

            AnonymousClass1() {
            }

            @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin.Callback
            public void onSuccess(String str) {
                b.this.R.add(((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).loadShortVideoRes().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$b$2$1$8CnxCCsri0aq8fwPuNGeHrycAxc
                    public final void accept(Object obj) {
                        b.AnonymousClass2.AnonymousClass1.this.a((Integer) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$b$2$1$TLVSHOQ-iiqiTTNZcfrUrcR6GWc
                    public final void accept(Object obj) {
                        b.AnonymousClass2.AnonymousClass1.a((Throwable) obj);
                    }
                }));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void a(Integer num) throws Exception {
                if (num.equals(2)) {
                    b.this.e();
                } else if (num.equals(1)) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_res_copy_tip, "string", "ttlive_res_copy_tip"));
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_res_copy_failed, "string", "ttlive_res_copy_failed"));
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void a(Throwable th) throws Exception {
                Logger.e(th.getMessage());
            }
        }
    };

    private void c(Room room) {
    }

    private void h() {
    }

    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
        this.L = bundle.getString("live_end_banned_url", null);
        this.M = bundle.getCharSequence("live_end_banned_title", null);
        this.N = bundle.getCharSequence("live_end_banned_reason", null);
        this.O = bundle.getCharSequence("live_end_banned_content", null);
        this.ak = bundle.getLong("live_end_ui_float_time", -1L);
        this.al = bundle.getFloat("live_end_ui_float_time_percent", -1.0f);
        this.am = bundle.getLong("live_end_ui_snapped_time", -1L);
        this.an = bundle.getFloat("live_end_ui_snapped_time_percent", -1.0f);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.a == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.backtrack.c.a(com.bytedance.android.livesdk.utils.b.c(), this.a.getOwner().getId(), String.valueOf(this.a.getId()), this.a.getStreamType());
        com.bytedance.android.livesdk.chatroom.bl.e.a().b(this.S, this.a.getId(), "in_anchor_finish", 12);
        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).setCurrentRoom(null);
        HashMap hashMap = new HashMap();
        hashMap.put("is_null", true);
        hashMap.put("from", "LiveBroadcastEndFragment");
        h.a().a("livesdk_set_current_room", new Object[]{hashMap});
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_end, "layout", "ttlive_fragment_live_end"), viewGroup, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        d();
        h();
        if (this.a == null) {
            return;
        }
        User owner = this.a.getOwner();
        if (owner != null) {
            x.a(this.v, owner.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            this.w.setText(owner.getNickName());
        }
        this.x.setVisibility(0);
        if (AppConstants.IS_I18N) {
            this.C.setVisibility(8);
        } else {
            this.C.setVisibility(0);
        }
        if (owner != null && TextUtils.equals(owner.getId(), TTLiveSDKContext.getHostService().g().b())) {
            TTLiveSDKContext.getHostService().g().a(true);
        }
        float screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) / UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (owner != null) {
            l.a(this.k, owner.getAvatarLarge(), (com.facebook.imagepipeline.k.d) new aj(8, screenWidth, (aj.a) null));
        }
        this.z.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_video, "string", "ttlive_live_end_video"));
        this.y.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_btn_hint_v2, "string", "ttlive_record_btn_hint_v2"), new Object[]{((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).getHostWalletSetting().get("vcd_point_mark")}));
        this.y.setVisibility((this.I || AppConstants.IS_I18N) ? 4 : 0);
        com.bytedance.android.live.liveinteract.api.a.a.a.a().a(0);
        long j = 0;
        if (this.a.getId() > 0 && this.a.getId() == ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.v.getValue(), Long.class, "com.byted.broadcast.lite")).longValue()) {
            j = Math.max(0L, SystemClock.elapsedRealtime() - ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.w.getValue(), Long.class, "com.byted.broadcast.lite")).longValue());
        }
        UIUtils.setText(this.X, ZeusTransformUtils.getResources(this.T, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_time, "string", "ttlive_broadcast_time"), at.b((int) j)));
        if (!TextUtils.isEmpty(this.L)) {
            c();
        }
        ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).onLiveEnd();
        b();
    }

    public void onStart() {
        super.onStart();
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.d
    public void onResume() {
        super.onResume();
    }

    private void b() {
        this.H.setClickable(false);
        ((BannerRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(BannerRetrofitApi.class), BannerRetrofitApi.class, "com.byted.broadcast.lite")).queryLiveEndPageBanner().compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$b$2UPE5fL9kKznnVczRfEBc6E37Dk
            public final void accept(Object obj) {
                b.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$b$8v7gemTbiL6MHvo4xKPQhl5Firc
            public final void accept(Object obj) {
                com.bytedance.android.live.core.b.a.e("ttlive_room", "banner config wrong");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        a((z) ZeusTransformUtils.preCheckCast(dVar.data, z.class, "com.byted.broadcast.lite"));
    }

    private void c() {
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.L).b(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_ban_info, "string", "ttlive_ban_info"))).b(true).a();
    }

    private void d() {
        this.n = b(ZeusTransformUtils.mapRes(R.id.adapted_end_container, "id", "adapted_end_container"));
        this.g = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.watch_user_count, "id", "watch_user_count")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.watch_user_count_text, "id", "watch_user_count_text")), TextView.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.new_fans_count, "id", "new_fans_count")), TextView.class, "com.byted.broadcast.lite");
        this.j = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.contribution_count, "id", "contribution_count")), TextView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ticket_count, "id", "ticket_count")), TextView.class, "com.byted.broadcast.lite");
        View b = b(ZeusTransformUtils.mapRes(R.id.back_to_main, "id", "back_to_main"));
        LiveAccessibilityHelper.a(b, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_back_to_main, "string", "ttlive_broadcast_back_to_main")));
        this.k = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.live_end_play_background, "id", "live_end_play_background")), HSImageView.class, "com.byted.broadcast.lite");
        this.l = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.scroll_items_body, "id", "scroll_items_body")), LinearLayout.class, "com.byted.broadcast.lite");
        this.m = (LinearLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.contribution_list_layout, "id", "contribution_list_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        this.ac = (TopFansLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.top_user_container, "id", "top_user_container")), TopFansLayout.class, "com.byted.broadcast.lite");
        this.o = b(ZeusTransformUtils.mapRes(R.id.video, "id", FileUtils.VIDEO));
        this.p = b(ZeusTransformUtils.mapRes(R.id.second_video, "id", "second_video"));
        this.q = b(ZeusTransformUtils.mapRes(R.id.third_video, "id", "third_video"));
        this.r = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.video_cover_second, "id", "video_cover_second")), HSImageView.class, "com.byted.broadcast.lite");
        this.s = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.video_cover_third, "id", "video_cover_third")), HSImageView.class, "com.byted.broadcast.lite");
        this.t = (ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.second_play_btn, "id", "second_play_btn")), ImageView.class, "com.byted.broadcast.lite");
        this.u = (ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.third_play_btn, "id", "third_play_btn")), ImageView.class, "com.byted.broadcast.lite");
        this.o.setVisibility(8);
        this.v = (VHeadView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.title_user_avatar, "id", "title_user_avatar")), VHeadView.class, "com.byted.broadcast.lite");
        this.w = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.title_user_nickname, "id", "title_user_nickname")), TextView.class, "com.byted.broadcast.lite");
        this.y = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.record_hint, "id", "record_hint")), TextView.class, "com.byted.broadcast.lite");
        this.x = (ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.btn_record, "id", "btn_record")), ImageView.class, "com.byted.broadcast.lite");
        this.z = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.video_suffix, "id", "video_suffix")), TextView.class, "com.byted.broadcast.lite");
        this.A = (ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.img_holder1, "id", "img_holder1")), ImageView.class, "com.byted.broadcast.lite");
        this.B = (ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.img_holder2, "id", "img_holder2")), ImageView.class, "com.byted.broadcast.lite");
        this.C = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.tv_cheats, "id", "tv_cheats")), TextView.class, "com.byted.broadcast.lite");
        this.X = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.live_broadcast_time, "id", "live_broadcast_time")), TextView.class, "com.byted.broadcast.lite");
        this.Y = b(ZeusTransformUtils.mapRes(R.id.watch_user_layout, "id", "watch_user_layout"));
        this.Z = (ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.live_watch_triangle, "id", "live_watch_triangle")), ImageView.class, "com.byted.broadcast.lite");
        this.D = b(ZeusTransformUtils.mapRes(R.id.user_composition_layout, "id", "user_composition_layout"));
        this.E = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.live_city_percent, "id", "live_city_percent")), TextView.class, "com.byted.broadcast.lite");
        this.F = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.live_recommend_percent, "id", "live_recommend_percent")), TextView.class, "com.byted.broadcast.lite");
        this.G = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.live_follow_percent, "id", "live_follow_percent")), TextView.class, "com.byted.broadcast.lite");
        this.H = b(ZeusTransformUtils.mapRes(R.id.cheats_layout, "id", "cheats_layout"));
        View b2 = b(ZeusTransformUtils.mapRes(R.id.feedback, "id", "feedback"));
        this.ai = b2;
        b2.setOnClickListener(this.ao);
        this.Y.setOnClickListener(this.ao);
        this.x.setOnClickListener(this.ao);
        b.setOnClickListener(this.ao);
        this.v.setOnClickListener(this.ao);
        this.C.setOnClickListener(this.ao);
        this.H.setOnClickListener(this.ao);
        b(ZeusTransformUtils.mapRes(R.id.live_cheats_detail, "id", "live_cheats_detail")).setOnClickListener(this.ao);
        ((TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.ticket_count_text, "id", "ticket_count_text")), TextView.class, "com.byted.broadcast.lite")).setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_ticket_count_label, "string", "ttlive_live_end_ticket_count_label")));
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live");
        hashMap.put("event_type", "show");
        hashMap.put("event_module", "live");
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, this.a == null ? IHostAction.IBeautyValueChangeService.GENDER_MALE : String.valueOf(this.a.getId()));
        hashMap.put("user_id", this.a == null ? TTLiveSDKContext.getHostService().g().b() : this.a.getOwner().getId());
        h.a().a("live_assit_guide_show", hashMap, new Object[0]);
    }

    public void onStop() {
        super.onStop();
        ViewPropertyAnimator viewPropertyAnimator = this.aa;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    private void a(Room room) {
        if (room == null || room.getStats() == null) {
            return;
        }
        if (room.isLiveTypeAudio()) {
            this.f.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_listen_user_count_label, "string", "ttlive_live_end_listen_user_count_label"));
        }
        RoomStats stats = room.getStats();
        long totalUser = stats.getTotalUser();
        String a = com.bytedance.android.live.core.utils.j.a(totalUser);
        if (com.bytedance.android.live.core.utils.j.h(totalUser)) {
            this.g.setText(ap.a(a, 0.6777f, a.length() - 1, a.length()));
        } else {
            this.g.setText(a);
        }
        String b = com.bytedance.android.live.core.utils.j.b(stats.getTicket());
        if (com.bytedance.android.live.core.utils.j.h(stats.getTicket())) {
            this.h.setText(ap.a(b, 0.6777f, b.length() - 1, b.length()));
        } else {
            this.h.setText(b);
        }
        this.Z.setRotation(180.0f);
        if (!AppConstants.IS_I18N) {
            c(room);
        }
        User owner = this.a.getOwner();
        if (owner != null && owner.isFollowing()) {
            this.c = true;
        }
        if (Lists.isEmpty(room.getTopFanTickets())) {
            UIUtils.setViewVisibility(this.m, 8);
        } else {
            this.ac.a(this.T, this, room, this.J);
            this.ac.setTopFansCallBack(new TopFansLayout.a() { // from class: com.bytedance.android.livesdk.chatroom.end.b.1
                @Override // com.bytedance.android.livesdk.chatroom.end.TopFansLayout.a
                public void a() {
                    b.this.m.setVisibility(8);
                }
            });
        }
        b(room);
    }

    private void a(z zVar) {
        int parseColor;
        if (zVar != null && zVar.a() != null) {
            z.a aVar = zVar.a().size() > 0 ? (z.a) ZeusTransformUtils.preCheckCast(zVar.a().get(0), z.a.class, "com.byted.broadcast.lite") : null;
            if (aVar != null) {
                this.aj = true;
                this.C.setText(aVar.b());
                e = aVar.a();
                try {
                    parseColor = Color.parseColor(aVar.c());
                } catch (Exception unused) {
                    parseColor = Color.parseColor("#a3ffffff");
                }
                if (parseColor != -1) {
                    this.C.setTextColor(parseColor);
                }
            } else {
                this.aj = false;
                this.C.setText(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_cheats_tip, "string", "ttlive_live_end_cheats_tip")));
                this.C.setTextColor(Color.parseColor("#a3ffffff"));
            }
        } else {
            this.aj = false;
            this.C.setText(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_cheats_tip, "string", "ttlive_live_end_cheats_tip")));
            this.C.setTextColor(Color.parseColor("#a3ffffff"));
        }
        if (this.aj) {
            UIUtils.setViewVisibility(this.H, 0);
        } else {
            UIUtils.setViewVisibility(this.H, 8);
        }
        this.H.setClickable(true);
    }

    private void b(Room room) {
        if (room.getStats() == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.S.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.end.b.3
            @Override // java.lang.Runnable
            public void run() {
                if (TTLiveSDKContext.getHostService().c().startVideoRecordActivity((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.T, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "live_end_dialog")) {
                    ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.T, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).finish();
                }
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        Activity activity;
        List<com.bytedance.android.live.base.model.media.e> list;
        if (SystemClock.elapsedRealtime() - this.V < 1000 || (activity = this.T) == null || activity.isFinishing() || (list = this.K) == null || i > list.size() - 1) {
            return;
        }
        com.bytedance.android.live.base.model.media.e eVar = (com.bytedance.android.live.base.model.media.e) ZeusTransformUtils.preCheckCast(this.K.get(i), com.bytedance.android.live.base.model.media.e.class, "com.byted.broadcast.lite");
        this.V = SystemClock.elapsedRealtime();
        ((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).openVideoDetailPage(eVar.b(), str);
    }

    public void handleMsg(Message message) {
        Activity activity = this.T;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        int i = message.what;
        if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
            if (!(AppConstants.IS_I18N && (i == 21 || i == 22)) && ZeusTransformUtils.instanceOf(message.obj, com.bytedance.android.live.base.c.b.class)) {
                com.bytedance.android.live.uikit.c.a.a(this.T, ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(message.obj, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
                return;
            }
            return;
        }
        if (12 == i && ZeusTransformUtils.instanceOf(message.obj, Room.class)) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(message.obj, Room.class, "com.byted.broadcast.lite");
            a(room);
            HashMap hashMap = new HashMap();
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            hashMap.put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
            hashMap.put("streaming_type", this.a.isThirdParty ? "thirdparty" : "general");
            hashMap.put("floating_unflod_duration", String.valueOf(this.ak));
            hashMap.put("floating_unflod_duration_proportion", String.valueOf(this.al));
            hashMap.put("floating_flod_duration", String.valueOf(this.am));
            hashMap.put("floating_flod_duration_proportion", String.valueOf(this.an));
            h.a().a("live_over", hashMap, new Object[]{new s().a("live_take_page").f("click").b("live_take")});
        }
        if (21 == i) {
            List<com.bytedance.android.live.base.model.media.e> list = (List) ZeusTransformUtils.preCheckCast(message.obj, List.class, "com.byted.broadcast.lite");
            this.K = list;
            a(list);
        }
    }

    private void a(List<com.bytedance.android.live.base.model.media.e> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        if (size <= 0) {
            this.A.setVisibility(0);
            this.B.setVisibility(0);
        }
        if (size == 1) {
            this.B.setVisibility(0);
        }
        for (int i = 0; i < size; i++) {
            com.bytedance.android.live.base.model.media.e eVar = (com.bytedance.android.live.base.model.media.e) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.android.live.base.model.media.e.class, "com.byted.broadcast.lite");
            if (eVar != null && eVar.a() != null) {
                if (i == 0) {
                    l.a(this.r, eVar.a());
                    this.t.setVisibility(0);
                    this.p.setOnClickListener(this.ao);
                }
                if (i == 1) {
                    l.a(this.s, eVar.a());
                    this.u.setVisibility(0);
                    this.q.setOnClickListener(this.ao);
                }
                a(this.a, eVar, true, null);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        WeakHandler weakHandler = this.S;
        if (weakHandler != null) {
            weakHandler.removeCallbacks((Runnable) null);
        }
        this.R.clear();
    }

    private void a(Room room, com.bytedance.android.live.base.model.media.e eVar, boolean z, String str) {
        Media a;
        if (room == null || (a = a(eVar)) == null) {
            return;
        }
        String str2 = z ? "anchor_live_ending" : "live_ending";
        long id = room.getId();
        String userFrom = room.getUserFrom();
        String requestId = room.getRequestId();
        String b = TTLiveSDKContext.getHostService().g().b();
        String str3 = room.isLiveTypeAudio() ? "voice_live" : "video_live";
        HashMap hashMap = new HashMap();
        hashMap.put("event_page", str2);
        hashMap.put("event_module", FileUtils.VIDEO);
        if (str != null) {
            hashMap.put("enter_from", str);
        }
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(id));
        hashMap.put("video_id", String.valueOf(a.getId()));
        hashMap.put("request_id", requestId);
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        if (!z) {
            hashMap.put("user_id", String.valueOf(b));
        }
        hashMap.put("live_type", str3);
        hashMap.put("source", String.valueOf(userFrom));
        if (a != null) {
            if (a.getVideoPicNum() > 0) {
                hashMap.put("video_type", "photofilm");
            } else {
                hashMap.put("video_type", FileUtils.VIDEO);
            }
            if (a.getMusic() != null) {
                hashMap.put("music", a.getMusic().a());
                hashMap.put("music_id", String.valueOf(a.getMusic().b()));
            }
            if (a.getHashTag() != null) {
                hashMap.put("hashtag_content", a.getHashTag().b());
                hashMap.put("hashtag_id", String.valueOf(a.getHashTag().a()));
            }
        }
        h.a().a("video_show", hashMap, new Object[]{new s().b("video_view").f("show")});
    }

    private Media a(com.bytedance.android.live.base.model.media.e eVar) {
        return (Media) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().a().fromJson(eVar.b(), Media.class), Media.class, "com.byted.broadcast.lite");
    }

    public boolean onBackPressed() {
        OnBackPressedListener onBackPressedListener = this.U;
        if (onBackPressedListener == null || !onBackPressedListener.onBackPressed()) {
            return false;
        }
        Activity activity = this.T;
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}

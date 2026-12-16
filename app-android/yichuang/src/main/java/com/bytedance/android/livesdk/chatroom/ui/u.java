package com.bytedance.android.livesdk.chatroom.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.PoiInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostDouyinIm;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.bh;
import com.bytedance.android.livesdk.chatroom.presenter.h;
import com.bytedance.android.livesdk.chatroom.ui.u;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.official.feed.helper.RecommendUiHelper;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.l;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.bg;
import com.bytedance.android.livesdk.utils.bh;
import com.bytedance.android.livesdk.utils.bu;
import com.bytedance.android.livesdk.widget.k;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.commerce.ICommerceFlashData;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.depend.event.FollowStateChangeEvent;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveProfileDetailFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class u extends com.bytedance.android.live.core.f.a implements View.OnClickListener, h.a {
    private View A;
    private View B;
    private View C;
    private TextView D;
    private TextView E;
    private View F;
    private View G;
    private Activity H;
    private com.bytedance.ies.sdk.widgets.a I;
    private View J;
    private TextView K;
    private TextView L;
    private View M;
    private View N;
    private View O;
    private HSImageView P;
    private TextView Q;
    private View R;
    private HSImageView S;
    private TextView T;
    private View U;
    private HSImageView V;
    private View W;
    private TextView X;
    private View Y;
    private HSImageView Z;
    private TextView a;
    private com.bytedance.android.livesdk.utils.aq aA;
    private boolean aB;
    private com.bytedance.android.livesdk.chatroom.presenter.h aC;
    private int aD;
    private String aE;
    private String aF;
    private String aG;
    private boolean aH;
    private boolean aI;
    private FansClubData aK;
    private List<com.bytedance.android.live.base.model.b> aL;
    private boolean aM;
    private long aN;
    private boolean aO;
    private String aP;
    private com.bytedance.android.livesdk.wgamex.gameinvite.j aQ;
    private boolean aR;
    private View aa;
    private TextView ab;
    private View ac;
    private HSImageView ad;
    private TextView ae;
    private TextView af;
    private View ag;
    private TextView ah;
    private RecyclerView ai;
    private as aj;
    private View ak;
    private ImageView al;
    private ImageView am;
    private View an;
    private HSImageView ao;
    private Animator ar;
    private Animator as;
    private Dialog at;
    private User au;
    private boolean av;
    private int aw;
    private boolean ax;
    private String ay;
    private Room az;
    private TextView b;
    private TextView c;
    private View d;
    private TextView e;
    private TextView f;
    private View g;
    private TextView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private TextView l;
    private TextView m;
    private TextView n;
    private View o;
    private View p;
    private ImageView q;
    private View r;
    private ImageView s;
    private View t;
    private ImageView u;
    private View v;
    private View w;
    private TextView x;
    private TextView y;
    private ViewGroup z;
    private Animator[] ap = {null, null};
    private Animator[] aq = {null, null};
    private boolean aJ = false;
    private boolean aS = true;
    private boolean aT = true;
    private boolean aU = true;

    private void b() {
    }

    public static u a(Activity activity, User user, Room room, boolean z, int i, com.bytedance.android.livesdk.chatroom.presenter.h hVar, com.bytedance.ies.sdk.widgets.a aVar, long j, boolean z2, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        u uVar = new u();
        uVar.au = user;
        if (user != null) {
            uVar.ay = user.getId();
            uVar.aA = new com.bytedance.android.livesdk.utils.aq(activity2, room, user.getId());
        }
        uVar.az = room;
        uVar.aD = i;
        uVar.aB = z;
        uVar.aC = hVar;
        uVar.H = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        uVar.I = aVar;
        uVar.aM = false;
        uVar.aN = j;
        uVar.aO = false;
        uVar.aP = str;
        return uVar;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        this.aH = true;
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(FollowStateChangeEvent.class).compose(com.bytedance.android.live.core.rxutils.j.a(this)).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$6JyQy6xkfDehYXOG4CePOulm3ng
            public final void accept(Object obj) {
                u.this.a((FollowStateChangeEvent) obj);
            }
        });
        a();
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_profile_detail, "layout", "ttlive_fragment_live_profile_detail"), viewGroup, false, "com.byted.broadcast.lite");
        this.G = inflate;
        this.a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.original_name, "id", "original_name")), TextView.class, "com.byted.broadcast.lite");
        this.ai = (RecyclerView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_feature_label_list_view, "id", "user_feature_label_list_view")), RecyclerView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location, "id", "location")), TextView.class, "com.byted.broadcast.lite");
        this.d = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_arrow, "id", "location_arrow"));
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.hotsoon_id, "id", "hotsoon_id")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.special_id, "id", "special_id")), TextView.class, "com.byted.broadcast.lite");
        this.g = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.slide_view, "id", "slide_view"));
        this.h = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.weibo_nickname, "id", "weibo_nickname")), TextView.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.signature, "id", "signature")), TextView.class, "com.byted.broadcast.lite");
        this.J = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_profile_total_info, "id", "ttlive_profile_total_info"));
        this.j = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.following, "id", "following")), TextView.class, "com.byted.broadcast.lite");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.follower, "id", "follower")), TextView.class, "com.byted.broadcast.lite");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.ticket, "id", "ticket")), TextView.class, "com.byted.broadcast.lite");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        this.n = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.send_diamond_text, "id", "send_diamond_text")), TextView.class, "com.byted.broadcast.lite");
        this.o = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.top_container, "id", "top_container"));
        this.p = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.top_1_container, "id", "top_1_container"));
        this.q = (ImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.top_1_avatar, "id", "top_1_avatar")), ImageView.class, "com.byted.broadcast.lite");
        this.r = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.top_2_container, "id", "top_2_container"));
        this.s = (ImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.top_2_avatar, "id", "top_2_avatar")), ImageView.class, "com.byted.broadcast.lite");
        this.t = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.top_3_container, "id", "top_3_container"));
        this.u = (ImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.top_3_avatar, "id", "top_3_avatar")), ImageView.class, "com.byted.broadcast.lite");
        View findViewById = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container"));
        this.v = findViewById;
        if (!this.aB) {
            findViewById.setBackground(com.bytedance.android.live.core.utils.an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_profile_footer, "drawable", "ttlive_bg_live_profile_footer")));
        }
        this.w = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_container, "id", "send_gift_container"));
        this.x = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), TextView.class, "com.byted.broadcast.lite");
        this.y = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.followed, "id", "followed")), TextView.class, "com.byted.broadcast.lite");
        this.A = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.at, "id", "at"));
        this.B = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.home_page, "id", "home_page"));
        this.C = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.douyinIm, "id", "douyinIm"));
        this.D = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.interact_invte, "id", "interact_invte")), TextView.class, "com.byted.broadcast.lite");
        this.E = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.wgame_invite, "id", "wgame_invite")), TextView.class, "com.byted.broadcast.lite");
        this.z = (ViewGroup) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.ec_splash_entry_container, "id", "ec_splash_entry_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.F = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.go_to_live_room, "id", "go_to_live_room"));
        this.ac = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_container, "id", "fans_club_container"));
        this.ad = (HSImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_bg, "id", "fans_club_bg")), HSImageView.class, "com.byted.broadcast.lite");
        this.ae = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_title, "id", "fans_club_title")), TextView.class, "com.byted.broadcast.lite");
        this.af = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_level, "id", "fans_club_level")), TextView.class, "com.byted.broadcast.lite");
        this.ag = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_and_account_id, "id", "location_and_account_id"));
        this.ah = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.gender_text, "id", "gender_text")), TextView.class, "com.byted.broadcast.lite");
        this.ak = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_divider, "id", "location_divider"));
        this.al = (ImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_iv, "id", "location_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.K = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.follower_v1, "id", "follower_v1")), TextView.class, "com.byted.broadcast.lite");
        this.M = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.follower_divider, "id", "follower_divider"));
        this.L = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.following_v1, "id", "following_v1")), TextView.class, "com.byted.broadcast.lite");
        this.N = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.following_divider, "id", "following_divider"));
        this.am = (ImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.gender_iv, "id", "gender_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.an = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.info_layout, "id", "info_layout"));
        this.ao = (HSImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.verify_icon, "id", "verify_icon")), HSImageView.class, "com.byted.broadcast.lite");
        if (this.aM) {
            this.O = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_level_container, "id", "user_level_container"));
            this.P = (HSImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_level_bg, "id", "user_level_bg")), HSImageView.class, "com.byted.broadcast.lite");
            this.Q = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_level, "id", "user_level")), TextView.class, "com.byted.broadcast.lite");
            this.R = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_level_container, "id", "anchor_level_container"));
            this.S = (HSImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_level_bg, "id", "anchor_level_bg")), HSImageView.class, "com.byted.broadcast.lite");
            this.T = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_level, "id", "anchor_level")), TextView.class, "com.byted.broadcast.lite");
            this.U = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_exp_container, "id", "user_exp_container"));
            this.V = (HSImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_exp_bg, "id", "user_exp_bg")), HSImageView.class, "com.byted.broadcast.lite");
            this.W = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_exp_process, "id", "user_exp_process"));
            this.X = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_exp, "id", "user_exp")), TextView.class, "com.byted.broadcast.lite");
            this.Y = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_exp_container, "id", "anchor_exp_container"));
            this.Z = (HSImageView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_exp_bg, "id", "anchor_exp_bg")), HSImageView.class, "com.byted.broadcast.lite");
            this.aa = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_exp_process, "id", "anchor_exp_process"));
            this.ab = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_exp, "id", "anchor_exp")), TextView.class, "com.byted.broadcast.lite");
            this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_exp_container_click_view, "id", "anchor_exp_container_click_view")).setOnClickListener(this);
            this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_exp_container_click_view, "id", "user_exp_container_click_view")).setOnClickListener(this);
            this.G.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_level_container_click_view, "id", "anchor_level_container_click_view")).setOnClickListener(this);
            this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_level_container_click_view, "id", "user_level_container_click_view")).setOnClickListener(this);
            a(this.O);
            a(this.U);
            a(this.R);
            a(this.Y);
        }
        this.c.setOnClickListener(this);
        this.ac.setOnClickListener(this);
        this.e.setLongClickable(true);
        this.z.setOnClickListener(this);
        this.e.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$UHXHrWflwKi_mGPIQLI1xCg-uVM
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean d;
                d = u.this.d(view);
                return d;
            }
        });
        this.f.setLongClickable(true);
        this.f.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$9NrDtD0DU6QCnbVmxFLXb5cEz84
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean c;
                c = u.this.c(view);
                return c;
            }
        });
        this.aj = new as();
        this.ai.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false));
        this.ai.setAdapter(this.aj);
        this.B.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.D.setOnClickListener(this);
        this.E.setOnClickListener(this);
        b();
        RoomAuthStatus roomAuthStatus = this.az.getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.useHostInfo == 1 && !TextUtils.equals(this.az.getOwner().getId(), this.au.getId())) {
            this.au.setHideHostInfoForProfile(true);
        }
        a(this.au, true);
        k();
        if (this.aN != 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", "native");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            com.bytedance.android.live.core.c.f.a("ttlive_profile_first_screen", 0, uptimeMillis - this.aN, jSONObject);
            boolean z = !TextUtils.isEmpty(this.ay) && TextUtils.equals(this.ay, this.az.getOwnerUserId());
            IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
            boolean z2 = iMicRoomService != null && iMicRoomService.isMicRoom(this.az);
            boolean z3 = iMicRoomService != null && z2 && iMicRoomService.isLoyalAudience();
            boolean z4 = z2 && ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isMicRoomHost(this.ay);
            if (z2 && z4) {
                str = this.ax ? "carousel_anchor_c_carousel_host" : z3 ? "loyal_audience_c_carousel_host" : "carousel_audience_c_carousel_host";
            } else {
                str = this.ax ? z ? "anchor_c_anchor" : "anchor_c_audience" : z ? "audience_c_anchor" : "audience_c_audience";
            }
            HashMap hashMap = new HashMap();
            hashMap.put("to_user_id", String.valueOf(this.ay));
            hashMap.put("request_page", str);
            hashMap.put("click_user_position", this.aP);
            hashMap.put("show_from", this.aP);
            com.bytedance.android.livesdk.u.h.a().a("livesdk_profile_card_show", hashMap, new Object[]{Room.class, com.bytedance.android.livesdk.u.c.s.class});
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.tv_point_contributor, "id", "tv_point_contributor")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_top_title_v2, "string", "ttlive_live_profile_top_title_v2"), new Object[]{"音浪"}));
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.user_exp_title, "id", "user_exp_title")), TextView.class, "com.byted.broadcast.lite");
        if (textView2 != null) {
            textView2.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_level_profile_dialog_exp_title_v2, "string", "ttlive_live_user_level_profile_dialog_exp_title_v2"), new Object[]{"音浪"}));
        }
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.send_diamond_text, "id", "send_diamond_text")), TextView.class, "com.byted.broadcast.lite");
        if (textView3 != null) {
            textView3.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_sent, "string", "ttlive_live_profile_sent")) + "抖币");
        }
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.ticket_text, "id", "ticket_text")), TextView.class, "com.byted.broadcast.lite");
        if (textView4 != null) {
            textView4.setText("收入音浪");
        }
        com.bytedance.android.livesdk.wgamex.gameinvite.j jVar = this.aQ;
        if (jVar != null) {
            a(jVar);
        } else {
            this.E.setVisibility(8);
        }
        return this.G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d(View view) {
        try {
            ((ClipboardManager) ZeusTransformUtils.preCheckCast(this.H.getSystemService("clipboard"), ClipboardManager.class, "com.byted.broadcast.lite")).setPrimaryClip(ClipData.newPlainText("hotsoon_id", String.valueOf(this.au.displayId)));
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_copy_hotsoon_id_tips, "string", "ttlive_copy_hotsoon_id_tips"));
            return true;
        } catch (Exception e) {
            com.bytedance.android.livesdk.u.j.b().a("ttlive_exception", e);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c(View view) {
        ((ClipboardManager) ZeusTransformUtils.preCheckCast(this.H.getSystemService("clipboard"), ClipboardManager.class, "com.byted.broadcast.lite")).setPrimaryClip(ClipData.newPlainText("special_id", this.au.getSpecialId()));
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_copy_special_id_tips, "string", "ttlive_copy_special_id_tips"));
        return true;
    }

    private void a() {
        this.aT = false;
        this.aU = false;
        this.aM = false;
    }

    public void a(User user, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (!this.aH || user == null || TextUtils.isEmpty(user.getId())) {
            View view = this.G;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (this.G.getVisibility() == 8) {
            this.G.setVisibility(0);
        }
        if (this.aA == null) {
            this.aA = new com.bytedance.android.livesdk.utils.aq(this.H, this.az, user.getId());
        }
        this.au = user;
        this.ay = user.getId();
        String b = TTLiveSDKContext.getHostService().g().b();
        this.av = TextUtils.equals(b, this.ay);
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        int i5 = 1;
        if (TextUtils.equals(this.az.getOwnerUserId(), this.ay)) {
            this.aw = 0;
        } else if (TextUtils.equals(com.bytedance.android.live.linkpk.c.h().e, this.ay)) {
            this.aw = 2;
        } else if (iMicRoomService != null && iMicRoomService.isMicRoom(this.az) && this.az.officialChannelInfo != null && user.getId().equals(this.az.officialChannelInfo.channelUser.getId())) {
            this.aw = 3;
        } else {
            this.aw = 1;
        }
        this.ax = TextUtils.equals(b, this.az.getOwnerUserId());
        this.aj.a(this.au.getBadgeImageList());
        this.aj.a(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.u.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ZeusTransformUtils.instanceOf(view2.getTag(), ImageModel.class)) {
                    ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(view2.getTag(), ImageModel.class, "com.byted.broadcast.lite");
                    if (StringUtils.isEmpty(imageModel.getSchema()) || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(u.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    com.bytedance.android.livesdk.al.h.k().i().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(u.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), u.this.d(imageModel.getSchema()));
                }
            }
        });
        this.a.setText(this.au.getRealNickNameByRoomAuth(this.az.mRoomAuthStatus));
        RoomAuthStatus roomAuthStatus = this.az.getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.useHostInfo == 1 && this.au.getHostInfo() != null && !this.au.isHideHostInfoForProfile()) {
            this.b.setVisibility(0);
            this.b.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_original_nick_name_prefix, "string", "ttlive_original_nick_name_prefix"), new Object[]{this.au.getRealNickName()}));
        } else {
            this.b.setVisibility(8);
        }
        if (this.au.getGenderByRoomAuth(this.az.getRoomAuthStatus()) == 1) {
            this.am.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male, "drawable", "ttlive_gender_male"));
            UIUtils.setViewVisibility(this.am, 0);
        } else if (this.au.getGenderByRoomAuth(this.az.getRoomAuthStatus()) == 2) {
            this.am.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female, "drawable", "ttlive_gender_female"));
            UIUtils.setViewVisibility(this.am, 0);
        } else {
            UIUtils.setViewVisibility(this.ah, 8);
            UIUtils.setViewVisibility(this.am, 8);
        }
        UIUtils.setViewVisibility(this.c, 8);
        UIUtils.setViewVisibility(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_divider, "id", "location_divider")), 8);
        UIUtils.setViewVisibility(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_iv, "id", "location_iv")), 8);
        if (!TextUtils.isEmpty(this.au.getSpecialId())) {
            this.e.setVisibility(8);
            this.f.setVisibility(0);
            this.f.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_special_id, "string", "ttlive_core_special_id"), new Object[]{this.au.getSpecialId()}));
            this.f.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$Ad-i7jnTtpoo40k1_e6CTf63lok
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.n();
                }
            }, 1000L);
        } else {
            this.e.setVisibility(8);
            this.f.setVisibility(8);
            this.g.setVisibility(8);
        }
        if (this.au.isVerified() && !TextUtils.isEmpty(this.au.getVerifiedReason())) {
            this.h.setText(this.au.getVerifiedReason());
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        String signatureByRoomAuth = this.au.getSignatureByRoomAuth(this.az.mRoomAuthStatus);
        if (TextUtils.isEmpty(signatureByRoomAuth)) {
            this.i.setText(ZeusTransformUtils.mapRes(R.string.ttlive_default_user_word2, "string", "ttlive_default_user_word2"));
        } else if (!TextUtils.isEmpty(signatureByRoomAuth)) {
            String replace = signatureByRoomAuth.replace("\n", " ");
            if (!TextUtils.isEmpty(replace) && replace.length() > 20) {
                replace = replace.substring(0, 20) + "...";
            }
            this.i.setText(replace);
        }
        this.J.setVisibility(8);
        this.K.setVisibility(0);
        this.L.setVisibility(0);
        this.M.setVisibility(0);
        if (!TextUtils.isEmpty(this.au.getSpecialId())) {
            this.N.setVisibility(0);
        } else {
            this.N.setVisibility(8);
        }
        this.i.setMaxLines(1);
        float f = 16;
        this.l.setTextSize(2, f);
        this.k.setTextSize(2, f);
        this.j.setTextSize(2, f);
        this.m.setTextSize(2, f);
        this.l.setText(a(com.bytedance.android.live.core.utils.ag.a(this.au.getFanTicketCount()), 17));
        FollowInfo followInfoByRoomAuth = this.au.getFollowInfoByRoomAuth(this.az.mRoomAuthStatus);
        if (followInfoByRoomAuth != null) {
            String a = com.bytedance.android.live.core.utils.ag.a(followInfoByRoomAuth.getFollowingCount());
            this.j.setText(a(a, 17));
            this.L.setText("关注 " + a);
        } else {
            this.j.setText(String.valueOf(0));
            this.L.setText("关注 " + String.valueOf(0));
        }
        if (followInfoByRoomAuth != null) {
            String a2 = com.bytedance.android.live.core.utils.ag.a(followInfoByRoomAuth.getFollowerCount());
            this.k.setText(a(a2, 17));
            this.K.setText("粉丝 " + a2);
        } else {
            this.k.setText(String.valueOf(0));
            this.K.setText("粉丝 " + String.valueOf(0));
        }
        if (this.au.getUserHonor() != null) {
            this.m.setText(a(com.bytedance.android.live.core.utils.ag.a(this.au.getUserHonor().b()), 17));
        } else {
            this.m.setText(String.valueOf(0));
        }
        this.n.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_sent, "string", "ttlive_live_profile_sent"));
        if (CollectionUtils.isEmpty(this.au.getTopFans()) || AppConstants.IS_I18N) {
            this.o.setVisibility(8);
        } else {
            int size = this.au.getTopFans().size();
            int i6 = 0;
            int i7 = 1;
            while (i6 < size) {
                User user2 = (User) ZeusTransformUtils.preCheckCast(this.au.getTopFans().get(i6), User.class, "com.byted.broadcast.lite");
                if (user2 == null) {
                    i4 = size;
                } else {
                    if (i7 == i5) {
                        i4 = size;
                        com.bytedance.android.livesdk.chatroom.utils.l.b(this.q, user2.getAvatarThumb(), this.q.getWidth(), this.q.getHeight(), 0);
                        this.p.setVisibility(0);
                        this.p.setTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar"), user2);
                        this.p.setOnClickListener(this);
                    } else {
                        i4 = size;
                        if (i7 == 2) {
                            com.bytedance.android.livesdk.chatroom.utils.l.b(this.s, user2.getAvatarThumb(), this.s.getWidth(), this.s.getHeight(), 0);
                            this.r.setVisibility(0);
                            this.r.setTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar"), user2);
                            this.r.setOnClickListener(this);
                        } else if (i7 == 3) {
                            com.bytedance.android.livesdk.chatroom.utils.l.b(this.u, user2.getAvatarThumb(), this.u.getWidth(), this.u.getHeight(), 0);
                            this.t.setVisibility(0);
                            this.t.setTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar"), user2);
                            this.t.setOnClickListener(this);
                        }
                    }
                    i7++;
                }
                i6++;
                size = i4;
                i5 = 1;
            }
            if (this.aT) {
                this.o.setVisibility(0);
            }
        }
        this.w.setVisibility(this.aO ? 0 : 8);
        this.w.setOnClickListener(this);
        View findViewById = this.G.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_btn_container, "id", "send_gift_btn_container"));
        if (findViewById != null) {
            Room room = this.az;
            findViewById.setAlpha((room == null || room.getRoomAuthStatus() == null || this.az.getRoomAuthStatus().enableGift) ? 1.0f : 0.5f);
        }
        IHostDouyinIm hostDouyinIm = TTLiveSDK.hostService().hostDouyinIm();
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SHOW_DOUYIN_IM_ENTRANCE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && hostDouyinIm != null) {
            UIUtils.setViewVisibility(this.C, 0);
            i = 8;
        } else {
            i = 8;
            UIUtils.setViewVisibility(this.C, 8);
        }
        if (this.av) {
            this.x.setVisibility(i);
            this.y.setVisibility(i);
            this.A.setVisibility(i);
            if (this.aS) {
                UIUtils.setViewVisibility(this.B, 0);
                this.B.setTag(this.au);
            }
            this.v.setVisibility(i);
        } else {
            b(this.au);
            this.x.setOnClickListener(this);
            this.y.setOnClickListener(this);
            if (!TextUtils.equals(com.bytedance.android.live.linkpk.c.h().e, this.au.getId()) && this.aD != 2) {
                if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isUserInMultiAnchorLink(this.au.getId()) && !this.az.getOwnerUserId().equals(this.au.getId()) && !this.ax) {
                    this.A.setVisibility(8);
                } else {
                    this.A.setVisibility(0);
                    this.A.setOnClickListener(this);
                }
            } else if (this.ax && this.aD != 2) {
                this.A.setVisibility(0);
                this.A.setOnClickListener(this);
            } else {
                this.A.setVisibility(8);
            }
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.I.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            boolean h = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h();
            if (this.ax) {
                UIUtils.setViewVisibility(this.B, 8);
                UIUtils.setViewVisibility(this.F, 8);
                a(intValue);
            } else if (h) {
                UIUtils.setViewVisibility(this.B, 8);
                UIUtils.setViewVisibility(this.F, 8);
                if (!TextUtils.equals(this.az.getOwnerUserId(), this.au.getId())) {
                    a(intValue);
                }
            } else {
                if (TextUtils.equals(com.bytedance.android.live.linkpk.c.h().e, this.au.getId()) || ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isUserInMultiAnchorLink(this.au.getId())) {
                    UIUtils.setViewVisibility(this.B, 0);
                    if (this.az.getOwnerUserId().equals(this.au.getId()) || !a(this.au)) {
                        i2 = 8;
                        UIUtils.setViewVisibility(this.F, 8);
                    } else {
                        UIUtils.setViewVisibility(this.F, 0);
                        i2 = 8;
                    }
                    this.F.setOnClickListener(this);
                    if (z) {
                        e();
                    }
                } else {
                    UIUtils.setViewVisibility(this.F, 8);
                    if (this.aS) {
                        UIUtils.setViewVisibility(this.B, 0);
                        this.B.setTag(this.au);
                    }
                    i2 = 8;
                }
                UIUtils.setViewVisibility(this.D, i2);
            }
            this.v.setVisibility(0);
        }
        if (bu.a.a(bu.a.a(user), this.aP, TextUtils.equals(this.au.getUserId(), this.az.getOwnerUserId())) == 0) {
            i3 = 8;
            UIUtils.setViewVisibility(this.B, 8);
        } else {
            i3 = 8;
        }
        if (this.aO) {
            UIUtils.setViewVisibility(this.A, i3);
        }
        FansClubMember fansClub = this.au.getFansClub();
        if (fansClub != null) {
            FansClubData fansClubData = (fansClub.getPreferData() == null || fansClub.getPreferData().size() <= 0) ? null : (FansClubData) ZeusTransformUtils.preCheckCast(fansClub.getPreferData().get(0), FansClubData.class, "com.byted.broadcast.lite");
            if (FansClubData.isValid(fansClubData) && fansClubData.userFansClubStatus == 1 && fansClubData.badge != null && fansClubData.badge.icons != null) {
                ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(fansClubData.badge.icons.get(1), ImageModel.class, "com.byted.broadcast.lite");
                if (imageModel != null) {
                    com.bytedance.android.livesdk.chatroom.utils.l.a(this.ad, imageModel);
                    this.ae.setText(fansClubData.clubName);
                    this.af.setText(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_fans_club_level, "string", "ttlive_fans_club_level"), new Object[]{String.valueOf(fansClubData.level)}));
                    if (this.aU) {
                        this.ac.setVisibility(0);
                    }
                }
                this.aK = fansClubData;
            }
        }
        if (this.az.isMediaRoom()) {
            UIUtils.setViewVisibility(this.ah, 8);
            UIUtils.setViewVisibility(this.am, 8);
            UIUtils.setViewVisibility(this.c, 8);
            UIUtils.setViewVisibility(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_divider, "id", "location_divider")), 8);
            UIUtils.setViewVisibility(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.location_iv, "id", "location_iv")), 8);
            UIUtils.setViewVisibility(this.ai, 8);
            UIUtils.setViewVisibility(this.i, 8);
            UIUtils.setViewVisibility(this.e, 8);
            UIUtils.setViewVisibility(this.N, 8);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.G.findViewById(ZeusTransformUtils.mapRes(R.id.media_verify, "id", "media_verify")), TextView.class, "com.byted.broadcast.lite");
            UIUtils.setViewVisibility(textView, 0);
            User user3 = this.au;
            if (user3 != null && user3.mAuthenticationInfo != null && this.au.isVerifyUser()) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.ao, this.au.mAuthenticationInfo.authenticationBadge);
                UIUtils.setViewVisibility(this.ao, 0);
                UIUtils.setText(textView, this.au.mAuthenticationInfo.verifyContent);
            } else {
                User user4 = this.au;
                if (user4 != null && !TextUtils.isEmpty(user4.getVerifiedContent())) {
                    textView.setText(this.au.getVerifiedContent());
                } else {
                    textView.setHeight(0);
                }
            }
        }
        if (this.aM) {
            com.bytedance.android.live.base.model.user.m userHonor = this.au.getUserHonor();
            if (userHonor != null && userHonor.f() > 0) {
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.P, userHonor.j());
                this.Q.setText(String.valueOf(userHonor.f()));
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.V, userHonor.k());
                this.X.setText(String.valueOf(userHonor.h() - userHonor.c()));
                this.O.setVisibility(0);
                this.U.setVisibility(4);
            } else {
                this.O.setVisibility(8);
                this.U.setVisibility(8);
            }
            com.bytedance.android.live.base.model.user.b anchorLevel = this.au.getAnchorLevel();
            if (anchorLevel != null && anchorLevel.a() > 0) {
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.S, anchorLevel.j());
                this.T.setText(String.valueOf(anchorLevel.a()));
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.Z, anchorLevel.k());
                this.ab.setText(String.valueOf(anchorLevel.d() - anchorLevel.b()));
                this.R.setVisibility(0);
                this.Y.setVisibility(4);
                return;
            }
            this.R.setVisibility(8);
            this.Y.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        ObjectAnimator ofFloat;
        if (!isViewValid() || this.aI) {
            return;
        }
        this.aI = true;
        this.g.setVisibility(0);
        float x = this.f.getX() + this.f.getWidth();
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            ofFloat = ObjectAnimator.ofFloat(this.g, "translationX", x, this.f.getX());
        } else {
            ofFloat = ObjectAnimator.ofFloat(this.g, "translationX", this.f.getX(), x);
        }
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.u.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                u.this.g.setVisibility(8);
            }
        });
        ofFloat.setDuration(1000L);
        ofFloat.start();
    }

    private void a(int i) {
        if (com.bytedance.android.live.liveinteract.api.l.b(i, 32)) {
            com.bytedance.android.live.liveinteract.api.h videoTalkService = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getVideoTalkService();
            if (videoTalkService.b(this.ax, this.au)) {
                UIUtils.setViewVisibility(this.D, 0);
                this.D.setText(ZeusTransformUtils.mapRes(R.string.ttlive_profile_interact_inviting, "string", "ttlive_profile_interact_inviting"));
                this.D.setTextColor(com.bytedance.android.live.core.utils.an.b(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_g3, "color", "ttlive_core_hs_g3")));
                return;
            } else {
                if (!videoTalkService.a(this.ax, this.au.getId())) {
                    UIUtils.setViewVisibility(this.D, 0);
                    this.D.setText(ZeusTransformUtils.mapRes(R.string.ttlive_profile_interact_invite, "string", "ttlive_profile_interact_invite"));
                    this.aR = true;
                    return;
                }
                UIUtils.setViewVisibility(this.D, 8);
                return;
            }
        }
        if (com.bytedance.android.live.liveinteract.api.l.b(i, 8)) {
            return;
        }
        if (com.bytedance.android.live.liveinteract.api.l.b(i, 2) && !com.bytedance.android.live.liveinteract.api.l.b(i, 64) && !com.bytedance.android.live.liveinteract.api.l.b(i, 4)) {
            this.aR = true;
            if (!((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().a(this.ax, this.au)) {
                UIUtils.setViewVisibility(this.D, 0);
                this.D.setText(ZeusTransformUtils.mapRes(R.string.ttlive_profile_interact_invite, "string", "ttlive_profile_interact_invite"));
                return;
            } else if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().b(this.ax, this.au)) {
                UIUtils.setViewVisibility(this.D, 0);
                this.D.setText(ZeusTransformUtils.mapRes(R.string.ttlive_profile_interact_has_invited, "string", "ttlive_profile_interact_has_invited"));
                return;
            } else {
                UIUtils.setViewVisibility(this.D, 8);
                return;
            }
        }
        UIUtils.setViewVisibility(this.D, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        String queryParameter;
        Uri parse = Uri.parse(str);
        String queryParameter2 = parse.getQueryParameter("noble_intercept");
        if (queryParameter2 == null || bg.c(queryParameter2) == 0 || (queryParameter = parse.getQueryParameter(IHostAction.BUNDLE_URL)) == null) {
            return str;
        }
        String uri = Uri.parse(queryParameter).buildUpon().appendQueryParameter("status_bar_height", String.valueOf(com.bytedance.android.live.core.utils.an.e(com.bytedance.android.live.core.utils.aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))))).build().toString();
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder clearQuery = parse.buildUpon().clearQuery();
        Iterator<String> it = queryParameterNames.iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            clearQuery.appendQueryParameter(str2, str2.equals(IHostAction.BUNDLE_URL) ? uri : parse.getQueryParameter(str2));
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", "card");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_nobility_page_click", hashMap, new Object[]{null});
        return clearQuery.build().toString();
    }

    private Spannable a(String str, int i) {
        SpannableString spannableString = new SpannableString(str);
        int length = str.length() - 1;
        int length2 = str.length() - 1;
        while (true) {
            if (length2 >= str.length()) {
                break;
            }
            if (Character.isDigit(str.charAt(length2))) {
                length = length2 + 1;
                break;
            }
            length2--;
        }
        if (length != 0 && length <= str.length() - 1) {
            spannableString.setSpan(new AbsoluteSizeSpan(i, true), length, str.length(), 33);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.aE = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        this.aF = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(com.bytedance.android.livesdk.wgamex.gameinvite.j jVar) {
        this.aQ = jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(String str) {
        this.aG = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View view) {
        com.bytedance.android.livesdk.wgamex.gameinvite.j jVar;
        PoiInfo poiInfo;
        String str;
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.top_1_container, "id", "top_1_container") || id == ZeusTransformUtils.mapRes(R.id.top_2_container, "id", "top_2_container") || id == ZeusTransformUtils.mapRes(R.id.top_3_container, "id", "top_3_container")) {
            if (this.ax || !ZeusTransformUtils.instanceOf(view.getTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), User.class)) {
                return;
            }
            a((User) ZeusTransformUtils.preCheckCast(view.getTag(ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar")), User.class, "com.byted.broadcast.lite"), "personal_profile_head");
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.home_page, "id", "home_page")) {
            if (this.ax) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_can_not_jump, "string", "ttlive_anchor_can_not_jump"));
                return;
            }
            if (this.au == null) {
                return;
            }
            if (com.bytedance.android.live.liveinteract.api.l.b(((Integer) ZeusTransformUtils.preCheckCast(this.I.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 32)) {
                IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
                if (user != null && iInteractService.getVideoTalkService().a(this.ax, user.b())) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_link_no_profile, "string", "ttlive_link_no_profile"));
                    return;
                }
            }
            a(this.au, "personal_profile_homepage");
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.douyinIm, "id", "douyinIm")) {
            IHostDouyinIm hostDouyinIm = TTLiveSDK.hostService().hostDouyinIm();
            if (hostDouyinIm == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_ttlite_disable_send_gift, "string", "ttlive_ttlite_disable_send_gift"));
                return;
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", String.valueOf(this.az.getOwnerUserId()));
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.az.getRoomId()));
            com.bytedance.android.livesdk.u.b.i a = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.s.class);
            if (ZeusTransformUtils.instanceOf(a, com.bytedance.android.livesdk.u.b.t.class)) {
                com.bytedance.android.livesdk.u.b.t tVar = (com.bytedance.android.livesdk.u.b.t) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.livesdk.u.b.t.class, "com.byted.broadcast.lite");
                hashMap.put("action_type", l.-CC.a("action_type", tVar));
                hashMap.put("enter_from", "room_homepage");
                hashMap.put("enter_from_merge", l.-CC.a("enter_from_merge", tVar));
                hashMap.put("enter_method", l.-CC.a("enter_method", tVar));
            }
            if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_message, "string", "ttlive_login_dialog_message"))).setSource("douyin_im").setFromType(0).build()).subscribe(new com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h>(this, hostDouyinIm, view, hashMap, anonymousClass3) { // from class: com.bytedance.android.livesdk.chatroom.ui.u.4
                    final /* synthetic */ IHostDouyinIm a;
                    final /* synthetic */ View b;
                    final /* synthetic */ HashMap c;
                    final /* synthetic */ IHostDouyinIm.IDouyinImLoadingListener d;
                    final /* synthetic */ u e;

                    {
                        IHostDouyinIm iHostDouyinIm = (IHostDouyinIm) ZeusTransformUtils.wrapperContextForParams(hostDouyinIm, IHostDouyinIm.class, "com.byted.broadcast.lite");
                        IHostDouyinIm.IDouyinImLoadingListener iDouyinImLoadingListener = (IHostDouyinIm.IDouyinImLoadingListener) ZeusTransformUtils.wrapperContextForParams(anonymousClass3, IHostDouyinIm.IDouyinImLoadingListener.class, "com.byted.broadcast.lite");
                        this.e = this;
                        this.a = iHostDouyinIm;
                        this.b = view;
                        this.c = hashMap;
                        this.d = iDouyinImLoadingListener;
                    }

                    public /* synthetic */ void onNext(Object obj) {
                        a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
                    }

                    public void a(com.bytedance.android.live.base.model.user.h hVar) {
                        super.onNext((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
                        if (this.e.isViewValid() && ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                            this.a.openDouyinImHomePageToUser((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e.au.getId(), this.c, this.d);
                        }
                    }
                });
                return;
            } else {
                hostDouyinIm.openDouyinImHomePageToUser((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.au.getId(), hashMap, anonymousClass3);
                return;
            }
        }
        if (id == ZeusTransformUtils.mapRes(R.id.send_gift_container, "id", "send_gift_container")) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_ttlite_disable_send_gift, "string", "ttlive_ttlite_disable_send_gift"));
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.follow, "id", "follow") || id == ZeusTransformUtils.mapRes(R.id.followed, "id", "followed")) {
            if (RecommendUiHelper.a(Integer.valueOf(id), this.aP)) {
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("follow_type", this.au.isFollowing() ? "unfollow" : "follow");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pre_follow", hashMap2, new Object[0]);
            HashMap hashMap3 = new HashMap();
            hashMap3.put("follow_type", this.au.isFollowing() ? "unfollow" : "follow");
            hashMap3.put("type", "native");
            com.bytedance.android.live.core.c.f.a("ttlive_monitor_pre_profile_follow", 0, hashMap3);
            g();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.at, "id", "at")) {
            h();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.go_to_live_room, "id", "go_to_live_room")) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", "live_detail");
            bundle.putString("enter_method", "right_anchor");
            bundle.putString("enter_from", "live_detail");
            bundle.putString("source", "right_anchor");
            bundle.putString("enter_method", "right_anchor");
            bundle.putLong("from_room_id", this.az.getId());
            bundle.putString("superior_page_from", this.aF);
            bundle.putString("anchor_id", this.au.getId());
            bundle.putInt("back_source", 2);
            com.bytedance.android.livesdk.chatroom.helper.a.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.I, bundle);
            com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherRoomEvent(this.au.getLiveRoomId(), "live_detail", bundle));
            HashMap hashMap4 = new HashMap();
            hashMap4.put("to_anchor_id", this.au.getId());
            hashMap4.put("to_room_id", String.valueOf(this.au.getLiveRoomId()));
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            if (h.j == 0) {
                str = "anchor";
            } else if (h.N == 0) {
                str = "manual_pk";
            } else {
                str = h.N == 1 ? "random_pk" : "non_connection_screen";
            }
            hashMap4.put("connection_type", str);
            hashMap4.put("channel_id", String.valueOf(h.c));
            hashMap4.put("pk_id", String.valueOf(h.d));
            com.bytedance.android.livesdk.u.h.a().a("connection_room_transfer", hashMap4, new Object[]{Room.class});
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.fans_club_container, "id", "fans_club_container")) {
            f();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.user_level_container, "id", "user_level_container") || id == ZeusTransformUtils.mapRes(R.id.user_level_container_click_view, "id", "user_level_container_click_view")) {
            a(this.ap, this.O, this.U, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$89fsEwCG7JZbmAEbKc_odvFMGSs
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.i();
                }
            });
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.anchor_level_container, "id", "anchor_level_container") || id == ZeusTransformUtils.mapRes(R.id.anchor_level_container_click_view, "id", "anchor_level_container_click_view")) {
            a(this.aq, this.R, this.Y, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$Ohv3kkJRiB32CIe_iZoTV1r-52o
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.j();
                }
            });
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.user_exp_container, "id", "user_exp_container") || id == ZeusTransformUtils.mapRes(R.id.user_exp_container_click_view, "id", "user_exp_container_click_view")) {
            a(this.ap, this.U, this.O, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$lyRX5vJxA_UtfwJbpL_i2JoLJFk
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.m();
                }
            });
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.anchor_exp_container, "id", "anchor_exp_container") || id == ZeusTransformUtils.mapRes(R.id.anchor_exp_container_click_view, "id", "anchor_exp_container_click_view")) {
            a(this.aq, this.Y, this.R, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$6em7aeNKATySN5rEjwpzoMNXvnw
                @Override // java.lang.Runnable
                public final void run() {
                    u.this.l();
                }
            });
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.location, "id", "location")) {
            if (!this.az.getRoomAuthStatus().isEnablePoi() || (poiInfo = this.au.getPoiInfo()) == null || TextUtils.isEmpty(poiInfo.getPoiIdStr()) || TextUtils.isEmpty(poiInfo.getPoiName())) {
                return;
            }
            if (this.av && this.ax) {
                ((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).showManagePoiDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), true, this.au.getLiveRoomId(), null);
            } else {
                ((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).showPoiInfoDialogForAudience((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), poiInfo.getPoiIdStr(), this.au.getId(), String.valueOf(this.au.getLiveRoomId()));
            }
            com.bytedance.android.livesdk.chatroom.presenter.h hVar = this.aC;
            if (hVar != null) {
                hVar.b();
            }
            c();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.interact_invte, "id", "interact_invte")) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.I.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (com.bytedance.android.live.liveinteract.api.l.b(intValue, 32)) {
                if (!this.aR) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_profile_interact_inviting_tips, "string", "ttlive_profile_interact_inviting_tips"));
                } else {
                    this.I.a("cmd_video_talk_invite", this.au);
                }
            } else if (!com.bytedance.android.live.liveinteract.api.l.b(intValue, 8) && com.bytedance.android.live.liveinteract.api.l.b(intValue, 2)) {
                this.I.a("cmd_interact_audience_invite", this.au);
            }
            this.aC.b();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.ec_splash_entry_container, "id", "ec_splash_entry_container")) {
            com.bytedance.android.livesdk.ao.b.E.setValue(true);
            this.aC.b();
            HashMap hashMap5 = new HashMap(5);
            hashMap5.put("page_name", "user_detail");
            hashMap5.put("button_for", "定向闪购");
            hashMap5.put(DefaultLivePlayerActivity.ROOM_ID, this.az.getIdStr());
            hashMap5.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            hashMap5.put("anchor_id", this.az.getOwnerUserId());
            com.bytedance.android.livesdk.u.h.a().a("livesdk_click_button", hashMap5, new Object[0]);
            ScreenshotCountDownDialog.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3, new Function0() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$V-_KgvJOwStkVZG4fHRiKCOLnhM
                public final Object invoke() {
                    kotlin.ab b;
                    b = u.this.b(view);
                    return b;
                }
            });
            return;
        }
        if (id != ZeusTransformUtils.mapRes(R.id.wgame_invite, "id", "wgame_invite") || (jVar = this.aQ) == null) {
            return;
        }
        int a2 = jVar.a();
        if (a2 == 1) {
            this.aC.a(this.I, this.az.getId(), this.ay);
        } else {
            if (a2 != 3) {
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_not_finish, "string", "ttlive_wgame_invite_not_finish"));
        }
    }

    /* compiled from: LiveProfileDetailFragment.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.u$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    class AnonymousClass3 implements IHostDouyinIm.IDouyinImLoadingListener {
        AnonymousClass3() {
        }

        @Override // com.bytedance.android.livehostapi.business.IHostDouyinIm.IDouyinImLoadingListener
        public void onLoadFinish() {
            if (u.this.at != null) {
                u.this.at.dismiss();
            }
        }

        @Override // com.bytedance.android.livehostapi.business.IHostDouyinIm.IDouyinImLoadingListener
        public void onLoading() {
            u uVar = u.this;
            uVar.at = bh.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(uVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            u.this.at.setCancelable(true);
            u.this.at.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$3$FbqAn3Y_OdixHP0zA249hkfURGQ
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    u.AnonymousClass3.a(dialogInterface);
                }
            });
            u.this.at.show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(DialogInterface dialogInterface) {
            IHostDouyinIm hostDouyinIm = TTLiveSDK.hostService().hostDouyinIm();
            if (hostDouyinIm != null) {
                hostDouyinIm.cancelDouyinImHomePageToUser();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        ViewGroup.LayoutParams layoutParams = this.W.getLayoutParams();
        layoutParams.width = 0;
        this.W.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        ViewGroup.LayoutParams layoutParams = this.aa.getLayoutParams();
        layoutParams.width = 0;
        this.aa.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ kotlin.ab b(View view) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            Bundle bundle = new Bundle();
            bundle.putString("target_id", this.au.getIdStr());
            bundle.putLong("click_time", System.currentTimeMillis());
            ((IHostCommerceServiceLive) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostCommerceServiceLive.class), IHostCommerceServiceLive.class, "com.byted.broadcast.lite")).showLiveFlashFragment((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle);
        }
        return kotlin.ab.a;
    }

    public void onPause() {
        super.onPause();
        IHostDouyinIm hostDouyinIm = TTLiveSDK.hostService().hostDouyinIm();
        if (hostDouyinIm != null) {
            hostDouyinIm.cancelDouyinImHomePageToUser();
        }
    }

    private void c() {
        com.bytedance.android.livesdk.u.h.a().a("livesdk_poi_icon_click", d(), new Object[0]);
    }

    private HashMap<String, String> d() {
        Room room = this.az;
        long id = room != null ? room.getId() : 0L;
        HashMap<String, String> hashMap = new HashMap<>();
        Room room2 = this.az;
        hashMap.put("anchor_id", room2 != null ? room2.getOwnerUserId() : "");
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(id));
        String poiIdStr = this.au.getPoiInfo() != null ? this.au.getPoiInfo().getPoiIdStr() : "";
        hashMap.put("event_page", (this.av && this.ax) ? "live_take_detail" : "live_page");
        hashMap.put("poi_id", poiIdStr);
        return hashMap;
    }

    private void e() {
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live_view");
        hashMap.put("event_type", "core");
        hashMap.put("event_page", "live_detail");
        hashMap.put("action_type", "click");
        hashMap.put("event_module", "right_anchor");
        hashMap.put("enter_from_merge", "live_detail");
        hashMap.put("enter_method", "right_anchor");
        Room room = this.az;
        if (room != null) {
            hashMap.put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
            hashMap.putAll(com.bytedance.android.livesdk.utils.ar.a.a(this.az));
        }
        User user = this.au;
        if (user != null) {
            hashMap.put("anchor_id", user.getId());
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.au.getLiveRoomId()));
            hashMap.put("right_user_id", this.au.getId());
        }
        if (com.bytedance.android.live.linkpk.c.h().c > 0) {
            hashMap.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
            hashMap.put("pk_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().d));
            hashMap.put("connection_type", com.bytedance.android.live.linkpk.c.h().j == 0 ? "anchor" : "pk");
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_show", hashMap, new Object[]{com.bytedance.android.livesdk.u.c.p.class, Room.class, new com.bytedance.android.livesdk.u.c.s()});
    }

    private void f() {
        boolean z = this.av;
        if (!z && this.aK != null) {
            String b = TTLiveSDKContext.getHostService().g().b();
            Room room = this.az;
            if ((room == null || room.getOwner() == null || !TextUtils.equals(this.az.getOwner().getId(), b)) && !TextUtils.isEmpty(this.aK.anchorId)) {
                com.bytedance.android.livesdk.al.h.k().i().showUserProfile(this.aK.anchorId, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (!z || this.I == null) {
            return;
        }
        this.aC.b();
        com.bytedance.android.livesdk.chatroom.event.l lVar = new com.bytedance.android.livesdk.chatroom.event.l();
        lVar.a = this.aK;
        lVar.b = this.aL;
        this.I.a("cmd_show_fans_club_setting", lVar);
    }

    private void a(User user, String str) {
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.a.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_can_not_jump, "string", "ttlive_live_interact_guest_can_not_jump"));
            return;
        }
        if (com.bytedance.android.livesdk.al.h.k().j().isRecording()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_jump_other_room_tip, "string", "ttlive_record_recording_jump_other_room_tip"));
            return;
        }
        int i = this.aw;
        if (i == 0) {
            this.aA.a("live_audience_c_anchor", user.getId());
        } else if (i == 2) {
            this.aA.a("right_anchor", user.getId());
        } else {
            this.aA.a("live_audience_c_audience", user.getId());
        }
        int i2 = this.aw;
        this.aA.a(this.az.getOwnerUserId(), String.valueOf(this.az.getRoomId()), this.az.getRequestId());
        HashMap hashMap = new HashMap(1);
        hashMap.put("log_enter_live_source", this.I.e("log_enter_live_source"));
        hashMap.put("sec_user_id", user.getId());
        bu.a.a(hashMap, user);
        bu.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), user.getUserId(), hashMap, bu.a.a(bu.a.a(user), this.aP, TextUtils.equals(user.getUserId(), this.az.getOwnerUserId())));
        Fragment parentFragment = getParentFragment();
        if (ZeusTransformUtils.instanceOf(parentFragment, DialogFragment.class)) {
            ((DialogFragment) ZeusTransformUtils.preCheckCast(parentFragment, DialogFragment.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    private void g() {
        final String str;
        if (!TTLiveSDKContext.getHostService().g().d()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            TTLiveSDKContext.getHostService().g().a(this.H, LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(-1).build()).subscribe(new com.bytedance.android.livesdk.user.g());
            return;
        }
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        if (this.ax) {
            str = "live_anchor_c_audience";
        } else {
            int i = this.aw;
            str = i == 0 ? "live_audience_c_anchor" : i == 2 ? "right_anchor" : "live_audience_c_audience";
        }
        if (!this.au.isFollowingByRoomAuth(this.az.getRoomAuthStatus())) {
            if (this.au.getSecret() == 1) {
                au.a(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_follow_secret_account_toast_text, "string", "ttlive_follow_secret_account_toast_text")));
                return;
            }
            this.aC.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.az, this.ay, str);
            this.aA.a(true, this.ay, this.aE, this.ax, this.aw, this.aG, TextUtils.equals(com.bytedance.android.live.linkpk.c.h().e, this.au.getId()));
            com.bytedance.android.livesdk.u.c.a(this.I, "follow", this.az.getOwnerUserId(), String.valueOf(this.az.getId()));
            if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.az.getId()))) {
                com.bytedance.android.livesdk.u.c.a(this.I, "draw_ad", "click", this.az.getOwnerUserId(), String.valueOf(this.az.getId()));
                return;
            }
            return;
        }
        final k.a a = com.bytedance.android.livesdk.widget.k.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite")).getUnFollowDialogText(this.ay).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$Si6-z_y_H-MUAPoqgB4rYrMIkec
            public final void accept(Object obj) {
                u.this.a(a, str, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(k.a aVar, final String str, String str2) throws Exception {
        k.a aVar2 = (k.a) ZeusTransformUtils.wrapperContextForParams(aVar, k.a.class, "com.byted.broadcast.lite");
        aVar2.c(str2);
        aVar2.b(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$rfLzOn2RWn0RKbUBqyGZ05FY_nk
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                u.this.a(str, dialogInterface, i);
            }
        }).b(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$t-_jRyDFo7nwloLcIzQwIzcD-2U
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                u.a(dialogInterface, i);
            }
        }).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        if (this.au.getFollowInfo() == null) {
            return;
        }
        this.aC.a(this.H, (int) this.au.getFollowInfo().getFollowStatus(), this.ay, str, this.az);
        this.aA.a(false, this.ay, this.aE, this.ax, this.aw, this.aG, TextUtils.equals(com.bytedance.android.live.linkpk.c.h().e, this.au.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    private void h() {
        if (!TTLiveSDKContext.getHostService().g().d()) {
            TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setEnterFrom("live_detail").setSource("atTA").build()).subscribe(new com.bytedance.android.livesdk.user.g());
            return;
        }
        if (TTLiveSDKContext.getHostService().g().a(com.bytedance.android.livesdk.user.h.b)) {
            return;
        }
        this.aC.b();
        bh.a aVar = new bh.a(this.aG, this.aw == 0, this.ay, 3);
        com.bytedance.android.livesdk.chatroom.event.bh bhVar = new com.bytedance.android.livesdk.chatroom.event.bh(1, this.au.getNickNameByRoomAuth(this.az.mRoomAuthStatus));
        bhVar.a(aVar);
        com.bytedance.android.livesdk.ak.a.a().a(bhVar);
        this.I.a("cmd_wanna_send_message", bhVar);
    }

    private boolean a(User user) {
        if (user == null) {
            return true;
        }
        return user.canJumpToLiveRoom();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.a
    public void a(FollowPair followPair) {
        User user;
        boolean z = !this.aH || (user = this.au) == null || user.getFollowInfo() == null;
        RoomAuthStatus roomAuthStatus = this.az.getRoomAuthStatus();
        if (roomAuthStatus == null || roomAuthStatus.useHostInfo != 1) {
            if (z || ((int) this.au.getFollowInfo().getFollowStatus()) == followPair.getFollowStatus()) {
                return;
            }
        } else if (z) {
            return;
        }
        this.au.setFollowStatus(followPair.getFollowStatus());
        if (followPair.isSyncFollow() && this.au.getHostInfo() != null && this.au.getHostInfo().getFollowInfo() != null) {
            this.au.getHostInfo().getFollowInfo().setFollowStatus(followPair.getFollowStatus());
        }
        b(this.au);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.a
    public void a(Throwable th) {
        if (this.aH) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.h.a
    public void a(com.bytedance.android.livesdk.wgamex.gameinvite.j jVar) {
        com.bytedance.android.livesdk.chatroom.presenter.h hVar;
        if (!this.aH || jVar == null || (hVar = this.aC) == null) {
            return;
        }
        com.bytedance.android.livesdk.wgamex.gameinvite.b a = hVar.a(this.I);
        if (a == null) {
            this.E.setVisibility(8);
            return;
        }
        if (a.d() == null) {
            this.E.setVisibility(8);
            return;
        }
        this.aQ = jVar;
        int parseColor = Color.parseColor("#80161823");
        int a2 = jVar.a();
        if (a2 == 0) {
            this.E.setVisibility(8);
            return;
        }
        if (a2 == 1) {
            this.E.setVisibility(0);
            this.E.setText(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_anchor_invite_profile_invite, "string", "ttlive_wgame_anchor_invite_profile_invite"));
            this.E.setTextColor(com.bytedance.android.live.core.utils.an.b(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_s27, "color", "ttlive_core_hs_s27")));
        } else if (a2 == 2) {
            this.E.setVisibility(0);
            this.E.setText(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_anchor_invite_profile_inviting, "string", "ttlive_wgame_anchor_invite_profile_inviting"));
            this.E.setTextColor(parseColor);
        } else {
            if (a2 != 3) {
                return;
            }
            this.E.setVisibility(0);
            this.E.setText(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_anchor_invite_profile_invite, "string", "ttlive_wgame_anchor_invite_profile_invite"));
            this.E.setTextColor(parseColor);
        }
    }

    public void a(FollowStateChangeEvent followStateChangeEvent) {
        FollowPair followPair = followStateChangeEvent.getFollowPair();
        if (followPair != null && followPair.getUserId() == this.ay) {
            a(followPair);
        }
    }

    private void a(final Animator[] animatorArr, final View view, final View view2, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        a(this.ar);
        a(this.as);
        a(animatorArr[0]);
        a(animatorArr[1]);
        animatorArr[0] = ObjectAnimator.ofFloat(view, "rotationX", 0.0f, -90.0f);
        animatorArr[1] = ObjectAnimator.ofFloat(view2, "rotationX", 90.0f, 0.0f);
        animatorArr[0].addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.u.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                view.setClickable(false);
                view2.setClickable(false);
                view2.setVisibility(4);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(4);
                animatorArr[1].start();
            }
        });
        animatorArr[1].addListener(new AnimatorListenerAdapter(this, view2, runnable2) { // from class: com.bytedance.android.livesdk.chatroom.ui.u.6
            final /* synthetic */ View a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ u c;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.c = this;
                this.b = runnable3;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                this.a.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.a.setClickable(true);
                this.a.setClickable(true);
                Runnable runnable3 = this.b;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        });
        animatorArr[0].start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int width = this.U.getWidth();
        com.bytedance.android.live.base.model.user.m userHonor = this.au.getUserHonor();
        float c = ((float) ((userHonor.c() - userHonor.i()) + 1)) / ((float) ((userHonor.h() - userHonor.i()) + 1));
        if (c >= 1.0f) {
            c = 0.99f;
        }
        a(this.ar);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) (width * c));
        this.ar = ofInt;
        ((ValueAnimator) ZeusTransformUtils.preCheckCast(ofInt, ValueAnimator.class, "com.byted.broadcast.lite")).addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$IjnfuODGMV6U6Lq_5QMlvGPDs20
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u.this.b(valueAnimator);
            }
        });
        this.ar.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.u.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
                u.this.O.setClickable(false);
                u.this.U.setClickable(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                u.this.O.setClickable(true);
                u.this.U.setClickable(true);
            }
        });
        this.ar.setInterpolator(new LinearInterpolator());
        this.ar.setDuration(1000L);
        this.ar.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        ViewGroup.LayoutParams layoutParams = this.W.getLayoutParams();
        layoutParams.width = intValue;
        this.W.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        int width = this.Y.getWidth();
        com.bytedance.android.live.base.model.user.b anchorLevel = this.au.getAnchorLevel();
        float b = ((float) ((anchorLevel.b() - anchorLevel.c()) + 1)) / ((float) ((anchorLevel.d() - anchorLevel.c()) + 1));
        if (b >= 1.0f) {
            b = 0.99f;
        }
        a(this.as);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) (width * b));
        this.as = ofInt;
        ((ValueAnimator) ZeusTransformUtils.preCheckCast(ofInt, ValueAnimator.class, "com.byted.broadcast.lite")).addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$u$mFt-s8jC6H2DSc3y1Tje_DovYew
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u.this.a(valueAnimator);
            }
        });
        this.as.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.ui.u.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
                u.this.R.setClickable(false);
                u.this.Y.setClickable(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                u.this.R.setClickable(true);
                u.this.Y.setClickable(true);
            }
        });
        this.as.setInterpolator(new LinearInterpolator());
        this.as.setDuration(1000L);
        this.as.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        ViewGroup.LayoutParams layoutParams = this.aa.getLayoutParams();
        layoutParams.width = intValue;
        this.aa.setLayoutParams(layoutParams);
    }

    public void onDestroy() {
        super.onDestroy();
        this.aH = false;
        a(this.ap[0]);
        a(this.ap[1]);
        a(this.aq[0]);
        a(this.aq[1]);
        a(this.ar);
        a(this.as);
    }

    private void a(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.removeAllListeners();
        if (animator.isRunning()) {
            animator.cancel();
        }
    }

    private void a(View view) {
        view.setCameraDistance(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics().density * 16000.0f);
    }

    private void b(User user) {
        if (user == null) {
            return;
        }
        if (!user.isFollowingByRoomAuth(this.az.getRoomAuthStatus())) {
            UIUtils.setViewVisibility(this.x, 0);
            UIUtils.setViewVisibility(this.y, 8);
        } else {
            UIUtils.setViewVisibility(this.x, 8);
            UIUtils.setViewVisibility(this.y, 0);
        }
    }

    private void k() {
        com.bytedance.ies.sdk.widgets.a aVar = this.I;
        if (aVar == null) {
            return;
        }
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(this.I.b("data_live_mode", LiveMode.AUDIO), LiveMode.class, "com.byted.broadcast.lite");
        if (booleanValue && liveMode == LiveMode.VIDEO) {
            ICommerceFlashData iCommerceFlashData = (ICommerceFlashData) ZeusTransformUtils.preCheckCast(this.I.b("data_commerce_flash_info", (Object) null), ICommerceFlashData.class, "com.byted.broadcast.lite");
            if (this.z == null) {
                return;
            }
            if (iCommerceFlashData != null && iCommerceFlashData.hasAuth() && iCommerceFlashData.isOpen()) {
                this.z.setVisibility(0);
                this.z.findViewById(ZeusTransformUtils.mapRes(R.id.interact_ec_directed_splash_red_dot, "id", "interact_ec_directed_splash_red_dot")).setVisibility(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.E.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
            } else {
                this.z.setVisibility(8);
            }
        }
    }
}

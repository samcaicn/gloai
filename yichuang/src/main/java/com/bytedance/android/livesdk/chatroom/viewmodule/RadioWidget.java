package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.LinkRankApi;
import com.bytedance.android.live.ui.LinkGuestSendGiftView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.presenter.RadioViewPresenter;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.ac;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RadioWidget extends LiveRecyclableWidget implements View.OnClickListener, com.bytedance.android.livesdk.chatroom.g_.f, RadioViewPresenter.a {
    private static final String a = "RadioWidget";
    private ConstraintLayout.LayoutParams A;
    private LinkGuestSendGiftView B;
    private Disposable C;
    private TextView D;
    private DialogFragment E;
    private AnimatorSet F;
    private CompositeDisposable G = new CompositeDisposable();
    private Observer<com.bytedance.ies.sdk.widgets.d> H = new Observer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$RadioWidget$itJTR5UrdtHZ12PQ2Fk60BENmns
        public final void onChanged(Object obj) {
            RadioWidget.this.b((com.bytedance.ies.sdk.widgets.d) obj);
        }
    };
    private Observer<com.bytedance.ies.sdk.widgets.d> I = new Observer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$RadioWidget$D5e7yFkpITEx8-PzkMDC9jZK9_A
        public final void onChanged(Object obj) {
            RadioWidget.this.a((com.bytedance.ies.sdk.widgets.d) obj);
        }
    };
    private Observer<com.bytedance.ies.sdk.widgets.d> J = new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.1
        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
        }

        public void a(com.bytedance.ies.sdk.widgets.d dVar) {
            if (dVar != null && "data_audio_chat_support_send_gift_to_linker".equals(dVar.a())) {
                RadioWidget.this.B.setAllowSendGift(dVar.b() != null ? ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false);
            }
        }
    };
    private Observer<com.bytedance.ies.sdk.widgets.d> K = new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.2
        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
        }

        public void a(com.bytedance.ies.sdk.widgets.d dVar) {
            if (!RadioWidget.this.isViewValid() || dVar == null || dVar.b() == null || !"data_audio_talk_show_guide".equals(dVar.a())) {
                return;
            }
            RadioWidget.this.a((bz.a) ZeusTransformUtils.preCheckCast(dVar.b(), bz.a.class, "com.byted.broadcast.lite"));
            RadioWidget.this.k();
        }
    };
    private Room b;
    private boolean c;
    private boolean d;
    private boolean e;
    private RadioViewPresenter f;
    private ac g;
    private HSImageView h;
    private ImageView i;
    private HSImageView j;
    private FrameLayout k;
    private FrameLayout l;
    private ImageView m;
    private ImageView n;
    private HSImageView o;
    private View p;
    private View q;
    private LinearLayout r;
    private HSImageView s;
    private TextView t;
    private LinearLayout u;
    private HSImageView v;
    private TextView w;
    private LottieAnimationView x;
    private TextView y;
    private ConstraintLayout.LayoutParams z;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.f
    public void a(User user, boolean z) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.RadioViewPresenter.a
    public void a(by byVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.f
    public void a(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.ies.sdk.widgets.d dVar) {
        List list;
        if (!isViewValid() || dVar == null || (list = (List) ZeusTransformUtils.preCheckCast(dVar.b(), List.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (list.isEmpty()) {
            this.B.a();
            return;
        }
        String id = this.b.getOwner().getId();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (TextUtils.equals(dVar2.a().getId(), id)) {
                this.B.a(dVar2.c());
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null) {
            return;
        }
        com.bytedance.android.live.liveinteract.api.b.a.d dVar2 = (com.bytedance.android.live.liveinteract.api.b.a.d) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.liveinteract.api.b.a.d.class, "com.byted.broadcast.lite");
        if (this.z == null) {
            this.z = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.k.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
            this.A = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.j.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        }
        if (dVar2.a) {
            this.e = true;
            this.D.setVisibility(0);
            this.D.setText(this.b.getOwner().getNickNameByRoomAuth(this.b.mRoomAuthStatus));
            ViewGroup.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(this.z.width, this.z.height);
            ((ConstraintLayout.LayoutParams) layoutParams).topMargin = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_avatar_margin_top, "dimen", "ttlive_radio_interact_avatar_margin_top"));
            ((ConstraintLayout.LayoutParams) layoutParams).height = (int) ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_avatar_size, "dimen", "ttlive_radio_interact_avatar_size"));
            ((ConstraintLayout.LayoutParams) layoutParams).width = (int) ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_avatar_size, "dimen", "ttlive_radio_interact_avatar_size"));
            ((ConstraintLayout.LayoutParams) layoutParams).topToTop = 0;
            ((ConstraintLayout.LayoutParams) layoutParams).startToStart = 0;
            ((ConstraintLayout.LayoutParams) layoutParams).endToEnd = 0;
            this.k.setLayoutParams(layoutParams);
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(this.A.width, this.A.height);
            layoutParams2.topMargin = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_avatar_effect_margin_top, "dimen", "ttlive_radio_interact_avatar_effect_margin_top"));
            layoutParams2.height = (int) ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_avatar_effect_height, "dimen", "ttlive_radio_interact_avatar_effect_height"));
            layoutParams2.width = (int) ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_radio_interact_avatar_effect_width, "dimen", "ttlive_radio_interact_avatar_effect_width"));
            layoutParams2.topToTop = 0;
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
            this.j.setLayoutParams(layoutParams2);
            j();
            this.o.setVisibility(8);
            return;
        }
        this.e = false;
        this.D.setVisibility(8);
        this.k.setLayoutParams(this.z);
        this.j.setLayoutParams(this.A);
        l();
        f();
        if (this.m.getVisibility() == 0) {
            this.m.setVisibility(8);
            this.n.setVisibility(8);
        }
        this.B.setVisibility(8);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_radio, "layout", "ttlive_view_live_radio");
    }

    public void a(Object... objArr) {
        this.f = new RadioViewPresenter(this.context);
        this.h = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.radio_cover, "id", "radio_cover")), HSImageView.class, "com.byted.broadcast.lite");
        this.i = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.radio_avatar, "id", "radio_avatar")), ImageView.class, "com.byted.broadcast.lite");
        this.k = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_layout, "id", "avatar_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        this.l = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.emoji_container, "id", "emoji_container")), FrameLayout.class, "com.byted.broadcast.lite");
        this.m = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.silence_bg, "id", "silence_bg")), ImageView.class, "com.byted.broadcast.lite");
        this.n = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.silence_icon, "id", "silence_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.j = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.radio_effect_new, "id", "radio_effect_new")), HSImageView.class, "com.byted.broadcast.lite");
        this.B = (LinkGuestSendGiftView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.link_guest_fans_ticket_count, "id", "link_guest_fans_ticket_count")), LinkGuestSendGiftView.class, "com.byted.broadcast.lite");
        this.D = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        this.o = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.radio_background, "id", "radio_background")), HSImageView.class, "com.byted.broadcast.lite");
        this.q = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_info_container, "id", "anchor_info_container"));
        this.p = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_pause_tips_container, "id", "anchor_pause_tips_container"));
        this.r = (LinearLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_anchor_info_left_layout, "id", "guide_anchor_info_left_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        this.s = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_anchor_info_left_icon, "id", "guide_anchor_info_left_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.t = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_anchor_info_left_tv, "id", "guide_anchor_info_left_tv")), TextView.class, "com.byted.broadcast.lite");
        this.u = (LinearLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_anchor_info_right_layout, "id", "guide_anchor_info_right_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        this.v = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_anchor_info_right_icon, "id", "guide_anchor_info_right_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.w = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_anchor_info_right_tv, "id", "guide_anchor_info_right_tv")), TextView.class, "com.byted.broadcast.lite");
        this.y = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_anchor_description_tv, "id", "guide_anchor_description_tv")), TextView.class, "com.byted.broadcast.lite");
        this.x = (LottieAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guide_avatar_effect, "id", "guide_avatar_effect")), LottieAnimationView.class, "com.byted.broadcast.lite");
    }

    public void b(Object... objArr) {
        this.k.setVisibility(0);
        this.i.setVisibility(4);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.c = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.bytedance.android.livesdk.chatroom.utils.l.b(this.i, this.b.getOwner().getAvatarLargeByRoomAuth(this.b.mRoomAuthStatus));
        this.i.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.B.setAllowSendGift(((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_audio_chat_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.B.a();
        if (this.b.background != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.h, this.b.background, ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_live_placeholder, "drawable", "ttlive_bg_audio_live_placeholder"));
        } else {
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.h, com.bytedance.android.livesdk.model.e.a((com.bytedance.android.livesdk.model.e) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_LIVE_BG.getValue(), com.bytedance.android.livesdk.model.e.class, "com.byted.broadcast.lite"), this.b.getOwnerUserId()), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_audio_live_placeholder, "drawable", "ttlive_bg_audio_live_placeholder"));
        }
        this.dataCenter.b("cmd_interact_audio", this.I);
        this.dataCenter.b("data_online_changed_list", this.H);
        this.dataCenter.a("data_audio_chat_support_send_gift_to_linker", this.J);
        this.dataCenter.a("data_audio_talk_show_guide", this.K);
        this.dataCenter.a("cmd_live_radio", new com.bytedance.android.live.liveinteract.api.b.a.d(false));
        this.f.a2((RadioViewPresenter.a) this);
        if (!this.c) {
            this.i.setVisibility(0);
            f();
        }
        a(y.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(bz.a aVar) {
        if (aVar == null || aVar.a == null || aVar.a.size() < 3) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            bz.b bVar = (bz.b) ZeusTransformUtils.preCheckCast(aVar.a.get(i), bz.b.class, "com.byted.broadcast.lite");
            if (i == 0) {
                if (TextUtils.isEmpty(bVar.a)) {
                    this.u.setVisibility(4);
                } else {
                    this.w.setText(bVar.a);
                    if (bVar.b == null) {
                        this.v.setVisibility(8);
                    } else {
                        com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.v, bVar.b);
                    }
                }
            } else if (i == 1) {
                if (TextUtils.isEmpty(bVar.a)) {
                    this.r.setVisibility(4);
                } else {
                    this.t.setText(bVar.a);
                    if (bVar.b == null) {
                        this.s.setVisibility(8);
                    } else {
                        com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) this.s, bVar.b);
                    }
                }
            } else if (TextUtils.isEmpty(bVar.a)) {
                this.y.setVisibility(8);
            } else {
                this.y.setText(bVar.a);
            }
        }
    }

    private void e() {
        Room room;
        Disposable disposable = this.C;
        if ((disposable != null && !disposable.isDisposed()) || (room = this.b) == null || room.getOwner() == null) {
            return;
        }
        this.C = ((LinkRankApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkRankApi.class), LinkRankApi.class, "com.byted.broadcast.lite")).getLinkerRankList(this.b.getId(), this.b.getOwner().getId(), this.b.getOwner().getId(), 5L).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$RadioWidget$WfFFmciCCn_-f600o6pHZhVBPCA
            public final void accept(Object obj) {
                RadioWidget.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$RadioWidget$zKoxe80KcK24wPYodBzAo6Qr9b4
            public final void accept(Object obj) {
                RadioWidget.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar == null || dVar.data == 0) {
            return;
        }
        DialogFragment dialogFragment = this.E;
        if (dialogFragment == null || dialogFragment.getDialog() == null || !this.E.getDialog().isShowing()) {
            DialogFragment linkerRankDialog = ((IRankService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite")).getLinkerRankDialog((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), this.dataCenter, (com.bytedance.android.livesdk.rank.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.rank.model.e.class, "com.byted.broadcast.lite"), this.b.getOwner());
            this.E = linkerRankDialog;
            linkerRankDialog.show(((FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinerRankDialog");
        }
    }

    public void a_() {
        this.f.detachView();
        j();
        l();
        this.dataCenter.c("cmd_interact_audio", this.I);
        this.dataCenter.c("data_online_changed_list", this.H);
        this.dataCenter.c("data_audio_chat_support_send_gift_to_linker", this.J);
        this.dataCenter.c("data_audio_talk_show_guide", this.K);
        CompositeDisposable compositeDisposable = this.G;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        Disposable disposable = this.C;
        if (disposable != null && !disposable.isDisposed()) {
            this.C.dispose();
        }
        DialogFragment dialogFragment = this.E;
        if (dialogFragment != null && dialogFragment.getDialog() != null && this.E.getDialog().isShowing()) {
            this.E.dismissAllowingStateLoss();
        }
        this.E = null;
    }

    private void f() {
        String str;
        if (this.e) {
            str = (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_INTERACT_AVATAR_EFFECT.getValue(), String.class, "com.byted.broadcast.lite");
        } else {
            str = (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_LIVE_WEBP.getValue(), String.class, "com.byted.broadcast.lite");
        }
        if (TextUtils.isEmpty(str)) {
            com.bytedance.android.live.core.b_.a.e(a, "radio effect is null");
            return;
        }
        this.j.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse(str)).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
        this.j.setVisibility(0);
    }

    private void j() {
        this.j.setController((com.facebook.drawee.g.a) null);
        this.j.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.e) {
            int a2 = an.a(30.0f);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.B, (Property<LinkGuestSendGiftView, Float>) View.ALPHA, 1.0f, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.y, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(240L);
            animatorSet.playTogether(ofFloat, ofFloat2);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (TextUtils.isEmpty(RadioWidget.this.y.getText())) {
                        return;
                    }
                    RadioWidget.this.y.setVisibility(0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    RadioWidget.this.B.setVisibility(8);
                }
            });
            float f = a2;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.u, (Property<LinearLayout, Float>) View.TRANSLATION_Y, f, 0.0f);
            ofFloat3.setDuration(800L);
            ofFloat3.setInterpolator(PathInterpolatorCompat.create(0.03f, 0.2f, 0.16f, 0.99f));
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.u, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f);
            ofFloat4.setDuration(400L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setStartDelay(240L);
            animatorSet2.playTogether(ofFloat4, ofFloat3);
            animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (TextUtils.isEmpty(RadioWidget.this.w.getText())) {
                        return;
                    }
                    RadioWidget.this.u.setVisibility(0);
                    RadioWidget.this.u.setAlpha(0.0f);
                }
            });
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.r, (Property<LinearLayout, Float>) View.TRANSLATION_Y, f, 0.0f);
            ofFloat5.setInterpolator(PathInterpolatorCompat.create(0.14f, 1.0f, 0.34f, 1.0f));
            ofFloat5.setDuration(800L);
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.r, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f);
            ofFloat6.setDuration(400L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.setStartDelay(640L);
            animatorSet3.playTogether(ofFloat6, ofFloat5);
            animatorSet3.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (TextUtils.isEmpty(RadioWidget.this.t.getText())) {
                        return;
                    }
                    RadioWidget.this.r.setVisibility(0);
                    RadioWidget.this.r.setAlpha(0.0f);
                }
            });
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.y, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
            ofFloat7.setDuration(240L);
            ofFloat7.setStartDelay(5480L);
            ofFloat7.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.6
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    RadioWidget.this.y.setVisibility(8);
                    RadioWidget.this.y.setText("");
                    if (RadioWidget.this.e) {
                        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.liveinteract.api.b.a.c());
                    }
                }
            });
            float f2 = -a2;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.u, (Property<LinearLayout, Float>) View.TRANSLATION_Y, 0.0f, f2);
            ofFloat8.setDuration(800L);
            ofFloat8.setInterpolator(PathInterpolatorCompat.create(0.84f, 0.02f, 0.75f, 0.99f));
            ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.u, (Property<LinearLayout, Float>) View.ALPHA, 1.0f, 0.0f);
            ofFloat9.setDuration(320L);
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.setStartDelay(5000L);
            animatorSet4.playTogether(ofFloat8, ofFloat9);
            animatorSet4.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    RadioWidget.this.u.setVisibility(8);
                    RadioWidget.this.w.setText("");
                }
            });
            ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.r, (Property<LinearLayout, Float>) View.TRANSLATION_Y, 0.0f, f2);
            ofFloat10.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.68f, 0.06f));
            ofFloat10.setDuration(760L);
            ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(this.r, (Property<LinearLayout, Float>) View.ALPHA, 1.0f, 0.0f);
            ofFloat11.setDuration(320L);
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.setStartDelay(5040L);
            animatorSet5.playTogether(ofFloat10, ofFloat11);
            animatorSet5.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    RadioWidget.this.r.setVisibility(8);
                    RadioWidget.this.t.setText("");
                }
            });
            this.F = new AnimatorSet();
            if (TextUtils.isEmpty(this.y.getText())) {
                this.F.playTogether(animatorSet2, animatorSet3, animatorSet5, animatorSet4, ofFloat7);
            } else {
                this.F.playTogether(animatorSet, animatorSet2, animatorSet3, animatorSet5, animatorSet4, ofFloat7);
            }
            this.F.start();
            this.x.setVisibility(0);
            this.x.setAnimation("radio_guide_oval.json");
            this.x.playAnimation();
        }
    }

    private void l() {
        AnimatorSet animatorSet = this.F;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.F.cancel();
        }
        this.r.setVisibility(8);
        this.u.setVisibility(8);
        this.y.setVisibility(8);
        this.x.cancelAnimation();
        this.x.setVisibility(8);
    }

    private <T> void a(Class<T> cls) {
        this.G.add(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).subscribe(new Consumer<T>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RadioWidget.9
            public void accept(T t) throws Exception {
                if (ZeusTransformUtils.instanceOf(t, y.class)) {
                    RadioWidget.this.a((y) ZeusTransformUtils.preCheckCast(t, y.class, "com.byted.broadcast.lite"));
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(y yVar) {
        int b = yVar.b();
        if (b == 3) {
            if (this.c) {
                this.i.setVisibility(0);
                f();
                return;
            }
            return;
        }
        if (b != 30) {
            if (b != 31) {
                return;
            }
            this.q.setVisibility(0);
            this.p.setVisibility(8);
            return;
        }
        this.q.setVisibility(8);
        if (this.e) {
            this.p.setVisibility(0);
        }
    }

    public void onPause() {
        super.onPause();
        l();
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.f
    public void a(String str, boolean z) {
        if (this.d != z) {
            this.d = z;
            if (z && this.n.getVisibility() == 8) {
                f();
            } else {
                j();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.f
    public void b(String str, boolean z) {
        if (TextUtils.equals(str, this.b.getOwner().getId())) {
            if (z) {
                this.m.setVisibility(0);
                this.n.setVisibility(0);
                j();
            } else {
                this.m.setVisibility(8);
                this.n.setVisibility(8);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.radio_avatar, "id", "radio_avatar")) {
            m();
            a(this.b.getOwner());
        } else if (id == ZeusTransformUtils.mapRes(R.id.radio_background, "id", "radio_background")) {
            m();
        } else if (id == ZeusTransformUtils.mapRes(R.id.link_guest_fans_ticket_count, "id", "link_guest_fans_ticket_count")) {
            e();
        }
    }

    private void m() {
        boolean z = this.c;
        if (z && this.e) {
            this.dataCenter.a("cmd_open_interact_manage_dialog_by_anchor", true);
        } else {
            if (z || !this.e) {
                return;
            }
            this.dataCenter.a("cmd_open_interact_manage_dialog_by_anchor", true);
        }
    }

    private void a(User user) {
        if (user != null) {
            String str = TextUtils.equals(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), user.getId()) ? "oneself" : "anchor";
            HashMap hashMap = new HashMap();
            hashMap.put("user_id", user.getId());
            hashMap.put("user_type", str);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_seat_head_click", hashMap, new Object[]{s.class, Room.class});
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ac acVar = this.g;
        if (acVar != null) {
            acVar.a(i, i2, intent);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.RadioViewPresenter.a
    public void b() {
        this.g.b();
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_cover_wait_for_review, "string", "ttlive_live_radio_cover_wait_for_review"));
        HashMap hashMap = new HashMap();
        hashMap.put("is_success", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        com.bytedance.android.livesdk.log.h.a().a("background_pic_upload", hashMap, new Object[]{new s().a("live_take_detail").b("live_take"), Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.RadioViewPresenter.a
    public void c() {
        this.g.b();
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_cover_upload_failed, "string", "ttlive_live_radio_cover_upload_failed"));
        HashMap hashMap = new HashMap();
        hashMap.put("is_success", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        com.bytedance.android.livesdk.log.h.a().a("background_pic_upload", hashMap, new Object[]{new s().a("live_take_detail").b("live_take"), Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.RadioViewPresenter.a
    public void a(String str) {
        this.b.getOwner().setBackgroundImgUrl(str);
        this.o.setVisibility(4);
        com.bytedance.android.livesdk.chatroom.utils.l.b(this.i, this.b.getOwner().getAvatarLarge());
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.RadioViewPresenter.a
    public void d() {
        if (this.c) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_cover_review_not_passed, "string", "ttlive_live_radio_cover_review_not_passed"));
        }
    }
}

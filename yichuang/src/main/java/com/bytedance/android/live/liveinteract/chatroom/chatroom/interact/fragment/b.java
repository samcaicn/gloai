package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.w;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.InviterRivalExtra;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;

/* compiled from: InteractPKBeInviteFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends c.b implements View.OnClickListener {
    private View A;
    private View B;
    private HSImageView C;
    private View D;
    private HSImageView E;
    private View F;

    /* renamed from: a, reason: collision with root package name */
    private PkTagsContainerView f4914a;

    /* renamed from: b, reason: collision with root package name */
    private TextView f4915b;

    /* renamed from: c, reason: collision with root package name */
    private User f4916c;
    private User d;
    private long e;
    private long f;
    private long g;
    private TextView h;
    private ConstraintLayout i;
    private String j;
    private Room k;
    private int m;
    private InviterRivalExtra n;
    private List<BattleRivalTag> o;
    private View p;
    private View q;
    private j r;
    private ViewGroup t;
    private PkPreviewWindow u;
    private boolean v;
    private View w;
    private TextView x;
    private PkTagsContainerView y;
    private BattleLinkerInviteMessageExtra z;
    private String[] l = {"mutual_follow", "recommend", "recent", "other_follow"};
    private Room s = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(d dVar) throws Exception {
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    public static c.b a(m.b bVar, a aVar, ch chVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        b bVar3 = new b();
        bVar3.setPresenter(new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.c(bVar3, aVar));
        bVar3.mDialog = bVar2;
        bVar3.f4916c = bVar2.d().getOwner();
        bVar3.f = bVar2.d().getId();
        a(bVar3, chVar);
        return bVar3;
    }

    private static void a(b bVar, ch chVar) {
        if (chVar == null || chVar.a() == null) {
            return;
        }
        BattleLinkerInviteMessageExtra a2 = chVar.a();
        if (a2.inviteRoom != null) {
            bVar.d = a2.inviteRoom.getOwner();
        }
        bVar.e = chVar.b;
        bVar.k = a2.inviteRoom;
        bVar.j = a2.tips;
        bVar.m = a2.inviteType;
        bVar.n = a2.extra;
        bVar.o = a2.tagList;
        bVar.v = a2.previewLiveStream;
        bVar.z = a2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        int i;
        int i2;
        int i3;
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_invite_firstperiod, "layout", "ttlive_fragment_interact_pk_invite_firstperiod"), viewGroup, false, "com.byted.broadcast.lite");
        this.f4915b = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")), TextView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept")), TextView.class, "com.byted.broadcast.lite");
        this.p = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_location_icon, "id", "ttlive_location_icon"));
        this.q = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ic_fire_number, "id", "ic_fire_number"));
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_inviter_head_view, "id", "ttlive_inviter_head_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.A = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ll_ban_be_invite, "id", "ll_ban_be_invite"));
        this.B = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.image_container_when_selected, "id", "image_container_when_selected"));
        this.C = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.image_when_selected, "id", "image_when_selected")), HSImageView.class, "com.byted.broadcast.lite");
        this.D = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.audio_preview_effect_bg, "id", "audio_preview_effect_bg"));
        this.E = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.audio_preview_effect, "id", "audio_preview_effect")), HSImageView.class, "com.byted.broadcast.lite");
        this.F = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_linearlayout, "id", "ttlive_linearlayout"));
        VHeadView vHeadView2 = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.inviter_gender_view, "id", "inviter_gender_view")), VHeadView.class, "com.byted.broadcast.lite");
        VHeadView vHeadView3 = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_inviter_nick_name, "id", "tv_inviter_nick_name")), TextView.class, "com.byted.broadcast.lite");
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_inviter_audience_number, "id", "ttlive_inviter_audience_number")), TextView.class, "com.byted.broadcast.lite");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_audience_icon, "id", "ttlive_audience_icon")), ImageView.class, "com.byted.broadcast.lite");
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_inviter_fire_number, "id", "tv_inviter_fire_number")), TextView.class, "com.byted.broadcast.lite");
        this.t = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.head_view_container, "id", "head_view_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.y = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ll_live_tags_container, "id", "ll_live_tags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
        this.w = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.layout_fire_number, "id", "layout_fire_number"));
        this.x = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_reason, "id", "tv_recommend_reason")), TextView.class, "com.byted.broadcast.lite");
        this.f4914a = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.usertags_container, "id", "usertags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
        this.i = (ConstraintLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_beinvited_constraintlayout, "id", "ttlive_beinvited_constraintlayout")), ConstraintLayout.class, "com.byted.broadcast.lite");
        this.u = (PkPreviewWindow) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.preview_container, "id", "preview_container")), PkPreviewWindow.class, "com.byted.broadcast.lite");
        this.f4915b.setOnClickListener(this);
        this.h.setOnClickListener(this);
        f();
        g();
        e();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.F.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        if (i.b() && !i.c()) {
            marginLayoutParams.topMargin = an.a(33.0f);
        } else {
            marginLayoutParams.topMargin = an.a(25.0f);
        }
        this.F.setLayoutParams(marginLayoutParams);
        if (i.b()) {
            textView = textView4;
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            this.h.setTextColor(-1);
            this.f4915b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_round_rectangle_btn, "drawable", "ttlive_bg_live_round_rectangle_btn"));
            inflate.findViewById(ZeusTransformUtils.mapRes(R.id.divider_horizontal, "id", "divider_horizontal")).setVisibility(8);
            inflate.findViewById(ZeusTransformUtils.mapRes(R.id.divider_vertical, "id", "divider_vertical")).setVisibility(8);
            if (this.k.getOwner() != null && this.k.getOwner().getAvatarMedium() != null) {
                l.a(this.C, this.k.getOwner().getAvatarMedium(), this.C.getWidth(), this.C.getHeight());
            } else {
                this.C.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pklist_default_preview, "drawable", "ttlive_ic_pklist_default_preview"));
            }
            if (this.k.isLiveTypeAudio()) {
                this.E.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse("http://sf1-dycdn-tos.pstatp.com/obj/live-android/audio_preview_effect.webp")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
                i2 = 0;
                this.E.setVisibility(0);
                this.D.setVisibility(0);
                i3 = 8;
            } else {
                i2 = 0;
                i3 = 8;
                this.E.setVisibility(8);
                this.D.setVisibility(8);
            }
            this.B.setVisibility(i2);
            this.t.setVisibility(i3);
            vHeadView3.setVisibility(i2);
            User user = this.d;
            if (user != null && user.getGender() == 1) {
                vHeadView3.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            } else {
                User user2 = this.d;
                if (user2 != null && user2.getGender() == 2) {
                    vHeadView3.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
                } else {
                    vHeadView3.setVisibility(8);
                }
            }
        } else {
            textView = textView4;
        }
        c();
        this.i.setVisibility(0);
        User user3 = this.d;
        if (user3 != null) {
            l.b(vHeadView, user3.getAvatarThumb(), vHeadView.getWidth(), vHeadView.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            textView2.setText(this.d.getNickName());
            if (i.b()) {
                vHeadView2.setVisibility(8);
            } else {
                vHeadView2.setVisibility(0);
            }
            if (this.d.getGender() == 1) {
                vHeadView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            } else if (this.d.getGender() == 2) {
                vHeadView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
            } else {
                vHeadView2.setVisibility(8);
            }
        }
        if (this.k != null && com.bytedance.android.live.linkpk.c.h().j > 0) {
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            textView3.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_user_list_audience_number, "string", "ttlive_interact_pk_user_list_audience_number"), com.bytedance.android.live.uikit.c.a.a(this.k.getUserCount())));
        }
        InviterRivalExtra inviterRivalExtra = this.n;
        if (inviterRivalExtra != null) {
            if (inviterRivalExtra.textType == u.a.d.ordinal() || this.n.textType == u.a.e.ordinal()) {
                i = 0;
                if (this.n.text != null && this.n.text.length() > 0) {
                    this.p.setVisibility(0);
                }
            } else {
                this.p.setVisibility(8);
                i = 0;
                this.q.setVisibility(0);
            }
            if (this.n.text != null && !this.n.text.isEmpty()) {
                TextView textView5 = textView;
                textView5.setVisibility(i);
                textView5.setText(this.n.text);
            } else {
                this.q.setVisibility(8);
                textView.setVisibility(8);
            }
        } else {
            textView.setVisibility(8);
        }
        this.mDialog.a(false);
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(10);
        return inflate;
    }

    private void e() {
        BattleLinkerInviteMessageExtra battleLinkerInviteMessageExtra;
        if (i.b() && i.c() && (battleLinkerInviteMessageExtra = this.z) != null && battleLinkerInviteMessageExtra.recommendReason != null) {
            this.x.setText(this.z.recommendReason);
            this.x.setVisibility(0);
            a(this.z.recommendReason);
            return;
        }
        this.x.setVisibility(8);
    }

    private void f() {
        BattleLinkerInviteMessageExtra battleLinkerInviteMessageExtra;
        if (i.b() && i.c() && (battleLinkerInviteMessageExtra = this.z) != null && battleLinkerInviteMessageExtra.userTags != null) {
            this.f4914a.a(this.z.userTags, true, this.k, 9, "invited_window");
        } else {
            if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ATTRACTION_LABEL_UNIFIED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || this.o == null) {
                return;
            }
            this.f4914a.setOldTag(true);
            this.f4914a.a(this.o, true, this.k, 9, "invited_window");
        }
    }

    private void g() {
        if (i.b() && i.c() && this.z != null) {
            this.w.setVisibility(8);
            this.y.setVisibility(0);
            this.y.a(this.z.roomTags, true, this.k, 11, "invited_window");
        }
    }

    private void a(String str) {
        HashMap hashMap = new HashMap();
        Room room = this.k;
        if (room != null) {
            hashMap.put("show_user_id", String.valueOf(room.getOwnerUserId()));
        }
        hashMap.put("content", str);
        hashMap.put("show_from", "invited_window");
        h.a().a("livesdk_pk_recommend_show", hashMap, new Object[]{Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.c.b
    public void a(int i) {
        if (this.mStatusViewValid) {
            this.f4915b.setText(w.a(getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_time, "string", "ttlive_interact_refuse_time")), new Object[]{Integer.valueOf(i)}));
            if (i == 0) {
                j jVar = this.r;
                if (jVar != null && jVar.isShowing()) {
                    this.r.dismiss();
                }
                if (this.d != null) {
                    ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(5, this.e, this.f, this.d);
                }
                this.mDialog.a(false);
                HashMap hashMap = new HashMap();
                hashMap.put("event_page", "live_detail");
                hashMap.put("room_id", String.valueOf(this.mDialog.d().getId()));
                User user = this.d;
                if (user != null) {
                    hashMap.put("inviter_id", String.valueOf(user.getId()));
                }
                User user2 = this.f4916c;
                if (user2 != null) {
                    hashMap.put("invitee_id", String.valueOf(user2.getId()));
                }
                if (this.mDataHolder.N == 1) {
                    HashMap hashMap2 = new HashMap(hashMap);
                    hashMap2.put("theme", this.mDataHolder.l);
                    hashMap2.put("pk_time", String.valueOf(this.mDataHolder.j));
                    h.a().a("random_match_cancel", hashMap2, new Object[]{new s().b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other")});
                }
                hashMap.put("match_type", this.mDataHolder.N == 1 ? "random" : "manual");
                if (this.mDataHolder.j == 0) {
                    hashMap.put("connection_type", "anchor");
                } else {
                    hashMap.put("connection_type", "manual_pk");
                    hashMap.put("theme", this.mDataHolder.l);
                    hashMap.put("pk_time", String.valueOf(this.mDataHolder.j));
                }
                hashMap.put("is_oncemore", "0");
                hashMap.put("selection", "reject");
                i iVar = new i();
                if (this.mDataHolder.j > 0 && this.mDataHolder.N == 0) {
                    iVar.a(this.m);
                }
                h.a().a("connection_invited", hashMap, new Object[]{new s(), iVar, Room.class, this.mDataHolder.l()});
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.c.b
    public void a() {
        this.mDialog.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return i.b() ? 230.0f : 180.0f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getRightButtonView() {
        if (i.b()) {
            this.A.setVisibility(0);
            this.A.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$b$yBbRb8lJnh7h6jksoOTBhsp3mxA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.b(view);
                }
            });
            return null;
        }
        this.A.setVisibility(8);
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_ban_be_invite_setting, "layout", "ttlive_view_ban_be_invite_setting"), (ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        ((Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_ban_be_invite, "id", "switch_ban_be_invite")), Switch.class, "com.byted.broadcast.lite")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$b$tzicR95baLmqlJnzFK45aee7-98
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.a(view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        h();
    }

    private void h() {
        HashMap hashMap = new HashMap();
        hashMap.put("auto_reject_curr_room", true);
        ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(this.s.getId(), this.s.getOwner() != null ? this.s.getOwner().getSecUid() : "", 3, hashMap).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$b$NavQKL9gvcKgwviLqIzQWr8Chco
            public final void accept(Object obj) {
                b.a((d) obj);
            }
        }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(2, this.e, this.f, this.d);
        this.mDataHolder.g();
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a();
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_ban_pk_be_invite_toast, "string", "ttlive_live_ban_pk_be_invite_toast"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_be_invite_left_tips, "layout", "ttlive_view_pk_be_invite_left_tips"), (ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.left_be_invited_tips, "id", "left_be_invited_tips")), TextView.class, "com.byted.broadcast.lite")).setText(this.j);
        return inflate;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a();
        d();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mDialog.a(true);
        d();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        HashMap hashMap = new HashMap();
        hashMap.put("event_page", "live_detail");
        hashMap.put("room_id", String.valueOf(this.mDialog.d().getId()));
        User user = this.d;
        if (user != null) {
            hashMap.put("inviter_id", String.valueOf(user.getId()));
        }
        User user2 = this.f4916c;
        if (user2 != null) {
            hashMap.put("invitee_id", String.valueOf(user2.getId()));
        }
        if ((id == ZeusTransformUtils.mapRes(R.id.bt_clear, "id", "bt_clear") || id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")) && this.mDataHolder.N == 1) {
            HashMap hashMap2 = new HashMap(hashMap);
            hashMap2.put("theme", this.mDataHolder.l);
            hashMap2.put("pk_time", String.valueOf(this.mDataHolder.j));
            h.a().a("random_match_cancel", hashMap2, new Object[]{new s().b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other")});
        }
        if (id == ZeusTransformUtils.mapRes(R.id.bt_clear, "id", "bt_clear") && this.mDataHolder.N == 0) {
            HashMap hashMap3 = new HashMap();
            Room d = this.mDialog.d();
            if (d != null) {
                hashMap3.put("room_id", String.valueOf(d.getId()));
                hashMap3.put("anchor_id", String.valueOf(d.getOwnerUserId()));
            }
            User user3 = this.f4916c;
            if (user3 != null) {
                hashMap3.put("invitee_id", String.valueOf(user3.getId()));
            }
            h.a().a("livesdk_manual_match_cancel", hashMap3, new Object[0]);
        }
        if (id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse") || id == ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept")) {
            if (this.mDataHolder.j == 0) {
                hashMap.put("connection_type", "anchor");
            } else {
                hashMap.put("connection_type", "manual_pk");
                hashMap.put("theme", this.mDataHolder.l);
                hashMap.put("pk_time", String.valueOf(this.mDataHolder.j));
            }
            hashMap.put("is_oncemore", "0");
            hashMap.put("selection", id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse") ? "reject" : "accept");
            i iVar = new i();
            if (this.mDataHolder.j > 0 && this.mDataHolder.N == 0) {
                iVar.a(this.m);
            }
            h.a().a("connection_invited", hashMap, new Object[]{iVar, new s().b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other"), this.mDataHolder.l(), Room.class});
        }
        if (id == ZeusTransformUtils.mapRes(R.id.bt_clear, "id", "bt_clear")) {
            if (this.f4916c != null) {
                ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(this.e, this.f, this.f4916c.getId(), this.g, this.f4916c.getSecUid(), "click_item_cancel");
            }
            this.mDataHolder.e = "";
            this.mDialog.dismiss();
            return;
        }
        if ((id == ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept") || id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")) && this.d != null) {
            if (id == ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept") && ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_draw_quit_draw_and_guess, "string", "ttlive_draw_quit_draw_and_guess");
                int mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_draw_quit_draw_game_content, "string", "ttlive_draw_quit_draw_game_content");
                j.a aVar = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4);
                if (mapRes != -1) {
                    aVar.b(mapRes);
                }
                j.a a2 = aVar.a(false).c(mapRes2).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$b$QTyEofaAajRIslz4HECR76AgJAw
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        b.this.a(dialogInterface, i);
                    }
                });
                int mapRes3 = ZeusTransformUtils.mapRes(R.string.ttlive_live_play_close, "string", "ttlive_live_play_close");
                final String str = IInteractService.CMD_DRAW_GUESS;
                this.r = a2.a(1, mapRes3, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$b$jWk2pjn-VWsnCNeWu5Btt33M6vU
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        b.this.a(str, dialogInterface, i);
                    }
                }).b();
                return;
            }
            ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse") ? 2 : 1, this.e, this.f, this.d);
            if (id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")) {
                this.mDataHolder.g();
            }
            ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(2, this.e, this.f, this.d);
        this.mDataHolder.g();
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getPkInvitedObservable().onNext(str);
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(1, this.e, this.f, this.d);
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a();
    }

    public void b() {
        if (this.d != null) {
            if (((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
                ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(9, this.e, this.f, this.d);
            } else {
                ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a(2, this.e, this.f, this.d);
            }
        }
        this.mDataHolder.g();
        ((c.a) ZeusTransformUtils.preCheckCast(this.mPresenter, c.a.class, "com.byted.broadcast.lite")).a();
    }

    public void c() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_RECEIVE_PANEL_PREVIEW_STREAM_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.v) {
            this.u.setVisibility(0);
            this.u.a(this.k, null, new PkPreviewWindow.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$b$sz5SXywvxg9m9BNr2gAHTPtiDPY
                @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow.a
                public final void onShow() {
                    b.this.i();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.t.setVisibility(8);
        this.B.setVisibility(8);
        HashMap hashMap = new HashMap();
        hashMap.put("play_from", "auto");
        hashMap.put("play_type", this.m == 1 ? "mutual" : "recommend");
        h.a().a("livesdk_pk_user_video_play", hashMap, new Object[]{Room.class, s.class});
    }

    public void d() {
        this.u.a();
    }
}

package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.linkpk.UserListInviteType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.h;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder.PKListUserViewBinder;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g_.a_.j;
import com.bytedance.android.livesdk.chatroom.g_.a_.k;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.StringUtils;
import com.facebook.drawee.backends.pipeline.c;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;

/* compiled from: PKListUserViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends RecyclerView.ViewHolder {
    private final PkTagsContainerView A;
    private final View B;
    private final HSImageView C;
    private final HSImageView D;
    private View E;
    private com.bytedance.ies.sdk.widgets.a F;
    private HashMap<String, String> G;
    private boolean H;
    private String I;
    private j J;
    private a K;

    /* renamed from: a, reason: collision with root package name */
    public int f5165a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5166b;

    /* renamed from: c, reason: collision with root package name */
    public Room f5167c;
    public u d;
    private final PkPreviewWindow e;
    private final ViewGroup f;
    private final View g;
    private final HSImageView h;
    private final View i;
    private final HSImageView j;
    private final VHeadView k;
    private final VHeadView l;
    private final VHeadView m;
    private final TextView n;
    private final TextView o;
    private final TextView p;
    private final ImageView q;
    private final TextView r;
    private final HSImageView s;
    private final View t;
    private final h.a u;
    private final ImageView v;
    private final View w;
    private final PkTagsContainerView x;
    private final View y;
    private final TextView z;

    /* compiled from: PKListUserViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void b(int i);
    }

    static /* synthetic */ void a(d dVar, List list) {
        dVar.b((List<BattleRivalTag>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void b(d dVar, List list) {
        dVar.a((List<BattleRivalTag>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public void a() {
        e();
    }

    public void b() {
        j jVar = this.J;
        if (jVar != null && jVar.g) {
            a(a.DEFAULT_SELECT);
        } else {
            a(a.NON_SELECT);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, h.a aVar, com.bytedance.ies.sdk.widgets.a aVar2) {
        super(view);
        h.a aVar3 = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        this.d = null;
        this.K = a.NON_SELECT;
        this.l = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.n = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fire_number, "id", "tv_fire_number")), TextView.class, "com.byted.broadcast.lite");
        this.v = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ic_fire_number, "id", "ic_fire_number")), ImageView.class, "com.byted.broadcast.lite");
        this.r = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, "com.byted.broadcast.lite");
        this.s = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_invite, "id", "iv_invite")), HSImageView.class, "com.byted.broadcast.lite");
        this.t = view.findViewById(ZeusTransformUtils.mapRes(R.id.invite_container, "id", "invite_container"));
        this.w = view.findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
        this.p = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_audience_number, "id", "ttlive_audience_number")), TextView.class, "com.byted.broadcast.lite");
        this.q = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_audience_icon, "id", "ttlive_audience_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.m = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.E = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_location_icon, "id", "ttlive_location_icon"));
        this.x = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
        this.A = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.roomTags_container, "id", "roomTags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
        this.y = view.findViewById(ZeusTransformUtils.mapRes(R.id.layout_fire_number, "id", "layout_fire_number"));
        this.z = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_recommend_reason, "id", "tv_recommend_reason")), TextView.class, "com.byted.broadcast.lite");
        this.e = (PkPreviewWindow) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.preview_container, "id", "preview_container")), PkPreviewWindow.class, "com.byted.broadcast.lite");
        this.f = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.image_container_when_selected, "id", "image_container_when_selected")), ViewGroup.class, "com.byted.broadcast.lite");
        this.g = view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view_container, "id", "head_view_container"));
        this.h = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.image_when_selected, "id", "image_when_selected")), HSImageView.class, "com.byted.broadcast.lite");
        this.i = view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_preview_effect_bg, "id", "audio_preview_effect_bg"));
        this.j = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.audio_preview_effect, "id", "audio_preview_effect")), HSImageView.class, "com.byted.broadcast.lite");
        this.k = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.play_icon_view, "id", "play_icon_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.B = view.findViewById(ZeusTransformUtils.mapRes(R.id.grade_level_container, "id", "grade_level_container"));
        this.C = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_grade, "id", "iv_grade")), HSImageView.class, "com.byted.broadcast.lite");
        this.D = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_level, "id", "iv_level")), HSImageView.class, "com.byted.broadcast.lite");
        this.u = aVar3;
        this.F = aVar2;
        this.G = new HashMap<>();
    }

    public void a(final PKListUserViewBinder.a aVar) {
        User owner;
        u e;
        if (aVar.getF5134b() == null || (owner = aVar.getF5134b().getOwner()) == null) {
            return;
        }
        this.f5167c = aVar.getF5134b();
        this.I = aVar.getI();
        this.f5165a = aVar.getD();
        this.f5166b = aVar.getL();
        this.J = aVar.getF5133a();
        if (aVar.getE() != null) {
            this.d = aVar.getE();
        }
        k kVar = aVar.getF5133a() != null ? aVar.getF5133a().h : null;
        b(aVar, owner);
        a(aVar, owner);
        a(aVar.getF5134b(), aVar.getG(), this.d, kVar);
        final int i = (((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom() == null || aVar.getE() == null || (e = aVar.getE()) == null) ? 0 : e.d;
        a(this.d, aVar.getF5134b(), aVar.getD(), i);
        final u uVar = this.d;
        final k kVar2 = kVar;
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$d$2rWoPqqzGdKSEc93vGSh8AoQDvs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(aVar, uVar, i, kVar2, view);
            }
        });
        this.w.setVisibility(aVar.getF5135c() ? 0 : 8);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$d$kzG96d_GtdHiosf1f2qZNyelfD4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(aVar, view);
            }
        });
        a(aVar.getF5134b(), aVar.getI(), kVar, uVar);
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PKListUserViewBinder.a aVar, u uVar, int i, k kVar, View view) {
        a(aVar.getF5134b(), aVar.getI(), uVar, i, aVar.getF5133a(), kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PKListUserViewBinder.a aVar, View view) {
        if (aVar.getJ() != null) {
            aVar.getJ().b(getAdapterPosition());
        }
    }

    private void a(PKListUserViewBinder.a aVar, User user) {
        this.n.setText(user.getNickName());
        if (i.c() && aVar.getF5133a() != null) {
            a(aVar.getF5133a().e);
            b(aVar.getF5133a().d);
            if (StringUtils.isEmpty(aVar.getF5133a().f)) {
                this.z.setVisibility(8);
            } else {
                this.z.setText(aVar.getF5133a().f);
                this.z.setVisibility(0);
            }
            a(aVar.getF5133a().f);
            if (aVar.getF5133a().g) {
                a(a.DEFAULT_SELECT);
            } else {
                a(a.NON_SELECT);
            }
        } else {
            if (aVar.getF5134b() != null) {
                a(aVar.getF5134b());
            }
            this.x.setOldTag(true);
            a(aVar.g());
            this.y.setVisibility(0);
            this.A.setVisibility(8);
            this.z.setVisibility(8);
            a(a.NON_SELECT);
            a(this.d);
        }
        if (aVar.getF5133a() != null && aVar.getF5133a().i != null) {
            this.B.setVisibility(0);
            l.a(this.C, aVar.getF5133a().i.gradeMedal);
            l.a(this.D, aVar.getF5133a().i.levelImage);
            return;
        }
        this.B.setVisibility(8);
    }

    private void b(PKListUserViewBinder.a aVar, User user) {
        l.b(this.l, user.getAvatarThumb(), this.l.getWidth(), this.l.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        if (i.c()) {
            if (this.f5167c.getOwner() != null && this.f5167c.getOwner().getAvatarMedium() != null) {
                l.a(this.h, this.f5167c.getOwner().getAvatarMedium(), this.h.getWidth(), this.h.getHeight());
            } else {
                this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pklist_default_preview, "drawable", "ttlive_ic_pklist_default_preview"));
            }
            if (this.f5167c.isLiveTypeAudio()) {
                this.j.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(c.a().a(Uri.parse("http://sf1-dycdn-tos.pstatp.com/obj/live-android/audio_preview_effect.webp")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
                this.j.setVisibility(0);
                this.i.setVisibility(0);
            } else {
                this.j.setVisibility(8);
                this.i.setVisibility(8);
            }
        }
        if ((((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_INVITE_LIST_PREVIEW_STREAM_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && aVar.getK()) || i.c()) {
            if (this.f5167c.isLiveTypeAudio()) {
                l.a(this.k, ZeusTransformUtils.mapRes(R.drawable.ttlive_userviewholder_audio_icon, "drawable", "ttlive_userviewholder_audio_icon"), this.k.getWidth(), this.k.getHeight());
            } else {
                l.a(this.k, ZeusTransformUtils.mapRes(R.drawable.ttlive_userviewholder_video_play_icon, "drawable", "ttlive_userviewholder_video_play_icon"), this.k.getWidth(), this.k.getHeight());
            }
            this.k.setVisibility(0);
        }
        a(user);
    }

    private void a(Room room) {
        this.q.setVisibility(0);
        this.p.setVisibility(0);
        TextView textView = this.p;
        textView.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_user_list_audience_num, "string", "ttlive_interact_pk_user_list_audience_num"), com.bytedance.android.live.uikit.c.a.a(room.getUserCount())));
    }

    private void a(User user) {
        this.m.setVisibility(0);
        if (user.getGender() == 1) {
            this.m.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
        } else if (user.getGender() == 2) {
            this.m.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
        } else {
            this.m.setVisibility(8);
        }
    }

    private void a(Room room, long j, u uVar, k kVar) {
        this.r.setClickable(true);
        this.s.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
        this.r.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        this.r.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite_btn, "string", "ttlive_live_pk_invite_btn"));
        if (kVar != null && kVar.b) {
            this.t.setAlpha(0.5f);
        } else {
            this.t.setAlpha(1.0f);
        }
    }

    private void a(u uVar) {
        if (b(uVar)) {
            this.E.setVisibility(0);
            this.v.setVisibility(8);
        } else {
            this.E.setVisibility(8);
            this.v.setVisibility(0);
        }
        if (uVar != null && uVar.a != null && !uVar.a.isEmpty()) {
            this.o.setVisibility(0);
            this.o.setText(uVar.a);
        } else {
            this.o.setVisibility(8);
            this.v.setVisibility(8);
        }
    }

    private void a(u uVar, Room room, int i, int i2) {
        String str;
        com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
        if (uVar != null) {
            this.G.put("connection_type", "manual_pk");
            if (room.getOwner() != null) {
                iVar.d(room.getOwner().getId());
            }
            this.G.put("invitee_list", i == 1 ? "mutual_follow" : "recommend");
            if (uVar.b == u.a.d.ordinal()) {
                str = "distance";
            } else {
                str = uVar.b == u.a.e.ordinal() ? "city" : "money";
            }
            this.G.put("inviter_level", String.valueOf(i2));
            HashMap hashMap = new HashMap();
            hashMap.put(str, uVar.a);
            this.G.put("anchor_info", new Gson().toJson(hashMap));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_connection_invite_show", this.G, new Object[]{iVar, Room.class});
        }
    }

    private void a(List<BattleRivalTag> list) {
        List<? extends BattleRivalTag> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ATTRACTION_LABEL_UNIFIED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.x.a(list2, true, this.f5167c, 9, "banner");
        }
    }

    private void b(List<BattleRivalTag> list) {
        List<? extends BattleRivalTag> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (i.c()) {
            this.y.setVisibility(8);
            this.A.setVisibility(0);
            this.A.a(list2, true, this.f5167c, 11, "banner");
        }
    }

    private void a(String str) {
        HashMap hashMap = new HashMap();
        Room room = this.f5167c;
        if (room != null) {
            hashMap.put("show_user_id", String.valueOf(room.getOwnerUserId()));
        }
        hashMap.put("content", str);
        hashMap.put("show_from", "banner");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_recommend_show", hashMap, new Object[]{Room.class});
    }

    private void a(Room room, String str, k kVar, u uVar) {
        if (((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom() != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("right_user_id", String.valueOf(room.getOwnerUserId()));
            hashMap.put("right_room_id", room.getIdStr());
            hashMap.put("connection_type", "manual_pk");
            hashMap.put("request_id", str);
            hashMap.put("list_type", UserListInviteType.f4399a.b(this.f5165a));
            if (kVar != null) {
                hashMap.put("right_user_status", String.valueOf(kVar.c));
            } else {
                hashMap.put("right_user_status", "2");
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_connectioninvite_anchoricon_show", hashMap, new Object[]{Room.class});
        }
    }

    private boolean b(Room room) {
        return room.linkMap != null && room.linkMap.containsKey(String.valueOf(8));
    }

    private boolean c(Room room) {
        return room.linkMap != null && room.linkMap.containsKey(String.valueOf(7));
    }

    private void a(Room room, String str, u uVar, int i, j jVar, k kVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("list_type", UserListInviteType.f4399a.b(this.f5165a));
        if (kVar != null) {
            hashMap.put("right_user_status", String.valueOf(kVar.c));
        } else {
            hashMap.put("right_user_status", "2");
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_invitee_banner_click", hashMap, new Object[]{Room.class});
        if (kVar != null && kVar.b) {
            if (kVar.a != null && !kVar.a.isEmpty()) {
                au.a(kVar.a, 0);
                return;
            } else {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_dialog_click_button_description_backup, "string", "ttlive_interact_pk_dialog_click_button_description_backup")), 0);
                return;
            }
        }
        if (((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().a()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_anchor_reject, "string", "ttlive_interact_audience_anchor_reject"));
            return;
        }
        if (room.getLinkMicInfo() != null || b(room) || c(room)) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", "PKUserViewHolderBtnClickReturnInLink");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_rivals_in_link_can_not_invite, "string", "ttlive_interact_pk_rivals_in_link_can_not_invite"), 0);
            return;
        }
        if (uVar == null || uVar.g == null || !uVar.g.a) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", "PKUserViewHolderBtnClickReturnSettingOff");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_rivals_unaccept_invite, "string", "ttlive_interact_pk_rivals_unaccept_invite"), 0);
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.F;
        if (aVar != null && com.bytedance.android.live.liveinteract.api.l.b(((Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 4)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_interact_pk_reject, "string", "ttlive_interact_interact_pk_reject"));
            return;
        }
        com.bytedance.android.live.linkpk.c.h().d(str);
        if (com.bytedance.android.live.linkpk.c.h().e == room.getOwnerUserId()) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", "PKUserViewHolderBtnClickCancel");
        } else {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", "PKUserViewHolderBtnClickInvite");
            this.u.a(room, this.f5165a, uVar, i, jVar, this.K);
        }
    }

    private boolean b(u uVar) {
        return uVar != null && (uVar.b == u.a.d.ordinal() || uVar.b == u.a.e.ordinal()) && uVar.a != null && uVar.a.length() > 0;
    }

    /* compiled from: PKListUserViewHolder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        NON_SELECT,
        DEFAULT_SELECT,
        USER_SELECT;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public void a(a aVar) {
        if (i.c()) {
            int i = AnonymousClass3.f5170a[aVar.ordinal()];
            if (i == 1) {
                this.g.setVisibility(0);
                d();
                this.z.setVisibility(8);
                this.K = a.NON_SELECT;
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                c();
                this.K = a.USER_SELECT;
                return;
            }
            this.g.setVisibility(0);
            d();
            this.z.setVisibility(0);
            this.K = a.DEFAULT_SELECT;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PKListUserViewHolder.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.d$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5170a;

        static {
            int[] iArr = new int[a.values().length];
            f5170a = iArr;
            try {
                iArr[a.NON_SELECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5170a[a.DEFAULT_SELECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5170a[a.USER_SELECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void c() {
        this.f.setVisibility(0);
        final ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        ValueAnimator ofInt = ValueAnimator.ofInt(0, an.a(76.0f));
        ofInt.setDuration(150L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$d$hgcsrdhNubq4ImothH46tqSHkGU
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.this.b(layoutParams, valueAnimator);
            }
        });
        ofInt.start();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(150L);
        this.f.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.d.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                d.this.z.setVisibility(0);
                if (d.this.J != null) {
                    d.this.A.a();
                    d dVar = d.this;
                    d.a(dVar, dVar.J.d);
                    d.this.x.a();
                    d dVar2 = d.this;
                    d.b(dVar2, dVar2.J.e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        int parseInt = Integer.parseInt(valueAnimator.getAnimatedValue().toString());
        layoutParams.width = parseInt;
        layoutParams.height = parseInt;
        this.f.setLayoutParams(layoutParams);
    }

    public void d() {
        if (this.K != a.USER_SELECT) {
            return;
        }
        final ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        ValueAnimator ofInt = ValueAnimator.ofInt(an.a(76.0f), 0);
        ofInt.setDuration(150L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$d$aJHHJ6cZGdCG2n9uy66GxdW142s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.this.a(layoutParams, valueAnimator);
            }
        });
        ofInt.start();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(150L);
        this.f.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.d.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                d.this.f.setVisibility(8);
                if (d.this.J != null) {
                    d.this.A.a();
                    d dVar = d.this;
                    d.a(dVar, dVar.J.d);
                    d.this.x.a();
                    d dVar2 = d.this;
                    d.b(dVar2, dVar2.J.e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        int parseInt = Integer.parseInt(valueAnimator.getAnimatedValue().toString());
        layoutParams.width = parseInt;
        layoutParams.height = parseInt;
        this.f.setLayoutParams(layoutParams);
    }

    public void a(boolean z) {
        a(a.USER_SELECT);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        if (d(this.f5167c) || c(this.f5167c)) {
            layoutParams.topMargin = an.a(11.0f);
        } else {
            layoutParams.topMargin = 0;
        }
        this.e.setVisibility(0);
        this.e.a(this.f5167c, layoutParams, new PkPreviewWindow.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$d$0hgPvf-TjgRfCUOenfTgyZ1lnR8
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkPreviewWindow.a
            public final void onShow() {
                d.this.g();
            }
        });
        this.H = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.g.setVisibility(8);
        this.f.setVisibility(8);
        HashMap hashMap = new HashMap();
        hashMap.put("play_from", this.H ? "click" : "auto");
        hashMap.put("play_type", this.f5165a == 1 ? "mutual" : "recommend");
        hashMap.put("request_id", this.I);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_user_video_play", hashMap, new Object[]{Room.class, s.class});
    }

    private boolean d(Room room) {
        return room.linkMap != null && room.linkMap.containsKey(String.valueOf(1));
    }

    public void e() {
        b();
        this.e.setVisibility(8);
        this.e.a();
        this.g.setVisibility(0);
        this.f.setVisibility(0);
    }

    public void f() {
        this.x.b();
        this.A.b();
    }
}

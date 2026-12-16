package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.UserListInviteType;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g.a.j;
import com.bytedance.android.livesdk.chatroom.g.a.u;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;

/* compiled from: PKRivalsRankViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h extends RecyclerView.ViewHolder implements Observer<d> {

    /* renamed from: a, reason: collision with root package name */
    private final VHeadView f5186a;

    /* renamed from: b, reason: collision with root package name */
    private final VHeadView f5187b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f5188c;
    private final TextView d;
    private final TextView e;
    private final Button f;
    private final TextView g;
    private final View h;
    private final View i;
    private final View j;
    private final f.b k;
    private a l;
    private int m;
    private PkTagsContainerView n;
    private j o;
    private boolean p;

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(View view, f.b bVar, a aVar) {
        super(view);
        f.b bVar2 = (f.b) ZeusTransformUtils.wrapperContextForParams(bVar, f.b.class, "com.byted.broadcast.lite");
        this.p = false;
        this.f5186a = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.f5187b = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gender_view, "id", "gender_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.f5188c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fire_number, "id", "tv_fire_number")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_audience_number, "id", "ttlive_audience_number")), TextView.class, "com.byted.broadcast.lite");
        this.f = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_invite, "id", "bt_invite")), Button.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_unaccept_invite, "id", "tv_unaccept_invite")), TextView.class, "com.byted.broadcast.lite");
        this.h = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_location_icon, "id", "ttlive_location_icon"));
        this.i = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_audience, "id", "iv_audience"));
        this.j = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_fire_wave, "id", "iv_fire_wave"));
        this.n = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
        this.k = bVar2;
        this.l = aVar;
    }

    public void a(int i, final j jVar) {
        final Room a2;
        User owner;
        if (jVar == null || (owner = (a2 = jVar.a()).getOwner()) == null) {
            return;
        }
        a(jVar.c);
        this.m = i;
        l.b(this.f5186a, owner.getAvatarThumb(), this.f5186a.getWidth(), this.f5186a.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        if (owner.getGender() == 1) {
            this.f5187b.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            this.f5187b.setVisibility(0);
        } else if (owner.getGender() == 2) {
            this.f5187b.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
            this.f5187b.setVisibility(0);
        } else {
            this.f5187b.setVisibility(8);
        }
        this.f5188c.setText(owner.getNickName());
        this.e.setVisibility(0);
        this.i.setVisibility(0);
        TextView textView = this.e;
        textView.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_user_list_audience_num, "string", "ttlive_interact_pk_user_list_audience_num"), com.bytedance.android.live.uikit.c.a.a(a2.getUserCount())));
        final u b2 = jVar.b();
        if (a(b2)) {
            this.h.setVisibility(0);
            this.j.setVisibility(8);
        } else {
            this.h.setVisibility(8);
            this.j.setVisibility(0);
        }
        if (b2 != null && b2.a != null && !b2.a.isEmpty()) {
            this.d.setText(b2.a);
        } else {
            this.d.setVisibility(8);
            this.j.setVisibility(8);
        }
        new HashMap();
        this.f.setClickable(true);
        this.f.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_invite_btn_user, "drawable", "ttlive_bg_pk_invite_btn_user"));
        this.f.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_text_invite_btn, "color", "ttlive_text_invite_btn")));
        this.f.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite_btn, "string", "ttlive_live_pk_invite_btn"));
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        if (!a(a2, b2)) {
            this.f.setAlpha(0.5f);
        } else {
            this.f.setAlpha(1.0f);
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$h$B7U3fEJshmZKqhipOofTk5XFuY0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.this.a(a2, jVar, b2, view);
            }
        };
        this.f.setOnClickListener(onClickListener);
        this.g.setOnClickListener(onClickListener);
        this.o = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, j jVar, u uVar, View view) {
        a(room, jVar, uVar);
    }

    public void a(boolean z) {
        if (z == this.p) {
            return;
        }
        this.p = z;
        if (z) {
            b();
        }
    }

    private void b() {
        j jVar = this.o;
        if (jVar == null || jVar.a() == null) {
            return;
        }
        a(this.o.a());
    }

    private boolean a(Room room, u uVar) {
        return (uVar == null || uVar.g == null || !uVar.g.a || room.getLinkMicInfo() != null || f(room) || c(room) || e(room) || d(room)) ? false : true;
    }

    private void a(List<BattleRivalTag> list) {
        List<? extends BattleRivalTag> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ATTRACTION_LABEL_UNIFIED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || list2 == null) {
            return;
        }
        this.n.setOldTag(true);
        this.n.a(list2, false, null, 9, "");
    }

    private void a(Room room) {
        if (((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom() != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("right_user_id", String.valueOf(room.getOwnerUserId()));
            hashMap.put("right_room_id", room.getIdStr());
            hashMap.put("connection_type", "manual_pk");
            hashMap.put("list_type", UserListInviteType.f4399a.b(this.m));
            if (room.getLinkMicInfo() != null || f(room) || c(room) || e(room)) {
                hashMap.put("right_user_status", "1");
            } else {
                hashMap.put("right_user_status", "2");
            }
            hashMap.put("request_id", c.h().i());
            com.bytedance.android.livesdk.u.h.a().a("livesdk_connectioninvite_anchoricon_show", hashMap, new Object[]{Room.class});
        }
    }

    private void a(Room room, j jVar, u uVar) {
        b(room);
        if (((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().a()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_anchor_reject, "string", "ttlive_interact_audience_anchor_reject"));
            return;
        }
        if (room.getLinkMicInfo() != null || f(room) || c(room) || e(room) || d(room)) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_rivals_in_link_can_not_invite, "string", "ttlive_interact_pk_rivals_in_link_can_not_invite"), 0);
            return;
        }
        if (uVar == null || uVar.g == null || !uVar.g.a) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_rivals_unaccept_invite, "string", "ttlive_interact_pk_rivals_unaccept_invite"), 0);
            return;
        }
        if (c.h().e == room.getOwnerUserId()) {
            this.k.a(jVar);
            b.a();
            this.f.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            this.f.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite_btn, "string", "ttlive_live_pk_invite_btn"));
            this.f.setTextColor(Color.parseColor("#ffffff"));
            return;
        }
        this.k.a(this.m, jVar);
        this.l.a("data_pk_match_state", this);
    }

    private void b(Room room) {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("anchor_id", String.valueOf(currentRoom.getOwnerUserId()));
            hashMap.put("room_id", String.valueOf(currentRoom.getRoomId()));
            hashMap.put("to_anchor_id", String.valueOf(room.getOwnerUserId()));
            hashMap.put("rank_type", UserListInviteType.f4399a.c(this.m));
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pksearch_anchor_click", hashMap, new Object[]{Room.class});
        }
    }

    public void a(d dVar) {
        if (dVar == null || dVar.b() == null || !"data_pk_match_state".equals(dVar.a())) {
            return;
        }
        if (dVar.b().equals(1)) {
            this.f.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_gray_btn_user, "drawable", "ttlive_bg_live_gray_btn_user"));
            this.f.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_invited, "string", "ttlive_interact_pk_invited")));
            this.f.setTextColor(Color.parseColor("#b0b0b0"));
        } else {
            this.f.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            this.f.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite_btn, "string", "ttlive_live_pk_invite_btn"));
            this.f.setTextColor(Color.parseColor("#ffffff"));
        }
    }

    private boolean c(Room room) {
        return room.linkMap != null && room.linkMap.containsKey(String.valueOf(8));
    }

    private boolean d(Room room) {
        return room.linkMap != null && room.linkMap.containsKey(String.valueOf(5));
    }

    private boolean e(Room room) {
        return room.linkMap != null && room.linkMap.containsKey(String.valueOf(7));
    }

    private boolean f(Room room) {
        return room.linkMap != null && room.linkMap.containsKey(String.valueOf(1));
    }

    private boolean a(u uVar) {
        return uVar != null && (uVar.b == u.a.d.ordinal() || uVar.b == u.a.e.ordinal()) && uVar.a != null && uVar.a.length() > 0;
    }

    public void a() {
        this.n.b();
        this.o = null;
        this.p = false;
    }
}

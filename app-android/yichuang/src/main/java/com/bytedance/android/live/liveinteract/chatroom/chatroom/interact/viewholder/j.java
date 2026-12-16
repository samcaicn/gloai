package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.PkTagsContainerView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b;
import com.bytedance.android.livesdk.chatroom.model.interact.n;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.facebook.drawee.backends.pipeline.c;
import com.facebook.drawee.backends.pipeline.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: PKRivalsSearchViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j extends RecyclerView.ViewHolder implements Observer<d> {

    /* renamed from: a, reason: collision with root package name */
    private final VHeadView f5190a;

    /* renamed from: b, reason: collision with root package name */
    private final VHeadView f5191b;

    /* renamed from: c, reason: collision with root package name */
    private final ImageView f5192c;
    private final HSImageView d;
    private final TextView e;
    private final TextView f;
    private final TextView g;
    private final Button h;
    private final TextView i;
    private final f.a j;
    private int k;
    private a l;
    private PkTagsContainerView m;

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View view, f.a aVar, a aVar2) {
        super(view);
        f.a aVar3 = (f.a) ZeusTransformUtils.wrapperContextForParams(aVar, f.a.class, "com.byted.broadcast.lite");
        this.f5190a = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.f5191b = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.verify_view, "id", "verify_view")), VHeadView.class, "com.byted.broadcast.lite");
        this.f5192c = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.living_view, "id", "living_view")), ImageView.class, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.living_lottie, "id", "living_lottie")), HSImageView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_short_id, "id", "tv_short_id")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fans_num, "id", "tv_fans_num")), TextView.class, "com.byted.broadcast.lite");
        this.h = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_invite, "id", "bt_invite")), Button.class, "com.byted.broadcast.lite");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_unaccept_invite, "id", "tv_unaccept_invite")), TextView.class, "com.byted.broadcast.lite");
        this.m = (PkTagsContainerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tags_container, "id", "tags_container")), PkTagsContainerView.class, "com.byted.broadcast.lite");
        this.j = aVar3;
        this.l = aVar2;
    }

    public void a(final int i, final n nVar) {
        if (nVar == null) {
            return;
        }
        this.k = i;
        l.b(this.f5190a, nVar.c(), this.f5190a.getWidth(), this.f5190a.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        this.e.setText(nVar.d());
        this.f.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_rivals_search_result_douyin_id, "string", "ttlive_pk_rivals_search_result_douyin_id"), nVar.h()));
        this.f.setVisibility(0);
        this.g.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_rivals_search_result_fans_number, "string", "ttlive_pk_rivals_search_result_fans_number"), com.bytedance.android.live.uikit.c.a.a(nVar.e(), "w")));
        if (nVar.b() != 0) {
            this.f5192c.setVisibility(0);
            this.d.setVisibility(0);
            this.d.setController(((e) ZeusTransformUtils.preCheckCast(c.a().a("asset://com.ss.android.ies.live.sdk/ttlive_item_rank_top_on_going_hd.webp").c(true), e.class, "com.byted.broadcast.lite")).j());
            this.f5191b.setVisibility(8);
        } else if (!StringUtils.isEmpty(nVar.g())) {
            this.f5192c.setVisibility(8);
            this.d.setVisibility(8);
            this.f5191b.setVisibility(0);
        } else {
            this.f5192c.setVisibility(8);
            this.d.setVisibility(8);
            this.f5191b.setVisibility(8);
        }
        this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
        this.h.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_invite_btn, "string", "ttlive_live_pk_invite_btn"));
        this.h.setTextColor(Color.parseColor("#ffffff"));
        if (nVar.b() == 0) {
            this.h.setVisibility(4);
            this.i.setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_search_not_live, "string", "ttlive_interact_pk_search_not_live"));
            this.i.setVisibility(0);
        } else if (nVar.f() == 2 || nVar.f() == 1) {
            this.h.setVisibility(0);
            this.h.setAlpha(0.5f);
            this.i.setVisibility(8);
        } else {
            this.h.setVisibility(0);
            this.h.setAlpha(1.0f);
            this.i.setVisibility(8);
        }
        a(nVar.a);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.-$$Lambda$j$DFngBQthJN2eHnILfBGx9yj44FM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.this.a(nVar, i, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(n nVar, int i, View view) {
        if (com.bytedance.android.live.linkpk.c.h().e == nVar.a()) {
            this.j.a(nVar);
            b.a();
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            this.h.setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_search_invite_pk, "string", "ttlive_interact_pk_search_invite_pk"));
            this.h.setTextColor(Color.parseColor("#ffffff"));
            return;
        }
        if (nVar.f() == 1) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_rivals_in_link_can_not_invite, "string", "ttlive_interact_pk_rivals_in_link_can_not_invite"), 0);
            return;
        }
        if (nVar.f() == 2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_rivals_unaccept_invite, "string", "ttlive_interact_pk_rivals_unaccept_invite"), 0);
            return;
        }
        this.j.a(i, nVar);
        com.bytedance.android.live.linkpk.c.h().am = nVar.i();
        if (com.bytedance.android.live.linkpk.c.h().ao != null) {
            com.bytedance.android.live.linkpk.c.h().ao.a(nVar.c());
            com.bytedance.android.live.linkpk.c.h().ao.b(nVar.d());
        }
        this.l.a("data_pk_match_state", this);
    }

    private void a(List<BattleRivalTag> list) {
        List<? extends BattleRivalTag> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_ATTRACTION_LABEL_UNIFIED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || list2 == null) {
            return;
        }
        this.m.setOldTag(true);
        this.m.a(list2, false, null, 9, "");
    }

    public void a(d dVar) {
        if (dVar == null || dVar.b() == null || !"data_pk_match_state".equals(dVar.a())) {
            return;
        }
        if (dVar.b().equals(1)) {
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_gray_btn_user, "drawable", "ttlive_bg_live_gray_btn_user"));
            this.h.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_invited, "string", "ttlive_interact_pk_invited")));
            this.h.setTextColor(Color.parseColor("#b0b0b0"));
        } else {
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            this.h.setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_search_invite_pk, "string", "ttlive_interact_pk_search_invite_pk"));
            this.h.setTextColor(Color.parseColor("#ffffff"));
        }
    }

    public void a() {
        this.m.b();
    }
}

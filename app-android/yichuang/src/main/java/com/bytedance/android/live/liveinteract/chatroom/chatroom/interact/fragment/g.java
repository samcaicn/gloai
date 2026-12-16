package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.g;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.depend.IPropertyCache;
import com.bytedance.android.livesdk.chatroom.g.a.a;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bg;
import com.bytedance.android.livesdk.f;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.utils.w;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* compiled from: InteractPKSettingFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g extends g.b implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    private TextView f4936a;

    /* renamed from: b, reason: collision with root package name */
    private Switch f4937b;

    /* renamed from: c, reason: collision with root package name */
    private Switch f4938c;
    private ViewGroup d;
    private int e = 2;
    private boolean f = false;
    private Switch g;
    private Switch h;
    private Switch i;
    private Switch j;
    private ViewGroup k;
    private boolean l;
    private IPropertyCache m;
    private View n;
    private View o;
    private TextView p;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 450.0f;
    }

    public static g a(m.b bVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        g gVar = new g();
        gVar.setPresenter(new h(gVar));
        gVar.mDialog = bVar2;
        return gVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_setting, "layout", "ttlive_fragment_interact_pk_setting"), viewGroup, false, "com.byted.broadcast.lite");
        this.f4936a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), TextView.class, "com.byted.broadcast.lite");
        this.d = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_allow_send_gift_to_pk_anchors, "id", "fl_allow_send_gift_to_pk_anchors")), ViewGroup.class, "com.byted.broadcast.lite");
        this.f4937b = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_invitations, "id", "switch_apply_invitations")), Switch.class, "com.byted.broadcast.lite");
        this.f4938c = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_allow_send_gift_to_pk_anchors, "id", "switch_allow_send_gift_to_pk_anchors")), Switch.class, "com.byted.broadcast.lite");
        this.k = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ll_pk_setting_container, "id", "ll_pk_setting_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.g = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_followed, "id", "switch_accept_pk_invitations_followed")), Switch.class, "com.byted.broadcast.lite");
        this.h = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_popularity_rank, "id", "switch_accept_pk_invitations_popularity_rank")), Switch.class, "com.byted.broadcast.lite");
        this.i = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_hourrank, "id", "switch_accept_pk_invitations_hourrank")), Switch.class, "com.byted.broadcast.lite");
        this.n = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_pk_accept_popularity_rank, "id", "fl_pk_accept_popularity_rank"));
        this.o = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_pk_accept_hourrank, "id", "fl_pk_accept_hourrank"));
        this.p = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.pk_setting_rule_text, "id", "pk_setting_rule_text")), TextView.class, "com.byted.broadcast.lite");
        this.j = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_recommend_search, "id", "switch_accept_pk_invitations_recommend_search")), Switch.class, "com.byted.broadcast.lite");
        if (((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).a && ((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).b) {
            this.l = true;
        }
        if (((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).a && ((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).b) {
            this.f = true;
        }
        a();
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).getAnchorBattleSetting(currentRoom.getId(), currentRoom.getOwner().getSecUid(), currentRoom.getOwner().getId(), 0).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$L_WNF6z68mTZPadExbFeIJXagJ4
                public final void accept(Object obj) {
                    g.this.a((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$iHc2TOKZkXQ7mP8c14tT7OzG4vg
                public final void accept(Object obj) {
                    g.a((Throwable) obj);
                }
            });
        }
        this.m = ((IHostConfig) ZeusTransformUtils.preCheckCast(e.a(IHostConfig.class), IHostConfig.class, "com.byted.broadcast.lite")).pref();
        this.f4936a.setOnClickListener(this);
        this.f4936a.setText(w.a(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_time, "string", "ttlive_interact_time")), new Object[]{Integer.valueOf(((g.a) ZeusTransformUtils.preCheckCast(this.mPresenter, g.a.class, "com.byted.broadcast.lite")).a())}));
        ((g.a) ZeusTransformUtils.preCheckCast(this.mPresenter, g.a.class, "com.byted.broadcast.lite")).a((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite"));
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_INROOM_PK_DISABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() > 0) {
            UIUtils.setViewVisibility(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.container_inroompk_anim, "id", "container_inroompk_anim")), 8);
        }
        this.p.setOnClickListener(this);
        b();
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) throws Exception {
        if (dVar != null && dVar.data != null) {
            com.bytedance.android.livesdk.chatroom.g.a.b bVar = ((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).a;
            com.bytedance.android.livesdk.ao.b.eM.setValue(Boolean.valueOf(bVar.a));
            com.bytedance.android.livesdk.ao.b.eN.setValue(Long.valueOf(bVar.b));
            com.bytedance.android.livesdk.ao.b.eB.setValue(Boolean.valueOf(bVar.f));
            com.bytedance.android.livesdk.ao.b.gu.setValue(Boolean.valueOf(bVar.d));
            com.bytedance.android.livesdk.ao.b.gv.setValue(Boolean.valueOf(bVar.g));
            com.bytedance.android.livesdk.ao.b.gw.setValue(Boolean.valueOf(bVar.e));
            com.bytedance.android.livesdk.ao.b.gx.setValue(Boolean.valueOf(bVar.c));
        }
        a();
    }

    private void a() {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.f4937b.setChecked(false);
            this.k.setVisibility(8);
        } else {
            this.f4937b.setChecked(true);
        }
        this.g.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gu.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.h.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gv.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.i.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gw.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.j.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gx.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.f4938c.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        if (!this.l) {
            this.d.setVisibility(8);
        }
        this.f4937b.setOnCheckedChangeListener(this);
        this.g.setOnCheckedChangeListener(this);
        this.h.setOnCheckedChangeListener(this);
        this.i.setOnCheckedChangeListener(this);
        this.j.setOnCheckedChangeListener(this);
        this.f4938c.setOnCheckedChangeListener(this);
    }

    private void b() {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_RULE_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            UIUtils.setViewVisibility(this.p, 8);
            return;
        }
        UIUtils.setViewVisibility(this.p, 0);
        HashMap hashMap = new HashMap();
        hashMap.put("action_from", "setting");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_pk_rule_show", hashMap, new Object[]{Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_settings_title_new, "string", "ttlive_live_interact_pk_settings_title_new"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")) {
            h.a(this, ((g.a) ZeusTransformUtils.preCheckCast(this.mPresenter, g.a.class, "com.byted.broadcast.lite")).b()).show(((FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "InteractPKTimeDialogFragment");
        }
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.pk_setting_rule_text, "id", "pk_setting_rule_text")) {
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_RULE_URL.getValue(), String.class, "com.byted.broadcast.lite"));
            HashMap hashMap = new HashMap();
            hashMap.put("action_from", "setting");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pk_rule_click", hashMap, new Object[]{Room.class});
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_apply_invitations, "id", "switch_apply_invitations")) {
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap = new HashMap();
            hashMap.put("is_turn_on", Boolean.valueOf(z));
            if (currentRoom != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom.getId(), currentRoom.getOwner() != null ? currentRoom.getOwner().getSecUid() : "", 0, hashMap).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$nYTA5gd022odfBrJyqj8ByF7PIM
                    public final void accept(Object obj) {
                        g.e(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
            }
            this.k.setVisibility(z ? 0 : 8);
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_followed, "id", "switch_accept_pk_invitations_followed")) {
            Room currentRoom2 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("accept_friend_invite", Boolean.valueOf(z));
            if (currentRoom2 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom2.getId(), currentRoom2.getOwner() != null ? currentRoom2.getOwner().getSecUid() : "", 4, hashMap2).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$L0OiH-CkPWTGVZ-DGB2e-QFckAs
                    public final void accept(Object obj) {
                        g.d(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_popularity_rank, "id", "switch_accept_pk_invitations_popularity_rank")) {
            Room currentRoom3 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap3 = new HashMap();
            hashMap3.put("accept_popularity_rank_invite", Boolean.valueOf(z));
            if (currentRoom3 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom3.getId(), currentRoom3.getOwner() != null ? currentRoom3.getOwner().getSecUid() : "", 9, hashMap3).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$Zn4qMd965gX9ryPNkO9xr7fGJck
                    public final void accept(Object obj) {
                        g.c(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_hourrank, "id", "switch_accept_pk_invitations_hourrank")) {
            Room currentRoom4 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap4 = new HashMap();
            hashMap4.put("accept_hourly_rank_invite", Boolean.valueOf(z));
            if (currentRoom4 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom4.getId(), currentRoom4.getOwner() != null ? currentRoom4.getOwner().getSecUid() : "", 5, hashMap4).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$JNlJajlp8btlrmUYzWTm99gZnN4
                    public final void accept(Object obj) {
                        g.b(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_recommend_search, "id", "switch_accept_pk_invitations_recommend_search")) {
            Room currentRoom5 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap5 = new HashMap();
            hashMap5.put("accept_not_follower_invite", Boolean.valueOf(z));
            if (currentRoom5 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom5.getId(), currentRoom5.getOwner() != null ? currentRoom5.getOwner().getSecUid() : "", 1, hashMap5).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$7fhgh9Kx_m_7doJ9ZXprakM51HQ
                    public final void accept(Object obj) {
                        g.a(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_inroompk_anim, "id", "switch_inroompk_anim")) {
            com.bytedance.android.livesdk.ao.b.I.setValue(Boolean.valueOf(z));
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_allow_send_gift_to_pk_anchors, "id", "switch_allow_send_gift_to_pk_anchors")) {
            final Room currentRoom6 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap6 = new HashMap();
            hashMap6.put("allow_gift_to_other_anchors", Boolean.valueOf(z));
            if (currentRoom6 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom6.getId(), currentRoom6.getOwner() != null ? currentRoom6.getOwner().getSecUid() : "", 2, hashMap6).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$XrsIQ0-GmYTcAozGosLfi7bjK3Q
                    public final void accept(Object obj) {
                        g.this.a(z, currentRoom6, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eM.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gu.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gv.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gw.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gx.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Room room, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eB.setValue(Boolean.valueOf(z));
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", String.valueOf(room.getOwnerUserId()));
        hashMap.put("room_id", String.valueOf(room.getId()));
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            int rotation = ((WindowManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite")).getDefaultDisplay().getRotation();
            hashMap.put("room_orientation", String.valueOf(rotation == 0 || rotation == 2));
        }
        hashMap.put("gift_guest_switch_type", !z ? "off" : "on");
        hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(4));
        com.bytedance.android.livesdk.u.h.a().a("gift_guest_switch", hashMap, new Object[]{s.class, Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.g.b
    public void a(int i) {
        if (this.mStatusViewValid) {
            this.f4936a.setText(w.a(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_time, "string", "ttlive_interact_time")), new Object[]{Integer.valueOf(i)}));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.g.b
    public void a(int i, int i2) {
        ((g.a) ZeusTransformUtils.preCheckCast(this.mPresenter, g.a.class, "com.byted.broadcast.lite")).a(i, i2);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        Room currentRoom;
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENABLE_PK_ANCHOR_PANEL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom()) != null && !currentRoom.isLiveTypeAudio()) {
            return null;
        }
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        autoRTLImageView.setLayoutParams(new RelativeLayout.LayoutParams(an.a(32.0f), an.a(32.0f)));
        autoRTLImageView.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_back, "drawable", "ttlive_ic_pk_back")));
        autoRTLImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$g$gXviQDDAoSO39VFnzz7K75cz0Mw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.a(view);
            }
        });
        f.a(autoRTLImageView, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")), true);
        return autoRTLImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        com.bytedance.android.livesdk.ao.b.bp.setValue(((g.a) ZeusTransformUtils.preCheckCast(this.mPresenter, g.a.class, "com.byted.broadcast.lite")).c());
        this.mDialog.a();
    }
}

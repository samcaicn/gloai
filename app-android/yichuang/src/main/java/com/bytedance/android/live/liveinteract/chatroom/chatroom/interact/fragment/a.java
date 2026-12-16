package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.chatroom.g.a.f;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bg;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.w;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* compiled from: AnchorInteractSettingFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends a.b implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    private TextView f4911a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f4912b;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f4913c;
    private ViewGroup d;
    private ViewGroup e;
    private Switch f;
    private Switch g;
    private Switch h;
    private Switch i;
    private Switch j;
    private Switch k;
    private boolean l;
    private ViewGroup m;
    private ViewGroup n;
    private ViewGroup o;
    private ViewGroup p;
    private Switch q;
    private Switch r;
    private Switch s;
    private Switch t;
    private boolean u;
    private TextView v;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 432.0f;
    }

    public static a a(m.b bVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        a aVar = new a();
        aVar.setPresenter(new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.a(aVar));
        aVar.mDialog = bVar2;
        return aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_anchor_interact_setting, "layout", "ttlive_fragment_anchor_interact_setting"), viewGroup, false, "com.byted.broadcast.lite");
        this.f4911a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time")), TextView.class, "com.byted.broadcast.lite");
        this.f4912b = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_time_arrow, "id", "iv_time_arrow")), ImageView.class, "com.byted.broadcast.lite");
        this.f4913c = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_accept_pk_invitation, "id", "fl_accept_pk_invitation")), ViewGroup.class, "com.byted.broadcast.lite");
        this.e = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_allow_send_gift_to_pk_anchors, "id", "fl_allow_send_gift_to_pk_anchors")), ViewGroup.class, "com.byted.broadcast.lite");
        this.d = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ll_pk_setting_container, "id", "ll_pk_setting_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.g = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations, "id", "switch_accept_pk_invitations")), Switch.class, "com.byted.broadcast.lite");
        this.h = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_followed, "id", "switch_accept_pk_invitations_followed")), Switch.class, "com.byted.broadcast.lite");
        this.i = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_popularity_rank, "id", "switch_accept_pk_invitations_popularity_rank")), Switch.class, "com.byted.broadcast.lite");
        this.j = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_hourrank, "id", "switch_accept_pk_invitations_hourrank")), Switch.class, "com.byted.broadcast.lite");
        this.k = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_recommend_search, "id", "switch_accept_pk_invitations_recommend_search")), Switch.class, "com.byted.broadcast.lite");
        this.f = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_allow_send_gift_to_pk_anchors, "id", "switch_allow_send_gift_to_pk_anchors")), Switch.class, "com.byted.broadcast.lite");
        this.m = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_apply_link_invitations, "id", "fl_apply_link_invitations")), ViewGroup.class, "com.byted.broadcast.lite");
        this.n = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_apply_multi_link_invitations, "id", "fl_apply_multi_link_invitations")), ViewGroup.class, "com.byted.broadcast.lite");
        this.o = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_apply_unfollow_link_invitations, "id", "fl_apply_unfollow_link_invitations")), ViewGroup.class, "com.byted.broadcast.lite");
        this.p = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_allow_gift_to_link_anchors, "id", "fl_allow_gift_to_link_anchors")), ViewGroup.class, "com.byted.broadcast.lite");
        this.q = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_link_invitations, "id", "switch_apply_link_invitations")), Switch.class, "com.byted.broadcast.lite");
        this.r = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_multi_link_invitations, "id", "switch_apply_multi_link_invitations")), Switch.class, "com.byted.broadcast.lite");
        this.s = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_unfollow_link_invitations, "id", "switch_apply_unfollow_link_invitations")), Switch.class, "com.byted.broadcast.lite");
        this.t = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_allow_gift_to_link_anchors, "id", "switch_allow_gift_to_link_anchors")), Switch.class, "com.byted.broadcast.lite");
        this.v = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.pk_setting_rule_text, "id", "pk_setting_rule_text")), TextView.class, "com.byted.broadcast.lite");
        if (((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).a && ((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).b) {
            this.l = true;
        }
        if (((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).a && ((bg) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_OTHER_ANCHORS_SETTING.getValue(), bg.class, "com.byted.broadcast.lite")).c) {
            this.u = true;
        }
        a();
        b();
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).getAnchorBattleSetting(currentRoom.getId(), currentRoom.getOwner().getSecUid(), currentRoom.getOwner().getId(), 0).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$9u4e8jITUvwzie12A_2neGHsw-4
                public final void accept(Object obj) {
                    a.this.b((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$qD64_WeEVa9T9f83GrPgxdOKzeg
                public final void accept(Object obj) {
                    a.b((Throwable) obj);
                }
            });
            ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getAnchorLinkSetting(currentRoom.getId(), currentRoom.getOwner().getSecUid()).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$ZNKPoudQsKg4dnuim77kExMqsuo
                public final void accept(Object obj) {
                    a.this.a((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$x0vXLXi_mhvdoYkcR6YlYC7Ki4E
                public final void accept(Object obj) {
                    a.a((Throwable) obj);
                }
            });
        }
        this.g.setOnCheckedChangeListener(this);
        this.h.setOnCheckedChangeListener(this);
        this.i.setOnCheckedChangeListener(this);
        this.j.setOnCheckedChangeListener(this);
        this.k.setOnCheckedChangeListener(this);
        this.f.setOnCheckedChangeListener(this);
        this.q.setOnCheckedChangeListener(this);
        this.r.setOnCheckedChangeListener(this);
        this.s.setOnCheckedChangeListener(this);
        this.t.setOnCheckedChangeListener(this);
        this.f4911a.setOnClickListener(this);
        this.f4911a.setText(w.a(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_time, "string", "ttlive_interact_time")), new Object[]{Integer.valueOf(((a.AbstractC0118a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0118a.class, "com.byted.broadcast.lite")).a())}));
        this.f4912b.setOnClickListener(this);
        this.v.setOnClickListener(this);
        c();
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar) throws Exception {
        if (dVar != null && dVar.data != null) {
            com.bytedance.android.livesdk.chatroom.g.a.b bVar = ((com.bytedance.android.livesdk.chatroom.g.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g.a.a.class, "com.byted.broadcast.lite")).a;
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) throws Exception {
        if (dVar != null && dVar.data != null) {
            f fVar = ((com.bytedance.android.livesdk.chatroom.g.a.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g.a.e.class, "com.byted.broadcast.lite")).a;
            com.bytedance.android.livesdk.ao.b.eJ.setValue(Boolean.valueOf(fVar.a));
            com.bytedance.android.livesdk.ao.b.eK.setValue(Boolean.valueOf(fVar.b));
            com.bytedance.android.livesdk.ao.b.eL.setValue(Boolean.valueOf(fVar.c));
            com.bytedance.android.livesdk.ao.b.eC.setValue(Boolean.valueOf(fVar.d));
        }
        b();
    }

    private void a() {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.g.setChecked(false);
            this.d.setVisibility(8);
        } else if (this.l) {
            this.g.setChecked(true);
        } else {
            this.g.setChecked(true);
        }
        if (!this.l) {
            this.e.setVisibility(8);
        }
        this.h.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gu.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.i.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gv.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.j.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gw.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.k.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gx.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.f.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
    }

    private void b() {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eJ.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.q.setChecked(false);
            this.n.setVisibility(8);
            this.o.setVisibility(8);
            this.p.setVisibility(8);
            this.r.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            this.s.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            this.t.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return;
        }
        if (this.u) {
            this.q.setChecked(true);
            this.r.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            this.s.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            this.t.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return;
        }
        this.q.setChecked(true);
        this.p.setVisibility(8);
        this.r.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.s.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eL.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.t.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
    }

    private void c() {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_RULE_URL.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            UIUtils.setViewVisibility(this.v, 8);
            return;
        }
        UIUtils.setViewVisibility(this.v, 0);
        HashMap hashMap = new HashMap();
        hashMap.put("action_from", "setting");
        h.a().a("livesdk_pk_rule_show", hashMap, new Object[]{Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return getString(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_interact_setting, "string", "ttlive_anchor_interact_setting"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.a.b
    public void a(int i) {
        if (this.mStatusViewValid) {
            this.f4911a.setText(w.a(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_time, "string", "ttlive_interact_time")), new Object[]{Integer.valueOf(i)}));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.a.b
    public void a(int i, int i2) {
        ((a.AbstractC0118a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0118a.class, "com.byted.broadcast.lite")).a(i, i2);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        autoRTLImageView.setLayoutParams(new RelativeLayout.LayoutParams(an.a(32.0f), an.a(32.0f)));
        autoRTLImageView.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_back, "drawable", "ttlive_ic_pk_back")));
        autoRTLImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$Yk3cPQohUTbFHPy9gbIeV65h3Zo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
        com.bytedance.android.livesdk.f.a(autoRTLImageView, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")), true);
        return autoRTLImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.mDialog.a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.tv_time, "id", "tv_time") || view.getId() == ZeusTransformUtils.mapRes(R.id.iv_time_arrow, "id", "iv_time_arrow")) {
            h.a(this, ((a.AbstractC0118a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0118a.class, "com.byted.broadcast.lite")).b()).show(((FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "InteractPKTimeDialogFragment");
        }
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.pk_setting_rule_text, "id", "pk_setting_rule_text")) {
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_RULE_URL.getValue(), String.class, "com.byted.broadcast.lite"));
            HashMap hashMap = new HashMap();
            hashMap.put("action_from", "setting");
            h.a().a("livesdk_pk_rule_click", hashMap, new Object[]{Room.class});
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations, "id", "switch_accept_pk_invitations")) {
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap = new HashMap();
            hashMap.put("is_turn_on", Boolean.valueOf(z));
            if (currentRoom != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom.getId(), currentRoom.getOwner() != null ? currentRoom.getOwner().getSecUid() : "", 0, hashMap).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$ugJ_FS0cExA5PttTA2_4VI-itMc
                    public final void accept(Object obj) {
                        a.h(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
            }
            this.d.setVisibility(z ? 0 : 8);
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_accept_pk_invitations_followed, "id", "switch_accept_pk_invitations_followed")) {
            Room currentRoom2 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("accept_friend_invite", Boolean.valueOf(z));
            if (currentRoom2 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom2.getId(), currentRoom2.getOwner() != null ? currentRoom2.getOwner().getSecUid() : "", 4, hashMap2).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$z5o9UJMtV6rsf15xRtHUJWl8DHQ
                    public final void accept(Object obj) {
                        a.g(z, (d) obj);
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
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom3.getId(), currentRoom3.getOwner() != null ? currentRoom3.getOwner().getSecUid() : "", 9, hashMap3).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$7RwajvrDxs6dQeSJEd-ZKm4pE7k
                    public final void accept(Object obj) {
                        a.f(z, (d) obj);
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
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom4.getId(), currentRoom4.getOwner() != null ? currentRoom4.getOwner().getSecUid() : "", 5, hashMap4).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$bI_s2_l2UBMnMHmlwL1mxD3elAM
                    public final void accept(Object obj) {
                        a.e(z, (d) obj);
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
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom5.getId(), currentRoom5.getOwner() != null ? currentRoom5.getOwner().getSecUid() : "", 1, hashMap5).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$wvpo9yr5xsBPtruQfoxt8rv_b1c
                    public final void accept(Object obj) {
                        a.d(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_allow_send_gift_to_pk_anchors, "id", "switch_allow_send_gift_to_pk_anchors")) {
            final Room currentRoom6 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap6 = new HashMap();
            hashMap6.put("allow_gift_to_other_anchors", Boolean.valueOf(z));
            if (currentRoom6 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).updateAnchorBattleSetting(currentRoom6.getId(), currentRoom6.getOwner() != null ? currentRoom6.getOwner().getSecUid() : "", 2, hashMap6).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$ZcMJe1msF-ZVVb9sBsxXJjdH9yo
                    public final void accept(Object obj) {
                        a.this.b(z, currentRoom6, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_apply_link_invitations, "id", "switch_apply_link_invitations")) {
            Room currentRoom7 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap7 = new HashMap();
            hashMap7.put("is_turn_on", Boolean.valueOf(z));
            if (currentRoom7 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).updateAnchorLinkSetting(currentRoom7.getId(), currentRoom7.getOwner() != null ? currentRoom7.getOwner().getSecUid() : "", 0, hashMap7).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$eXDo9STbVbpjJigeEfiXDjl1HPY
                    public final void accept(Object obj) {
                        a.c(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
            }
            this.n.setVisibility(z ? 0 : 8);
            this.o.setVisibility(z ? 0 : 8);
            if (this.u) {
                this.p.setVisibility(z ? 0 : 8);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_apply_multi_link_invitations, "id", "switch_apply_multi_link_invitations")) {
            Room currentRoom8 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap8 = new HashMap();
            hashMap8.put("accept_multi_linkmic", Boolean.valueOf(z));
            if (currentRoom8 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).updateAnchorLinkSetting(currentRoom8.getId(), currentRoom8.getOwner() != null ? currentRoom8.getOwner().getSecUid() : "", 1, hashMap8).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$jL-qUvE2Iccdn9ZDzzpOBT55hr0
                    public final void accept(Object obj) {
                        a.b(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_apply_unfollow_link_invitations, "id", "switch_apply_unfollow_link_invitations")) {
            Room currentRoom9 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap9 = new HashMap();
            hashMap9.put("accept_not_follower_invite", Boolean.valueOf(z));
            if (currentRoom9 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).updateAnchorLinkSetting(currentRoom9.getId(), currentRoom9.getOwner() != null ? currentRoom9.getOwner().getSecUid() : "", 2, hashMap9).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$hiM8YzyIEnze5CVCOl1T3RvJAUM
                    public final void accept(Object obj) {
                        a.a(z, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
                return;
            }
            return;
        }
        if (compoundButton.getId() == ZeusTransformUtils.mapRes(R.id.switch_allow_gift_to_link_anchors, "id", "switch_allow_gift_to_link_anchors")) {
            final Room currentRoom10 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            HashMap hashMap10 = new HashMap();
            hashMap10.put("allow_gift_to_other_anchors", Boolean.valueOf(z));
            if (currentRoom10 != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).updateAnchorLinkSetting(currentRoom10.getId(), currentRoom10.getOwner() != null ? currentRoom10.getOwner().getSecUid() : "", 3, hashMap10).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$a$JXakm1qvU7N-o3E3oHLbS8hdeh0
                    public final void accept(Object obj) {
                        a.this.a(z, currentRoom10, (d) obj);
                    }
                }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eM.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gu.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gv.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gw.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.gx.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, Room room, d dVar) throws Exception {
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
        h.a().a("gift_guest_switch", hashMap, new Object[]{s.class, Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eJ.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eK.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eL.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Room room, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.eC.setValue(Boolean.valueOf(z));
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", String.valueOf(room.getOwnerUserId()));
        hashMap.put("room_id", String.valueOf(room.getId()));
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
            int rotation = windowManager.getDefaultDisplay() != null ? windowManager.getDefaultDisplay().getRotation() : 0;
            hashMap.put("room_orientation", rotation == 0 || rotation == 2 ? "0" : "1");
        }
        hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(64));
        hashMap.put("gift_guest_switch_type", z ? "on" : "off");
        h.a().a("gift_guest_switch", hashMap, new Object[]{s.class, Room.class});
    }
}

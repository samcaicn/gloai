package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.d;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.e;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.depend.IPropertyCache;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.f;
import com.bytedance.android.livesdk.u.c.i;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractPKMatchFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends d.b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private TextView f4917a;

    /* renamed from: b, reason: collision with root package name */
    private VHeadView f4918b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f4919c;
    private TextView d;
    private View e;
    private FrameLayout f;
    private FrameLayout g;
    private IPropertyCache h;
    private int i;
    private boolean j;
    private LinkAutoMatchModel k;
    private a l;
    private int m;
    private b.a n = new b.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.c.1
        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
        public boolean a() {
            return false;
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
        public boolean a(boolean z) {
            return false;
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
        public boolean a(LinkAutoMatchModel linkAutoMatchModel, boolean z, boolean z2) {
            c.this.a(linkAutoMatchModel);
            return false;
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
        public boolean a(LinkAutoMatchModel linkAutoMatchModel) {
            c.this.b(linkAutoMatchModel);
            return false;
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
        public boolean a(boolean z, boolean z2) {
            c.this.a();
            return false;
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
        public boolean a(com.bytedance.android.live.base.c.b bVar, boolean z) {
            if (bVar == null) {
                return false;
            }
            String c2 = bVar.c();
            if (TextUtils.isEmpty(c2)) {
                return false;
            }
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), c2);
            return false;
        }
    };

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 216.0f;
    }

    public static c a(m.b bVar, LinkAutoMatchModel linkAutoMatchModel, int i, a aVar, boolean z) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        c cVar = new c();
        cVar.setPresenter(new e(cVar));
        cVar.mDialog = bVar2;
        cVar.k = linkAutoMatchModel;
        cVar.i = i;
        cVar.l = aVar;
        cVar.j = z;
        return cVar;
    }

    public static c a(m.b bVar, a aVar, int i) {
        return a((m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite"), (LinkAutoMatchModel) null, 1, aVar, i);
    }

    public static c a(m.b bVar, LinkAutoMatchModel linkAutoMatchModel, int i, a aVar, int i2) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        c cVar = new c();
        cVar.setPresenter(new e(cVar));
        cVar.mDialog = bVar2;
        cVar.k = linkAutoMatchModel;
        cVar.i = i;
        cVar.l = aVar;
        cVar.m = i2;
        return cVar;
    }

    public static b.AbstractC0119b a(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar, a aVar2, boolean z) {
        return a(aVar, (LinkAutoMatchModel) null, 1, aVar2, z);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_match, "layout", "ttlive_fragment_interact_pk_match"), viewGroup, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.h = ((IHostConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostConfig.class), IHostConfig.class, "com.byted.broadcast.lite")).pref();
        com.bytedance.android.livesdk.ao.b.bn.setValue(true);
        this.f4917a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_match_tip, "id", "tv_match_tip")), TextView.class, "com.byted.broadcast.lite");
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view_invite, "id", "head_view_invite")), VHeadView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name_invite, "id", "tv_nick_name_invite")), TextView.class, "com.byted.broadcast.lite");
        this.f4918b = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view_be_invited, "id", "head_view_be_invited")), VHeadView.class, "com.byted.broadcast.lite");
        this.f = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.layout_match, "id", "layout_match")), FrameLayout.class, "com.byted.broadcast.lite");
        this.f4919c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_count_down, "id", "tv_count_down")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_clear, "id", "bt_clear")), TextView.class, "com.byted.broadcast.lite");
        this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.layout_round_view, "id", "layout_round_view"));
        this.d.setOnClickListener(this);
        this.f4919c.setVisibility(8);
        this.g = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.layout_match_end, "id", "layout_match_end")), FrameLayout.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_continue_match, "id", "bt_continue_match")), TextView.class, "com.byted.broadcast.lite");
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_open_auto_match, "id", "bt_open_auto_match")), TextView.class, "com.byted.broadcast.lite");
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        this.g.setVisibility(8);
        if (this.mDialog.d().getOwner() != null) {
            textView.setText(this.mDialog.d().getOwner().getNickName());
            l.b(vHeadView, this.mDialog.d().getOwner().getAvatarMedium(), vHeadView.getWidth(), vHeadView.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().a(this.n, 0);
        int i = this.i;
        if (i == 1) {
            ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a(this.mDialog.d().getId());
            return;
        }
        if (i == 2) {
            if (isViewValid()) {
                LinkAutoMatchModel linkAutoMatchModel = this.k;
                if (linkAutoMatchModel != null) {
                    l.b(this.f4918b, linkAutoMatchModel.getDefaultAvatar(), this.f4918b.getWidth(), this.f4918b.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                }
                a();
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        LinkAutoMatchModel linkAutoMatchModel2 = this.k;
        if (linkAutoMatchModel2 == null) {
            a();
        } else if (linkAutoMatchModel2.getRivalRoom() == null) {
            a(this.k);
        } else {
            b(this.k);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        if (((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).c()) {
            ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).b();
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().a(this.mDialog.d().getId());
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b(this.n);
        super.onStop();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.bt_clear, "id", "bt_clear")) {
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().c()) {
                a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match"));
                ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a();
                h.a().a("match_cancel_click", new Object[]{com.bytedance.android.live.linkpk.c.h().l(), Room.class});
                if (com.bytedance.android.live.linkpk.c.h().X) {
                    this.l.a("cmd_chiji_match_status", 0);
                    return;
                }
                return;
            }
            if (((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).c()) {
                a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match"));
                ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).b();
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
                this.f4917a.setText("");
                this.f4919c.setText("");
                h.a().a("match_cancel_click", new Object[]{com.bytedance.android.live.linkpk.c.h().l(), Room.class});
                if (com.bytedance.android.live.linkpk.c.h().X) {
                    this.l.a("cmd_chiji_match_status", 0);
                    return;
                }
                return;
            }
            a(ZeusTransformUtils.mapRes(R.string.ttlive_button_cancel, "string", "ttlive_button_cancel"));
            this.f4919c.setVisibility(8);
            this.e.setVisibility(0);
            ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a(this.mDialog.d().getId());
            com.bytedance.android.live.linkpk.c.h().V = true;
            h.a().a("connection_invite", new Object[]{new i().a(300).a(true), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
            return;
        }
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.bt_continue_match, "id", "bt_continue_match")) {
            ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a(this.mDialog.d().getId());
        } else if (view.getId() == ZeusTransformUtils.mapRes(R.id.bt_open_auto_match, "id", "bt_open_auto_match")) {
            com.bytedance.android.livesdk.ao.b.bn.setValue(true);
            ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a(this.mDialog.d().getId());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.b
    public void a(Throwable th) {
        if (this.mStatusViewValid) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
            ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a(this.mDialog.d().getId());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.b
    public void a(Room room, int i) {
        if (this.mStatusViewValid) {
            this.mDialog.a(d.a(this.mDialog, 0, (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite"), room.getOwner(), this.mDataHolder.f4368c, room.getId(), this.l, i));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.b
    public void a(String str) {
        au.a(str);
        a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match"));
    }

    public void a() {
        if (isViewValid()) {
            com.bytedance.android.live.linkpk.c.h().Q = 0L;
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bn.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a(this.mDialog.d().getId());
                return;
            }
            this.f4917a.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_match_auto_tip, "string", "ttlive_live_interact_pk_match_auto_tip"));
            this.f.setVisibility(8);
            this.g.setVisibility(0);
            this.d.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match"));
        }
    }

    public void a(LinkAutoMatchModel linkAutoMatchModel) {
        if (isViewValid()) {
            this.f.setVisibility(0);
            this.g.setVisibility(8);
            l.b(this.f4918b, linkAutoMatchModel.getDefaultAvatar(), this.f4918b.getWidth(), this.f4918b.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        }
    }

    public void b(LinkAutoMatchModel linkAutoMatchModel) {
        if (isViewValid()) {
            ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).a(linkAutoMatchModel.getRivalRoom(), this.mDialog.d().getId(), (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite"), 300, this.m);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_ranking, "string", "ttlive_live_interact_pk_ranking"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        if (this.j) {
            return null;
        }
        int i = this.i;
        if (i != 1 && i != 3) {
            return null;
        }
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        autoRTLImageView.setLayoutParams(new RelativeLayout.LayoutParams(an.a(32.0f), an.a(32.0f)));
        autoRTLImageView.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_btn_back, "drawable", "ttlive_ic_btn_back")));
        autoRTLImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$c$3zcthUWoUmPh6oK60GFUo8oncAg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.b(view);
            }
        });
        f.a(autoRTLImageView, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")), true);
        return autoRTLImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (this.i == 3) {
            this.mDialog.dismiss();
        } else {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
            this.mDialog.a();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getRightButtonView() {
        if (this.i == 2 || this.mDataHolder.N == 2) {
            return null;
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_pk_match_mode, "layout", "ttlive_view_interact_pk_match_mode"), (ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$c$6r-AydKOTKGfCAiQRtO81B3EZP8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.a(view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match"));
        ((d.a) ZeusTransformUtils.preCheckCast(this.mPresenter, d.a.class, "com.byted.broadcast.lite")).b();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
        this.f4917a.setText("");
        this.f4919c.setText("");
        this.mDialog.a(i.a(this.mDialog, this.l));
    }

    private void a(int i) {
        int mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_link_text_color, "color", "ttlive_link_text_color");
        if (i == ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match")) {
            mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_normal_btn_red_bg, "color", "ttlive_normal_btn_red_bg");
        }
        this.d.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(mapRes));
        this.d.setText(i);
    }
}

package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.e;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.utils.w;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractPKMatchInviteFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends e.b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private User f4921a;

    /* renamed from: b, reason: collision with root package name */
    private User f4922b;

    /* renamed from: c, reason: collision with root package name */
    private int f4923c;
    private long d;
    private long e;
    private String f;
    private long g;
    private TextView h;
    private int i;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 216.0f;
    }

    public static d a(m.b bVar, int i, String str, User user, long j, long j2, a aVar, int i2) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        d dVar = new d();
        dVar.setPresenter(new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.d(dVar, aVar));
        dVar.mDialog = bVar2;
        if (i == 0) {
            dVar.f4921a = user;
            dVar.f4922b = bVar2.d().getOwner();
        } else {
            dVar.f4922b = user;
            dVar.f4921a = bVar2.d().getOwner();
        }
        dVar.e = bVar2.d().getId();
        dVar.d = j;
        dVar.f4923c = i;
        dVar.i = i2;
        if (TextUtils.isEmpty(str)) {
            dVar.f = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_anchor_interact, "string", "ttlive_live_anchor_interact"));
        } else {
            dVar.f = str;
        }
        dVar.g = j2;
        return dVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_match_invite, "layout", "ttlive_fragment_interact_pk_match_invite"), viewGroup, false, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bt_clear, "id", "bt_clear")), TextView.class, "com.byted.broadcast.lite");
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.head_view_invite, "id", "head_view_invite")), VHeadView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name_invite, "id", "tv_nick_name_invite")), TextView.class, "com.byted.broadcast.lite");
        VHeadView vHeadView2 = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.head_view_be_invited, "id", "head_view_be_invited")), VHeadView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name_be_invited, "id", "tv_nick_name_be_invited")), TextView.class, "com.byted.broadcast.lite");
        this.h.setOnClickListener(this);
        User user = this.f4922b;
        if (user != null) {
            l.b(vHeadView, user.getAvatarThumb(), vHeadView.getWidth(), vHeadView.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            textView.setText(this.f4922b.getNickName());
        }
        User user2 = this.f4921a;
        if (user2 != null) {
            l.b(vHeadView2, user2.getAvatarThumb(), vHeadView2.getWidth(), vHeadView2.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            textView2.setText(this.f4921a.getNickName());
        }
        this.mDialog.a(false);
        ((e.a) ZeusTransformUtils.preCheckCast(this.mPresenter, e.a.class, "com.byted.broadcast.lite")).a(this.f4923c == 0 ? 5 : 3);
        return inflate;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.e.b
    public void a(int i) {
        if (this.mStatusViewValid) {
            this.h.setText(w.a(getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_invite_cancel, "string", "ttlive_live_interact_pk_invite_cancel")), new Object[]{Integer.valueOf(i)}));
            if (i == 0) {
                if (this.f4923c == 1) {
                    ((e.a) ZeusTransformUtils.preCheckCast(this.mPresenter, e.a.class, "com.byted.broadcast.lite")).a(1, this.d, this.e, this.f4922b.getId(), this.f4922b.getId());
                } else {
                    c cVar = this.mDataHolder;
                }
                this.mDialog.dismiss();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return this.f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getRightButtonView() {
        if (this.f4923c == 0) {
            return null;
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_pk_setting, "layout", "ttlive_view_interact_pk_setting"), (ViewGroup) ZeusTransformUtils.preCheckCast(getView(), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_setting_red_point, "id", "iv_setting_red_point")).setVisibility(((Boolean) ZeusTransformUtils.preCheckCast(b.bm.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 0 : 8);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$d$DCzb5k7L0jj6QD_L1ViwB_aJHS0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        b.bm.setValue(false);
        this.mDialog.a(l.a(this.mDialog));
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ((e.a) ZeusTransformUtils.preCheckCast(this.mPresenter, e.a.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mDialog.a(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.bt_clear, "id", "bt_clear")) {
            a();
        }
    }

    public void a() {
        if (this.f4923c == 1) {
            ((e.a) ZeusTransformUtils.preCheckCast(this.mPresenter, e.a.class, "com.byted.broadcast.lite")).a(2, this.d, this.e, this.f4922b.getId(), this.f4922b.getId());
            this.mDataHolder.g();
        } else if (this.f4921a != null) {
            ((e.a) ZeusTransformUtils.preCheckCast(this.mPresenter, e.a.class, "com.byted.broadcast.lite")).a(this.d, this.e, this.f4921a.getId(), this.g, this.f4921a.getId());
            this.mDataHolder.e = "";
        }
        this.mDialog.dismiss();
    }
}

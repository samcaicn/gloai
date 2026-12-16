package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.l;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.livesdk.ao.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractSettingsFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class l extends l.b implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    private Switch f5008a;

    /* renamed from: b, reason: collision with root package name */
    private Switch f5009b;

    /* renamed from: c, reason: collision with root package name */
    private Switch f5010c;
    private View d;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 216.0f;
    }

    public static l a(m.b bVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        l lVar = new l();
        lVar.setPresenter(new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.m(lVar));
        lVar.mDialog = bVar2;
        return lVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_settings, "layout", "ttlive_fragment_interact_settings"), viewGroup, false, "com.byted.broadcast.lite");
        this.f5008a = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_invitations, "id", "switch_apply_invitations")), Switch.class, "com.byted.broadcast.lite");
        this.f5009b = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_apply_invitations_only_followed, "id", "switch_apply_invitations_only_followed")), Switch.class, "com.byted.broadcast.lite");
        this.f5010c = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_ban_animation, "id", "switch_ban_animation")), Switch.class, "com.byted.broadcast.lite");
        this.d = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.fl_apply_only_followed, "id", "fl_apply_only_followed"));
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(b.r.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue == 0) {
            this.f5008a.setChecked(false);
            this.d.setVisibility(8);
        } else if (intValue == 1) {
            this.f5008a.setChecked(true);
        } else if (intValue == 2) {
            this.f5008a.setChecked(true);
            this.f5009b.setChecked(true);
        }
        this.f5008a.setOnCheckedChangeListener(this);
        this.f5009b.setOnCheckedChangeListener(this);
        this.f5010c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$G1GpwxIDOyUmm8QSP1YhtKcCVMQ
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                l.this.onCheckedChanged(compoundButton, z);
            }
        });
        return inflate;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.l.b
    public void a(Throwable th) {
        if (this.mStatusViewValid) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
            this.f5008a.setOnCheckedChangeListener(null);
            this.f5008a.setChecked(!r4.isClickable());
            this.f5008a.setOnCheckedChangeListener(null);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.l.b
    public void a() {
        if (this.mStatusViewValid) {
            if (!this.f5008a.isChecked()) {
                b.r.setValue(0);
            } else if (!this.f5009b.isChecked()) {
                b.r.setValue(1);
            } else {
                b.r.setValue(2);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.l.b
    public void b(Throwable th) {
        if (this.mStatusViewValid) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
            this.f5009b.setOnCheckedChangeListener(null);
            this.f5009b.setChecked(!r4.isClickable());
            this.f5009b.setOnCheckedChangeListener(this);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.l.b
    public void b() {
        if (this.mStatusViewValid) {
            b.r.setValue(Integer.valueOf(this.f5009b.isChecked() ? 2 : 1));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_settings_title, "string", "ttlive_live_interact_pk_settings_title"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        View c2 = this.mDialog.c();
        if (ZeusTransformUtils.instanceOf(c2, ImageView.class)) {
            ((ImageView) ZeusTransformUtils.preCheckCast(c2, ImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_btn_back, "drawable", "ttlive_ic_btn_back"));
        }
        return c2;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int id = compoundButton.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.switch_apply_invitations, "id", "switch_apply_invitations")) {
            this.d.setVisibility(z ? 0 : 8);
            if (!z) {
                this.f5009b.setOnCheckedChangeListener(null);
                this.f5009b.setChecked(false);
                this.f5009b.setOnCheckedChangeListener(this);
            }
            ((l.a) ZeusTransformUtils.preCheckCast(this.mPresenter, l.a.class, "com.byted.broadcast.lite")).a(z);
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.switch_apply_invitations_only_followed, "id", "switch_apply_invitations_only_followed")) {
            ((l.a) ZeusTransformUtils.preCheckCast(this.mPresenter, l.a.class, "com.byted.broadcast.lite")).b(z);
        }
    }
}

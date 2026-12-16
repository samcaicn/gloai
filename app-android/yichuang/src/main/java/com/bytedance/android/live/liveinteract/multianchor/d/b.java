package com.bytedance.android.live.liveinteract.multianchor.d;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.i;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorInteractEntranceFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends b.AbstractC0119b<b.a> implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5596a;

    /* renamed from: b, reason: collision with root package name */
    private Room f5597b;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 152.0f;
    }

    public static b a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        b bVar3 = new b();
        bVar3.mDialog = bVar2;
        bVar3.f5596a = aVar;
        bVar3.f5597b = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        return bVar3;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_anchor_link_pk_mode, "layout", "ttlive_fragment_interact_anchor_link_pk_mode"), viewGroup, false, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bg_link_mode, "id", "bg_link_mode"));
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_link_mode, "id", "iv_link_mode"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_mode, "id", "tv_link_mode")), TextView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_link_mode_hint, "id", "tv_link_mode_hint")), TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bg_pk_mode, "id", "bg_pk_mode"));
        View findViewById4 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_mode, "id", "iv_pk_mode"));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pk_mode, "id", "tv_pk_mode")), TextView.class, "com.byted.broadcast.lite");
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_pk_mode_hint, "id", "tv_pk_mode_hint")), TextView.class, "com.byted.broadcast.lite");
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bg_inroom_mode, "id", "bg_inroom_mode"));
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_inroom_mode, "id", "iv_inroom_mode"));
        findViewById.setOnClickListener(this);
        findViewById2.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        findViewById3.setOnClickListener(this);
        findViewById4.setOnClickListener(this);
        textView3.setOnClickListener(this);
        textView4.setOnClickListener(this);
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_sup_4, "id", "tv_sup_4")).setVisibility(0);
        if (this.mDialog != null && this.mDialog.b() != null) {
            this.mDialog.b().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d.-$$Lambda$b$aGZR9MCuRJgelImF8E9_wqk_JCI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.a(view);
                }
            });
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        h.show((FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog("https://webcast.huoshan.com/falcon/webcast_huoshan/page/pk/rule/index.html").c(UIUtils.px2dip((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")))).d(473).a(8, 8, 0, 0).g(80).e(false).a());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_interact_entrance_title, "string", "ttlive_anchor_interact_entrance_title"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.bg_link_mode, "id", "bg_link_mode") || id == ZeusTransformUtils.mapRes(R.id.iv_link_mode, "id", "iv_link_mode") || id == ZeusTransformUtils.mapRes(R.id.tv_link_mode, "id", "tv_link_mode") || id == ZeusTransformUtils.mapRes(R.id.tv_link_mode_hint, "id", "tv_link_mode_hint")) {
            com.bytedance.android.live.linkpk.c.h().ay = false;
            this.mDialog.a();
            this.mDialog.a(d.a(this.mDialog, this.f5596a));
            com.bytedance.android.livesdk.u.h.a().a("livesdk_connection_icon_click", new Object[]{this.f5597b});
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.bg_pk_mode, "id", "bg_pk_mode") || id == ZeusTransformUtils.mapRes(R.id.iv_pk_mode, "id", "iv_pk_mode") || id == ZeusTransformUtils.mapRes(R.id.tv_pk_mode, "id", "tv_pk_mode") || id == ZeusTransformUtils.mapRes(R.id.tv_pk_mode_hint, "id", "tv_pk_mode_hint")) {
            com.bytedance.android.live.linkpk.c.h().ay = true;
            this.mDialog.a();
            this.mDialog.a(i.a(this.mDialog, this.f5596a));
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pk_icon_click", new Object[]{this.f5597b});
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.bg_inroom_mode, "id", "bg_inroom_mode") || id == ZeusTransformUtils.mapRes(R.id.iv_inroom_mode, "id", "iv_inroom_mode") || id == ZeusTransformUtils.mapRes(R.id.tv_inroom_mode, "id", "tv_inroom_mode") || id == ZeusTransformUtils.mapRes(R.id.tv_inroom_mode_hint, "id", "tv_inroom_mode_hint")) {
            this.mDataHolder.N = 2;
            this.mDataHolder.Q = 0L;
            this.mDataHolder.j = 300;
            this.mDialog.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment.c.a(this.mDialog, this.f5596a, 0));
            com.bytedance.android.livesdk.u.h.a().a("connection_invite", new Object[]{new com.bytedance.android.livesdk.u.c.i().a(false), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        }
    }
}

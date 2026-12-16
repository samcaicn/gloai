package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.c.b;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.g;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsPanelBaseWidget;
import com.bytedance.android.livesdk.chatroom.g.a.w;
import com.bytedance.android.livesdk.chatroom.model.interact.i;
import com.bytedance.android.livesdk.chatroom.model.interact.n;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: InteractPKSearchFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends f.e implements f.a {

    /* renamed from: a, reason: collision with root package name */
    private a f4933a;

    /* renamed from: b, reason: collision with root package name */
    private g f4934b;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f4935c;
    private String d;
    private EditText e;
    private boolean f;
    private String g = "";

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    public static f a(m.b bVar, a aVar, String str, boolean z) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        f fVar = new f();
        fVar.setPresenter(new g(fVar));
        fVar.f4934b = new g(fVar);
        fVar.mDialog = bVar2;
        fVar.f4933a = aVar;
        fVar.d = str;
        fVar.f = z;
        return fVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_search, "layout", "ttlive_fragment_interact_pk_search"), viewGroup, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_search_top, "layout", "ttlive_dialog_pk_search_top"), (ViewGroup) null, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        this.f4935c = viewGroup;
        EditText editText = (EditText) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.search_edit, "id", "search_edit")), EditText.class, "com.byted.broadcast.lite");
        this.e = editText;
        editText.setHint(this.d);
        a((Widget) new PKRivalsPanelBaseWidget(this.f4934b, this.mDialog, this.f4935c, this.f));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.e
    public void a(Throwable th) {
        this.f4934b.e.postValue(false);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.e
    public void a(i iVar) {
        this.f4934b.e.postValue(false);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.e
    public void b(Throwable th) {
        if (this.mStatusViewValid) {
            c.h().g();
            if (ZeusTransformUtils.instanceOf(th, b.class) && ((b) ZeusTransformUtils.preCheckCast(th, b.class, "com.byted.broadcast.lite")).b() == 31012) {
                this.mDialog.dismiss();
            } else {
                o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.e
    public void a() {
        if (this.mStatusViewValid) {
            this.mDataHolder.N = 0;
            this.f4933a.a("data_pk_match_state", 1);
            this.mDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.e
    public void a(w wVar) {
        this.f4934b.d.postValue(wVar);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.e
    public void b() {
        this.f4934b.d.postValue(null);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.a
    public void a(int i, n nVar) {
        if (this.mDialog.d() == null) {
            return;
        }
        if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, i, this.mDialog.d().getOwnerUserId(), 0)) {
            this.mDialog.dismiss();
            return;
        }
        if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(String.valueOf(this.mDialog.d().getOwnerUserId()), 2, i)) {
            this.mDialog.dismiss();
            return;
        }
        c.h().g = i;
        this.f4934b.a(this.mDialog.d().getId(), i, nVar);
        HashMap hashMap = new HashMap();
        hashMap.put("is_oncemore", "0");
        hashMap.put("invitee_list", "search");
        hashMap.put("is_recommend_list", "0");
        h.a().a("connection_invite", hashMap, new Object[]{new com.bytedance.android.livesdk.u.c.i().a(300), c.h().l(), Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.a
    public void a(n nVar) {
        this.f4934b.a(nVar);
        this.f4933a.a("data_pk_match_state", 0);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return bs.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) * 1.2f);
    }

    private void a(Widget widget) {
        if (widget == null) {
            return;
        }
        com.bytedance.ies.sdk.widgets.h b2 = com.bytedance.ies.sdk.widgets.h.b(this, getView());
        b2.a(this.f4933a);
        b2.a(ZeusTransformUtils.mapRes(R.id.panel_widget, "id", "panel_widget"), widget);
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f4934b.d();
        super.onDestroyView();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public ViewGroup getTopView() {
        return this.f4935c;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f4934b.a(0, this.g);
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f4934b.detach();
    }
}

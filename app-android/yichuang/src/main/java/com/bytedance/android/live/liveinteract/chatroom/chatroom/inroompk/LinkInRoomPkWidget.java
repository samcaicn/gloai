package com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.liveinteract.api.b.viewmodule.LoadPkTaskWidgetEvent;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPkTaskWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.InRoomPKAnimationView;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.i.a.a.b;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkInRoomPkWidget extends InRoomControlWidget.SubWidget implements Observer<d>, b.a, b.b {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.linkpk.c f4806a;

    /* renamed from: b, reason: collision with root package name */
    private InRoomPKAnimationView f4807b;

    /* renamed from: c, reason: collision with root package name */
    private b f4808c;
    private LinkPkTaskWidget d;
    private int e;
    private boolean f;
    private boolean g;
    private Room h;
    private i i;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public LinkInRoomPkWidget(View view, ViewGroup viewGroup) {
        super(view, viewGroup);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget.SubWidget
    public void onCreate() {
        super.onCreate();
        this.f4806a = com.bytedance.android.live.linkpk.c.h();
        this.h = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.f4807b = (InRoomPKAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_animation, "id", "iv_pk_animation")), InRoomPKAnimationView.class, "com.byted.broadcast.lite");
        b bVar = new b();
        this.f4808c = bVar;
        bVar.a((b.a) this);
        this.dataCenter.a("data_pk_chiji_stage", this);
        enableSubWidgetManager();
        this.d = new LinkPkTaskWidget(false);
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PACKUP_BANNER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            com.bytedance.android.livesdk.ak.a.a().a(new LoadPkTaskWidgetEvent(this.d));
        } else {
            this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container"), this.d, false);
        }
        this.f = true;
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_pk_chiji_stage", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = intValue;
        if (this.g && intValue == 3 && com.bytedance.android.live.linkpk.c.h().X) {
            this.dataCenter.a("cmd_chiji_match_status", 1);
        }
        if (this.f) {
            this.f4807b.a(this.h.getOwner().getNickName(), this.h.getOwner().getAvatarThumb());
            if (this.f4806a.av != null) {
                this.f4807b.b(this.f4806a.av.getNickName(), this.f4806a.av.getAvatarThumb());
                a();
            }
        }
        if (!this.g && this.e == 3) {
            e.a();
        }
        this.i = new i();
        if (this.g) {
            if (this.f4806a.i) {
                this.i.c(this.h.getOwner().getId()).d(this.f4806a.e);
            } else {
                this.i.c(this.f4806a.e).d(this.h.getOwner().getId());
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        b bVar = this.f4808c;
        if (bVar != null) {
            bVar.detachView();
        }
        LinkPkTaskWidget linkPkTaskWidget = this.d;
        if (linkPkTaskWidget != null) {
            linkPkTaskWidget.b();
        }
        boolean z = this.g;
        if (z && this.e == 3) {
            i iVar = new i();
            HashMap hashMap = new HashMap();
            hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            h.a().a("livesdk_pk_end", hashMap, new Object[]{new s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other"), iVar.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.f4806a.U) / 1000)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
            if (this.dataCenter != null && ZeusTransformUtils.instanceOf(this.dataCenter.e("cmd_inroompk_state_change"), com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.class) && ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b) ZeusTransformUtils.preCheckCast(this.dataCenter.e("cmd_inroompk_state_change"), com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.class, "com.byted.broadcast.lite")).f4907a != 3) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                h.a().a("connection_over", hashMap2, new Object[]{iVar.a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().U) / 1000)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
            }
        } else if (!z && this.e == 3) {
            e.b();
        }
        this.f4806a.a(this);
        this.dataCenter.a(this);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_link_inroompk, "layout", "ttlive_widget_link_inroompk");
    }

    public void a() {
        this.f4807b.a();
    }

    public void a(b.a aVar) {
        if (aVar == null || aVar.a == 0) {
            return;
        }
        int i = 2;
        if (!this.g) {
            e.b();
        } else if (com.bytedance.android.live.linkpk.c.h().N == 2) {
            HashMap hashMap = new HashMap();
            hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            i = 2;
            h.a().a("connection_over", hashMap, new Object[]{this.i.a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().U) / 1000)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        }
        if (aVar.a == 1) {
            this.dataCenter.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(i));
            if (this.g) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                h.a().a("livesdk_pk_end", hashMap2, new Object[]{new s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other"), this.i.e("time_out").a(String.valueOf((System.currentTimeMillis() - this.f4806a.U) / 1000)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
            }
            this.f4806a.g();
            return;
        }
        if (aVar.a == 2) {
            this.dataCenter.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(3));
            this.f4806a.g();
        }
    }

    public void a(d dVar) {
        if (dVar == null || dVar.b() == null || !dVar.a().equals("data_pk_chiji_stage")) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.e = intValue;
        if (intValue == 1 || intValue == 2) {
            this.f = false;
        } else {
            if (intValue != 3) {
                return;
            }
            this.f = true;
            if (this.g && com.bytedance.android.live.linkpk.c.h().X) {
                this.dataCenter.a("cmd_chiji_match_status", 1);
            }
        }
        if (this.f) {
            this.f4807b.a(this.h.getOwner().getNickName(), this.h.getOwner().getAvatarThumb());
            if (this.f4806a.av != null) {
                this.f4807b.b(this.f4806a.av.getNickName(), this.f4806a.av.getAvatarThumb());
                a();
            }
        }
        if (this.e != 3 || this.g) {
            return;
        }
        e.a();
    }

    public void a(Boolean bool, LinkChijiWidget.a aVar) {
        LinkChijiWidget.a aVar2 = (LinkChijiWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, LinkChijiWidget.a.class, "com.byted.broadcast.lite");
        LinkPkTaskWidget linkPkTaskWidget = this.d;
        if (linkPkTaskWidget != null) {
            linkPkTaskWidget.a(bool, aVar2);
        }
    }
}

package com.bytedance.android.livesdk.chatroom.presenter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.bh;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ActivityTopRightBannerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends n<InterfaceC0065a> implements com.ss.ugc.live.b.a.c_.g {
    private final boolean a;
    private Room b;

    /* compiled from: ActivityTopRightBannerPresenter.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.presenter.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0065a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void a(bh bhVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(InterfaceC0065a interfaceC0065a) {
        a2((InterfaceC0065a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(interfaceC0065a, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), InterfaceC0065a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((InterfaceC0065a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), InterfaceC0065a.class, "com.byted.broadcast.lite"));
    }

    public a(Room room, boolean z) {
        this.b = room;
        this.a = z;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(InterfaceC0065a interfaceC0065a) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(interfaceC0065a, InterfaceC0065a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() != null && ZeusTransformUtils.instanceOf(bVar2, bh.class) && ((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).b() == 5) {
            ((InterfaceC0065a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0065a.class, "com.byted.broadcast.lite")).a((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite"));
        }
    }

    public String a(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite");
            str4 = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
            str3 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
        } else {
            str3 = "";
            str4 = str3;
        }
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a2, y.class)) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(a2, y.class, "com.byted.broadcast.lite");
            String str7 = yVar.a().containsKey("anchor_id") ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get("anchor_id"), String.class, "com.byted.broadcast.lite") : "";
            str6 = yVar.a().containsKey(DefaultLivePlayerActivity.LOG_PB) ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get(DefaultLivePlayerActivity.LOG_PB), String.class, "com.byted.broadcast.lite") : "";
            str5 = yVar.a().containsKey("request_id") ? (String) ZeusTransformUtils.preCheckCast(yVar.a().get("request_id"), String.class, "com.byted.broadcast.lite") : "";
            str2 = str7;
        } else {
            str5 = "";
            str6 = str5;
        }
        UrlBuilder urlBuilder = new UrlBuilder(str);
        urlBuilder.addParam(DefaultLivePlayerActivity.ROOM_ID, this.b.getId());
        urlBuilder.addParam("mode", "live_room");
        urlBuilder.addParam("anchor_id", this.b.getOwner().getId());
        urlBuilder.addParam("is_anchor", String.valueOf(this.a));
        urlBuilder.addParam("enter_from", str4);
        urlBuilder.addParam("source_v3", str3);
        urlBuilder.addParam("anchor_id", str2);
        urlBuilder.addParam(DefaultLivePlayerActivity.LOG_PB, str6);
        urlBuilder.addParam("request_id", str5);
        urlBuilder.addParam("event_page", this.a ? "live_take_detail" : "live_detail");
        urlBuilder.addParam("event_belong", "live_interact");
        return urlBuilder.build();
    }
}

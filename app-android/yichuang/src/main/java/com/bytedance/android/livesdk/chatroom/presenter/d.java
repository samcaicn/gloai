package com.bytedance.android.livesdk.chatroom.presenter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.bh;
import com.bytedance.android.livesdk.message.model.de;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BottomRightBannerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends n<a> implements com.ss.ugc.live.b.a.c_.g {
    private final boolean a;
    private Room b;

    /* compiled from: BottomRightBannerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void a(com.bytedance.android.livesdk.chatroom.model.i iVar);

        void a(bh bhVar);

        void a(de deVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public d(Room room, boolean z) {
        this.b = room;
        this.a = z;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(a aVar) {
        super.a((d) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), this);
            this.d.a(MessageType.D_H5_MESSAGE.getIntType(), this);
            this.d.a(MessageType.BANNER_UPDATE.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bh.class) && ((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).b() == 1) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, de.class)) {
            if (TextUtils.isEmpty(((de) ZeusTransformUtils.preCheckCast(bVar2, de.class, "com.byted.broadcast.lite")).b)) {
                return;
            }
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((de) ZeusTransformUtils.preCheckCast(bVar2, de.class, "com.byted.broadcast.lite"));
        } else {
            if (!ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.message.model.h.class) || ((com.bytedance.android.livesdk.message.model.h) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.h.class, "com.byted.broadcast.lite")).a == null) {
                return;
            }
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(((com.bytedance.android.livesdk.message.model.h) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.h.class, "com.byted.broadcast.lite")).a);
        }
    }

    public String a(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        str2 = "";
        if (ZeusTransformUtils.instanceOf(a2, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite");
            str4 = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
            str3 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
        } else {
            str3 = "";
            str4 = str3;
        }
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (ZeusTransformUtils.instanceOf(a3, y.class)) {
            y yVar = (y) ZeusTransformUtils.preCheckCast(a3, y.class, "com.byted.broadcast.lite");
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

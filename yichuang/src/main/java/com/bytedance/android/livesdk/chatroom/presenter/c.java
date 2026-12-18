package com.bytedance.android.livesdk.chatroom.presenter;

import com.bytedance.android.livesdk.chatroom.presenter.l;
import com.bytedance.android.livesdk.message.model.ad;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: AudienceStickerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends l implements com.ss.ugc.live.b.a.c_.g {

    /* compiled from: AudienceStickerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends l.a {
        void a(List<RoomDecoration> list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(l.a aVar) {
        a2((l.a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), l.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((l.a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), l.a.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(l.a aVar) {
        super.a((c) ZeusTransformUtils.wrapperContextForParams(aVar, l.a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.MODIFY_DECORATION.getIntType(), this);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a k() {
        return (a) ZeusTransformUtils.preCheckCast(super.k(), a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l
    public void h() {
        com.bytedance.android.livesdk.ao.b.aX.setValue("");
        com.bytedance.android.livesdk.ao.b.aY.setValue(31);
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (((com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite")).getMessageType() != MessageType.MODIFY_DECORATION || k() == null) {
            return;
        }
        k().a(((ad) ZeusTransformUtils.preCheckCast(bVar2, ad.class, "com.byted.broadcast.lite")).a(com.bytedance.android.livesdk.al.h.k().a()));
    }
}

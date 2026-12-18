package com.bytedance.android.live.textmessage.i;

import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OfficialChannelAnchorMessagePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends n<ITextMessageView> implements g {
    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(ITextMessageView iTextMessageView) {
        a2((ITextMessageView) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(iTextMessageView, j.class, "com.byted.broadcast.lite"), ITextMessageView.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((ITextMessageView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), ITextMessageView.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(ITextMessageView iTextMessageView) {
        super.a((c) ZeusTransformUtils.wrapperContextForParams(iTextMessageView, ITextMessageView.class, "com.byted.broadcast.lite"));
        this.d.a(MessageType.OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE.getIntType(), this);
        this.d.a(MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE.getIntType(), this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        this.d.a(this);
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        ((ITextMessageView) ZeusTransformUtils.preCheckCast(getViewInterface(), ITextMessageView.class, "com.byted.broadcast.lite")).a(bVar2);
    }
}

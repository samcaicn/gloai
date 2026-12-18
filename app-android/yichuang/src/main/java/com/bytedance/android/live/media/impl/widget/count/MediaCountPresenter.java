package com.bytedance.android.live.media.impl.widget.count;

import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ee;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MediaCountPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/media/impl/widget/count/MediaCountPresenter;", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "Lcom/bytedance/android/live/media/impl/widget/count/IMediaCountView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "attachView", "", "t", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.media.impl.widget.count.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MediaCountPresenter extends n<IMediaCountView> implements g {
    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(IMediaCountView iMediaCountView) {
        a2((IMediaCountView) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(iMediaCountView, j.class, "com.byted.broadcast.lite"), IMediaCountView.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((IMediaCountView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), IMediaCountView.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(IMediaCountView iMediaCountView) {
        super.a((MediaCountPresenter) ZeusTransformUtils.preCheckCast((IMediaCountView) ZeusTransformUtils.wrapperContextForParams(iMediaCountView, IMediaCountView.class, "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.USER_SEQ.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        MessageType messageType;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || bVar2 == null || !ZeusTransformUtils.instanceOf(bVar2, i.class) || (messageType = ((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite")).getMessageType()) == null || c.a[messageType.ordinal()] != 1 || !ZeusTransformUtils.instanceOf(bVar2, ee.class)) {
            return;
        }
        IMediaCountView iMediaCountView = (IMediaCountView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMediaCountView.class, "com.byted.broadcast.lite");
        long j = ((ee) ZeusTransformUtils.preCheckCast(bVar2, ee.class, "com.byted.broadcast.lite")).f;
        String str = ((ee) ZeusTransformUtils.preCheckCast(bVar2, ee.class, "com.byted.broadcast.lite")).g;
        if (str == null) {
            str = "";
        }
        String str2 = ((ee) ZeusTransformUtils.preCheckCast(bVar2, ee.class, "com.byted.broadcast.lite")).j;
        iMediaCountView.a(j, str, str2 != null ? str2 : "");
    }
}

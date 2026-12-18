package com.bytedance.android.livesdk.coin;

import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ej;
import com.bytedance.android.livesdk.message.model.ek;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RapidTaskPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/coin/RapidTaskPresenter;", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "Lcom/bytedance/android/livesdk/coin/IRapidTaskView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "attachView", "", "t", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.coin.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RapidTaskPresenter extends n<IRapidTaskView> implements g {
    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(IRapidTaskView iRapidTaskView) {
        a2((IRapidTaskView) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(iRapidTaskView, j.class, "com.byted.broadcast.lite"), IRapidTaskView.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((IRapidTaskView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), IRapidTaskView.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(IRapidTaskView iRapidTaskView) {
        super.a((RapidTaskPresenter) ZeusTransformUtils.preCheckCast((IRapidTaskView) ZeusTransformUtils.wrapperContextForParams(iRapidTaskView, IRapidTaskView.class, "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.REWARD_TASK_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        ej ejVar;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || bVar2 == null || !ZeusTransformUtils.instanceOf(bVar2, ek.class) || (ejVar = ((ek) ZeusTransformUtils.preCheckCast(bVar2, ek.class, "com.byted.broadcast.lite")).a) == null) {
            return;
        }
        ((IRapidTaskView) ZeusTransformUtils.preCheckCast(getViewInterface(), IRapidTaskView.class, "com.byted.broadcast.lite")).a(ejVar);
    }
}

package com.bytedance.android.livesdk.chatroom.recommenddialog;

import android.os.Looper;
import android.os.Message;
import com.bytedance.android.livesdk.chatroom.bl.c;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.dm;
import com.bytedance.android.livesdk.message.model.r;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* compiled from: RecommendDialogPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends n<a> implements c.b, WeakHandler.IHandler, g {
    private final WeakHandler a = new WeakHandler(Looper.getMainLooper(), this);
    private dm b;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(aVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(a aVar) {
        super.a((b) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.RECOMMEND_USER_MESSAGE.getIntType(), this);
        }
        if (com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE != null) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.b(this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || bVar2 == null || !ZeusTransformUtils.instanceOf(bVar2, dm.class)) {
            return;
        }
        this.b = (dm) ZeusTransformUtils.preCheckCast(bVar2, dm.class, "com.byted.broadcast.lite");
        int i = (int) ((dm) ZeusTransformUtils.preCheckCast(bVar2, dm.class, "com.byted.broadcast.lite")).f;
        if (i < 0) {
            i = 20;
        }
        this.a.sendEmptyMessageDelayed(1000, TimeUnit.SECONDS.toMillis(new Random().nextInt(i)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.bl.c.b
    public void a(BaseMessage baseMessage) {
        if (getViewInterface() == null || baseMessage == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(baseMessage, r.class)) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((r) ZeusTransformUtils.preCheckCast(baseMessage, r.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(baseMessage, dm.class)) {
            Logger.i("RecommendDialogPresenter", "RecommendUserMessage:->onPlatformMessage: " + ((dm) ZeusTransformUtils.preCheckCast(baseMessage, dm.class, "com.byted.broadcast.lite")).toString());
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((dm) ZeusTransformUtils.preCheckCast(baseMessage, dm.class, "com.byted.broadcast.lite"));
        }
    }

    public void handleMsg(Message message) {
        if (message != null && 1000 == message.what) {
            Logger.i("RecommendDialogPresenter", "CeremonyMessage->handleMsg: " + this.b.toString());
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a(this.b);
        }
    }
}

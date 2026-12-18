package com.bytedance.android.live.liveinteract.interact.audience.context;

import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.live.datacontext.DataContext;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LinkApplyExpiredContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/context/LinkApplyExpiredContext;", "Lcom/bytedance/live/datacontext/DataContext;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "(Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;)V", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "getCd", "()Lio/reactivex/disposables/CompositeDisposable;", "getMessageManager", "()Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "setMessageManager", "onMessage", "", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkApplyExpiredContext extends g implements com.ss.ugc.live.b.a.c_.g {

    /* renamed from: a, reason: collision with root package name */
    private final CompositeDisposable f5392a;

    /* renamed from: b, reason: collision with root package name */
    private d f5393b;

    public LinkApplyExpiredContext(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "messageManager");
        this.f5393b = dVar2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f5392a = compositeDisposable;
        this.f5393b.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        compositeDisposable.add(getOnCleared().subscribe((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.android.live.liveinteract.interact.audience.a.d.1
            public final void run() {
                LinkApplyExpiredContext.this.getF5393b().a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(LinkApplyExpiredContext.this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            }
        }, Action.class, "com.byted.broadcast.lite")));
    }

    /* renamed from: a, reason: from getter */
    public final d getF5393b() {
        return this.f5393b;
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && ZeusTransformUtils.instanceOf(bVar2, ch.class) && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a == 22) {
            a a2 = a.a();
            l.b(a2, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 1) {
                a.a().a((Integer) 0);
            }
        }
    }
}

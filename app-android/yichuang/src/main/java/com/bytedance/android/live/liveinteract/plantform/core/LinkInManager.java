package com.bytedance.android.live.liveinteract.plantform.core;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkInListener;
import com.bytedance.android.livesdk.chatroom.model.interact.f;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LinkInManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012J\u0016\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010!\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010\"\u001a\u00020\u0019J\u000e\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/LinkInManager;", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "scene", "", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;I)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mCompositeDispose", "Lio/reactivex/disposables/CompositeDisposable;", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "kotlin.jvm.PlatformType", "mListeners", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkInListener;", "Lkotlin/collections/ArrayList;", "getScene", "()I", "setScene", "(I)V", "addListener", "", "linkListener", "finish", "channelId", "", "reqSrc", "", "joinChannel", "leaveChannel", "release", "removeListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.d.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkInManager {
    private CompositeDisposable a;
    private ArrayList<ILinkInListener> b;
    private com.bytedance.android.live.linkpk.c c;
    private com.bytedance.ies.sdk.widgets.a d;
    private int e;

    /* compiled from: LinkInManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/JoinChannelResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.s$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<w>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<w> dVar) {
            Iterator it = LinkInManager.this.b.iterator();
            while (it.hasNext()) {
                ILinkInListener iLinkInListener = (ILinkInListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkInListener.class, "com.byted.broadcast.lite");
                if (iLinkInListener != null) {
                    l.b(dVar, "it");
                    iLinkInListener.onJoinSuccess(dVar);
                }
            }
        }
    }

    /* compiled from: LinkInManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.s$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = LinkInManager.this.b.iterator();
            while (it.hasNext()) {
                ILinkInListener iLinkInListener = (ILinkInListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkInListener.class, "com.byted.broadcast.lite");
                if (iLinkInListener != null) {
                    iLinkInListener.onJoinFailed(th);
                }
            }
        }
    }

    /* compiled from: LinkInManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/LinkLeaveResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.s$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<f>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<f> dVar) {
            f fVar;
            if (dVar != null && (fVar = (f) ZeusTransformUtils.preCheckCast(dVar.data, glide.class, "com.byted.broadcast.lite")) != null) {
                LinkInManager.this.c.bc = fVar.a;
            }
            Iterator it = LinkInManager.this.b.iterator();
            while (it.hasNext()) {
                ILinkInListener iLinkInListener = (ILinkInListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkInListener.class, "com.byted.broadcast.lite");
                if (iLinkInListener != null) {
                    iLinkInListener.onLeaveSuccess();
                }
            }
        }
    }

    /* compiled from: LinkInManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.d.s$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Iterator it = LinkInManager.this.b.iterator();
            while (it.hasNext()) {
                ILinkInListener iLinkInListener = (ILinkInListener) ZeusTransformUtils.preCheckCast(it.next(), ILinkInListener.class, "com.byted.broadcast.lite");
                if (iLinkInListener != null) {
                    iLinkInListener.onLeaveFailed(th);
                }
            }
        }
    }

    public LinkInManager(com.bytedance.ies.sdk.widgets.a aVar, int i) {
        l.d(aVar, "dataCenter");
        this.d = aVar;
        this.e = i;
        this.a = new CompositeDisposable();
        this.b = new ArrayList<>();
        this.c = com.bytedance.android.live.linkpk.c.h();
    }

    public final void a(ILinkInListener iLinkInListener) {
        ILinkInListener iLinkInListener2 = (ILinkInListener) ZeusTransformUtils.wrapperContextForParams(iLinkInListener, ILinkInListener.class, "com.byted.broadcast.lite");
        l.d(iLinkInListener2, "linkListener");
        this.b.add(iLinkInListener2);
    }

    public final void b(ILinkInListener iLinkInListener) {
        ILinkInListener iLinkInListener2 = (ILinkInListener) ZeusTransformUtils.wrapperContextForParams(iLinkInListener, ILinkInListener.class, "com.byted.broadcast.lite");
        l.d(iLinkInListener2, "linkListener");
        if (this.b.contains(iLinkInListener2)) {
            this.b.remove(iLinkInListener2);
        }
    }

    public final void a(long j) {
        com.bytedance.android.live.liveinteract.api.c_.c.a("server_join_channel", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(this.c, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"));
        this.a.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).joinChannelV3(j, 0, this.e, 0L).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(long j, String str) {
        l.d(str, "reqSrc");
        com.bytedance.android.live.liveinteract.api.c_.c.a("server_leave_channel", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(this.c, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"));
        this.a.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).anchorLeave(j, this.e, str).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a() {
        if (!this.a.isDisposed()) {
            this.a.dispose();
        }
        this.b.clear();
    }
}

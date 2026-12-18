package com.bytedance.android.livesdk.chatroom.h_.ablity;

import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.livesdk.live.api.RoomStatApi;
import com.bytedance.android.livesdk.live.model.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: CheckLiveRoomMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/CheckLiveRoomMethod;", "", "()V", "invoke", "", "args", "", "([Ljava/lang/Object;)Z", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CheckLiveRoomMethod {
    public static final a a = new a(null);

    /* compiled from: CheckLiveRoomMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "resp", "Lcom/bytedance/android/live/network/response/ListResponse;", "Lcom/bytedance/android/livesdk/live/model/RoomStatsModel;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.c<e>> {
        final /* synthetic */ Disposable a;
        final /* synthetic */ CallbackWrapper b;

        b(Disposable disposable, CallbackWrapper callbackWrapper) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            CallbackWrapper callbackWrapper2 = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, "com.byted.broadcast.lite");
            this.a = disposable2;
            this.b = callbackWrapper2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.c<e> cVar) {
            e eVar;
            this.a.dispose();
            CallbackWrapper callbackWrapper = this.b;
            List<e> list = cVar.b;
            callbackWrapper.invoke(Boolean.valueOf((list == null || (eVar = (e) ZeusTransformUtils.preCheckCast(s.h(list), e.class, "com.byted.broadcast.lite")) == null || !eVar.b) ? false : true));
        }
    }

    /* compiled from: CheckLiveRoomMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ Disposable a;
        final /* synthetic */ CallbackWrapper b;

        c(Disposable disposable, CallbackWrapper callbackWrapper) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            CallbackWrapper callbackWrapper2 = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, "com.byted.broadcast.lite");
            this.a = disposable2;
            this.b = callbackWrapper2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b_.a.d("CheckLiveRoomMethod", th.getMessage());
            this.a.dispose();
            this.b.invoke(true);
        }
    }

    /* compiled from: CheckLiveRoomMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Long> {
        final /* synthetic */ w.d a;
        final /* synthetic */ CallbackWrapper b;

        d(w.d dVar, CallbackWrapper callbackWrapper) {
            CallbackWrapper callbackWrapper2 = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, "com.byted.broadcast.lite");
            this.a = dVar;
            this.b = callbackWrapper2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.live.core.b_.a.b("CheckLiveRoomMethod", "timeout");
            Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(this.a.a, Disposable.class, "com.byted.broadcast.lite");
            if (disposable != null) {
                disposable.dispose();
            }
            this.b.invoke(true);
        }
    }

    public final boolean a(Object... objArr) {
        l.d(objArr, "args");
        if (!ZeusTransformUtils.instanceOf(objArr[0], CallbackWrapper.class) || !ZeusTransformUtils.instanceOf(objArr[1], Long.class)) {
            return false;
        }
        Object obj = objArr[0];
        if (obj == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.base.api.callback_.CallbackWrapper<kotlin.Boolean>");
        }
        CallbackWrapper callbackWrapper = (CallbackWrapper) ZeusTransformUtils.preCheckCast(obj, CallbackWrapper.class, "com.byted.broadcast.lite");
        Object obj2 = objArr[1];
        if (obj2 == null) {
            throw new u("null cannot be cast to non-null type kotlin.Long");
        }
        String valueOf = String.valueOf(((Long) ZeusTransformUtils.preCheckCast(obj2, Long.class, "com.byted.broadcast.lite")).longValue());
        long j = 2000;
        if (ZeusTransformUtils.instanceOf(objArr[2], Long.class)) {
            Object obj3 = objArr[2];
            if (obj3 == null) {
                throw new u("null cannot be cast to non-null type kotlin.Long");
            }
            if (((Long) ZeusTransformUtils.preCheckCast(obj3, Long.class, "com.byted.broadcast.lite")).longValue() > 0) {
                Object obj4 = objArr[2];
                if (obj4 == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Long");
                }
                j = ((Long) ZeusTransformUtils.preCheckCast(obj4, Long.class, "com.byted.broadcast.lite")).longValue();
            }
        }
        Observable timer = Observable.timer(j, TimeUnit.MILLISECONDS);
        Observable<com.bytedance.android.live.network.response.c<e>> checkRoom = ((RoomStatApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RoomStatApi.class), RoomStatApi.class, "com.byted.broadcast.lite")).checkRoom(valueOf);
        w.d dVar = new w.d();
        dVar.a = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        Disposable subscribe = timer.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(dVar, callbackWrapper), Consumer.class, "com.byted.broadcast.lite"));
        dVar.a = checkRoom.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(subscribe, callbackWrapper), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(subscribe, callbackWrapper), Consumer.class, "com.byted.broadcast.lite"));
        return true;
    }

    /* compiled from: CheckLiveRoomMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/methodchannel/ablity/CheckLiveRoomMethod$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.h_.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

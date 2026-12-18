package com.bytedance.android.livesdk.livestate;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.network.response.c;
import com.bytedance.android.livesdk.live.api.RoomStatApi;
import com.bytedance.android.livesdk.live.model.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.livestate.ILiveStateChecker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveStateChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/livestate/LiveStateChecker;", "Lcom/bytedance/android/livesdkapi/livestate/ILiveStateChecker;", "()V", "checkAlive", "", "roomId", "", "callback", "Lcom/bytedance/android/livesdkapi/livestate/ILiveStateChecker$Callback;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveStateChecker implements ILiveStateChecker {

    /* compiled from: LiveStateChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/ListResponse;", "Lcom/bytedance/android/livesdk/live/model/RoomStatsModel;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<c<e>> {
        final /* synthetic */ long a;
        final /* synthetic */ ILiveStateChecker.Callback b;

        a(long j, ILiveStateChecker.Callback callback) {
            ILiveStateChecker.Callback callback2 = (ILiveStateChecker.Callback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveStateChecker.Callback.class, "com.byted.broadcast.lite");
            this.a = j;
            this.b = callback2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite"));
        }

        public final void a(c<e> cVar) {
            List<e> list = cVar.b;
            boolean z = false;
            e eVar = null;
            if (list != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    T next = it.next();
                    if (((e) ZeusTransformUtils.preCheckCast(next, e.class, "com.byted.broadcast.lite")).a == this.a) {
                        eVar = next;
                        break;
                    }
                }
                eVar = (e) ZeusTransformUtils.preCheckCast(eVar, e.class, "com.byted.broadcast.lite");
            }
            if (eVar != null && eVar.b) {
                z = true;
            }
            this.b.onSuccess(z);
        }
    }

    /* compiled from: LiveStateChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveStateChecker.Callback a;

        b(ILiveStateChecker.Callback callback) {
            this.a = (ILiveStateChecker.Callback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveStateChecker.Callback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError();
        }
    }

    public LiveStateChecker() {
        com.bytedance.android.live.m.e.a((Class<IService>) ILiveStateChecker.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public void checkAlive(long roomId, ILiveStateChecker.Callback callback) {
        ILiveStateChecker.Callback callback2 = (ILiveStateChecker.Callback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveStateChecker.Callback.class, "com.byted.broadcast.lite");
        l.d(callback2, "callback");
        ((RoomStatApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RoomStatApi.class), RoomStatApi.class, "com.byted.broadcast.lite")).checkRoom(String.valueOf(roomId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(roomId, callback2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(callback2), Consumer.class, "com.byted.broadcast.lite"));
    }
}

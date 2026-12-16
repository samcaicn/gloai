package com.bytedance.android.livesdk.lifecycle;

import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.business.ILiveRoomProvider;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleConsumer;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleInterceptor;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: LifeCycleService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u001f\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0002J(\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\"\b\b\u0000\u0010\u0013*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0002J&\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016J*\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016J)\u0010'\u001a\u00020(\"\u0004\b\u0000\u0010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130)2\u0006\u0010*\u001a\u0002H\u0013H\u0002¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010-\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0016JN\u0010.\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0018\u001a\u00020\u00122\u0018\u00100\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u0001012\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/lifecycle/LifeCycleService;", "Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycle;", "Lcom/bytedance/android/live/base/IService;", "Lcom/bytedance/android/livesdk/lifecycle/ILifeCycleAware;", "()V", "mInterceptors", "", "Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleInterceptor;", "mObservers", "Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleObserver;", "addInterceptor", "", "interceptor", "addObserver", "observer", "checkMainThread", "dumpClassNames", "", "", "T", "", "c", "", "interceptPreEnterRoom", "roomId", "next", "Ljava/lang/Runnable;", "errorHandler", "Lcom/bytedance/android/livesdkapi/lifecycle/ILiveLifecycleConsumer;", "", "onEndSession", "onEnterLiveRoomSuccess", "fragment", "Landroidx/fragment/app/Fragment;", "broadcastId", "provider", "Lcom/bytedance/android/livesdkapi/business/ILiveRoomProvider;", "onInteractionFragmentDestroy", "onShowLiveEnd", "removeInCollection", "", "", "o", "(Ljava/util/Collection;Ljava/lang/Object;)I", "removeInterceptor", "removeObserver", "travelInterceptors", "interceptors", "params", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LifeCycleService implements IService, com.bytedance.android.livesdk.lifecycle.a, ILiveLifecycle {
    private final List<ILiveLifecycleObserver> mObservers = (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite");
    private final List<ILiveLifecycleInterceptor> mInterceptors = (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifeCycleService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "var1", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements ILiveLifecycleConsumer<Throwable> {
        final /* synthetic */ ILiveLifecycleConsumer a;

        b(ILiveLifecycleConsumer iLiveLifecycleConsumer) {
            this.a = (ILiveLifecycleConsumer) ZeusTransformUtils.wrapperContextForParams(iLiveLifecycleConsumer, ILiveLifecycleConsumer.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.accept(th);
        }
    }

    public LifeCycleService() {
        e.a((Class<IService>) com.bytedance.android.livesdk.lifecycle.a.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void access$travelInterceptors(LifeCycleService lifeCycleService, List list, String str, Map map, Runnable runnable, ILiveLifecycleConsumer iLiveLifecycleConsumer) {
        lifeCycleService.travelInterceptors((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), (ILiveLifecycleConsumer) ZeusTransformUtils.wrapperContextForParams(iLiveLifecycleConsumer, ILiveLifecycleConsumer.class, "com.byted.broadcast.lite"));
    }

    public void addObserver(ILiveLifecycleObserver observer) {
        ILiveLifecycleObserver iLiveLifecycleObserver = (ILiveLifecycleObserver) ZeusTransformUtils.wrapperContextForParams(observer, ILiveLifecycleObserver.class, "com.byted.broadcast.lite");
        l.d(iLiveLifecycleObserver, "observer");
        checkMainThread();
        this.mObservers.add(iLiveLifecycleObserver);
        if (!Logger.debug() || this.mObservers.size() <= 10) {
            return;
        }
        Logger.alertErrorInfo("too many observers:" + TextUtils.join((CharSequence) ZeusTransformUtils.preCheckCast(",", CharSequence.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(dumpClassNames((Collection) ZeusTransformUtils.preCheckCast(this.mObservers, Collection.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")));
    }

    public void removeObserver(ILiveLifecycleObserver observer) {
        ILiveLifecycleObserver iLiveLifecycleObserver = (ILiveLifecycleObserver) ZeusTransformUtils.wrapperContextForParams(observer, ILiveLifecycleObserver.class, "com.byted.broadcast.lite");
        l.d(iLiveLifecycleObserver, "observer");
        checkMainThread();
        removeInCollection((Collection) ZeusTransformUtils.preCheckCast(this.mObservers, Collection.class, "com.byted.broadcast.lite"), iLiveLifecycleObserver);
    }

    public void removeInterceptor(ILiveLifecycleInterceptor interceptor) {
        ILiveLifecycleInterceptor iLiveLifecycleInterceptor = (ILiveLifecycleInterceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, ILiveLifecycleInterceptor.class, "com.byted.broadcast.lite");
        l.d(iLiveLifecycleInterceptor, "interceptor");
        removeInCollection((Collection) ZeusTransformUtils.preCheckCast(this.mInterceptors, Collection.class, "com.byted.broadcast.lite"), iLiveLifecycleInterceptor);
    }

    public void addInterceptor(ILiveLifecycleInterceptor interceptor) {
        ILiveLifecycleInterceptor iLiveLifecycleInterceptor = (ILiveLifecycleInterceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, ILiveLifecycleInterceptor.class, "com.byted.broadcast.lite");
        l.d(iLiveLifecycleInterceptor, "interceptor");
        checkMainThread();
        this.mInterceptors.add(iLiveLifecycleInterceptor);
        if (!Logger.debug() || this.mInterceptors.size() <= 10) {
            return;
        }
        Logger.alertErrorInfo("too many observers:" + TextUtils.join((CharSequence) ZeusTransformUtils.preCheckCast(",", CharSequence.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(dumpClassNames((Collection) ZeusTransformUtils.preCheckCast(this.mInterceptors, Collection.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")));
    }

    @Override // com.bytedance.android.livesdk.lifecycle.a
    public void interceptPreEnterRoom(String roomId, Runnable next, ILiveLifecycleConsumer<Throwable> errorHandler) {
        Runnable runnable = (Runnable) ZeusTransformUtils.wrapperContextForParams(next, Runnable.class, "com.byted.broadcast.lite");
        ILiveLifecycleConsumer<Throwable> iLiveLifecycleConsumer = (ILiveLifecycleConsumer) ZeusTransformUtils.wrapperContextForParams(errorHandler, ILiveLifecycleConsumer.class, "com.byted.broadcast.lite");
        l.d(roomId, "roomId");
        l.d(runnable, "next");
        l.d(iLiveLifecycleConsumer, "errorHandler");
        travelInterceptors((List) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(this.mInterceptors, Collection.class, "com.byted.broadcast.lite")), List.class, "com.byted.broadcast.lite"), roomId, null, runnable, iLiveLifecycleConsumer);
    }

    private final void travelInterceptors(List<? extends ILiveLifecycleInterceptor> interceptors, String roomId, Map<String, ? extends Object> params, Runnable next, ILiveLifecycleConsumer<Throwable> errorHandler) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(interceptors, List.class, "com.byted.broadcast.lite");
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        Runnable runnable = (Runnable) ZeusTransformUtils.wrapperContextForParams(next, Runnable.class, "com.byted.broadcast.lite");
        ILiveLifecycleConsumer iLiveLifecycleConsumer = (ILiveLifecycleConsumer) ZeusTransformUtils.wrapperContextForParams(errorHandler, ILiveLifecycleConsumer.class, "com.byted.broadcast.lite");
        ILiveLifecycleInterceptor iLiveLifecycleInterceptor = (ILiveLifecycleInterceptor) ZeusTransformUtils.preCheckCast(s.h(list), ILiveLifecycleInterceptor.class, "com.byted.broadcast.lite");
        List c = s.c((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite"), 1);
        if (iLiveLifecycleInterceptor == null) {
            runnable.run();
        } else {
            iLiveLifecycleInterceptor.interceptLifecycleEvent(ILiveLifecycleInterceptor.Event.PreEnterRoom, roomId, map, (Runnable) ZeusTransformUtils.preCheckCast(new a(this, c, roomId, map, runnable, iLiveLifecycleConsumer), Runnable.class, "com.byted.broadcast.lite"), (ILiveLifecycleConsumer) ZeusTransformUtils.preCheckCast(new b(iLiveLifecycleConsumer), ILiveLifecycleConsumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifeCycleService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ LifeCycleService a;
        final /* synthetic */ List b;
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ Runnable e;
        final /* synthetic */ ILiveLifecycleConsumer f;

        a(LifeCycleService lifeCycleService, List list, String str, Map map, Runnable runnable, ILiveLifecycleConsumer iLiveLifecycleConsumer) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            ILiveLifecycleConsumer iLiveLifecycleConsumer2 = (ILiveLifecycleConsumer) ZeusTransformUtils.wrapperContextForParams(iLiveLifecycleConsumer, ILiveLifecycleConsumer.class, "com.byted.broadcast.lite");
            this.a = lifeCycleService;
            this.b = list2;
            this.c = str;
            this.d = map2;
            this.e = runnable2;
            this.f = iLiveLifecycleConsumer2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LifeCycleService.access$travelInterceptors(this.a, this.b, this.c, this.d, this.e, this.f);
        }
    }

    @Override // com.bytedance.android.livesdk.lifecycle.a
    public void onEnterLiveRoomSuccess(Fragment fragment, String broadcastId, String roomId, ILiveRoomProvider provider) {
        ILiveRoomProvider iLiveRoomProvider = (ILiveRoomProvider) ZeusTransformUtils.wrapperContextForParams(provider, ILiveRoomProvider.class, "com.byted.broadcast.lite");
        l.d(fragment, "fragment");
        l.d(broadcastId, "broadcastId");
        l.d(roomId, "roomId");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(this.mObservers, Collection.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) ZeusTransformUtils.preCheckCast(it.next(), ILiveLifecycleObserver.class, "com.byted.broadcast.lite")).onLifecycleEvent(ILiveLifecycleObserver.Event.EnterLiveRoomSuccess, roomId, ak.a(new n[]{t.a("fragment", fragment), t.a("roomOwnerId", broadcastId), t.a("provider", iLiveRoomProvider)}));
        }
    }

    @Override // com.bytedance.android.livesdk.lifecycle.a
    public void onInteractionFragmentDestroy(String roomId) {
        l.d(roomId, "roomId");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(this.mObservers, Collection.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) ZeusTransformUtils.preCheckCast(it.next(), ILiveLifecycleObserver.class, "com.byted.broadcast.lite")).onLifecycleEvent(ILiveLifecycleObserver.Event.InteractionFragmentDestroy, roomId, ak.a());
        }
    }

    public void onShowLiveEnd(String roomId) {
        l.d(roomId, "roomId");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(this.mObservers, Collection.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) ZeusTransformUtils.preCheckCast(it.next(), ILiveLifecycleObserver.class, "com.byted.broadcast.lite")).onLifecycleEvent(ILiveLifecycleObserver.Event.ShowLiveEnd, roomId, ak.a());
        }
    }

    @Override // com.bytedance.android.livesdk.lifecycle.a
    public void onEndSession(String roomId) {
        l.d(roomId, "roomId");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(this.mObservers, Collection.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((ILiveLifecycleObserver) ZeusTransformUtils.preCheckCast(it.next(), ILiveLifecycleObserver.class, "com.byted.broadcast.lite")).onLifecycleEvent(ILiveLifecycleObserver.Event.EndSession, roomId, ak.a());
        }
    }

    private final void checkMainThread() {
        if ((!l.a(Looper.myLooper(), Looper.getMainLooper())) && Logger.debug()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalThreadStateException("Must call in main thread"), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final <T> List<String> dumpClassNames(Collection<? extends T> c) {
        Collection collection = (Collection) ZeusTransformUtils.wrapperContextForParams(c, Collection.class, "com.byted.broadcast.lite");
        Iterator it = collection.iterator();
        List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(collection.size()), List.class, "com.byted.broadcast.lite");
        while (it.hasNext()) {
            list.add(it.next().getClass().getName());
        }
        return list;
    }

    private final <T> int removeInCollection(Collection<T> c, T o) {
        Iterator it = ((Collection) ZeusTransformUtils.wrapperContextForParams(c, Collection.class, "com.byted.broadcast.lite")).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() == o) {
                it.remove();
                i++;
            }
        }
        return i;
    }
}

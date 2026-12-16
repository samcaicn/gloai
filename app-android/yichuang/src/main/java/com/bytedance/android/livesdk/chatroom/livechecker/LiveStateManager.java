package com.bytedance.android.livesdk.chatroom.livechecker;

import android.os.Message;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.live.api.SaasRoomStatApi;
import com.bytedance.android.livesdk.live.model.h;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.livestate.IDataProvider;
import com.bytedance.android.livesdkapi.livestate.ILiveStateManager;
import com.bytedance.android.livesdkapi.livestate.LiveStateRequest;
import com.bytedance.android.livesdkapi.model.UserLiveStatusModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.u;

/* compiled from: LiveStateManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J!\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u001aH\u0016J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010)\u001a\u00020\tH\u0016J \u0010*\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016J\u0018\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0016J\u0010\u00102\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/livechecker/LiveStateManager;", "Lcom/bytedance/android/livesdkapi/livestate/ILiveStateManager;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "()V", "AUTO_LIVE_INTERVAL", "", "MSG_CODE", "", "TAG", "", "disposable", "Lio/reactivex/disposables/Disposable;", "incCode", "interval", "liveScenePeriod", "", "liveStateApi", "Lcom/bytedance/android/livesdk/live/api/SaasRoomStatApi;", "kotlin.jvm.PlatformType", "liveStatusRefreshTimeMap", "liveStatusUserLiveInfoMap", "Lcom/bytedance/android/livesdkapi/model/UserLiveStatusModel;", "mHandler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "sceneCodeMap", "cancelLoop", "", "key", "checkRoomStatus", "request", "Lcom/bytedance/android/livesdkapi/livestate/LiveStateRequest;", "getRoomIdFromCache", "sceneId", "uid", "(JLjava/lang/String;)Ljava/lang/Long;", "getUserLiveStatusFromCache", "handleMsg", "msg", "Landroid/os/Message;", "removeAllCache", "removeCache", "userId", "runInLoop", "owner", "Landroidx/lifecycle/LifecycleRegistry;", "provider", "Lcom/bytedance/android/livesdkapi/livestate/IDataProvider;", "setCachePeriod", "scene", "time", "startLoop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.livechecker.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveStateManager implements WeakHandler.IHandler, ILiveStateManager {
    public static final LiveStateManager a;
    private static final Map<Long, Map<String, UserLiveStatusModel>> b;
    private static final Map<Long, Map<String, Long>> c;
    private static final Map<Long, Long> d;
    private static final Map<String, Integer> e;
    private static final SaasRoomStatApi f;
    private static Disposable g = null;
    private static final long h;
    private static long i = 0;
    private static final int j;
    private static int k;
    private static final WeakHandler l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001av\u00128\u00126\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0002j\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004`\u0007\u00128\u00126\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00040\u0002j\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0004`\u00070\u00012\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\tH\n¢\u0006\u0002\b\f"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/util/HashMap;", "", "", "", "Lcom/bytedance/android/livesdkapi/model/UserLiveStatusModel;", "Lkotlin/collections/HashMap;", "it", "Lcom/bytedance/android/live/network/response/ListResponse;", "Lcom/bytedance/android/livesdk/live/model/UserLiveStatusResponse;", "kotlin.jvm.PlatformType", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.livechecker.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T, R> implements Function<T, R> {
        final /* synthetic */ List a;
        final /* synthetic */ List b;

        a(List list, List list2) {
            List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            this.a = list3;
            this.b = list4;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.c.class, "com.byted.broadcast.lite"));
        }

        public final n<HashMap<Long, Map<String, UserLiveStatusModel>>, HashMap<Long, Map<String, Long>>> a(com.bytedance.android.live.network.response.c<h> cVar) {
            Object obj;
            List list;
            l.d(cVar, "it");
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            List<h> list2 = cVar.b;
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite");
                Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
                int i = 0;
                for (T t : iterable) {
                    int i2 = i + 1;
                    if (i < 0) {
                        s.b();
                    }
                    ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).longValue();
                    h hVar = new h();
                    hVar.a = ((Number) ZeusTransformUtils.preCheckCast(this.a.get(i), Number.class, "com.byted.broadcast.lite")).longValue();
                    Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
                    int i3 = 0;
                    for (T t2 : iterable2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            s.b();
                        }
                        String str = (String) ZeusTransformUtils.preCheckCast(t2, String.class, "com.byted.broadcast.lite");
                        UserLiveStatusModel userLiveStatusModel = new UserLiveStatusModel();
                        userLiveStatusModel.openUserId = str;
                        userLiveStatusModel.roomId = 0L;
                        userLiveStatusModel.room_id_str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                        ab abVar = ab.a;
                        collection3.add(userLiveStatusModel);
                        i3 = i4;
                    }
                    hVar.b = (List) ZeusTransformUtils.preCheckCast(collection3, List.class, "com.byted.broadcast.lite");
                    ab abVar2 = ab.a;
                    collection2.add(hVar);
                    i = i2;
                }
            } else {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, "com.byted.broadcast.lite")).iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    T next = it.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        s.b();
                    }
                    String str2 = (String) ZeusTransformUtils.preCheckCast(next, String.class, "com.byted.broadcast.lite");
                    Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection4 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                    for (T t3 : iterable3) {
                        List<UserLiveStatusModel> list3 = ((h) ZeusTransformUtils.preCheckCast(t3, h.class, "com.byted.broadcast.lite")).b;
                        l.b(list3, "it.userLiveStatus");
                        Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite");
                        Collection collection5 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                        for (T t4 : iterable4) {
                            Iterator<T> it2 = it;
                            if (l.a(((UserLiveStatusModel) ZeusTransformUtils.preCheckCast(t4, UserLiveStatusModel.class, "com.byted.broadcast.lite")).openUserId, str2)) {
                                collection5.add(t4);
                            }
                            it = it2;
                        }
                        Iterator<T> it3 = it;
                        if (!((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection5, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                            collection4.add(t3);
                        }
                        it = it3;
                    }
                    Iterator<T> it4 = it;
                    if (((List) ZeusTransformUtils.preCheckCast(collection4, List.class, "com.byted.broadcast.lite")).size() <= 0) {
                        UserLiveStatusModel userLiveStatusModel2 = new UserLiveStatusModel();
                        userLiveStatusModel2.openUserId = str2;
                        userLiveStatusModel2.roomId = 0L;
                        userLiveStatusModel2.liveStatus = 0;
                        userLiveStatusModel2.room_id_str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                        ab abVar3 = ab.a;
                        List a = s.a(new n(str2, userLiveStatusModel2));
                        List a2 = s.a(new n(str2, Long.valueOf(System.currentTimeMillis())));
                        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                        Object obj2 = this.a.get(i5);
                        Object obj3 = map.get(obj2);
                        if (obj3 == null) {
                            obj = new HashMap();
                            map.put(obj2, obj);
                        } else {
                            obj = obj3;
                        }
                        ak.a((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(a, Iterable.class, "com.byted.broadcast.lite"));
                        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                        Object obj4 = this.a.get(i5);
                        Object obj5 = map2.get(obj4);
                        if (obj5 == null) {
                            obj5 = new HashMap();
                            map2.put(obj4, obj5);
                        }
                        ak.a((Map) ZeusTransformUtils.preCheckCast(obj5, Map.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite"));
                    } else {
                        Iterator<T> it5 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it5.hasNext()) {
                            h hVar2 = (h) ZeusTransformUtils.preCheckCast(it5.next(), h.class, "com.byted.broadcast.lite");
                            if (hVar2 != null) {
                                List<UserLiveStatusModel> list4 = hVar2.b;
                                List list5 = null;
                                if (list4 != null) {
                                    Iterable iterable5 = (Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, "com.byted.broadcast.lite");
                                    Collection collection6 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable5, 10)), Collection.class, "com.byted.broadcast.lite");
                                    Iterator<T> it6 = iterable5.iterator();
                                    while (it6.hasNext()) {
                                        UserLiveStatusModel userLiveStatusModel3 = (UserLiveStatusModel) ZeusTransformUtils.preCheckCast(it6.next(), UserLiveStatusModel.class, "com.byted.broadcast.lite");
                                        collection6.add(new n(userLiveStatusModel3.openUserId, userLiveStatusModel3));
                                    }
                                    list = (List) ZeusTransformUtils.preCheckCast(collection6, List.class, "com.byted.broadcast.lite");
                                } else {
                                    list = null;
                                }
                                List<UserLiveStatusModel> list6 = hVar2.b;
                                if (list6 != null) {
                                    Iterable iterable6 = (Iterable) ZeusTransformUtils.preCheckCast(list6, Iterable.class, "com.byted.broadcast.lite");
                                    Collection collection7 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable6, 10)), Collection.class, "com.byted.broadcast.lite");
                                    Iterator<T> it7 = iterable6.iterator();
                                    while (it7.hasNext()) {
                                        collection7.add(new n(((UserLiveStatusModel) ZeusTransformUtils.preCheckCast(it7.next(), UserLiveStatusModel.class, "com.byted.broadcast.lite")).openUserId, Long.valueOf(System.currentTimeMillis())));
                                    }
                                    list5 = (List) ZeusTransformUtils.preCheckCast(collection7, List.class, "com.byted.broadcast.lite");
                                }
                                Collection collection8 = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
                                if (!(collection8 == null || collection8.isEmpty())) {
                                    Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                                    Long valueOf = Long.valueOf(hVar2.a);
                                    Object obj6 = map3.get(valueOf);
                                    if (obj6 == null) {
                                        obj6 = new HashMap();
                                        map3.put(valueOf, obj6);
                                    }
                                    ak.a((Map) ZeusTransformUtils.preCheckCast(obj6, Map.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite"));
                                }
                                Collection collection9 = (Collection) ZeusTransformUtils.preCheckCast(list5, Collection.class, "com.byted.broadcast.lite");
                                if (!(collection9 == null || collection9.isEmpty())) {
                                    Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                                    Long valueOf2 = Long.valueOf(hVar2.a);
                                    Object obj7 = map4.get(valueOf2);
                                    if (obj7 == null) {
                                        obj7 = new HashMap();
                                        map4.put(valueOf2, obj7);
                                    }
                                    ak.a((Map) ZeusTransformUtils.preCheckCast(obj7, Map.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(list5, Iterable.class, "com.byted.broadcast.lite"));
                                }
                                ab abVar4 = ab.a;
                            }
                        }
                    }
                    i5 = i6;
                    it = it4;
                }
            }
            return new n<>(hashMap, hashMap2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012÷\u0001\u0010\u0002\u001aò\u0001\u00128\u00126\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0004j\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006`\t\u00128\u00126\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00060\u0004j\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0006`\t \n*x\u00128\u00126\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0004j\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006`\t\u00128\u00126\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00060\u0004j\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0006`\t\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "Ljava/util/HashMap;", "", "", "", "Lcom/bytedance/android/livesdkapi/model/UserLiveStatusModel;", "Lkotlin/collections/HashMap;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.livechecker.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<n<? extends HashMap<Long, Map<String, UserLiveStatusModel>>, ? extends HashMap<Long, Map<String, Long>>>> {
        final /* synthetic */ List a;
        final /* synthetic */ List b;
        final /* synthetic */ LiveStateRequest c;

        b(List list, List list2, LiveStateRequest liveStateRequest) {
            List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            this.a = list3;
            this.b = list4;
            this.c = liveStateRequest;
        }

        public /* synthetic */ void accept(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
        }

        public final void a(n<? extends HashMap<Long, Map<String, UserLiveStatusModel>>, ? extends HashMap<Long, Map<String, Long>>> nVar) {
            int size = ((Collection) ZeusTransformUtils.preCheckCast(this.a, Collection.class, "com.byted.broadcast.lite")).size();
            int i = 0;
            while (i < size) {
                List list = this.a;
                String str = (String) ZeusTransformUtils.preCheckCast((i < 0 || i > s.a(list)) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : list.get(i), String.class, "com.byted.broadcast.lite");
                List list2 = this.b;
                long longValue = ((Number) ZeusTransformUtils.preCheckCast((i < 0 || i > s.a(list2)) ? 0L : list2.get(i), Number.class, "com.byted.broadcast.lite")).longValue();
                Map map = (Map) ZeusTransformUtils.preCheckCast(nVar.a(), Map.class, "com.byted.broadcast.lite");
                Long valueOf = Long.valueOf(longValue);
                Object obj = map.get(valueOf);
                if (obj == null) {
                    obj = new HashMap();
                    map.put(valueOf, obj);
                }
                Object obj2 = ((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite")).get(str);
                Object obj3 = obj2;
                if (obj2 == null) {
                    UserLiveStatusModel userLiveStatusModel = new UserLiveStatusModel();
                    userLiveStatusModel.openUserId = str;
                    userLiveStatusModel.roomId = 0L;
                    userLiveStatusModel.liveStatus = 0;
                    obj3 = userLiveStatusModel;
                }
                UserLiveStatusModel userLiveStatusModel2 = (UserLiveStatusModel) ZeusTransformUtils.preCheckCast(obj3, UserLiveStatusModel.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.core.b.a.e("LiveStateManager", "put: uid = " + str + ", scene = " + longValue + ". roomId = " + userLiveStatusModel2.roomId + "liveStatus = " + userLiveStatusModel2);
                Map a = LiveStateManager.a(LiveStateManager.a);
                Long valueOf2 = Long.valueOf(longValue);
                Object obj4 = a.get(valueOf2);
                if (obj4 == null) {
                    obj4 = new HashMap();
                    a.put(valueOf2, obj4);
                }
                ((Map) ZeusTransformUtils.preCheckCast(obj4, Map.class, "com.byted.broadcast.lite")).put(str, userLiveStatusModel2);
                Map b = LiveStateManager.b(LiveStateManager.a);
                Long valueOf3 = Long.valueOf(longValue);
                Object obj5 = b.get(valueOf3);
                if (obj5 == null) {
                    obj5 = new HashMap();
                    b.put(valueOf3, obj5);
                }
                ((Map) ZeusTransformUtils.preCheckCast(obj5, Map.class, "com.byted.broadcast.lite")).put(str, Long.valueOf(System.currentTimeMillis()));
                i++;
            }
            Function1 callback = this.c.getCallback();
            if (callback != null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.livechecker.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ LiveStateRequest a;

        c(LiveStateRequest liveStateRequest) {
            this.a = liveStateRequest;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Function1 errorCallback;
            com.bytedance.android.live.core.b.a.e("LiveStateManager", th.getMessage());
            LiveStateRequest liveStateRequest = this.a;
            if (liveStateRequest == null || (errorCallback = liveStateRequest.getErrorCallback()) == null) {
                return;
            }
            l.b(th, "it");
        }
    }

    static {
        LiveStateManager liveStateManager = new LiveStateManager();
        a = liveStateManager;
        b = (Map) ZeusTransformUtils.preCheckCast(new HashMap(20), Map.class, "com.byted.broadcast.lite");
        c = (Map) ZeusTransformUtils.preCheckCast(new HashMap(20), Map.class, "com.byted.broadcast.lite");
        d = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        e = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        f = (SaasRoomStatApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(SaasRoomStatApi.class), SaasRoomStatApi.class, "com.byted.broadcast.lite");
        h = h;
        i = h;
        j = 1;
        k = 1;
        l = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(liveStateManager, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
    }

    private LiveStateManager() {
    }

    public static final /* synthetic */ Map a(LiveStateManager liveStateManager) {
        return b;
    }

    public static final /* synthetic */ Map b(LiveStateManager liveStateManager) {
        return c;
    }

    public void handleMsg(Message msg) {
        l.d(msg, "msg");
        int i2 = msg.what;
        int i3 = j;
        if (i2 >= i3) {
            Object obj = msg.obj;
            if (obj == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.livestate.IDataProvider");
            }
            IDataProvider iDataProvider = (IDataProvider) ZeusTransformUtils.preCheckCast(obj, IDataProvider.class, "com.byted.broadcast.lite");
            LiveStateRequest liveRequest = iDataProvider.getLiveRequest();
            a.checkRoomStatus(liveRequest);
            WeakHandler weakHandler = l;
            Message obtain = Message.obtain();
            obtain.what = i3;
            obtain.obj = iDataProvider;
            weakHandler.sendMessageDelayed(obtain, liveRequest.getRequestInterval());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void checkRoomStatus(LiveStateRequest request) {
        Object obj;
        boolean z;
        String str;
        String str2;
        l.d(request, "request");
        List eagerUserIds = request.getEagerUserIds();
        List eagerSceneIds = request.getEagerSceneIds();
        List preloadUserIds = request.getPreloadUserIds();
        List preloadSceneIds = request.getPreloadSceneIds();
        List requestIds = request.getRequestIds();
        List isLiving = request.isLiving();
        long requestNetWorkTimeOut = request.getRequestNetWorkTimeOut();
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(eagerUserIds, Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty())) {
            Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(eagerSceneIds, Collection.class, "com.byted.broadcast.lite");
            if (!(collection2 == null || collection2.isEmpty())) {
                if (eagerUserIds.size() != eagerSceneIds.size()) {
                    com.bytedance.android.live.core.b.a.e("LiveStateManager", "Sizes of userId, sceneId, adTypes and isWhiteAds are not equal, illegal request");
                    return;
                }
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(s.b((Iterable) ZeusTransformUtils.preCheckCast(eagerUserIds, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(eagerSceneIds, Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite");
                if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        n nVar = (n) ZeusTransformUtils.preCheckCast(it.next(), n.class, "com.byted.broadcast.lite");
                        Map<Long, Map<String, Long>> map = c;
                        Object b2 = nVar.b();
                        Object obj2 = map.get(b2);
                        if (obj2 == null) {
                            obj = new HashMap();
                            map.put(b2, obj);
                        } else {
                            obj = obj2;
                        }
                        Object obj3 = ((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite")).get(nVar.a());
                        if (obj3 == null) {
                            obj3 = 0L;
                        }
                        long currentTimeMillis = System.currentTimeMillis() - ((Number) ZeusTransformUtils.preCheckCast(obj3, Number.class, "com.byted.broadcast.lite")).longValue();
                        Long l2 = (Long) ZeusTransformUtils.preCheckCast(d.get(nVar.b()), Long.class, "com.byted.broadcast.lite");
                        if (currentTimeMillis >= (l2 != null ? l2.longValue() : h)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                com.bytedance.android.live.core.b.a.e("LiveStateManager", "need refresh = " + z);
                if (!z) {
                    HashMap hashMap = new HashMap();
                    int size = ((Collection) ZeusTransformUtils.preCheckCast(eagerUserIds, Collection.class, "com.byted.broadcast.lite")).size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Map<Long, Map<String, UserLiveStatusModel>> map2 = b;
                        Object obj4 = eagerSceneIds.get(i2);
                        Object obj5 = map2.get(obj4);
                        if (obj5 == null) {
                            obj5 = new HashMap();
                            map2.put(obj4, obj5);
                        }
                        Object obj6 = ((Map) ZeusTransformUtils.preCheckCast(obj5, Map.class, "com.byted.broadcast.lite")).get(eagerUserIds.get(i2));
                        if (obj6 == null) {
                            obj6 = new UserLiveStatusModel();
                        }
                        UserLiveStatusModel userLiveStatusModel = (UserLiveStatusModel) ZeusTransformUtils.preCheckCast(obj6, UserLiveStatusModel.class, "com.byted.broadcast.lite");
                        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                        Object obj7 = eagerSceneIds.get(i2);
                        Object obj8 = map3.get(obj7);
                        if (obj8 == null) {
                            obj8 = new HashMap();
                            map3.put(obj7, obj8);
                        }
                        ((Map) ZeusTransformUtils.preCheckCast(obj8, Map.class, "com.byted.broadcast.lite")).put(eagerUserIds.get(i2), userLiveStatusModel);
                    }
                    Function1 callback = request.getCallback();
                    if (callback != null) {
                        return;
                    }
                    return;
                }
                if (preloadUserIds != null) {
                    eagerUserIds = s.b((Collection) ZeusTransformUtils.preCheckCast(eagerUserIds, Collection.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(preloadUserIds, Iterable.class, "com.byted.broadcast.lite"));
                }
                List d2 = s.d((Iterable) ZeusTransformUtils.preCheckCast(eagerUserIds, Iterable.class, "com.byted.broadcast.lite"), 20);
                if (preloadSceneIds != null) {
                    eagerSceneIds = s.b((Collection) ZeusTransformUtils.preCheckCast(eagerSceneIds, Collection.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(preloadSceneIds, Iterable.class, "com.byted.broadcast.lite"));
                }
                Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(s.d((Iterable) ZeusTransformUtils.preCheckCast(eagerSceneIds, Iterable.class, "com.byted.broadcast.lite"), 20), Iterable.class, "com.byted.broadcast.lite");
                Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    collection3.add(Long.valueOf(((Number) ZeusTransformUtils.preCheckCast(it2.next(), Number.class, "com.byted.broadcast.lite")).longValue()));
                }
                List list = (List) ZeusTransformUtils.preCheckCast(collection3, List.class, "com.byted.broadcast.lite");
                Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(d2, Iterable.class, "com.byted.broadcast.lite");
                Collection collection4 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable3, 10)), Collection.class, "com.byted.broadcast.lite");
                Iterator it3 = iterable3.iterator();
                while (it3.hasNext()) {
                    collection4.add((String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, "com.byted.broadcast.lite"));
                }
                Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection4, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                if (!it4.hasNext()) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("Empty collection can't be reduced."), Throwable.class, "com.byted.broadcast.lite"));
                }
                Object next = it4.next();
                while (it4.hasNext()) {
                    String str3 = (String) ZeusTransformUtils.preCheckCast(it4.next(), String.class, "com.byted.broadcast.lite");
                    next = ((String) ZeusTransformUtils.preCheckCast(next, String.class, "com.byted.broadcast.lite")) + ',' + str3;
                }
                String str4 = (String) ZeusTransformUtils.preCheckCast(next, String.class, "com.byted.broadcast.lite");
                Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection5 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable4, 10)), Collection.class, "com.byted.broadcast.lite");
                Iterator it5 = iterable4.iterator();
                while (it5.hasNext()) {
                    collection5.add(String.valueOf(((Number) ZeusTransformUtils.preCheckCast(it5.next(), Number.class, "com.byted.broadcast.lite")).longValue()));
                }
                Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection5, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                if (!it6.hasNext()) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("Empty collection can't be reduced."), Throwable.class, "com.byted.broadcast.lite"));
                }
                Object next2 = it6.next();
                while (it6.hasNext()) {
                    String str5 = (String) ZeusTransformUtils.preCheckCast(it6.next(), String.class, "com.byted.broadcast.lite");
                    next2 = ((String) ZeusTransformUtils.preCheckCast(next2, String.class, "com.byted.broadcast.lite")) + ',' + str5;
                }
                String str6 = (String) ZeusTransformUtils.preCheckCast(next2, String.class, "com.byted.broadcast.lite");
                Collection collection6 = (Collection) ZeusTransformUtils.preCheckCast(requestIds, Collection.class, "com.byted.broadcast.lite");
                String str7 = "";
                if (collection6 == null || collection6.isEmpty()) {
                    str = "";
                } else if (requestIds != null) {
                    Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(requestIds, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    if (!it7.hasNext()) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("Empty collection can't be reduced."), Throwable.class, "com.byted.broadcast.lite"));
                    }
                    Object next3 = it7.next();
                    while (it7.hasNext()) {
                        String str8 = (String) ZeusTransformUtils.preCheckCast(it7.next(), String.class, "com.byted.broadcast.lite");
                        next3 = ((String) ZeusTransformUtils.preCheckCast(next3, String.class, "com.byted.broadcast.lite")) + ',' + str8;
                    }
                    str = (String) ZeusTransformUtils.preCheckCast(next3, String.class, "com.byted.broadcast.lite");
                } else {
                    str = null;
                }
                Collection collection7 = (Collection) ZeusTransformUtils.preCheckCast(isLiving, Collection.class, "com.byted.broadcast.lite");
                if (!(collection7 == null || collection7.isEmpty())) {
                    if (isLiving != null) {
                        Iterable iterable5 = (Iterable) ZeusTransformUtils.preCheckCast(isLiving, Iterable.class, "com.byted.broadcast.lite");
                        Collection collection8 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable5, 10)), Collection.class, "com.byted.broadcast.lite");
                        Iterator it8 = iterable5.iterator();
                        while (it8.hasNext()) {
                            collection8.add(String.valueOf(((Number) ZeusTransformUtils.preCheckCast(it8.next(), Number.class, "com.byted.broadcast.lite")).intValue()));
                        }
                        Iterator it9 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection8, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                        if (!it9.hasNext()) {
                            throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("Empty collection can't be reduced."), Throwable.class, "com.byted.broadcast.lite"));
                        }
                        Object next4 = it9.next();
                        while (it9.hasNext()) {
                            String str9 = (String) ZeusTransformUtils.preCheckCast(it9.next(), String.class, "com.byted.broadcast.lite");
                            next4 = ((String) ZeusTransformUtils.preCheckCast(next4, String.class, "com.byted.broadcast.lite")) + ',' + str9;
                        }
                        str2 = (String) ZeusTransformUtils.preCheckCast(next4, String.class, "com.byted.broadcast.lite");
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        str7 = str2;
                    }
                }
                g = f.checkRoomLive(str4, str6, str, str7).map((Function) ZeusTransformUtils.preCheckCast(new a(list, d2), Function.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).timeout(requestNetWorkTimeOut, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(d2, list, request), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(request), Consumer.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        com.bytedance.android.live.core.b.a.e("LiveStateManager", "userId/scene/adType/isWhiteAd should not be null.");
    }

    public void removeCache(long sceneId, String userId) {
        Map map;
        Map map2;
        l.d(userId, "userId");
        Map<Long, Map<String, UserLiveStatusModel>> map3 = b;
        if (map3 != null && (map2 = (Map) ZeusTransformUtils.preCheckCast(map3.get(Long.valueOf(sceneId)), Map.class, "com.byted.broadcast.lite")) != null) {
        }
        Map<Long, Map<String, Long>> map4 = c;
        if (map4 == null || (map = (Map) ZeusTransformUtils.preCheckCast(map4.get(Long.valueOf(sceneId)), Map.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
    }

    public void removeAllCache() {
        b.clear();
        c.clear();
    }

    public Long getRoomIdFromCache(long sceneId, String uid) {
        UserLiveStatusModel userLiveStatusModel;
        Map map = (Map) ZeusTransformUtils.preCheckCast(b.get(Long.valueOf(sceneId)), Map.class, "com.byted.broadcast.lite");
        if (map == null || (userLiveStatusModel = (UserLiveStatusModel) ZeusTransformUtils.preCheckCast(map.get(uid), UserLiveStatusModel.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return Long.valueOf(userLiveStatusModel.roomId);
    }

    public void runInLoop(final String key, LifecycleRegistry owner, IDataProvider provider) {
        final IDataProvider iDataProvider = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(provider, IDataProvider.class, "com.byted.broadcast.lite");
        l.d(key, "key");
        l.d(owner, "owner");
        l.d(iDataProvider, "provider");
        Map<String, Integer> map = e;
        if (!map.containsKey(key)) {
            int i2 = k;
            k = i2 + 1;
            map.put(key, Integer.valueOf(i2));
        }
        owner.addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(new GenericLifecycleObserver(key, iDataProvider) { // from class: com.bytedance.android.livesdk.chatroom.livechecker.LiveStateManager$runInLoop$1
            final /* synthetic */ String a;
            final /* synthetic */ IDataProvider b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
            }

            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(source, LifecycleOwner.class, "com.byted.broadcast.lite");
                if (event == Lifecycle.Event.ON_PAUSE) {
                    if (lifecycleOwner != null) {
                        LiveStateManager.a.cancelLoop(this.a);
                    }
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    LiveStateManager.a.a((IDataProvider) ZeusTransformUtils.wrapperContextForParams(this.b, IDataProvider.class, "com.byted.broadcast.lite"));
                }
            }
        }, LifecycleObserver.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IDataProvider iDataProvider) {
        IDataProvider iDataProvider2 = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
        WeakHandler weakHandler = l;
        Message obtain = Message.obtain();
        obtain.what = j;
        obtain.obj = iDataProvider2;
        weakHandler.sendMessageDelayed(obtain, iDataProvider2.getLiveRequest().getRequestInterval());
    }

    public void cancelLoop(String key) {
        l.d(key, "key");
        WeakHandler weakHandler = l;
        Map<String, Integer> map = e;
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(map.get(key), Integer.class, "com.byted.broadcast.lite");
        weakHandler.removeMessages(num != null ? num.intValue() : j);
        map.remove(key);
        Disposable disposable = g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public void setCachePeriod(long scene, long time) {
        d.put(Long.valueOf(scene), Long.valueOf(time));
    }

    public UserLiveStatusModel getUserLiveStatusFromCache(long sceneId, String uid) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(b.get(Long.valueOf(sceneId)), Map.class, "com.byted.broadcast.lite");
        if (map != null) {
            return (UserLiveStatusModel) ZeusTransformUtils.preCheckCast(map.get(uid), UserLiveStatusModel.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void removeCache(long sceneId) {
        Map map;
        Map map2;
        Map<Long, Map<String, UserLiveStatusModel>> map3 = b;
        if (map3 != null && (map2 = (Map) ZeusTransformUtils.preCheckCast(map3.get(Long.valueOf(sceneId)), Map.class, "com.byted.broadcast.lite")) != null) {
            map2.clear();
        }
        Map<Long, Map<String, Long>> map4 = c;
        if (map4 == null || (map = (Map) ZeusTransformUtils.preCheckCast(map4.get(Long.valueOf(sceneId)), Map.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        map.clear();
    }
}

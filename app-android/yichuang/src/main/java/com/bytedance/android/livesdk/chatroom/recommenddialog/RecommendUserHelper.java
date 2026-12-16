package com.bytedance.android.livesdk.chatroom.recommenddialog;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dl;
import com.bytedance.android.livesdk.message.model.dm;
import com.bytedance.android.livesdk.official.feed.d;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.m;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: RecommendUserHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J(\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0011\u001a\u00020\rH\u0007J\"\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002J \u0010\u0018\u001a\u0004\u0018\u00010\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001a\u001a\u00020\rH\u0007J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0017H\u0002¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/recommenddialog/RecommendUserHelper;", "", "()V", "fetchBeanFromMessage", "Lio/reactivex/Observable;", "", "Lcom/bytedance/android/livesdk/official/feed/RecommendItemBean;", "recommendUserMessage", "Lcom/bytedance/android/livesdk/message/model/RecommendUserMessage;", "fetchRoomIdData", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/LiveRoomIDData;", "ids", "", "aliveScene", "follow", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "anchorId", "getIdStrFromMessage", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "users", "", "Lcom/bytedance/android/livesdk/message/model/RcmUser;", "getUserPosition", "itemList", "userId", "resolveRcmUserToBean", "rcmUser", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.recommenddialog.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RecommendUserHelper {
    public static final RecommendUserHelper a = new RecommendUserHelper();

    /* compiled from: RecommendUserHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/official/feed/RecommendItemBean;", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/LiveRoomIDData;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.recommenddialog.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<T, R> {
        final /* synthetic */ dm a;
        final /* synthetic */ List b;

        a(dm dmVar, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = dmVar;
            this.b = list2;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final List<com.bytedance.android.livesdk.official.feed.d> a(d<LiveRoomIDData> dVar) {
            Long l;
            Map<String, Long> map;
            Map<String, Long> map2;
            l.d(dVar, "it");
            StringBuilder sb = new StringBuilder();
            sb.append("fetchBeanFromMessage->fetchBeanFromMessage ");
            LiveRoomIDData liveRoomIDData = (LiveRoomIDData) ZeusTransformUtils.preCheckCast(dVar.data, LiveRoomIDData.class, "com.byted.broadcast.lite");
            sb.append((liveRoomIDData == null || (map2 = liveRoomIDData.roomIds) == null) ? null : map2.toString());
            Logger.i("RecommendUserHelper", sb.toString());
            List<dl> list = this.a.b;
            if (list != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    dl dlVar = (dl) ZeusTransformUtils.preCheckCast(it.next(), dl.class, "com.byted.broadcast.lite");
                    RecommendUserHelper recommendUserHelper = RecommendUserHelper.a;
                    l.b(dlVar, "rcmUser");
                    com.bytedance.android.livesdk.official.feed.d a = recommendUserHelper.a(dlVar);
                    LiveRoomIDData liveRoomIDData2 = (LiveRoomIDData) ZeusTransformUtils.preCheckCast(dVar.data, LiveRoomIDData.class, "com.byted.broadcast.lite");
                    if (liveRoomIDData2 == null || (map = liveRoomIDData2.roomIds) == null) {
                        l = null;
                    } else {
                        User user = a.c;
                        l.b(user, "recommendItemBean.user");
                        l = (Long) ZeusTransformUtils.preCheckCast(map.get(user.getId()), Long.class, "com.byted.broadcast.lite");
                    }
                    Room room = new Room();
                    room.setId(l != null ? l.longValue() : 0L);
                    a.b = room;
                    a.a = l != null ? 1L : 2L;
                    this.b.add(a);
                }
            }
            return this.b;
        }
    }

    private RecommendUserHelper() {
    }

    @JvmStatic
    public static final Observable<List<com.bytedance.android.livesdk.official.feed.d>> a(dm dmVar) {
        l.d(dmVar, "recommendUserMessage");
        return a.a(dmVar.i, dmVar.h).map((Function) ZeusTransformUtils.preCheckCast(new a(dmVar, (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite")), Function.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    @JvmStatic
    public static final com.bytedance.android.livesdk.official.feed.d a(List<com.bytedance.android.livesdk.official.feed.d> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "itemList");
        l.d(str, "userId");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            User user = ((com.bytedance.android.livesdk.official.feed.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.official.feed.d.class, "com.byted.broadcast.lite")).c;
            if (l.a(user != null ? user.getId() : null, str)) {
                collection.add(obj);
            }
        }
        return (com.bytedance.android.livesdk.official.feed.d) ZeusTransformUtils.preCheckCast(((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).get(0), com.bytedance.android.livesdk.official.feed.d.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final Observable<FollowPair> a(String str) {
        l.d(str, "anchorId");
        Observable<FollowPair> a2 = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((b.a) ZeusTransformUtils.preCheckCast(m.a().a(str), b.a.class, "com.byted.broadcast.lite")).c());
        l.b(a2, "ServiceManager.getServic…UserId(anchorId).build())");
        return a2;
    }

    private final Observable<d<LiveRoomIDData>> a(String str, String str2) {
        if (str != null) {
            RoomRetrofitApi roomRetrofitApi = (RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite");
            if (str2 == null) {
                str2 = "";
            }
            Observable<d<LiveRoomIDData>> liveRoomId = roomRetrofitApi.getLiveRoomId(str, str2, false);
            l.b(liveRoomId, "LiveInternalService.inst… aliveScene ?: \"\", false)");
            return liveRoomId;
        }
        Observable<d<LiveRoomIDData>> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(b.a, ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        l.b(create, "Observable.create(Observ…t.onComplete()\n        })");
        return create;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendUserHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012 \u0010\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/LiveRoomIDData;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.recommenddialog.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements ObservableOnSubscribe<d<LiveRoomIDData>> {
        public static final b a = new b();

        b() {
        }

        public final void subscribe(ObservableEmitter<d<LiveRoomIDData>> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "it");
            observableEmitter2.onNext(new d());
            observableEmitter2.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.bytedance.android.livesdk.official.feed.d a(dl dlVar) {
        User user = (User) ZeusTransformUtils.preCheckCast(h.k().a().fromJson(dlVar.a, User.class), User.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.official.feed.d dVar = new com.bytedance.android.livesdk.official.feed.d();
        dVar.c = user;
        dVar.d = new d.a(dlVar.b, dlVar.c, dlVar.d, dlVar.e);
        return dVar;
    }
}

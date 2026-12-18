package com.bytedance.android.livesdk.live.data;

import android.util.Pair;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DrawRoomListModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fJ\u0016\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0002JX\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0004\u0012\u00020\u00120\u00100\u00042\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0007Jb\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0004\u0012\u00020\u00120\u00100\u00042\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\tJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011H\u0002¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/live/data/DrawRoomListModel;", "", "()V", "collectUnreadRequest", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "roomId", "", "anchorId", "", "unreadExtra", "roomIds", "", "getObjectsStr", "objects", "getRoomList", "Landroid/util/Pair;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "maxTime", "reqFrom", IHostAction.BUNDLE_URL, "adOffset", "", "isDraw", "enterSource", "handleRoomParams", "", "item", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.live.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawRoomListModel {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawRoomListModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00010\u00012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u00050\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "response", "Lcom/bytedance/android/live/network/response/BaseListResponse;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T, R> implements Function<T, R> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.a_.class, "com.byted.broadcast.lite"));
        }

        public final Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> a(com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a> aVar) {
            l.d(aVar, "response");
            ArrayList arrayList = new ArrayList();
            List<FeedItem> list = aVar.b;
            if (list != null) {
                arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
            }
            return Pair.create(arrayList, aVar.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawRoomListModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012^\u0010\u0002\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007 \u0006*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Pair<List<? extends FeedItem>, com.bytedance.android.live.base.model.feed.a>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
        }

        public final void a(Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> pair) {
            if ((pair != null ? (List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite") : null) == null || ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).isEmpty() || pair.second == null) {
                return;
            }
            Object obj = pair.second;
            l.b(obj, "pair.second");
            JsonObject a = ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).a();
            if (a != null) {
                Object obj2 = pair.first;
                l.b(obj2, "pair.first");
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(obj2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                    feedItem.logPb = a.toString();
                    DrawRoomListModel.this.a(feedItem);
                }
            }
        }
    }

    /* compiled from: DrawRoomListModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00010\u00012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u00050\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "response", "Lcom/bytedance/android/live/network/response/BaseListResponse;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T, R> implements Function<T, R> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.a_.class, "com.byted.broadcast.lite"));
        }

        public final Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> a(com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a> aVar) {
            l.d(aVar, "response");
            ArrayList arrayList = new ArrayList();
            List<FeedItem> list = aVar.b;
            if (list != null) {
                arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
            }
            return Pair.create(arrayList, aVar.c);
        }
    }

    /* compiled from: DrawRoomListModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012^\u0010\u0002\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007 \u0006*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Pair<List<? extends FeedItem>, com.bytedance.android.live.base.model.feed.a>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
        }

        public final void a(Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> pair) {
            if ((pair != null ? (List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite") : null) == null || ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).isEmpty() || pair.second == null) {
                return;
            }
            Object obj = pair.second;
            l.b(obj, "pair.second");
            JsonObject a = ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).a();
            if (a != null) {
                Object obj2 = pair.first;
                l.b(obj2, "pair.first");
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(obj2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                    feedItem.logPb = a.toString();
                    DrawRoomListModel.this.a(feedItem);
                }
            }
        }
    }

    public final Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> a(long j, String str, long j2, String str2, String str3, int i, long j3) {
        String str4;
        Map a2;
        String str5;
        Map a3;
        l.d(str, "reqFrom");
        l.d(str2, "anchorId");
        l.d(str3, IHostAction.BUNDLE_URL);
        i a4 = h.a().a(s.class);
        String str6 = "";
        if (a4 == null || (a3 = a4.a()) == null || (str4 = (String) ZeusTransformUtils.preCheckCast(a3.get("enter_from_merge"), String.class, "com.byted.broadcast.lite")) == null) {
            str4 = "";
        }
        if (a4 != null && (a2 = a4.a()) != null && (str5 = (String) ZeusTransformUtils.preCheckCast(a2.get("enter_method"), String.class, "com.byted.broadcast.lite")) != null) {
            str6 = str5;
        }
        Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> doOnNext = ((FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite")).feed(str3, j, str, j3, j2, str2, str4 + '-' + str6, i).map((Function) ZeusTransformUtils.preCheckCast(a.a, Function.class, "com.byted.broadcast.lite")).doOnNext((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        l.b(doOnNext, "LiveInternalService.inst…      }\n                }");
        return doOnNext;
    }

    public final Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> a(long j, String str, long j2, String str2, String str3, int i, long j3, String str4) {
        l.d(str, "reqFrom");
        l.d(str2, "anchorId");
        l.d(str3, IHostAction.BUNDLE_URL);
        l.d(str4, "enterSource");
        Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> doOnNext = ((FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite")).feed(str3, j, str, j3, j2, str2, str4, i).map((Function) ZeusTransformUtils.preCheckCast(c.a, Function.class, "com.byted.broadcast.lite")).doOnNext((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        l.b(doOnNext, "LiveInternalService.inst…          }\n            }");
        return doOnNext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FeedItem feedItem) {
        boolean z = true;
        if (feedItem.type != 1 && feedItem.type != 2 && feedItem.type != 14) {
            z = false;
        }
        if (z && ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
            com.bytedance.android.live.base.model.d dVar = feedItem.item;
            if (dVar == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
            }
            Room room = (Room) ZeusTransformUtils.preCheckCast(dVar, Room.class, "com.byted.broadcast.lite");
            room.setLog_pb(feedItem.logPb);
            User owner = room.getOwner();
            if (owner != null) {
                owner.setLogPb(feedItem.logPb);
            }
            room.setRequestId(feedItem.resId);
            room.isFromRecommendCard = feedItem.isRecommendCard;
            room.liveReason = feedItem.liveReason;
            room.adRawString = feedItem.adRawString;
            PangleAdLogger.a.a().a(room.getId(), feedItem.type);
        }
    }
}

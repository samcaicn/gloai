package com.bytedance.android.livesdk.feed.openui.manager;

import android.content.Context;
import android.util.Pair;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.uikit.base.ConfigDistribution;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.constant.CardStyle;
import com.bytedance.android.livesdkapi.feed.manager.ILiveListCardCallback;
import com.bytedance.android.livesdkapi.feed.manager.ILiveListManager;
import com.bytedance.android.livesdkapi.feed.model.OpenFeedParams;
import com.bytedance.android.livesdkapi.feed.ui.ILiveCardView;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.m;

/* compiled from: LiveListManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0017¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/manager/LiveListManager;", "Lcom/bytedance/android/livesdkapi/feed/manager/ILiveListManager;", "()V", "requestAndGetView", "", "context", "Landroid/content/Context;", "openFeedParams", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "callback", "Lcom/bytedance/android/livesdkapi/feed/manager/ILiveListCardCallback;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveListManager implements ILiveListManager {
    public static final LiveListManager a = new LiveListManager();

    /* compiled from: LiveListManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "list", "", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<List<ILiveCardView>> {
        final /* synthetic */ ILiveListCardCallback a;

        a(ILiveListCardCallback iLiveListCardCallback) {
            this.a = (ILiveListCardCallback) ZeusTransformUtils.wrapperContextForParams(iLiveListCardCallback, ILiveListCardCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<ILiveCardView> list) {
            this.a.onReceive((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveListManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "error", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveListCardCallback a;

        b(ILiveListCardCallback iLiveListCardCallback) {
            this.a = (ILiveListCardCallback) ZeusTransformUtils.wrapperContextForParams(iLiveListCardCallback, ILiveListCardCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveListManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "list", "", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<List<ILiveCardView>> {
        final /* synthetic */ ILiveListCardCallback a;

        c(ILiveListCardCallback iLiveListCardCallback) {
            this.a = (ILiveListCardCallback) ZeusTransformUtils.wrapperContextForParams(iLiveListCardCallback, ILiveListCardCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<ILiveCardView> list) {
            this.a.onReceive((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveListManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "error", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.b.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveListCardCallback a;

        d(ILiveListCardCallback iLiveListCardCallback) {
            this.a = (ILiveListCardCallback) ZeusTransformUtils.wrapperContextForParams(iLiveListCardCallback, ILiveListCardCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.onError(th);
        }
    }

    /* compiled from: LiveListManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aZ\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004*,\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00010\u00012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u00050\u0007H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "Landroid/util/Pair;", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "response", "Lcom/bytedance/android/live/network/response/BaseListResponse;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.b.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T, R> implements Function<T, R> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.a_.class, "com.byted.broadcast.lite"));
        }

        public final Pair<List<Room>, com.bytedance.android.live.base.model.feed.a> a(com.bytedance.android.live.network.response.a<FeedItem, com.bytedance.android.live.base.model.feed.a> aVar) {
            JsonObject a2;
            l.d(aVar, "response");
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            List<FeedItem> list2 = aVar.b;
            if (list2 != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                    Room room = feedItem.data;
                    if (room != null) {
                        room.setRequestId(feedItem.resId);
                        com.bytedance.android.live.base.model.feed.a aVar2 = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
                        room.setLog_pb((aVar2 == null || (a2 = aVar2.a()) == null) ? null : a2.toString());
                        list.add(room);
                    }
                }
            }
            return Pair.create(list, aVar.c);
        }
    }

    /* compiled from: LiveListManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012.\u0010\u0003\u001a*\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0007*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b0\u0004H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveCardView;", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.b.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T, R> implements Function<T, R> {
        final /* synthetic */ OpenFeedParams a;
        final /* synthetic */ Context b;
        final /* synthetic */ w.d c;

        f(OpenFeedParams openFeedParams, Context context, w.d dVar) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = openFeedParams;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
            this.c = dVar;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List<com.bytedance.android.livesdkapi.feed.ui.ILiveCardView> a(android.util.Pair<java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room>, com.bytedance.android.live.base.model.feed.a> r11) {
            /*
                r10 = this;
                java.lang.String r0 = "pair"
                kotlin.jvm.internal.l.d(r11, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.lang.Class<java.util.List> r1 = java.util.List.class
                java.lang.String r2 = "com.byted.broadcast.lite"
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r11 = r11.first
                java.lang.Class<java.util.List> r1 = java.util.List.class
                java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r1, r2)
                java.util.List r11 = (java.util.List) r11
                if (r11 == 0) goto Lac
                java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
                java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r1, r2)
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.Iterator r11 = r11.iterator()
            L2c:
                boolean r1 = r11.hasNext()
                if (r1 == 0) goto Lac
                java.lang.Object r1 = r11.next()
                java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r3 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
                com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
                com.bytedance.android.livesdkapi.feed.model.OpenFeedParams r3 = r10.a
                com.bytedance.android.livesdkapi.feed.constant.CardStyle r3 = r3.getCardStyle()
                if (r3 != 0) goto L47
                goto L55
            L47:
                int[] r4 = com.bytedance.android.livesdk.feed.openui.manager.b.c
                int r3 = r3.ordinal()
                r3 = r4[r3]
                r4 = 1
                if (r3 == r4) goto L6c
                r4 = 2
                if (r3 == r4) goto L57
            L55:
                r3 = 0
                goto L80
            L57:
                com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView r3 = new com.bytedance.android.livesdk.feed.openui.view.TTLargeLiveCardView
                android.content.Context r5 = r10.b
                r6 = 0
                r7 = 0
                r8 = 6
                r9 = 0
                r4 = r3
                r4.<init>(r5, r6, r7, r8, r9)
                java.lang.Class<com.bytedance.android.livesdkapi.feed.ui.ILiveCardView> r4 = com.bytedance.android.livesdkapi.feed.ui.ILiveCardView.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
                com.bytedance.android.livesdkapi.feed.ui.ILiveCardView r3 = (com.bytedance.android.livesdkapi.feed.ui.ILiveCardView) r3
                goto L80
            L6c:
                com.bytedance.android.livesdk.feed.openui.view.HSLargeLiveCardView r3 = new com.bytedance.android.livesdk.feed.openui.view.HSLargeLiveCardView
                android.content.Context r5 = r10.b
                r6 = 0
                r7 = 0
                r8 = 6
                r9 = 0
                r4 = r3
                r4.<init>(r5, r6, r7, r8, r9)
                java.lang.Class<com.bytedance.android.livesdkapi.feed.ui.ILiveCardView> r4 = com.bytedance.android.livesdkapi.feed.ui.ILiveCardView.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
                com.bytedance.android.livesdkapi.feed.ui.ILiveCardView r3 = (com.bytedance.android.livesdkapi.feed.ui.ILiveCardView) r3
            L80:
                if (r3 == 0) goto L2c
                kotlin.jvm.internal.w$d r4 = r10.c
                java.lang.Object r4 = r4.a
                java.lang.Class<java.lang.String> r5 = java.lang.String.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r2)
                java.lang.String r4 = (java.lang.String) r4
                com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig r5 = new com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig
                com.bytedance.android.livesdkapi.feed.model.OpenFeedParams r6 = r10.a
                boolean r6 = r6.getEnableOperationLabel()
                com.bytedance.android.livesdkapi.feed.model.OpenFeedParams r7 = r10.a
                boolean r7 = r7.getEnableContentLabel()
                com.bytedance.android.livesdkapi.feed.model.OpenFeedParams r8 = r10.a
                boolean r8 = r8.getEnableCategoryLabel()
                r5.<init>(r6, r7, r8)
                r3.bindRoom(r1, r4, r5)
                r0.add(r3)
                goto L2c
            Lac:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.manager.LiveListManager.f.a(android.util.Pair):java.util.List");
        }
    }

    private LiveListManager() {
    }

    public void requestAndGetView(Context context, OpenFeedParams openFeedParams, ILiveListCardCallback callback) {
        y yVar;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILiveListCardCallback iLiveListCardCallback = (ILiveListCardCallback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveListCardCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(openFeedParams, "openFeedParams");
        l.d(iLiveListCardCallback, "callback");
        w.d dVar = new w.d();
        String str = "";
        dVar.a = "";
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        int i = com.bytedance.android.livesdk.feed.openui.manager.b.a[openFeedParams.getFeedType().ordinal()];
        if (i == 1) {
            dVar.a = "homepage_follow";
            map.put("content_type", 3);
        } else if (i == 2) {
            dVar.a = "homepage_hot";
            map.put("content_type", 0);
        }
        CardStyle cardStyle = openFeedParams.getCardStyle();
        if (cardStyle != null) {
            int i2 = com.bytedance.android.livesdk.feed.openui.manager.b.b[cardStyle.ordinal()];
            if (i2 == 1) {
                map.put("style", Integer.valueOf(FeedApi.a.a.a()));
                str = "live_window";
            } else if (i2 == 2) {
                map.put("style", Integer.valueOf(FeedApi.a.b.a()));
                str = "drawer_cover";
            }
        }
        Integer cardCount = openFeedParams.getCardCount();
        if (cardCount != null) {
            map.put("count", Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(cardCount, Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        String str2 = ((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite")) + '-' + str;
        if (openFeedParams.getCardStyle() == CardStyle.PREVIEW_CARD_H && !ConfigDistribution.a.a()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (openFeedParams.getCardStyle() == CardStyle.PREVIEW_CARD_X && !ConfigDistribution.a.b()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new m("暂未支持"), Throwable.class, "com.byted.broadcast.lite"));
        }
        Observable map2 = ((FeedApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FeedApi.class), FeedApi.class, "com.byted.broadcast.lite")).feed(com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper.a((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"), str, openFeedParams.getFeedType()), 0L, "feed_refresh", str2, map).map((Function) ZeusTransformUtils.preCheckCast(e.a, Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).map((Function) ZeusTransformUtils.preCheckCast(new f(openFeedParams, context2, dVar), Function.class, "com.byted.broadcast.lite"));
        Observable subscribeOn = map2 != null ? map2.subscribeOn(AndroidSchedulers.mainThread()) : null;
        if (!ZeusTransformUtils.instanceOf(context2, LifecycleOwner.class)) {
            if (subscribeOn != null) {
                subscribeOn.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(iLiveListCardCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(iLiveListCardCallback), Consumer.class, "com.byted.broadcast.lite"));
            }
        } else {
            if (subscribeOn == null || (yVar = (y) ZeusTransformUtils.preCheckCast(subscribeOn.as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(context2, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            yVar.a((Consumer) ZeusTransformUtils.preCheckCast(new a(iLiveListCardCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(iLiveListCardCallback), Consumer.class, "com.byted.broadcast.lite"));
        }
    }
}

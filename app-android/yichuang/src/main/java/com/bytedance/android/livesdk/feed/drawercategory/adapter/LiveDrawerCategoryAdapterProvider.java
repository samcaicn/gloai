package com.bytedance.android.livesdk.feed.drawercategory.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.callback.ILiveDrawerFeedTabCallback;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.drawercategory.viewholder.DrawerFollowViewHolder;
import com.bytedance.android.livesdk.feed.drawercategory.viewholder.DrawerPlaceHolderViewHolder;
import com.bytedance.android.livesdk.feed.l;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListDataSource;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: LiveDrawerCategoryAdapterProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010 \u001a\u00020!J\u0018\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0004\u0012\u00020%\u0018\u00010#H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\u0012\u0010(\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u0012\u0010+\u001a\u00020%2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J0\u0010,\u001a\u00020%2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010-\u001a\u00020%H\u0002J0\u0010.\u001a\u00020%2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u00020%H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0004R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/adapter/LiveDrawerCategoryAdapterProvider;", "", "feedLiveFragment", "Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;", "(Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;)V", "dataSource", "Lcom/bytedance/android/livesdkapi/feed/ILiveRoomListDataSource;", "getDataSource", "()Lcom/bytedance/android/livesdkapi/feed/ILiveRoomListDataSource;", "setDataSource", "(Lcom/bytedance/android/livesdkapi/feed/ILiveRoomListDataSource;)V", "dislikeRepository", "Lcom/bytedance/android/livesdk/feed/dislike/ItemDislikeRepository;", "getDislikeRepository", "()Lcom/bytedance/android/livesdk/feed/dislike/ItemDislikeRepository;", "setDislikeRepository", "(Lcom/bytedance/android/livesdk/feed/dislike/ItemDislikeRepository;)V", "feedDataManager", "Lcom/bytedance/android/livesdk/feed/datamanager/IFeedDataManager;", "getFeedDataManager", "()Lcom/bytedance/android/livesdk/feed/datamanager/IFeedDataManager;", "setFeedDataManager", "(Lcom/bytedance/android/livesdk/feed/datamanager/IFeedDataManager;)V", "getFeedLiveFragment", "()Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;", "setFeedLiveFragment", "feedTabRepository", "Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;", "getFeedTabRepository", "()Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;", "setFeedTabRepository", "(Lcom/bytedance/android/livesdk/feed/repository/IFeedTabRepository;)V", "get", "Lcom/bytedance/android/livesdk/feed/drawercategory/adapter/LiveDrawerCategoryAdapter;", "getViewHolderFactory", "", "", "Lcom/bytedance/android/live/core/viewholder/IViewHolderFactory;", "provideDrawerFeedFollowFactory", "provideDrawerFeedNoticeFactory", "provideFeedBannerFactory", "schemaHook", "Lcom/bytedance/android/livesdk/feed/ISchemaHook;", "provideFeedLivePlaceHolder", "provideFeedLiveSmallFactory", "provideFollowFeedVHFactory", "provideHotsoonLiveAdFactory", "provideLiveGapFactory", "provideLiveRankFactory", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDrawerCategoryAdapterProvider {
    private com.bytedance.android.livesdk.feed.c.b a;
    private com.bytedance.android.livesdk.feed.repository.a b;
    private ILiveRoomListDataSource c;
    private com.bytedance.android.livesdk.feed.dislike.a d;
    private LiveDrawerFeedCategoryFragment e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "schema", "", "hookSchema"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements l {
        public static final a a = new a();

        a() {
        }

        @Override // com.bytedance.android.livesdk.feed.l
        public final boolean a(Context context, String str) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032,\u0010\u0005\u001a(\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/DrawerFollowViewHolder;", "parent", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/DrawerFollowViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.bytedance.android.live.core.g.b {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final DrawerFollowViewHolder a(ViewGroup viewGroup, Object[] objArr) {
            kotlin.jvm.internal.l.b(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_follow_layout, "layout", "ttlive_feed_drawer_follow_layout"), viewGroup, false, "com.byted.broadcast.lite");
            PublishSubject publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if (objArr.length > 4 && ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) {
                Object obj = objArr[4];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                }
                publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast(obj, PublishSubject.class, "com.byted.broadcast.lite");
            }
            kotlin.jvm.internal.l.b(inflate, "view");
            return new DrawerFollowViewHolder(inflate, publishSubject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032,\u0010\u0005\u001a(\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/LiveNoticeViewHolder;", "parent", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/LiveNoticeViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.live.core.g.b {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.feed.drawercategory.viewholder.c a(ViewGroup viewGroup, Object[] objArr) {
            PublishSubject publishSubject;
            PublishSubject publishSubject2;
            kotlin.jvm.internal.l.b(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_notice_switcher_layout, "layout", "ttlive_feed_drawer_notice_switcher_layout"), viewGroup, false, "com.byted.broadcast.lite");
            BannerSwipeRefreshLayout.a aVar = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.preCheckCast((Object) null, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k.c cVar = (com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(objArr, "payloads");
            if ((!(objArr.length == 0)) && ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
                Object obj = objArr[0];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider");
                }
                com.bytedance.android.livesdk.feed.adapter.d dVar = (com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite");
                cVar = dVar.a();
                aVar = dVar.b();
            }
            BannerSwipeRefreshLayout.a aVar2 = aVar;
            com.bytedance.android.livesdk.feed.k.c cVar2 = cVar;
            PublishSubject publishSubject3 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject4 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject5 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if (objArr.length > 2 && ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) {
                Object obj2 = objArr[2];
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject3 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj2, PublishSubject.class, "com.byted.broadcast.lite");
            }
            PublishSubject publishSubject6 = publishSubject3;
            if (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) {
                publishSubject = publishSubject4;
            } else {
                Object obj3 = objArr[3];
                if (obj3 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast(obj3, PublishSubject.class, "com.byted.broadcast.lite");
            }
            if (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) {
                publishSubject2 = publishSubject5;
            } else {
                Object obj4 = objArr[4];
                if (obj4 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                }
                publishSubject2 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj4, PublishSubject.class, "com.byted.broadcast.lite");
            }
            return new com.bytedance.android.livesdk.feed.drawercategory.viewholder.c(inflate, aVar2, cVar2, publishSubject6, publishSubject, publishSubject2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/drawerfeed/viewholder/DrawerBannerViewHolder;", "parent", "Landroid/view/ViewGroup;", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/drawerfeed/viewholder/DrawerBannerViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements com.bytedance.android.live.core.g.b {
        final /* synthetic */ l a;

        d(l lVar) {
            this.a = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.feed.drawerfeed.b.a a(ViewGroup viewGroup, Object[] objArr) {
            BannerSwipeRefreshLayout.a aVar;
            com.bytedance.android.livesdk.feed.k.c cVar;
            PublishSubject publishSubject;
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            kotlin.jvm.internal.l.d(objArr, "payloads");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_view_drawer_banner, "layout", "ttlive_feed_view_drawer_banner"), viewGroup, false, "com.byted.broadcast.lite");
            BannerSwipeRefreshLayout.a aVar2 = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.preCheckCast((Object) null, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k.c cVar2 = (com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite");
            if ((!(objArr.length == 0)) && ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
                Object obj = objArr[0];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider");
                }
                com.bytedance.android.livesdk.feed.adapter.d dVar = (com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.feed.k.c a = dVar.a();
                aVar = dVar.b();
                cVar = a;
            } else {
                aVar = aVar2;
                cVar = cVar2;
            }
            PublishSubject publishSubject2 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject3 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject4 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if (objArr.length > 2 && ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) {
                Object obj2 = objArr[2];
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject2 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj2, PublishSubject.class, "com.byted.broadcast.lite");
            }
            if (objArr.length > 3 && ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) {
                Object obj3 = objArr[3];
                if (obj3 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject3 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj3, PublishSubject.class, "com.byted.broadcast.lite");
            }
            PublishSubject publishSubject5 = publishSubject3;
            if (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) {
                publishSubject = publishSubject4;
            } else {
                Object obj4 = objArr[4];
                if (obj4 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                }
                publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast(obj4, PublishSubject.class, "com.byted.broadcast.lite");
            }
            return new com.bytedance.android.livesdk.feed.drawerfeed.b.a(inflate, aVar, cVar, publishSubject2, publishSubject5, publishSubject, this.a, viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032,\u0010\u0005\u001a(\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/DrawerPlaceHolderViewHolder;", "parent", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/drawercategory/viewholder/DrawerPlaceHolderViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements com.bytedance.android.live.core.g.b {
        final /* synthetic */ com.bytedance.android.livesdk.feed.repository.a a;

        e(com.bytedance.android.livesdk.feed.repository.a aVar) {
            this.a = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final DrawerPlaceHolderViewHolder a(ViewGroup viewGroup, Object[] objArr) {
            kotlin.jvm.internal.l.b(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_place_holder, "layout", "ttlive_feed_drawer_place_holder"), viewGroup, false, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k.c cVar = (com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(objArr, "payloads");
            if ((!(objArr.length == 0)) && ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
                Object obj = objArr[0];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider");
                }
                cVar = ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a();
            }
            PublishSubject publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if (objArr.length > 4 && ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) {
                Object obj2 = objArr[4];
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                }
                publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast(obj2, PublishSubject.class, "com.byted.broadcast.lite");
            }
            kotlin.jvm.internal.l.b(inflate, "view");
            return new DrawerPlaceHolderViewHolder(inflate, publishSubject, cVar, this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/drawerfeed/viewholder/NewDrawerSmallLiveViewHolder;", "parent", "Landroid/view/ViewGroup;", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/drawerfeed/viewholder/NewDrawerSmallLiveViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements com.bytedance.android.live.core.g.b {
        final /* synthetic */ LiveDrawerCategoryAdapterProvider a;
        final /* synthetic */ com.bytedance.android.livesdk.feed.dislike.a b;
        final /* synthetic */ com.bytedance.android.livesdk.feed.c.b c;
        final /* synthetic */ com.bytedance.android.livesdk.feed.repository.a d;
        final /* synthetic */ ILiveRoomListDataSource e;

        f(LiveDrawerCategoryAdapterProvider liveDrawerCategoryAdapterProvider, com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
            com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
            ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
            this.a = liveDrawerCategoryAdapterProvider;
            this.b = aVar;
            this.c = bVar2;
            this.d = aVar3;
            this.e = iLiveRoomListDataSource2;
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.feed.drawerfeed.b.e a(ViewGroup viewGroup, Object[] objArr) {
            PublishSubject publishSubject;
            PublishSubject publishSubject2;
            PublishSubject publishSubject3;
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            kotlin.jvm.internal.l.d(objArr, "payloads");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small"), viewGroup, false, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k.c cVar = (com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject4 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if ((!(objArr.length == 0)) && ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
                Object obj = objArr[0];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider");
                }
                cVar = ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a();
            }
            com.bytedance.android.livesdk.feed.k.c cVar2 = cVar;
            if (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) {
                publishSubject = publishSubject4;
            } else {
                Object obj2 = objArr[1];
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<com.bytedance.android.live.base.model.feed.FeedItem?>");
                }
                publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast(obj2, PublishSubject.class, "com.byted.broadcast.lite");
            }
            PublishSubject publishSubject5 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject6 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject7 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if (objArr.length > 2 && ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) {
                Object obj3 = objArr[2];
                if (obj3 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject6 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj3, PublishSubject.class, "com.byted.broadcast.lite");
            }
            PublishSubject publishSubject8 = publishSubject6;
            if (objArr.length <= 3 || !ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) {
                publishSubject2 = publishSubject7;
            } else {
                Object obj4 = objArr[3];
                if (obj4 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject2 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj4, PublishSubject.class, "com.byted.broadcast.lite");
            }
            if (objArr.length <= 4 || !ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) {
                publishSubject3 = publishSubject5;
            } else {
                Object obj5 = objArr[4];
                if (obj5 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                }
                publishSubject3 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj5, PublishSubject.class, "com.byted.broadcast.lite");
            }
            return new com.bytedance.android.livesdk.feed.drawerfeed.b.e(inflate, this.b, this.c, cVar2, this.d, this.e, publishSubject, publishSubject3, publishSubject8, publishSubject2, viewGroup, (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, "com.byted.broadcast.lite"), (IFeedLiveParams) ZeusTransformUtils.preCheckCast(this.a.getE(), IFeedLiveParams.class, "com.byted.broadcast.lite"), (ILiveDrawerFeedTabCallback) ZeusTransformUtils.preCheckCast(this.a.getE(), ILiveDrawerFeedTabCallback.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/live/HorFollowLiveFeedViewHolder;", "parent", "Landroid/view/ViewGroup;", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/live/HorFollowLiveFeedViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements com.bytedance.android.live.core.g.b {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.feed.i.c a(ViewGroup viewGroup, Object[] objArr) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            kotlin.jvm.internal.l.d(objArr, "payloads");
            BannerSwipeRefreshLayout.a aVar = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.preCheckCast((Object) null, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
            if ((!(objArr.length == 0)) && ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
                Object obj = objArr[0];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider");
                }
                aVar = ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).b();
            }
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_follow_feed, "layout", "ttlive_item_follow_feed"), viewGroup, false, "com.byted.broadcast.lite");
            SettingKey<Integer> settingKey = LiveFeedSettings.DOUYIN_LIVE_FEED_TOP_HINT;
            kotlin.jvm.internal.l.b(settingKey, "LiveFeedSettings.DOUYIN_LIVE_FEED_TOP_HINT");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0) {
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_tv_story_hint, "id", "ttlive_tv_story_hint"));
                kotlin.jvm.internal.l.b(findViewById, "view.findViewById<View>(R.id.ttlive_tv_story_hint)");
                findViewById.setVisibility(8);
            }
            return new com.bytedance.android.livesdk.feed.i.c(inflate, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/live/HotsoonLiveAdViewHolder;", "parent", "Landroid/view/ViewGroup;", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/live/HotsoonLiveAdViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements com.bytedance.android.live.core.g.b {
        final /* synthetic */ com.bytedance.android.livesdk.feed.dislike.a a;
        final /* synthetic */ com.bytedance.android.livesdk.feed.c.b b;
        final /* synthetic */ com.bytedance.android.livesdk.feed.repository.a c;
        final /* synthetic */ ILiveRoomListDataSource d;

        h(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
            com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
            ILiveRoomListDataSource iLiveRoomListDataSource2 = (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
            this.a = aVar;
            this.b = bVar2;
            this.c = aVar3;
            this.d = iLiveRoomListDataSource2;
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.feed.i.d a(ViewGroup viewGroup, Object[] objArr) {
            PublishSubject publishSubject;
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            kotlin.jvm.internal.l.d(objArr, "payloads");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad"), viewGroup, false, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.k.c cVar = (com.bytedance.android.livesdk.feed.k.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.feed.k.c.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject2 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if ((!(objArr.length == 0)) && ZeusTransformUtils.instanceOf(objArr[0], com.bytedance.android.livesdk.feed.adapter.d.class)) {
                Object obj = objArr[0];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.feed.adapter.IPayloadProvider");
                }
                cVar = ((com.bytedance.android.livesdk.feed.adapter.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.feed.adapter.d.class, "com.byted.broadcast.lite")).a();
            }
            com.bytedance.android.livesdk.feed.k.c cVar2 = cVar;
            if (objArr.length <= 1 || !ZeusTransformUtils.instanceOf(objArr[1], PublishSubject.class)) {
                publishSubject = publishSubject2;
            } else {
                Object obj2 = objArr[1];
                if (obj2 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<com.bytedance.android.live.base.model.feed.FeedItem?>");
                }
                publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast(obj2, PublishSubject.class, "com.byted.broadcast.lite");
            }
            PublishSubject publishSubject3 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject4 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            PublishSubject publishSubject5 = (PublishSubject) ZeusTransformUtils.preCheckCast((Object) null, PublishSubject.class, "com.byted.broadcast.lite");
            if (objArr.length > 2 && ZeusTransformUtils.instanceOf(objArr[2], PublishSubject.class)) {
                Object obj3 = objArr[2];
                if (obj3 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject4 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj3, PublishSubject.class, "com.byted.broadcast.lite");
            }
            PublishSubject publishSubject6 = publishSubject4;
            if (objArr.length > 3 && ZeusTransformUtils.instanceOf(objArr[3], PublishSubject.class)) {
                Object obj4 = objArr[3];
                if (obj4 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Any?>");
                }
                publishSubject5 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj4, PublishSubject.class, "com.byted.broadcast.lite");
            }
            PublishSubject publishSubject7 = publishSubject5;
            if (objArr.length > 4 && ZeusTransformUtils.instanceOf(objArr[4], PublishSubject.class)) {
                Object obj5 = objArr[4];
                if (obj5 == null) {
                    throw new u("null cannot be cast to non-null type io.reactivex.subjects.PublishSubject<kotlin.Boolean?>");
                }
                publishSubject3 = (PublishSubject) ZeusTransformUtils.preCheckCast(obj5, PublishSubject.class, "com.byted.broadcast.lite");
            }
            return new com.bytedance.android.livesdk.feed.i.d(inflate, this.a, this.b, cVar2, this.c, this.d, publishSubject, publishSubject3, publishSubject6, publishSubject7);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/live/LiveGapViewHolder;", "parent", "Landroid/view/ViewGroup;", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/live/LiveGapViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements com.bytedance.android.live.core.g.b {
        public static final i a = new i();

        i() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.feed.i.f a(ViewGroup viewGroup, Object[] objArr) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            return new com.bytedance.android.livesdk.feed.i.f(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_gap, "layout", "ttlive_view_feed_live_gap"), viewGroup, false, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDrawerCategoryAdapterProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/live/LiveRankViewHolder;", "parent", "Landroid/view/ViewGroup;", "payloads", "", "", "create", "(Landroid/view/ViewGroup;[Ljava/lang/Object;)Lcom/bytedance/android/livesdk/feed/live/LiveRankViewHolder;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements com.bytedance.android.live.core.g.b {
        public static final j a = new j();

        j() {
        }

        public /* synthetic */ com.bytedance.android.live.core.g.a create(ViewGroup viewGroup, Object[] objArr) {
            return (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(a(viewGroup, objArr), com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.feed.i.g a(ViewGroup viewGroup, Object[] objArr) {
            kotlin.jvm.internal.l.d(viewGroup, "parent");
            return new com.bytedance.android.livesdk.feed.i.g(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_rank, "layout", "ttlive_view_feed_live_rank"), viewGroup, false, "com.byted.broadcast.lite"), false);
        }
    }

    public LiveDrawerCategoryAdapterProvider(LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment) {
        kotlin.jvm.internal.l.d(liveDrawerFeedCategoryFragment, "feedLiveFragment");
        this.e = liveDrawerFeedCategoryFragment;
        this.d = new com.bytedance.android.livesdk.feed.dislike.a((DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite"));
        this.a = com.bytedance.android.livesdk.feed.n.c.a().b();
        this.b = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.feed.tab.b.c.a(), com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        this.c = (ILiveRoomListDataSource) ZeusTransformUtils.preCheckCast(LiveRoomListDataSource.instance(), ILiveRoomListDataSource.class, "com.byted.broadcast.lite");
        this.e = this.e;
    }

    /* renamed from: b, reason: from getter */
    public final LiveDrawerFeedCategoryFragment getE() {
        return this.e;
    }

    public final LiveDrawerCategoryAdapter a() {
        return new LiveDrawerCategoryAdapter(c(), this.a, this.e);
    }

    private final Map<Integer, com.bytedance.android.live.core.g.b> c() {
        Map<Integer, com.bytedance.android.live.core.g.b> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small")), a(this.d, this.a, this.b, this.c));
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_view_drawer_banner, "layout", "ttlive_feed_view_drawer_banner")), a((l) ZeusTransformUtils.preCheckCast(a.a, l.class, "com.byted.broadcast.lite")));
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_rank, "layout", "ttlive_view_feed_live_rank")), e());
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_gap, "layout", "ttlive_view_feed_live_gap")), f());
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_follow_feed, "layout", "ttlive_item_follow_feed")), g());
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad")), b(this.d, this.a, this.b, this.c));
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_place_holder, "layout", "ttlive_feed_drawer_place_holder")), a(this.b));
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_follow_layout, "layout", "ttlive_feed_drawer_follow_layout")), d());
        map.put(Integer.valueOf(ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_notice_switcher_layout, "layout", "ttlive_feed_drawer_notice_switcher_layout")), h());
        return map;
    }

    private final com.bytedance.android.live.core.g.b a(com.bytedance.android.livesdk.feed.repository.a aVar) {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(new e((com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b d() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(b.a, com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b a(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(new f(this, aVar, (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b b(com.bytedance.android.livesdk.feed.dislike.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, com.bytedance.android.livesdk.feed.repository.a aVar2, ILiveRoomListDataSource iLiveRoomListDataSource) {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(new h(aVar, (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (ILiveRoomListDataSource) ZeusTransformUtils.wrapperContextForParams(iLiveRoomListDataSource, ILiveRoomListDataSource.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b a(l lVar) {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(new d((l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b e() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(j.a, com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b f() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(i.a, com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b g() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(g.a, com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.live.core.g.b h() {
        return (com.bytedance.android.live.core.g.b) ZeusTransformUtils.preCheckCast(c.a, com.bytedance.android.live.core.g.b.class, "com.byted.broadcast.lite");
    }
}

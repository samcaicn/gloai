package com.bytedance.android.livesdk.live.listprovider;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.FeedDraw;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.feed.IPullable;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: PreviewRoomListProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 H2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001HB)\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\u001a\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010,\u001a\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020\u0003J\u0006\u0010-\u001a\u00020\u0007J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0003H\u0016J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020!00H\u0016J\u0010\u00101\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001aH\u0002J\u0012\u00102\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u000e\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0003J\u0010\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\u0003H\u0016J\u0006\u00107\u001a\u00020'J&\u00108\u001a\u00020'2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0:2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0014H\u0002J\u0018\u0010<\u001a\u00020'2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010>H\u0016J\u001a\u0010?\u001a\u00020'2\b\u0010@\u001a\u0004\u0018\u00010\u00052\u0006\u0010A\u001a\u00020\u001aH\u0002J\u0010\u0010B\u001a\u00020'2\u0006\u0010@\u001a\u00020\u0005H\u0002J\b\u0010C\u001a\u00020'H\u0016J\b\u0010D\u001a\u00020'H\u0002J\u0010\u0010E\u001a\u00020'2\u0006\u0010F\u001a\u00020\u0010H\u0016J\b\u0010G\u001a\u00020\u0003H\u0016R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0019j\b\u0012\u0004\u0012\u00020\u0005`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020!0\u0019j\b\u0012\u0004\u0012\u00020!`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006I"}, d2 = {"Lcom/bytedance/android/livesdk/live/listprovider/PreviewRoomListProvider;", "Lcom/bytedance/android/livesdkapi/feed/ILiveRoomListProvider;", "Lcom/bytedance/android/livesdkapi/feed/IPullable;", "", "roomArgs", "Landroid/os/Bundle;", IHostAction.BUNDLE_URL, "", "requestFrom", "enterSource", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "adOffset", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "enterAnchorId", "enterRoomId", "", "extra", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "hasRemoveEmpty", "", "isLoadMoreRunning", "listModel", "Lcom/bytedance/android/livesdk/live/data/DrawRoomListModel;", "mFeedItems", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lkotlin/collections/ArrayList;", "mFirstEnterLiveSource", "mNewFeedStyle", "mReqFrom", "mRoomArgList", "mRoomList", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mUrl", "reqFrom", "getReqFrom", "()Ljava/lang/String;", "alterSpecificItem", "", "pos", "item", "extractAnchorId", "extractRoomId", "getFeedItem", "getRequestFrom", "getRoomArgs", "getRoomList", "", "handleRoomParams", "indexOf", "isLastRoom", "position", "loadMore", "curIndex", "mockFirstEmptyRoom", "parseRoom", "items", "", "skipEnterRoom", "pullToRefresh", "callback", "Lcom/bytedance/android/livesdkapi/feed/IPullable$IPullCallback;", "putMicRoomInfo", "bundle", "feedItem", "putNewFeedStyleParams", "release", "removeFirstEmptyRoom", "removeRoom", "roomId", "size", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.live.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PreviewRoomListProvider extends ILiveRoomListProvider implements IPullable<Integer> {
    public static final a a = new a(null);
    private DrawRoomListModel b;
    private final ArrayList<Room> c;
    private final ArrayList<Bundle> d;
    private final ArrayList<FeedItem> e;
    private com.bytedance.android.live.base.model.feed.a f;
    private long g;
    private String h;
    private String i;
    private String j;
    private boolean k;
    private final CompositeDisposable l;
    private boolean m;
    private String n;
    private int o;
    private boolean p;
    private final String q;

    public void alterSpecificItem(int pos, FeedItem item) {
    }

    /* compiled from: PreviewRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u000122\u0010\u0002\u001a.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006 \u0007*\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/PreviewRoomListProvider$loadMore$1$dispose$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Pair<List<? extends FeedItem>, com.bytedance.android.live.base.model.feed.a>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
        }

        public final void a(Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> pair) {
            if (pair == null) {
                PreviewRoomListProvider.this.k = false;
                return;
            }
            PreviewRoomListProvider.this.f = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            if (pair.first == null || ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).isEmpty()) {
                PreviewRoomListProvider.this.k = false;
                return;
            }
            PreviewRoomListProvider.this.c();
            PreviewRoomListProvider previewRoomListProvider = PreviewRoomListProvider.this;
            Object obj = pair.first;
            l.b(obj, "pair.first");
            List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
            Object obj2 = pair.second;
            l.b(obj2, "pair.second");
            PreviewRoomListProvider.a(previewRoomListProvider, list, (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"), true);
            PreviewRoomListProvider.this.dispatchChange();
            PreviewRoomListProvider.this.k = false;
        }
    }

    /* compiled from: PreviewRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/PreviewRoomListProvider$loadMore$1$dispose$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            PreviewRoomListProvider.this.k = false;
            th.printStackTrace();
        }
    }

    /* compiled from: PreviewRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u000122\u0010\u0002\u001a.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006 \u0007*\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/PreviewRoomListProvider$pullToRefresh$1$dispose$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Pair<List<? extends FeedItem>, com.bytedance.android.live.base.model.feed.a>> {
        final /* synthetic */ PreviewRoomListProvider a;
        final /* synthetic */ IPullable.IPullCallback b;

        d(PreviewRoomListProvider previewRoomListProvider, IPullable.IPullCallback iPullCallback) {
            IPullable.IPullCallback iPullCallback2 = (IPullable.IPullCallback) ZeusTransformUtils.wrapperContextForParams(iPullCallback, IPullable.IPullCallback.class, "com.byted.broadcast.lite");
            this.a = previewRoomListProvider;
            this.b = iPullCallback2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
        }

        public final void a(Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> pair) {
            if (pair == null) {
                IPullable.IPullCallback iPullCallback = this.b;
                if (iPullCallback != null) {
                    iPullCallback.onSuccess(0);
                    return;
                }
                return;
            }
            if (pair.first == null || ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).isEmpty()) {
                IPullable.IPullCallback iPullCallback2 = this.b;
                if (iPullCallback2 != null) {
                    iPullCallback2.onSuccess(0);
                    return;
                }
                return;
            }
            this.a.f = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            this.a.d.clear();
            this.a.c.clear();
            PreviewRoomListProvider previewRoomListProvider = this.a;
            Object obj = pair.first;
            l.b(obj, "pair.first");
            List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
            Object obj2 = pair.second;
            l.b(obj2, "pair.second");
            PreviewRoomListProvider.a(previewRoomListProvider, list, (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"), false);
            if (this.a.c.size() > 0) {
                Object obj3 = this.a.c.get(0);
                l.b(obj3, "mRoomList[0]");
                Room room = (Room) ZeusTransformUtils.preCheckCast(obj3, Room.class, "com.byted.broadcast.lite");
                User owner = room.getOwner();
                if (room.getId() > 0 && owner != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(owner.getId(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    this.a.g = room.getId();
                    PreviewRoomListProvider previewRoomListProvider2 = this.a;
                    String id = owner.getId();
                    l.b(id, "owner.id");
                    previewRoomListProvider2.h = id;
                }
            }
            this.a.dispatchChange();
            IPullable.IPullCallback iPullCallback3 = this.b;
            if (iPullCallback3 != null) {
                iPullCallback3.onSuccess(Integer.valueOf(this.a.size()));
            }
        }
    }

    /* compiled from: PreviewRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/PreviewRoomListProvider$pullToRefresh$1$dispose$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Throwable> {
        final /* synthetic */ PreviewRoomListProvider a;
        final /* synthetic */ IPullable.IPullCallback b;

        e(PreviewRoomListProvider previewRoomListProvider, IPullable.IPullCallback iPullCallback) {
            IPullable.IPullCallback iPullCallback2 = (IPullable.IPullCallback) ZeusTransformUtils.wrapperContextForParams(iPullCallback, IPullable.IPullCallback.class, "com.byted.broadcast.lite");
            this.a = previewRoomListProvider;
            this.b = iPullCallback2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            IPullable.IPullCallback iPullCallback = this.b;
            if (iPullCallback != null) {
                iPullCallback.onError(th);
            }
        }
    }

    /* compiled from: PreviewRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/live/listprovider/PreviewRoomListProvider$Companion;", "", "()V", "DEFAULT_ID", "", "PULL_REFRESH_SUFFIX", "", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public PreviewRoomListProvider(Bundle bundle, String str, String str2, String str3) {
        l.d(bundle, "roomArgs");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "requestFrom");
        l.d(str3, "enterSource");
        this.q = str3;
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        this.g = -1L;
        this.h = "";
        this.i = "";
        this.j = "";
        this.l = new CompositeDisposable();
        this.o = 100;
        this.p = true;
        this.i = str;
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            Bundle bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundle2 != null) {
                String conventRequestFrom = FeedDraw.conventRequestFrom(bundle2.getString("enter_from_merge", ""), bundle2.getString("enter_method", ""), bundle2);
                l.b(conventRequestFrom, "FeedDraw.conventRequestF…OG_ENTER_METHOD, \"\"), it)");
                this.j = conventRequestFrom;
                return;
            }
            return;
        }
        this.j = str2;
    }

    public static final /* synthetic */ void a(PreviewRoomListProvider previewRoomListProvider, List list, com.bytedance.android.live.base.model.feed.a aVar, boolean z) {
        previewRoomListProvider.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), aVar, z);
    }

    private final String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.j);
        com.bytedance.android.live.base.model.feed.a aVar = this.f;
        sb.append((aVar != null ? aVar.e : 0L) == 0 ? "_refresh" : "_loadmore");
        return sb.toString();
    }

    public int indexOf(Bundle roomArgs) {
        long j = roomArgs != null ? roomArgs.getLong("live.intent.extra.ROOM_ID", -1L) : -1L;
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.d, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            Bundle bundle = this.d.get(i);
            if (!(((Bundle) ZeusTransformUtils.preCheckCast(bundle, Bundle.class, "com.byted.broadcast.lite")).getLong("live.intent.extra.ROOM_ID", 0L) == j)) {
                bundle = null;
            }
            if (((Bundle) ZeusTransformUtils.preCheckCast(bundle, Bundle.class, "com.byted.broadcast.lite")) != null) {
                return i;
            }
        }
        return -1;
    }

    public void removeRoom(long roomId) {
        com.bytedance.android.live.base.model.feed.a aVar;
        if (CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(this.c, Collection.class, "com.byted.broadcast.lite")) || CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(this.d, Collection.class, "com.byted.broadcast.lite")) || CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(this.e, Collection.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (this.k || this.c.size() != 1 || (aVar = this.f) == null || aVar.hasMore) {
            int size = ((Collection) ZeusTransformUtils.preCheckCast(this.c, Collection.class, "com.byted.broadcast.lite")).size();
            for (int i = 0; i < size; i++) {
                Room room = this.c.get(i);
                l.b(room, "mRoomList[i]");
                if (((Room) ZeusTransformUtils.preCheckCast(room, Room.class, "com.byted.broadcast.lite")).getId() == roomId) {
                    if (this.d.size() > i) {
                        this.d.remove(i);
                    }
                    if (this.c.size() > i) {
                        this.c.remove(i);
                    }
                    if (this.e.size() > i) {
                        this.e.remove(i);
                    }
                    dispatchChange();
                    return;
                }
            }
        }
    }

    public List<Room> getRoomList() {
        return (List) ZeusTransformUtils.preCheckCast(this.c, List.class, "com.byted.broadcast.lite");
    }

    public Bundle getRoomArgs(int pos) {
        Bundle bundle = this.d.get(pos);
        l.b(bundle, "mRoomArgList[pos]");
        return (Bundle) ZeusTransformUtils.preCheckCast(bundle, Bundle.class, "com.byted.broadcast.lite");
    }

    public void pullToRefresh(IPullable.IPullCallback<Integer> callback) {
        Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> observable;
        IPullable.IPullCallback iPullCallback = (IPullable.IPullCallback) ZeusTransformUtils.wrapperContextForParams(callback, IPullable.IPullCallback.class, "com.byted.broadcast.lite");
        if (this.b == null) {
            this.b = new DrawRoomListModel();
        }
        this.o = 100;
        DrawRoomListModel drawRoomListModel = this.b;
        if (drawRoomListModel != null) {
            observable = drawRoomListModel.a(0L, this.j + "_pull_refresh", this.g, this.h, this.i, this.o, 0L, this.q);
        } else {
            observable = null;
        }
        if (observable != null) {
            this.l.add(observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(this, iPullCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(this, iPullCallback), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    public void loadMore(int curIndex) {
        Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> observable;
        com.bytedance.android.live.base.model.feed.a aVar = this.f;
        if (aVar == null || aVar.hasMore) {
            if (this.b == null) {
                this.b = new DrawRoomListModel();
            }
            if (this.k) {
                return;
            }
            DrawRoomListModel drawRoomListModel = this.b;
            if (drawRoomListModel != null) {
                com.bytedance.android.live.base.model.feed.a aVar2 = this.f;
                observable = drawRoomListModel.a(aVar2 != null ? aVar2.e : 0L, b(), this.g, this.h, this.i, this.o, 0L, this.q);
            } else {
                observable = null;
            }
            if (observable != null) {
                this.k = true;
                this.l.add(observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
            }
        }
    }

    public final void a() {
        this.p = false;
        this.c.add(new Room());
        this.d.add(new Bundle());
        this.e.add(new FeedItem());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.c.clear();
        this.d.clear();
        this.e.clear();
    }

    public int size() {
        return this.d.size();
    }

    public void release() {
        this.d.clear();
        this.c.clear();
        this.l.clear();
        this.k = false;
    }

    private final void a(List<? extends FeedItem> list, com.bytedance.android.live.base.model.feed.a aVar, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.isEmpty()) {
            return;
        }
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(list2.get(i), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem.item == null) {
                try {
                    feedItem.item = (com.bytedance.android.live.base.model.d) ZeusTransformUtils.preCheckCast(feedItem.getRoom(), com.bytedance.android.live.base.model.d.class, "com.byted.broadcast.lite");
                    a(feedItem);
                } catch (Exception unused) {
                }
            }
            if (feedItem.type == 3) {
                this.o = (list2.size() - i) - 1;
            }
            com.bytedance.android.live.base.model.d dVar = feedItem.item;
            if (!ZeusTransformUtils.instanceOf(dVar, Room.class)) {
                dVar = null;
            }
            Room room = (Room) ZeusTransformUtils.preCheckCast(dVar, Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                if (z) {
                    long j = this.g;
                    User owner = room.getOwner();
                    if (owner != null && j == owner.getLiveRoomId()) {
                        Logger.d("PreviewRoomListProvider", "Remove duplicate room " + this.g);
                    }
                }
                room.adRawString = feedItem.adRawString;
                room.isFromRecommendCard = feedItem.isRecommendCard;
                room.liveReason = feedItem.liveReason;
                this.c.add(room);
                Bundle buildRoomArgs = ArgumentsBuilder.buildRoomArgs(room);
                l.b(buildRoomArgs, "b");
                a(buildRoomArgs);
                a(buildRoomArgs, feedItem);
                this.d.add(buildRoomArgs);
                this.e.add(feedItem);
            }
        }
    }

    private final void a(FeedItem feedItem) {
        if ((feedItem.type == 1 || feedItem.type == 2 || feedItem.type == 14) && ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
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

    private final void a(Bundle bundle) {
        boolean z = this.m;
        if (!z || bundle == null) {
            return;
        }
        bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", z);
        bundle.putString("enter_from_live_source", this.n);
        bundle.putString("live.intent.extra.FEED_URL", this.i);
        bundle.putString("live.intent.extra.WINDOW_MODE", "full_screen");
    }

    private final void a(Bundle bundle, FeedItem feedItem) {
        if (bundle == null) {
            return;
        }
        Room room = feedItem.getRoom();
        l.b(room, "feedItem.room");
        bundle.putString("enter_from_user_id", room.getOwnerUserId());
        if (feedItem.isPseudoLiving) {
            bundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
        }
    }
}

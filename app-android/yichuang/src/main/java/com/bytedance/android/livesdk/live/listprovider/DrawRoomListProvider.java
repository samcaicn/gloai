package com.bytedance.android.livesdk.live.listprovider;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.FeedDraw;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.h_;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomListProvider;
import com.bytedance.android.livesdkapi.feed.IPullable;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DrawRoomListProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 O2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001OB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u001a\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010/\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u00100\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u0010-\u001a\u00020\u0003J\u0006\u00102\u001a\u00020\u0007J\u0010\u00103\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0003H\u0016J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020#05H\u0016J\u0010\u00106\u001a\u00020,2\u0006\u00107\u001a\u00020\u0005H\u0002J\u0010\u00108\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0018H\u0002J\u0012\u00109\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u000e\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0003J\u0010\u0010<\u001a\u00020,2\u0006\u0010=\u001a\u00020\u0003H\u0016J\u0006\u0010>\u001a\u00020,J\u000e\u0010?\u001a\u00020,2\u0006\u0010@\u001a\u00020\u000fJ&\u0010A\u001a\u00020,2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180C2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u0013H\u0002J\u0018\u0010E\u001a\u00020,2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010GH\u0016J\u001a\u0010H\u001a\u00020,2\b\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u0010I\u001a\u00020\u0018H\u0002J\u0010\u0010J\u001a\u00020,2\u0006\u00107\u001a\u00020\u0005H\u0002J\b\u0010K\u001a\u00020,H\u0016J\u0010\u0010L\u001a\u00020,2\u0006\u0010@\u001a\u00020\u000fH\u0016J\b\u0010M\u001a\u00020\u0003H\u0016J\b\u0010N\u001a\u00020,H\u0002R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u001dj\b\u0012\u0004\u0012\u00020\u000f`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0017j\b\u0012\u0004\u0012\u00020\u0005`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020#0\u0017j\b\u0012\u0004\u0012\u00020#`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010$\u001a>\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f0\u001dj\b\u0012\u0004\u0012\u00020\u000f`\u001e0%j\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f0\u001dj\b\u0012\u0004\u0012\u00020\u000f`\u001e`&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006P"}, d2 = {"Lcom/bytedance/android/livesdk/live/listprovider/DrawRoomListProvider;", "Lcom/bytedance/android/livesdkapi/feed/ILiveRoomListProvider;", "Lcom/bytedance/android/livesdkapi/feed/IPullable;", "", "roomArgs", "Landroid/os/Bundle;", IHostAction.BUNDLE_URL, "", "requestFrom", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "adOffset", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "enterAnchorId", "enterRoomId", "", "extra", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "isLoadMoreRunning", "", "listModel", "Lcom/bytedance/android/livesdk/live/data/DrawRoomListModel;", "mFeedItems", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lkotlin/collections/ArrayList;", "mFirstEnterLiveSource", "mNewFeedStyle", "mReadRoomSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "mReqFrom", "mResId", "mRoomArgList", "mRoomList", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mUnreadMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mUrl", "reqFrom", "getReqFrom", "()Ljava/lang/String;", "alterSpecificItem", "", "pos", "item", "extractAnchorId", "extractRoomId", "getFeedItem", "getRequestFrom", "getRoomArgs", "getRoomList", "", "handleMoreBundle", "bundle", "handleRoomParams", "indexOf", "isLastRoom", "position", "loadMore", "curIndex", "markUnReadToRemote", "onRoomShow", "roomId", "parseRoom", "items", "", "skipEnterRoom", "pullToRefresh", "callback", "Lcom/bytedance/android/livesdkapi/feed/IPullable$IPullCallback;", "putMicRoomInfo", "feedItem", "putNewFeedStyleParams", "release", "removeRoom", "size", "uploadUnReadItem", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.live.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawRoomListProvider extends ILiveRoomListProvider implements IPullable<Integer> {
    public static final a a = new a(null);
    private DrawRoomListModel b;
    private final ArrayList<Room> c;
    private final ArrayList<Bundle> d;
    private final ArrayList<FeedItem> e;
    private final HashSet<Long> f;
    private final HashMap<String, HashSet<Long>> g;
    private com.bytedance.android.live.base.model.feed.a h;
    private long i;
    private String j;
    private String k;
    private String l;
    private boolean m;
    private final CompositeDisposable n;
    private int o;
    private boolean p;
    private String q;
    private int r;

    public void alterSpecificItem(int pos, FeedItem item) {
    }

    /* compiled from: DrawRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u000122\u0010\u0002\u001a.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006 \u0007*\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/DrawRoomListProvider$loadMore$1$dispose$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Pair<List<? extends FeedItem>, com.bytedance.android.live.base.model.feed.a>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, "com.byted.broadcast.lite"));
        }

        public final void a(Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a> pair) {
            if (pair == null) {
                DrawRoomListProvider.this.m = false;
                return;
            }
            DrawRoomListProvider.this.h = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            if (pair.first == null || ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).isEmpty()) {
                DrawRoomListProvider.this.m = false;
                return;
            }
            DrawRoomListProvider drawRoomListProvider = DrawRoomListProvider.this;
            Object obj = pair.first;
            l.b(obj, "pair.first");
            List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
            Object obj2 = pair.second;
            l.b(obj2, "pair.second");
            DrawRoomListProvider.a(drawRoomListProvider, list, (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"), true);
            DrawRoomListProvider.this.dispatchChange();
            DrawRoomListProvider.this.m = false;
        }
    }

    /* compiled from: DrawRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/DrawRoomListProvider$loadMore$1$dispose$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            DrawRoomListProvider.this.m = false;
            th.printStackTrace();
        }
    }

    /* compiled from: DrawRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u000122\u0010\u0002\u001a.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006 \u0007*\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "", "pair", "Landroid/util/Pair;", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/DrawRoomListProvider$pullToRefresh$1$dispose$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Pair<List<? extends FeedItem>, com.bytedance.android.live.base.model.feed.a>> {
        final /* synthetic */ DrawRoomListProvider a;
        final /* synthetic */ IPullable.IPullCallback b;

        d(DrawRoomListProvider drawRoomListProvider, IPullable.IPullCallback iPullCallback) {
            IPullable.IPullCallback iPullCallback2 = (IPullable.IPullCallback) ZeusTransformUtils.wrapperContextForParams(iPullCallback, IPullable.IPullCallback.class, "com.byted.broadcast.lite");
            this.a = drawRoomListProvider;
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
            this.a.h = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            this.a.d.clear();
            this.a.c.clear();
            DrawRoomListProvider drawRoomListProvider = this.a;
            Object obj = pair.first;
            l.b(obj, "pair.first");
            List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
            Object obj2 = pair.second;
            l.b(obj2, "pair.second");
            DrawRoomListProvider.a(drawRoomListProvider, list, (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"), false);
            if (this.a.c.size() > 0) {
                Object obj3 = this.a.c.get(0);
                l.b(obj3, "mRoomList[0]");
                Room room = (Room) ZeusTransformUtils.preCheckCast(obj3, Room.class, "com.byted.broadcast.lite");
                User owner = room.getOwner();
                if (room.getId() > 0 && owner != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(owner.getId(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    this.a.i = room.getId();
                    DrawRoomListProvider drawRoomListProvider2 = this.a;
                    String id = owner.getId();
                    l.b(id, "owner.id");
                    drawRoomListProvider2.j = id;
                }
            }
            this.a.dispatchChange();
            IPullable.IPullCallback iPullCallback3 = this.b;
            if (iPullCallback3 != null) {
                iPullCallback3.onSuccess(Integer.valueOf(this.a.size()));
            }
        }
    }

    /* compiled from: DrawRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/live/listprovider/DrawRoomListProvider$pullToRefresh$1$dispose$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Throwable> {
        final /* synthetic */ DrawRoomListProvider a;
        final /* synthetic */ IPullable.IPullCallback b;

        e(DrawRoomListProvider drawRoomListProvider, IPullable.IPullCallback iPullCallback) {
            IPullable.IPullCallback iPullCallback2 = (IPullable.IPullCallback) ZeusTransformUtils.wrapperContextForParams(iPullCallback, IPullable.IPullCallback.class, "com.byted.broadcast.lite");
            this.a = drawRoomListProvider;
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

    /* compiled from: DrawRoomListProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/live/listprovider/DrawRoomListProvider$Companion;", "", "()V", "DEFAULT_ID", "", "PULL_REFRESH_SUFFIX", "", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public DrawRoomListProvider(Bundle bundle, String str, String str2) {
        String str3;
        l.d(bundle, "roomArgs");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "requestFrom");
        ArrayList<Room> arrayList = new ArrayList<>();
        this.c = arrayList;
        ArrayList<Bundle> arrayList2 = new ArrayList<>();
        this.d = arrayList2;
        ArrayList<FeedItem> arrayList3 = new ArrayList<>();
        this.e = arrayList3;
        this.f = new HashSet<>();
        this.g = new HashMap<>();
        this.j = "";
        this.k = "";
        this.l = "";
        this.n = new CompositeDisposable();
        this.r = 100;
        this.k = str;
        this.i = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        Object obj = bundle.get("anchor_id");
        if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
            str3 = obj.toString();
        } else {
            str3 = ZeusTransformUtils.instanceOf(obj, String.class) ? (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite") : "";
        }
        this.j = str3;
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            Bundle a2 = h.a(bundle);
            if (a2 != null) {
                String conventRequestFrom = FeedDraw.conventRequestFrom(a2.getString("enter_from_merge", ""), a2.getString("enter_method", ""), a2);
                l.b(conventRequestFrom, "FeedDraw.conventRequestF…OG_ENTER_METHOD, \"\"), it)");
                this.l = conventRequestFrom;
            }
        } else {
            this.l = str2;
        }
        if (bundle.getString("anchor_id") == null) {
            bundle.putString("anchor_id", this.j);
        }
        bundle.putString("enter_from_user_id", this.j);
        if (StringUtils.isEmpty(bundle.getString("live.intent.extra.REQUEST_ID", ""))) {
            bundle.putString("live.intent.extra.REQUEST_ID", bundle.getString("request_id", ""));
        }
        if (StringUtils.isEmpty(bundle.getString("live.intent.extra.LOG_PB", ""))) {
            bundle.putString("live.intent.extra.LOG_PB", bundle.getString(DefaultLivePlayerActivity.LOG_PB, ""));
        }
        Bundle a3 = h.a(bundle);
        String string = a3 != null ? a3.getString("live_reason") : "";
        arrayList2.add(bundle);
        Room room = new Room();
        room.setId(this.i);
        room.setIdStr(String.valueOf(this.i));
        room.liveReason = string;
        User user = new User();
        user.setId(this.j);
        user.setIdStr(this.j.toString());
        room.setOwner(user);
        arrayList.add(room);
        FeedItem feedItem = new FeedItem();
        if (bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false)) {
            feedItem.isPseudoLiving = true;
        }
        arrayList3.add(feedItem);
        a(bundle);
        Logger.d("DrawRoomListProvider", "Enter room id: " + this.i + ", anchor id: " + this.j + ", request from: " + this.l);
    }

    public static final /* synthetic */ void a(DrawRoomListProvider drawRoomListProvider, List list, com.bytedance.android.live.base.model.feed.a aVar, boolean z) {
        drawRoomListProvider.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), aVar, z);
    }

    private final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.l);
        com.bytedance.android.live.base.model.feed.a aVar = this.h;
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
        if (this.m || this.c.size() != 1 || (aVar = this.h) == null || aVar.hasMore) {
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
        Observable observable;
        IPullable.IPullCallback iPullCallback = (IPullable.IPullCallback) ZeusTransformUtils.wrapperContextForParams(callback, IPullable.IPullCallback.class, "com.byted.broadcast.lite");
        if (this.b == null) {
            this.b = new DrawRoomListModel();
        }
        this.r = 100;
        DrawRoomListModel drawRoomListModel = this.b;
        if (drawRoomListModel != null) {
            observable = drawRoomListModel.a(0L, this.l + "_pull_refresh", this.i, this.j, this.k, this.r, (r24 & 64) != 0 ? 1L : 0L);
        } else {
            observable = null;
        }
        if (observable != null) {
            this.n.add(observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(this, iPullCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(this, iPullCallback), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    public final boolean a(int i) {
        ArrayList<Room> arrayList;
        com.bytedance.android.live.base.model.feed.a aVar = this.h;
        return (aVar == null || !aVar.hasMore) && !this.m && (arrayList = this.c) != null && arrayList.size() - 1 == i;
    }

    public void loadMore(int curIndex) {
        Observable observable;
        if (this.i <= 0) {
            return;
        }
        com.bytedance.android.live.base.model.feed.a aVar = this.h;
        if (aVar == null || aVar.hasMore) {
            if (this.b == null) {
                this.b = new DrawRoomListModel();
            }
            if (this.m) {
                return;
            }
            DrawRoomListModel drawRoomListModel = this.b;
            if (drawRoomListModel != null) {
                com.bytedance.android.live.base.model.feed.a aVar2 = this.h;
                long j = aVar2 != null ? aVar2.e : 0L;
                observable = drawRoomListModel.a(j, a(), this.i, this.j, this.k + "&is_draw=1", this.r, (r24 & 64) != 0 ? 1L : 0L);
            } else {
                observable = null;
            }
            if (observable != null) {
                this.m = true;
                this.n.add(observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
            }
        }
    }

    public int size() {
        return this.d.size();
    }

    public void release() {
        this.f.clear();
        this.g.clear();
        this.d.clear();
        this.c.clear();
        this.n.clear();
        this.m = false;
    }

    public final void a(long j) {
        this.f.add(Long.valueOf(j));
        Logger.d("DrawRoomListProvider", "Room " + j + " is showing.");
    }

    public final FeedItem b(int i) {
        int size = this.e.size();
        if (1 <= i && size > i) {
            return (FeedItem) ZeusTransformUtils.preCheckCast(this.e.get(i), FeedItem.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private final void a(List<? extends FeedItem> list, com.bytedance.android.live.base.model.feed.a aVar, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(list2.get(i), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem.item == null) {
                try {
                    feedItem.item = (com.bytedance.android.live.base.model.d) ZeusTransformUtils.preCheckCast(feedItem.getRoom(), com.bytedance.android.live.base.model.d_.class, "com.byted.broadcast.lite");
                    a(feedItem);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (feedItem.type == 3) {
                this.r = (list2.size() - i) - 1;
            }
            String str = feedItem.item;
            Room room = (Room) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(str, Room.class) ? str : null, Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                if (z) {
                    long j = this.i;
                    User owner = room.getOwner();
                    if (owner != null && j == owner.getLiveRoomId()) {
                        Logger.d("DrawRoomListProvider", "Remove duplicate room " + this.i);
                    }
                }
                int size2 = this.c.size();
                SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_FEED_FILTER_DUPLICATE_NUM;
                l.b(settingKey, "LiveConfigSettingKeys.LI…FEED_FILTER_DUPLICATE_NUM");
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
                l.b(num, "filterNum");
                int intValue = l.a(size2, num.intValue()) > 0 ? size2 - num.intValue() : 0;
                int i2 = size2 - 1;
                if (i2 >= intValue) {
                    while (true) {
                        long roomId = room.getRoomId();
                        Room room2 = this.c.get(i2);
                        l.b(room2, "mRoomList[idx]");
                        if (roomId != ((Room) ZeusTransformUtils.preCheckCast(room2, Room.class, "com.byted.broadcast.lite")).getRoomId()) {
                            if (i2 == intValue) {
                                break;
                            } else {
                                i2--;
                            }
                        } else {
                            com.bytedance.android.live.core.b_.a.d("DrawRoomListProvider", "Remove repeat continuously room " + room.getRoomId());
                            break;
                        }
                    }
                }
                room.adRawString = feedItem.adRawString;
                room.isFromRecommendCard = feedItem.isRecommendCard;
                room.liveReason = feedItem.liveReason;
                this.c.add(room);
                Bundle buildRoomArgs = ArgumentsBuilder.buildRoomArgs(room);
                l.b(buildRoomArgs, "b");
                b(buildRoomArgs);
                a(buildRoomArgs, feedItem);
                this.d.add(buildRoomArgs);
                this.e.add(feedItem);
                hashSet.add(Long.valueOf(room.getId()));
            }
            i++;
        }
        String str2 = aVar.c;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
        String str3 = charSequence == null || charSequence.length() == 0 ? null : str2;
        if (str3 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(this.g, Map.class, "com.byted.broadcast.lite")).put(str3 + '_' + this.o, hashSet);
            this.o = this.o + 1;
        }
    }

    private final void a(FeedItem feedItem) {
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

    private final void a(Bundle bundle) {
        int i;
        if (bundle == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        this.p = bundle.getBoolean("live.intent.extra.FROM_NEW_STYLE", false);
        this.q = bundle.getString("enter_from_live_source", "");
        SparseArray<Bundle> d2 = h.d(bundle);
        if (d2 != null) {
            int size = d2.size() + 1;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Bundle bundle2 = (Bundle) ZeusTransformUtils.preCheckCast(d2.get(i2), Bundle.class, "com.byted.broadcast.lite");
                if (bundle2 != null) {
                    b(bundle2);
                    this.d.add(bundle2);
                    ArrayList<Room> arrayList = this.c;
                    Room room = new Room();
                    i = i2;
                    room.setId(bundle2.getLong("live.intent.extra.ROOM_ID", 0L));
                    room.setIdStr(String.valueOf(room.getId()));
                    room.isFromRecommendCard = !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bundle2.getString("enter_from_merge_recommend", null), CharSequence.class, "com.byted.broadcast.lite"));
                    room.liveReason = bundle2.getString("live_reason", null);
                    User user = new User();
                    user.setId(bundle2.getString("anchor_id", ""));
                    user.setIdStr(user.getId());
                    room.setOwner(user);
                    SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_HANDLE_AD_IN_NewFeedStyleEntranceUtils;
                    l.b(settingKey, "LiveConfigSettingKeys.LI…NewFeedStyleEntranceUtils");
                    Object value = settingKey.getValue();
                    l.b(value, "LiveConfigSettingKeys.LI…dStyleEntranceUtils.value");
                    if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        room.adRawString = bundle2.getString("data_live_effect_ad_log_extra_string");
                        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(room.adRawString, CharSequence.class, "com.byted.broadcast.lite");
                        if (!(charSequence == null || charSequence.length() == 0)) {
                            bundle2.remove("data_live_effect_ad_log_extra_string");
                        }
                    }
                    arrayList.add(room);
                    this.e.add(new FeedItem());
                    hashSet.add(Long.valueOf(bundle2.getLong("live.intent.extra.ROOM_ID", 0L)));
                } else {
                    i = i2;
                }
                i2 = i + 1;
            }
            if (bundle.containsKey("live.intent.extra.HAS_MORE") && bundle.containsKey("live.intent.extra.MAX_TIME")) {
                com.bytedance.android.live.base.model.feed.a aVar = new com.bytedance.android.live.base.model.feed.a();
                aVar.hasMore = bundle.getBoolean("live.intent.extra.HAS_MORE", false);
                aVar.e = bundle.getLong("live.intent.extra.MAX_TIME", 0L);
                this.h = aVar;
            }
            if (StringUtils.isEmpty(bundle.getString("live.intent.extra.UNREAD_ID", ""))) {
                return;
            }
            com.bytedance.android.live.base.model.feed.a aVar2 = this.h;
            if (aVar2 != null) {
                aVar2.c = bundle.getString("live.intent.extra.UNREAD_ID", "");
            }
            com.bytedance.android.live.base.model.feed.a aVar3 = this.h;
            if (StringUtils.isEmpty(aVar3 != null ? aVar3.c : null)) {
                return;
            }
            com.bytedance.android.live.base.model.feed.a aVar4 = this.h;
            String str = aVar4 != null ? aVar4.c : null;
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            String str2 = charSequence2 == null || charSequence2.length() == 0 ? null : str;
            if (str2 != null) {
                ((Map) ZeusTransformUtils.preCheckCast(this.g, Map.class, "com.byted.broadcast.lite")).put(str2 + '_' + this.o, hashSet);
                this.o = this.o + 1;
            }
        }
    }

    private final void b(Bundle bundle) {
        boolean z = this.p;
        if (!z || bundle == null) {
            return;
        }
        bundle.putBoolean("live.intent.extra.FROM_NEW_STYLE", z);
        bundle.putString("enter_from_live_source", this.q);
        bundle.putString("live.intent.extra.FEED_URL", this.k);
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

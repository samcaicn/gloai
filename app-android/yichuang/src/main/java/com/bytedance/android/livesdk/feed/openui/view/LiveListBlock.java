package com.bytedance.android.livesdk.feed.openui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.FeedUrl;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.c_.b;
import com.bytedance.android.livesdk.feed.openui.LiveCoverConfigExtend;
import com.bytedance.android.livesdk.feed.openui.OpenFeedUiUtil;
import com.bytedance.android.livesdk.feed.openui.vm.FeedListViewModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.LiveCoverConfig;
import com.bytedance.android.livesdkapi.feed.model.OpenFeedParams;
import com.bytedance.android.livesdkapi.feed.ui.ILiveBlock;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.w;

/* compiled from: LiveListBlock.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020/H\u0002J\n\u00100\u001a\u0004\u0018\u000101H\u0002J\b\u00102\u001a\u000203H\u0016J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020\u001d05H\u0016J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u001d05H\u0016J\b\u00107\u001a\u00020+H\u0014J\b\u00108\u001a\u00020+H\u0014J\b\u00109\u001a\u00020+H\u0016R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0012\u001a\u0004\b%\u0010&R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/LiveListBlock;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveBlock;", "feedParams", "Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Lcom/bytedance/android/livesdkapi/feed/model/OpenFeedParams;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/bytedance/android/livesdk/feed/squarefeed/FeedLiveAdapter;", "getAdapter", "()Lcom/bytedance/android/livesdk/feed/squarefeed/FeedLiveAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "data", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "defaultBg", "getDefaultBg", "()I", "disposable", "Lio/reactivex/disposables/Disposable;", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "feedViewModel", "Lcom/bytedance/android/livesdk/feed/openui/vm/FeedListViewModel;", "getFeedViewModel", "()Lcom/bytedance/android/livesdk/feed/openui/vm/FeedListViewModel;", "feedViewModel$delegate", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "getLifecycleRegistry", "()Landroid/arch/lifecycle/LifecycleRegistry;", "lifecycleRegistry$delegate", "mOnItemRemoveListener", "Lcom/bytedance/android/livesdk/feed/datamanager/IFeedDataManager$OnItemRemoveListener;", "createCountDownObservable", "", "enterRoom", "room", "getItemDecoration", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "getLayoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "isEmpty", "Landroidx/lifecycle/LiveData;", "isError", "onAttachedToWindow", "onDetachedFromWindow", "refresh", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.view.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveListBlock extends FrameLayout implements LifecycleOwner, ILiveBlock {
    private final int a;
    private final kotlin.g b;
    private Disposable c;
    private final List<Room> d;
    private final kotlin.g e;
    private final b.a f;
    private final MutableLiveData<Boolean> g;
    private final kotlin.g h;
    private final OpenFeedParams i;
    private HashMap j;

    /* JADX INFO: Access modifiers changed from: private */
    public final com.bytedance.android.livesdk.feed.squarefeed.b getAdapter() {
        return (com.bytedance.android.livesdk.feed.squarefeed.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.livesdk.feed.squarefeed.b.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedListViewModel getFeedViewModel() {
        return (FeedListViewModel) ZeusTransformUtils.preCheckCast(this.e.a(), FeedListViewModel.class, "com.byted.broadcast.lite");
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) ZeusTransformUtils.preCheckCast(this.b.a(), LifecycleRegistry.class, "com.byted.broadcast.lite");
    }

    public View a(int i) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.j.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: LiveListBlock.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function1<FeedItem, Boolean> {
        final /* synthetic */ int a;
        final /* synthetic */ w.b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i, w.b bVar) {
            super(1);
            this.a = i;
            this.b = bVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(FeedItem feedItem) {
            l.d(feedItem, "<anonymous parameter 0>");
            w.b bVar = this.b;
            int i = bVar.a;
            bVar.a = i + 1;
            return i < this.a;
        }
    }

    /* compiled from: LiveListBlock.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/live/core/network/NetworkStat;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Observer<com.bytedance.android.live.core.d.b> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.core.d.b bVar) {
            if ((bVar != null ? bVar.a : null) == b.a.c) {
                LiveListBlock.this.g.postValue(true);
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_empty, "string", "ttlive_feed_empty"));
            } else {
                LiveListBlock.this.g.postValue(false);
            }
        }
    }

    public /* synthetic */ LiveListBlock(OpenFeedParams openFeedParams, Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(openFeedParams, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 8) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveListBlock(com.bytedance.android.livesdkapi.feed.model.OpenFeedParams r5, android.content.Context r6, android.util.AttributeSet r7, int r8) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.LiveListBlock.<init>(com.bytedance.android.livesdkapi.feed.model.OpenFeedParams, android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getDefaultBg, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* compiled from: LiveListBlock.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LifecycleRegistry;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<LifecycleRegistry> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LifecycleRegistry invoke() {
            return new LifecycleRegistry((LifecycleOwner) ZeusTransformUtils.preCheckCast(LiveListBlock.this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveListBlock.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/openui/vm/FeedListViewModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<FeedListViewModel> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FeedListViewModel invoke() {
            return new FeedListViewModel();
        }
    }

    /* compiled from: LiveListBlock.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "roomId", "", "kotlin.jvm.PlatformType", "onItemRemove"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements b.a {
        e() {
        }

        @Override // com.bytedance.android.livesdk.feed.c_.b.a
        public final void onItemRemove(final String str) {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(LiveListBlock.this.getFeedViewModel().a((com.bytedance.android.live.core.a_.g) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.a_.g<FeedItem>() { // from class: com.bytedance.android.livesdk.feed.openui.view.c.e.1
                public /* synthetic */ boolean test(Object obj) {
                    return a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"));
                }

                public final boolean a(FeedItem feedItem2) {
                    l.d(feedItem2, "it");
                    Room room = feedItem2.getRoom();
                    return l.a(room != null ? String.valueOf(room.getId()) : null, str);
                }
            }, com.bytedance.android.live.core.a_.g.class, "com.byted.broadcast.lite")), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem != null) {
                LiveListBlock.this.getFeedViewModel().a(feedItem);
            }
        }
    }

    /* compiled from: LiveListBlock.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/squarefeed/FeedLiveAdapter;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<com.bytedance.android.livesdk.feed.squarefeed.b> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.livesdk.feed.squarefeed.b invoke() {
            return new com.bytedance.android.livesdk.feed.squarefeed.c(null, LiveListBlock.this.i.getFeedStyle(), (IFeedLiveParams) ZeusTransformUtils.preCheckCast(new IFeedLiveParams() { // from class: com.bytedance.android.livesdk.feed.openui.view.c.a.1
                @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
                public String k() {
                    return "";
                }

                @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
                /* renamed from: d */
                public com.bytedance.android.livesdk.feed.k_.f getQ() {
                    return new com.bytedance.android.livesdk.feed.k_.f();
                }

                @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
                public FeedType g() {
                    return LiveListBlock.this.i.getFeedType();
                }

                @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
                public LiveCoverConfig h() {
                    return (LiveCoverConfig) ZeusTransformUtils.preCheckCast(new LiveCoverConfigExtend(false, false, false, null, false, false, false, 63, null), LiveCoverConfig.class, "com.byted.broadcast.lite");
                }

                @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
                public String i() {
                    return LiveListBlock.this.i.getFeedType() == FeedType.FOLLOW_FEED ? "homepage_follow" : "homepage_hot";
                }

                @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
                public String j() {
                    return "live_window_" + LiveListBlock.this.getAdapter().f();
                }

                @Override // com.bytedance.android.livesdk.feed.IFeedLiveParams
                public String l() {
                    SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_FEED_HOMEPEGE_HOT_CLICK;
                    l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_HOMEPEGE_HOT_CLICK");
                    String str = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
                    return str != null ? str : "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=94349539470&hidden_banner=1";
                }
            }, IFeedLiveParams.class, "com.byted.broadcast.lite")).a();
        }
    }

    private final RecyclerView.ItemDecoration getItemDecoration() {
        FeedStyle feedStyle = this.i.getFeedStyle();
        if (feedStyle == null) {
            feedStyle = FeedStyle.DOUBLE_LIST_D;
        }
        return (RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(OpenFeedUiUtil.a(feedStyle, this.i.getFeedItemDecorationHorizontal(), this.i.getFeedItemDecorationVertical()), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveListBlock.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/feed/openui/view/LiveListBlock$getLayoutManager$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends GridLayoutManager.SpanSizeLookup {
        c() {
        }

        public int getSpanSize(int position) {
            int itemViewType = LiveListBlock.this.getAdapter().getItemViewType(position);
            return (itemViewType == ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_douyin, "layout", "ttlive_item_feed_live_small_douyin") || itemViewType == ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_xg, "layout", "ttlive_item_feed_live_small_xg")) ? 1 : 2;
        }
    }

    private final RecyclerView.LayoutManager getLayoutManager() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2);
        gridLayoutManager.setSpanSizeLookup((GridLayoutManager.SpanSizeLookup) ZeusTransformUtils.preCheckCast(new c(), GridLayoutManager.SpanSizeLookup.class, "com.byted.broadcast.lite"));
        return (RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(gridLayoutManager, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite");
    }

    public LiveData<Boolean> isEmpty() {
        com.bytedance.android.live.core.e.b e2 = getFeedViewModel().e();
        l.b(e2, "feedViewModel.listing()");
        LiveData<Boolean> f2 = e2.f();
        l.b(f2, "feedViewModel.listing().isEmpty");
        return f2;
    }

    public LiveData<Boolean> isError() {
        return (LiveData) ZeusTransformUtils.preCheckCast(this.g, LiveData.class, "com.byted.broadcast.lite");
    }

    public void refresh() {
        String a2;
        if (this.i.getFeedType() == FeedType.FOLLOW_FEED) {
            a2 = p.a.a(1001);
        } else {
            a2 = p.a.a(1004);
        }
        String str = "homepage_follow-live_cover";
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (this.i.getFeedType() == FeedType.FOLLOW_FEED) {
            map.put("content_type", 3);
        } else {
            map.put("content_type", 0);
        }
        w.b bVar = new w.b();
        bVar.a = 0;
        getFeedViewModel().a((Function1<? super FeedItem, Boolean>) ZeusTransformUtils.preCheckCast(new f(4, bVar), Function1.class, "com.byted.broadcast.lite"));
        getFeedViewModel().a(a2, str, map);
        getFeedViewModel().b().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getLifecycleRegistry().markState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Disposable disposable;
        com.bytedance.android.livesdk.feed.c_.b y;
        com.bytedance.android.livesdk.feed.squarefeed.b adapter = getAdapter();
        if (adapter != null && (y = adapter.y()) != null) {
            y.b(this.f);
        }
        super.onDetachedFromWindow();
        getLifecycleRegistry().markState(Lifecycle.State.DESTROYED);
        Disposable disposable2 = this.c;
        if (disposable2 == null || disposable2.isDisposed() || (disposable = this.c) == null) {
            return;
        }
        disposable.dispose();
    }

    public Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(getLifecycleRegistry(), Lifecycle.class, "com.byted.broadcast.lite");
    }
}

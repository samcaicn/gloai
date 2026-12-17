package com.bytedance.android.livesdk.feed.openui.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.openui.adapter.HorizontalListAdapter;
import com.bytedance.android.livesdk.feed.openui.vm.RoomListViewModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomIntentBuilder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.model.HorFollowListParams;
import com.bytedance.android.livesdkapi.feed.ui.ILiveBlock;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: HorizontalLiveListView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010/\u001a\u000200H\u0002J\u001a\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000104H\u0002J\b\u00105\u001a\u000206H\u0016J\u000e\u00107\u001a\b\u0012\u0004\u0012\u00020 08H\u0016J\u000e\u00109\u001a\b\u0012\u0004\u0012\u00020 08H\u0016J\b\u0010:\u001a\u000200H\u0014J\b\u0010;\u001a\u000200H\u0014J\b\u0010<\u001a\u000200H\u0016J\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000b08R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b#\u0010$R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b)\u0010*R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020 0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/view/HorizontalLiveListView;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/bytedance/android/livesdkapi/feed/ui/ILiveBlock;", "feedParams", "Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Lcom/bytedance/android/livesdkapi/feed/model/HorFollowListParams;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/bytedance/android/livesdk/feed/openui/adapter/HorizontalListAdapter;", "getAdapter", "()Lcom/bytedance/android/livesdk/feed/openui/adapter/HorizontalListAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "data", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "defaultBg", "getDefaultBg", "()I", "disposable", "Lio/reactivex/disposables/Disposable;", "enterFromMerge", "", "enterMethod", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "feedViewModel", "Lcom/bytedance/android/livesdk/feed/openui/vm/RoomListViewModel;", "getFeedViewModel", "()Lcom/bytedance/android/livesdk/feed/openui/vm/RoomListViewModel;", "feedViewModel$delegate", "isEmptyLiveData", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "getLifecycleRegistry", "()Landroid/arch/lifecycle/LifecycleRegistry;", "lifecycleRegistry$delegate", "listingEmptyObserver", "Landroidx/lifecycle/Observer;", "roomCountLiveData", "createCountDownObservable", "", "enterRoom", "room", "outBundle", "Landroid/os/Bundle;", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "isEmpty", "Landroidx/lifecycle/LiveData;", "isError", "onAttachedToWindow", "onDetachedFromWindow", "refresh", "roomCount", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.view.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HorizontalLiveListView extends FrameLayout implements LifecycleOwner, ILiveBlock {
    private final int a;
    private final g b;
    private Disposable c;
    private final List<Room> d;
    private String e;
    private final String f;
    private final g g;
    private final MutableLiveData<Boolean> h;
    private final g i;
    private final MutableLiveData<Boolean> j;
    private final Observer<Boolean> k;
    private final MutableLiveData<Integer> l;
    private final HorFollowListParams m;
    private HashMap n;

    private final HorizontalListAdapter getAdapter() {
        return (HorizontalListAdapter) ZeusTransformUtils.preCheckCast(this.i.a(), HorizontalListAdapter.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RoomListViewModel getFeedViewModel() {
        return (RoomListViewModel) ZeusTransformUtils.preCheckCast(this.g.a(), RoomListViewModel.class, "com.byted.broadcast.lite");
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) ZeusTransformUtils.preCheckCast(this.b.a(), LifecycleRegistry.class, "com.byted.broadcast.lite");
    }

    public View a(int i) {
        if (this.n == null) {
            this.n = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.n.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HorizontalLiveListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/openui/adapter/HorizontalListAdapter;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function0<HorizontalListAdapter> {
        a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HorizontalLiveListView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "pos", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.feed.openui.view.b$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function2<Room, Integer, ab> {
            AnonymousClass1() {
                super(2);
            }

            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
                return ab.a;
            }

            public final void a(Room room, int i) {
                l.d(room, "it");
                if (PangleAdLogger.a.a().a(room.getId())) {
                    PangleAdLogger.a.a().b(room, "banner_ad", Integer.valueOf(i));
                }
                HorizontalLiveListView.this.a(room, HorizontalLiveListView.this.m.getBundle());
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HorizontalListAdapter invoke() {
            return new HorizontalListAdapter(HorizontalLiveListView.this.m.getBackgroundColor(), HorizontalLiveListView.this.m.getLiveTagColor(), HorizontalLiveListView.this.m.getLiveTagRadius(), HorizontalLiveListView.this.m.getLiveTvNicknameColor(), HorizontalLiveListView.this.m.getLiveUseNewStyle(), HorizontalLiveListView.this.m.getAvatarBorderAnimController(), (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function2.class, "com.byted.broadcast.lite"), HorizontalLiveListView.this.e, HorizontalLiveListView.this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HorizontalLiveListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Integer> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            HorizontalLiveListView.this.refresh();
        }
    }

    /* compiled from: HorizontalLiveListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Observer<Boolean> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            HorizontalLiveListView.this.j.postValue(bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HorizontalLiveListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/live/core/network/NetworkStat;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Observer<com.bytedance.android.live.core.d.b> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.core.d.b bVar) {
            if ((bVar != null ? bVar.a : null) == b.a.c) {
                HorizontalLiveListView.this.h.postValue(true);
                Integer liveUseNewStyle = HorizontalLiveListView.this.m.getLiveUseNewStyle();
                if (liveUseNewStyle == null || liveUseNewStyle.intValue() != 1) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_feed_empty, "string", "ttlive_feed_empty"));
                }
            } else {
                HorizontalLiveListView.this.h.postValue(false);
            }
            if ((bVar != null ? bVar.a : null) == b.a.b) {
                MutableLiveData mutableLiveData = HorizontalLiveListView.this.l;
                com.bytedance.android.live.core.e.b e = HorizontalLiveListView.this.getFeedViewModel().e();
                mutableLiveData.postValue(e != null ? Integer.valueOf(e.j()) : 0);
            }
        }
    }

    public /* synthetic */ HorizontalLiveListView(HorFollowListParams horFollowListParams, Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(horFollowListParams, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 8) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HorizontalLiveListView(com.bytedance.android.livesdkapi.feed.model.HorFollowListParams r6, android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.openui.view.HorizontalLiveListView.<init>(com.bytedance.android.livesdkapi.feed.model.HorFollowListParams, android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getDefaultBg, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* compiled from: HorizontalLiveListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LifecycleRegistry;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<LifecycleRegistry> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LifecycleRegistry invoke() {
            return new LifecycleRegistry((LifecycleOwner) ZeusTransformUtils.preCheckCast(HorizontalLiveListView.this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: HorizontalLiveListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/feed/openui/vm/RoomListViewModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.openui.view.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<RoomListViewModel> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RoomListViewModel invoke() {
            return new RoomListViewModel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Room room, Bundle bundle) {
        String string;
        Bundle bundle2 = new Bundle();
        bundle2.putString(DefaultLivePlayerActivity.LOG_PB, room.getLog_pb());
        bundle2.putString("request_id", room.getRequestId());
        bundle2.putString("enter_from_merge", this.e);
        bundle2.putString("enter_method", this.f);
        bundle2.putString("anchor_id", room.getOwnerUserId());
        SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_FEED_TOP_PORTRAINT_CLICK;
        l.b(settingKey, "LiveConfigSettingKeys.LI…_FEED_TOP_PORTRAINT_CLICK");
        String str = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160007&hidden_banner=1&content_type=1";
        }
        bundle2.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", str);
        Bundle buildBundle = LiveRoomIntentBuilder.buildBundle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), room, "homepage_hot", bundle2);
        if (buildBundle == null || TTLiveSDK.hostService() == null || TTLiveSDK.hostService().action() == null) {
            return;
        }
        buildBundle.putAll(ArgumentsBuilder.buildRoomArgs(room));
        if (buildBundle.get("live.intent.extra.USER_ID") == null) {
            buildBundle.putString("live.intent.extra.USER_ID", room.getOwnerUserId());
        }
        if (this.m.getFeedType() == FeedType.FOLLOW_FEED) {
            com.bytedance.android.live.core.e.b e2 = getFeedViewModel().e();
            int j = e2 != null ? e2.j() : 0;
            this.d.clear();
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>(j);
            for (int i = 0; i < j; i++) {
                Room room2 = (Room) ZeusTransformUtils.preCheckCast(getFeedViewModel().a(i), Room.class, "com.byted.broadcast.lite");
                if (room2 != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putLong("live.intent.extra.ROOM_ID", room.getId());
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room2.adRawString, CharSequence.class, "com.byted.broadcast.lite"))) {
                        bundle3.putString("data_live_effect_ad_log_extra_string", room2.adRawString);
                    }
                    sparseArray.put(i, bundle3);
                    this.d.add(room2);
                }
            }
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                collection.add(Long.valueOf(((Room) ZeusTransformUtils.preCheckCast(it.next(), Room.class, "com.byted.broadcast.lite")).getId()));
            }
            buildBundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", s.c((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite")));
            buildBundle.putBoolean("live.intent.extra.FORCE_NO_RECOMMEND_DRAW", true);
            buildBundle.putSparseParcelableArray("live.intent.extra.MORE_BUNDLE", sparseArray);
        }
        com.bytedance.android.livesdk.feed.log.b.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle2);
        if (PangleAdLogger.a.a().a(room.getId())) {
            buildBundle.putString("source", "ad_union");
            buildBundle.putString("ad_data_params", room.adRawString);
        }
        if (bundle != null && (string = bundle.getString("live.intent.extra.ENTER_ROOM_ENTER_FROM_TOB")) != null) {
            buildBundle.putString("live.intent.extra.ENTER_ROOM_ENTER_FROM_TOB", string);
        }
        TTLiveSDK.hostService().action().startLive((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), room.getId(), buildBundle);
    }

    public LiveData<Boolean> isEmpty() {
        return (LiveData) ZeusTransformUtils.preCheckCast(this.j, LiveData.class, "com.byted.broadcast.lite");
    }

    public LiveData<Boolean> isError() {
        return (LiveData) ZeusTransformUtils.preCheckCast(this.h, LiveData.class, "com.byted.broadcast.lite");
    }

    public final LiveData<Integer> a() {
        return (LiveData) ZeusTransformUtils.preCheckCast(this.l, LiveData.class, "com.byted.broadcast.lite");
    }

    public void refresh() {
        LiveData h = getFeedViewModel().h();
        l.b(h, "feedViewModel.isDataEmpty");
        if (l.a((Boolean) ZeusTransformUtils.preCheckCast(h.getValue(), Boolean.class, "com.byted.broadcast.lite"), false)) {
            getFeedViewModel().f();
            return;
        }
        String a2 = com.bytedance.android.live.core.feed.LiveFeedOutFlowHelper.a(this.e, this.f, (FeedType) null, 4, (Object) null);
        String str = this.e + '-' + this.f;
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("content_type", 1);
        getFeedViewModel().a(a2, str, map);
        if (this.m.getFeedType() == FeedType.FOLLOW_FEED) {
            b();
        }
        getFeedViewModel().b().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.e.b e2 = getFeedViewModel().e();
        l.b(e2, "feedViewModel.listing()");
        e2.f().removeObserver(this.k);
        com.bytedance.android.live.core.e.b e3 = getFeedViewModel().e();
        l.b(e3, "feedViewModel.listing()");
        e3.f().observeForever(this.k);
    }

    private final void b() {
        Disposable disposable;
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
            disposable.dispose();
        }
        this.c = Observable.just(1).delay(300000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getLifecycleRegistry().markState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Disposable disposable;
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

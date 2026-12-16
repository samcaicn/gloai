package com.bytedance.android.live.effect.beauty.smallitem;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.effect.LiveComposerUtils;
import com.bytedance.android.live.effect.LiveSmallItemBeautyHelper;
import com.bytedance.android.live.effect.api.IHostLiveService;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter;
import com.bytedance.android.live.effect.event.LiveBeautyPanelRefreshEvent;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.template.BeautyTemplate;
import com.bytedance.android.live.effect.utils.EffectLogHelper;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: LiveSmallItemBeautyFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\n\u0018\u0000 J2\u00020\u0001:\u0001JB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010.\u001a\u00020\u0004H\u0002J\u0006\u0010/\u001a\u000200J&\u00101\u001a\u0004\u0018\u00010\u000f2\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u000200H\u0016J\u0010\u00109\u001a\u0002002\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u000200H\u0016J\b\u0010=\u001a\u000200H\u0002J\b\u0010>\u001a\u000200H\u0016J\u001a\u0010?\u001a\u0002002\u0006\u0010@\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u0010A\u001a\u000200H\u0002J\b\u0010B\u001a\u000200H\u0002J\u0010\u0010C\u001a\u0002002\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u000200H\u0002J\u0010\u0010G\u001a\u0002002\u0006\u0010H\u001a\u00020)H\u0002J\b\u0010I\u001a\u000200H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b\u001f\u0010\u0016R\u001b\u0010!\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b\"\u0010#R\u000e\u0010%\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006K"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "()V", "beautyAdapter", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter;", "getBeautyAdapter", "()Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter;", "beautyAdapter$delegate", "Lkotlin/Lazy;", "beautyLoadCallback", "com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment$beautyLoadCallback$1", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment$beautyLoadCallback$1;", "customBeautySeekBar", "Lcom/bytedance/android/live/effect/base/AdjustPercentBar;", "customResetView", "Landroid/view/View;", "effectEnterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "itemLayoutId", "", "resetIcon", "getResetIcon", "()Landroid/view/View;", "setResetIcon", "(Landroid/view/View;)V", "resetText", "getResetText", "setResetText", "selectSticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "smallItemBeautyResetView", "getSmallItemBeautyResetView", "smallItemBeautyResetView$delegate", "smallItemBeautySeekBar", "getSmallItemBeautySeekBar", "()Lcom/bytedance/android/live/effect/base/AdjustPercentBar;", "smallItemBeautySeekBar$delegate", "subItemLayoutId", "subscribe", "Lio/reactivex/disposables/Disposable;", "useNewStyle", "", "getUseNewStyle", "()Z", "setUseNewStyle", "(Z)V", "initAdapter", "initView", "", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/bytedance/android/live/effect/event/LiveBeautyPanelRefreshEvent;", "onPause", "onResetClick", "onResume", "onViewCreated", "view", "refreshView", "registerEvent", "reportResetEvent", "eventName", "", "reset", "resetViewStateChanged", "hasChanged", "setSeekBarPercent", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSmallItemBeautyFragment extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3910a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f3911b;

    /* renamed from: c, reason: collision with root package name */
    private Disposable f3912c;
    private Sticker d;
    private View e;
    private AdjustPercentBar f;
    private EffectEnterContext i;
    private View m;
    private View n;
    private HashMap p;
    private int g = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_external_beauty_small_item, "layout", "ttlive_effect_item_external_beauty_small_item");
    private int h = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_beauty_small_item, "layout", "ttlive_effect_item_beauty_small_item");
    private final kotlin.g j = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g k = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new l(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new k(), Function0.class, "com.byted.broadcast.lite"));
    private final c o = new c();

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveSmallItemBeautyAdapter f() {
        return (LiveSmallItemBeautyAdapter) ZeusTransformUtils.preCheckCast(this.j.a(), LiveSmallItemBeautyAdapter.class, "com.byted.broadcast.lite");
    }

    public View a(int i2) {
        if (this.p == null) {
            this.p = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.p.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.p.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final AdjustPercentBar b() {
        return (AdjustPercentBar) ZeusTransformUtils.preCheckCast(this.k.a(), AdjustPercentBar.class, "com.byted.broadcast.lite");
    }

    public final View c() {
        return (View) ZeusTransformUtils.preCheckCast(this.l.a(), View.class, "com.byted.broadcast.lite");
    }

    public void e() {
        HashMap hashMap = this.p;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "Lcom/bytedance/android/live/effect/event/LiveBeautyPanelRefreshEvent;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j<T> implements Consumer<LiveBeautyPanelRefreshEvent> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((LiveBeautyPanelRefreshEvent) ZeusTransformUtils.preCheckCast(obj, LiveBeautyPanelRefreshEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(LiveBeautyPanelRefreshEvent liveBeautyPanelRefreshEvent) {
            kotlin.jvm.internal.l.d(liveBeautyPanelRefreshEvent, NotificationCompat.CATEGORY_EVENT);
            LiveSmallItemBeautyFragment.this.a(liveBeautyPanelRefreshEvent);
        }
    }

    public final void a(boolean z) {
        this.f3911b = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF3911b() {
        return this.f3911b;
    }

    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<LiveSmallItemBeautyAdapter> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSmallItemBeautyAdapter invoke() {
            return LiveSmallItemBeautyFragment.this.g();
        }
    }

    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/base/AdjustPercentBar;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l extends m implements Function0<AdjustPercentBar> {
        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AdjustPercentBar invoke() {
            if (LiveSmallItemBeautyFragment.this.f != null) {
                AdjustPercentBar adjustPercentBar = LiveSmallItemBeautyFragment.this.f;
                if (adjustPercentBar != null) {
                    return adjustPercentBar;
                }
                kotlin.jvm.internal.l.a();
                return adjustPercentBar;
            }
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSmallItemBeautyFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_view_beauty_small_item_seekbar, "layout", "ttlive_effect_view_beauty_small_item_seekbar"), (ViewGroup) null, "com.byted.broadcast.lite");
            if (inflate != null) {
                return (AdjustPercentBar) ZeusTransformUtils.preCheckCast(inflate, AdjustPercentBar.class, "com.byted.broadcast.lite");
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.effect.base.AdjustPercentBar");
        }
    }

    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k extends m implements Function0<View> {
        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            if (LiveSmallItemBeautyFragment.this.e != null) {
                View view = LiveSmallItemBeautyFragment.this.e;
                if (view != null) {
                    return view;
                }
                kotlin.jvm.internal.l.a();
                return view;
            }
            return ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSmallItemBeautyFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_view_beauty_small_item_reset, "layout", "ttlive_effect_view_beauty_small_item_reset"), (ViewGroup) null, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment$beautyLoadCallback$1", "Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyLoadCallback;", "onError", "", "onSuccess", "stickerList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements LiveSmallItemBeautyHelper.c {
        c() {
        }

        @Override // com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.c
        public void a(List<Sticker> list) {
            List<Sticker> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list2, "stickerList");
            LiveSmallItemBeautyFragment.this.f().a(list2);
            if (LiveSmallItemBeautyFragment.this.d == null) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.h;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_ENABLE_BEAUTY");
                Object value = cVar.getValue();
                kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIVE_ENABLE_BEAUTY.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    LiveSmallItemBeautyFragment.this.d = (Sticker) ZeusTransformUtils.preCheckCast(list2.get(0), Sticker.class, "com.byted.broadcast.lite");
                }
            }
            if (((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveSmallItemBeautyFragment.this.a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_loading_view, "id", "small_item_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite")) != null) {
                LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveSmallItemBeautyFragment.this.a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_loading_view, "id", "small_item_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(loadingStatusView, "small_item_beauty_loading_view");
                loadingStatusView.setVisibility(8);
            }
            LiveSmallItemBeautyFragment.this.h();
            if (LiveSmallItemBeautyFragment.this.getF3911b()) {
                LiveSmallItemBeautyFragment.this.a(new LiveBeautyPanelRefreshEvent());
            }
            EffectEnterContext effectEnterContext = LiveSmallItemBeautyFragment.this.i;
            if (effectEnterContext != null) {
                EffectLogHelper.a(effectEnterContext.getF3842b(), effectEnterContext.getF3843c());
            }
        }

        @Override // com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.c
        public void a() {
            LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveSmallItemBeautyFragment.this.a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_loading_view, "id", "small_item_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite");
            if (loadingStatusView != null) {
                loadingStatusView.e();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        if (this.f3911b) {
            l();
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_beauty_small_item_video, "layout", "ttlive_effect_fragment_beauty_small_item_video"), container, false, "com.byted.broadcast.lite");
        }
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_beauty_small_item, "layout", "ttlive_effect_fragment_beauty_small_item"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        LiveSmallItemBeautyHelper.a(LiveEffectContext.f3807a.c().b(), (LiveSmallItemBeautyHelper.c) ZeusTransformUtils.preCheckCast(this.o, LiveSmallItemBeautyHelper.c.class, "com.byted.broadcast.lite"), (String) null, this.i, 2, (Object) null);
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f().a();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onPause() {
        f().b();
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        Disposable disposable = this.f3912c;
        if (disposable != null) {
            disposable.isDisposed();
        }
        Disposable disposable2 = this.f3912c;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        super.onDestroy();
    }

    public final void d() {
        View inflate;
        if (LiveComposerMonitor.b()) {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_broadcast_beauty_panel_error_layout, "layout", "ttlive_effect_broadcast_beauty_panel_error_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        } else {
            inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.liveuikit_layout_loading_error, "layout", "liveuikit_layout_loading_error"), (ViewGroup) null, "com.byted.broadcast.lite");
        }
        inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_loading_view, "id", "small_item_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).setBuilder(LoadingStatusView.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).c(inflate).b(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_effect_default_list_progressbar_size, "dimen", "ttlive_effect_default_list_progressbar_size"))));
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_loading_view, "id", "small_item_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).c();
        b().a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_progress_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_progress_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_progress_bg_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_progress_bg_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_circle_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_circle_color")));
        if (this.f3911b) {
            b().setDefaultCircleConfig(ZeusTransformUtils.mapRes(R.color.white, "color", "white"));
            b().setDefaultCircleRadius(an.a(4.0f));
        }
        this.m = c().findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        this.n = c().findViewById(ZeusTransformUtils.mapRes(R.id.reset_text, "id", "reset_text"));
        b().setOnLevelChangeListener((AdjustPercentBar.b) ZeusTransformUtils.preCheckCast(new f(), AdjustPercentBar.b.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView, "small_item_beauty_recycle_view");
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(recyclerView2, "small_item_beauty_recycle_view");
        recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(f(), RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        if (this.f3911b) {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite")).addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.effect.beauty.smallitem.e(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
        } else {
            SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
            kotlin.jvm.internal.l.b(settingKey, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                ((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite")).addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.effect.beauty.smallitem.d(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
            }
        }
        c().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveSmallItemBeautyHelper.a(LiveEffectContext.f3807a.c().b(), (LiveSmallItemBeautyHelper.c) ZeusTransformUtils.preCheckCast(LiveSmallItemBeautyFragment.this.o, LiveSmallItemBeautyHelper.c.class, "com.byted.broadcast.lite"), (String) null, LiveSmallItemBeautyFragment.this.i, 2, (Object) null);
        }
    }

    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment$initView$2", "Lcom/bytedance/android/live/effect/base/AdjustPercentBar$OnLevelChangeListener;", "onChanged", "", "level", "", "onFreeze", "onTouched", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements AdjustPercentBar.b {
        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void a() {
        }

        f() {
        }

        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void a(int i) {
            String str;
            Sticker.ComposerConfig smallItemConfig;
            if (LiveSmallItemBeautyFragment.this.d == null) {
                return;
            }
            LiveBeautyLogger.a(false);
            ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
            String str2 = StickerPanel.e;
            Sticker sticker = LiveSmallItemBeautyFragment.this.d;
            if (sticker == null) {
                kotlin.jvm.internal.l.a();
            }
            Sticker sticker2 = LiveSmallItemBeautyFragment.this.d;
            if (sticker2 == null || (smallItemConfig = sticker2.getSmallItemConfig()) == null || (str = smallItemConfig.getTag()) == null) {
                str = "";
            }
            Sticker sticker3 = LiveSmallItemBeautyFragment.this.d;
            if (sticker3 == null) {
                kotlin.jvm.internal.l.a();
            }
            b2.a(str2, sticker, str, LiveComposerUtils.a(sticker3, i));
        }

        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void b(int i) {
            if (LiveSmallItemBeautyFragment.this.d != null) {
                LiveComposerMonitor liveComposerMonitor = LiveComposerMonitor.f4001a;
                String str = StickerPanel.e;
                Sticker sticker = LiveSmallItemBeautyFragment.this.d;
                if (sticker == null) {
                    kotlin.jvm.internal.l.a();
                }
                LiveComposerMonitor.a(liveComposerMonitor, str, sticker, i, false, 8, null);
            }
            LiveSmallItemBeautyFragment.this.a(new LiveBeautyPanelRefreshEvent());
            if (LiveSmallItemBeautyFragment.this.getF3911b()) {
                LiveSmallItemBeautyFragment.this.f().notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveSmallItemBeautyFragment.this.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveSmallItemBeautyAdapter g() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.h;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_ENABLE_BEAUTY");
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite");
        int i2 = this.g;
        int i3 = this.h;
        kotlin.jvm.internal.l.b(bool, "enable");
        LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapter = new LiveSmallItemBeautyAdapter(i2, i3, bool.booleanValue());
        liveSmallItemBeautyAdapter.a((LiveSmallItemBeautyAdapter.c) ZeusTransformUtils.preCheckCast(new d(), LiveSmallItemBeautyAdapter.c.class, "com.byted.broadcast.lite"));
        return liveSmallItemBeautyAdapter;
    }

    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment$initAdapter$1", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$OnSelectItemChangeListener;", "onChange", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "onEnableChange", "enable", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements LiveSmallItemBeautyAdapter.c {
        d() {
        }

        @Override // com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter.c
        public void a(Sticker sticker) {
            LiveSmallItemBeautyFragment.this.d = sticker;
            LiveSmallItemBeautyFragment.this.h();
        }

        @Override // com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter.c
        public void a(boolean z) {
            if (!kotlin.jvm.internal.l.a(Boolean.valueOf(z), (Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.h.getValue(), Boolean.class, "com.byted.broadcast.lite"))) {
                IHostLiveService b2 = LiveEffectContext.f3807a.a().b();
                HashMap<String, String> hashMap = new HashMap<>();
                hashMap.put(NotificationCompat.CATEGORY_STATUS, z ? "on" : "off");
                b2.a("livesdk_enable_beautify", hashMap);
            }
            com.bytedance.android.live.effect.base.a.a.h.setValue(Boolean.valueOf(z));
            LiveSmallItemBeautyFragment.this.h();
            if (!z) {
                au.a("美颜效果已关闭");
            }
            LiveEffectContext.f3807a.a().b().a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        String str;
        Sticker.ComposerConfig smallItemConfig;
        Sticker.ComposerConfig smallItemConfig2;
        Sticker.ComposerConfig smallItemConfig3;
        String tag;
        if (b() == null) {
            return;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.h;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_ENABLE_BEAUTY");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            b().setVisibility(8);
            if (((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite")) != null) {
                RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(recyclerView, "small_item_beauty_recycle_view");
                recyclerView.setAlpha(0.75f);
            }
            LiveEffectContext.f3807a.b().a(false);
            return;
        }
        if (((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite")) != null) {
            RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(recyclerView2, "small_item_beauty_recycle_view");
            recyclerView2.setAlpha(1.0f);
        }
        LiveEffectContext.f3807a.b().a(false);
        if (LiveEffectContext.f3807a.b().a(StickerPanel.e) > 0) {
            b().setVisibility(8);
            return;
        }
        Sticker sticker = this.d;
        Integer num = null;
        if ((sticker != null ? sticker.getSmallItemConfig() : null) == null) {
            b().setVisibility(8);
            return;
        }
        b().setVisibility(0);
        if (this.f3911b) {
            i();
            return;
        }
        ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
        Sticker sticker2 = this.d;
        String str2 = "";
        if (sticker2 == null || (str = sticker2.getEffectId()) == null) {
            str = "";
        }
        Sticker sticker3 = this.d;
        if (sticker3 != null && (smallItemConfig3 = sticker3.getSmallItemConfig()) != null && (tag = smallItemConfig3.getTag()) != null) {
            str2 = tag;
        }
        Float a2 = b2.a(str, str2);
        if (a2 == null) {
            Sticker sticker4 = this.d;
            if (sticker4 == null) {
                kotlin.jvm.internal.l.a();
            }
            Sticker sticker5 = this.d;
            if (sticker5 != null && (smallItemConfig2 = sticker5.getSmallItemConfig()) != null) {
                num = Integer.valueOf(smallItemConfig2.getDefaultValue());
            }
            if (num == null) {
                kotlin.jvm.internal.l.a();
            }
            a2 = Float.valueOf(LiveComposerUtils.a(sticker4, num.intValue()));
        }
        AdjustPercentBar b3 = b();
        Sticker sticker6 = this.d;
        if (sticker6 == null) {
            kotlin.jvm.internal.l.a();
        }
        b3.setPercent(LiveComposerUtils.a(sticker6, a2.floatValue()));
        Sticker sticker7 = this.d;
        if (sticker7 != null && (smallItemConfig = sticker7.getSmallItemConfig()) != null && smallItemConfig.getDoubleDirection()) {
            b().a(50, -50, 0, false);
        } else {
            b().a(100, 0, 0, true);
        }
        ILiveComposerManager b4 = LiveEffectContext.f3807a.b();
        String str3 = StickerPanel.e;
        Sticker sticker8 = this.d;
        if (sticker8 == null) {
            kotlin.jvm.internal.l.a();
        }
        b4.a(str3, sticker8);
    }

    private final void i() {
        String str;
        Float valueOf;
        int b2;
        Sticker.ComposerConfig smallItemConfig;
        Sticker.ComposerConfig smallItemConfig2;
        Sticker.ComposerConfig smallItemConfig3;
        Sticker.ComposerConfig smallItemConfig4;
        String tag;
        ILiveComposerManager b3 = LiveEffectContext.f3807a.b();
        Sticker sticker = this.d;
        String str2 = "";
        if (sticker == null || (str = sticker.getEffectId()) == null) {
            str = "";
        }
        Sticker sticker2 = this.d;
        if (sticker2 != null && (smallItemConfig4 = sticker2.getSmallItemConfig()) != null && (tag = smallItemConfig4.getTag()) != null) {
            str2 = tag;
        }
        Float a2 = b3.a(str, str2);
        if (a2 == null) {
            Sticker sticker3 = this.d;
            if (((sticker3 == null || (smallItemConfig3 = sticker3.getSmallItemConfig()) == null) ? null : Integer.valueOf(smallItemConfig3.getDefaultValue())) == null) {
                kotlin.jvm.internal.l.a();
            }
            valueOf = Float.valueOf(r0.intValue());
        } else {
            valueOf = Float.valueOf(a2.floatValue() * 100.0f);
        }
        Sticker sticker4 = this.d;
        int c2 = LiveComposerUtils.c(sticker4 != null ? sticker4.getSmallItemConfig() : null, valueOf.floatValue());
        Sticker sticker5 = this.d;
        Sticker.ComposerConfig smallItemConfig5 = sticker5 != null ? sticker5.getSmallItemConfig() : null;
        Sticker sticker6 = this.d;
        int c3 = LiveComposerUtils.c(smallItemConfig5, (sticker6 == null || (smallItemConfig2 = sticker6.getSmallItemConfig()) == null) ? 0 : smallItemConfig2.getDefaultValue());
        Sticker sticker7 = this.d;
        if (sticker7 != null && (smallItemConfig = sticker7.getSmallItemConfig()) != null && smallItemConfig.getDoubleDirection()) {
            b2 = LiveComposerUtils.b(c2, 50, -50);
            b().a(50, -50, c3, false);
        } else {
            b2 = LiveComposerUtils.b(c2, 100, 0);
            b().a(100, 0, c3, true);
        }
        b().setPercent(b2);
        ILiveComposerManager b4 = LiveEffectContext.f3807a.b();
        String str3 = StickerPanel.e;
        Sticker sticker8 = this.d;
        if (sticker8 == null) {
            kotlin.jvm.internal.l.a();
        }
        b4.a(str3, sticker8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        f().a(true);
        ArrayList<Sticker> a2 = LiveEffectContext.f3807a.c().b().a();
        List<Sticker> b2 = LiveEffectContext.f3807a.c().b().b();
        Iterator<Sticker> it = a2.iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(it.next(), Sticker.class, "com.byted.broadcast.lite");
            if (sticker.isSubItem()) {
                if (b2.contains(sticker)) {
                    ILiveComposerManager b3 = LiveEffectContext.f3807a.b();
                    String str = StickerPanel.e;
                    kotlin.jvm.internal.l.b(sticker, "value");
                    b3.a(str, sticker);
                } else if (!b2.contains(sticker)) {
                    ILiveComposerManager b4 = LiveEffectContext.f3807a.b();
                    String str2 = StickerPanel.e;
                    kotlin.jvm.internal.l.b(sticker, "value");
                    b4.b(str2, sticker);
                }
            }
            ILiveComposerManager b5 = LiveEffectContext.f3807a.b();
            String str3 = StickerPanel.e;
            kotlin.jvm.internal.l.b(sticker, "value");
            Sticker.ComposerConfig smallItemConfig = sticker.getSmallItemConfig();
            if (smallItemConfig == null) {
                kotlin.jvm.internal.l.a();
            }
            String tag = smallItemConfig.getTag();
            Sticker.ComposerConfig smallItemConfig2 = sticker.getSmallItemConfig();
            if (smallItemConfig2 == null) {
                kotlin.jvm.internal.l.a();
            }
            b5.a(str3, sticker, tag, LiveComposerUtils.a(sticker, smallItemConfig2.getDefaultValue()));
            if (this.f3911b) {
                Sticker.ComposerConfig smallItemConfig3 = sticker.getSmallItemConfig();
                if (smallItemConfig3 == null) {
                    kotlin.jvm.internal.l.a();
                }
                int c2 = LiveComposerUtils.c(smallItemConfig3, sticker.getSmallItemConfig() != null ? r5.getDefaultValue() : 0.0f);
                if (sticker.isSubItem() && b2.contains(sticker)) {
                    LiveComposerMonitor.f4001a.a(StickerPanel.e, sticker, c2, true);
                } else {
                    LiveComposerMonitor.a(LiveComposerMonitor.f4001a, StickerPanel.e, sticker, c2, false, 8, null);
                }
                String effectId = sticker.getEffectId();
                Sticker sticker2 = this.d;
                if (kotlin.jvm.internal.l.a(effectId, sticker2 != null ? sticker2.getEffectId() : null)) {
                    b().setPercent(c2);
                }
            } else {
                String effectId2 = sticker.getEffectId();
                Sticker sticker3 = this.d;
                if (kotlin.jvm.internal.l.a(effectId2, sticker3 != null ? sticker3.getEffectId() : null)) {
                    AdjustPercentBar b6 = b();
                    Sticker.ComposerConfig smallItemConfig4 = sticker.getSmallItemConfig();
                    if (smallItemConfig4 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    b6.setPercent(smallItemConfig4.getDefaultValue());
                }
            }
            f().notifyDataSetChanged();
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(600L);
        rotateAnimation.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
        Animation animation = (Animation) ZeusTransformUtils.preCheckCast(rotateAnimation, Animation.class, "com.byted.broadcast.lite");
        if (this.f3911b) {
            b(false);
        } else {
            View view = this.m;
            if (view != null) {
                view.startAnimation(animation);
            }
        }
        a("live_beauty_reset_confirm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        al a2 = new al.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2).a(false).c((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_beauty_small_reset, "string", "ttlive_effect_live_beauty_small_reset")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_start_live_commodity_notice_button_cancel, "string", "ttlive_effect_live_start_live_commodity_notice_button_cancel")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(i.f3920a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_beauty_small_reset_dialog_content, "string", "ttlive_effect_live_beauty_small_reset_dialog_content")), CharSequence.class, "com.byted.broadcast.lite")).a((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_beauty_small_reset_dialog_title, "string", "ttlive_effect_live_beauty_small_reset_dialog_title")), CharSequence.class, "com.byted.broadcast.lite")).a();
        if (a2 != null) {
            a2.show();
        }
        a("live_beauty_reset");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements DialogInterface.OnClickListener {
        h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
            LiveSmallItemBeautyFragment.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final i f3920a = new i();

        i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (dialogInterface2 != null) {
                dialogInterface2.dismiss();
            }
        }
    }

    private final void a(String str) {
        IHostLiveService b2 = LiveEffectContext.f3807a.a().b();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("event_page", "live_take_detail");
        hashMap.put("evnet_type", "click");
        hashMap.put("evnet_belong", "live_take");
        b2.a(str, hashMap);
    }

    private final void l() {
        this.f3912c = com.bytedance.android.livesdk.ak.a.a().a(LiveBeautyPanelRefreshEvent.class).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LiveBeautyPanelRefreshEvent liveBeautyPanelRefreshEvent) {
        boolean z;
        Object obj;
        if (this.f3911b) {
            boolean d2 = LiveEffectContext.f3807a.b().d(StickerPanel.e);
            List<Sticker> b2 = LiveEffectContext.f3807a.b().b(StickerPanel.e);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LiveEffectContext.f3807a.c().b().b(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (!b2.contains((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite"))) {
                        break;
                    }
                }
            }
            boolean z2 = obj != null;
            if (!d2 && !z2) {
                z = false;
            }
            b(z);
        }
    }

    private final void b(boolean z) {
        View view = this.m;
        if (view != null) {
            view.setSelected(z);
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.setSelected(z);
        }
        c().setClickable(z);
    }

    /* compiled from: LiveSmallItemBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyFragment;", "beautyTemplate", "Lcom/bytedance/android/live/effect/template/BeautyTemplate;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ LiveSmallItemBeautyFragment a(a aVar, BeautyTemplate beautyTemplate, int i, Object obj) {
            if ((i & 1) != 0) {
                beautyTemplate = new BeautyTemplate(null, null, 0, 0, 15, null);
            }
            return aVar.a(beautyTemplate);
        }

        public final LiveSmallItemBeautyFragment a(BeautyTemplate beautyTemplate) {
            kotlin.jvm.internal.l.d(beautyTemplate, "beautyTemplate");
            LiveSmallItemBeautyFragment liveSmallItemBeautyFragment = new LiveSmallItemBeautyFragment();
            liveSmallItemBeautyFragment.e = beautyTemplate.getF4010b();
            liveSmallItemBeautyFragment.f = beautyTemplate.getF4011c();
            liveSmallItemBeautyFragment.g = beautyTemplate.getD();
            liveSmallItemBeautyFragment.h = beautyTemplate.getE();
            liveSmallItemBeautyFragment.i = beautyTemplate.getF4009a();
            return liveSmallItemBeautyFragment;
        }
    }
}

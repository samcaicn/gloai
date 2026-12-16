package com.bytedance.android.live.effect.beauty.makeups;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.LiveComposerUtils;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper;
import com.bytedance.android.live.effect.beauty.makeups.LiveMakeupsBeautyAdapter;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveMakeupsBeautyFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u001bH\u0016J\b\u0010&\u001a\u00020\u001bH\u0016J\u001a\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010)\u001a\u00020\u001bH\u0002J\b\u0010*\u001a\u00020\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\u0016R\u00020\u00000\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "()V", "beautyLoadCallback", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper$LiveBeautyLoadCallback;", "effectEnterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "eventPage", "", "inflater", "Landroid/view/LayoutInflater;", "getInflater", "()Landroid/view/LayoutInflater;", "inflater$delegate", "Lkotlin/Lazy;", "makeupsAdapter", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter;", "getMakeupsAdapter", "()Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter;", "makeupsAdapter$delegate", "seekBarViewHolderMap", "", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment$MakeupsViewHolder;", "selectSticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "initAdapter", "initView", "", "onCreateView", "Landroid/view/View;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "hidden", "", "onPause", "onResume", "onViewCreated", "view", "refreshView", "resetSelectSticker", "Companion", "MakeupsViewHolder", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveMakeupsBeautyFragment extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3862a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Sticker f3863b;
    private EffectEnterContext g;
    private HashMap i;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.g f3864c = h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g d = h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
    private final Map<String, b> e = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
    private String f = "live_take_detail";
    private final ILiveMakeupsBeautyHelper.b h = (ILiveMakeupsBeautyHelper.b) ZeusTransformUtils.preCheckCast(new c(), ILiveMakeupsBeautyHelper.b.class, "com.byted.broadcast.lite");

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveMakeupsBeautyAdapter b() {
        return (LiveMakeupsBeautyAdapter) ZeusTransformUtils.preCheckCast(this.f3864c.a(), LiveMakeupsBeautyAdapter.class, "com.byted.broadcast.lite");
    }

    private final LayoutInflater c() {
        return (LayoutInflater) ZeusTransformUtils.preCheckCast(this.d.a(), LayoutInflater.class, "com.byted.broadcast.lite");
    }

    public View a(int i) {
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.i.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.i;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* compiled from: LiveMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g extends m implements Function0<LiveMakeupsBeautyAdapter> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveMakeupsBeautyAdapter invoke() {
            return LiveMakeupsBeautyFragment.this.e();
        }
    }

    /* compiled from: LiveMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends m implements Function0<LayoutInflater> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LayoutInflater invoke() {
            return LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveMakeupsBeautyFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment$beautyLoadCallback$1", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper$LiveBeautyLoadCallback;", "onError", "", "onSuccess", "stickerList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements ILiveMakeupsBeautyHelper.b {
        c() {
        }

        @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper.b
        public void a(List<Sticker> list) {
            List<Sticker> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "stickerList");
            LiveMakeupsBeautyFragment.this.b().a(list2);
            if (((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveMakeupsBeautyFragment.this.a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_loading_view, "id", "makeups_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite")) != null) {
                LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveMakeupsBeautyFragment.this.a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_loading_view, "id", "makeups_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite");
                l.b(loadingStatusView, "makeups_beauty_loading_view");
                loadingStatusView.setVisibility(8);
            }
            LiveMakeupsBeautyFragment.this.f();
        }

        @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper.b
        public void a() {
            LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveMakeupsBeautyFragment.this.a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_loading_view, "id", "makeups_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite");
            if (loadingStatusView != null) {
                loadingStatusView.e();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int mapRes;
        l.d(inflater, "inflater");
        if (LiveComposerMonitor.b()) {
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_beauty_makeups_vcd_video, "layout", "ttlive_effect_fragment_beauty_makeups_vcd_video"), container, false, "com.byted.broadcast.lite");
        }
        SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
        l.b(settingKey, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
        Boolean value = settingKey.getValue();
        l.b(value, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_beauty_makeups_vcd, "layout", "ttlive_effect_fragment_beauty_makeups_vcd");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_beauty_makeups, "layout", "ttlive_effect_fragment_beauty_makeups");
        }
        return ZeusTransformUtils.inflate(inflater, mapRes, container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        LiveEffectContext.f3807a.c().c().a(this.h, this.g);
        f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            return;
        }
        f();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        b().a();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onPause() {
        b().b();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveEffectContext.f3807a.c().c().a(LiveMakeupsBeautyFragment.this.h, LiveMakeupsBeautyFragment.this.g);
        }
    }

    private final void d() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_broadcast_beauty_panel_error_layout, "layout", "ttlive_effect_broadcast_beauty_panel_error_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_loading_view, "id", "makeups_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).setBuilder(new LoadingStatusView.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).c(inflate).b(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_effect_default_list_progressbar_size, "dimen", "ttlive_effect_default_list_progressbar_size"))));
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_loading_view, "id", "makeups_beauty_loading_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).c();
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_recycle_view, "id", "makeups_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "makeups_beauty_recycle_view");
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_recycle_view, "id", "makeups_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView2, "makeups_beauty_recycle_view");
        recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(b(), RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        if (LiveComposerMonitor.b()) {
            ((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_recycle_view, "id", "makeups_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite")).addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.effect.beauty.smallitem.e(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
        } else {
            SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
            l.b(settingKey, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                ((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.makeups_beauty_recycle_view, "id", "makeups_beauty_recycle_view")), RecyclerView.class, "com.byted.broadcast.lite")).addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.effect.beauty.smallitem.d(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
            }
        }
        g();
    }

    /* compiled from: LiveMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment$initAdapter$1", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$OnSelectItemChangeListener;", "onChange", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements LiveMakeupsBeautyAdapter.b {
        e() {
        }

        @Override // com.bytedance.android.live.effect.beauty.makeups.LiveMakeupsBeautyAdapter.b
        public void a(Sticker sticker) {
            LiveMakeupsBeautyFragment.this.f3863b = sticker;
            LiveEffectContext.f3807a.c().c().b(sticker);
            LiveMakeupsBeautyFragment.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveMakeupsBeautyAdapter e() {
        LiveMakeupsBeautyAdapter liveMakeupsBeautyAdapter = LiveComposerMonitor.b() ? new LiveMakeupsBeautyAdapter(ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_beauty_makeups_ns, "layout", "ttlive_effect_item_beauty_makeups_ns")) : new LiveMakeupsBeautyAdapter(0, 1, null);
        liveMakeupsBeautyAdapter.a((LiveMakeupsBeautyAdapter.b) ZeusTransformUtils.preCheckCast(new e(), LiveMakeupsBeautyAdapter.b.class, "com.byted.broadcast.lite"));
        return liveMakeupsBeautyAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        this.f3863b = LiveEffectContext.f3807a.c().c().a();
        LiveEffectContext.f3807a.c().c().b(this.f3863b);
        b().a(this.f3863b);
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Sticker sticker;
        List composerConfigList;
        String str;
        int i;
        String str2;
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.seek_bar_content, "id", "seek_bar_content")), LinearLayout.class, "com.byted.broadcast.lite");
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        Sticker sticker2 = this.f3863b;
        if (Lists.isEmpty(sticker2 != null ? sticker2.getComposerConfigList() : null) || (sticker = this.f3863b) == null || (composerConfigList = sticker.getComposerConfigList()) == null) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(composerConfigList, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Sticker.ComposerConfig composerConfig = (Sticker.ComposerConfig) ZeusTransformUtils.preCheckCast(it.next(), Sticker.ComposerConfig.class, "com.byted.broadcast.lite");
            if (!this.e.containsKey(composerConfig.getTag())) {
                if (LiveComposerMonitor.b()) {
                    i = R.layout.ttlive_effect_item_makeups_seek_bar_ns;
                    str2 = "ttlive_effect_item_makeups_seek_bar_ns";
                } else {
                    i = R.layout.ttlive_effect_item_makeups_seek_bar;
                    str2 = "ttlive_effect_item_makeups_seek_bar";
                }
                View inflate = ZeusTransformUtils.inflate(c(), ZeusTransformUtils.mapRes(i, "layout", str2), (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.seek_bar_content, "id", "seek_bar_content")), LinearLayout.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
                l.b(inflate, "seekBar");
                Sticker sticker3 = this.f3863b;
                if (sticker3 == null) {
                    l.a();
                }
                b bVar = new b(this, inflate, sticker3, composerConfig);
                Map<String, b> map = this.e;
                Sticker sticker4 = this.f3863b;
                map.put(l.a(sticker4 != null ? sticker4.getEffectId() : null, composerConfig.getTag()), bVar);
            }
            Map<String, b> map2 = this.e;
            Sticker sticker5 = this.f3863b;
            b bVar2 = (b) ZeusTransformUtils.preCheckCast(map2.get(l.a(sticker5 != null ? sticker5.getEffectId() : null, composerConfig.getTag())), b.class, "com.byted.broadcast.lite");
            if (bVar2 != null) {
                ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.seek_bar_content, "id", "seek_bar_content")), LinearLayout.class, "com.byted.broadcast.lite")).addView(bVar2.getD());
                ILiveMakeupsBeautyHelper c2 = LiveEffectContext.f3807a.c().c();
                Sticker sticker6 = this.f3863b;
                if (sticker6 == null || (str = sticker6.getEffectId()) == null) {
                    str = "";
                }
                bVar2.a(c2.a(str, composerConfig));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment$MakeupsViewHolder;", "", "view", "Landroid/view/View;", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "composerConfig", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "(Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment;Landroid/view/View;Lcom/bytedance/android/livesdkapi/depend/model/Sticker;Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;)V", "getComposerConfig", "()Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "makeupsTitle", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "seekBar", "Lcom/bytedance/android/live/effect/base/AdjustPercentBar;", "getSticker", "()Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "getView", "()Landroid/view/View;", "setPercent", "", "value", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveMakeupsBeautyFragment f3865a;

        /* renamed from: b, reason: collision with root package name */
        private final AdjustPercentBar f3866b;

        /* renamed from: c, reason: collision with root package name */
        private final TextView f3867c;
        private final View d;
        private final Sticker e;
        private final Sticker.ComposerConfig f;

        public b(LiveMakeupsBeautyFragment liveMakeupsBeautyFragment, View view, Sticker sticker, Sticker.ComposerConfig composerConfig) {
            l.d(view, "view");
            l.d(sticker, "sticker");
            l.d(composerConfig, "composerConfig");
            this.f3865a = liveMakeupsBeautyFragment;
            this.d = view;
            this.e = sticker;
            this.f = composerConfig;
            AdjustPercentBar adjustPercentBar = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.makeups_beauty_seek_bar, "id", "makeups_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
            this.f3866b = adjustPercentBar;
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.makeups_title, "id", "makeups_title")), TextView.class, "com.byted.broadcast.lite");
            this.f3867c = textView;
            int c2 = LiveComposerMonitor.b() ? LiveComposerUtils.c(composerConfig, composerConfig.getDefaultValue()) : 0;
            if (composerConfig.getDoubleDirection()) {
                adjustPercentBar.a(50, -50, c2, false);
            } else {
                adjustPercentBar.a(100, 0, c2, true);
            }
            l.b(adjustPercentBar, "seekBar");
            ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(adjustPercentBar, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.makeups_beauty_seek_bar, "id", "makeups_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_progress_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_progress_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_progress_bg_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_progress_bg_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_circle_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_circle_color")));
            if (LiveComposerMonitor.b()) {
                adjustPercentBar.setDefaultCircleConfig(ZeusTransformUtils.mapRes(R.color.white, "color", "white"));
                adjustPercentBar.setDefaultCircleRadius(an.a(4.0f));
            }
            adjustPercentBar.setOnLevelChangeListener((AdjustPercentBar.b) ZeusTransformUtils.preCheckCast(new AdjustPercentBar.b() { // from class: com.bytedance.android.live.effect.c.a.c.b.1
                @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
                public void a() {
                }

                @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
                public void b(int i) {
                }

                @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
                public void a(int i) {
                    LiveEffectContext.f3807a.c().c().a(b.this.getE(), b.this.getF(), i);
                }
            }, AdjustPercentBar.b.class, "com.byted.broadcast.lite"));
            l.b(textView, "makeupsTitle");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(composerConfig.getName(), CharSequence.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: from getter */
        public final View getD() {
            return this.d;
        }

        /* renamed from: b, reason: from getter */
        public final Sticker getE() {
            return this.e;
        }

        /* renamed from: c, reason: from getter */
        public final Sticker.ComposerConfig getF() {
            return this.f;
        }

        public final void a(int i) {
            AdjustPercentBar adjustPercentBar = this.f3866b;
            l.b(adjustPercentBar, "seekBar");
            adjustPercentBar.setPercent(i);
        }
    }

    /* compiled from: LiveMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment;", "eventPage", "enterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LiveMakeupsBeautyFragment a(String str, EffectEnterContext effectEnterContext) {
            l.d(str, "eventPage");
            LiveMakeupsBeautyFragment liveMakeupsBeautyFragment = new LiveMakeupsBeautyFragment();
            liveMakeupsBeautyFragment.f = str;
            liveMakeupsBeautyFragment.g = effectEnterContext;
            return liveMakeupsBeautyFragment;
        }
    }
}

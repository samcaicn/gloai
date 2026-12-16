package com.bytedance.android.live.effect.beauty;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.a.a;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.beauty.smallitem.e;
import com.bytedance.android.live.effect.f;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.template.FilterTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: PreViewFilterFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!H\u0016J\u001a\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u000e\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/bytedance/android/live/effect/beauty/PreViewFilterFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "()V", "fragment", "Lcom/bytedance/android/live/effect/LiveFilterFragment;", "kotlin.jvm.PlatformType", "getFragment", "()Lcom/bytedance/android/live/effect/LiveFilterFragment;", "fragment$delegate", "Lkotlin/Lazy;", "liveFilterHelper", "Lcom/bytedance/android/live/effect/LiveFilterHelper;", "getLiveFilterHelper", "()Lcom/bytedance/android/live/effect/LiveFilterHelper;", "onFilterItemClickListener", "Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "onItemClickListener", "getOnItemClickListener", "()Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "setOnItemClickListener", "(Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;)V", "initView", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "hidden", "", "onViewCreated", "view", "refreshView", "pos", "", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PreViewFilterFragment extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3937a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private a.InterfaceC0104a f3938b;

    /* renamed from: c, reason: collision with root package name */
    private final g f3939c = h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
    private final com.bytedance.android.live.effect.g d;
    private a.InterfaceC0104a e;
    private HashMap f;

    private final f d() {
        return (f) ZeusTransformUtils.preCheckCast(this.f3939c.a(), f.class, "com.byted.broadcast.lite");
    }

    public View b(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void c() {
        HashMap hashMap = this.f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public PreViewFilterFragment() {
        com.bytedance.android.live.effect.g d2 = LiveEffectContext.f3807a.c().d();
        l.b(d2, "LiveEffectContext.effectService.liveFilterHelper()");
        this.d = d2;
        this.e = (a.InterfaceC0104a) ZeusTransformUtils.preCheckCast(new d(), a.InterfaceC0104a.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final a.InterfaceC0104a getF3938b() {
        return this.f3938b;
    }

    public final void a(a.InterfaceC0104a interfaceC0104a) {
        this.f3938b = (a.InterfaceC0104a) ZeusTransformUtils.wrapperContextForParams(interfaceC0104a, a.InterfaceC0104a.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PreViewFilterFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/LiveFilterFragment;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<f> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke() {
            FilterTemplate filterTemplate;
            if (LiveComposerMonitor.b()) {
                filterTemplate = new FilterTemplate(ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_preview_live_filter_ns, "layout", "ttlive_effect_item_preview_live_filter_ns"), (RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new e(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
            } else {
                filterTemplate = new FilterTemplate(ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_preview_live_filter, "layout", "ttlive_effect_item_preview_live_filter"), (RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.effect.a.b(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
            }
            a.InterfaceC0104a interfaceC0104a = PreViewFilterFragment.this.e;
            com.bytedance.android.live.effect.h a2 = com.bytedance.android.live.effect.h.a();
            l.b(a2, "LiveFilterManager.inst()");
            return f.a(interfaceC0104a, a2.b(), filterTemplate);
        }
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.android.live.effect.g getD() {
        return this.d;
    }

    /* compiled from: PreViewFilterFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "pos", "", "onItemClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements a.InterfaceC0104a {
        d() {
        }

        @Override // com.bytedance.android.live.effect.a.a.InterfaceC0104a
        public final void onItemClick(int i) {
            a.InterfaceC0104a f3938b = PreViewFilterFragment.this.getF3938b();
            if (f3938b != null) {
                f3938b.onItemClick(i);
            }
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.live.effect.base.a.a.r;
            l.b(cVar, "LivePluginProperties.LIV…_FILTER_DEFAULT_INTENSITY");
            cVar.setValue(Integer.valueOf(PreViewFilterFragment.this.getD().g()));
            PreViewFilterFragment.this.a(i);
        }
    }

    public final void a(int i) {
        if (this.d.f()) {
            AdjustPercentBar adjustPercentBar = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.filter_seek_bar, "id", "filter_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
            l.b(adjustPercentBar, "filter_seek_bar");
            adjustPercentBar.setPercent(this.d.h());
            com.bytedance.android.live.effect.g gVar = this.d;
            gVar.a(i, gVar.h(), false);
            ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.filter_seek_bar, "id", "filter_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).a(100, 0, this.d.g(), true);
            AdjustPercentBar adjustPercentBar2 = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.filter_seek_bar, "id", "filter_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
            l.b(adjustPercentBar2, "filter_seek_bar");
            adjustPercentBar2.setVisibility(0);
            return;
        }
        AdjustPercentBar adjustPercentBar3 = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.filter_seek_bar, "id", "filter_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
        l.b(adjustPercentBar3, "filter_seek_bar");
        adjustPercentBar3.setVisibility(4);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i;
        String str;
        l.d(inflater, "inflater");
        SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
        l.b(settingKey, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
        Boolean value = settingKey.getValue();
        l.b(value, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            i = R.layout.ttlive_effect_fragment_preview_filter_vcd;
            str = "ttlive_effect_fragment_preview_filter_vcd";
        } else {
            i = R.layout.ttlive_effect_fragment_preview_filter;
            str = "ttlive_effect_fragment_preview_filter";
        }
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(i, "layout", str), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        d().onHiddenChanged(hidden);
        a(0);
    }

    private final void e() {
        com.bytedance.android.live.effect.g.a(false);
        com.bytedance.android.live.effect.g.b(true);
        ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.filter_seek_bar, "id", "filter_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_progress_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_progress_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_progress_bg_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_progress_bg_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_beauty_seek_bar_circle_color, "color", "ttlive_effect_broadcast_beauty_seek_bar_circle_color")));
        ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.filter_seek_bar, "id", "filter_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).setDefaultCircleConfig(ZeusTransformUtils.mapRes(R.color.white, "color", "white"));
        ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.filter_seek_bar, "id", "filter_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).setOnLevelChangeListener((AdjustPercentBar.b) ZeusTransformUtils.preCheckCast(new c(), AdjustPercentBar.b.class, "com.byted.broadcast.lite"));
        getChildFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.filter_list_content, "id", "filter_list_content"), (Fragment) ZeusTransformUtils.preCheckCast(d(), Fragment.class, "com.byted.broadcast.lite")).commitNowAllowingStateLoss();
        a(this.d.c());
    }

    /* compiled from: PreViewFilterFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/effect/beauty/PreViewFilterFragment$initView$1", "Lcom/bytedance/android/live/effect/base/AdjustPercentBar$OnLevelChangeListener;", "onChanged", "", "level", "", "onFreeze", "onTouched", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements AdjustPercentBar.b {
        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void a() {
        }

        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void b(int i) {
        }

        c() {
        }

        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void a(int i) {
            com.bytedance.android.live.effect.g.a(true);
            PreViewFilterFragment.this.getD().a(PreViewFilterFragment.this.getD().c(), i, true);
            a.InterfaceC0104a f3938b = PreViewFilterFragment.this.getF3938b();
            if (f3938b != null) {
                f3938b.onItemClick(PreViewFilterFragment.this.getD().c());
            }
        }
    }

    /* compiled from: PreViewFilterFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/PreViewFilterFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/effect/beauty/PreViewFilterFragment;", "onItemClickListener", "Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final PreViewFilterFragment a(a.InterfaceC0104a interfaceC0104a) {
            a.InterfaceC0104a interfaceC0104a2 = (a.InterfaceC0104a) ZeusTransformUtils.wrapperContextForParams(interfaceC0104a, a.InterfaceC0104a.class, "com.byted.broadcast.lite");
            l.d(interfaceC0104a2, "onItemClickListener");
            PreViewFilterFragment preViewFilterFragment = new PreViewFilterFragment();
            preViewFilterFragment.a(interfaceC0104a2);
            return preViewFilterFragment;
        }
    }
}

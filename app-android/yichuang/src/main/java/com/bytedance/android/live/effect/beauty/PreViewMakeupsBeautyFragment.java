package com.bytedance.android.live.effect.beauty;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.beauty.makeups.LiveMakeupsBeautyFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: PreViewMakeupsBeautyFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/PreViewMakeupsBeautyFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "()V", "effectEnterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "eventPage", "", "fragment", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment;", "getFragment", "()Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment;", "fragment$delegate", "Lkotlin/Lazy;", "initView", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "hidden", "", "onViewCreated", "view", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PreViewMakeupsBeautyFragment extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3943a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private EffectEnterContext f3945c;
    private HashMap e;

    /* renamed from: b, reason: collision with root package name */
    private String f3944b = "";
    private final g d = h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));

    private final LiveMakeupsBeautyFragment b() {
        return (LiveMakeupsBeautyFragment) ZeusTransformUtils.preCheckCast(this.d.a(), LiveMakeupsBeautyFragment.class, "com.byted.broadcast.lite");
    }

    public void a() {
        HashMap hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* compiled from: PreViewMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyFragment;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<LiveMakeupsBeautyFragment> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveMakeupsBeautyFragment invoke() {
            return LiveMakeupsBeautyFragment.f3862a.a(PreViewMakeupsBeautyFragment.this.f3944b, PreViewMakeupsBeautyFragment.this.f3945c);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_preview_beauty_makeups, "layout", "ttlive_effect_fragment_preview_beauty_makeups"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        b().onHiddenChanged(hidden);
    }

    private final void c() {
        getChildFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.beauty_list_content, "id", "beauty_list_content"), (Fragment) ZeusTransformUtils.preCheckCast(b(), Fragment.class, "com.byted.broadcast.lite")).commitNowAllowingStateLoss();
    }

    /* compiled from: PreViewMakeupsBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/PreViewMakeupsBeautyFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/effect/beauty/PreViewMakeupsBeautyFragment;", "eventPage", "enterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final PreViewMakeupsBeautyFragment a(String str, EffectEnterContext effectEnterContext) {
            l.d(str, "eventPage");
            PreViewMakeupsBeautyFragment preViewMakeupsBeautyFragment = new PreViewMakeupsBeautyFragment();
            preViewMakeupsBeautyFragment.f3944b = str;
            preViewMakeupsBeautyFragment.f3945c = effectEnterContext;
            return preViewMakeupsBeautyFragment;
        }
    }
}

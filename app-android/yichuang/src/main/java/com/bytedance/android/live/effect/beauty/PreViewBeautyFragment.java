package com.bytedance.android.live.effect.beauty;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyFragment;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.template.BeautyTemplate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PreViewBeautyFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J&\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/PreViewBeautyFragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "()V", "effectEnterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "initView", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "hidden", "", "onViewCreated", "view", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PreViewBeautyFragment extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3881a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private EffectEnterContext f3882b;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f3883c;

    public View a(int i) {
        if (this.f3883c == null) {
            this.f3883c = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.f3883c.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f3883c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.f3883c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i;
        String str;
        l.d(inflater, "inflater");
        if (LiveComposerMonitor.b()) {
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_preview_beauty_vcd_video, "layout", "ttlive_effect_fragment_preview_beauty_vcd_video"), container, false, "com.byted.broadcast.lite");
        }
        SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
        l.b(settingKey, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
        Boolean value = settingKey.getValue();
        l.b(value, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            i = R.layout.ttlive_effect_fragment_preview_beauty_vcd;
            str = "ttlive_effect_fragment_preview_beauty_vcd";
        } else {
            i = R.layout.ttlive_effect_fragment_preview_beauty;
            str = "ttlive_effect_fragment_preview_beauty";
        }
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(i, "layout", str), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (isViewValid()) {
            if (LiveEffectContext.f3807a.b().a(StickerPanel.e) > 0) {
                View a2 = a(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view"));
                l.b(a2, "toast_view");
                a2.setVisibility(0);
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_list_content, "id", "beauty_list_content")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout, "beauty_list_content");
                frameLayout.setAlpha(0.5f);
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.reset_view, "id", "reset_view")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout, "reset_view");
                linearLayout.setAlpha(0.5f);
                return;
            }
            View a3 = a(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view"));
            l.b(a3, "toast_view");
            a3.setVisibility(8);
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_list_content, "id", "beauty_list_content")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "beauty_list_content");
            frameLayout2.setAlpha(1.0f);
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.reset_view, "id", "reset_view")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "reset_view");
            linearLayout2.setAlpha(1.0f);
        }
    }

    private final void b() {
        int mapRes;
        LiveSmallItemBeautyFragment.a aVar = LiveSmallItemBeautyFragment.f3910a;
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.reset_view, "id", "reset_view")), LinearLayout.class, "com.byted.broadcast.lite");
        AdjustPercentBar adjustPercentBar = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
        if (LiveComposerMonitor.b()) {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_external_beauty_small_item_video, "layout", "ttlive_effect_item_external_beauty_small_item_video");
        } else {
            SettingKey<Boolean> settingKey = LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT;
            l.b(settingKey, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT");
            Boolean value = settingKey.getValue();
            l.b(value, "LiveEffectSettingKeys.LIVE_ENABLE_VCD_EFFECT.value");
            mapRes = ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_preview_external_beauty_small_item_vcd, "layout", "ttlive_effect_item_preview_external_beauty_small_item_vcd") : ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_preview_external_beauty_small_item, "layout", "ttlive_effect_item_preview_external_beauty_small_item");
        }
        LiveSmallItemBeautyFragment a2 = aVar.a(new BeautyTemplate(linearLayout, adjustPercentBar, mapRes, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_preview_beauty_small_item, "layout", "ttlive_effect_item_preview_beauty_small_item")).a(this.f3882b));
        a2.a(LiveComposerMonitor.b());
        getChildFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.beauty_list_content, "id", "beauty_list_content"), (Fragment) ZeusTransformUtils.preCheckCast(a2, Fragment.class, "com.byted.broadcast.lite")).commitNowAllowingStateLoss();
        if (LiveEffectContext.f3807a.b().a(StickerPanel.e) > 0) {
            View a3 = a(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view"));
            l.b(a3, "toast_view");
            a3.setVisibility(0);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_list_content, "id", "beauty_list_content")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "beauty_list_content");
            frameLayout.setAlpha(0.5f);
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.reset_view, "id", "reset_view")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "reset_view");
            linearLayout2.setAlpha(0.5f);
        } else {
            View a4 = a(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view"));
            l.b(a4, "toast_view");
            a4.setVisibility(8);
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_list_content, "id", "beauty_list_content")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "beauty_list_content");
            frameLayout2.setAlpha(1.0f);
            LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.reset_view, "id", "reset_view")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout3, "reset_view");
            linearLayout3.setAlpha(1.0f);
        }
        a(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(b.f3908a, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreViewBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final b f3908a = new b();

        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_sticker_repel_beauty_toast, "string", "ttlive_effect_sticker_repel_beauty_toast"));
        }
    }

    /* compiled from: PreViewBeautyFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/PreViewBeautyFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/effect/beauty/PreViewBeautyFragment;", "enterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final PreViewBeautyFragment a(EffectEnterContext effectEnterContext) {
            PreViewBeautyFragment preViewBeautyFragment = new PreViewBeautyFragment();
            preViewBeautyFragment.f3882b = effectEnterContext;
            return preViewBeautyFragment;
        }
    }
}

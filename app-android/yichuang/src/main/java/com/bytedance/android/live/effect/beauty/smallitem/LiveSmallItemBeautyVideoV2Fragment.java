package com.bytedance.android.live.effect.beauty.smallitem;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.LiveComposerUtils;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallSubItemBeautyAdapter;
import com.bytedance.android.live.effect.event.LiveBeautyPanelRefreshEvent;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveSmallItemBeautyVideoV2Fragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eJ\b\u0010\u000f\u001a\u00020\u000bH\u0002J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010!\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment;", "Lcom/bytedance/android/live/core/ui/BaseFragment;", "()V", "mAdapter", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter;", "mLastSticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "mSticker", "mValue", "", "bindData", "", "parentSticker", "list", "", "bindRecyclerView", "bindTitle", "title", "", "checkValue", "sticker", "currentValue", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "refreshView", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.b.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSmallItemBeautyVideoV2Fragment extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3924a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Sticker f3925b;

    /* renamed from: c, reason: collision with root package name */
    private Sticker f3926c;
    private LiveSmallSubItemBeautyAdapter d;
    private int e;
    private HashMap f;

    public View a(int i) {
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

    public void a() {
        HashMap hashMap = this.f;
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
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_fragment_preview_beauty_vcd_video_v2, "layout", "ttlive_effect_fragment_preview_beauty_vcd_video_v2"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_back_iv, "id", "beauty_back_iv")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(c.f3928a, View.OnClickListener.class, "com.byted.broadcast.lite"));
        b();
        ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).setOnLevelChangeListener((AdjustPercentBar.b) ZeusTransformUtils.preCheckCast(new d(), AdjustPercentBar.b.class, "com.byted.broadcast.lite"));
        ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_tool_bar_beauty_seek_bar_progress_color, "color", "ttlive_effect_tool_bar_beauty_seek_bar_progress_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_effect_tool_bar_beauty_seek_bar_bg_color, "color", "ttlive_effect_tool_bar_beauty_seek_bar_bg_color")), an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).setDefaultCircleConfig(ZeusTransformUtils.mapRes(R.color.white, "color", "white"));
        ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).setDefaultCircleRadius(an.a(4.0f));
    }

    /* compiled from: LiveSmallItemBeautyVideoV2Fragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3928a = new c();

        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.effect.beauty.a aVar = new com.bytedance.android.live.effect.beauty.a();
            aVar.a(2);
            com.bytedance.android.livesdk.ak.a.a().a(aVar);
        }
    }

    /* compiled from: LiveSmallItemBeautyVideoV2Fragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment$onViewCreated$2", "Lcom/bytedance/android/live/effect/base/AdjustPercentBar$OnLevelChangeListener;", "onChanged", "", "level", "", "onFreeze", "onTouched", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements AdjustPercentBar.b {
        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void a() {
        }

        d() {
        }

        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void a(int i) {
            String str;
            LiveSmallItemBeautyVideoV2Fragment.this.e = i;
            Sticker sticker = LiveSmallItemBeautyVideoV2Fragment.this.f3926c;
            if (sticker != null) {
                LiveBeautyLogger.a(false);
                ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
                String str2 = StickerPanel.e;
                Sticker.ComposerConfig smallItemConfig = sticker.getSmallItemConfig();
                if (smallItemConfig == null || (str = smallItemConfig.getTag()) == null) {
                    str = "";
                }
                b2.a(str2, sticker, str, LiveComposerUtils.a(sticker, i));
            }
        }

        @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
        public void b(int i) {
            Sticker sticker = LiveSmallItemBeautyVideoV2Fragment.this.f3926c;
            if (sticker != null) {
                LiveComposerMonitor.f4001a.a(StickerPanel.e, sticker, i, true);
            }
            com.bytedance.android.livesdk.ak.a.a().a(new LiveBeautyPanelRefreshEvent());
        }
    }

    private final void b() {
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_list_content_recyclerview, "id", "beauty_list_content_recyclerview")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "beauty_list_content_recyclerview");
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_list_content_recyclerview, "id", "beauty_list_content_recyclerview")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView2, "beauty_list_content_recyclerview");
        LiveSmallSubItemBeautyAdapter liveSmallSubItemBeautyAdapter = new LiveSmallSubItemBeautyAdapter(0, 1, null);
        this.d = liveSmallSubItemBeautyAdapter;
        recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(liveSmallSubItemBeautyAdapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        ((RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_list_content_recyclerview, "id", "beauty_list_content_recyclerview")), RecyclerView.class, "com.byted.broadcast.lite")).addItemDecoration((RecyclerView.ItemDecoration) ZeusTransformUtils.preCheckCast(new e(), RecyclerView.ItemDecoration.class, "com.byted.broadcast.lite"));
        LiveSmallSubItemBeautyAdapter liveSmallSubItemBeautyAdapter2 = this.d;
        if (liveSmallSubItemBeautyAdapter2 == null) {
            l.c("mAdapter");
        }
        liveSmallSubItemBeautyAdapter2.a(true);
        LiveSmallSubItemBeautyAdapter liveSmallSubItemBeautyAdapter3 = this.d;
        if (liveSmallSubItemBeautyAdapter3 == null) {
            l.c("mAdapter");
        }
        liveSmallSubItemBeautyAdapter3.a((LiveSmallSubItemBeautyAdapter.d) ZeusTransformUtils.preCheckCast(new b(), LiveSmallSubItemBeautyAdapter.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveSmallItemBeautyVideoV2Fragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment$bindRecyclerView$2", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$OnSelectItemChangeListener;", "onChange", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements LiveSmallSubItemBeautyAdapter.d {
        b() {
        }

        @Override // com.bytedance.android.live.effect.beauty.smallitem.LiveSmallSubItemBeautyAdapter.d
        public void a(Sticker sticker) {
            l.d(sticker, "sticker");
            LiveSmallItemBeautyVideoV2Fragment liveSmallItemBeautyVideoV2Fragment = LiveSmallItemBeautyVideoV2Fragment.this;
            liveSmallItemBeautyVideoV2Fragment.f3925b = liveSmallItemBeautyVideoV2Fragment.f3926c;
            LiveSmallItemBeautyVideoV2Fragment.this.f3926c = sticker;
            LiveSmallItemBeautyVideoV2Fragment.this.c();
            String name = sticker.getName();
            if (name == null) {
                name = "";
            }
            LiveBeautyLogger.a(name);
            LiveComposerMonitor.f4001a.a(sticker);
            com.bytedance.android.livesdk.ak.a.a().a(new LiveBeautyPanelRefreshEvent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        String str;
        Float valueOf;
        int a2;
        Sticker.ComposerConfig smallItemConfig;
        Sticker.ComposerConfig smallItemConfig2;
        Sticker.ComposerConfig smallItemConfig3;
        Sticker.ComposerConfig smallItemConfig4;
        String tag;
        if (((AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (LiveEffectContext.f3807a.b().a(StickerPanel.e) > 0) {
            AdjustPercentBar adjustPercentBar = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
            l.b(adjustPercentBar, "small_item_beauty_seek_bar");
            adjustPercentBar.setVisibility(8);
            return;
        }
        AdjustPercentBar adjustPercentBar2 = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
        l.b(adjustPercentBar2, "small_item_beauty_seek_bar");
        adjustPercentBar2.setVisibility(0);
        ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
        Sticker sticker = this.f3926c;
        String str2 = "";
        if (sticker == null || (str = sticker.getEffectId()) == null) {
            str = "";
        }
        Sticker sticker2 = this.f3926c;
        if (sticker2 != null && (smallItemConfig4 = sticker2.getSmallItemConfig()) != null && (tag = smallItemConfig4.getTag()) != null) {
            str2 = tag;
        }
        Float a3 = b2.a(str, str2);
        if (a3 == null) {
            Sticker sticker3 = this.f3926c;
            if (((sticker3 == null || (smallItemConfig3 = sticker3.getSmallItemConfig()) == null) ? null : Integer.valueOf(smallItemConfig3.getDefaultValue())) == null) {
                l.a();
            }
            valueOf = Float.valueOf(r0.intValue());
        } else {
            valueOf = Float.valueOf(a3.floatValue() * 100.0f);
        }
        Sticker sticker4 = this.f3926c;
        if (sticker4 == null) {
            a2 = LiveComposerUtils.c((Sticker.ComposerConfig) null, valueOf.floatValue());
        } else {
            if (sticker4 == null) {
                l.a();
            }
            a2 = a(sticker4, valueOf.floatValue() / 100.0f);
        }
        this.e = a2;
        Sticker sticker5 = this.f3926c;
        Sticker.ComposerConfig smallItemConfig5 = sticker5 != null ? sticker5.getSmallItemConfig() : null;
        Sticker sticker6 = this.f3926c;
        int c2 = LiveComposerUtils.c(smallItemConfig5, (sticker6 == null || (smallItemConfig2 = sticker6.getSmallItemConfig()) == null) ? 0 : smallItemConfig2.getDefaultValue());
        Sticker sticker7 = this.f3926c;
        if (sticker7 != null && (smallItemConfig = sticker7.getSmallItemConfig()) != null && smallItemConfig.getDoubleDirection()) {
            this.e = LiveComposerUtils.b(this.e, 50, -50);
            ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).a(50, -50, c2, false);
        } else {
            this.e = LiveComposerUtils.b(this.e, 100, 0);
            ((AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite")).a(100, 0, c2, true);
        }
        AdjustPercentBar adjustPercentBar3 = (AdjustPercentBar) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite");
        l.b(adjustPercentBar3, "small_item_beauty_seek_bar");
        adjustPercentBar3.setPercent(this.e);
        String str3 = StickerPanel.e;
        Sticker sticker8 = this.f3925b;
        if (sticker8 != null) {
            LiveEffectContext.f3807a.b().b(str3, sticker8);
        }
        Sticker sticker9 = this.f3926c;
        if (sticker9 != null) {
            LiveEffectContext.f3807a.b().a(str3, sticker9);
        }
    }

    private final int a(Sticker sticker, float f) {
        String str;
        float a2 = LiveComposerMonitor.f4001a.a(StickerPanel.e, sticker, f);
        int a3 = LiveComposerUtils.a(sticker, a2);
        if (a2 != f) {
            float a4 = LiveComposerUtils.a(sticker, a3);
            ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
            String str2 = StickerPanel.e;
            Sticker.ComposerConfig smallItemConfig = sticker.getSmallItemConfig();
            if (smallItemConfig == null || (str = smallItemConfig.getTag()) == null) {
                str = "";
            }
            b2.a(str2, sticker, str, a4);
        }
        return a3;
    }

    public final void a(String str) {
        l.d(str, "title");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.beauty_title_tv, "id", "beauty_title_tv")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "beauty_title_tv");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void a(Sticker sticker, List<Sticker> list) {
        Object obj;
        List<Sticker> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(sticker, "parentSticker");
        l.d(list2, "list");
        if (list2.isEmpty()) {
            return;
        }
        this.f3926c = (Sticker) ZeusTransformUtils.preCheckCast(list2.get(0), Sticker.class, "com.byted.broadcast.lite");
        List<Sticker> b2 = LiveEffectContext.f3807a.b().b(StickerPanel.e);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (b2.contains((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite"))) {
                    break;
                }
            }
        }
        Sticker sticker2 = (Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite");
        if (sticker2 != null) {
            this.f3926c = sticker2;
        }
        c();
        LiveSmallSubItemBeautyAdapter liveSmallSubItemBeautyAdapter = this.d;
        if (liveSmallSubItemBeautyAdapter == null) {
            l.c("mAdapter");
        }
        liveSmallSubItemBeautyAdapter.a(list2);
        Sticker sticker3 = this.f3926c;
        if (sticker3 != null) {
            int indexOf = list2.indexOf(sticker3);
            LiveSmallSubItemBeautyAdapter liveSmallSubItemBeautyAdapter2 = this.d;
            if (liveSmallSubItemBeautyAdapter2 == null) {
                l.c("mAdapter");
            }
            liveSmallSubItemBeautyAdapter2.a(indexOf);
        }
    }

    /* compiled from: LiveSmallItemBeautyVideoV2Fragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyVideoV2Fragment;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final LiveSmallItemBeautyVideoV2Fragment a() {
            Bundle bundle = new Bundle();
            LiveSmallItemBeautyVideoV2Fragment liveSmallItemBeautyVideoV2Fragment = new LiveSmallItemBeautyVideoV2Fragment();
            liveSmallItemBeautyVideoV2Fragment.setArguments(bundle);
            return liveSmallItemBeautyVideoV2Fragment;
        }
    }
}

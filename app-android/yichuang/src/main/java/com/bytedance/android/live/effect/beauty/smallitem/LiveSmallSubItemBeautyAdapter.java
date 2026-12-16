package com.bytedance.android.live.effect.beauty.smallitem;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.i;
import com.bytedance.android.live.effect.LiveSmallItemBeautyHelper;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;

/* compiled from: LiveSmallSubItemBeautyAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,-./B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\u0018\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0004H\u0016JP\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000426\u0010 \u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00180!H\u0002J\u0018\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0004H\u0016J\u0014\u0010(\u001a\u00020\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u0010*\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010+\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u00060"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$AbsSmallItemViewHolder;", "itemLayoutId", "", "(I)V", "TAG", "", "beautyDownloadCallback", "com/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$beautyDownloadCallback$1", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$beautyDownloadCallback$1;", "listener", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$OnSelectItemChangeListener;", "selectIndex", "stickerList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "useNewStyle", "", "getUseNewStyle", "()Z", "setUseNewStyle", "(Z)V", "afterBindVideoViewHolder", "", "holder", "sticker", "getItemCount", "onBindViewHolder", "index", "onBindViewHolderReal", "viewHolder", "afterBind", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "onCreateViewHolder", "view", "Landroid/view/ViewGroup;", "type", "setData", "list", "setOnSelectItemChangeListener", "setSelectIndex", "AbsSmallItemViewHolder", "LiveSmallItemVideoViewHolder", "LiveSmallItemViewHolder", "OnSelectItemChangeListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.b.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSmallSubItemBeautyAdapter extends RecyclerView.Adapter<a> {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3930a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3931b;

    /* renamed from: c, reason: collision with root package name */
    private List<Sticker> f3932c;
    private int d;
    private d e;
    private final e f;
    private final int g;

    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$OnSelectItemChangeListener;", "", "onChange", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void a(Sticker sticker);
    }

    public LiveSmallSubItemBeautyAdapter() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$AbsSmallItemViewHolder;", "<anonymous parameter 1>", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f extends m implements Function2<a, Sticker, ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f3934a = new f();

        f() {
            super(2);
        }

        public final void a(a aVar, Sticker sticker) {
            l.d(aVar, "<anonymous parameter 0>");
            l.d(sticker, "<anonymous parameter 1>");
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), (Sticker) ZeusTransformUtils.preCheckCast(obj2, Sticker.class, "com.byted.broadcast.lite"));
            return ab.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u00062\u0015\u0010\u0007\u001a\u00110\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t¢\u0006\u0002\b\n"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$AbsSmallItemViewHolder;", "Lkotlin/ParameterName;", "name", "holder", "p2", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "sticker", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* synthetic */ class g extends j implements Function2<a, Sticker, ab> {
        g(LiveSmallSubItemBeautyAdapter liveSmallSubItemBeautyAdapter) {
            super(2, liveSmallSubItemBeautyAdapter);
        }

        public final String getName() {
            return "afterBindVideoViewHolder";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveSmallSubItemBeautyAdapter.class);
        }

        public final String getSignature() {
            return "afterBindVideoViewHolder(Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$AbsSmallItemViewHolder;Lcom/bytedance/android/livesdkapi/depend/model/Sticker;)V";
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), (Sticker) ZeusTransformUtils.preCheckCast(obj2, Sticker.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(a aVar, Sticker sticker) {
            l.d(aVar, "p1");
            l.d(sticker, "p2");
            ((LiveSmallSubItemBeautyAdapter) ZeusTransformUtils.preCheckCast(this.receiver, LiveSmallSubItemBeautyAdapter.class, "com.byted.broadcast.lite")).a(aVar, sticker);
        }
    }

    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$AbsSmallItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            l.d(view, "view");
        }
    }

    public LiveSmallSubItemBeautyAdapter(int i) {
        this.g = i;
        this.f3931b = "LiveSmallSubItemBeautyAdapter";
        this.f3932c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.f = new e();
    }

    public /* synthetic */ LiveSmallSubItemBeautyAdapter(int i, int i2, kotlin.jvm.internal.g gVar) {
        this((i2 & 1) != 0 ? ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_beauty_small_item, "layout", "ttlive_effect_item_beauty_small_item") : i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(a aVar, int i) {
        a((a) ZeusTransformUtils.preCheckCast(aVar, a.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.bytedance.android.live.effect.c.b.g$a] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$LiveSmallItemViewHolder;", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$AbsSmallItemViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            l.d(view, "view");
        }
    }

    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$LiveSmallItemVideoViewHolder;", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$AbsSmallItemViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            l.d(view, "view");
        }
    }

    public final void a(boolean z) {
        this.f3930a = z;
    }

    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$beautyDownloadCallback$1", "Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyDownloadCallback;", "onError", "", "onSuccess", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements LiveSmallItemBeautyHelper.b {
        @Override // com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.b
        public void a() {
        }

        e() {
        }

        @Override // com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.b
        public void a(Sticker sticker) {
            l.d(sticker, "sticker");
            LiveSmallSubItemBeautyAdapter.this.notifyDataSetChanged();
        }
    }

    public a a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "view");
        if (LiveComposerMonitor.b()) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_external_beauty_small_item_video, "layout", "ttlive_effect_item_external_beauty_small_item_video"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(view…_item_video, view, false)");
            return (a) ZeusTransformUtils.preCheckCast(new b(inflate), a.class, "com.byted.broadcast.lite");
        }
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.g, viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate2, "LayoutInflater.from(view…temLayoutId, view, false)");
        return (a) ZeusTransformUtils.preCheckCast(new c(inflate2), a.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f3932c.size();
    }

    public void a(a aVar, int i) {
        l.d(aVar, "holder");
        if (ZeusTransformUtils.instanceOf(aVar, c.class)) {
            a(aVar, i, (Function2<? super a, ? super Sticker, ab>) ZeusTransformUtils.preCheckCast(f.f3934a, Function2.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(aVar, b.class)) {
            a(aVar, i, (Function2<? super a, ? super Sticker, ab>) ZeusTransformUtils.preCheckCast(new g((LiveSmallSubItemBeautyAdapter) ZeusTransformUtils.preCheckCast(this, LiveSmallSubItemBeautyAdapter.class, "com.byted.broadcast.lite")), Function2.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(a aVar, Sticker sticker) {
        if (ZeusTransformUtils.instanceOf(aVar, c.class)) {
            return;
        }
        View view = aVar.itemView;
        l.b(view, "holder.itemView");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_bottom_dot, "id", "item_bottom_dot"));
        l.b(findViewById, "holder.itemView.item_bottom_dot");
        findViewById.setVisibility(8);
    }

    private final void a(a aVar, int i, Function2<? super a, ? super Sticker, ab> function2) {
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        if (this.d == i) {
            View view = aVar.itemView;
            l.b(view, "viewHolder.itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.border, "id", "border"));
            l.b(findViewById, "viewHolder.itemView.border");
            findViewById.setVisibility(0);
            View view2 = aVar.itemView;
            l.b(view2, "viewHolder.itemView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
            View view3 = aVar.itemView;
            l.b(view3, "viewHolder.itemView");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "viewHolder.itemView.context");
            textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_preview_beauty_item_text_color, "color", "ttlive_effect_broadcast_preview_beauty_item_text_color")));
        } else {
            View view4 = aVar.itemView;
            l.b(view4, "viewHolder.itemView");
            View findViewById2 = view4.findViewById(ZeusTransformUtils.mapRes(R.id.border, "id", "border"));
            l.b(findViewById2, "viewHolder.itemView.border");
            findViewById2.setVisibility(4);
            View view5 = aVar.itemView;
            l.b(view5, "viewHolder.itemView");
            ((TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#ffffffff"));
        }
        i icon = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3932c.get(i), Sticker.class, "com.byted.broadcast.lite")).getIcon();
        if (icon != null) {
            View view6 = aVar.itemView;
            l.b(view6, "viewHolder.itemView");
            com.bytedance.android.livesdk.chatroom.n.l.b((SimpleDraweeView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), SimpleDraweeView.class, "com.byted.broadcast.lite"), new ImageModel(icon.a(), icon.b()));
        }
        View view7 = aVar.itemView;
        l.b(view7, "viewHolder.itemView");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "viewHolder.itemView.tv_name");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Sticker) ZeusTransformUtils.preCheckCast(this.f3932c.get(i), Sticker.class, "com.byted.broadcast.lite")).getName(), CharSequence.class, "com.byted.broadcast.lite"));
        if (LiveEffectContext.f3807a.c().a().a((Sticker) ZeusTransformUtils.preCheckCast(this.f3932c.get(i), Sticker.class, "com.byted.broadcast.lite"))) {
            View view8 = aVar.itemView;
            l.b(view8, "viewHolder.itemView");
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "viewHolder.itemView.iv_loading");
            imageView.setVisibility(8);
            if (this.d != i) {
                LiveEffectContext.f3807a.b().b(StickerPanel.e, (Sticker) ZeusTransformUtils.preCheckCast(this.f3932c.get(i), Sticker.class, "com.byted.broadcast.lite"));
            }
        } else {
            View view9 = aVar.itemView;
            l.b(view9, "viewHolder.itemView");
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView2, "viewHolder.itemView.iv_loading");
            imageView2.setVisibility(0);
            LiveEffectContext.f3807a.c().b().a((Sticker) ZeusTransformUtils.preCheckCast(this.f3932c.get(i), Sticker.class, "com.byted.broadcast.lite"), this.d == i, (LiveSmallItemBeautyHelper.b) ZeusTransformUtils.preCheckCast(this.f, LiveSmallItemBeautyHelper.b.class, "com.byted.broadcast.lite"));
        }
        function22.invoke(aVar, this.f3932c.get(i));
        aVar.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(aVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallSubItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.g$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f3936b;

        h(a aVar) {
            this.f3936b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition = this.f3936b.getAdapterPosition();
            if (adapterPosition < 0 || adapterPosition >= LiveSmallSubItemBeautyAdapter.this.f3932c.size() || !LiveEffectContext.f3807a.c().a().a((Sticker) ZeusTransformUtils.preCheckCast(LiveSmallSubItemBeautyAdapter.this.f3932c.get(adapterPosition), Sticker.class, "com.byted.broadcast.lite"))) {
                return;
            }
            LiveSmallSubItemBeautyAdapter.this.d = adapterPosition;
            d dVar = LiveSmallSubItemBeautyAdapter.this.e;
            if (dVar != null) {
                dVar.a((Sticker) ZeusTransformUtils.preCheckCast(LiveSmallSubItemBeautyAdapter.this.f3932c.get(LiveSmallSubItemBeautyAdapter.this.d), Sticker.class, "com.byted.broadcast.lite"));
            }
            LiveSmallSubItemBeautyAdapter.this.notifyDataSetChanged();
        }
    }

    public final void a(List<Sticker> list) {
        List<Sticker> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "list");
        this.f3932c = list2;
        notifyDataSetChanged();
    }

    public final void a(int i) {
        this.d = i;
    }

    public final void a(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "listener");
        this.e = dVar2;
    }
}

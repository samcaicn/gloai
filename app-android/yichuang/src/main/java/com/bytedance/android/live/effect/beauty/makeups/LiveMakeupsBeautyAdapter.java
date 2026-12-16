package com.bytedance.android.live.effect.beauty.makeups;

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
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.effectmanager.effect.b.f;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveMakeupsBeautyAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006*\u0001\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\"#B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u001c\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0004H\u0016J\u001c\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0016J\u0006\u0010\u001a\u001a\u00020\u0013J\u0006\u0010\u001b\u001a\u00020\u0013J\u0014\u0010\u001c\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$LiveMakeupsViewHolder;", "itemLayoutId", "", "(I)V", "TAG", "", "beautyDownloadCallback", "com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$beautyDownloadCallback$1", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$beautyDownloadCallback$1;", "listener", "Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$OnSelectItemChangeListener;", "selectIndex", "stickerList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "getItemCount", "onBindViewHolder", "", "viewHolder", "index", "onCreateViewHolder", "view", "Landroid/view/ViewGroup;", "type", "onPause", "onResume", "setData", "list", "", "setOnSelectItemChangeListener", "setSelect", "sticker", "LiveMakeupsViewHolder", "OnSelectItemChangeListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveMakeupsBeautyAdapter extends RecyclerView.Adapter<a> {

    /* renamed from: a, reason: collision with root package name */
    private final String f3850a;

    /* renamed from: b, reason: collision with root package name */
    private final List<Sticker> f3851b;

    /* renamed from: c, reason: collision with root package name */
    private int f3852c;
    private b d;
    private final c e;
    private final int f;

    /* compiled from: LiveMakeupsBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$OnSelectItemChangeListener;", "", "onChange", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(Sticker sticker);
    }

    public LiveMakeupsBeautyAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ LiveMakeupsBeautyAdapter(int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_beauty_makeups, "layout", "ttlive_effect_item_beauty_makeups") : i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(a aVar, int i) {
        a((a) ZeusTransformUtils.preCheckCast(aVar, a.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.bytedance.android.live.effect.c.a.b$a] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveMakeupsBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$LiveMakeupsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter;Landroid/view/View;)V", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class a extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveMakeupsBeautyAdapter f3853a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LiveMakeupsBeautyAdapter liveMakeupsBeautyAdapter, View view) {
            super(view);
            l.d(view, "view");
            this.f3853a = liveMakeupsBeautyAdapter;
        }
    }

    public LiveMakeupsBeautyAdapter(int i) {
        this.f = i;
        this.f3850a = "LiveSmallItemBeautyAdapter";
        this.f3851b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.e = new c();
    }

    /* compiled from: LiveMakeupsBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$beautyDownloadCallback$1", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper$LiveBeautyDownloadCallback;", "onError", "", "onSuccess", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements ILiveMakeupsBeautyHelper.a {
        @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper.a
        public void a() {
        }

        c() {
        }

        @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper.a
        public void a(Sticker sticker) {
            l.d(sticker, "sticker");
            LiveMakeupsBeautyAdapter.this.notifyDataSetChanged();
        }
    }

    public a a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "view");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.f, viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(view…temLayoutId, view, false)");
        return new a(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f3851b.size() + 1;
    }

    public void a(a aVar, int i) {
        l.d(aVar, "viewHolder");
        if (this.f3852c == i) {
            View view = aVar.itemView;
            l.b(view, "viewHolder.itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.border, "id", "border"));
            l.b(findViewById, "viewHolder.itemView.border");
            findViewById.setVisibility(0);
            if (LiveComposerMonitor.b()) {
                View view2 = aVar.itemView;
                l.b(view2, "viewHolder.itemView");
                ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#FACE15"));
            } else {
                View view3 = aVar.itemView;
                l.b(view3, "viewHolder.itemView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
                View view4 = aVar.itemView;
                l.b(view4, "viewHolder.itemView");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view4.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "viewHolder.itemView.context");
                textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_preview_beauty_item_text_color, "color", "ttlive_effect_broadcast_preview_beauty_item_text_color")));
            }
        } else {
            View view5 = aVar.itemView;
            l.b(view5, "viewHolder.itemView");
            View findViewById2 = view5.findViewById(ZeusTransformUtils.mapRes(R.id.border, "id", "border"));
            l.b(findViewById2, "viewHolder.itemView.border");
            findViewById2.setVisibility(4);
            if (LiveComposerMonitor.b()) {
                View view6 = aVar.itemView;
                l.b(view6, "viewHolder.itemView");
                ((TextView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#FFFFFF"));
            } else {
                View view7 = aVar.itemView;
                l.b(view7, "viewHolder.itemView");
                ((TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#FFFFFF"));
            }
        }
        if (i == 0) {
            View view8 = aVar.itemView;
            l.b(view8, "viewHolder.itemView");
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, "viewHolder.itemView.iv_loading");
            imageView.setVisibility(8);
            View view9 = aVar.itemView;
            l.b(view9, "viewHolder.itemView");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "viewHolder.itemView.tv_name");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_makeups_none, "string", "ttlive_effect_makeups_none")), CharSequence.class, "com.byted.broadcast.lite"));
            if (LiveComposerMonitor.b()) {
                View view10 = aVar.itemView;
                l.b(view10, "viewHolder.itemView");
                ((SimpleDraweeView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), SimpleDraweeView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_ic_start_live_no_select_ns, "drawable", "ttlive_effect_ic_start_live_no_select_ns"));
            } else {
                View view11 = aVar.itemView;
                l.b(view11, "viewHolder.itemView");
                ((SimpleDraweeView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), SimpleDraweeView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_ic_start_live_no_select, "drawable", "ttlive_effect_ic_start_live_no_select"));
            }
            View view12 = aVar.itemView;
            l.b(view12, "viewHolder.itemView");
            View findViewById3 = view12.findViewById(ZeusTransformUtils.mapRes(R.id.item_makeups_dot, "id", "item_makeups_dot"));
            l.b(findViewById3, "viewHolder.itemView.item_makeups_dot");
            findViewById3.setVisibility(8);
        } else {
            Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(this.f3851b.get(i - 1), Sticker.class, "com.byted.broadcast.lite");
            i icon = sticker.getIcon();
            if (icon != null) {
                View view13 = aVar.itemView;
                l.b(view13, "viewHolder.itemView");
                com.bytedance.android.livesdk.chatroom.n.l.b((SimpleDraweeView) ZeusTransformUtils.preCheckCast(view13.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), SimpleDraweeView.class, "com.byted.broadcast.lite"), new ImageModel(icon.a(), icon.b()));
            }
            View view14 = aVar.itemView;
            l.b(view14, "viewHolder.itemView");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view14.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "viewHolder.itemView.tv_name");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(sticker.getName(), CharSequence.class, "com.byted.broadcast.lite"));
            if (LiveEffectContext.f3807a.c().a().a(sticker)) {
                View view15 = aVar.itemView;
                l.b(view15, "viewHolder.itemView");
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view15.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView2, "viewHolder.itemView.iv_loading");
                imageView2.setVisibility(8);
            } else {
                View view16 = aVar.itemView;
                l.b(view16, "viewHolder.itemView");
                ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(view16.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), ImageView.class, "com.byted.broadcast.lite");
                l.b(imageView3, "viewHolder.itemView.iv_loading");
                imageView3.setVisibility(0);
                LiveEffectContext.f3807a.c().c().a(sticker);
            }
            Effect effect = sticker.getEffect();
            if (effect != null) {
                LiveEffectContext.f3807a.c().c().a(effect, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new d(aVar), com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
            }
        }
        aVar.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(aVar, i), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveMakeupsBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$onBindViewHolder$2$1", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "onTagNeedNotUpdate", "", "onTagNeedUpdate", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements com.ss.android.ugc.effectmanager.effect.b.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f3855a;

        d(a aVar) {
            this.f3855a = aVar;
        }

        public void a() {
            View view = this.f3855a.itemView;
            l.b(view, "viewHolder.itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_makeups_dot, "id", "item_makeups_dot"));
            l.b(findViewById, "viewHolder.itemView.item_makeups_dot");
            findViewById.setVisibility(8);
        }

        public void b() {
            View view = this.f3855a.itemView;
            l.b(view, "viewHolder.itemView");
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_makeups_dot, "id", "item_makeups_dot"));
            l.b(findViewById, "viewHolder.itemView.item_makeups_dot");
            findViewById.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveMakeupsBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f3857b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3858c;

        e(a aVar, int i) {
            this.f3857b = aVar;
            this.f3858c = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveMakeupsBeautyAdapter.this.f3852c = this.f3857b.getAdapterPosition();
            if (LiveMakeupsBeautyAdapter.this.f3852c < 0 || LiveMakeupsBeautyAdapter.this.f3852c > LiveMakeupsBeautyAdapter.this.f3851b.size()) {
                return;
            }
            if (this.f3858c == 0) {
                b bVar = LiveMakeupsBeautyAdapter.this.d;
                if (bVar != null) {
                    bVar.a(null);
                }
            } else {
                final Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(LiveMakeupsBeautyAdapter.this.f3851b.get(LiveMakeupsBeautyAdapter.this.f3852c - 1), Sticker.class, "com.byted.broadcast.lite");
                LiveEffectContext.f3807a.c().a().a(sticker.getRealId(), sticker.getTagsUpdatedAt(), (f) ZeusTransformUtils.preCheckCast(new f() { // from class: com.bytedance.android.live.effect.c.a.b.e.1
                    public final void a() {
                        Effect effect = sticker.getEffect();
                        if (effect != null) {
                            LiveEffectContext.f3807a.c().c().a(effect, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new a(), com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
                        }
                    }

                    /* compiled from: LiveMakeupsBeautyAdapter.kt */
                    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyAdapter$onBindViewHolder$3$1$1$1", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "onTagNeedNotUpdate", "", "onTagNeedUpdate", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
                    /* renamed from: com.bytedance.android.live.effect.c.a.b$e$1$a */
                    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                    public static final class a implements com.ss.android.ugc.effectmanager.effect.b.e {
                        a() {
                        }

                        public void a() {
                            View view = e.this.f3857b.itemView;
                            l.b(view, "viewHolder.itemView");
                            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_makeups_dot, "id", "item_makeups_dot"));
                            l.b(findViewById, "viewHolder.itemView.item_makeups_dot");
                            findViewById.setVisibility(8);
                        }

                        public void b() {
                            View view = e.this.f3857b.itemView;
                            l.b(view, "viewHolder.itemView");
                            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.item_makeups_dot, "id", "item_makeups_dot"));
                            l.b(findViewById, "viewHolder.itemView.item_makeups_dot");
                            findViewById.setVisibility(0);
                        }
                    }
                }, f.class, "com.byted.broadcast.lite"));
                if (!LiveEffectContext.f3807a.c().a().a(sticker)) {
                    return;
                }
                b bVar2 = LiveMakeupsBeautyAdapter.this.d;
                if (bVar2 != null) {
                    bVar2.a(sticker);
                }
            }
            LiveMakeupsBeautyAdapter.this.notifyDataSetChanged();
        }
    }

    public final void a(List<Sticker> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "list");
        int size = this.f3851b.size();
        this.f3851b.clear();
        this.f3851b.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        notifyItemRangeChanged(1, size);
        notifyItemRangeInserted(size, this.f3851b.size() - size);
    }

    public final void a(Sticker sticker) {
        int i = this.f3852c;
        Iterator<Sticker> it = this.f3851b.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((Sticker) ZeusTransformUtils.preCheckCast(it.next(), Sticker.class, "com.byted.broadcast.lite")).equals(sticker)) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = i2 + 1;
        this.f3852c = i3;
        if (i3 < 0 || i3 >= getItemCount()) {
            return;
        }
        notifyItemChanged(i);
        notifyItemChanged(this.f3852c);
    }

    public final void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "listener");
        this.d = bVar2;
    }

    public final void a() {
        LiveEffectContext.f3807a.c().c().a((ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.preCheckCast(this.e, ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite"));
    }

    public final void b() {
        LiveEffectContext.f3807a.c().c().b((ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.preCheckCast(this.e, ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite"));
    }
}

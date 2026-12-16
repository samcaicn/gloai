package com.bytedance.android.live.effect.sticker.ui.gestureV2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveGestureMagicTabAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 )2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003)*+B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000eJ\b\u0010\u0019\u001a\u00020\u000eH\u0016J\u001c\u0010\u001a\u001a\u00020\u00142\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\u001c\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0016J\u001a\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u000e\u0010%\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\nJ$\u0010&\u001a\u00020\u00142\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000eH\u0002R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter$GestureMagicTabViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "categoryResponseList", "", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectCategoryResponse;", "gestureTabChangeListener", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter$GestureTabChangeListener;", "isOpen", "", "selectPosition", "", "tabSelectMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "bindData", "", "canSelect", "changeSelectType", "isSelect", "position", "getItemCount", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "redPointShow", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "listener", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "setTabChangeListener", "showRedPoint", "response", "i", "Companion", "GestureMagicTabViewHolder", "GestureTabChangeListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveGestureMagicTabAdapter extends RecyclerView.Adapter<b> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4148a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private List<EffectCategoryResponse> f4149b;

    /* renamed from: c, reason: collision with root package name */
    private int f4150c;
    private c d;
    private boolean e;
    private final HashMap<String, Boolean> f;
    private final Context g;

    /* compiled from: LiveGestureMagicTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter$GestureTabChangeListener;", "", "onChange", "", "position", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(int i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(b bVar, int i) {
        a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.bytedance.android.live.effect.sticker.ui.gestureV2.c$b] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public final void a(List<EffectCategoryResponse> list) {
        this.f4149b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        notifyDataSetChanged();
        c cVar = this.d;
        if (cVar != null) {
            cVar.a(this.f4150c);
        }
    }

    public final void a(c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "listener");
        this.d = cVar2;
    }

    public final void a(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
    }

    public final void a(boolean z, int i) {
        List<EffectCategoryResponse> list;
        EffectCategoryResponse effectCategoryResponse;
        String id;
        List<EffectCategoryResponse> list2 = this.f4149b;
        if ((list2 != null ? list2.size() : -1) < i || (list = this.f4149b) == null || (effectCategoryResponse = (EffectCategoryResponse) ZeusTransformUtils.preCheckCast(list.get(i), EffectCategoryResponse.class, "com.byted.broadcast.lite")) == null || (id = effectCategoryResponse.getId()) == null) {
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).put(id, Boolean.valueOf(z));
        notifyItemChanged(i);
    }

    public b a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.g), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_live_gesture_magic_tab, "layout", "ttlive_effect_item_live_gesture_magic_tab"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "view");
        return new b(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<EffectCategoryResponse> list = this.f4149b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void a(b bVar, int i) {
        EffectCategoryResponse effectCategoryResponse;
        l.d(bVar, "holder");
        if (this.f4150c == i) {
            bVar.getF4153c().setVisibility(0);
        } else {
            bVar.getF4153c().setVisibility(4);
        }
        int i2 = this.f4150c;
        if (i == i2 || i + 1 == i2) {
            bVar.getE().setVisibility(8);
        } else {
            bVar.getE().setVisibility(0);
        }
        List<EffectCategoryResponse> list = this.f4149b;
        if (list == null || (effectCategoryResponse = (EffectCategoryResponse) ZeusTransformUtils.preCheckCast(list.get(i), EffectCategoryResponse.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ImageModel imageModel = new ImageModel();
        ArrayList arrayList = new ArrayList();
        if (this.f4150c == i) {
            String icon_selected_url = effectCategoryResponse.getIcon_selected_url();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(icon_selected_url, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || n.a(charSequence))) {
                arrayList.add(icon_selected_url);
            }
        } else {
            String icon_normal_url = effectCategoryResponse.getIcon_normal_url();
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(icon_normal_url, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || n.a(charSequence2))) {
                arrayList.add(icon_normal_url);
            }
        }
        if (Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"))) {
            bVar.getF4152b().setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_ic_gesture_yeah, "drawable", "ttlive_effect_ic_gesture_yeah"));
        } else {
            imageModel.setUrls((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.chatroom.n.l.a(bVar.getF4152b(), imageModel);
        }
        if (((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).containsKey(effectCategoryResponse.getId()) && l.a((Boolean) ZeusTransformUtils.preCheckCast(this.f.get(effectCategoryResponse.getId()), Boolean.class, "com.byted.broadcast.lite"), true)) {
            bVar.getD().setVisibility(0);
        } else {
            bVar.getD().setVisibility(8);
        }
        if (this.f4150c != i) {
            bVar.getD().setAlpha(0.4f);
        } else {
            bVar.getD().setAlpha(1.0f);
        }
        bVar.getF().setVisibility(8);
        a(bVar, effectCategoryResponse, 0);
        bVar.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(bVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGestureMagicTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f4155b;

        d(b bVar) {
            this.f4155b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (LiveGestureMagicTabAdapter.this.e && LiveGestureMagicTabAdapter.this.f4150c != this.f4155b.getAdapterPosition()) {
                LiveGestureMagicTabAdapter liveGestureMagicTabAdapter = LiveGestureMagicTabAdapter.this;
                liveGestureMagicTabAdapter.notifyItemChanged(liveGestureMagicTabAdapter.f4150c);
                LiveGestureMagicTabAdapter.this.f4150c = this.f4155b.getAdapterPosition();
                LiveGestureMagicTabAdapter liveGestureMagicTabAdapter2 = LiveGestureMagicTabAdapter.this;
                liveGestureMagicTabAdapter2.notifyItemChanged(liveGestureMagicTabAdapter2.f4150c);
                c cVar = LiveGestureMagicTabAdapter.this.d;
                if (cVar != null) {
                    cVar.a(LiveGestureMagicTabAdapter.this.f4150c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(b bVar, EffectCategoryResponse effectCategoryResponse, int i) {
        if (i >= effectCategoryResponse.getTotalEffects().size() || i == 30) {
            bVar.getF().setVisibility(8);
        } else {
            a((Effect) ZeusTransformUtils.preCheckCast(effectCategoryResponse.getTotalEffects().get(i), Effect.class, "com.byted.broadcast.lite"), (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new e(bVar, effectCategoryResponse, i), com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveGestureMagicTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter$showRedPoint$1", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "onTagNeedNotUpdate", "", "onTagNeedUpdate", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements com.ss.android.ugc.effectmanager.effect.b.e {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f4157b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ EffectCategoryResponse f4158c;
        final /* synthetic */ int d;

        e(b bVar, EffectCategoryResponse effectCategoryResponse, int i) {
            this.f4157b = bVar;
            this.f4158c = effectCategoryResponse;
            this.d = i;
        }

        public void a() {
            LiveGestureMagicTabAdapter.this.a(this.f4157b, this.f4158c, this.d + 1);
        }

        public void b() {
            this.f4157b.getF().setVisibility(0);
        }
    }

    private final void a(Effect effect, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        com.ss.android.ugc.effectmanager.effect.b.e eVar2 = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        if (eVar2 == null) {
            return;
        }
        List tags = effect.getTags();
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(tags, Collection.class, "com.byted.broadcast.lite");
        if ((collection == null || collection.isEmpty()) || !tags.contains("new")) {
            eVar2.a();
        } else {
            LiveEffectContext.f3807a.c().a().a(effect.getId(), effect.getTagsUpdatedAt(), eVar2);
        }
    }

    /* compiled from: LiveGestureMagicTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter$GestureMagicTabViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter;Landroid/view/View;)V", "background", "getBackground", "()Landroid/view/View;", "icon", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "isSelect", "line", "getLine", "redPoint", "getRedPoint", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class b extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveGestureMagicTabAdapter f4151a;

        /* renamed from: b, reason: collision with root package name */
        private final ImageView f4152b;

        /* renamed from: c, reason: collision with root package name */
        private final View f4153c;
        private final View d;
        private final View e;
        private final View f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LiveGestureMagicTabAdapter liveGestureMagicTabAdapter, View view) {
            super(view);
            l.d(view, "itemView");
            this.f4151a = liveGestureMagicTabAdapter;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
            l.b(findViewById, "itemView.findViewById(R.id.icon)");
            this.f4152b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.background, "id", "background"));
            l.b(findViewById2, "itemView.findViewById(R.id.background)");
            this.f4153c = findViewById2;
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.select_view, "id", "select_view"));
            l.b(findViewById3, "itemView.findViewById(R.id.select_view)");
            this.d = findViewById3;
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_line, "id", "ttlive_line"));
            l.b(findViewById4, "itemView.findViewById(R.id.ttlive_line)");
            this.e = findViewById4;
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_point, "id", "red_point"));
            l.b(findViewById5, "itemView.findViewById(R.id.red_point)");
            this.f = findViewById5;
        }

        /* renamed from: a, reason: from getter */
        public final ImageView getF4152b() {
            return this.f4152b;
        }

        /* renamed from: b, reason: from getter */
        public final View getF4153c() {
            return this.f4153c;
        }

        /* renamed from: c, reason: from getter */
        public final View getD() {
            return this.d;
        }

        /* renamed from: d, reason: from getter */
        public final View getE() {
            return this.e;
        }

        /* renamed from: e, reason: from getter */
        public final View getF() {
            return this.f;
        }
    }

    /* compiled from: LiveGestureMagicTabAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter$Companion;", "", "()V", "TAG_RED_DOT", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}

package com.bytedance.android.live.effect.sticker.ui.gestureV2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.effectmanager.effect.b.f;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveGestureMagicListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0003123B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u001e\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u0017\u001a\u00020\nH\u0002J\u001c\u0010\u001d\u001a\u00020\u00132\n\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001bH\u0016J\u001c\u0010 \u001a\u00060\u0002R\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001bH\u0016J \u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010'\u001a\u00020(H\u0016J\u0018\u0010)\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u0018\u0010*\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u001c\u0010+\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0010\u0010.\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\nH\u0002J\u000e\u0010/\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\bJ\u000e\u00100\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter$GestureMagicViewHolder;", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$StickerDownloadListener;", "()V", "composerPresenter", "Lcom/bytedance/android/live/effect/sticker/presenter/AbsBaseLiveStickerPresenter;", "composerSelectChangeListener", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter$GestureSelectChangeListener;", "downloadingSticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "effectCategoryResponse", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectCategoryResponse;", "isOpen", "", "selectSticker", "stickerList", "", "bindData", "", "response", "canSelect", "contains", "sticker", "list", "", "getItemCount", "", "indexOf", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onDownloadFail", "panel", "", "e", "Lcom/ss/android/ugc/effectmanager/common/task/ExceptionResult;", "onDownloadStart", "onDownloadSuccess", "redPointShow", "listener", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "replaceSticker", "setSelectChangeListener", "setSelectSticker", "Companion", "GestureMagicViewHolder", "GestureSelectChangeListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveGestureMagicListAdapter extends RecyclerView.Adapter<b> implements i.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4135a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.android.live.effect.sticker.a.a f4136b;

    /* renamed from: c, reason: collision with root package name */
    private c f4137c;
    private Sticker d;
    private final List<Sticker> e;
    private EffectCategoryResponse f;
    private Sticker g;
    private boolean h = true;

    /* compiled from: LiveGestureMagicListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter$GestureSelectChangeListener;", "", "onSelectChange", "", "isSelect", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(boolean z, Sticker sticker);
    }

    public LiveGestureMagicListAdapter() {
        com.bytedance.android.live.effect.sticker.a.b a2 = LiveEffectContext.f3807a.c().a();
        l.b(a2, "LiveEffectContext.effect…ice.liveComposerPresenter");
        this.f4136b = (com.bytedance.android.live.effect.sticker.a.a) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.effect.sticker.a.a.class, "com.byted.broadcast.lite");
        this.e = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ int a(LiveGestureMagicListAdapter liveGestureMagicListAdapter, List list, Sticker sticker) {
        return liveGestureMagicListAdapter.a((List<Sticker>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), sticker);
    }

    public static final /* synthetic */ void a(LiveGestureMagicListAdapter liveGestureMagicListAdapter, Sticker sticker, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        liveGestureMagicListAdapter.a(sticker, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ boolean a(LiveGestureMagicListAdapter liveGestureMagicListAdapter, Sticker sticker, List list) {
        return liveGestureMagicListAdapter.a(sticker, (List<Sticker>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(b bVar, int i) {
        a((b) ZeusTransformUtils.preCheckCast(bVar, b.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.bytedance.android.live.effect.sticker.ui.gestureV2.b$b] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* synthetic */ b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(viewGroup, i), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public final void a(EffectCategoryResponse effectCategoryResponse) {
        if (effectCategoryResponse == null || Lists.isEmpty(effectCategoryResponse.getTotalEffects())) {
            return;
        }
        this.f = effectCategoryResponse;
        this.e.clear();
        Iterator it = effectCategoryResponse.getTotalEffects().iterator();
        while (it.hasNext()) {
            Sticker a2 = com.bytedance.android.live.effect.sticker.e.a((Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite"));
            a2.setDownloaded(this.f4136b.a(a2));
            List<Sticker> list = this.e;
            l.b(a2, "sticker");
            list.add(a2);
        }
        Sticker sticker = this.d;
        if (sticker != null) {
            if (sticker == null) {
                l.a();
            }
            if (!a(sticker, this.e)) {
                this.d = (Sticker) ZeusTransformUtils.preCheckCast((Object) null, Sticker.class, "com.byted.broadcast.lite");
            }
        }
        notifyDataSetChanged();
    }

    public final void a(c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "listener");
        this.f4137c = cVar2;
    }

    public final void a(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
    }

    public final void a(Sticker sticker) {
        l.d(sticker, "sticker");
        if (Sticker.Companion.equals(this.d, sticker)) {
            return;
        }
        Sticker sticker2 = this.d;
        if (sticker2 != null) {
            List<Sticker> list = this.e;
            if (sticker2 == null) {
                l.a();
            }
            notifyItemChanged(a(list, sticker2));
        }
        int a2 = a(this.e, sticker);
        this.d = (Sticker) ZeusTransformUtils.preCheckCast(this.e.get(a2), Sticker.class, "com.byted.broadcast.lite");
        notifyItemChanged(a2);
    }

    public b a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_live_gesture_magic, "layout", "ttlive_effect_item_live_gesture_magic"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…ure_magic, parent, false)");
        return new b(this, inflate);
    }

    public void a(b bVar, int i) {
        ImageModel c2;
        l.d(bVar, "holder");
        Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(this.e.get(i), Sticker.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.i icon = sticker.getIcon();
        if (icon != null && (c2 = icon.c()) != null) {
            com.bytedance.android.livesdk.chatroom.n.l.a(bVar.getF4139b(), c2);
        }
        bVar.getF4140c().setVisibility(8);
        if (Sticker.Companion.equals(this.d, sticker)) {
            bVar.getF4140c().setVisibility(0);
        }
        bVar.getE().setVisibility(sticker.isDownloading() ? 0 : 8);
        bVar.getD().setVisibility(sticker.isDownloaded() ? 8 : 0);
        a(sticker, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new d(bVar), com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
        bVar.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(bVar, sticker), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGestureMagicListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter$onBindViewHolder$2", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "onTagNeedNotUpdate", "", "onTagNeedUpdate", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements com.ss.android.ugc.effectmanager.effect.b.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f4141a;

        d(b bVar) {
            this.f4141a = bVar;
        }

        public void a() {
            this.f4141a.getF().setVisibility(8);
        }

        public void b() {
            this.f4141a.getF().setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGestureMagicListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f4143b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Sticker f4144c;

        e(b bVar, Sticker sticker) {
            this.f4143b = bVar;
            this.f4144c = sticker;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveGestureMagicListAdapter liveGestureMagicListAdapter;
            int a2;
            c cVar;
            if (LiveGestureMagicListAdapter.this.h) {
                final Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(LiveGestureMagicListAdapter.this.e.get(this.f4143b.getAdapterPosition()), Sticker.class, "com.byted.broadcast.lite");
                LiveGestureMagicListAdapter.this.f4136b.a(sticker.getRealId(), this.f4144c.getTagsUpdatedAt(), (f) ZeusTransformUtils.preCheckCast(new f() { // from class: com.bytedance.android.live.effect.sticker.ui.gestureV2.b.e.1
                    public final void a() {
                        LiveGestureMagicListAdapter.a(LiveGestureMagicListAdapter.this, sticker, (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.preCheckCast(new com.ss.android.ugc.effectmanager.effect.b.e() { // from class: com.bytedance.android.live.effect.sticker.ui.gestureV2.b.e.1.1
                            public void a() {
                                e.this.f4143b.getF().setVisibility(8);
                            }

                            public void b() {
                                e.this.f4143b.getF().setVisibility(0);
                            }
                        }, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite"));
                    }
                }, f.class, "com.byted.broadcast.lite"));
                if (Sticker.Companion.equals(sticker, LiveGestureMagicListAdapter.this.d)) {
                    c cVar2 = LiveGestureMagicListAdapter.this.f4137c;
                    if (cVar2 != null) {
                        cVar2.a(false, LiveGestureMagicListAdapter.this.d);
                    }
                    LiveGestureMagicListAdapter.this.d = (Sticker) ZeusTransformUtils.preCheckCast((Object) null, Sticker.class, "com.byted.broadcast.lite");
                } else if (!LiveGestureMagicListAdapter.this.f4136b.a(sticker)) {
                    LiveGestureMagicListAdapter.this.g = sticker;
                    LiveGestureMagicListAdapter.this.f4136b.a(StickerPanel.f3815b, sticker, (i.a) ZeusTransformUtils.preCheckCast(LiveGestureMagicListAdapter.this, i.a.class, "com.byted.broadcast.lite"));
                } else {
                    if (!Sticker.Companion.equals(LiveGestureMagicListAdapter.this.d, sticker) && (cVar = LiveGestureMagicListAdapter.this.f4137c) != null) {
                        cVar.a(false, LiveGestureMagicListAdapter.this.d);
                    }
                    Sticker sticker2 = LiveGestureMagicListAdapter.this.d;
                    LiveGestureMagicListAdapter.this.d = sticker;
                    if (sticker2 != null) {
                        LiveGestureMagicListAdapter liveGestureMagicListAdapter2 = LiveGestureMagicListAdapter.this;
                        if (LiveGestureMagicListAdapter.a(liveGestureMagicListAdapter2, sticker2, liveGestureMagicListAdapter2.e) && (a2 = LiveGestureMagicListAdapter.a((liveGestureMagicListAdapter = LiveGestureMagicListAdapter.this), liveGestureMagicListAdapter.e, sticker2)) >= 0) {
                            LiveGestureMagicListAdapter.this.notifyItemChanged(a2);
                        }
                    }
                    c cVar3 = LiveGestureMagicListAdapter.this.f4137c;
                    if (cVar3 != null) {
                        cVar3.a(true, LiveGestureMagicListAdapter.this.d);
                    }
                }
                LiveGestureMagicListAdapter.this.b(sticker);
                LiveGestureMagicListAdapter.this.notifyItemChanged(this.f4143b.getAdapterPosition());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (Lists.isEmpty(this.e)) {
            return 0;
        }
        return this.e.size();
    }

    @Override // com.bytedance.android.live.effect.b.i.a
    public void a(String str, Sticker sticker) {
        l.d(str, "panel");
        l.d(sticker, "sticker");
        if (b(sticker) >= 0) {
            notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.android.live.effect.b.i.a
    public void a(String str, Sticker sticker, com.ss.android.ugc.effectmanager.common.c.a aVar) {
        l.d(str, "panel");
        l.d(sticker, "sticker");
        l.d(aVar, "e");
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_download_fail_tip, "string", "ttlive_effect_live_download_fail_tip"));
        int b2 = b(sticker);
        if (b2 >= 0) {
            notifyItemChanged(b2);
        }
    }

    @Override // com.bytedance.android.live.effect.b.i.a
    public void b(String str, Sticker sticker) {
        int a2;
        l.d(str, "panel");
        l.d(sticker, "sticker");
        if (this.h) {
            long id = sticker.getId();
            Sticker sticker2 = this.g;
            Object valueOf = sticker2 != null ? Long.valueOf(sticker2.getId()) : -1;
            if (ZeusTransformUtils.instanceOf(valueOf, Long.class) && id == ((Long) ZeusTransformUtils.preCheckCast(valueOf, Long.class, "com.byted.broadcast.lite")).longValue()) {
                c cVar = this.f4137c;
                if (cVar != null) {
                    cVar.a(false, this.d);
                }
                Sticker sticker3 = this.d;
                this.d = sticker;
                if (sticker3 != null && a(sticker3, this.e) && (a2 = a(this.e, sticker3)) >= 0) {
                    notifyItemChanged(a2);
                }
                c cVar2 = this.f4137c;
                if (cVar2 != null) {
                    cVar2.a(true, this.d);
                }
            }
        }
        int b2 = b(sticker);
        if (b2 >= 0) {
            notifyItemChanged(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int b(Sticker sticker) {
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.e, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            if (Sticker.Companion.equals(sticker, (Sticker) ZeusTransformUtils.preCheckCast(this.e.get(i), Sticker.class, "com.byted.broadcast.lite"))) {
                this.e.set(i, sticker);
                return i;
            }
        }
        return -1;
    }

    private final boolean a(Sticker sticker, List<Sticker> list) {
        Object obj;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")).equals(sticker)) {
                break;
            }
        }
        return obj != null;
    }

    private final void a(Sticker sticker, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        com.ss.android.ugc.effectmanager.effect.b.e eVar2 = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        if (eVar2 == null) {
            return;
        }
        if (sticker != null && !Lists.isEmpty(sticker.getTags())) {
            List tags = sticker.getTags();
            if (tags == null) {
                l.a();
            }
            if (tags.contains("new")) {
                this.f4136b.a(sticker.getRealId(), sticker.getTagsUpdatedAt(), eVar2);
                return;
            }
        }
        eVar2.a();
    }

    /* compiled from: LiveGestureMagicListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter$GestureMagicViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter;Landroid/view/View;)V", "background", "getBackground", "()Landroid/view/View;", "downloadIcon", "getDownloadIcon", "icon", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "loading", "Landroid/widget/ProgressBar;", "getLoading", "()Landroid/widget/ProgressBar;", "redPoint", "getRedPoint", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class b extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveGestureMagicListAdapter f4138a;

        /* renamed from: b, reason: collision with root package name */
        private final ImageView f4139b;

        /* renamed from: c, reason: collision with root package name */
        private final View f4140c;
        private final View d;
        private final ProgressBar e;
        private final View f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LiveGestureMagicListAdapter liveGestureMagicListAdapter, View view) {
            super(view);
            l.d(view, "itemView");
            this.f4138a = liveGestureMagicListAdapter;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.image, "id", "image"));
            l.b(findViewById, "itemView.findViewById(R.id.image)");
            this.f4139b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
            View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.background, "id", "background"));
            l.b(findViewById2, "itemView.findViewById(R.id.background)");
            this.f4140c = findViewById2;
            View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.download_icon, "id", "download_icon"));
            l.b(findViewById3, "itemView.findViewById(R.id.download_icon)");
            this.d = findViewById3;
            View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.loading, "id", "loading"));
            l.b(findViewById4, "itemView.findViewById(R.id.loading)");
            this.e = (ProgressBar) ZeusTransformUtils.preCheckCast(findViewById4, ProgressBar.class, "com.byted.broadcast.lite");
            View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_point, "id", "red_point"));
            l.b(findViewById5, "itemView.findViewById(R.id.red_point)");
            this.f = findViewById5;
        }

        /* renamed from: a, reason: from getter */
        public final ImageView getF4139b() {
            return this.f4139b;
        }

        /* renamed from: b, reason: from getter */
        public final View getF4140c() {
            return this.f4140c;
        }

        /* renamed from: c, reason: from getter */
        public final View getD() {
            return this.d;
        }

        /* renamed from: d, reason: from getter */
        public final ProgressBar getE() {
            return this.e;
        }

        /* renamed from: e, reason: from getter */
        public final View getF() {
            return this.f;
        }
    }

    /* compiled from: LiveGestureMagicListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter$Companion;", "", "()V", "TAG_RED_DOT", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    private final int a(List<Sticker> list, Sticker sticker) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Sticker.Companion.equals((Sticker) ZeusTransformUtils.preCheckCast(it.next(), Sticker.class, "com.byted.broadcast.lite"), sticker)) {
                return i;
            }
            i++;
        }
        return -1;
    }
}

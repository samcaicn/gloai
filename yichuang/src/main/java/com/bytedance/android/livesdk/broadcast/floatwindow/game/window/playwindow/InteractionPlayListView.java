package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowEvents;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayTabData;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.PlayInfoAnchorData;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: InteractionPlayListView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0004\u001e\u001f !B0\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0014J \u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u000fR\u0012\u0010\f\u001a\u00060\rR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "context", "Landroid/content/Context;", "onPendingCheck", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "checked", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "adapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView$PlayListAdapter;", "interactionPlayTabData", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayTabData;", "openedPlayInfo", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/PlayInfoAnchorData;", "playInfoList", "", "getPlayInfoList", "()Ljava/util/List;", "tabIndex", "", "onMeasure", "widthSpec", "heightSpec", "setPlayInfoData", "openedPlayInfoData", "tabData", "BasePlayViewHolder", "PlayListAdapter", "PlayViewHolder", "SelectedPlayViewHolder", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractionPlayListView extends LiveOuterRecyclerView {
    private InteractionPlayTabData O;
    private PlayInfoAnchorData P;
    private final Function1<Boolean, ab> Q;
    private final b a;
    private int b;

    public static final /* synthetic */ InteractionPlayTabData c(InteractionPlayListView interactionPlayListView) {
        InteractionPlayTabData interactionPlayTabData = interactionPlayListView.O;
        if (interactionPlayTabData == null) {
            l.c("interactionPlayTabData");
        }
        return interactionPlayTabData;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InteractionPlayListView(android.content.Context r4, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.ab> r5) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "onPendingCheck"
            kotlin.jvm.internal.l.d(r5, r0)
            r3.<init>(r4)
            r3.Q = r5
            com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$b r5 = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$b
            r5.<init>()
            r3.a = r5
            r0 = 12
            int r0 = com.bytedance.android.live.core.utils.ay.b(r0)
            r2 = 0
            r3.setPadding(r2, r0, r2, r2)
            r3.setClipToPadding(r2)
            r3.setVerticalScrollBarEnabled(r2)
            r3.setHorizontalScrollBarEnabled(r2)
            java.lang.Class<com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$ItemAnimator> r0 = com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator.class
            r2 = 0
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r0, r1)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$ItemAnimator r0 = (com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.ItemAnimator) r0
            r3.setItemAnimator(r0)
            r0 = 2
            r3.setOverScrollMode(r0)
            com.bytedance.android.livesdk.widget.n r0 = new com.bytedance.android.livesdk.widget.n
            r0.<init>(r4)
            java.lang.Class<com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g> r4 = com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$g r4 = (com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.g) r4
            r3.setLayoutManager(r4)
            java.lang.Class<com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$a> r4 = com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r4, r1)
            com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView$a r4 = (com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a) r4
            r3.setAdapter(r4)
            r4 = -1
            r3.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.InteractionPlayListView.<init>(android.content.Context, kotlin.jvm.functions.Function1):void");
    }

    public void onMeasure(int widthSpec, int heightSpec) {
        if (View.MeasureSpec.getMode(heightSpec) == Integer.MIN_VALUE) {
            super.onMeasure(widthSpec, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(heightSpec), 1073741824));
        } else {
            super.onMeasure(widthSpec, heightSpec);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PlayInfoAnchorData> getPlayInfoList() {
        InteractionPlayTabData interactionPlayTabData = this.O;
        if (interactionPlayTabData == null) {
            l.c("interactionPlayTabData");
        }
        return interactionPlayTabData.d();
    }

    public final void a(int i, PlayInfoAnchorData playInfoAnchorData, InteractionPlayTabData interactionPlayTabData) {
        l.d(interactionPlayTabData, "tabData");
        this.b = i;
        this.P = playInfoAnchorData;
        this.O = interactionPlayTabData;
        this.a.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InteractionPlayListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView$PlayListAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView;)V", "onCheckedChangeListener", "Lkotlin/Function1;", "", "", "getItemCount", "getItemViewType", "position", "onBindViewTypeHolder", "holder", "onCreateViewTypeHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b extends v<v.b> {
        private final Function1<Integer, ab> b = (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite");

        /* compiled from: InteractionPlayListView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "index", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function1<Integer, ab> {
            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
                return ab.a;
            }

            public final void a(int i) {
                PlayInfoAnchorData playInfoAnchorData;
                int a = InteractionPlayListView.c(InteractionPlayListView.this).getA();
                if (a < 0) {
                    InteractionPlayListView.this.Q.invoke(true);
                    playInfoAnchorData = null;
                } else {
                    b.this.c(InteractionPlayListView.this.P == null ? a : a + 2);
                    playInfoAnchorData = (PlayInfoAnchorData) ZeusTransformUtils.preCheckCast(InteractionPlayListView.this.getPlayInfoList().get(a), PlayInfoAnchorData.class, "com.byted.broadcast.lite");
                }
                FloatWindowEvents.a.a(InteractionPlayListView.this.b, playInfoAnchorData != null ? playInfoAnchorData.getPlayInfoId() : null, ((PlayInfoAnchorData) ZeusTransformUtils.preCheckCast(InteractionPlayListView.this.getPlayInfoList().get(i), PlayInfoAnchorData.class, "com.byted.broadcast.lite")).getPlayInfoId());
                InteractionPlayListView.c(InteractionPlayListView.this).a(i);
            }
        }

        public b() {
        }

        public v.b a(ViewGroup viewGroup, int i) {
            l.d(viewGroup, "parent");
            if (i == 0) {
                return (v.b) ZeusTransformUtils.preCheckCast(new d(viewGroup), v.b.class, "com.byted.broadcast.lite");
            }
            if (i == 1) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractionPlayListView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "context");
                return (v.b) ZeusTransformUtils.preCheckCast(new v.a(context, ZeusTransformUtils.mapRes(R.layout.ttlive_layout_interaction_play_list_item_gap, "layout", "ttlive_layout_interaction_play_list_item_gap")), v.b.class, "com.byted.broadcast.lite");
            }
            if (i == 3) {
                View view = new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView.h(-1, 0), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                return (v.b) ZeusTransformUtils.preCheckCast(new v.a(view), v.b.class, "com.byted.broadcast.lite");
            }
            return (v.b) ZeusTransformUtils.preCheckCast(new c(viewGroup, this.b), v.b.class, "com.byted.broadcast.lite");
        }

        public void a(v.b bVar, int i) {
            l.d(bVar, "holder");
            if (ZeusTransformUtils.instanceOf(bVar, d.class)) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(bVar, d.class, "com.byted.broadcast.lite");
                PlayInfoAnchorData playInfoAnchorData = InteractionPlayListView.this.P;
                if (playInfoAnchorData == null) {
                    l.a();
                }
                dVar.a(playInfoAnchorData);
                return;
            }
            if (ZeusTransformUtils.instanceOf(bVar, c.class)) {
                if (InteractionPlayListView.this.P != null) {
                    i -= 2;
                }
                ((c) ZeusTransformUtils.preCheckCast(bVar, c.class, "com.byted.broadcast.lite")).a(i, (PlayInfoAnchorData) ZeusTransformUtils.preCheckCast(InteractionPlayListView.this.getPlayInfoList().get(i), PlayInfoAnchorData.class, "com.byted.broadcast.lite"), i == InteractionPlayListView.c(InteractionPlayListView.this).getA());
            }
        }

        public int b() {
            if (InteractionPlayListView.this.P == null) {
                return InteractionPlayListView.this.getPlayInfoList().size();
            }
            if (InteractionPlayListView.this.getPlayInfoList().size() == 1) {
                return 1;
            }
            return InteractionPlayListView.this.getPlayInfoList().size() + 2;
        }

        public int a(int i) {
            if (InteractionPlayListView.this.P != null) {
                if (i < 2) {
                    return i;
                }
                if (((PlayInfoAnchorData) ZeusTransformUtils.preCheckCast(InteractionPlayListView.this.getPlayInfoList().get(i - 2), PlayInfoAnchorData.class, "com.byted.broadcast.lite")).getIsOpen()) {
                    return 3;
                }
            }
            return 2;
        }
    }

    /* compiled from: InteractionPlayListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B0\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView$PlayViewHolder;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView$BasePlayViewHolder;", "parent", "Landroid/view/ViewGroup;", "onCheckedListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "checkImg", "Landroid/view/View;", "currentIndex", "layoutId", "getLayoutId", "()I", "bind", "data", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/PlayInfoAnchorData;", "isSelected", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class c extends a {
        private final View a;
        private int c;
        private final Function1<Integer, ab> d;

        /* compiled from: BaseGameBroadcastDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog$Companion$throttleClick$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<T> implements Consumer<Object> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
            }

            public final void accept(Object obj) {
                int i = this.b.c;
                if (this.b.a.isSelected() || i < 0) {
                    return;
                }
                this.b.a.setSelected(true);
                this.b.d.invoke(Integer.valueOf(i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup viewGroup, Function1<? super Integer, ab> function1) {
            super(viewGroup);
            Function1<Integer, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(viewGroup, "parent");
            l.d(function12, "onCheckedListener");
            this.d = function12;
            View findViewById = getA().findViewById(ZeusTransformUtils.mapRes(R.id.img_check, "id", "img_check"));
            l.b(findViewById, "rootView.findViewById(R.id.img_check)");
            this.a = findViewById;
            this.c = -1;
            BaseGameBroadcastDialog.a aVar = BaseGameBroadcastDialog.a;
            View a2 = getA();
            com.bytedance.android.live.core.rxutils.a.a.a(a2).throttleFirst(500, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(a2, this), Consumer.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.InteractionPlayListView.a
        public int b() {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_interaction_play_list_item, "layout", "ttlive_layout_interaction_play_list_item");
        }

        public final void a(int i, PlayInfoAnchorData playInfoAnchorData, boolean z) {
            l.d(playInfoAnchorData, "data");
            super.a(playInfoAnchorData);
            this.c = i;
            this.a.setSelected(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InteractionPlayListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\"\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u0012\u0010\u0005\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView$BasePlayViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "layoutId", "", "getLayoutId", "()I", "playDescTv", "Landroid/widget/TextView;", "getPlayDescTv", "()Landroid/widget/TextView;", "playNameTv", "getPlayNameTv", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "bind", "", "data", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/PlayInfoAnchorData;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a extends v.b {
        private final View a;
        private final TextView c;
        private final TextView d;

        public abstract int b();

        public a(ViewGroup viewGroup) {
            l.d(viewGroup, "parent");
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), b(), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…(layoutId, parent, false)");
            this.a = inflate;
            View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.play_name, "id", "play_name"));
            l.b(findViewById, "rootView.findViewById(R.id.play_name)");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.play_desc, "id", "play_desc"));
            l.b(findViewById2, "rootView.findViewById(R.id.play_desc)");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: from getter */
        public final View getA() {
            return this.a;
        }

        public final void a(PlayInfoAnchorData playInfoAnchorData) {
            l.d(playInfoAnchorData, "data");
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(playInfoAnchorData.getPlayInfoName(), CharSequence.class, "com.byted.broadcast.lite"));
            this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(playInfoAnchorData.getPlayDescription(), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: InteractionPlayListView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView$SelectedPlayViewHolder;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/InteractionPlayListView$BasePlayViewHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "layoutId", "", "getLayoutId", "()I", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class d extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ViewGroup viewGroup) {
            super(viewGroup);
            l.d(viewGroup, "parent");
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.InteractionPlayListView.a
        public int b() {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_interaction_play_list_item_selected, "layout", "ttlive_layout_interaction_play_list_item_selected");
        }
    }
}

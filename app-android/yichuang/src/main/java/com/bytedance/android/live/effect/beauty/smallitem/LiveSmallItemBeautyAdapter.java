package com.bytedance.android.live.effect.beauty.smallitem;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.LiveSmallItemBeautyHelper;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallSubItemBeautyAdapter;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;

/* compiled from: LiveSmallItemBeautyAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t*\u0001\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005CDEFGB!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\"\u001a\u00020\u0004H\u0016J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0016J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002J\b\u0010'\u001a\u00020\u0007H\u0002Js\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010&\u001a\u00020\u000426\u0010,\u001a2\u0012\u0013\u0012\u00110+¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020)0-2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u000702H\u0002J\u0010\u00103\u001a\u00020)2\u0006\u00104\u001a\u000205H\u0002J\u0018\u00106\u001a\u00020)2\u0006\u00104\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0004H\u0016J\u0018\u00107\u001a\u00020\u00022\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0004H\u0016J\u0006\u0010;\u001a\u00020)J\u0006\u0010<\u001a\u00020)J\u0014\u0010=\u001a\u00020)2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001b0?J\u000e\u0010@\u001a\u00020)2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010A\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010B\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u001bH\u0002J\u0010\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u001bH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006H"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemLayoutId", "", "subItemLayoutId", "enable", "", "(IIZ)V", "TAG", "", "beautyDownloadCallback", "com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$beautyDownloadCallback$1", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$beautyDownloadCallback$1;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "itemStates", "Landroid/util/SparseArray;", "listener", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$OnSelectItemChangeListener;", "selectIndex", "stickerList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "subItemSelectIndexArray", "useNewStyle", "getUseNewStyle", "()Z", "setUseNewStyle", "(Z)V", "getItemCount", "getItemViewType", "position", "getSubIndex", "index", "hasSwitchButton", "onBindBeautyItemViewHolder", "", "viewHolder", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$AbsSmallItemViewHolder;", "afterBind", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "sticker", "whenClick", "Lkotlin/Function1;", "onBindSwitchButtonViewHolder", "holder", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$SwitchButtonViewHolder;", "onBindViewHolder", "onCreateViewHolder", "view", "Landroid/view/ViewGroup;", "type", "onPause", "onResume", "setData", "list", "", "setEnable", "setOnSelectItemChangeListener", "showBottomDot", "AbsSmallItemViewHolder", "LiveSmallItemVideoViewHolder", "LiveSmallItemViewHolder", "OnSelectItemChangeListener", "SwitchButtonViewHolder", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSmallItemBeautyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: c, reason: collision with root package name */
    private int f3886c;
    private c d;
    private final int i;
    private final int j;
    private boolean k;

    /* renamed from: a, reason: collision with root package name */
    private final String f3884a = "LiveSmallItemBeautyAdapter";

    /* renamed from: b, reason: collision with root package name */
    private final List<Sticker> f3885b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private SparseArray<Boolean> e = new SparseArray<>();
    private SparseArray<Integer> f = new SparseArray<>();
    private final kotlin.g g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(f.f3892a, Function0.class, "com.byted.broadcast.lite"));
    private final e h = new e();

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$OnSelectItemChangeListener;", "", "onChange", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "onEnableChange", "enable", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(Sticker sticker);

        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler c() {
        return (Handler) ZeusTransformUtils.preCheckCast(this.g.a(), Handler.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        return true;
    }

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$AbsSmallItemViewHolder;", "<anonymous parameter 1>", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k extends m implements Function2<a, Sticker, ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final k f3903a = new k();

        k() {
            super(2);
        }

        public final void a(a aVar, Sticker sticker) {
            kotlin.jvm.internal.l.d(aVar, "<anonymous parameter 0>");
            kotlin.jvm.internal.l.d(sticker, "<anonymous parameter 1>");
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), (Sticker) ZeusTransformUtils.preCheckCast(obj2, Sticker.class, "com.byted.broadcast.lite"));
            return ab.a;
        }
    }

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l extends m implements Function1<Sticker, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final l f3904a = new l();

        l() {
            super(1);
        }

        public final boolean a(Sticker sticker) {
            kotlin.jvm.internal.l.d(sticker, "<anonymous parameter 0>");
            return false;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")));
        }
    }

    public LiveSmallItemBeautyAdapter(int i2, int i3, boolean z) {
        this.i = i2;
        this.j = i3;
        this.k = z;
        if (this.k) {
            return;
        }
        this.f3886c = -1;
    }

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$AbsSmallItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "subListAdapter", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter;", "getSubListAdapter", "()Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter;", "setSubListAdapter", "(Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter;)V", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private LiveSmallSubItemBeautyAdapter f3887a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            kotlin.jvm.internal.l.d(view, "view");
        }

        /* renamed from: a, reason: from getter */
        public final LiveSmallSubItemBeautyAdapter getF3887a() {
            return this.f3887a;
        }

        public final void a(LiveSmallSubItemBeautyAdapter liveSmallSubItemBeautyAdapter) {
            this.f3887a = liveSmallSubItemBeautyAdapter;
        }
    }

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$LiveSmallItemViewHolder;", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$AbsSmallItemViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3888a = new a(null);

        /* compiled from: LiveSmallItemBeautyAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$LiveSmallItemViewHolder$Companion;", "", "()V", "TYPE", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.effect.c.b.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            kotlin.jvm.internal.l.d(view, "view");
        }
    }

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f extends m implements Function0<Handler> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f3892a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$beautyDownloadCallback$1", "Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyDownloadCallback;", "onError", "", "onSuccess", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements LiveSmallItemBeautyHelper.b {
        @Override // com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.b
        public void a() {
        }

        e() {
        }

        /* compiled from: LiveSmallItemBeautyAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.effect.c.b.a$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                LiveSmallItemBeautyAdapter.this.notifyDataSetChanged();
            }
        }

        @Override // com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.b
        public void a(Sticker sticker) {
            kotlin.jvm.internal.l.d(sticker, "sticker");
            LiveSmallItemBeautyAdapter.this.c().post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view, int type) {
        kotlin.jvm.internal.l.d(view, "view");
        if (type == 1) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_preview_beauty_switch_button, "layout", "ttlive_effect_item_preview_beauty_switch_button"), view, false, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(view…itch_button, view, false)");
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new d(inflate), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), this.i, view, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate2, "LayoutInflater.from(view…temLayoutId, view, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new b(inflate2), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return (d() && position == 0) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!d()) {
            return this.f3885b.size();
        }
        if (this.f3885b.size() > 0) {
            return this.f3885b.size() + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        kotlin.jvm.internal.l.d(holder, "holder");
        if (ZeusTransformUtils.instanceOf(holder, a.class)) {
            if (d()) {
                position--;
            }
            a((a) ZeusTransformUtils.preCheckCast(holder, a.class, "com.byted.broadcast.lite"), position, (Function2) ZeusTransformUtils.preCheckCast(k.f3903a, Function2.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(l.f3904a, Function1.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(holder, d.class)) {
            a((d) ZeusTransformUtils.preCheckCast(holder, d.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(d dVar) {
        int i2;
        String str;
        View view = dVar.itemView;
        kotlin.jvm.internal.l.b(view, "holder.itemView");
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.switch_button, "id", "switch_button")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(liveSwitchButton, "holder.itemView.switch_button");
        liveSwitchButton.setChecked(this.k);
        View view2 = dVar.itemView;
        kotlin.jvm.internal.l.b(view2, "holder.itemView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.switch_text, "id", "switch_text")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "holder.itemView.switch_text");
        if (this.k) {
            i2 = R.string.ttlive_effect_switch_button_open;
            str = "ttlive_effect_switch_button_open";
        } else {
            i2 = R.string.ttlive_effect_switch_button_close;
            str = "ttlive_effect_switch_button_close";
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(i2, "string", str)), CharSequence.class, "com.byted.broadcast.lite"));
        View view3 = dVar.itemView;
        kotlin.jvm.internal.l.b(view3, "holder.itemView");
        ((LiveSwitchButton) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.switch_button, "id", "switch_button")), LiveSwitchButton.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((LiveSwitchButton.a) ZeusTransformUtils.preCheckCast(new j(dVar), LiveSwitchButton.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j implements LiveSwitchButton.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f3902b;

        j(d dVar) {
            this.f3902b = dVar;
        }

        public final void a(LiveSwitchButton liveSwitchButton, boolean z) {
            int i;
            String str;
            LiveSmallItemBeautyAdapter.this.k = z;
            View view = this.f3902b.itemView;
            kotlin.jvm.internal.l.b(view, "holder.itemView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.switch_text, "id", "switch_text")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "holder.itemView.switch_text");
            if (z) {
                i = R.string.ttlive_effect_switch_button_open;
                str = "ttlive_effect_switch_button_open";
            } else {
                i = R.string.ttlive_effect_switch_button_close;
                str = "ttlive_effect_switch_button_close";
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(i, "string", str)), CharSequence.class, "com.byted.broadcast.lite"));
            if (!z) {
                int i2 = LiveSmallItemBeautyAdapter.this.f3886c;
                LiveSmallItemBeautyAdapter.this.f3886c = -1;
                c cVar = LiveSmallItemBeautyAdapter.this.d;
                if (cVar != null) {
                    cVar.a((Sticker) null);
                }
                LiveSmallItemBeautyAdapter.this.notifyItemChanged(i2 + 1);
            }
            c cVar2 = LiveSmallItemBeautyAdapter.this.d;
            if (cVar2 != null) {
                cVar2.a(z);
            }
        }
    }

    private final void a(a aVar, int i2, Function2<? super a, ? super Sticker, ab> function2, Function1<? super Sticker, Boolean> function1) {
        Function2 function22;
        String str;
        c cVar;
        LiveSmallSubItemBeautyAdapter f3887a;
        Function2 function23 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if (this.f3886c == i2) {
            View view = aVar.itemView;
            kotlin.jvm.internal.l.b(view, "viewHolder.itemView");
            function22 = function23;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
            kotlin.jvm.internal.l.b(findViewById, "viewHolder.itemView.fold_layout");
            View findViewById2 = findViewById.findViewById(ZeusTransformUtils.mapRes(R.id.border, "id", "border"));
            kotlin.jvm.internal.l.b(findViewById2, "viewHolder.itemView.fold_layout.border");
            findViewById2.setVisibility(0);
            View view2 = aVar.itemView;
            kotlin.jvm.internal.l.b(view2, "viewHolder.itemView");
            View findViewById3 = view2.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
            kotlin.jvm.internal.l.b(findViewById3, "viewHolder.itemView.fold_layout");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, "com.byted.broadcast.lite");
            View view3 = aVar.itemView;
            kotlin.jvm.internal.l.b(view3, "viewHolder.itemView");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "viewHolder.itemView.context");
            textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_effect_broadcast_preview_beauty_item_text_color, "color", "ttlive_effect_broadcast_preview_beauty_item_text_color")));
            str = "com.byted.broadcast.lite";
        } else {
            function22 = function23;
            View view4 = aVar.itemView;
            kotlin.jvm.internal.l.b(view4, "viewHolder.itemView");
            View findViewById4 = view4.findViewById(ZeusTransformUtils.mapRes(R.id.expanded_layout, "id", "expanded_layout"));
            kotlin.jvm.internal.l.b(findViewById4, "viewHolder.itemView.expanded_layout");
            findViewById4.setVisibility(8);
            View view5 = aVar.itemView;
            kotlin.jvm.internal.l.b(view5, "viewHolder.itemView");
            View findViewById5 = view5.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
            kotlin.jvm.internal.l.b(findViewById5, "viewHolder.itemView.fold_layout");
            findViewById5.setVisibility(0);
            this.e.put(i2, false);
            View view6 = aVar.itemView;
            kotlin.jvm.internal.l.b(view6, "viewHolder.itemView");
            View findViewById6 = view6.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
            kotlin.jvm.internal.l.b(findViewById6, "viewHolder.itemView.fold_layout");
            View findViewById7 = findViewById6.findViewById(ZeusTransformUtils.mapRes(R.id.border, "id", "border"));
            kotlin.jvm.internal.l.b(findViewById7, "viewHolder.itemView.fold_layout.border");
            findViewById7.setVisibility(4);
            View view7 = aVar.itemView;
            kotlin.jvm.internal.l.b(view7, "viewHolder.itemView");
            View findViewById8 = view7.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
            kotlin.jvm.internal.l.b(findViewById8, "viewHolder.itemView.fold_layout");
            str = "com.byted.broadcast.lite";
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById8.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, str)).setTextColor(Color.parseColor("#FFFFFF"));
        }
        com.bytedance.android.live.base.model.i icon = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)).getIcon();
        if (icon != null) {
            View view8 = aVar.itemView;
            kotlin.jvm.internal.l.b(view8, "viewHolder.itemView");
            View findViewById9 = view8.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
            kotlin.jvm.internal.l.b(findViewById9, "viewHolder.itemView.fold_layout");
            com.bytedance.android.livesdk.chatroom.n.l.b((SimpleDraweeView) ZeusTransformUtils.preCheckCast(findViewById9.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), SimpleDraweeView.class, str), new ImageModel(icon.a(), icon.b()));
        }
        View view9 = aVar.itemView;
        kotlin.jvm.internal.l.b(view9, "viewHolder.itemView");
        View findViewById10 = view9.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
        kotlin.jvm.internal.l.b(findViewById10, "viewHolder.itemView.fold_layout");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById10.findViewById(ZeusTransformUtils.mapRes(R.id.tv_name, "id", "tv_name")), TextView.class, str);
        kotlin.jvm.internal.l.b(textView2, "viewHolder.itemView.fold_layout.tv_name");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)).getName(), CharSequence.class, str));
        Effect effect = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)).getEffect();
        boolean z = (effect == null || effect.getEffectType() != 1 || CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)).getSubStickers(), Collection.class, str))) ? false : true;
        if (LiveEffectContext.f3807a.c().a().a((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)) || z) {
            View view10 = aVar.itemView;
            kotlin.jvm.internal.l.b(view10, "viewHolder.itemView");
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), ImageView.class, str);
            kotlin.jvm.internal.l.b(imageView, "viewHolder.itemView.iv_loading");
            imageView.setVisibility(8);
        } else {
            View view11 = aVar.itemView;
            kotlin.jvm.internal.l.b(view11, "viewHolder.itemView");
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.iv_loading, "id", "iv_loading")), ImageView.class, str);
            kotlin.jvm.internal.l.b(imageView2, "viewHolder.itemView.iv_loading");
            imageView2.setVisibility(0);
            LiveSmallItemBeautyHelper.a(LiveEffectContext.f3807a.c().b(), (Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str), true, (LiveSmallItemBeautyHelper.b) null, 4, (Object) null);
        }
        if (z) {
            Boolean bool = this.e.get(i2, false);
            kotlin.jvm.internal.l.b(bool, "itemStates.get(index, false)");
            if (((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, str)).booleanValue()) {
                View view12 = aVar.itemView;
                kotlin.jvm.internal.l.b(view12, "viewHolder.itemView");
                View findViewById11 = view12.findViewById(ZeusTransformUtils.mapRes(R.id.expanded_layout, "id", "expanded_layout"));
                kotlin.jvm.internal.l.b(findViewById11, "viewHolder.itemView.expanded_layout");
                findViewById11.setVisibility(0);
                View view13 = aVar.itemView;
                kotlin.jvm.internal.l.b(view13, "viewHolder.itemView");
                View findViewById12 = view13.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
                kotlin.jvm.internal.l.b(findViewById12, "viewHolder.itemView.fold_layout");
                findViewById12.setVisibility(8);
                aVar.a(new LiveSmallSubItemBeautyAdapter(this.j));
                View view14 = aVar.itemView;
                kotlin.jvm.internal.l.b(view14, "viewHolder.itemView");
                RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(view14.findViewById(ZeusTransformUtils.mapRes(R.id.sub_beauty_list, "id", "sub_beauty_list")), RecyclerView.class, str);
                kotlin.jvm.internal.l.b(recyclerView, "viewHolder.itemView.sub_beauty_list");
                View view15 = aVar.itemView;
                kotlin.jvm.internal.l.b(view15, "viewHolder.itemView");
                recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view15.getContext(), str), Context.class, str), 0, false), RecyclerView.LayoutManager.class, str));
                View view16 = aVar.itemView;
                kotlin.jvm.internal.l.b(view16, "viewHolder.itemView");
                RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(view16.findViewById(ZeusTransformUtils.mapRes(R.id.sub_beauty_list, "id", "sub_beauty_list")), RecyclerView.class, str);
                kotlin.jvm.internal.l.b(recyclerView2, "viewHolder.itemView.sub_beauty_list");
                recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(aVar.getF3887a(), RecyclerView.Adapter.class, str));
                int a2 = a(i2);
                if (a2 >= 0 && (f3887a = aVar.getF3887a()) != null) {
                    f3887a.a(a2);
                }
                LiveSmallSubItemBeautyAdapter f3887a2 = aVar.getF3887a();
                if (f3887a2 != null) {
                    List<Sticker> subStickers = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)).getSubStickers();
                    if (subStickers == null) {
                        subStickers = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, str);
                    }
                    f3887a2.a(subStickers);
                }
                LiveSmallSubItemBeautyAdapter f3887a3 = aVar.getF3887a();
                if (f3887a3 != null) {
                    f3887a3.a((LiveSmallSubItemBeautyAdapter.d) ZeusTransformUtils.preCheckCast(new g(i2), LiveSmallSubItemBeautyAdapter.d.class, str));
                }
                View view17 = aVar.itemView;
                kotlin.jvm.internal.l.b(view17, "viewHolder.itemView");
                View findViewById13 = view17.findViewById(ZeusTransformUtils.mapRes(R.id.expanded_layout, "id", "expanded_layout"));
                kotlin.jvm.internal.l.b(findViewById13, "viewHolder.itemView.expanded_layout");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById13.findViewById(ZeusTransformUtils.mapRes(R.id.sub_beauty_title, "id", "sub_beauty_title")), TextView.class, str);
                kotlin.jvm.internal.l.b(textView3, "viewHolder.itemView.expa…d_layout.sub_beauty_title");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)).getName(), CharSequence.class, str));
                View view18 = aVar.itemView;
                kotlin.jvm.internal.l.b(view18, "viewHolder.itemView");
                View findViewById14 = view18.findViewById(ZeusTransformUtils.mapRes(R.id.expanded_layout, "id", "expanded_layout"));
                kotlin.jvm.internal.l.b(findViewById14, "viewHolder.itemView.expanded_layout");
                ((ImageView) ZeusTransformUtils.preCheckCast(findViewById14.findViewById(ZeusTransformUtils.mapRes(R.id.sub_beauty_item_back, "id", "sub_beauty_item_back")), ImageView.class, str)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(i2, aVar), View.OnClickListener.class, str));
                List subStickers2 = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, str)).getSubStickers();
                if (subStickers2 != null) {
                    Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(subStickers2.get(a2 > 0 ? a2 : 0), Sticker.class, str);
                    if (sticker != null && (cVar = this.d) != null) {
                        cVar.a(sticker);
                    }
                }
                function22.invoke(aVar, this.f3885b.get(i2));
                aVar.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(this, aVar, z, function12), View.OnClickListener.class, str));
            }
        }
        View view19 = aVar.itemView;
        kotlin.jvm.internal.l.b(view19, "viewHolder.itemView");
        View findViewById15 = view19.findViewById(ZeusTransformUtils.mapRes(R.id.expanded_layout, "id", "expanded_layout"));
        kotlin.jvm.internal.l.b(findViewById15, "viewHolder.itemView.expanded_layout");
        findViewById15.setVisibility(8);
        View view20 = aVar.itemView;
        kotlin.jvm.internal.l.b(view20, "viewHolder.itemView");
        View findViewById16 = view20.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
        kotlin.jvm.internal.l.b(findViewById16, "viewHolder.itemView.fold_layout");
        findViewById16.setVisibility(0);
        function22.invoke(aVar, this.f3885b.get(i2));
        aVar.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(this, aVar, z, function12), View.OnClickListener.class, str));
    }

    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$onBindBeautyItemViewHolder$2", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallSubItemBeautyAdapter$OnSelectItemChangeListener;", "onChange", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements LiveSmallSubItemBeautyAdapter.d {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3894b;

        g(int i) {
            this.f3894b = i;
        }

        @Override // com.bytedance.android.live.effect.beauty.smallitem.LiveSmallSubItemBeautyAdapter.d
        public void a(Sticker sticker) {
            kotlin.jvm.internal.l.d(sticker, "sticker");
            c cVar = LiveSmallItemBeautyAdapter.this.d;
            if (cVar != null) {
                cVar.a(sticker);
            }
            SparseArray sparseArray = LiveSmallItemBeautyAdapter.this.f;
            int i = this.f3894b;
            List subStickers = ((Sticker) ZeusTransformUtils.preCheckCast(LiveSmallItemBeautyAdapter.this.f3885b.get(this.f3894b), Sticker.class, "com.byted.broadcast.lite")).getSubStickers();
            sparseArray.put(i, subStickers != null ? Integer.valueOf(subStickers.indexOf(sticker)) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3896b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f3897c;

        h(int i, a aVar) {
            this.f3896b = i;
            this.f3897c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveSmallItemBeautyAdapter.this.e.put(this.f3896b, false);
            View view2 = this.f3897c.itemView;
            kotlin.jvm.internal.l.b(view2, "viewHolder.itemView");
            View findViewById = view2.findViewById(ZeusTransformUtils.mapRes(R.id.expanded_layout, "id", "expanded_layout"));
            kotlin.jvm.internal.l.b(findViewById, "viewHolder.itemView.expanded_layout");
            findViewById.setVisibility(8);
            View view3 = this.f3897c.itemView;
            kotlin.jvm.internal.l.b(view3, "viewHolder.itemView");
            View findViewById2 = view3.findViewById(ZeusTransformUtils.mapRes(R.id.fold_layout, "id", "fold_layout"));
            kotlin.jvm.internal.l.b(findViewById2, "viewHolder.itemView.fold_layout");
            findViewById2.setVisibility(0);
            c cVar = LiveSmallItemBeautyAdapter.this.d;
            if (cVar != null) {
                cVar.a((Sticker) ZeusTransformUtils.preCheckCast(LiveSmallItemBeautyAdapter.this.f3885b.get(this.f3896b), Sticker.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveSmallItemBeautyAdapter f3898a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f3899b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f3900c;
        final /* synthetic */ Function1 d;

        i(LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapter, a aVar, boolean z, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.f3898a = liveSmallItemBeautyAdapter;
            this.f3899b = aVar;
            this.f3900c = z;
            this.d = function12;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            List subStickers;
            List subStickers2;
            if (this.f3898a.k) {
                int adapterPosition = this.f3899b.getAdapterPosition();
                if (this.f3898a.d()) {
                    adapterPosition--;
                }
                if (adapterPosition < 0 || adapterPosition >= this.f3898a.f3885b.size()) {
                    return;
                }
                if (LiveEffectContext.f3807a.c().a().a((Sticker) ZeusTransformUtils.preCheckCast(this.f3898a.f3885b.get(adapterPosition), Sticker.class, "com.byted.broadcast.lite")) || this.f3900c) {
                    if ((this.f3900c || ((subStickers2 = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3898a.f3885b.get(adapterPosition), Sticker.class, "com.byted.broadcast.lite")).getSubStickers()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(subStickers2, Collection.class, "com.byted.broadcast.lite")).isEmpty()))) && ((Boolean) ZeusTransformUtils.preCheckCast(this.d.invoke(this.f3898a.f3885b.get(adapterPosition)), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        return;
                    }
                    this.f3898a.f3886c = adapterPosition;
                    if (this.f3900c) {
                        this.f3898a.e.put(adapterPosition, true);
                        if (((Sticker) ZeusTransformUtils.preCheckCast(this.f3898a.f3885b.get(adapterPosition), Sticker.class, "com.byted.broadcast.lite")).getSubStickers() == null) {
                            return;
                        }
                        if (this.f3898a.a(adapterPosition) >= 0 && (subStickers = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3898a.f3885b.get(adapterPosition), Sticker.class, "com.byted.broadcast.lite")).getSubStickers()) != null) {
                            subStickers.size();
                        }
                    } else {
                        c cVar = this.f3898a.d;
                        if (cVar != null) {
                            cVar.a((Sticker) ZeusTransformUtils.preCheckCast(this.f3898a.f3885b.get(adapterPosition), Sticker.class, "com.byted.broadcast.lite"));
                        }
                    }
                    this.f3898a.k = true;
                    c cVar2 = this.f3898a.d;
                    if (cVar2 != null) {
                        cVar2.a(true);
                    }
                    this.f3898a.notifyDataSetChanged();
                }
            }
        }
    }

    public final void a(List<Sticker> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "list");
        this.f3885b.clear();
        this.f3885b.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        notifyDataSetChanged();
    }

    public final void a(c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(cVar2, "listener");
        this.d = cVar2;
    }

    public final void a() {
        LiveEffectContext.f3807a.c().b().a((LiveSmallItemBeautyHelper.b) ZeusTransformUtils.preCheckCast(this.h, LiveSmallItemBeautyHelper.b.class, "com.byted.broadcast.lite"));
    }

    public final void b() {
        LiveEffectContext.f3807a.c().b().b((LiveSmallItemBeautyHelper.b) ZeusTransformUtils.preCheckCast(this.h, LiveSmallItemBeautyHelper.b.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(int i2) {
        Object obj;
        int i3 = -1;
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.f.get(i2, -1), Integer.class, "com.byted.broadcast.lite");
        List subStickers = ((Sticker) ZeusTransformUtils.preCheckCast(this.f3885b.get(i2), Sticker.class, "com.byted.broadcast.lite")).getSubStickers();
        Integer num2 = null;
        if (subStickers != null) {
            Iterator it = subStickers.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(it.next(), Sticker.class, "com.byted.broadcast.lite");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(LiveEffectContext.f3807a.b().b(StickerPanel.e), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (kotlin.jvm.internal.l.a(((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")).getEffectId(), sticker.getEffectId())) {
                        break;
                    }
                }
                if (obj != null) {
                    i3 = i4;
                    break;
                }
                i4++;
            }
            num2 = Integer.valueOf(i3);
        }
        if (num2 != null && num2.intValue() >= 0) {
            num = num2;
        }
        kotlin.jvm.internal.l.b(num, "subIndex");
        return num.intValue();
    }

    public final void a(boolean z) {
        this.k = z;
        notifyItemChanged(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveSmallItemBeautyAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$SwitchButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3889a = new a(null);

        /* compiled from: LiveSmallItemBeautyAdapter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyAdapter$SwitchButtonViewHolder$Companion;", "", "()V", "TYPE", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.effect.c.b.a$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            kotlin.jvm.internal.l.d(view, "view");
        }
    }
}

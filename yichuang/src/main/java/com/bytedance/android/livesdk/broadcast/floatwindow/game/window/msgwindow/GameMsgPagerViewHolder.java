package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.GameMsgRecyclerView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.GiftMessageUtils;
import com.bytedance.android.livesdk.widget.n;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: GameMsgPagerViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005R&\u0010\t\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\nj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgPagerViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ViewHolder;", "msgCtx", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;", "giftPanelEnable", "", "itemView", "Landroid/view/View;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;ZLandroid/view/View;)V", "dataList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lkotlin/collections/ArrayList;", "defaultSubtitleTv", "Lcom/bytedance/android/live/core/widget/LiveTextView;", "defaultTextContainer", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/DefaultTextContainerLayout;", "defaultTitleTv", "gameMsgRv", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgRecyclerView;", "listAdapter", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgRecyclerView$GameMsgAdapter;", "newestMsgTv", "Landroid/widget/TextView;", "bind", "", "context", "Landroid/content/Context;", "isUniMsg", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GameMsgPagerViewHolder extends LiveOuterRecyclerView.v {
    private final GameMsgRecyclerView q;
    private final DefaultTextContainerLayout r;
    private final LiveTextView s;
    private final LiveTextView t;
    private final TextView u;
    private final ArrayList<com.bytedance.android.livesdk.chatroom.textmessage.b<?>> v;
    private GameMsgRecyclerView.a w;
    private final LiveGameMsgContext x;
    private final boolean y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameMsgPagerViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"container", "", "state", "", "size", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function2<Integer, Integer, ab> {
        a() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public static /* synthetic */ void a(a aVar, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = ((Number) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.x.c().a(), Number.class, "com.byted.broadcast.lite")).intValue();
            }
            if ((i3 & 2) != 0) {
                i2 = GameMsgPagerViewHolder.this.v.size();
            }
            aVar.a(i, i2);
        }

        public final void a(int i, int i2) {
            if (i == 1) {
                ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.u, View.class, "com.byted.broadcast.lite"));
                if (i2 > 0) {
                    ViewGroup.LayoutParams layoutParams = GameMsgPagerViewHolder.this.q.getLayoutParams();
                    if (!ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                        layoutParams = null;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = !GameMsgPagerViewHolder.this.y ? ay.b(8) : ay.b(4);
                    }
                    ay.c((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.q, View.class, "com.byted.broadcast.lite"));
                    ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.r, View.class, "com.byted.broadcast.lite"));
                    return;
                }
                ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.q, View.class, "com.byted.broadcast.lite"));
                ay.c((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.r, View.class, "com.byted.broadcast.lite"));
                return;
            }
            if (i != 2) {
                if (i == 3 || i == 4) {
                    ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.q, View.class, "com.byted.broadcast.lite"));
                    ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.r, View.class, "com.byted.broadcast.lite"));
                    ay.c((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.u, View.class, "com.byted.broadcast.lite"));
                    GameMsgPagerViewHolder.this.u.setMaxLines(1);
                    return;
                }
                return;
            }
            ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.q, View.class, "com.byted.broadcast.lite"));
            if (i2 > 0) {
                ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.r, View.class, "com.byted.broadcast.lite"));
                ay.c((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.u, View.class, "com.byted.broadcast.lite"));
            } else {
                ay.c((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.r, View.class, "com.byted.broadcast.lite"));
                ay.a((View) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.u, View.class, "com.byted.broadcast.lite"));
            }
            GameMsgPagerViewHolder.this.u.setMaxLines(3);
        }
    }

    /* compiled from: GameMsgPagerViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\"\u0010\u0002\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004 \u0005*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> {
        final /* synthetic */ a b;

        b(a aVar) {
            this.b = aVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<? extends com.bytedance.android.livesdk.chatroom.textmessage.b<?>> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            GameMsgPagerViewHolder.this.v.clear();
            GameMsgPagerViewHolder.this.v.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            GameMsgPagerViewHolder.g(GameMsgPagerViewHolder.this).d();
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(s.j((List) ZeusTransformUtils.preCheckCast(GameMsgPagerViewHolder.this.v, List.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                y.a.a(bVar, GameMsgPagerViewHolder.this.u);
            }
            GameMsgRecyclerView gameMsgRecyclerView = GameMsgPagerViewHolder.this.q;
            gameMsgRecyclerView.post((Runnable) ZeusTransformUtils.preCheckCast(new a(gameMsgRecyclerView, this), Runnable.class, "com.byted.broadcast.lite"));
            a.a(this.b, 0, GameMsgPagerViewHolder.this.v.size(), 1, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GameMsgPagerViewHolder.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/GameMsgPagerViewHolder$bind$3$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.b$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements Runnable {
            final /* synthetic */ GameMsgRecyclerView a;
            final /* synthetic */ b b;

            a(GameMsgRecyclerView gameMsgRecyclerView, b bVar) {
                this.a = gameMsgRecyclerView;
                this.b = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.canScrollVertically(1)) {
                    this.a.c(GameMsgPagerViewHolder.g(GameMsgPagerViewHolder.this).b() - 1);
                } else {
                    this.a.a(GameMsgPagerViewHolder.g(GameMsgPagerViewHolder.this).b() - 1);
                }
            }
        }
    }

    /* compiled from: GameMsgPagerViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            j.b();
        }
    }

    /* compiled from: GameMsgPagerViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Integer> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            GameMsgRecyclerView gameMsgRecyclerView = GameMsgPagerViewHolder.this.q;
            l.b(num, "it");
            gameMsgRecyclerView.setMaxHeight(num.intValue());
            GameMsgPagerViewHolder.this.q.requestLayout();
        }
    }

    /* compiled from: GameMsgPagerViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Integer> {
        final /* synthetic */ a a;

        e(a aVar) {
            this.a = aVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            a aVar = this.a;
            l.b(num, "it");
            a.a(aVar, num.intValue(), 0, 2, null);
        }
    }

    public static final /* synthetic */ GameMsgRecyclerView.a g(GameMsgPagerViewHolder gameMsgPagerViewHolder) {
        GameMsgRecyclerView.a aVar = gameMsgPagerViewHolder.w;
        if (aVar == null) {
            l.c("listAdapter");
        }
        return aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameMsgPagerViewHolder(LiveGameMsgContext liveGameMsgContext, boolean z, View view) {
        super(view);
        l.d(liveGameMsgContext, "msgCtx");
        l.d(view, "itemView");
        this.x = liveGameMsgContext;
        this.y = z;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.rv_float_window_game_msg_list, "id", "rv_float_window_game_msg_list"));
        l.b(findViewById, "itemView.findViewById(R.…oat_window_game_msg_list)");
        this.q = (GameMsgRecyclerView) ZeusTransformUtils.preCheckCast(findViewById, GameMsgRecyclerView.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.default_text_container, "id", "default_text_container"));
        l.b(findViewById2, "itemView.findViewById(R.id.default_text_container)");
        this.r = (DefaultTextContainerLayout) ZeusTransformUtils.preCheckCast(findViewById2, DefaultTextContainerLayout.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.default_text_title, "id", "default_text_title"));
        l.b(findViewById3, "itemView.findViewById(R.id.default_text_title)");
        this.s = (LiveTextView) ZeusTransformUtils.preCheckCast(findViewById3, LiveTextView.class, "com.byted.broadcast.lite");
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.default_text_subtitle, "id", "default_text_subtitle"));
        l.b(findViewById4, "itemView.findViewById(R.id.default_text_subtitle)");
        this.t = (LiveTextView) ZeusTransformUtils.preCheckCast(findViewById4, LiveTextView.class, "com.byted.broadcast.lite");
        View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.newest_text, "id", "newest_text"));
        l.b(findViewById5, "itemView.findViewById(R.id.newest_text)");
        this.u = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        this.v = new ArrayList<>();
    }

    public final void a(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.w = new GameMsgRecyclerView.a(context2, (List) ZeusTransformUtils.preCheckCast(this.v, List.class, "com.byted.broadcast.lite"));
        this.q.setMaxHeight(((Number) ZeusTransformUtils.preCheckCast(this.x.d().a(), Number.class, "com.byted.broadcast.lite")).intValue());
        GameMsgRecyclerView gameMsgRecyclerView = this.q;
        n nVar = new n(context2);
        nVar.a(true);
        gameMsgRecyclerView.setLayoutManager((LiveOuterRecyclerView.g) ZeusTransformUtils.preCheckCast(nVar, LiveOuterRecyclerView.g.class, "com.byted.broadcast.lite"));
        this.q.setItemAnimator((LiveOuterRecyclerView.ItemAnimator) ZeusTransformUtils.preCheckCast((Object) null, LiveOuterRecyclerView.ItemAnimator.class, "com.byted.broadcast.lite"));
        GameMsgRecyclerView gameMsgRecyclerView2 = this.q;
        GameMsgRecyclerView.a aVar = this.w;
        if (aVar == null) {
            l.c("listAdapter");
        }
        gameMsgRecyclerView2.setAdapter((LiveOuterRecyclerView.a) ZeusTransformUtils.preCheckCast(aVar, LiveOuterRecyclerView.a.class, "com.byted.broadcast.lite"));
        LiveGameItemDecorationHelper.a.a((LiveOuterRecyclerView) ZeusTransformUtils.preCheckCast(this.q, LiveOuterRecyclerView.class, "com.byted.broadcast.lite"));
        this.r.setMsgCtx(this.x);
        if (z) {
            this.s.setText(ZeusTransformUtils.mapRes(R.string.ttlive_float_window_msg_empty_tip, "string", "ttlive_float_window_msg_empty_tip"));
            ay.a((View) ZeusTransformUtils.preCheckCast(this.t, View.class, "com.byted.broadcast.lite"));
        } else {
            this.s.setText(ZeusTransformUtils.mapRes(R.string.ttlive_float_window_empty_gift_tip, "string", "ttlive_float_window_empty_gift_tip"));
            ay.c((View) ZeusTransformUtils.preCheckCast(this.t, View.class, "com.byted.broadcast.lite"));
        }
        a aVar2 = new a();
        (z ? this.x.a() : this.x.b()).b().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(aVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
        this.x.d().b().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        this.x.c().b().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(aVar2), Consumer.class, "com.byted.broadcast.lite"));
    }
}

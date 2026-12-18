package com.bytedance.android.live.textmessage.messagefilter.widget;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: AbsTextWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u00109\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;\u0018\u00010:H&J\b\u0010=\u001a\u00020\u001aH&J\u001f\u0010>\u001a\u00020?2\u0010\u0010@\u001a\f\u0012\u0006\b\u0001\u0012\u00020B\u0018\u00010AH\u0016¢\u0006\u0002\u0010CJ\u000e\u0010D\u001a\u00020?2\u0006\u0010E\u001a\u00020FJ\u0010\u0010G\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0018H&J\u0014\u0010I\u001a\u00020?2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020<0;J\u000e\u0010K\u001a\u00020?2\u0006\u0010L\u001a\u00020\u0004J\u0010\u0010M\u001a\u00020?2\u0006\u0010L\u001a\u00020\u0004H&J\u0010\u0010N\u001a\u00020?2\u0006\u0010O\u001a\u00020'H\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001aX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010\u0016R \u0010/\u001a\b\u0012\u0004\u0012\u0002000 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010#\"\u0004\b2\u0010%R\u0018\u00103\u001a\u000204X¦\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006P"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/widget/AbsTextWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "MESSAGE_COUNT_BOUNDARY", "", "getMESSAGE_COUNT_BOUNDARY", "()I", "MESSAGE_CUT_OFF_SIZE", "getMESSAGE_CUT_OFF_SIZE", "MESSAGE_HINT_DURATION_MILLIS", "getMESSAGE_HINT_DURATION_MILLIS", "MESSAGE_MAX_SIZE", "getMESSAGE_MAX_SIZE", "MESSAGE_NEW_MAX_SIZE", "getMESSAGE_NEW_MAX_SIZE", "MSG_WHAT_DELAY_SMOOTH_SCROLL", "getMSG_WHAT_DELAY_SMOOTH_SCROLL", "MS_PER_INCH", "getMS_PER_INCH", "currentHintCount", "getCurrentHintCount", "setCurrentHintCount", "(I)V", "currentScrollType", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/ScrollType;", "isManualScrollUp", "", "isSmoothScroll", "()Z", "setSmoothScroll", "(Z)V", "layoutManager", "Lkotlin/Lazy;", "Lcom/bytedance/android/livesdk/chatroom/ui/SmoothLinearLayoutManager;", "getLayoutManager", "()Lkotlin/Lazy;", "setLayoutManager", "(Lkotlin/Lazy;)V", "listScrollState", "Lcom/bytedance/android/live/textmessage/messagefilter/widget/ListScrollState;", "getListScrollState", "()Lcom/bytedance/android/live/textmessage/messagefilter/widget/ListScrollState;", "setListScrollState", "(Lcom/bytedance/android/live/textmessage/messagefilter/widget/ListScrollState;)V", "mLastViewedPosition", "getMLastViewedPosition", "setMLastViewedPosition", "messageAdapter", "Lcom/bytedance/android/live/textmessage/adapter/MessageListAdapter;", "getMessageAdapter", "setMessageAdapter", "messageListView", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;", "getMessageListView", "()Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;", "setMessageListView", "(Lcom/bytedance/android/livesdk/chatroom/widget/LiveMessageRecyclerView;)V", "getMessageList", "", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "isShow", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onMessageRemoveByMsgId", "msgId", "", "onMessageViewScroll", "scrollType", "onNewMessageInsert", "newMessage", "onOldMessageRemove", "count", "updateNewMessageHint", "updateScrollState", "state", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsTextWidget extends LiveRecyclableWidget {
    private int j;
    private int l;
    private boolean m;
    private boolean n;
    private final int a = 200;
    private final int b = 70;
    private final int c = 1;
    private final int d = 100;
    private final int e = 100;
    private final int f = 100;
    private final int g = 300;
    private g<? extends com.bytedance.android.live.textmessage.a_.b> h = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
    private g<? extends SmoothLinearLayoutManager> i = h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    private ListScrollState k = ListScrollState.NORMAL;
    private ScrollType o = ScrollType.NO_SCROLL;

    public abstract void a(ScrollType scrollType);

    public abstract LiveMessageRecyclerView d();

    public abstract void d(int i);

    /* renamed from: b, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: c, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* compiled from: AbsTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/textmessage/adapter/MessageListAdapter;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<com.bytedance.android.live.textmessage.a_.b> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.textmessage.a_.b invoke() {
            return new com.bytedance.android.live.textmessage.a_.b();
        }
    }

    public final g<com.bytedance.android.live.textmessage.a_.b> e() {
        return this.h;
    }

    /* compiled from: AbsTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/SmoothLinearLayoutManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<SmoothLinearLayoutManager> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SmoothLinearLayoutManager invoke() {
            SmoothLinearLayoutManager smoothLinearLayoutManager = new SmoothLinearLayoutManager(AbsTextWidget.this.context, 1, false);
            smoothLinearLayoutManager.a(1.0f);
            Object b = AbsTextWidget.this.dataCenter.b("data_text_message_widget_slide", false);
            l.b(b, "dataCenter.get(WidgetCon…SAGE_WIDGET_SLIDE, false)");
            smoothLinearLayoutManager.a(((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return smoothLinearLayoutManager;
        }
    }

    public final g<SmoothLinearLayoutManager> f() {
        return this.i;
    }

    public final void a(int i) {
        this.j = i;
    }

    /* renamed from: g, reason: from getter */
    public final int getJ() {
        return this.j;
    }

    /* renamed from: h, reason: from getter */
    public final ListScrollState getK() {
        return this.k;
    }

    public final void b(int i) {
        this.l = i;
    }

    /* renamed from: i, reason: from getter */
    public final int getL() {
        return this.l;
    }

    public final void a(boolean z) {
        this.m = z;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getM() {
        return this.m;
    }

    /* compiled from: AbsTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/textmessage/messagefilter/widget/AbsTextWidget$onInit$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "onScrolled", "dx", "dy", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends RecyclerView.OnScrollListener {
        c() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            int findLastVisibleItemPosition;
            l.d(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            if (dy < -10) {
                AbsTextWidget.this.n = true;
                AbsTextWidget.this.o = ScrollType.UP;
            } else if (dy > 10) {
                AbsTextWidget.this.o = ScrollType.DOWN;
            }
            if (recyclerView.canScrollVertically(1)) {
                if (!AbsTextWidget.this.getM() && (findLastVisibleItemPosition = ((SmoothLinearLayoutManager) ZeusTransformUtils.preCheckCast(AbsTextWidget.this.f().a(), SmoothLinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition()) > AbsTextWidget.this.getL()) {
                    AbsTextWidget absTextWidget = AbsTextWidget.this;
                    absTextWidget.d(absTextWidget.getJ() - (findLastVisibleItemPosition - AbsTextWidget.this.getL()));
                    AbsTextWidget.this.b(findLastVisibleItemPosition);
                    return;
                }
                return;
            }
            AbsTextWidget.this.a(ListScrollState.NORMAL);
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            l.d(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 1) {
                AbsTextWidget.this.a(false);
            } else if (newState == 0) {
                if (AbsTextWidget.this.getM()) {
                    AbsTextWidget.this.a(ListScrollState.NORMAL);
                }
                AbsTextWidget absTextWidget = AbsTextWidget.this;
                absTextWidget.a(absTextWidget.o);
            }
        }
    }

    public void a(Object[] objArr) {
        d().addOnScrollListener((RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new c(), RecyclerView.OnScrollListener.class, "com.byted.broadcast.lite"));
        d().setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new d(), View.OnTouchListener.class, "com.byted.broadcast.lite"));
        d().setOnFlingListener((RecyclerView.OnFlingListener) ZeusTransformUtils.preCheckCast(new e(), RecyclerView.OnFlingListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AbsTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            l.d(motionEvent, "event");
            if (motionEvent.getAction() == 1) {
                if (!AbsTextWidget.this.d().canScrollVertically(1)) {
                    AbsTextWidget.this.a(ListScrollState.NORMAL);
                } else {
                    AbsTextWidget.this.a(ListScrollState.FOCUS);
                    int findLastVisibleItemPosition = ((SmoothLinearLayoutManager) ZeusTransformUtils.preCheckCast(AbsTextWidget.this.f().a(), SmoothLinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition();
                    if (findLastVisibleItemPosition > AbsTextWidget.this.getL()) {
                        AbsTextWidget absTextWidget = AbsTextWidget.this;
                        absTextWidget.d(absTextWidget.getJ() - (findLastVisibleItemPosition - AbsTextWidget.this.getL()));
                        AbsTextWidget.this.b(findLastVisibleItemPosition);
                    }
                }
                boolean unused = AbsTextWidget.this.n;
                AbsTextWidget.this.n = false;
            } else if (motionEvent.getAction() == 3) {
                AbsTextWidget.this.n = false;
            }
            return false;
        }
    }

    /* compiled from: AbsTextWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/textmessage/messagefilter/widget/AbsTextWidget$onInit$3", "Landroidx/recyclerview/widget/RecyclerView$OnFlingListener;", "onFling", "", "velocityX", "", "velocityY", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends RecyclerView.OnFlingListener {
        e() {
        }

        public boolean onFling(int velocityX, int velocityY) {
            if (velocityY != 0) {
                return false;
            }
            if (!AbsTextWidget.this.d().canScrollVertically(1)) {
                AbsTextWidget.this.a(ListScrollState.NORMAL);
                return false;
            }
            AbsTextWidget.this.a(ListScrollState.FOCUS);
            int findLastVisibleItemPosition = ((SmoothLinearLayoutManager) ZeusTransformUtils.preCheckCast(AbsTextWidget.this.f().a(), SmoothLinearLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition();
            if (findLastVisibleItemPosition <= AbsTextWidget.this.getL()) {
                return false;
            }
            AbsTextWidget absTextWidget = AbsTextWidget.this;
            absTextWidget.d(absTextWidget.getJ() - (findLastVisibleItemPosition - AbsTextWidget.this.getL()));
            AbsTextWidget.this.b(findLastVisibleItemPosition);
            return false;
        }
    }

    public final void a(ListScrollState listScrollState) {
        l.d(listScrollState, "state");
        if (this.k == listScrollState) {
            return;
        }
        this.k = listScrollState;
        if (ListScrollState.NORMAL == listScrollState) {
            d(0);
            ((SmoothLinearLayoutManager) ZeusTransformUtils.preCheckCast(this.i.a(), SmoothLinearLayoutManager.class, "com.byted.broadcast.lite")).a(1.0f);
            d().smoothScrollToPosition(((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1);
            this.l = ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1;
        }
    }

    public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        l.d(bVar, "newMessage");
        if (((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() >= this.a) {
            ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).b().subList(0, this.b).clear();
            c(this.b);
        }
        ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).b().add(bVar);
        ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).notifyItemInserted(((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1);
        d(this.j + 1);
        if (this.j >= 300) {
            this.k = ListScrollState.NORMAL;
            d(0);
            ((SmoothLinearLayoutManager) ZeusTransformUtils.preCheckCast(this.i.a(), SmoothLinearLayoutManager.class, "com.byted.broadcast.lite")).a(1.0f);
            d().smoothScrollToPosition(((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1);
            this.l = ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1;
        }
        if (ListScrollState.NORMAL == this.k || this.m) {
            this.m = true;
            d().smoothScrollToPosition(((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1);
            this.l = ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - 1;
        }
    }

    public final void c(int i) {
        if (i < ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount()) {
            ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).notifyItemRangeRemoved(0, i);
        }
    }

    public final void a(long j) {
        List<com.bytedance.android.livesdk.chatroom.textmessage.b> b2 = ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).b();
        l.b(b2, "messageAdapter.value.messages");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite")).size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).b().get(size), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
            if ((bVar != null ? bVar.t() : null) != null) {
                i t = bVar.t();
                l.b(t, "tempMsg.message");
                if (j == t.getMessageId()) {
                    ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).b().remove(size);
                    ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).notifyItemRemoved(size);
                    if (size != ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount()) {
                        ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).notifyItemRangeChanged(size, ((com.bytedance.android.live.textmessage.a_.b) ZeusTransformUtils.preCheckCast(this.h.a(), com.bytedance.android.live.textmessage.a_.b.class, "com.byted.broadcast.lite")).getItemCount() - size);
                    }
                }
            }
        }
    }
}

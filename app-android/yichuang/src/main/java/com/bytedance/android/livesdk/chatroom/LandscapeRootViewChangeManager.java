package com.bytedance.android.livesdk.chatroom;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.livesdk.chatroom.event.LandscapeRootViewChangeEvent;
import com.bytedance.android.livesdk.chatroom.event.LandscapeSpiltAreaShowEvent;
import com.bytedance.android.livesdk.chatroom.widget.IVideoViewSizeGetter;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LandscapeRootViewChangeManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0012\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002J\b\u0010)\u001a\u00020\u0015H\u0002J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0010H\u0002J\"\u0010,\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010\u00032\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002J(\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\nH\u0002J\u0006\u00103\u001a\u00020&J\u000e\u00104\u001a\u00020&2\u0006\u00105\u001a\u000206J\u000e\u00104\u001a\u00020&2\u0006\u00105\u001a\u000207J\u0010\u00108\u001a\u00020&2\u0006\u00109\u001a\u00020\u0015H\u0002J\u0010\u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020\u0015H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/LandscapeRootViewChangeManager;", "", "rootView", "Landroid/view/View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "(Landroid/view/View;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "ATTEMPT_CHANGE_VIEW", "", "GET_VIEW_RECT", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "fragmentContainerRect", "Landroid/graphics/Rect;", "handler", "com/bytedance/android/livesdk/chatroom/LandscapeRootViewChangeManager$handler$1", "Lcom/bytedance/android/livesdk/chatroom/LandscapeRootViewChangeManager$handler$1;", "isAnchor", "", "isChanging", "mSplitAreaShow", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootViewChanged", "rootViewRect", "videoViewRect", "viewGlobalListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "getViewGlobalListener", "()Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "adjustBackgroundMask", "", "leftMargin", "rightMargin", "attemptChangeRootViewMargin", "canChangeRootViewMargin", "rect", "changeViewHorizontalMargin", "view", "expandRootViewClickArea", "left", "top", "right", "bottom", "onActivityCreatedChange", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeSpiltAreaShowEvent;", "restoreRootView", "splitAreaDismiss", "restoreViewInSplitMode", "splitAreaShow", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeRootViewChangeManager {
    private boolean a;
    private final int b;
    private final int c;
    private Rect d;
    private Rect e;
    private boolean f;
    private final b g;
    private final Room h;
    private final boolean i;
    private final Context j;
    private boolean k;
    private Rect l;
    private final ViewTreeObserver.OnGlobalLayoutListener m;
    private View n;
    private final com.bytedance.ies.sdk.widgets.a o;
    private final RoomContext p;

    public LandscapeRootViewChangeManager(View view, com.bytedance.ies.sdk.widgets.a aVar, RoomContext roomContext) {
        l.d(view, "rootView");
        l.d(aVar, "dataCenter");
        l.d(roomContext, "dataContext");
        this.n = view;
        this.o = aVar;
        this.p = roomContext;
        this.b = -1;
        this.c = -2;
        this.d = new Rect();
        this.e = new Rect();
        this.g = new b(Looper.getMainLooper());
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.h = room;
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        this.i = booleanValue;
        this.j = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.n.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.k = com.bytedance.android.livesdk.utils.b.b.a(room) & com.bytedance.android.livesdk.utils.b.b.a(booleanValue, room != null ? room.isMediaRoom() : false);
        this.l = new Rect();
        this.m = (ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(new c(), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite");
    }

    public final void a(View view) {
        l.d(view, "<set-?>");
        this.n = view;
    }

    /* renamed from: c, reason: from getter */
    public final View getN() {
        return this.n;
    }

    /* compiled from: LandscapeRootViewChangeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/LandscapeRootViewChangeManager$handler$1", "Landroid/os/Handler;", "handleMessage", "", "msg", "Landroid/os/Message;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Rect rect;
            super.handleMessage(msg);
            if (msg == null) {
                return;
            }
            int i = msg.what;
            if (i != LandscapeRootViewChangeManager.this.b) {
                if (i == LandscapeRootViewChangeManager.this.c) {
                    if (LandscapeRootViewChangeManager.this.d.isEmpty() || LandscapeRootViewChangeManager.this.e.isEmpty() || LandscapeRootViewChangeManager.this.f) {
                        if (LandscapeRootViewChangeManager.this.d.isEmpty() || LandscapeRootViewChangeManager.this.e.isEmpty()) {
                            Message.obtain((Handler) ZeusTransformUtils.preCheckCast(this, Handler.class, "com.byted.broadcast.lite"), LandscapeRootViewChangeManager.this.b).sendToTarget();
                            return;
                        } else {
                            Message.obtain((Handler) ZeusTransformUtils.preCheckCast(this, Handler.class, "com.byted.broadcast.lite"), LandscapeRootViewChangeManager.this.c).sendToTarget();
                            return;
                        }
                    }
                    LandscapeRootViewChangeManager landscapeRootViewChangeManager = LandscapeRootViewChangeManager.this;
                    landscapeRootViewChangeManager.a = landscapeRootViewChangeManager.d();
                    if (LandscapeRootViewChangeManager.this.a || !n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LandscapeRootViewChangeManager.this.j, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                        return;
                    }
                    LandscapeRootViewChangeManager landscapeRootViewChangeManager2 = LandscapeRootViewChangeManager.this;
                    landscapeRootViewChangeManager2.a(landscapeRootViewChangeManager2.getN(), UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LandscapeRootViewChangeManager.this.j, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), -3);
                    LandscapeRootViewChangeManager landscapeRootViewChangeManager3 = LandscapeRootViewChangeManager.this;
                    landscapeRootViewChangeManager3.a(-UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(landscapeRootViewChangeManager3.j, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), -3);
                    return;
                }
                return;
            }
            LandscapeRootViewChangeManager landscapeRootViewChangeManager4 = LandscapeRootViewChangeManager.this;
            IVideoViewSizeGetter iVideoViewSizeGetter = (IVideoViewSizeGetter) ZeusTransformUtils.preCheckCast(landscapeRootViewChangeManager4.p.o().c(), IVideoViewSizeGetter.class, "com.byted.broadcast.lite");
            if (iVideoViewSizeGetter == null || (rect = iVideoViewSizeGetter.c()) == null) {
                rect = new Rect();
            }
            landscapeRootViewChangeManager4.d = rect;
            LandscapeRootViewChangeManager.this.getN().getGlobalVisibleRect(LandscapeRootViewChangeManager.this.e);
            if (LandscapeRootViewChangeManager.this.d.isEmpty() || LandscapeRootViewChangeManager.this.e.isEmpty()) {
                Message.obtain((Handler) ZeusTransformUtils.preCheckCast(this, Handler.class, "com.byted.broadcast.lite"), LandscapeRootViewChangeManager.this.b).sendToTarget();
            } else {
                Message.obtain((Handler) ZeusTransformUtils.preCheckCast(this, Handler.class, "com.byted.broadcast.lite"), LandscapeRootViewChangeManager.this.c).sendToTarget();
            }
        }
    }

    /* renamed from: a, reason: from getter */
    public final ViewTreeObserver.OnGlobalLayoutListener getM() {
        return this.m;
    }

    /* compiled from: LandscapeRootViewChangeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onGlobalLayout"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Rect rect;
            Rect rect2;
            if (com.bytedance.android.live.core.utils.l.a(LandscapeRootViewChangeManager.this.o).b()) {
                return;
            }
            LandscapeRootViewChangeManager landscapeRootViewChangeManager = LandscapeRootViewChangeManager.this;
            IVideoViewSizeGetter iVideoViewSizeGetter = (IVideoViewSizeGetter) ZeusTransformUtils.preCheckCast(landscapeRootViewChangeManager.p.o().c(), IVideoViewSizeGetter.class, "com.byted.broadcast.lite");
            if (iVideoViewSizeGetter == null || (rect = iVideoViewSizeGetter.a()) == null) {
                rect = new Rect();
            }
            landscapeRootViewChangeManager.l = rect;
            int height = ((LandscapeRootViewChangeManager.this.l.height() * 16) / 9) / 2;
            int i = ((LandscapeRootViewChangeManager.this.l.left + LandscapeRootViewChangeManager.this.l.right) / 2) - height;
            int i2 = ((LandscapeRootViewChangeManager.this.l.left + LandscapeRootViewChangeManager.this.l.right) / 2) + height;
            LandscapeRootViewChangeManager landscapeRootViewChangeManager2 = LandscapeRootViewChangeManager.this;
            IVideoViewSizeGetter iVideoViewSizeGetter2 = (IVideoViewSizeGetter) ZeusTransformUtils.preCheckCast(landscapeRootViewChangeManager2.p.o().c(), IVideoViewSizeGetter.class, "com.byted.broadcast.lite");
            if (iVideoViewSizeGetter2 == null || (rect2 = iVideoViewSizeGetter2.c()) == null) {
                rect2 = new Rect();
            }
            landscapeRootViewChangeManager2.d = rect2;
            LandscapeRootViewChangeManager.this.getN().getGlobalVisibleRect(LandscapeRootViewChangeManager.this.e);
            if (LandscapeRootViewChangeManager.this.d.isEmpty() || LandscapeRootViewChangeManager.this.e.isEmpty()) {
                return;
            }
            if (Math.abs(LandscapeRootViewChangeManager.this.e.left - i) > 1 || Math.abs(LandscapeRootViewChangeManager.this.e.right - i2) > 1) {
                Message.obtain((Handler) ZeusTransformUtils.preCheckCast(LandscapeRootViewChangeManager.this.g, Handler.class, "com.byted.broadcast.lite"), LandscapeRootViewChangeManager.this.c).sendToTarget();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        View findViewById = this.n.findViewById(ZeusTransformUtils.mapRes(R.id.top_mask, "id", "top_mask"));
        l.b(findViewById, "rootView.findViewById(R.id.top_mask)");
        View findViewById2 = this.n.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_bottom_mask, "id", "landscape_bottom_mask"));
        l.b(findViewById2, "rootView.findViewById(R.id.landscape_bottom_mask)");
        if (ZeusTransformUtils.instanceOf(this.n.getParent(), ViewGroup.class)) {
            ViewParent parent = this.n.getParent();
            if (parent == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).setClipChildren(false);
            ViewParent parent2 = this.n.getParent();
            if (parent2 == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite")).setClipToPadding(false);
            UIUtils.updateLayoutMargin(findViewById, i, -3, i2, -3);
            UIUtils.updateLayoutMargin(findViewById2, i, -3, i2, -3);
        }
    }

    private final boolean a(Rect rect) {
        Room room;
        if (this.k || (room = this.h) == null || room.isOfficial() || !com.bytedance.android.livesdk.utils.b.a.a(com.bytedance.android.live.core.utils.l.a(this.o).b()) || this.j == null) {
            return false;
        }
        return ((float) this.d.width()) / ((float) rect.height()) > 1.7777778f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        Rect rect;
        this.f = true;
        if (!com.bytedance.android.livesdk.utils.b.a.a(com.bytedance.android.live.core.utils.l.a(this.o).b()) || this.j == null) {
            this.f = false;
            return false;
        }
        IVideoViewSizeGetter iVideoViewSizeGetter = (IVideoViewSizeGetter) ZeusTransformUtils.preCheckCast(this.p.o().c(), IVideoViewSizeGetter.class, "com.byted.broadcast.lite");
        if (iVideoViewSizeGetter == null || (rect = iVideoViewSizeGetter.a()) == null) {
            rect = new Rect();
        }
        this.l = rect;
        if (a(rect)) {
            int height = (this.l.height() * 16) / 9;
            int i = (this.l.left + this.l.right) / 2;
            int i2 = height / 2;
            int i3 = ((this.l.left + this.l.right) / 2) + i2;
            int i4 = (i - i2) - this.d.left;
            int i5 = this.d.right - i3;
            int i6 = i4 + height;
            ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            marginLayoutParams.leftMargin = i4;
            marginLayoutParams.rightMargin = i5;
            marginLayoutParams.width = height;
            this.n.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            a(i4, 0, i5, 0);
            com.bytedance.android.livesdk.ak.a.a().a(new LandscapeRootViewChangeEvent(i4, i6, i4, i5));
            this.f = false;
            return true;
        }
        this.f = false;
        return false;
    }

    private final void a(int i, int i2, int i3, int i4) {
        if (ZeusTransformUtils.instanceOf(this.n.getParent(), ViewGroup.class)) {
            ViewParent parent = this.n.getParent();
            if (parent == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new a(i2, i4, i, i3), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeRootViewChangeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        a(int i, int i2, int i3, int i4) {
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rect rect = new Rect();
            LandscapeRootViewChangeManager.this.getN().setEnabled(true);
            LandscapeRootViewChangeManager.this.getN().getHitRect(rect);
            rect.top -= this.b;
            rect.bottom += this.c;
            rect.left -= this.d;
            rect.right += this.e;
            TouchDelegate touchDelegate = new TouchDelegate(rect, LandscapeRootViewChangeManager.this.getN());
            if (ZeusTransformUtils.instanceOf(LandscapeRootViewChangeManager.this.getN().getParent(), ViewGroup.class)) {
                ViewParent parent = LandscapeRootViewChangeManager.this.getN().getParent();
                if (parent == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).setTouchDelegate(touchDelegate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, int i, int i2) {
        UIUtils.updateLayoutMargin(view, i, -3, i2, -3);
    }

    private final void a(boolean z) {
        boolean z2 = this.i;
        Room room = this.h;
        if (com.bytedance.android.livesdk.utils.b.b.a(z2, room != null ? room.isMediaRoom() : false)) {
            int b2 = z ? bs.b(this.j) : -1;
            ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
            layoutParams.width = b2;
            if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).rightMargin = 0;
                if (n.a(this.j)) {
                    ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).leftMargin = UIUtils.getStatusBarHeight(this.j);
                }
            }
            this.n.setLayoutParams(layoutParams);
        }
    }

    private final void b(boolean z) {
        a(!z);
        if (!z) {
            this.a = d();
            return;
        }
        a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_record_container, "id", "spilt_record_container")), 0, 0);
        a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.digg_widget_container, "id", "digg_widget_container")), 0, 0);
        a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.obs_barrage_layout, "id", "obs_barrage_layout")), 0, 0);
        a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")), -an.a(12.0f), 0);
        a(0, 0, 0, 0);
        this.a = false;
    }

    public final void a(LandscapeSpiltAreaShowEvent landscapeSpiltAreaShowEvent) {
        l.d(landscapeSpiltAreaShowEvent, "event");
        this.k = landscapeSpiltAreaShowEvent.getShow();
        b(landscapeSpiltAreaShowEvent.getShow());
    }

    public final void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
        l.d(landscapeRootViewChangeEvent, "event");
        if (ZeusTransformUtils.instanceOf(this.n.getParent(), ViewGroup.class)) {
            ViewParent parent = this.n.getParent();
            if (parent == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).setClipChildren(false);
            ViewParent parent2 = this.n.getParent();
            if (parent2 == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite")).setClipToPadding(false);
            a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")), 0, -3);
            a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_bottom_right_indicator_container, "id", "landscape_bottom_right_indicator_container")), -3, an.a(14.0f));
            a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.digg_widget_container, "id", "digg_widget_container")), -landscapeRootViewChangeEvent.getMarginStart(), -landscapeRootViewChangeEvent.getMarginEnd());
            a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.obs_barrage_layout, "id", "obs_barrage_layout")), -landscapeRootViewChangeEvent.getMarginStart(), -landscapeRootViewChangeEvent.getMarginEnd());
            boolean z = this.i;
            Room room = this.h;
            if (com.bytedance.android.livesdk.utils.b.b.a(z, room != null ? room.isMediaRoom() : false)) {
                a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_record_container, "id", "spilt_record_container")), -landscapeRootViewChangeEvent.getMarginStart(), -landscapeRootViewChangeEvent.getMarginEnd());
            } else {
                a(this.n.findViewById(ZeusTransformUtils.mapRes(R.id.record_bottom_bar_view_container, "id", "record_bottom_bar_view_container")), -landscapeRootViewChangeEvent.getMarginStart(), -landscapeRootViewChangeEvent.getMarginEnd());
            }
            a(-landscapeRootViewChangeEvent.getMarginStart(), -landscapeRootViewChangeEvent.getMarginEnd());
        }
    }

    public final void b() {
        Message.obtain((Handler) ZeusTransformUtils.preCheckCast(this.g, Handler.class, "com.byted.broadcast.lite"), this.c).sendToTarget();
    }
}

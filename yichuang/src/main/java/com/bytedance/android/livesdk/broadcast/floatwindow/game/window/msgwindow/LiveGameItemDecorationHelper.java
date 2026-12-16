package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveGameItemDecorationHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper;", "", "()V", "bindDecoration", "", "rv", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "BottomShadowStrategy", "ScrollStateListener", "ShadowStrategy", "TopShadowStrategy", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGameItemDecorationHelper {
    public static final LiveGameItemDecorationHelper a = new LiveGameItemDecorationHelper();

    private LiveGameItemDecorationHelper() {
    }

    public final void a(LiveOuterRecyclerView liveOuterRecyclerView) {
        l.d(liveOuterRecyclerView, "rv");
        Paint paint = new Paint();
        float a2 = ay.a(12);
        c cVar = new c(a2, paint);
        a aVar = new a(a2, paint);
        Xfermode xfermode = (Xfermode) ZeusTransformUtils.preCheckCast(new PorterDuffXfermode(PorterDuff.Mode.DST_IN), Xfermode.class, "com.byted.broadcast.lite");
        liveOuterRecyclerView.a((LiveOuterRecyclerView.l) ZeusTransformUtils.preCheckCast(new d(cVar, aVar), LiveOuterRecyclerView.l.class, "com.byted.broadcast.lite"));
        liveOuterRecyclerView.a((LiveOuterRecyclerView.f) ZeusTransformUtils.preCheckCast(new e(paint, xfermode, cVar, aVar), LiveOuterRecyclerView.f.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGameItemDecorationHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$bindDecoration$1", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$OnScrollListener;", "onScrolled", "", "recyclerView", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "dx", "", "dy", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends LiveOuterRecyclerView.l {
        final /* synthetic */ c a;
        final /* synthetic */ a b;

        d(c cVar, a aVar) {
            this.a = cVar;
            this.b = aVar;
        }

        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
            l.d(liveOuterRecyclerView, "recyclerView");
            super.a(liveOuterRecyclerView, i, i2);
            if (!liveOuterRecyclerView.canScrollVertically(-1)) {
                this.a.e();
            }
            if (i2 > 0) {
                this.a.d();
            }
            if (!liveOuterRecyclerView.canScrollVertically(1)) {
                this.b.b();
            }
            if (i2 < 0) {
                this.b.a();
            }
        }
    }

    /* compiled from: LiveGameItemDecorationHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$bindDecoration$2", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ItemDecoration;", "layerId", "", "getLayerId", "()I", "setLayerId", "(I)V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "state", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$State;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onDrawOver", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends LiveOuterRecyclerView.f {
        final /* synthetic */ Paint a;
        final /* synthetic */ Xfermode b;
        final /* synthetic */ c c;
        final /* synthetic */ a d;
        private int e;

        e(Paint paint, Xfermode xfermode, c cVar, a aVar) {
            this.a = paint;
            this.b = xfermode;
            this.c = cVar;
            this.d = aVar;
        }

        public void a(Rect rect, View view, LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar) {
            l.d(rect, "outRect");
            l.d(view, "view");
            l.d(liveOuterRecyclerView, "parent");
            l.d(sVar, "state");
            super.a(rect, view, liveOuterRecyclerView, sVar);
            if (liveOuterRecyclerView.f(view) == (liveOuterRecyclerView.getAdapter() != null ? r5.b() : -1) - 1) {
                rect.bottom = ay.b(8);
            }
        }

        public void a(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar) {
            l.d(canvas, "canvas");
            l.d(liveOuterRecyclerView, "parent");
            l.d(sVar, "state");
            super.a(canvas, liveOuterRecyclerView, sVar);
            this.e = canvas.saveLayer(0.0f, 0.0f, liveOuterRecyclerView.getWidth(), liveOuterRecyclerView.getHeight(), this.a, 31);
        }

        public void b(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar) {
            l.d(canvas, "canvas");
            l.d(liveOuterRecyclerView, "parent");
            l.d(sVar, "state");
            super.b(canvas, liveOuterRecyclerView, sVar);
            this.a.setXfermode(this.b);
            this.a.setShader(this.c.a(liveOuterRecyclerView));
            this.c.a(canvas, liveOuterRecyclerView, sVar);
            this.a.setShader(this.d.a(liveOuterRecyclerView));
            this.d.a(canvas, liveOuterRecyclerView, sVar);
            this.a.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast((Object) null, Xfermode.class, "com.byted.broadcast.lite"));
            canvas.restoreToCount(this.e);
        }
    }

    /* compiled from: LiveGameItemDecorationHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$TopShadowStrategy;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$ShadowStrategy;", "shadowHeight", "", "paint", "Landroid/graphics/Paint;", "(FLandroid/graphics/Paint;)V", "getShader", "Landroid/graphics/Shader;", "parent", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "onDrawOver", "", "canvas", "Landroid/graphics/Canvas;", "state", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$State;", "onScrolledToTop", "onScrolledToUp", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class c extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, Paint paint) {
            super(f, paint);
            l.d(paint, "paint");
        }

        public void a(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar) {
            l.d(canvas, "canvas");
            l.d(liveOuterRecyclerView, "parent");
            l.d(sVar, "state");
            if (getA()) {
                canvas.drawRect(new RectF(0.0f, 0.0f, liveOuterRecyclerView.getWidth(), getB()), getC());
            }
        }

        public Shader a(LiveOuterRecyclerView liveOuterRecyclerView) {
            l.d(liveOuterRecyclerView, "parent");
            return (Shader) ZeusTransformUtils.preCheckCast(a(0.0f, 0.0f, 0.0f, getB(), false), Shader.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameItemDecorationHelper.b
        public void d() {
            a(true);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameItemDecorationHelper.b
        public void e() {
            a(false);
        }
    }

    /* compiled from: LiveGameItemDecorationHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$BottomShadowStrategy;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$ShadowStrategy;", "shadowHeight", "", "paint", "Landroid/graphics/Paint;", "(FLandroid/graphics/Paint;)V", "getShader", "Landroid/graphics/Shader;", "parent", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "onDrawOver", "", "canvas", "Landroid/graphics/Canvas;", "state", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$State;", "onScrolledToBottom", "onScrolledToDown", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, Paint paint) {
            super(f, paint);
            l.d(paint, "paint");
        }

        public void a(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar) {
            l.d(canvas, "canvas");
            l.d(liveOuterRecyclerView, "parent");
            l.d(sVar, "state");
            if (getA()) {
                canvas.drawRect(new RectF(0.0f, liveOuterRecyclerView.getHeight() - getB(), liveOuterRecyclerView.getWidth(), liveOuterRecyclerView.getHeight()), getC());
            }
        }

        public Shader a(LiveOuterRecyclerView liveOuterRecyclerView) {
            l.d(liveOuterRecyclerView, "parent");
            return (Shader) ZeusTransformUtils.preCheckCast(a(0.0f, liveOuterRecyclerView.getHeight() - getB(), 0.0f, liveOuterRecyclerView.getHeight(), true), Shader.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameItemDecorationHelper.b
        public void a() {
            a(true);
        }

        @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.LiveGameItemDecorationHelper.b
        public void b() {
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveGameItemDecorationHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\"\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\bJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH&J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\u001cH\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$ShadowStrategy;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameItemDecorationHelper$ScrollStateListener;", "shadowHeight", "", "paint", "Landroid/graphics/Paint;", "(FLandroid/graphics/Paint;)V", "isCanDrawShadow", "", "()Z", "setCanDrawShadow", "(Z)V", "getPaint", "()Landroid/graphics/Paint;", "getShadowHeight", "()F", "createLinearGradient", "Landroid/graphics/LinearGradient;", "x0", "y0", "x1", "y1", "revert", "getShader", "Landroid/graphics/Shader;", "parent", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView;", "onDrawOver", "", "canvas", "Landroid/graphics/Canvas;", "state", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$State;", "onScrolledToBottom", "onScrolledToDown", "onScrolledToTop", "onScrolledToUp", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class b {
        private boolean a;
        private final float b;
        private final Paint c;

        public void a() {
        }

        public void b() {
        }

        public void d() {
        }

        public void e() {
        }

        public b(float f, Paint paint) {
            l.d(paint, "paint");
            this.b = f;
            this.c = paint;
        }

        /* renamed from: f, reason: from getter */
        public final float getB() {
            return this.b;
        }

        /* renamed from: g, reason: from getter */
        public final Paint getC() {
            return this.c;
        }

        public final void a(boolean z) {
            this.a = z;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getA() {
            return this.a;
        }

        public final LinearGradient a(float f, float f2, float f3, float f4, boolean z) {
            return new LinearGradient(f, f2, f3, f4, z ? new int[]{-16777216, 0} : new int[]{0, -16777216}, (float[]) null, Shader.TileMode.CLAMP);
        }
    }
}

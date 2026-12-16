package com.bytedance.android.live.lynx.element.pullrefresh;

import android.view.View;
import android.widget.FrameLayout;
import com.a.a.a.a.f;
import com.a.a.a.a.h;
import com.a.a.a.a.i;
import com.a.a.a.b.b;
import com.a.a.a.b.c;
import com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DefaultRefreshHeaderView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0016J \u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J0\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J \u0010\"\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J \u0010#\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J \u0010$\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0016J\u0014\u0010(\u001a\u00020\u00142\n\u0010)\u001a\u00020*\"\u00020\u000fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/live/lynx/element/pullrefresh/DefaultRefreshHeaderView;", "Landroid/widget/FrameLayout;", "Lcom/scwang/smartrefresh/layout/api/RefreshHeader;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mLoadingView", "Lcom/bytedance/android/livesdk/chatroom/ui/DoubleColorBallAnimationView;", "getSpinnerStyle", "Lcom/scwang/smartrefresh/layout/constant/SpinnerStyle;", "getView", "Landroid/view/View;", "isSupportHorizontalDrag", "", "onFinish", "", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "success", "onHorizontalDrag", "", "percentX", "", "offsetX", "offsetMax", "onInitialized", "kernel", "Lcom/scwang/smartrefresh/layout/api/RefreshKernel;", "height", "maxDragHeight", "onMoving", "isDragging", "percent", "offset", "onReleased", "onStartAnimator", "onStateChanged", "oldState", "Lcom/scwang/smartrefresh/layout/constant/RefreshState;", "newState", "setPrimaryColors", "colors", "", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.element.pullrefresh.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DefaultRefreshHeaderView extends FrameLayout implements f {
    public static final a a = new a(null);
    private DoubleColorBallAnimationView b;

    public void a(float f, int i, int i2) {
    }

    public void a(h hVar, int i, int i2) {
        l.d((h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite"), "kernel");
    }

    public void a(i iVar, b bVar, b bVar2) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
        l.d(bVar, "oldState");
        l.d(bVar2, "newState");
    }

    public boolean a() {
        return false;
    }

    public void b(i iVar, int i, int i2) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
    }

    public void setPrimaryColors(int... colors) {
        l.d(colors, "colors");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DefaultRefreshHeaderView(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5)
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r0 = com.byted.broadcast.lite.R.layout.ttlive_layout_douyin_loading_view
            java.lang.String r2 = "layout"
            java.lang.String r3 = "ttlive_layout_douyin_loading_view"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            java.lang.Class<android.view.ViewGroup> r2 = android.view.ViewGroup.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r3 = 1
            android.view.View r5 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r5, r0, r2, r3, r1)
            java.lang.String r0 = "LayoutInflater.from(cont…loading_view, this, true)"
            kotlin.jvm.internal.l.b(r5, r0)
            int r0 = com.byted.broadcast.lite.R.id.double_loading_view
            java.lang.String r2 = "id"
            java.lang.String r3 = "double_loading_view"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.view.View r5 = r5.findViewById(r0)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView> r0 = com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView r5 = (com.bytedance.android.livesdk.chatroom.ui.DoubleColorBallAnimationView) r5
            r4.b = r5
            if (r5 == 0) goto L50
            r0 = 0
            r5.setVisibility(r0)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.element.pullrefresh.DefaultRefreshHeaderView.<init>(android.content.Context):void");
    }

    /* compiled from: DefaultRefreshHeaderView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/lynx/element/pullrefresh/DefaultRefreshHeaderView$Companion;", "", "()V", "DELAY_TIME", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.element.pullrefresh.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite");
    }

    public void a(i iVar, int i, int i2) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.b;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.b();
        }
    }

    public int a(i iVar, boolean z) {
        l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "refreshLayout");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.b;
        if (doubleColorBallAnimationView == null) {
            return 10;
        }
        doubleColorBallAnimationView.c();
        return 10;
    }

    public c getSpinnerStyle() {
        c cVar = c.a;
        l.b(cVar, "SpinnerStyle.Translate");
        return cVar;
    }

    public void a(boolean z, float f, int i, int i2, int i3) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        if (!z || (doubleColorBallAnimationView = this.b) == null) {
            return;
        }
        doubleColorBallAnimationView.setProgress(f);
    }
}

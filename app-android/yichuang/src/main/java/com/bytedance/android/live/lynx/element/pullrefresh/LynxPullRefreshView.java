package com.bytedance.android.live.lynx.element.pullrefresh;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.a.a.a.a.f;
import com.a.a.a.a.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxPullRefreshView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0017J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/lynx/element/pullrefresh/LynxPullRefreshView;", "Lcom/lynx/tasm/behavior/ui/UIGroup;", "Lcom/scwang/smartrefresh/layout/SmartRefreshLayout;", "context", "Lcom/lynx/tasm/behavior/LynxContext;", "(Lcom/lynx/tasm/behavior/LynxContext;)V", "mEnableLoadMore", "", "mEnableRefresh", "createView", "Landroid/content/Context;", "finishRefresh", "", "params", "Lcom/lynx/react/bridge/ReadableMap;", "generateLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "childParams", "insertChild", "child", "Lcom/lynx/tasm/behavior/ui/LynxBaseUI;", "index", "", "needCustomLayout", "removeChild", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LynxPullRefreshView extends UIGroup<com.a.a.a.a> {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;

    public boolean needCustomLayout() {
        return true;
    }

    public LynxPullRefreshView(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"));
        this.b = true;
        this.c = true;
    }

    public /* synthetic */ View createView(Context context) {
        return (View) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/lynx/element/pullrefresh/LynxPullRefreshView$Companion;", "", "()V", "BIND_START_HEADER_RELEASED", "", "BIND_START_LOAD_MORE", "BIND_START_REFRESH", "DRAG_RATE", "", "HEADER_HEIGHT", "HEADER_MAX_DRAG_RATE", "TAG", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @LynxUIMethod
    public void finishRefresh(ReadableMap params) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, "com.byted.broadcast.lite");
        l.d(readableMap, "params");
        com.bytedance.android.live.core.b.a.c("LynxPullRefreshView", "finishRefresh -> params = " + readableMap);
        ((com.a.a.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.a.a.a.a.class, "com.byted.broadcast.lite")).b();
    }

    public com.a.a.a.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        this.b = true;
        this.c = false;
        com.a.a.a.a aVar = new com.a.a.a.a(context2);
        aVar.c(this.b);
        aVar.b(this.c);
        aVar.a((f) ZeusTransformUtils.preCheckCast(new DefaultRefreshHeaderView(context2), f.class, "com.byted.broadcast.lite"));
        aVar.d(60.5f);
        aVar.e(true);
        aVar.f(1.25f);
        aVar.e(0.9f);
        aVar.a((com.a.a.a.g.d) ZeusTransformUtils.preCheckCast(new b(this, context2), com.a.a.a.g.d.class, "com.byted.broadcast.lite"));
        aVar.a((com.a.a.a.g.b) ZeusTransformUtils.preCheckCast(new c(this, context2), com.a.a.a.g.b.class, "com.byted.broadcast.lite"));
        aVar.a((com.a.a.a.g.c) ZeusTransformUtils.preCheckCast(new d(this, context2), com.a.a.a.g.c.class, "com.byted.broadcast.lite"));
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onRefresh", "com/bytedance/android/live/lynx/element/pullrefresh/LynxPullRefreshView$createView$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.a.a.a.g.d {
        final /* synthetic */ LynxPullRefreshView a;
        final /* synthetic */ Context b;

        b(LynxPullRefreshView lynxPullRefreshView, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = lynxPullRefreshView;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public final void a_(i iVar) {
            com.lynx.tasm.c j;
            l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "it");
            com.bytedance.android.live.core.b.a.c("LynxPullRefreshView", "OnRefreshListener -> start refresh");
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite");
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            j.a(new com.lynx.tasm.b.b(this.a.getSign(), "startrefresh"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore", "com/bytedance/android/live/lynx/element/pullrefresh/LynxPullRefreshView$createView$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.a.a.a.g.b {
        final /* synthetic */ LynxPullRefreshView a;
        final /* synthetic */ Context b;

        c(LynxPullRefreshView lynxPullRefreshView, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = lynxPullRefreshView;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public final void a(i iVar) {
            com.lynx.tasm.c j;
            l.d((i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite"), "it");
            com.bytedance.android.live.core.b.a.c("LynxPullRefreshView", "OnLoadMoreListener -> start load more");
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite");
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            j.a(new com.lynx.tasm.b.b(this.a.getSign(), "startloadmore"));
        }
    }

    /* compiled from: LynxPullRefreshView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000I\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J:\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\"\u0010\u0010\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\"\u0010\u0011\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¨\u0006\u0013¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/lynx/element/pullrefresh/LynxPullRefreshView$createView$1$3", "Lcom/scwang/smartrefresh/layout/listener/SimpleMultiPurposeListener;", "onHeaderFinish", "", "header", "Lcom/scwang/smartrefresh/layout/api/RefreshHeader;", "success", "", "onHeaderMoving", "isDragging", "percent", "", "offset", "", "headerHeight", "maxDragHeight", "onHeaderReleased", "onHeaderStartAnimator", "footerHeight", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends com.a.a.a.g.g {
        final /* synthetic */ LynxPullRefreshView a;
        final /* synthetic */ Context b;

        d(LynxPullRefreshView lynxPullRefreshView, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = lynxPullRefreshView;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public void a(f fVar, boolean z, float f, int i, int i2, int i3) {
            com.bytedance.android.live.core.b.a.b("LynxPullRefreshView", "MultiPurposeListener -> onHeaderMoving");
        }

        public void a(f fVar, int i, int i2) {
            com.lynx.tasm.c j;
            com.bytedance.android.live.core.b.a.b("LynxPullRefreshView", "MultiPurposeListener -> onHeaderReleased");
            j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getLynxContext(), "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite");
            if (jVar == null || (j = jVar.j()) == null) {
                return;
            }
            j.a(new com.lynx.tasm.b.b(this.a.getSign(), "headerreleased"));
        }

        public void b(f fVar, int i, int i2) {
            com.bytedance.android.live.core.b.a.b("LynxPullRefreshView", "MultiPurposeListener -> onHeaderStartAnimator");
        }

        public void a(f fVar, boolean z) {
            com.bytedance.android.live.core.b.a.b("LynxPullRefreshView", "MultiPurposeListener -> onHeaderFinish");
        }
    }

    public void insertChild(LynxBaseUI child, int index) {
        l.d(child, "child");
        com.bytedance.android.live.core.b.a.b("LynxPullRefreshView", "insertChild " + child + ' ' + index);
        onInsertChild(child, index);
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            ((com.a.a.a.a) ZeusTransformUtils.preCheckCast(this.mView, com.a.a.a.a.class, "com.byted.broadcast.lite")).a(((LynxUI) ZeusTransformUtils.preCheckCast(child, LynxUI.class, "com.byted.broadcast.lite")).getView());
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams childParams) {
        if (childParams != null) {
            childParams.width = -1;
            childParams.height = -2;
        }
        return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new RelativeLayout.LayoutParams(-1, -2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite");
    }

    public void removeChild(LynxBaseUI child) {
        l.d(child, "child");
        if (ZeusTransformUtils.instanceOf(child, LynxUI.class)) {
            this.mChildren.remove(child);
        }
    }
}

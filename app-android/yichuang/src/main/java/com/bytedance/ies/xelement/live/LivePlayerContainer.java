package com.bytedance.ies.xelement.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.KeepSurfaceTextureRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;

/* compiled from: LivePlayerContainer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/ies/xelement/live/LivePlayerContainer;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "getPlayerView$x_element_live_newelement", "()Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "setPlayerView$x_element_live_newelement", "(Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;)V", "textureRenderView", "Lcom/bytedance/android/livesdkapi/view/KeepSurfaceTextureRenderView;", "createPlayer", "", "roomId", "", "scaleType", "Companion", "x-element-live_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.live.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerContainer extends FrameLayout {
    public static final a a = new a(null);
    private static long d = 1;
    private static final g e = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private AbsLivePlayerView b;
    private KeepSurfaceTextureRenderView c;

    public static final long getFakeRoomId() {
        return d;
    }

    public static final void setFakeRoomId(long j) {
        d = j;
    }

    public /* synthetic */ LivePlayerContainer(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayerContainer(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            com.bytedance.ies.xelement.live.a$a r4 = com.bytedance.ies.xelement.live.LivePlayerContainer.a
            boolean r4 = com.bytedance.ies.xelement.live.LivePlayerContainer.a.a(r4)
            if (r4 == 0) goto L55
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.x_element_x_live_legacy
            java.lang.String r5 = "layout"
            java.lang.String r0 = "x_element_x_live_legacy"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r0 = 1
            android.view.View r3 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r0, r1)
            int r4 = com.byted.broadcast.lite.R.id.xlive_player
            java.lang.String r5 = "id"
            java.lang.String r0 = "xlive_player"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            android.view.View r3 = r3.findViewById(r4)
            java.lang.Class<com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView> r4 = com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView r3 = (com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView) r3
            r2.b = r3
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.live.LivePlayerContainer.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getPlayerView$x_element_live_newelement, reason: from getter */
    public final AbsLivePlayerView getB() {
        return this.b;
    }

    public final void setPlayerView$x_element_live_newelement(AbsLivePlayerView absLivePlayerView) {
        this.b = absLivePlayerView;
    }

    /* compiled from: LivePlayerContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/bytedance/ies/xelement/live/LivePlayerContainer$Companion;", "", "()V", "fakeRoomId", "", "fakeRoomId$annotations", "getFakeRoomId", "()J", "setFakeRoomId", "(J)V", "saas", "", "getSaas", "()Z", "saas$delegate", "Lkotlin/Lazy;", "x-element-live_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.live.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b() {
            g gVar = LivePlayerContainer.e;
            a aVar = LivePlayerContainer.a;
            return ((Boolean) ZeusTransformUtils.preCheckCast(gVar.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final long a() {
            return LivePlayerContainer.d;
        }

        public final void a(long j) {
            LivePlayerContainer.d = j;
        }
    }

    /* compiled from: LivePlayerContainer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.live.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<Boolean> {
        public static final b a = new b();

        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            Object f;
            try {
                o.a aVar = o.a;
                f = o.f(ZeusTransformUtils.forName("com.bytedance.android.live.utility.ServiceManager", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            if (o.b(f)) {
                f = null;
            }
            return f == null;
        }
    }

    public final void a(String str, int i) {
        long j;
        IRenderView renderView;
        View selfView;
        ILivePlayerClient client;
        l.d(str, "roomId");
        if (a.b()) {
            return;
        }
        AbsLivePlayerView absLivePlayerView = this.b;
        if (absLivePlayerView != null && absLivePlayerView != null && (client = absLivePlayerView.getClient()) != null) {
            client.stopAndRelease(null);
        }
        if (this.c == null) {
            this.c = new KeepSurfaceTextureRenderView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        Long d2 = n.d(str);
        if (d2 != null) {
            j = d2.longValue();
        } else {
            j = d;
            d = 1 + j;
        }
        long j2 = j;
        AbsLivePlayerView absLivePlayerView2 = this.b;
        ViewParent parent = absLivePlayerView2 != null ? absLivePlayerView2.getParent() : null;
        if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!l.a(viewGroup, (LivePlayerContainer) ZeusTransformUtils.preCheckCast(this, LivePlayerContainer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(this.b, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        ILivePlayerClientPool iLivePlayerClientPool = (ILivePlayerClientPool) ZeusTransformUtils.preCheckCast(e.a(ILivePlayerClientPool.class), ILivePlayerClientPool.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(context, "context");
        AbsLivePlayerView createPlayerView$default = ILivePlayerClientPool.DefaultImpls.createPlayerView$default(iLivePlayerClientPool, context, j2, null, null, 12, null);
        this.b = createPlayerView$default;
        if (createPlayerView$default != null) {
            addView((View) ZeusTransformUtils.preCheckCast(createPlayerView$default, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -1, -1);
        }
        AbsLivePlayerView absLivePlayerView3 = this.b;
        if (absLivePlayerView3 != null && (renderView = absLivePlayerView3.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
            selfView.setVisibility(8);
        }
        KeepSurfaceTextureRenderView keepSurfaceTextureRenderView = this.c;
        if (keepSurfaceTextureRenderView != null) {
            if (!(!l.a(keepSurfaceTextureRenderView.getParent(), this.b))) {
                keepSurfaceTextureRenderView = null;
            }
            if (keepSurfaceTextureRenderView != null) {
                ViewParent parent2 = keepSurfaceTextureRenderView.getParent();
                ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent2, ViewGroup.class) ? parent2 : null, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (viewGroup2 != null) {
                    viewGroup2.removeView(keepSurfaceTextureRenderView.getSelfView());
                }
                AbsLivePlayerView absLivePlayerView4 = this.b;
                if (absLivePlayerView4 != null) {
                    absLivePlayerView4.addView(keepSurfaceTextureRenderView.getSelfView());
                }
                AbsLivePlayerView absLivePlayerView5 = this.b;
                if (absLivePlayerView5 != null) {
                    absLivePlayerView5.setRenderView((IRenderView) ZeusTransformUtils.preCheckCast(keepSurfaceTextureRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        KeepSurfaceTextureRenderView keepSurfaceTextureRenderView2 = this.c;
        if (keepSurfaceTextureRenderView2 != null) {
            keepSurfaceTextureRenderView2.setScaleType(i);
        }
        KeepSurfaceTextureRenderView keepSurfaceTextureRenderView3 = this.c;
        if (keepSurfaceTextureRenderView3 != null) {
            keepSurfaceTextureRenderView3.setVisibility(0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        AbsLivePlayerView absLivePlayerView6 = this.b;
        if (absLivePlayerView6 != null) {
            absLivePlayerView6.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            absLivePlayerView6.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            View selfView2 = absLivePlayerView6.getRenderView().getSelfView();
            l.b(selfView2, "renderView.selfView");
            selfView2.setTranslationX(0.0f);
            View selfView3 = absLivePlayerView6.getRenderView().getSelfView();
            l.b(selfView3, "renderView.selfView");
            selfView3.setTranslationY(0.0f);
            absLivePlayerView6.setVisibility(0);
        }
    }
}

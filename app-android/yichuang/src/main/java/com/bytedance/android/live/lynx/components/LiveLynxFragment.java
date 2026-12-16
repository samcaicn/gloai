package com.bytedance.android.live.lynx.components;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.r;
import com.bytedance.android.live.browser.w;
import com.bytedance.android.live.browser.webview.b.a;
import com.bytedance.android.live.browser.x;
import com.bytedance.android.live.core.c.a;
import com.bytedance.android.live.core.c.g;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.lynx.api.ILiveLynxComponent;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.base.ILiveWebCommonApi;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LiveLynxFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Á\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\"\u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0080\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010$H\u0002J\b\u0010K\u001a\u00020\nH\u0016J\b\u0010L\u001a\u00020\nH\u0016J$\u0010M\u001a\u0004\u0018\u00010C2\u0006\u0010N\u001a\u00020C2\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\n0PJ\n\u0010Q\u001a\u0004\u0018\u00010CH\u0016J\b\u0010R\u001a\u00020IH\u0002J\u0010\u0010S\u001a\u00020I2\u0006\u0010T\u001a\u00020CH\u0002J\u0012\u0010U\u001a\u00020I2\b\u0010V\u001a\u0004\u0018\u00010WH\u0014J\b\u0010X\u001a\u00020\nH\u0016J\"\u0010Y\u001a\u00020I2\u0006\u0010Z\u001a\u00020:2\u0006\u0010[\u001a\u00020:2\b\u0010\\\u001a\u0004\u0018\u00010]H\u0016J\u0012\u0010^\u001a\u00020I2\b\u0010_\u001a\u0004\u0018\u00010WH\u0016J&\u0010`\u001a\u0004\u0018\u00010C2\u0006\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010_\u001a\u0004\u0018\u00010WH\u0016J\b\u0010e\u001a\u00020IH\u0016J\b\u0010f\u001a\u00020IH\u0016J\b\u0010g\u001a\u00020IH\u0016J\u001a\u0010h\u001a\u00020I2\u0006\u0010i\u001a\u00020C2\b\u0010_\u001a\u0004\u0018\u00010WH\u0016J\u0010\u0010j\u001a\u00020I2\u0006\u0010k\u001a\u00020\u0016H\u0002J#\u0010l\u001a\u00020I\"\u0004\b\u0000\u0010m2\u0006\u0010n\u001a\u0002082\u0006\u0010o\u001a\u0002HmH\u0016¢\u0006\u0002\u0010pJ\u0010\u0010q\u001a\u00020I2\u0006\u0010r\u001a\u00020\nH\u0002J\u0018\u0010s\u001a\u00020I2\u0006\u0010J\u001a\u00020C2\u0006\u0010t\u001a\u00020uH\u0002J\u0012\u0010v\u001a\u00020I2\b\u0010w\u001a\u0004\u0018\u00010xH\u0016J\u0010\u0010y\u001a\u00020I2\u0006\u0010t\u001a\u00020:H\u0016J(\u0010y\u001a\u00020I2\u0006\u0010z\u001a\u00020:2\u0006\u0010{\u001a\u00020:2\u0006\u0010|\u001a\u00020:2\u0006\u0010}\u001a\u00020:H\u0016J\b\u0010~\u001a\u00020IH\u0014J\u0012\u0010\u007f\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010dH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u00020,X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001c\u0010B\u001a\u0004\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006\u0081\u0001"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LiveLynxFragment;", "Lcom/bytedance/android/live/browser/webview/fragment/AbsHybridFragment;", "Lcom/bytedance/android/live/browser/jsbridge/IJsEventSender;", "Lcom/bytedance/android/live/browser/webview/fragment/AbsHybridFragment$IHybridContainer;", "()V", "encyptedUploadoMethod", "Lcom/bytedance/android/live/browser/jsbridge/upload/EncryptedUploadMethod;", "extraData", "Lorg/json/JSONObject;", "hasFallback", "", "getHasFallback", "()Z", "setHasFallback", "(Z)V", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "getLynxCallback", "()Lcom/bytedance/android/live/browser/LynxCallback;", "setLynxCallback", "(Lcom/bytedance/android/live/browser/LynxCallback;)V", "lynxComponent", "Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "<set-?>", "Lcom/bytedance/android/live/browser/ILynxService;", "lynxService", "getLynxService", "()Lcom/bytedance/android/live/browser/ILynxService;", "setLynxService", "(Lcom/bytedance/android/live/browser/ILynxService;)V", "lynxThreadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "mGlobalLayoutListener", "Lkotlin/Lazy;", "com/bytedance/android/live/lynx/components/LiveLynxFragment$mGlobalLayoutListener$1$1", "mLynxContainerView", "Landroid/widget/FrameLayout;", "getMLynxContainerView", "()Landroid/widget/FrameLayout;", "setMLynxContainerView", "(Landroid/widget/FrameLayout;)V", "mLynxHybridParamVo", "Lcom/bytedance/android/live/schema/vo/LynxHybridParamVo;", "mRootView", "Landroid/widget/RelativeLayout;", "getMRootView", "()Landroid/widget/RelativeLayout;", "setMRootView", "(Landroid/widget/RelativeLayout;)V", "pageStartTime", "", "getPageStartTime", "()J", "setPageStartTime", "(J)V", "path", "", "preLength", "", "getPreLength", "()I", "setPreLength", "(I)V", "profileShown", "getProfileShown", "setProfileShown", "progressView", "Landroid/view/View;", "getProgressView", "()Landroid/view/View;", "setProgressView", "(Landroid/view/View;)V", "addDebugBadge", "", "rootView", "canBack", "disableDragDown", "findViewRecursive", v.a, "predicate", "Lkotlin/Function1;", "getHybridView", "handleFallback", "handleNestedScrollWithVp", "lynxview", "initArgs", "bundle", "Landroid/os/Bundle;", "isBackIconShow", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onPause", "onResume", "onViewCreated", "view", "registerCustomJsBridgeMethods", "component", "sendJsEvent", "T", "event", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "sendVisibilityChangeEvent", "isVisible", "setLynxContainerFacade", "radius", "", "setOnPageLoadListener", "onPageLoadListener", "Lcom/bytedance/android/livesdkapi/base/ILiveWebCommonApi$OnPageLoadListener;", "setRadius", "topLeft", "topRight", "bottomRight", "bottomLeft", "shareAction", "showDebugBadge", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.components.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveLynxFragment extends com.bytedance.android.live.browser.webview.b.a implements com.bytedance.android.live.browser.jsbridge.e, a.b {
    public static final a A = new a(null);
    private ILiveLynxComponent B;
    private com.bytedance.android.live.i.c.b C;
    private JSONObject D;
    private String E;
    private com.bytedance.android.live.browser.jsbridge.i.a G;
    private View H;
    private FrameLayout I;
    private int J;
    private boolean K;
    private boolean L;
    private long M;
    private w N;
    private HashMap P;
    public r y;
    public RelativeLayout z;
    private x F = x.a;
    private final kotlin.g<e.AnonymousClass1> O = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));

    public void a(int i, int i2, int i3, int i4) {
    }

    public boolean a() {
        return false;
    }

    public void a_(int i) {
    }

    public void d() {
    }

    public boolean e() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        r();
    }

    public void r() {
        HashMap hashMap = this.P;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public void setOnPageLoadListener(ILiveWebCommonApi.OnPageLoadListener onPageLoadListener) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function1<View, Boolean> {
        public static final d a = new d();

        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(View view) {
            l.d(view, v.a);
            return ZeusTransformUtils.instanceOf(view, ViewPager.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/upload/EncryptedUploadMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements e.b {
        g() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.i.a a() {
            com.bytedance.android.live.browser.jsbridge.i.a aVar = new com.bytedance.android.live.browser.jsbridge.i.a((Fragment) ZeusTransformUtils.preCheckCast(LiveLynxFragment.this, Fragment.class, "com.byted.broadcast.lite"));
            LiveLynxFragment.this.G = aVar;
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/share/SharePanelForXTMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements e.b {
        public static final h a = new h();

        h() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.live.browser.jsbridge.g.a a() {
            return new com.bytedance.android.live.browser.jsbridge.g.a((com.bytedance.android.annie.a.a.d) null, 1, (kotlin.jvm.internal.g) null);
        }
    }

    @Inject
    public final void a(r rVar) {
        r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite");
        l.d(rVar2, "<set-?>");
        this.y = rVar2;
    }

    /* renamed from: b, reason: from getter */
    public final View getH() {
        return this.H;
    }

    public final void b(int i) {
        this.J = i;
    }

    /* renamed from: p, reason: from getter */
    public final int getJ() {
        return this.J;
    }

    public final void b(boolean z) {
        this.K = z;
    }

    public final void a(w wVar) {
        this.N = wVar;
    }

    /* renamed from: q, reason: from getter */
    public final w getN() {
        return this.N;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BrowserServiceImpl.Companion.a().b().a(this);
        this.M = SystemClock.uptimeMillis();
    }

    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/live/lynx/components/LiveLynxFragment$mGlobalLayoutListener$1$1", "invoke", "()Lcom/bytedance/android/live/lynx/components/LiveLynxFragment$mGlobalLayoutListener$1$1;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<AnonymousClass1> {
        e() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.live.lynx.components.d$e$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.live.lynx.components.d.e.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int height;
                    ViewTreeObserver viewTreeObserver;
                    Resources resources;
                    Configuration configuration;
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveLynxFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    Integer num = null;
                    if ((fragmentActivity == null || (resources = ZeusTransformUtils.getResources(fragmentActivity, "com.byted.broadcast.lite")) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? false : true) {
                        View view = LiveLynxFragment.this.getView();
                        if (view != null) {
                            height = view.getWidth();
                            num = Integer.valueOf(height);
                        }
                    } else {
                        View view2 = LiveLynxFragment.this.getView();
                        if (view2 != null) {
                            height = view2.getHeight();
                            num = Integer.valueOf(height);
                        }
                    }
                    int intValue = num != null ? num.intValue() : 0;
                    if (LiveLynxFragment.this.getJ() == 0) {
                        LiveLynxFragment.this.b(intValue);
                        return;
                    }
                    if (LiveLynxFragment.this.getJ() != intValue) {
                        LiveLynxFragment.this.b(true);
                        View h = LiveLynxFragment.this.getH();
                        if (h != null) {
                            h.setVisibility(8);
                        }
                        View view3 = LiveLynxFragment.this.getView();
                        if (view3 == null || (viewTreeObserver = view3.getViewTreeObserver()) == null) {
                            return;
                        }
                        viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this, ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
                    }
                }
            };
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_lynx_fragment, "layout", "ttlive_lynx_fragment"), container, false, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type android.widget.RelativeLayout");
        }
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(inflate, RelativeLayout.class, "com.byted.broadcast.lite");
        this.z = relativeLayout;
        if (relativeLayout == null) {
            l.c("mRootView");
        }
        this.I = (FrameLayout) ZeusTransformUtils.preCheckCast(relativeLayout.findViewById(ZeusTransformUtils.mapRes(R.id.lynx_container_view, "id", "lynx_container_view")), FrameLayout.class, "com.byted.broadcast.lite");
        RelativeLayout relativeLayout2 = this.z;
        if (relativeLayout2 == null) {
            l.c("mRootView");
        }
        ViewTreeObserver viewTreeObserver = relativeLayout2.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this.O.a(), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
        }
        if (!this.h.z()) {
            RelativeLayout relativeLayout3 = this.z;
            if (relativeLayout3 == null) {
                l.c("mRootView");
            }
            View inflate2 = ((ViewStub) ZeusTransformUtils.preCheckCast(relativeLayout3.findViewById(ZeusTransformUtils.mapRes(R.id.view_stub_loading, "id", "view_stub_loading")), ViewStub.class, "com.byted.broadcast.lite")).inflate();
            View findViewById = inflate2 != null ? inflate2.findViewById(ZeusTransformUtils.mapRes(R.id.double_loading_view, "id", "double_loading_view")) : null;
            this.H = findViewById;
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
        }
        r rVar = this.y;
        if (rVar == null) {
            l.c("lynxService");
        }
        com.bytedance.android.live.b.b bVar = (com.bytedance.android.live.b.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.b.b.class, "com.byted.broadcast.lite");
        String str = this.d;
        l.b(str, IHostAction.BUNDLE_URL);
        com.bytedance.android.live.i.c.b bVar2 = this.C;
        Integer valueOf = bVar2 != null ? Integer.valueOf(bVar2.d()) : null;
        x xVar = this.F;
        String str2 = this.f;
        l.b(str2, "oriScheme");
        ILiveLynxComponent a2 = rVar.a(bVar, str, valueOf, xVar, str2, (w) ZeusTransformUtils.preCheckCast(new f(), w.class, "com.byted.broadcast.lite"));
        if (a2 != null) {
            FrameLayout frameLayout = this.I;
            if (frameLayout != null) {
                View a3 = a2.a();
                a3.setScrollBarStyle(0);
                a3.setBackgroundColor(this.c);
                frameLayout.addView(a3, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            if (this.g != null) {
                this.g.a(a2.d());
            }
            a(a2);
            if (a2 != null) {
                this.B = a2;
                com.bytedance.android.live.i.c.b bVar3 = this.C;
                if (bVar3 != null && bVar3.c()) {
                    RelativeLayout relativeLayout4 = this.z;
                    if (relativeLayout4 == null) {
                        l.c("mRootView");
                    }
                    a((View) ZeusTransformUtils.preCheckCast(relativeLayout4, View.class, "com.byted.broadcast.lite"), 8.0f);
                }
                a(this.I);
                com.bytedance.android.live.browser.b.c.a(this.d, this.h);
                RelativeLayout relativeLayout5 = this.z;
                if (relativeLayout5 == null) {
                    l.c("mRootView");
                }
                return (View) ZeusTransformUtils.preCheckCast(relativeLayout5, View.class, "com.byted.broadcast.lite");
            }
        }
        LiveLynxFragment liveLynxFragment = (LiveLynxFragment) ZeusTransformUtils.preCheckCast(this, LiveLynxFragment.class, "com.byted.broadcast.lite");
        liveLynxFragment.s();
        RelativeLayout relativeLayout6 = liveLynxFragment.z;
        if (relativeLayout6 == null) {
            l.c("mRootView");
        }
        return (View) ZeusTransformUtils.preCheckCast(relativeLayout6, View.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/live/lynx/components/LiveLynxFragment$onCreateView$1", "Lcom/bytedance/android/live/browser/LynxCallback;", "onFallback", "", "onFirstScreen", "lynxView", "Landroid/view/View;", "onLoadFailed", "errMsg", "", "onLoadSuccess", "onPageStart", IHostAction.BUNDLE_URL, "onReceivedError", "info", "onRuntimeReady", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends w {
        f() {
        }

        public void a() {
            LiveLynxFragment.this.s();
            View h = LiveLynxFragment.this.getH();
            if (h != null) {
                h.setVisibility(8);
            }
        }

        public void a(View view) {
            l.d(view, "lynxView");
            w n = LiveLynxFragment.this.getN();
            if (n != null) {
                n.a(view);
            }
            com.bytedance.android.live.i.c.a aVar = LiveLynxFragment.this.h;
            if (aVar == null || !aVar.e()) {
                return;
            }
            LiveLynxFragment.this.a(view);
        }

        public void b(View view) {
            l.d(view, "lynxView");
            a.a aVar = a.a.d;
            g.b bVar = g.b.a;
            String str = LiveLynxFragment.this.d;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hybrid_type", g.a.b);
            com.bytedance.android.live.core.c.g.a(aVar, bVar, "Lynx页面加载成功", str, "LiveLynxFragment", jSONObject);
            w n = LiveLynxFragment.this.getN();
            if (n != null) {
                n.b(view);
            }
            View h = LiveLynxFragment.this.getH();
            if (h != null) {
                h.setVisibility(8);
            }
            LiveLynxFragment.this.k();
            LiveLynxFragment.this.m();
            com.bytedance.android.live.browser.b.b.c();
        }

        public void c(View view) {
            l.d(view, "lynxView");
            w n = LiveLynxFragment.this.getN();
            if (n != null) {
                n.c(view);
            }
            LiveLynxFragment.this.c(true);
        }

        public void b(View view, String str) {
            l.d(view, "lynxView");
            w n = LiveLynxFragment.this.getN();
            if (n != null) {
                n.b(view, str);
            }
            com.bytedance.android.live.browser.b.b.b();
        }

        public void c(View view, String str) {
            l.d(view, "lynxView");
            w n = LiveLynxFragment.this.getN();
            if (n != null) {
                n.c(view, str);
            }
            View h = LiveLynxFragment.this.getH();
            if (h != null) {
                h.setVisibility(8);
            }
            com.bytedance.android.live.browser.b.b.a(0, str, 1, (Object) null);
        }

        public void a(View view, String str) {
            l.d(view, "lynxView");
            w n = LiveLynxFragment.this.getN();
            if (n != null) {
                n.a(view, str);
            }
            View h = LiveLynxFragment.this.getH();
            if (h != null) {
                h.setVisibility(8);
            }
            String str2 = str != null ? str : "";
            String str3 = LiveLynxFragment.this.d;
            l.b(str3, IHostAction.BUNDLE_URL);
            com.bytedance.android.live.core.c.c.a("lynx", (String) null, str3, "LiveLynxFragment#onLoadFailed()", 1, str2, (JSONObject) null, 66, (Object) null);
            String str4 = LiveLynxFragment.this.d;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hybrid_type", g.a.b);
            com.bytedance.android.live.core.c.g.a(a.a.d, g.b.o, "Lynx页面加载失败：" + str, str4, "LiveLynxFragment", jSONObject);
        }
    }

    public void onResume() {
        super.onResume();
        c(true);
    }

    public void onPause() {
        super.onPause();
        c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        ILiveLynxComponent iLiveLynxComponent = this.B;
        if (iLiveLynxComponent != null) {
            iLiveLynxComponent.a("H5_visibilityChange", jSONObject);
        }
    }

    public void onDestroy() {
        View view;
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        ILiveLynxComponent iLiveLynxComponent = this.B;
        if (iLiveLynxComponent != null) {
            iLiveLynxComponent.e();
        }
        if (!this.K && !this.L) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("type", "lynx");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str = this.E;
            if (str == null) {
                str = "";
            }
            map.put("path", str);
            com.bytedance.android.live.core.c.f.a("ttlive_profile_dismiss_while_loading", 0, SystemClock.uptimeMillis() - this.M, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
        if (!this.O.b() || (view = getView()) == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this.O.a(), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        com.bytedance.android.live.browser.jsbridge.i.a aVar = this.G;
        if (aVar != null) {
            if (aVar == null) {
                l.a();
            }
            aVar.a(requestCode, resultCode, data);
        }
    }

    private final void a(ILiveLynxComponent iLiveLynxComponent) {
        ILiveLynxComponent iLiveLynxComponent2 = (ILiveLynxComponent) ZeusTransformUtils.wrapperContextForParams(iLiveLynxComponent, ILiveLynxComponent.class, "com.byted.broadcast.lite");
        iLiveLynxComponent2.a("upload", (e.b) ZeusTransformUtils.preCheckCast(new g(), e.b.class, "com.byted.broadcast.lite"));
        iLiveLynxComponent2.a("fullParamsSharePanel", (e.b) ZeusTransformUtils.preCheckCast(h.a, e.b.class, "com.byted.broadcast.lite"));
    }

    private final void a(View view, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float b2 = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), f2);
        gradientDrawable.setCornerRadii(new float[]{b2, b2, b2, b2, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setGradientType(0);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            l.a();
        }
        l.b(context, "context!!");
        gradientDrawable.setColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        view.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, "com.byted.broadcast.lite"));
    }

    public void a(Bundle bundle) {
        String string;
        com.bytedance.android.live.i.b.a.c(bundle);
        super.a(bundle);
        this.C = bundle != null ? (com.bytedance.android.live.i.c.b) ZeusTransformUtils.preCheckCast(bundle.getParcelable("hybrid_lynx_vo"), com.bytedance.android.live.i.c.b.class, "com.byted.broadcast.lite") : null;
        StringBuilder sb = new StringBuilder();
        sb.append("LiveLynxFragment->initArgs: ");
        com.bytedance.android.live.i.c.b bVar = this.C;
        sb.append(bVar != null ? bVar.toString() : null);
        com.bytedance.android.live.core.b.a.c("tag_hybrid_parse", sb.toString());
        Uri parse = Uri.parse(this.d);
        l.b(parse, "Uri.parse(url)");
        this.E = parse.getPath();
        this.D = (bundle == null || (string = bundle.getString("arg_extra_data")) == null) ? null : new JSONObject(string);
        com.bytedance.android.live.i.c.b bVar2 = this.C;
        Integer valueOf = bVar2 != null ? Integer.valueOf(bVar2.b()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            this.F = x.a;
            return;
        }
        if (valueOf != null && valueOf.intValue() == 1) {
            this.F = x.b;
            return;
        }
        if (valueOf != null && valueOf.intValue() == 2) {
            this.F = x.c;
        } else if (valueOf != null && valueOf.intValue() == 3) {
            this.F = x.d;
        }
    }

    public View f() {
        ILiveLynxComponent iLiveLynxComponent = this.B;
        if (iLiveLynxComponent != null) {
            return iLiveLynxComponent.a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view) {
        View a2 = a(view, (Function1<? super View, Boolean>) ZeusTransformUtils.preCheckCast(d.a, Function1.class, "com.byted.broadcast.lite"));
        if (ZeusTransformUtils.instanceOf(a2, ViewPager.class)) {
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            ViewPager viewPager = (ViewPager) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(a2, ViewPager.class) ? null : a2, ViewPager.class, "com.byted.broadcast.lite");
            if (viewPager != null) {
                viewPager.addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new c(this, list, a2), ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/live/lynx/components/LiveLynxFragment$handleNestedScrollWithVp$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "p1", "", "p2", "onPageSelected", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ LiveLynxFragment a;
        final /* synthetic */ List b;
        final /* synthetic */ View c;

        public void onPageScrollStateChanged(int p0) {
        }

        public void onPageScrolled(int p0, float p1, int p2) {
        }

        /* compiled from: LiveLynxFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.components.d$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function1<View, Boolean> {
            public static final a a = new a();

            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                return Boolean.valueOf(a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite")));
            }

            public final boolean a(View view) {
                l.d(view, v.a);
                return ZeusTransformUtils.instanceOf(view, RecyclerView.class);
            }
        }

        c(LiveLynxFragment liveLynxFragment, List list, View view) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = liveLynxFragment;
            this.b = list2;
            this.c = view;
        }

        public void onPageSelected(int p0) {
            if (this.b.size() != ((ViewPager) ZeusTransformUtils.preCheckCast(this.c, ViewPager.class, "com.byted.broadcast.lite")).getChildCount()) {
                this.b.clear();
                int childCount = ((ViewPager) ZeusTransformUtils.preCheckCast(this.c, ViewPager.class, "com.byted.broadcast.lite")).getChildCount();
                for (int i = 0; i < childCount; i++) {
                    List list = this.b;
                    LiveLynxFragment liveLynxFragment = this.a;
                    View childAt = ((ViewPager) ZeusTransformUtils.preCheckCast(this.c, ViewPager.class, "com.byted.broadcast.lite")).getChildAt(i);
                    l.b(childAt, "vp.getChildAt(i)");
                    View a2 = liveLynxFragment.a(childAt, (Function1<? super View, Boolean>) ZeusTransformUtils.preCheckCast(a.a, Function1.class, "com.byted.broadcast.lite"));
                    if (!ZeusTransformUtils.instanceOf(a2, RecyclerView.class)) {
                        a2 = null;
                    }
                    list.add((RecyclerView) ZeusTransformUtils.preCheckCast(a2, RecyclerView.class, "com.byted.broadcast.lite"));
                }
            }
            int i2 = 0;
            for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, "com.byted.broadcast.lite")) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    s.b();
                }
                RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(obj, RecyclerView.class, "com.byted.broadcast.lite");
                if (recyclerView != null) {
                    recyclerView.setNestedScrollingEnabled(i2 == p0);
                }
                i2 = i3;
            }
        }
    }

    public final View a(View view, Function1<? super View, Boolean> function1) {
        Function1<? super View, Boolean> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(view, v.a);
        l.d(function12, "predicate");
        if (((Boolean) ZeusTransformUtils.preCheckCast(function12.invoke(view), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return view;
        }
        if (!ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            return null;
        }
        int childCount = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(i);
            l.b(childAt, "v.getChildAt(i)");
            View a2 = a(childAt, function12);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        String string;
        this.L = true;
        String str = this.d;
        l.b(str, IHostAction.BUNDLE_URL);
        com.bytedance.android.live.core.c.c.a("lynx", (String) null, str, "LiveLynxFragment#handleFallback()", 1, "Lynx fallback with no fallback_url!!", (JSONObject) null, 66, (Object) null);
        a.a aVar = a.a.d;
        g.b bVar = g.b.o;
        String str2 = this.d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("hybrid_type", g.a.b);
        com.bytedance.android.live.core.c.g.a(aVar, bVar, "Lynx页面加载失败:handleFallback", str2, "LiveLynxFragment", jSONObject);
        if (this.N != null) {
            a.e eVar = this.b;
            if (eVar != null) {
                eVar.a();
            } else {
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity != null) {
                    fragmentActivity.finish();
                }
            }
            w wVar = this.N;
            if (wVar != null) {
                wVar.a();
                return;
            }
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("bundle_fallback_url")) != null) {
            l.b(string, "it");
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                string = null;
            }
            if (string != null) {
                l.b(string, "it");
                a.e eVar2 = this.b;
                if (eVar2 != null) {
                    eVar2.a();
                } else {
                    FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    if (fragmentActivity2 != null) {
                        fragmentActivity2.finish();
                    }
                }
                ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), string);
                return;
            }
        }
        if (k.a()) {
            au.a("Lynx fallback with no fallback_url!!");
        }
    }

    private final void a(FrameLayout frameLayout) {
        if (k.a()) {
            if (frameLayout != null) {
                TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("Lynx", CharSequence.class, "com.byted.broadcast.lite"));
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(Color.parseColor("#FFFFFF"));
                textView.setBackgroundColor(Color.parseColor("#88008800"));
                textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
                View view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 8388661;
                frameLayout.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            a((ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout, ViewGroup.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/lynx/components/LiveLynxFragment$addDebugBadge$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ILiveLynxComponent iLiveLynxComponent = LiveLynxFragment.this.B;
            if (iLiveLynxComponent != null) {
                iLiveLynxComponent.f();
            }
        }
    }

    private final void a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            com.bytedance.android.live.browser.b.a aVar = com.bytedance.android.live.browser.b.a.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            String str = this.d;
            l.b(str, IHostAction.BUNDLE_URL);
            aVar.a(context, viewGroup, str, true, this.h.C());
        }
    }

    /* compiled from: LiveLynxFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LiveLynxFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/lynx/components/LiveLynxFragment;", "args", "Landroid/os/Bundle;", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LiveLynxFragment a(Bundle bundle, w wVar) {
            LiveLynxFragment liveLynxFragment = new LiveLynxFragment();
            liveLynxFragment.setArguments(bundle);
            liveLynxFragment.a(wVar);
            return liveLynxFragment;
        }
    }

    public <T> void a(String str, T t) {
        l.d(str, "event");
        ILiveLynxComponent iLiveLynxComponent = this.B;
        if (iLiveLynxComponent != null) {
            iLiveLynxComponent.a(str, t);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }
}

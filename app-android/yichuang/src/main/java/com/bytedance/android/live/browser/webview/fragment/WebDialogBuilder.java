package com.bytedance.android.live.browser.webview.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.n;
import com.bytedance.android.live.schema.convert.core.HybridParsing;
import com.bytedance.android.live.schema.helper.HybridParamHelper;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: WebDialogBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b9\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0087\u0001B#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010M\u001a\u00020\u0016H\u0016J\u0012\u0010M\u001a\u00020\u00162\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u0010\u0010P\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010Q\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010R\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010S\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010T\u001a\u00020\u00012\u0006\u0010U\u001a\u00020\nH\u0016J\u0010\u0010V\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0012\u0010W\u001a\u00020\u00002\b\u0010X\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010Y\u001a\u00020\u00012\u0006\u0010Z\u001a\u00020\nH\u0016J\u0010\u0010[\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\nH\u0016J\u0010\u0010\\\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u0010\u0010]\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010^\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0003H\u0016J\u0010\u0010_\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010`\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\rH\u0016J\u0010\u0010a\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\rH\u0016J\u0010\u0010b\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\nH\u0016J\u0010\u0010c\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\rH\u0016J\u0010\u0010d\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\rH\u0016J\u000e\u0010e\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(J\u0012\u0010f\u001a\u00020\u00012\b\u0010g\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010h\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\nH\u0016J\u0010\u0010i\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\nH\u0016J\u0010\u0010j\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\nH\u0016J\u0012\u0010k\u001a\u00020\u00012\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0010\u0010l\u001a\u00020\u00012\u0006\u0010m\u001a\u00020\rH\u0016J\u0010\u0010n\u001a\u00020\u00002\u0006\u00101\u001a\u00020\rH\u0016J\u0010\u0010o\u001a\u00020\u00012\u0006\u00102\u001a\u000203H\u0016J\u0012\u0010p\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010q\u001a\u00020\u00012\u0006\u00105\u001a\u00020\nH\u0016J\u0010\u0010r\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u0003H\u0016J\u0012\u0010s\u001a\u00020\u00012\b\u0010t\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010u\u001a\u00020\u00012\u0006\u00108\u001a\u00020\nH\u0016J\u0010\u0010v\u001a\u00020\u00012\u0006\u00109\u001a\u00020\rH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\nH\u0016J\u0010\u0010x\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\rH\u0016J(\u0010x\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\r2\u0006\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020\rH\u0016J\u0010\u0010y\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\rH\u0016J\u0010\u0010z\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\nH\u0016J\u0010\u0010{\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\nH\u0016J\u0010\u0010|\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\nH\u0016J\u0010\u0010}\u001a\u00020\u00012\u0006\u0010~\u001a\u00020\rH\u0016J\u0010\u0010\u007f\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\rH\u0016J\u0013\u0010\u0080\u0001\u001a\u00020\u00012\b\u0010G\u001a\u0004\u0018\u00010\u0003H\u0016J\u0013\u0010\u0081\u0001\u001a\u00020\u00012\b\u0010H\u001a\u0004\u0018\u00010\u0003H\u0016J\u0011\u0010\u0082\u0001\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0011\u0010\u0083\u0001\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\nH\u0016J\u0011\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\rH\u0016J\u0011\u0010\u0085\u0001\u001a\u00020\u00012\u0006\u0010K\u001a\u00020\rH\u0016J\u0011\u0010\u0086\u0001\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\nH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0088\u0001"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/WebDialogBuilder;", "Lcom/bytedance/android/live/browser/webview/fragment/IWebDialogBuilder;", "url", "", "fallbackSchema", "data", "Lorg/json/JSONObject;", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "(Ljava/lang/String;)V", "abandonCoordinate", "", "autoShowNavBar", "backgroundRes", "", "Ljava/lang/Integer;", "canceledOnTouchOutside", "closeIconPositionRight", "closeType", "customWebViewMonitor", "Lcom/bytedance/android/live/browser/ICustomWebViewMonitor;", "<set-?>", "Ljavax/inject/Provider;", "Lcom/bytedance/android/live/browser/webview/fragment/BaseWebDialogFragment;", "dialogProvider", "getDialogProvider", "()Ljavax/inject/Provider;", "setDialogProvider", "(Ljavax/inject/Provider;)V", "enablePullUp", "enableShare", "enableToFull", "extraData", "fromLabel", "gravity", "height", "heightPercent", "hidePoster", "horizontalHeight", "horizontalWidth", "hybridType", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo$HybridType;", "indicatorColor", "isEnableLynxBg", "landScapeCustomGravity", "landScapeCustomHeight", "landScapeCustomWidth", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "lynxThreadStrategy", "margin", "maskAlpha", "", "monitorPageService", "needAnimation", "oriScheme", "popUpType", "pullDownClose", "pullDownHeight", "pullDownIndicatorNotShow", "radius", "radiusBottomLeft", "radiusBottomRight", "radiusTopLeft", "radiusTopRight", "rateHeight", "showBack", "showClose", "showDim", "showDimForce", "upCloseIconPosition", "upOffsetHeight", "upStatusBarBgColor", "upStatusBarColor", "useBottomClose", "width", "widthPercent", "windowFloating", "build", "params", "Landroid/os/Parcelable;", "setAbandonCoordinate", "setAutoShowNavBar", "setBackground", "setCanceledOnTouchOutside", "setCloseIconPosition", "right", "setCloseType", "setCustomMonitor", "customMonitor", "setEnableLynxBackground", "enable", "setEnablePullUp", "setEnableShare", "setFallbackSchema", "setFromLabel", "setGravity", "setHeight", "setHeightPercent", "setHidePoster", "setHorizontalHeight", "setHorizontalWidth", "setHybridType", "setIndicatorColor", "color", "setLandScapeCustomGravity", "setLandScapeCustomHeight", "setLandScapeCustomWidth", "setLynxCallback", "setLynxThreadStrategy", "threadStrategy", "setMargin", "setMaskAlpha", "setMonitorPageService", "setNeedAnimation", "setOriginalScheme", "setPopUpType", "type", "setPullDownClose", "setPullDownHeight", "setPullDownIndicatorNotShow", "setRadius", "setRateHeight", "setShowBack", "setShowClose", "setShowDim", "setUpCloseIconPosition", "position", "setUpOffsetHeight", "setUpStatusBarBgColor", "setUpStatusBarColor", "setUrl", "setUseBottomClose", "setWidth", "setWidthPercent", "setWindowFloating", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.b.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebDialogBuilder implements IWebDialogBuilder {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3213b = new a(null);
    private int A;
    private int B;
    private boolean C;
    private int D;
    private boolean E;
    private boolean F;
    private String G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private int L;
    private String M;
    private String N;
    private int O;
    private BaseHybridParamVo.b P;
    private boolean Q;
    private String R;
    private JSONObject S;
    private String T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private float Y;
    private int Z;

    /* renamed from: a, reason: collision with root package name */
    public javax.inject.a<BaseWebDialogFragment> f3214a;
    private boolean aa;
    private String ab;
    private boolean ac;
    private String ad;

    /* renamed from: c, reason: collision with root package name */
    private int f3215c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private Integer n;
    private String o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private String v;
    private boolean w;
    private n x;
    private LynxCallback y;
    private int z;

    public WebDialogBuilder(String str) {
        l.d(str, "url");
        this.ad = str;
        this.o = "";
        this.t = true;
        this.w = true;
        this.B = -1;
        this.C = true;
        this.L = -1;
        this.P = BaseHybridParamVo.b.H5;
        this.R = "";
        this.T = "";
        this.V = true;
        this.W = true;
        this.ab = "";
        BrowserServiceImpl.INSTANCE.a().a(this);
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder a(int i, int i2, int i3, int i4) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(b(i, i2, i3, i4), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder a(n nVar) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(b((n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite")), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder a(String str) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(e(str), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder a(boolean z) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(p(z), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder b(boolean z) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(q(z), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder c(int i) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(l(i), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder d(int i) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(n(i), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder d(boolean z) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(r(z), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder e(int i) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(o(i), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder e(boolean z) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(s(z), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder f(int i) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(p(i), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder f(boolean z) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(t(z), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder g(int i) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(q(i), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder h(int i) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(r(i), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder j(int i) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(m(i), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public /* synthetic */ IWebDialogBuilder k(boolean z) {
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(o(z), IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebDialogBuilder(String str, String str2, JSONObject jSONObject) {
        this(str);
        l.d(str, "url");
        this.R = str2 == null ? "" : str2;
        this.S = jSONObject;
    }

    /* compiled from: WebDialogBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/browser/webview/fragment/WebDialogBuilder$Companion;", "", "()V", "ARG_ORIGINAL_SCHEME", "", "ARG_URL", "CLOSE_TYPE_NORMAL", "", "CLOSE_TYPE_TO_BANNER", "POP_VO", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.b.p$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Inject
    public final void a(javax.inject.a<BaseWebDialogFragment> aVar) {
        javax.inject.a<BaseWebDialogFragment> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "<set-?>");
        this.f3214a = aVar2;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder a(int i) {
        this.z = i;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder b(int i) {
        this.A = i;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    public WebDialogBuilder l(int i) {
        this.f3215c = i;
        return this;
    }

    public WebDialogBuilder m(int i) {
        ((WebDialogBuilder) ZeusTransformUtils.preCheckCast(this, WebDialogBuilder.class, "com.byted.broadcast.lite")).B = i;
        return (WebDialogBuilder) ZeusTransformUtils.preCheckCast(this, WebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    public WebDialogBuilder o(boolean z) {
        ((WebDialogBuilder) ZeusTransformUtils.preCheckCast(this, WebDialogBuilder.class, "com.byted.broadcast.lite")).C = z;
        return (WebDialogBuilder) ZeusTransformUtils.preCheckCast(this, WebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder k(int i) {
        ((WebDialogBuilder) ZeusTransformUtils.preCheckCast(this, WebDialogBuilder.class, "com.byted.broadcast.lite")).D = i;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    public WebDialogBuilder n(int i) {
        this.d = i;
        return this;
    }

    public WebDialogBuilder o(int i) {
        this.g = i;
        return this;
    }

    public WebDialogBuilder p(int i) {
        this.h = i;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        return this;
    }

    public WebDialogBuilder b(int i, int i2, int i3, int i4) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder n(boolean z) {
        this.aa = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder d(String str) {
        l.d(str, "oriScheme");
        this.ab = str;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    public WebDialogBuilder q(int i) {
        this.m = i;
        return this;
    }

    public WebDialogBuilder e(String str) {
        l.d(str, "fromLabel");
        this.o = str;
        return this;
    }

    public WebDialogBuilder p(boolean z) {
        this.p = z;
        return this;
    }

    public WebDialogBuilder b(n nVar) {
        this.x = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder a(LynxCallback lynxCallback) {
        this.y = lynxCallback;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    public WebDialogBuilder q(boolean z) {
        this.q = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder c(boolean z) {
        this.r = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    public WebDialogBuilder r(boolean z) {
        this.s = z;
        return this;
    }

    public WebDialogBuilder s(boolean z) {
        this.t = z;
        this.u = true;
        return this;
    }

    public WebDialogBuilder r(int i) {
        this.n = Integer.valueOf(i);
        return this;
    }

    public WebDialogBuilder t(boolean z) {
        this.w = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder g(boolean z) {
        this.E = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder h(boolean z) {
        this.H = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder i(boolean z) {
        this.I = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder j(boolean z) {
        this.F = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder b(String str) {
        this.G = str;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder c(String str) {
        this.T = str;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder i(int i) {
        this.U = i;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder l(boolean z) {
        this.W = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public IWebDialogBuilder m(boolean z) {
        this.X = z;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public BaseWebDialogFragment a() {
        javax.inject.a<BaseWebDialogFragment> aVar = this.f3214a;
        if (aVar == null) {
            l.c("dialogProvider");
        }
        Object obj = aVar.get();
        BaseWebDialogFragment baseWebDialogFragment = (BaseWebDialogFragment) ZeusTransformUtils.preCheckCast(obj, BaseWebDialogFragment.class, "com.byted.broadcast.lite");
        Bundle bundle = new Bundle();
        BaseHybridParamVo a2 = HybridParamHelper.a(this.ad, this.ab, (Bundle) null, (HybridParsing) null);
        if (a2 != null) {
            a2.a(false);
        }
        if (a2 != null) {
            a2.a(this.P);
        }
        if (a2 != null) {
            a2.a(this.v);
        }
        if (a2 != null) {
            a2.b(this.o);
        }
        if (a2 != null) {
            a2.b(this.I);
        }
        if (a2 != null) {
            a2.a(this.D);
        }
        if (a2 != null) {
            a2.c(this.C);
        }
        if (a2 != null) {
            a2.c(this.G);
        }
        if (a2 != null) {
            a2.d(this.Q);
        }
        if (a2 != null) {
            a2.e(this.E);
        }
        if (a2 != null) {
            a2.f(this.H);
        }
        if (a2 != null) {
            a2.a(this.n);
        }
        if (a2 != null) {
            Integer num = this.n;
            a2.b(num != null ? num.intValue() : -1);
        }
        if (a2 != null) {
            a2.h(this.ad);
        }
        if (a2 != null) {
            a2.i(this.ab);
        }
        LynxHybridParamVo lynxHybridParamVo = new LynxHybridParamVo(this.R, this.U, this.aa, 0, this.X, null, 40, null);
        int i = this.f3215c;
        int i2 = this.d;
        int i3 = this.e;
        int i4 = this.f;
        int i5 = this.g;
        int i6 = this.h;
        int i7 = this.i;
        int i8 = this.j;
        int i9 = this.k;
        int i10 = this.l;
        int i11 = this.m;
        boolean z = this.p;
        boolean z2 = this.q;
        boolean z3 = this.r;
        boolean z4 = this.s;
        boolean z5 = this.t;
        boolean z6 = this.u;
        boolean z7 = this.w;
        int i12 = this.z;
        int i13 = this.A;
        int i14 = this.B;
        boolean z8 = this.J;
        int i15 = this.L;
        String str = this.M;
        String str2 = this.N;
        JSONObject jSONObject = this.S;
        PopupHybridParamVo popupHybridParamVo = new PopupHybridParamVo(i, i2, i3, i4, 0, 0, i5, i6, 0, i7, i8, i9, i10, i11, z, z2, z3, z4, z5, z6, z7, i12, i13, i14, z8, i15, 0, str, str2, jSONObject != null ? jSONObject.toString() : null, this.T, this.V, this.W, this.X, this.Y, this.Z, this.ac, this.O, lynxHybridParamVo, a2, this.K, null, 67109168, 512, null);
        bundle.putString("arg_url", this.ad);
        bundle.putString("arg_original_scheme", this.ab);
        bundle.putBoolean("abandon_coordinate", this.X);
        bundle.putParcelable("hybrid_pop_vo", (Parcelable) ZeusTransformUtils.preCheckCast(popupHybridParamVo, Parcelable.class, "com.byted.broadcast.lite"));
        baseWebDialogFragment.setArguments(bundle);
        baseWebDialogFragment.a(this.x);
        LynxCallback lynxCallback = this.y;
        if (lynxCallback != null) {
            baseWebDialogFragment.a(lynxCallback);
        }
        l.b(obj, "dialogProvider.get().app…lback(it)\n        }\n    }");
        return (BaseWebDialogFragment) ZeusTransformUtils.preCheckCast(obj, BaseWebDialogFragment.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public BaseWebDialogFragment a(Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite");
        javax.inject.a<BaseWebDialogFragment> aVar = this.f3214a;
        if (aVar == null) {
            l.c("dialogProvider");
        }
        Object obj = aVar.get();
        BaseWebDialogFragment baseWebDialogFragment = (BaseWebDialogFragment) ZeusTransformUtils.preCheckCast(obj, BaseWebDialogFragment.class, "com.byted.broadcast.lite");
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_pop_vo", parcelable2);
        bundle.putString("arg_url", this.ad);
        bundle.putString("arg_original_scheme", this.ab);
        bundle.putBoolean("abandon_coordinate", this.X);
        baseWebDialogFragment.setArguments(bundle);
        l.b(obj, "dialogProvider.get().app…ordinate)\n        }\n    }");
        return (BaseWebDialogFragment) ZeusTransformUtils.preCheckCast(obj, BaseWebDialogFragment.class, "com.byted.broadcast.lite");
    }

    public final IWebDialogBuilder a(BaseHybridParamVo.b bVar) {
        l.d(bVar, "hybridType");
        this.P = bVar;
        return (IWebDialogBuilder) ZeusTransformUtils.preCheckCast(this, IWebDialogBuilder.class, "com.byted.broadcast.lite");
    }
}

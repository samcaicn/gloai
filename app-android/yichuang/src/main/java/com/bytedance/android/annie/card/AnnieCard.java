package com.bytedance.android.annie.card;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.card.web.WebComponent;
import com.bytedance.android.annie.card.web.base.IRoundRectHandler;
import com.bytedance.android.annie.card.web.base.WebViewUtil;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.AnnieSchemeHelper;
import com.bytedance.android.annie.param.r;
import com.bytedance.android.annie.scheme.helper.HybridParamHelper;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.scheme.vo.LynxHybridParamVo;
import com.bytedance.android.annie.scheme.vo.PageType;
import com.bytedance.android.annie.scheme.vo.WebHybridParamVo;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.service.debug.AnnieDebugDelegate;
import com.bytedance.android.annie.service.sendlog.ISendLogService;
import com.bytedance.android.latch.Latch;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.bytedance.ies.web.jsbridge2.x;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.t;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: AnnieCard.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 _2\u00020\u0001:\u0001_B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\nH\u0016J\u0010\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u000200H\u0002J\u0010\u00101\u001a\u00020%2\u0006\u0010/\u001a\u000200H\u0002J\n\u00102\u001a\u0004\u0018\u000103H\u0002J\b\u00104\u001a\u00020,H\u0016J\b\u00105\u001a\u00020,H\u0002J\b\u00106\u001a\u00020,H\u0002J\u0018\u00107\u001a\u00020,2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\fH\u0002J*\u0010;\u001a\u00020,2\b\u0010<\u001a\u0004\u0018\u00010\f2\u0016\u0010=\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001aH\u0016J\u0010\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020,2\u0006\u0010B\u001a\u00020CH\u0014J\b\u0010D\u001a\u00020,H\u0016J\b\u0010E\u001a\u00020,H\u0016J\u000e\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u00020%J\u000e\u0010H\u001a\u00020,2\u0006\u0010I\u001a\u00020%J\b\u0010J\u001a\u00020,H\u0016J\u0010\u0010K\u001a\u00020,2\u0006\u0010/\u001a\u000200H\u0002J\u0016\u0010L\u001a\u00020,2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010)\u001a\u00020*J\u0010\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020\u000fH\u0016J\u0012\u0010O\u001a\u00020,2\b\u0010P\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010Q\u001a\u00020,2\u0006\u0010P\u001a\u00020RH\u0016J\u0012\u0010S\u001a\u00020,2\b\u0010P\u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010T\u001a\u00020,2\u0006\u0010U\u001a\u00020*H\u0016J(\u0010T\u001a\u00020,2\u0006\u0010V\u001a\u00020*2\u0006\u0010W\u001a\u00020*2\u0006\u0010X\u001a\u00020*2\u0006\u0010Y\u001a\u00020*H\u0016J\u001e\u0010Z\u001a\u00020,2\u0014\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0016J\u0018\u0010\\u001a\u00020,2\u0006\u0010]\u001a\u0002092\u0006\u0010^\u001a\u000209H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010&\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0'0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/bytedance/android/annie/card/AnnieCard;", "Lcom/bytedance/android/annie/api/card/HybridCard;", "context", "Landroid/content/Context;", "mHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/CardParamVo;", "creationExtra", "Lcom/bytedance/android/annie/param/AnnieContext;", "(Landroid/content/Context;Lcom/bytedance/android/annie/scheme/vo/CardParamVo;Lcom/bytedance/android/annie/param/AnnieContext;)V", "enableTouchEventSpeedCheck", "", "initialDataKey", "", "jsbListenerList", "", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "mAnnieContext", "<set-?>", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "mBaseHybridParamVo", "getMBaseHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "mCommonLifecycle", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "mErrorMessage", "mInitialData", "", "", "mLatchProcess", "Lcom/bytedance/android/latch/Latch$Process;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mOnTouchListener", "Landroid/view/View$OnTouchListener;", "mPageLoadStartTime", "", "mWebLifecycleCallback", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "releaseLogs", "", "strokeValue", "velocityThreshold", "", "addDebugBadge", "", "canGoBack", "createAndAddView", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "getBaseLifecycle", "getJSBridgeManger", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "goBack", "initInitialDataKey", "initView", "innerProcessFallback", "errorCode", "", "errorMessage", "load", "url", "renderData", "loadSchema", "schema", "Landroid/net/Uri;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onPause", "onResume", "registerLynxLifecycleCallback", "lynxCallback", "registerWebLifecycleCallback", "webCallback", "release", "sendContainerShowLog", "setEnableTouchEventSpeedCheck", "setJSBridgeListener", "listener", "setOnClickListener", "l", "setOnScrollChangeListener", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IOnScrollChangeListener;", "setOnTouchListener", "setRadius", "radius", "topLeft", "topRight", "bottomRight", "bottomLeft", "updateData", "data", "updateScreenMetrics", "width", "height", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieCard extends HybridCard {

    /* renamed from: a, reason: collision with root package name */
    public static final b f1339a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private final ICommonLifecycle f1340b;

    /* renamed from: c, reason: collision with root package name */
    private final Latch.d f1341c;
    private Map<String, Map<String, String>> d;
    private long e;
    private String f;
    private IBaseLifecycleCallback g;
    private List<IHybridComponent.c> h;
    private Map<String, ? extends Object> i;
    private String j;
    private boolean k;
    private final AnnieContext l;
    private BaseHybridParamVo m;
    private boolean n;
    private float o;
    private View.OnClickListener p;
    private View.OnTouchListener q;
    private CardParamVo r;
    private final AnnieContext s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieCard.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "invoke", "com/bytedance/android/annie/card/AnnieCard$createAndAddView$3$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends m implements Function1<JSONObject, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IJSBridgeManager f1342a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(IJSBridgeManager iJSBridgeManager) {
            super(1);
            this.f1342a = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(JSONObject jSONObject) {
            l.d(jSONObject, "it");
            this.f1342a.a("latchUpdateState", (String) jSONObject);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AnnieCard(android.content.Context r9, com.bytedance.android.annie.scheme.vo.CardParamVo r10, com.bytedance.android.annie.param.AnnieContext r11) {
        /*
            r8 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            r3 = r9
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r9 = "context"
            kotlin.jvm.internal.l.d(r3, r9)
            java.lang.String r9 = "creationExtra"
            kotlin.jvm.internal.l.d(r11, r9)
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r8.r = r10
            r8.s = r11
            com.bytedance.android.annie.a.e.b r9 = r11.getF1453a()
            r8.f1340b = r9
            com.bytedance.android.latch.a$d r10 = r11.getF1454b()
            r8.f1341c = r10
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r0, r1)
            java.util.Map r10 = (java.util.Map) r10
            r8.d = r10
            java.lang.String r10 = ""
            r8.f = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r0, r1)
            java.util.List r10 = (java.util.List) r10
            r8.h = r10
            com.bytedance.android.annie.service.r.d<java.lang.Boolean> r10 = com.bytedance.android.annie.service.setting.a.I
            java.lang.String r0 = "AnnieConfigSettingKeys.STROKE_SWITCH"
            kotlin.jvm.internal.l.b(r10, r0)
            java.lang.Object r10 = r10.a()
            java.lang.String r0 = "AnnieConfigSettingKeys.STROKE_SWITCH.value"
            kotlin.jvm.internal.l.b(r10, r0)
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r0, r1)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r8.k = r10
            r8.l = r11
            if (r9 == 0) goto L74
            r9.c()
        L74:
            r8.i()
            boolean r9 = r8.k
            if (r9 == 0) goto L83
            r9 = 0
            r8.setWillNotDraw(r9)
            r9 = 6
            r8.setPadding(r9, r9, r9, r9)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.AnnieCard.<init>(android.content.Context, com.bytedance.android.annie.i.c.b, com.bytedance.android.annie.g.a):void");
    }

    /* renamed from: getMBaseHybridParamVo, reason: from getter */
    public final BaseHybridParamVo getM() {
        return this.m;
    }

    private final void i() {
        CardParamVo cardParamVo = this.r;
        if (cardParamVo != null) {
            LynxHybridParamVo f1561a = cardParamVo.getF1561a();
            if (f1561a != null) {
                f1561a.a(this.f1341c);
            }
            IHybridComponent.b bVar = cardParamVo.getF1561a() != null ? IHybridComponent.b.LYNX : IHybridComponent.b.H5;
            IHybridComponent mCurrentHybridComponent = getF951a();
            if ((mCurrentHybridComponent != null ? mCurrentHybridComponent.b() : null) == bVar) {
                IHybridComponent mCurrentHybridComponent2 = getF951a();
                BaseHybridComponent baseHybridComponent = (BaseHybridComponent) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(mCurrentHybridComponent2, BaseHybridComponent.class) ? mCurrentHybridComponent2 : null, BaseHybridComponent.class, "com.byted.broadcast.lite");
                if (baseHybridComponent != null) {
                    CardParamVo cardParamVo2 = this.r;
                    if (cardParamVo2 == null) {
                        l.a();
                    }
                    baseHybridComponent.a(cardParamVo2);
                    return;
                }
                return;
            }
            removeAllViews();
            IHybridComponent mCurrentHybridComponent3 = getF951a();
            if (mCurrentHybridComponent3 != null) {
                mCurrentHybridComponent3.b_();
            }
            setMCurrentHybridComponent((IHybridComponent) ZeusTransformUtils.preCheckCast((Object) null, IHybridComponent.class, "com.byted.broadcast.lite"));
            a(bVar);
        }
    }

    private final void j() {
        BaseHybridParamVo baseHybridParamVo;
        String originSchema;
        if (this.j != null || (baseHybridParamVo = this.m) == null || (originSchema = baseHybridParamVo.getOriginSchema()) == null || !(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(originSchema, CharSequence.class, "com.byted.broadcast.lite")))) {
            return;
        }
        this.j = Uri.parse(originSchema).getQueryParameter("__initialProps_data_key");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        if (this.k) {
            Paint paint = new Paint();
            paint.setStrokeWidth(6.0f);
            paint.setColor(Color.parseColor("#FF0000"));
            canvas.drawLine(0.0f, 0.0f, getWidth(), 0.0f, paint);
            canvas.drawLine(0.0f, 0.0f, 0.0f, getHeight(), paint);
            canvas.drawLine(getWidth(), 0.0f, getWidth(), getHeight(), paint);
            canvas.drawLine(0.0f, getHeight(), getWidth(), getHeight(), paint);
        }
        super.onDraw(canvas);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard
    public void a(int i, int i2) {
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.annie.card.base.BaseHybridComponent");
        }
        BaseHybridComponent baseHybridComponent = (BaseHybridComponent) ZeusTransformUtils.preCheckCast(mCurrentHybridComponent, BaseHybridComponent.class, "com.byted.broadcast.lite");
        if (baseHybridComponent != null) {
            baseHybridComponent.a(i, i2);
        }
    }

    private final void a(IHybridComponent.b bVar) {
        WebHybridParamVo f1562b;
        BaseHybridParamVo commonHybridParam;
        View hybridView;
        PageType f1563c;
        LynxHybridParamVo f1561a;
        String str = null;
        if (bVar == IHybridComponent.b.LYNX) {
            CardParamVo cardParamVo = this.r;
            if (cardParamVo != null && (f1561a = cardParamVo.getF1561a()) != null) {
                commonHybridParam = f1561a.getCommonHybridParam();
            }
            commonHybridParam = null;
        } else {
            CardParamVo cardParamVo2 = this.r;
            if (cardParamVo2 != null && (f1562b = cardParamVo2.getF1562b()) != null) {
                commonHybridParam = f1562b.getCommonHybridParam();
            }
            commonHybridParam = null;
        }
        this.m = commonHybridParam;
        ICommonLifecycle iCommonLifecycle = this.f1340b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.e();
        }
        j();
        c(bVar);
        if (AnnieEnv.f1249c.j() && AnnieEnv.f1249c.a().getF977b() && (!l.a(Looper.myLooper(), Looper.getMainLooper()))) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("不能在子线程创建Annie组件"), Throwable.class, "com.byted.broadcast.lite"));
        }
        try {
            setMCurrentHybridComponent(AnnieEnv.f1249c.i().a(bVar, this.r, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), b(bVar), this.l));
        } catch (Throwable th) {
            ICommonLifecycle iCommonLifecycle2 = this.f1340b;
            if (iCommonLifecycle2 != null) {
                String message = th.getMessage();
                if (message == null) {
                    message = "unknown container error";
                }
                iCommonLifecycle2.a((View) null, 200, message);
            }
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "unknown container error";
            }
            this.f = message2;
            ALogger aLogger = ALogger.f1693a;
            String message3 = th.getMessage();
            aLogger.a("Annie_Card", message3 != null ? message3 : "unknown container error");
        }
        ICommonLifecycle iCommonLifecycle3 = this.f1340b;
        if (iCommonLifecycle3 != null) {
            iCommonLifecycle3.f();
        }
        View hybridView2 = getHybridView();
        if (!ZeusTransformUtils.instanceOf(hybridView2, IRoundRectHandler.class)) {
            hybridView2 = null;
        }
        IRoundRectHandler iRoundRectHandler = (IRoundRectHandler) ZeusTransformUtils.preCheckCast(hybridView2, IRoundRectHandler.class, "com.byted.broadcast.lite");
        if (iRoundRectHandler != null) {
            iRoundRectHandler.a(this.n, this.o);
        }
        if (getF951a() == null && bVar == IHybridComponent.b.LYNX) {
            a(200, this.f);
            return;
        }
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.a("lynxReleaseSendLog", (f) ZeusTransformUtils.preCheckCast(new c(), glide.class, "com.byted.broadcast.lite"));
        }
        IHybridComponent mCurrentHybridComponent2 = getF951a();
        if (mCurrentHybridComponent2 != null && (hybridView = mCurrentHybridComponent2.getHybridView()) != null) {
            ICommonLifecycle iCommonLifecycle4 = this.f1340b;
            if (iCommonLifecycle4 != null) {
                CardParamVo cardParamVo3 = this.r;
                if (cardParamVo3 != null && (f1563c = cardParamVo3.getF1563c()) != null) {
                    str = f1563c.getE();
                }
                iCommonLifecycle4.a(hybridView, bVar, str);
            }
            addView(hybridView);
            View.OnTouchListener onTouchListener = this.q;
            if (onTouchListener != null) {
                hybridView.setOnTouchListener(onTouchListener);
            }
            View.OnClickListener onClickListener = this.p;
            if (onClickListener != null) {
                hybridView.setOnClickListener(onClickListener);
            }
        }
        k();
        IJSBridgeManager jSBridgeManger = getJSBridgeManger();
        if (jSBridgeManger != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IHybridComponent.c) ZeusTransformUtils.preCheckCast(it.next(), IHybridComponent.c.class, "com.byted.broadcast.lite")).a(jSBridgeManger);
            }
            Latch.d dVar = this.f1341c;
            if (dVar != null) {
                dVar.a(jSBridgeManger.b(), (Function1) ZeusTransformUtils.preCheckCast(new a(jSBridgeManger), Function1.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: AnnieCard.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/card/AnnieCard$createAndAddView$1$1", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/google/gson/JsonObject;", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends f<JsonObject, Object> {
        c() {
        }

        public /* synthetic */ Object invoke(Object obj, g gVar) {
            return a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
        }

        /* JADX WARN: Type inference failed for: r3v7, types: [com.bytedance.android.annie.card.a$c$1] */
        public Object a(JsonObject jsonObject, g gVar) {
            boolean z;
            String asString;
            l.d(jsonObject, "params");
            l.d(gVar, "context");
            JsonElement jsonElement = jsonObject.get("eventName");
            if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                l.b(asJsonPrimitive, "event.asJsonPrimitive");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(asJsonPrimitive.getAsString(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    JsonElement jsonElement2 = jsonObject.get("noLivePrefix");
                    if (jsonElement2 == null || !jsonElement2.isJsonPrimitive()) {
                        z = false;
                    } else {
                        JsonPrimitive asJsonPrimitive2 = jsonElement2.getAsJsonPrimitive();
                        l.b(asJsonPrimitive2, "prefix.asJsonPrimitive");
                        z = asJsonPrimitive2.getAsBoolean();
                    }
                    if (z) {
                        asString = "noLivePrefix" + jsonElement.getAsString();
                    } else {
                        asString = jsonElement.getAsString();
                    }
                    JsonElement jsonElement3 = jsonObject.get("params");
                    Map map = AnnieCard.this.d;
                    l.b(asString, "eventName");
                    Object fromJson = new Gson().fromJson(jsonElement3, new TypeToken<Map<String, ? extends String>>() { // from class: com.bytedance.android.annie.card.a.c.1
                    }.getType());
                    l.b(fromJson, "Gson().fromJson(\n       …                        )");
                    map.put(asString, fromJson);
                }
            }
            return null;
        }
    }

    /* compiled from: AnnieCard.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000]\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J6\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J&\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016J\u001e\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\"H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016J\b\u0010$\u001a\u00020\u0003H\u0016J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\b\u0010'\u001a\u00020\u0003H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016J&\u0010)\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010*\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010+\u001a\u00020\u0003H\u0016J\u001c\u0010,\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J.\u0010-\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u0015H\u0016J\b\u00101\u001a\u00020\u0003H\u0016J\u001a\u00102\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u0015H\u0016J\"\u00102\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u000bH\u0016¨\u00064"}, d2 = {"com/bytedance/android/annie/card/AnnieCard$getBaseLifecycle$1", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "onBeforeCreateRenderData", "", "hybridView", "Landroid/view/View;", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "url", "", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "extraParam", "", "", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeTemplateLoad", "view", "path", "onBridgeCallback", "data", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_CALL, "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "onBridgeInvoke", "onCardLoadStart", "onCreateRenderData", "stateKeys", "", "onEngineLoadEnd", "onEngineLoadStart", "onFirstScreen", "onGlobalPropsInitialized", "onInitialPropsInitialized", "onJsbRegistered", "onLoadFailed", "reason", "onLynxEnvInitialized", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "isOffline", "onRelease", "onTemplateLoaded", "resFrom", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements IBaseLifecycleCallback {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ IHybridComponent.b f1358b;

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(x xVar) {
            l.d(xVar, NotificationCompat.CATEGORY_CALL);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(JSONObject jSONObject, x xVar) {
            l.d(jSONObject, "data");
            l.d(xVar, NotificationCompat.CATEGORY_CALL);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b(View view) {
            l.d(view, "view");
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void k() {
        }

        d(IHybridComponent.b bVar) {
            this.f1358b = bVar;
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(str, "url");
            l.d(annieResType, "resType");
            l.d(bVar, "type");
            l.d(map2, "performInfo");
            IBaseLifecycleCallback.a.b(this, str, annieResType, bVar, map2);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str, String str2) {
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.q();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, boolean z) {
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.b(z);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, boolean z, String str) {
            l.d(str, "resFrom");
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.a(z, str);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
            Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(str, "url");
            l.d(annieResType, "resType");
            l.d(bVar, "type");
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.a(str, annieResType, bVar, map2);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str, Bitmap bitmap, boolean z) {
            AnnieCard.this.e = System.currentTimeMillis();
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.a(view, z);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str) {
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.b(view);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b(View view, String str, String str2) {
            ALogger aLogger = ALogger.f1693a;
            StringBuilder sb = new StringBuilder();
            sb.append("innerfallback: ");
            sb.append(str2 != null ? str2 : "");
            aLogger.a("Annie_Card", sb.toString());
            if (this.f1358b != IHybridComponent.b.LYNX) {
                ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
                if (iCommonLifecycle != null) {
                    iCommonLifecycle.a(view, str, str2);
                    return;
                }
                return;
            }
            AnnieCard annieCard = AnnieCard.this;
            if (str2 == null) {
                str2 = "";
            }
            annieCard.a(IBrowserService.DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT, str2);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view) {
            l.d(view, "hybridView");
            IBaseLifecycleCallback.a.a(this, view);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.a(view);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, Set<String> set) {
            Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
            l.d(view, "hybridView");
            l.d(set2, "stateKeys");
            IBaseLifecycleCallback.a.a(this, view, set2);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.a(view, set2);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a() {
            IBaseLifecycleCallback.a.h(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.n();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b() {
            IBaseLifecycleCallback.a.i(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.o();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void c() {
            IBaseLifecycleCallback.a.j(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.p();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(boolean z) {
            IBaseLifecycleCallback.a.a(this, z);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.a(z);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void d() {
            IBaseLifecycleCallback.a.a(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.g();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void e() {
            IBaseLifecycleCallback.a.b(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.h();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void f() {
            IBaseLifecycleCallback.a.c(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.i();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void g() {
            IBaseLifecycleCallback.a.d(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.j();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void h() {
            IBaseLifecycleCallback.a.e(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.k();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void i() {
            IBaseLifecycleCallback.a.f(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.l();
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void j() {
            IBaseLifecycleCallback.a.g(this);
            ICommonLifecycle iCommonLifecycle = AnnieCard.this.f1340b;
            if (iCommonLifecycle != null) {
                iCommonLifecycle.m();
            }
        }
    }

    private final IBaseLifecycleCallback b(IHybridComponent.b bVar) {
        return (IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast(new d(bVar), IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
    }

    private final void c(IHybridComponent.b bVar) {
        String str;
        String str2;
        String str3;
        PageType f1563c;
        String e;
        String str4 = bVar == IHybridComponent.b.LYNX ? "lynx" : "web";
        BaseHybridParamVo baseHybridParamVo = this.m;
        String str5 = "";
        if (baseHybridParamVo != null) {
            str2 = baseHybridParamVo.getOriginSchema();
            if (str2 == null) {
                str2 = "";
            }
            str = baseHybridParamVo.getUrl();
            if (str != null) {
                str3 = (String) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"?"}, false, 0, 6, (Object) null).get(0), String.class, "com.byted.broadcast.lite");
            } else {
                str = "";
                str3 = str;
            }
        } else {
            str = "";
            str2 = str;
            str3 = str2;
        }
        ISendLogService iSendLogService = (ISendLogService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(ISendLogService.class), ISendLogService.class, "com.byted.broadcast.lite");
        kotlin.n[] nVarArr = new kotlin.n[5];
        nVarArr[0] = t.a("scheme", str2);
        nVarArr[1] = t.a("container_type", str4);
        nVarArr[2] = t.a("original_url", str);
        nVarArr[3] = t.a("url", str3);
        CardParamVo cardParamVo = this.r;
        if (cardParamVo != null && (f1563c = cardParamVo.getF1563c()) != null && (e = f1563c.getE()) != null) {
            str5 = e;
        }
        nVarArr[4] = t.a("page_type", str5);
        iSendLogService.a("livesdk_live_container_load", ak.b(nVarArr));
    }

    public final void a(IBaseLifecycleCallback iBaseLifecycleCallback) {
        IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
        l.d(iBaseLifecycleCallback2, "webCallback");
        IHybridComponent mCurrentHybridComponent = getF951a();
        if ((mCurrentHybridComponent != null ? mCurrentHybridComponent.b() : null) == IHybridComponent.b.H5) {
            IHybridComponent mCurrentHybridComponent2 = getF951a();
            BaseHybridComponent baseHybridComponent = (BaseHybridComponent) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(mCurrentHybridComponent2, BaseHybridComponent.class) ? mCurrentHybridComponent2 : null, BaseHybridComponent.class, "com.byted.broadcast.lite");
            if (baseHybridComponent != null) {
                baseHybridComponent.a(iBaseLifecycleCallback2);
                return;
            }
            return;
        }
        this.g = iBaseLifecycleCallback2;
    }

    public final void b(IBaseLifecycleCallback iBaseLifecycleCallback) {
        IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
        l.d(iBaseLifecycleCallback2, "lynxCallback");
        IHybridComponent mCurrentHybridComponent = getF951a();
        if ((mCurrentHybridComponent != null ? mCurrentHybridComponent.b() : null) == IHybridComponent.b.LYNX) {
            IHybridComponent mCurrentHybridComponent2 = getF951a();
            BaseHybridComponent baseHybridComponent = (BaseHybridComponent) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(mCurrentHybridComponent2, BaseHybridComponent.class) ? mCurrentHybridComponent2 : null, BaseHybridComponent.class, "com.byted.broadcast.lite");
            if (baseHybridComponent != null) {
                baseHybridComponent.a(iBaseLifecycleCallback2);
            }
        }
    }

    public void g() {
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (!ZeusTransformUtils.instanceOf(mCurrentHybridComponent, BaseHybridComponent.class)) {
            mCurrentHybridComponent = null;
        }
        BaseHybridComponent baseHybridComponent = (BaseHybridComponent) ZeusTransformUtils.preCheckCast(mCurrentHybridComponent, BaseHybridComponent.class, "com.byted.broadcast.lite");
        if (baseHybridComponent != null) {
            baseHybridComponent.i();
        }
    }

    public void h() {
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (!ZeusTransformUtils.instanceOf(mCurrentHybridComponent, BaseHybridComponent.class)) {
            mCurrentHybridComponent = null;
        }
        BaseHybridComponent baseHybridComponent = (BaseHybridComponent) ZeusTransformUtils.preCheckCast(mCurrentHybridComponent, BaseHybridComponent.class, "com.byted.broadcast.lite");
        if (baseHybridComponent != null) {
            baseHybridComponent.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, String str) {
        LynxHybridParamVo f1561a;
        LynxHybridParamVo f1561a2;
        String fallbackSchema;
        CardParamVo cardParamVo = this.r;
        if (cardParamVo != null && (f1561a2 = cardParamVo.getF1561a()) != null && (fallbackSchema = f1561a2.getFallbackSchema()) != null) {
            if (!(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(fallbackSchema, CharSequence.class, "com.byted.broadcast.lite")))) {
                fallbackSchema = null;
            }
            if (fallbackSchema != null) {
                ICommonLifecycle iCommonLifecycle = this.f1340b;
                if (iCommonLifecycle != null) {
                    iCommonLifecycle.a(i, str);
                }
                ICommonLifecycle iCommonLifecycle2 = this.f1340b;
                if (iCommonLifecycle2 != null) {
                    iCommonLifecycle2.a(this.s.getF1455c());
                }
                ICommonLifecycle iCommonLifecycle3 = this.f1340b;
                if (iCommonLifecycle3 != null) {
                    iCommonLifecycle3.a();
                }
                ICommonLifecycle iCommonLifecycle4 = this.f1340b;
                if (iCommonLifecycle4 != null) {
                    iCommonLifecycle4.a(fallbackSchema, "", true);
                }
            }
        }
        CardParamVo cardParamVo2 = this.r;
        String fallbackSchema2 = (cardParamVo2 == null || (f1561a = cardParamVo2.getF1561a()) == null) ? null : f1561a.getFallbackSchema();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(fallbackSchema2, CharSequence.class, "com.byted.broadcast.lite"))) {
            removeAllViews();
            IHybridComponent mCurrentHybridComponent = getF951a();
            if (mCurrentHybridComponent != null) {
                mCurrentHybridComponent.b_();
            }
            setMCurrentHybridComponent((IHybridComponent) ZeusTransformUtils.preCheckCast((Object) null, IHybridComponent.class, "com.byted.broadcast.lite"));
            if (fallbackSchema2 == null) {
                l.a();
            }
            if (WebViewUtil.a(fallbackSchema2)) {
                CardParamVo cardParamVo3 = this.r;
                if (cardParamVo3 != null) {
                    cardParamVo3.a(AnnieSchemeHelper.a(fallbackSchema2));
                }
            } else {
                CardParamVo cardParamVo4 = this.r;
                if (cardParamVo4 != null) {
                    cardParamVo4.a(HybridParamHelper.b(null, Uri.parse(fallbackSchema2), null));
                }
            }
            a(IHybridComponent.b.H5);
            IBaseLifecycleCallback iBaseLifecycleCallback = this.g;
            if (iBaseLifecycleCallback != null) {
                IHybridComponent mCurrentHybridComponent2 = getF951a();
                if (!ZeusTransformUtils.instanceOf(mCurrentHybridComponent2, WebComponent.class)) {
                    mCurrentHybridComponent2 = null;
                }
                WebComponent webComponent = (WebComponent) ZeusTransformUtils.preCheckCast(mCurrentHybridComponent2, WebComponent.class, "com.byted.broadcast.lite");
                if (webComponent != null) {
                    webComponent.a(iBaseLifecycleCallback);
                }
            }
            IHybridComponent mCurrentHybridComponent3 = getF951a();
            if (mCurrentHybridComponent3 != null) {
                IHybridComponent.a.a(mCurrentHybridComponent3, (String) null, this.i, 1, (Object) null);
                return;
            }
            return;
        }
        ICommonLifecycle iCommonLifecycle5 = this.f1340b;
        if (iCommonLifecycle5 != null) {
            iCommonLifecycle5.b(i, str);
        }
    }

    private final IJSBridgeManager getJSBridgeManger() {
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent == null) {
            return null;
        }
        if (mCurrentHybridComponent != null) {
            return (IJSBridgeManager) ZeusTransformUtils.preCheckCast(((BaseHybridComponent) ZeusTransformUtils.preCheckCast(mCurrentHybridComponent, BaseHybridComponent.class, "com.byted.broadcast.lite")).getD(), IJSBridgeManager.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.annie.card.base.BaseHybridComponent");
    }

    private final void k() {
        if (AnnieEnv.f1249c.a().getF977b()) {
            AnnieDebugDelegate annieDebugDelegate = AnnieDebugDelegate.f1717a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            annieDebugDelegate.a(context, this);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.a(map2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.d dVar) {
        IHybridComponent.d dVar2 = (IHybridComponent.d) ZeusTransformUtils.wrapperContextForParams(dVar, IHybridComponent.d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "l");
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.setOnScrollChangeListener(dVar2);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public boolean e() {
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent != null) {
            return mCurrentHybridComponent.e();
        }
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void f() {
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.f();
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(IHybridComponent.c cVar) {
        IHybridComponent.c cVar2 = (IHybridComponent.c) ZeusTransformUtils.wrapperContextForParams(cVar, IHybridComponent.c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "listener");
        this.h.add(cVar2);
        IJSBridgeManager jSBridgeManger = getJSBridgeManger();
        if (jSBridgeManger != null) {
            cVar2.a(jSBridgeManger);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, Map<String, ? extends Object> map) {
        AnnieCard annieCard;
        String str2;
        JsonObject a2;
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null) {
            this.i = map2;
        }
        if (this.i == null && (str2 = (annieCard = (AnnieCard) ZeusTransformUtils.preCheckCast(this, AnnieCard.class, "com.byted.broadcast.lite")).j) != null && (a2 = ContainerInitialPropsManager.f1363a.a(str2)) != null) {
            annieCard.i = r.b(a2);
            ab abVar = ab.a;
        }
        if (map2 == null) {
            map2 = this.i;
        }
        super.a(str, map2);
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        String str = this.j;
        if (str != null) {
            ContainerInitialPropsManager.f1363a.b(str);
        }
        super.b_();
        ICommonLifecycle iCommonLifecycle = this.f1340b;
        if (iCommonLifecycle != null) {
            iCommonLifecycle.r();
        }
        if (!this.d.isEmpty()) {
            long currentTimeMillis = System.currentTimeMillis();
            Iterator<Map.Entry<String, Map<String, String>>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite");
                if (!map.containsKey("duration")) {
                    map.put("duration", String.valueOf(currentTimeMillis - this.e));
                }
                ((ISendLogService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(ISendLogService.class), ISendLogService.class, "com.byted.broadcast.lite")).a(str2, map);
            }
            this.d.clear();
        }
        Latch.d dVar = this.f1341c;
        if (dVar != null) {
            dVar.dispose();
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.view.RadiusLayout, com.bytedance.android.annie.api.card.IRadiusLayout
    public void setRadius(float radius) {
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.af;
        l.b(dVar, "AnnieConfigSettingKeys.ANNIE_CARD_USE_CLIP_PATH");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.A…_CARD_USE_CLIP_PATH.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            super.setRadius(radius);
            return;
        }
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.setRadius(radius);
        }
    }

    @Override // com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.view.RadiusLayout, com.bytedance.android.annie.api.card.IRadiusLayout
    public void a(float f, float f2, float f3, float f4) {
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.af;
        l.b(dVar, "AnnieConfigSettingKeys.ANNIE_CARD_USE_CLIP_PATH");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.A…_CARD_USE_CLIP_PATH.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            super.a(f, f2, f3, f4);
            return;
        }
        IHybridComponent mCurrentHybridComponent = getF951a();
        if (mCurrentHybridComponent != null) {
            mCurrentHybridComponent.a(f, f2, f3, f4);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        View.OnClickListener onClickListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(l, View.OnClickListener.class, "com.byted.broadcast.lite");
        this.p = onClickListener;
        View hybridView = getHybridView();
        if (hybridView != null) {
            hybridView.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener l) {
        View.OnTouchListener onTouchListener = (View.OnTouchListener) ZeusTransformUtils.wrapperContextForParams(l, View.OnTouchListener.class, "com.byted.broadcast.lite");
        super.setOnTouchListener(onTouchListener);
        this.q = onTouchListener;
        View hybridView = getHybridView();
        if (hybridView != null) {
            hybridView.setOnTouchListener(onTouchListener);
        }
    }

    /* compiled from: AnnieCard.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/card/AnnieCard$Companion;", "", "()V", "INITIAL_PROPS_PARAM", "", "TAG", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}

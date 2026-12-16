package com.bytedance.android.live.lynx.open;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.q;
import com.bytedance.android.live.browser.w;
import com.bytedance.android.live.browser.x;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.y;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.io.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;

/* compiled from: OpenLynxComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 L2\u00020\u0001:\u0002LMB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020$H\u0016J\u0010\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u000203H\u0002J.\u00104\u001a\u00020.2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u0002072\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010$09H\u0016J\u0018\u0010:\u001a\u00020.2\u0006\u00105\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0016J\u0018\u0010;\u001a\u00020.2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>H\u0016J0\u0010;\u001a\u00020.\"\u0004\b\u0000\u0010?\"\u0004\b\u0001\u0010@2\u0006\u0010<\u001a\u00020\u000b2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u0002H?\u0012\u0004\u0012\u0002H@0BH\u0016J\b\u0010C\u001a\u00020.H\u0016J'\u0010D\u001a\u00020.\"\b\b\u0000\u0010E*\u00020$2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010F\u001a\u0002HEH\u0016¢\u0006\u0002\u0010GJ\u0010\u0010H\u001a\u00020.2\u0006\u0010I\u001a\u00020\tH\u0016J\u0010\u0010J\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010K\u001a\u00020.2\u0006\u0010<\u001a\u00020\u000bH\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020$0#j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020$`%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006N"}, d2 = {"Lcom/bytedance/android/live/lynx/open/OpenLynxComponent;", "Lcom/bytedance/android/live/lynx/api/IOpenLynxComponent;", "context", "Landroid/content/Context;", "presetWidth", "", "lynxThreadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "resPrefix", "", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Lcom/bytedance/android/live/browser/LynxCallback;Ljava/lang/String;)V", "_jsBridge", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "_lynxView", "Lcom/lynx/tasm/LynxView;", "_url", "firstMetric", "Lcom/lynx/tasm/LynxPerfMetric;", "isRootComponent", "", "()Z", "setRootComponent", "(Z)V", "<set-?>", "Lcom/bytedance/android/live/browser/IJsBridgeService;", "jsBridgeService", "getJsBridgeService", "()Lcom/bytedance/android/live/browser/IJsBridgeService;", "setJsBridgeService", "(Lcom/bytedance/android/live/browser/IJsBridgeService;)V", "lastMetric", "loadSuccess", "lynxMonitorParamsMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "lynxView", "Landroid/view/View;", "getLynxView", "()Landroid/view/View;", IHostAction.BUNDLE_URL, "getUrl", "()Ljava/lang/String;", "addLynxMonitorParams", "", "key", "valueObj", "createJsbridge", "bridge", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "loadTemplate", "path", "template", "", "params", "", "loadUrl", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "setLynxCallback", "callback", "uniformUrl", "unregisterMethod", "Companion", "LiveLynxClient", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.open.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenLynxComponent implements IOpenLynxComponent {
    public static final a b = new a(null);
    public q a;
    private String c;
    private final LynxView d;
    private final y e;
    private boolean f;
    private LynxPerfMetric g;
    private LynxPerfMetric h;
    private final HashMap<String, Object> i;
    private boolean j;
    private final Context k;
    private final x l;
    private w m;
    private final String n;

    /* JADX WARN: Removed duplicated region for block: B:12:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d7 A[Catch: all -> 0x0106, TryCatch #0 {all -> 0x0106, blocks: (B:3:0x0061, B:5:0x007a, B:9:0x008d, B:10:0x00a1, B:16:0x00ce, B:17:0x00d9, B:28:0x00d1, B:29:0x00d4, B:30:0x00d7, B:32:0x0092), top: B:2:0x0061 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OpenLynxComponent(android.content.Context r5, java.lang.Integer r6, com.bytedance.android.live.browser.x r7, com.bytedance.android.live.browser.w r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.open.OpenLynxComponent.<init>(android.content.Context, java.lang.Integer, com.bytedance.android.live.browser.x, com.bytedance.android.live.browser.w, java.lang.String):void");
    }

    /* compiled from: OpenLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u00020\u00068BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/lynx/open/OpenLynxComponent$Companion;", "", "()V", "LYNX_VIEW_CORNER_RADIUS", "", "RES_START_INDEX", "", "TAG", "", "autoIncrementId", "getAutoIncrementId", "()I", "setAutoIncrementId", "(I)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.open.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Inject
    public final void a(q qVar) {
        q qVar2 = (q) ZeusTransformUtils.wrapperContextForParams(qVar, q.class, "com.byted.broadcast.lite");
        l.d(qVar2, "<set-?>");
        this.a = qVar2;
    }

    /* compiled from: OpenLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.open.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<String> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return OpenLynxComponent.this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: OpenLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\u0012\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016J\u0012\u0010\u0018\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/lynx/open/OpenLynxComponent$LiveLynxClient;", "Lcom/lynx/tasm/LynxViewClient;", "lynxView", "Lcom/lynx/tasm/LynxView;", "(Lcom/bytedance/android/live/lynx/open/OpenLynxComponent;Lcom/lynx/tasm/LynxView;)V", "getLynxView", "()Lcom/lynx/tasm/LynxView;", "startTime", "", "onFirstLoadPerfReady", "", "metric", "Lcom/lynx/tasm/LynxPerfMetric;", "onFirstScreen", "onLoadFailed", "message", "", "onLoadSuccess", "onPageStart", IHostAction.BUNDLE_URL, "onPageUpdate", "onReceivedError", "info", "onRuntimeReady", "onUpdatePerfReady", "shouldRedirectImageUrl", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.open.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b extends n {
        final /* synthetic */ OpenLynxComponent a;
        private long b;
        private final LynxView c;

        public void d() {
        }

        /* compiled from: OpenLynxComponent.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.open.c$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function0<ab> {
            a() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                w wVar = b.this.a.m;
                if (wVar != null) {
                    wVar.c((View) ZeusTransformUtils.preCheckCast(b.this.a.d, View.class, "com.byted.broadcast.lite"));
                }
            }
        }

        public b(OpenLynxComponent openLynxComponent, LynxView lynxView) {
            l.d(lynxView, "lynxView");
            this.a = openLynxComponent;
            this.c = lynxView;
        }

        public void a(String str) {
            this.b = System.currentTimeMillis();
            w wVar = this.a.m;
            if (wVar != null) {
                wVar.b((View) ZeusTransformUtils.preCheckCast(this.a.d, View.class, "com.byted.broadcast.lite"), str);
            }
        }

        public void b(String str) {
            this.a.f = false;
            w wVar = this.a.m;
            if (wVar != null) {
                wVar.a();
            }
            w wVar2 = this.a.m;
            if (wVar2 != null) {
                wVar2.a((View) ZeusTransformUtils.preCheckCast(this.a.d, View.class, "com.byted.broadcast.lite"), str);
            }
        }

        public void c() {
            ay.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"), 7, (Object) null);
        }

        public void a() {
            w wVar = this.a.m;
            if (wVar != null) {
                wVar.b((View) ZeusTransformUtils.preCheckCast(this.a.d, View.class, "com.byted.broadcast.lite"));
            }
            this.a.f = true;
        }

        public void b() {
            w wVar = this.a.m;
            if (wVar != null) {
                wVar.a((View) ZeusTransformUtils.preCheckCast(this.a.d, View.class, "com.byted.broadcast.lite"));
            }
        }

        public void a(LynxPerfMetric lynxPerfMetric) {
            super.a(lynxPerfMetric);
            this.a.h = lynxPerfMetric;
        }

        public void b(LynxPerfMetric lynxPerfMetric) {
            super.b(lynxPerfMetric);
            this.a.g = lynxPerfMetric;
        }

        public void d(String str) {
            w wVar = this.a.m;
            if (wVar != null) {
                wVar.c((View) ZeusTransformUtils.preCheckCast(this.a.d, View.class, "com.byted.broadcast.lite"), str);
            }
        }

        public String c(String str) {
            Object obj;
            StringBuilder sb;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            boolean z = true;
            if (charSequence == null || charSequence.length() == 0) {
                return "";
            }
            if (l.a(str, "res:///" + ZeusTransformUtils.mapRes(R.drawable.default_open_avatar, "drawable", "default_open_avatar"))) {
                return str;
            }
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(this.a.n, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence2 != null && charSequence2.length() != 0) {
                z = false;
            }
            if (z) {
                return "";
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                return str;
            }
            if (!kotlin.e.n.b(str, "res://", false, 2, (Object) null)) {
                return str;
            }
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            String substring = str.substring(6);
            l.c(substring, "(this as java.lang.String).substring(startIndex)");
            if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(this.a.n, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("http", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                if (kotlin.e.n.b(substring, "/", false, 2, (Object) null)) {
                    sb = new StringBuilder();
                    sb.append(this.a.n);
                } else {
                    sb = new StringBuilder();
                    sb.append(this.a.n);
                    sb.append('/');
                }
                sb.append(substring);
                return sb.toString();
            }
            try {
                o.a aVar = o.a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("file://");
                File a2 = h.a(new File(this.a.n), substring);
                sb2.append(a2 != null ? a2.getAbsolutePath() : null);
                obj = o.f(sb2.toString());
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                obj = o.f(p.a(th));
            }
            return (String) ZeusTransformUtils.preCheckCast(o.b(obj) ? "" : obj, String.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OpenLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxComponent$createJsbridge$1", "Lcom/bytedance/ies/web/jsbridge2/AbsHybridViewLazy;", "getViewOnce", "Landroid/view/View;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.open.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends com.bytedance.ies.web.jsbridge2.a {
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.b a;

        d(com.bytedance.ies.web.jsbridge2.b bVar) {
            this.a = bVar;
        }

        public View a() {
            return this.a.a();
        }
    }

    private final y a(com.bytedance.ies.web.jsbridge2.b bVar) {
        y b2 = y.a((com.bytedance.ies.web.jsbridge2.a) ZeusTransformUtils.preCheckCast(new d(bVar), com.bytedance.ies.web.jsbridge2.a.class, "com.byted.broadcast.lite")).a(this.k).a(bVar).b(false).c(true).a("LivePlatformJsbridge").a().a((com.bytedance.ies.web.jsbridge2.o) ZeusTransformUtils.preCheckCast(new e(), com.bytedance.ies.web.jsbridge2.o.class, "com.byted.broadcast.lite")).a(false).b("webcast").b();
        l.b(b2, "JsBridge2.create(object …\n                .build()");
        return b2;
    }

    /* compiled from: OpenLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u0005\"\b\b\u0000\u0010\u0003*\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/bytedance/android/live/lynx/open/OpenLynxComponent$createJsbridge$2", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "fromRawData", "T", "data", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "toRawData", "", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.open.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements com.bytedance.ies.web.jsbridge2.o {
        e() {
        }

        public <T> T a(String str, Type type) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            l.d(str, "data");
            l.d(type2, "type");
            return (T) GsonHelper.get().fromJson(str, type2);
        }

        public <T> String a(T t) {
            String json;
            l.d(t, "value");
            Class<?> cls = t.getClass();
            if (l.a(cls, JsonObject.class) || l.a(cls, JsonArray.class)) {
                return t.toString();
            }
            if (l.a(cls, String.class)) {
                return t.toString();
            }
            if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.live.browser.jsbridge.b.m.class)) {
                GsonBuilder builder = GsonHelper.builder();
                builder.registerTypeHierarchyAdapter(com.bytedance.android.live.browser.jsbridge.b.l.class, new com.bytedance.android.live.browser.jsbridge.b.q());
                json = builder.create().toJson(t);
            } else {
                json = GsonHelper.get().toJson(t);
            }
            l.b(json, "if (value is IResultMode…                        }");
            return json;
        }
    }
}

package com.bytedance.android.live.lynx.components;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.o;
import com.bytedance.android.live.browser.q;
import com.bytedance.android.live.browser.w;
import com.bytedance.android.live.browser.x;
import com.bytedance.android.live.lynx.api.ILiveLynxComponent;
import com.bytedance.android.live.lynx.data.LynxComponentDataHolder;
import com.bytedance.android.live.lynx.monitor.LynxMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.ies.web.jsbridge2.e;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;
import kotlin.t;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveLynxComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0090\u00012\u00020\u0001:\u0004\u0090\u0001\u0091\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\b\u0010W\u001a\u00020XH\u0002J\b\u0010Y\u001a\u00020CH\u0002J\b\u0010Z\u001a\u00020\u0010H\u0002J\u0010\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020]H\u0002J\u0018\u0010^\u001a\u00020X2\u0006\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020\u0007H\u0016J\u0010\u0010a\u001a\u00020X2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010b\u001a\u00020X2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010c\u001a\u00020X2\b\u0010d\u001a\u0004\u0018\u00010eH\u0002J\u0012\u0010f\u001a\u0004\u0018\u00010]2\u0006\u0010g\u001a\u00020\u0007H\u0002J$\u0010h\u001a\u00020X2\u001a\u0010i\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070Mj\u0002`NH\u0016J\u000e\u0010j\u001a\u00020X2\u0006\u0010k\u001a\u00020?J\b\u0010l\u001a\u00020XH\u0002J\b\u0010m\u001a\u00020XH\u0002J\u0018\u0010n\u001a\u00020X2\u0006\u0010o\u001a\u00020\u00072\u0006\u0010p\u001a\u00020qH\u0016J0\u0010n\u001a\u00020X\"\u0004\b\u0000\u0010r\"\u0004\b\u0001\u0010s2\u0006\u0010o\u001a\u00020\u00072\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u0002Hr\u0012\u0004\u0012\u0002Hs0uH\u0016J\b\u0010v\u001a\u00020XH\u0016J\b\u0010w\u001a\u00020XH\u0016J(\u0010x\u001a\u00020X2\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010y\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010{\u0018\u00010zH\u0016J2\u0010|\u001a\u00020X2\b\u0010}\u001a\u0004\u0018\u00010]2\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010y\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010{\u0018\u00010zH\u0002J(\u0010|\u001a\u00020X2\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010y\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010{\u0018\u00010zH\u0016JF\u0010~\u001a\u00020X2\u0006\u0010\u007f\u001a\u00020\u00072\u0019\b\u0002\u0010\u0080\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010{\u0018\u00010z2\u0019\b\u0002\u0010\u0081\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010{\u0018\u00010zH\u0002J\u0013\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u0007H\u0002J,\u0010\u0085\u0001\u001a\u00020X\"\t\b\u0000\u0010\u0086\u0001*\u00020{2\u0006\u0010o\u001a\u00020\u00072\b\u0010\u0087\u0001\u001a\u0003H\u0086\u0001H\u0016¢\u0006\u0003\u0010\u0088\u0001J \u0010\u0089\u0001\u001a\u00020X2\u0015\u0010\u0087\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010{0zH\u0016J4\u0010\u0089\u0001\u001a\u00020X2\u0015\u0010\u0087\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010{0z2\u0007\u0010\u008a\u0001\u001a\u00020\u00102\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0007H\u0016J\u0013\u0010\u008c\u0001\u001a\u00020X2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J.\u0010\u008d\u0001\u001a\u001f\u0012\u0005\u0012\u00030\u008f\u0001\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u008e\u00010\u008e\u00012\u0006\u0010}\u001a\u00020]H\u0002R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020&@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R$\u00107\u001a\u0002062\u0006\u0010%\u001a\u000206@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u00102R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010G\u001a\u0004\u0018\u00010F2\b\u0010%\u001a\u0004\u0018\u00010F@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR5\u0010L\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070Mj\u0002`N0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bO\u0010PR*\u0010S\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070T0TX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006\u0092\u0001"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LiveLynxComponent;", "Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "activity", "Landroid/app/Activity;", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", IHostAction.BUNDLE_URL, "", "presetWidth", "", "lynxThreadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "oriScheme", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "loadImmediate", "", "(Landroid/app/Activity;Lcom/bytedance/android/live/container/ILiveHybridContainer;Ljava/lang/String;Ljava/lang/Integer;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Ljava/lang/String;Lcom/bytedance/android/live/browser/LynxCallback;Z)V", "_jsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "_lynxView", "Lcom/lynx/tasm/LynxView;", "_path", "value", "_url", "set_url", "(Ljava/lang/String;)V", "channels", "", "containerId", "context", "dataHolder", "Lcom/bytedance/android/live/lynx/data/LynxComponentDataHolder;", "disposable", "Lio/reactivex/disposables/Disposable;", "globalParams", "Lcom/bytedance/android/live/browser/utils/GlobalPropsParams;", "<set-?>", "Lcom/bytedance/android/live/browser/IH5Service;", "h5Service", "getH5Service", "()Lcom/bytedance/android/live/browser/IH5Service;", "setH5Service", "(Lcom/bytedance/android/live/browser/IH5Service;)V", "handler", "Lkotlin/Lazy;", "Landroid/os/Handler;", "hybridView", "Landroid/view/View;", "getHybridView", "()Landroid/view/View;", "jsBridgeManager", "getJsBridgeManager", "()Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "Lcom/bytedance/android/live/browser/IJsBridgeService;", "jsBridgeService", "getJsBridgeService", "()Lcom/bytedance/android/live/browser/IJsBridgeService;", "setJsBridgeService", "(Lcom/bytedance/android/live/browser/IJsBridgeService;)V", "lynxView", "getLynxView", "mLifecycleCallbacks", "Lcom/bytedance/android/live/lynx/components/LynxLifecycleCallback;", "mOffline", "mOriginSchema", "messageListener", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "pageStartTime", "", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "prefetchProcessor", "getPrefetchProcessor", "()Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "setPrefetchProcessor", "(Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;)V", "redirectImageUrls", "Lkotlin/Function1;", "Lcom/bytedance/android/live/lynx/api/RedirectImageUrl;", "getRedirectImageUrls", "()Ljava/util/List;", "redirectImageUrls$delegate", "Lkotlin/Lazy;", "releaseLogs", "", "getUrl", "()Ljava/lang/String;", "initEventListener", "", "initMessageListener", "isUsePartOnLayoutStrategyOnDefault", "lepusReadU32", "b", "", "loadLocalPath", "localPath", "baseUrl", "loadUrl", "mockLocalUrl", "onFollowChanged", "event", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "read", "src", "redirectImageUrl", "redirect", "registerLifecycleCallback", "callback", "registerLynxDefaultJSB", "registerLynxUpdateCandidateCountJSB", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "reload", "render", "m", "", "", "renderTemplate", "template", "renderUrl", "lynxUrl", "legacyMap", "withInInitialPropsMap", "schemeQueries", "Lcom/google/gson/JsonObject;", "scheme", "sendJsEvent", "T", "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "updateData", "toTemplate", "templateAlias", "updateGlobalParams", "verifyTemplateFromGecko", "Lkotlin/Pair;", "Lcom/bytedance/android/live/lynx/monitor/LynxMonitor$VerifyTemplateType;", "Companion", "LiveLynxClient", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.components.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveLynxComponent implements ILiveLynxComponent {
    public static final a c = new a(null);
    private static int z;
    public q a;
    public o b;
    private String d;
    private String e;
    private final LynxView f;
    private final com.bytedance.android.live.browser.jsbridge.d g;
    private final String h;
    private final LynxComponentDataHolder i;
    private final kotlin.g j;
    private Disposable k;
    private long l;
    private Activity m;
    private String n;
    private final kotlin.g<Handler> o;
    private final List<LynxLifecycleCallback> p;
    private final Map<String, Map<String, String>> q;
    private com.bytedance.android.live.browser.g.a r;
    private com.bytedance.android.live.browser.jsbridge.g s;
    private final List<String> t;
    private final com.ss.ugc.live.b.a.c.g u;
    private int v;
    private final com.bytedance.android.live.b.b w;
    private final x x;
    private w y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "kotlin.jvm.PlatformType", "onMessage"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements com.ss.ugc.live.b.a.c.g {
        public static final g a = new g();

        g() {
        }

        public final void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        }
    }

    private final List<Function1<String, String>> h() {
        return (List) ZeusTransformUtils.preCheckCast(this.j.a(), List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<FollowPair> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public final void a(FollowPair followPair) {
            LiveLynxComponent.this.a(followPair);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends m implements Function1<String, ab> {
        k() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            l.d(str, "it");
            LiveLynxComponent.this.f.updateData(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x01ff A[Catch: all -> 0x0282, TryCatch #0 {all -> 0x0282, blocks: (B:20:0x0184, B:21:0x019d, B:24:0x01a5, B:26:0x01b8, B:28:0x01c3, B:32:0x01d6, B:33:0x01ea, B:35:0x01ff, B:36:0x0201, B:42:0x021b, B:43:0x0267, B:45:0x026d, B:47:0x027d, B:58:0x0213, B:59:0x0216, B:60:0x0219, B:62:0x01db), top: B:19:0x0184 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x026d A[Catch: all -> 0x0282, LOOP:1: B:43:0x0267->B:45:0x026d, LOOP_END, TryCatch #0 {all -> 0x0282, blocks: (B:20:0x0184, B:21:0x019d, B:24:0x01a5, B:26:0x01b8, B:28:0x01c3, B:32:0x01d6, B:33:0x01ea, B:35:0x01ff, B:36:0x0201, B:42:0x021b, B:43:0x0267, B:45:0x026d, B:47:0x027d, B:58:0x0213, B:59:0x0216, B:60:0x0219, B:62:0x01db), top: B:19:0x0184 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0219 A[Catch: all -> 0x0282, TryCatch #0 {all -> 0x0282, blocks: (B:20:0x0184, B:21:0x019d, B:24:0x01a5, B:26:0x01b8, B:28:0x01c3, B:32:0x01d6, B:33:0x01ea, B:35:0x01ff, B:36:0x0201, B:42:0x021b, B:43:0x0267, B:45:0x026d, B:47:0x027d, B:58:0x0213, B:59:0x0216, B:60:0x0219, B:62:0x01db), top: B:19:0x0184 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveLynxComponent(android.app.Activity r7, com.bytedance.android.live.b.b r8, java.lang.String r9, java.lang.Integer r10, com.bytedance.android.live.browser.x r11, java.lang.String r12, com.bytedance.android.live.browser.w r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.components.LiveLynxComponent.<init>(android.app.Activity, com.bytedance.android.live.b.b, java.lang.String, java.lang.Integer, com.bytedance.android.live.browser.x, java.lang.String, com.bytedance.android.live.browser.w, boolean):void");
    }

    public /* synthetic */ LiveLynxComponent(Activity activity, com.bytedance.android.live.b.b bVar, String str, Integer num, x xVar, String str2, w wVar, boolean z2, int i2, kotlin.jvm.internal.g gVar) {
        this((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (com.bytedance.android.live.b.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.b.b.class, "com.byted.broadcast.lite") : (com.bytedance.android.live.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.b.b.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? -1 : num, (i2 & 16) != 0 ? x.a : xVar, (i2 & 32) != 0 ? "" : str2, wVar, (i2 & 128) != 0 ? false : z2);
    }

    private final void b(String str) {
        Object f2;
        this.d = str;
        try {
            o.a aVar = kotlin.o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "Uri.parse(value)");
            f2 = kotlin.o.f(parse.getPath());
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            f2 = kotlin.o.f(p.a(th));
        }
        if (kotlin.o.b(f2)) {
            f2 = null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(f2, String.class, "com.byted.broadcast.lite");
        if (str2 == null) {
            str2 = "";
        }
        this.e = str2;
    }

    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002j\u0002`\u00040\u0001H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lkotlin/Function1;", "", "Lcom/bytedance/android/live/lynx/api/RedirectImageUrl;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends m implements Function0<List<Function1<? super String, ? extends String>>> {
        public static final h a = new h();

        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Function1<String, String>> invoke() {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<Handler> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    @Inject
    public final void a(q qVar) {
        q qVar2 = (q) ZeusTransformUtils.wrapperContextForParams(qVar, q.class, "com.byted.broadcast.lite");
        l.d(qVar2, "<set-?>");
        this.a = qVar2;
    }

    @Inject
    public final void a(com.bytedance.android.live.browser.o oVar) {
        com.bytedance.android.live.browser.o oVar2 = (com.bytedance.android.live.browser.o) ZeusTransformUtils.wrapperContextForParams(oVar, com.bytedance.android.live.browser.o.class, "com.byted.broadcast.lite");
        l.d(oVar2, "<set-?>");
        this.b = oVar2;
    }

    @Inject
    public final void a(com.bytedance.android.live.browser.jsbridge.g gVar) {
        this.s = (com.bytedance.android.live.browser.jsbridge.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.live.browser.jsbridge.g.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<String> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return LiveLynxComponent.this.d;
        }
    }

    private final boolean i() {
        com.bytedance.android.live.core.setting.q qVar = com.bytedance.android.live.core.setting.q.a;
        Class cls = Integer.TYPE;
        if (cls == null) {
            l.a();
        }
        return ((Number) ZeusTransformUtils.preCheckCast(qVar.a("TT_APP_SETTING", "lynx_thread_strategy", (Type) ZeusTransformUtils.preCheckCast(cls, Type.class, "com.byted.broadcast.lite"), 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
    }

    /* renamed from: b, reason: from getter */
    public String getD() {
        return this.d;
    }

    @Override // com.bytedance.android.live.lynx.api.ILiveLynxComponent
    public View a() {
        return (View) ZeusTransformUtils.preCheckCast(this.f, View.class, "com.byted.broadcast.lite");
    }

    /* renamed from: d, reason: from getter */
    public com.bytedance.android.live.browser.jsbridge.d getG() {
        return this.g;
    }

    public View c() {
        return (View) ZeusTransformUtils.preCheckCast(this.f, View.class, "com.byted.broadcast.lite");
    }

    public void f() {
        a(this, this.d, null, null, 6, null);
    }

    @Override // com.bytedance.android.live.lynx.api.ILiveLynxComponent
    public void a(String str, Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, IHostAction.BUNDLE_URL);
        a(this, str, map2, null, 4, null);
    }

    public <T> void a(String str, T t) {
        l.d(str, "name");
        l.d(t, "data");
        this.g.a(str, t);
    }

    public void a(String str) {
        l.d(str, IHostAction.BUNDLE_URL);
        a(this, str, null, null, 6, null);
    }

    public <P, R> void a(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
        l.d(str, "name");
        l.d(fVar, "method");
        this.g.a(str, fVar);
    }

    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        l.d(str, "name");
        l.d(bVar2, "provider");
        this.g.a(str, bVar2);
    }

    public void e() {
        Disposable disposable;
        if (this.o.b()) {
            ((Handler) ZeusTransformUtils.preCheckCast(this.o.a(), Handler.class, "com.byted.broadcast.lite")).removeCallbacksAndMessages(null);
        }
        this.i.b();
        this.f.destroy();
        this.g.c();
        if (ba.a() != null) {
            ba.a().b(MessageType.COMMERCE_MESSAGE.getIntType(), this.u);
        }
        Disposable disposable2 = this.k;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.k) != null) {
            disposable.dispose();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a();
        }
        this.y = (w) ZeusTransformUtils.preCheckCast((Object) null, w.class, "com.byted.broadcast.lite");
        if (!this.q.isEmpty()) {
            Iterator<Map.Entry<String, Map<String, String>>> it2 = this.q.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (!((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite")).containsKey("duration")) {
                    ((Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(System.currentTimeMillis() - this.l));
                }
                com.bytedance.android.livesdk.u.h.a().a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, "com.byted.broadcast.lite"), new Object[0]);
            }
            this.q.clear();
        }
    }

    static /* synthetic */ void a(LiveLynxComponent liveLynxComponent, String str, Map map, Map map2, int i2, Object obj) {
        Map<String, ? extends Object> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, ? extends Object> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        if ((i2 & 2) != 0) {
            map3 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, "com.byted.broadcast.lite");
        }
        if ((i2 & 4) != 0) {
            map4 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, "com.byted.broadcast.lite");
        }
        liveLynxComponent.a(str, map3, map4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0150, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(java.lang.String r13, java.util.Map<java.lang.String, ? extends java.lang.Object> r14, java.util.Map<java.lang.String, ? extends java.lang.Object> r15) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.components.LiveLynxComponent.a(java.lang.String, java.util.Map, java.util.Map):void");
    }

    @Override // com.bytedance.android.live.lynx.api.ILiveLynxComponent
    public void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        a(map2, false, (String) null);
    }

    @Override // com.bytedance.android.live.lynx.api.ILiveLynxComponent
    public void a(Map<String, ? extends Object> map, boolean z2, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        if (z2) {
            TemplateData a2 = TemplateData.a(map2);
            l.b(a2, "TemplateData.fromMap(data)");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || n.a(charSequence))) {
                a2.b(str);
            }
            com.bytedance.android.live.lynx.a aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.lynx.c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                aVar.a(a2);
            }
            this.f.updateData(a2);
            return;
        }
        this.f.updateData(map2);
    }

    private final void a(byte[] bArr, String str, Map<String, ? extends Object> map) {
        Map<String, Object> a2;
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        if (map2 != null) {
            this.i.a().putAll(map2);
            a2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            a2.putAll(map2);
            a2.putAll(this.i.a());
        } else {
            a2 = this.i.a();
        }
        LynxView lynxView = this.f;
        Object obj = a2.get("__globalProps");
        if (!ZeusTransformUtils.instanceOf(obj, Map.class)) {
            obj = null;
        }
        lynxView.setGlobalProps((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite"));
        if (bArr != null) {
            this.f.renderTemplateWithBaseUrl(bArr, a2, str);
        } else {
            this.f.renderTemplateUrl(str, a2);
        }
        com.bytedance.android.live.core.b.a.c("chh_lynx", "renderTemplate() called with: template = " + bArr + ", url = " + str + ", cost:" + (System.currentTimeMillis() - currentTimeMillis));
    }

    private final void j() {
        this.k = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().m().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(f.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FollowPair followPair) {
        if (followPair == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", "follow");
            jSONObject2.put("user_id", followPair.getUserId().toString());
            String secUserId = followPair.getSecUserId();
            jSONObject2.put("sec_user_id", secUserId != null ? secUserId.toString() : null);
            jSONObject2.put("follow_status", followPair.getFollowStatus());
            jSONObject.put("args", jSONObject2);
            a("H5_userStatusChange", (String) jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"com/bytedance/android/live/lynx/components/LiveLynxComponent$registerLynxDefaultJSB$1", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/google/gson/JsonObject;", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends com.bytedance.ies.web.jsbridge2.f<JsonObject, Object> {
        i() {
        }

        public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            return a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
        }

        public Object a(JsonObject jsonObject, com.bytedance.ies.web.jsbridge2.g gVar) {
            l.d(jsonObject, "params");
            l.d(gVar, "context");
            JsonElement jsonElement = jsonObject.get("eventName");
            if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                l.b(asJsonPrimitive, "event.asJsonPrimitive");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(asJsonPrimitive.getAsString(), CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || n.a(charSequence))) {
                    String asString = jsonElement.getAsString();
                    JsonElement jsonElement2 = jsonObject.get("params");
                    Map map = LiveLynxComponent.this.q;
                    l.b(asString, "eventName");
                    Map map2 = (Map) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson(jsonElement2, new a().getType()), Map.class, "com.byted.broadcast.lite");
                    if (map2 == null) {
                        map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                    }
                    map.put(asString, map2);
                }
            }
            return null;
        }

        /* compiled from: LiveLynxComponent.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/components/LiveLynxComponent$registerLynxDefaultJSB$1$invoke$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.components.a$i$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends TypeToken<Map<String, String>> {
            a() {
            }
        }
    }

    private final void k() {
        com.bytedance.android.live.browser.jsbridge.g gVar = this.s;
        if (gVar != null) {
            gVar.a(getG());
        }
        getG().a("lynxReleaseSendLog", (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(new i(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"com/bytedance/android/live/lynx/components/LiveLynxComponent$registerLynxUpdateCandidateCountJSB$1", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/google/gson/JsonObject;", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends com.bytedance.ies.web.jsbridge2.f<JsonObject, Object> {
        j() {
        }

        public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            return a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
        }

        public Object a(JsonObject jsonObject, com.bytedance.ies.web.jsbridge2.g gVar) {
            l.d(jsonObject, "params");
            l.d(gVar, "context");
            JsonElement jsonElement = jsonObject.get("enableMsgMonitor");
            l.b(jsonElement, "params.get(\"enableMsgMonitor\")");
            if (jsonElement.getAsInt() != 1) {
                return null;
            }
            ba.a().a(MessageType.COMMERCE_MESSAGE.getIntType(), LiveLynxComponent.this.u);
            return null;
        }
    }

    private final void l() {
        getG().a("monitorCommerceLotteryNumMsg", (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(new j(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
    }

    public final void a(LynxLifecycleCallback lynxLifecycleCallback) {
        l.d(lynxLifecycleCallback, "callback");
        this.p.add(lynxLifecycleCallback);
    }

    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u00020\u00078BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LiveLynxComponent$Companion;", "", "()V", "TAG", "", "WEBCAST_NATIVE_LYNX", "autoIncrementId", "", "getAutoIncrementId", "()I", "setAutoIncrementId", "(I)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int a() {
            int i = LiveLynxComponent.z;
            LiveLynxComponent.z = i + 1;
            return i;
        }
    }

    /* compiled from: LiveLynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0096\u0004\u0018\u00002\u00020\u0001B'\u0012 \u0010\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004j\u0002`\u00060\u0003¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u0012\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0016\u001a\u00020\tH\u0016J\u0012\u0010\u0017\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016R(\u0010\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004j\u0002`\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LiveLynxComponent$LiveLynxClient;", "Lcom/lynx/tasm/LynxViewClient;", "redirectImageUrls", "", "Lkotlin/Function1;", "", "Lcom/bytedance/android/live/lynx/api/RedirectImageUrl;", "(Lcom/bytedance/android/live/lynx/components/LiveLynxComponent;Ljava/util/List;)V", "onFirstLoadPerfReady", "", "metric", "Lcom/lynx/tasm/LynxPerfMetric;", "onFirstScreen", "onLoadFailed", "message", "onLoadSuccess", "onPageStart", IHostAction.BUNDLE_URL, "onReceivedError", "error", "Lcom/lynx/tasm/LynxError;", "info", "onRuntimeReady", "onUpdatePerfReady", "shouldRedirectImageUrl", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class b extends com.lynx.tasm.n {
        final /* synthetic */ LiveLynxComponent a;
        private final List<Function1<String, String>> b;

        public b(LiveLynxComponent liveLynxComponent, List<? extends Function1<? super String, String>> list) {
            List<Function1<String, String>> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "redirectImageUrls");
            this.a = liveLynxComponent;
            this.b = list2;
        }

        public void a(String str) {
            super.a(str);
            this.a.l = System.currentTimeMillis();
            w wVar = this.a.y;
            if (wVar != null) {
                wVar.b((View) ZeusTransformUtils.preCheckCast(this.a.f, View.class, "com.byted.broadcast.lite"), str);
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(this.a.f, str);
            }
        }

        public void b(String str) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).c(this.a.f, str);
            }
            w wVar = this.a.y;
            if (wVar != null) {
                wVar.a();
            }
            w wVar2 = this.a.y;
            if (wVar2 != null) {
                wVar2.a((View) ZeusTransformUtils.preCheckCast(this.a.f, View.class, "com.byted.broadcast.lite"), str);
            }
        }

        public void c() {
            super.c();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b(this.a.f);
            }
            if (l.a(Looper.getMainLooper(), Looper.myLooper())) {
                w wVar = this.a.y;
                if (wVar != null) {
                    wVar.c((View) ZeusTransformUtils.preCheckCast(this.a.f, View.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            ((Handler) ZeusTransformUtils.preCheckCast(this.a.o.a(), Handler.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: LiveLynxComponent.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.lynx.components.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                w wVar = b.this.a.y;
                if (wVar != null) {
                    wVar.c((View) ZeusTransformUtils.preCheckCast(b.this.a.f, View.class, "com.byted.broadcast.lite"));
                }
            }
        }

        public void a() {
            super.a();
            w wVar = this.a.y;
            if (wVar != null) {
                wVar.b((View) ZeusTransformUtils.preCheckCast(this.a.f, View.class, "com.byted.broadcast.lite"));
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).c(this.a.f);
            }
        }

        public void b() {
            super.b();
            w wVar = this.a.y;
            if (wVar != null) {
                wVar.a((View) ZeusTransformUtils.preCheckCast(this.a.f, View.class, "com.byted.broadcast.lite"));
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).d(this.a.f);
            }
        }

        public void a(LynxPerfMetric lynxPerfMetric) {
            super.a(lynxPerfMetric);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(this.a.f, lynxPerfMetric);
            }
            com.bytedance.android.live.core.b.a.b("chh_lynx", "onFirstLoadPerfReady() called with: metric = " + lynxPerfMetric);
            this.a.a("perf", (String) ak.a(new kotlin.n[]{t.a("perfBaseTimeStamp", String.valueOf(System.currentTimeMillis())), t.a("perf", lynxPerfMetric)}));
        }

        public void b(LynxPerfMetric lynxPerfMetric) {
            super.b(lynxPerfMetric);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b(this.a.f, lynxPerfMetric);
            }
        }

        public void d(String str) {
            super.d(str);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b(this.a.f, str);
            }
            w wVar = this.a.y;
            if (wVar != null) {
                wVar.c((View) ZeusTransformUtils.preCheckCast(this.a.f, View.class, "com.byted.broadcast.lite"), str);
            }
        }

        public void a(com.lynx.tasm.j jVar) {
            super.a(jVar);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.p, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(this.a.f, jVar);
            }
        }

        public String c(String str) {
            int i;
            Object obj;
            Iterator<Function1<String, String>> it = this.b.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(((Function1) ZeusTransformUtils.preCheckCast(it.next(), Function1.class, "com.byted.broadcast.lite")).invoke(str), String.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return str2;
                }
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            boolean z = true;
            if (!(charSequence == null || n.a(charSequence))) {
                String str3 = null;
                if (!n.b(str, "data:image", false, 2, (Object) null)) {
                    if (n.b(str, "app://", false, 2, (Object) null)) {
                        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                        String substring = str.substring(6);
                        l.c(substring, "(this as java.lang.String).substring(startIndex)");
                        return "res:///" + substring;
                    }
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && com.bytedance.android.livesdk.r.b.a.a((WebView) null, str) != null) {
                        int i2 = -1;
                        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.t, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                i = i2;
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            i = (str != null ? Integer.valueOf(n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), 0, false, 6, (Object) null)) : null).intValue();
                            if (i > 0) {
                                break;
                            }
                            i2 = i;
                        }
                        String str4 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
                        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite");
                        if (charSequence2 != null && !n.a(charSequence2)) {
                            z = false;
                        }
                        if (!z) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("file://");
                            IService a2 = com.bytedance.android.live.m.e.a(IHostWebView.class);
                            l.b(a2, "ServiceManager.getServic…IHostWebView::class.java)");
                            sb.append(((IHostWebView) ZeusTransformUtils.preCheckCast(a2, IHostWebView.class, "com.byted.broadcast.lite")).getOfflineCacheDir());
                            sb.append('/');
                            if (str != null) {
                                int length = i + str4.length();
                                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                                str3 = str.substring(length);
                                l.c(str3, "(this as java.lang.String).substring(startIndex)");
                            }
                            sb.append(str3);
                            String sb2 = sb.toString();
                            try {
                                o.a aVar = kotlin.o.a;
                                if (new File(URI.create(sb2)).exists()) {
                                    return sb2;
                                }
                                kotlin.o.f(ab.a);
                            } catch (Throwable th) {
                                o.a aVar2 = kotlin.o.a;
                                kotlin.o.f(p.a(th));
                            }
                        }
                    }
                    return super.c(str);
                }
            }
            return super.c(str);
        }
    }

    private final com.ss.ugc.live.b.a.c.g m() {
        return (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(g.a, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite");
    }

    private final JsonObject c(String str) {
        JsonObject jsonObject = new JsonObject();
        try {
            o.a aVar = kotlin.o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "this");
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            l.b(queryParameterNames, "this.queryParameterNames");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(queryParameterNames, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                jsonObject.addProperty(str2, parse.getQueryParameter(str2));
            }
            kotlin.o.f(parse);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            kotlin.o.f(p.a(th));
        }
        return jsonObject;
    }

    private final void d(String str) {
        Activity activity = this.m;
        if (activity == null) {
            throw new u("null cannot be cast to non-null type android.content.Context");
        }
        com.bytedance.android.live.browser.g.a a2 = com.bytedance.android.live.browser.g.b.a((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), this.n, false, str);
        this.r = a2;
        if (a2 != null) {
            a2.i(this.h);
        }
        com.bytedance.android.live.browser.g.a aVar = this.r;
        if (aVar != null) {
            LynxEnv e2 = LynxEnv.e();
            l.b(e2, "LynxEnv.inst()");
            String y = e2.y();
            l.b(y, "LynxEnv.inst().lynxVersion");
            aVar.k(y);
        }
        com.bytedance.android.live.browser.g.a aVar2 = this.r;
        if (aVar2 != null) {
            aVar2.b(this.v);
        }
        this.i.a(this.r);
    }

    private final kotlin.n<LynxMonitor.b, kotlin.n<Integer, Integer>> a(byte[] bArr) {
        if (bArr.length == 0) {
            return t.a(LynxMonitor.b.EMPTY_FILE, (Object) null);
        }
        int b2 = bArr.length < 4 ? -1 : b(bArr);
        if (b2 != bArr.length) {
            return t.a(LynxMonitor.b.BROKEN_FILE, t.a(Integer.valueOf(b2), Integer.valueOf(bArr.length)));
        }
        return t.a(LynxMonitor.b.VERIFY_SUCCEED, (Object) null);
    }

    private final int b(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }
}

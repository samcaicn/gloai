package com.bytedance.android.live.lynx;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.browser.r;
import com.bytedance.android.live.browser.w;
import com.bytedance.android.live.browser.x;
import com.bytedance.android.live.lynx.api.ILiveLynxComponent;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.lynx.components.LiveLynxComponent;
import com.bytedance.android.live.lynx.components.LiveLynxFragment;
import com.bytedance.android.live.lynx.components.LynxViewTemplateFetcher;
import com.bytedance.android.live.lynx.host.HostDefaultTemplateProvider;
import com.bytedance.android.live.lynx.monitor.LynxMonitor;
import com.bytedance.android.live.lynx.monitor.hostmonitor.HostLynxMonitorHelper;
import com.bytedance.android.live.lynx.open.OpenLynxComponent;
import com.bytedance.android.live.lynx.ui.LiveLynxBehaviorProvider;
import com.bytedance.android.live.lynx.widget.LynxTestWidget;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.xelement.XElementConfigLite;
import com.bytedance.ies.xelement.XElementInitializerLite;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;

/* compiled from: LynxService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J!\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0082\bJC\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010\u001fJ;\u0010\u0015\u001a\u00020 2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010\"JC\u0010#\u001a\u0004\u0018\u00010\u00112\u0006\u0010$\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010&J\"\u0010'\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J$\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010.\u001a\u00020/2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u00100\u001a\n\u0012\u0004\u0012\u0002H2\u0018\u000101\"\b\b\u0000\u00102*\u000203H\u0016J\u0016\u00104\u001a\b\u0012\u0004\u0012\u000206052\u0006\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020\bH\u0016J\b\u0010:\u001a\u00020\u000fH\u0016J*\u0010;\u001a\u0004\u0018\u00010<2\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010<0>2\b\u0010?\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010@\u001a\u00020\b2\b\u0010A\u001a\u0004\u0018\u00010\u0004H\u0016J2\u0010B\u001a\u00020\b2\u0006\u00107\u001a\u0002082\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u00192\b\u0010E\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u000fH\u0016J\u0010\u0010H\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010I\u001a\u00020\b2\u0006\u00107\u001a\u0002082\u0006\u0010=\u001a\u00020<2\u0006\u0010J\u001a\u00020\u000fH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006K"}, d2 = {"Lcom/bytedance/android/live/lynx/LynxService;", "Lcom/bytedance/android/live/browser/ILynxService;", "()V", "lynxVersion", "", "getLynxVersion", "()Ljava/lang/String;", "addHybridDebugTool", "", "context", "Landroid/content/Context;", "viewGroup", "Landroid/view/ViewGroup;", IHostAction.BUNDLE_URL, "isLynx", "", "catchingCreate", "Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "path", "creation", "Lkotlin/Function0;", "create", "activity", "Landroid/app/Activity;", "presetWidth", "", "threadStrategy", "Lcom/bytedance/android/live/browser/LynxThreadStrategy;", "oriScheme", "lynxCallback", "Lcom/bytedance/android/live/browser/LynxCallback;", "(Landroid/app/Activity;Ljava/lang/Integer;Ljava/lang/String;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Ljava/lang/String;Lcom/bytedance/android/live/browser/LynxCallback;)Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "Lcom/bytedance/android/live/lynx/api/IOpenLynxComponent;", "resPrefix", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Lcom/bytedance/android/live/browser/LynxCallback;Ljava/lang/String;)Lcom/bytedance/android/live/lynx/api/IOpenLynxComponent;", "createAndLoad", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "(Lcom/bytedance/android/live/container/ILiveHybridContainer;Ljava/lang/String;Ljava/lang/Integer;Lcom/bytedance/android/live/browser/LynxThreadStrategy;Ljava/lang/String;Lcom/bytedance/android/live/browser/LynxCallback;)Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "createHybrideCard", "uri", "Landroid/net/Uri;", "commonLifecycle", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "createLynxFragment", "Landroidx/fragment/app/Fragment;", "bundle", "Landroid/os/Bundle;", "createTestWidgetClass", "Ljava/lang/Class;", "T", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "getJsbMonitors", "", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "lynxView", "Landroid/view/View;", "initLynxConfig", "isEnableDevtoolDebug", "map2TemplateData", "", "data", "", "markStateName", "prepareRemoteDebug", "result", "reportLynxFetchJsbError", "method", "statusCode", "errorMessage", "setEnableDevtoolDebug", "enableDevtool", "tryInitEnvIfNeeded", "updateData", "markReadonly", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxService implements r {
    public void a(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
    }

    /* compiled from: LynxService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/xelement/video/base/DeclarativeVideoPlayBoxViewBaseImpl;", "it", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<Context, DeclarativeVideoPlayBoxViewBaseImpl> {
        public static final b a = new b();

        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite"));
        }

        public final DeclarativeVideoPlayBoxViewBaseImpl a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "it");
            return new DeclarativeVideoPlayBoxViewBaseImpl(context2);
        }
    }

    public String a() {
        LynxEnv e2 = LynxEnv.e();
        l.b(e2, "LynxEnv.inst()");
        String y = e2.y();
        l.b(y, "LynxEnv.inst().lynxVersion");
        return y;
    }

    public <T extends LiveRecyclableWidget> Class<T> b() {
        return LynxTestWidget.class;
    }

    public Fragment a(Context context, Bundle bundle, w wVar) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(bundle, "bundle");
        return (Fragment) ZeusTransformUtils.preCheckCast(LiveLynxFragment.A.a(bundle, wVar), Fragment.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.live.lynx.api.ILiveLynxComponent a(android.app.Activity r16, java.lang.Integer r17, java.lang.String r18, com.bytedance.android.live.browser.x r19, java.lang.String r20, com.bytedance.android.live.browser.w r21) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.LynxService.a(android.app.Activity, java.lang.Integer, java.lang.String, com.bytedance.android.live.browser.x, java.lang.String, com.bytedance.android.live.browser.w):com.bytedance.android.live.lynx.a.a");
    }

    public IOpenLynxComponent a(Context context, Integer num, x xVar, w wVar, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(xVar, "threadStrategy");
        return (IOpenLynxComponent) ZeusTransformUtils.preCheckCast(new OpenLynxComponent(context2, num, xVar, wVar, str), IOpenLynxComponent.class, "com.byted.broadcast.lite");
    }

    public ILiveLynxComponent a(com.bytedance.android.live.b.b bVar, String str, Integer num, x xVar, String str2, w wVar) {
        Object f2;
        Object f3;
        com.bytedance.android.live.b.b bVar2 = (com.bytedance.android.live.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.b.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "container");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(xVar, "threadStrategy");
        l.d(str2, "oriScheme");
        try {
            o.a aVar = o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "Uri.parse(url)");
            f2 = o.f(parse.getPath());
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f2 = o.f(p.a(th));
        }
        if (o.b(f2)) {
            f2 = null;
        }
        String str3 = (String) ZeusTransformUtils.preCheckCast(f2, String.class, "com.byted.broadcast.lite");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        try {
            o.a aVar3 = o.a;
        } catch (Throwable th2) {
            o.a aVar4 = o.a;
            f3 = o.f(p.a(th2));
        }
        if (((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).checkLynxPlugin()) {
            com.bytedance.android.live.core.b.a.c("LynxService", "lynx version: 2.4.0-rc.2.5-bugfix");
            f3 = o.f((ILiveLynxComponent) ZeusTransformUtils.preCheckCast(new LiveLynxComponent((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(bVar2.h(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), bVar2, str, num, xVar, str2, wVar, true), ILiveLynxComponent.class, "com.byted.broadcast.lite"));
            Throwable c2 = o.c(f3);
            if (c2 != null) {
                LynxMonitor.a(LynxMonitor.a, !LynxEnv.e().k() ? LynxMonitor.a.INIT_FAILED : LynxMonitor.a.UNKNOWN, com.bytedance.android.live.lynx.e.a(c2), null, 0, 12, null);
            }
            return (ILiveLynxComponent) ZeusTransformUtils.preCheckCast(o.b(f3) ? null : f3, ILiveLynxComponent.class, "com.byted.broadcast.lite");
        }
        LynxMonitor.b(LynxMonitor.a, LynxMonitor.a.PLUGIN_NOT_INSTALLED, "", str4, 0, 8, null);
        return null;
    }

    public boolean c() {
        com.bytedance.android.live.lynx.a aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.lynx.c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            return aVar.b();
        }
        LynxEnv e2 = LynxEnv.e();
        l.b(e2, "LynxEnv.inst()");
        return e2.t();
    }

    public void a(boolean z) {
        com.bytedance.android.live.lynx.a aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.lynx.c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.a(z);
            return;
        }
        LynxEnv e2 = LynxEnv.e();
        l.b(e2, "LynxEnv.inst()");
        e2.i(z);
    }

    public void a(Context context, ViewGroup viewGroup, String str, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(viewGroup, "viewGroup");
        l.d(str, IHostAction.BUNDLE_URL);
        com.bytedance.android.live.browser.b.a.a(com.bytedance.android.live.browser.b.a.a, context2, viewGroup, str, z, (String) null, 16, (Object) null);
    }

    public void a(View view, Object obj, boolean z) {
        com.bytedance.android.live.lynx.a aVar;
        l.d(view, "lynxView");
        l.d(obj, "data");
        if (ZeusTransformUtils.instanceOf(view, LynxView.class)) {
            if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                ((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, "com.byted.broadcast.lite")).updateData((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(obj, TemplateData.class)) {
                if (z && (aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.lynx.c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite")) != null) {
                    aVar.a((TemplateData) ZeusTransformUtils.preCheckCast(obj, TemplateData.class, "com.byted.broadcast.lite"));
                }
                ((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, "com.byted.broadcast.lite")).updateData((TemplateData) ZeusTransformUtils.preCheckCast(obj, TemplateData.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public Object a(Map<String, ? extends Object> map, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        if (!((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).checkLynxPlugin()) {
            return null;
        }
        TemplateData a2 = TemplateData.a(map2);
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || n.a(charSequence))) {
            a2.b(str);
        }
        return a2;
    }

    /* compiled from: LynxService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/live/lynx/LynxService$initLynxConfig$1", "Lcom/bytedance/android/annie/service/prefetch/lynx/ILynxOperationService;", "map2TemplateData", "", "data", "", "", "markStateName", "updateData", "", "lynxView", "Landroid/view/View;", "markReadonly", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements com.bytedance.android.annie.service.l.a.d {
        a() {
        }

        public Object a(Map<String, ? extends Object> map, String str) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(map2, "data");
            if (!((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).checkLynxPlugin()) {
                return null;
            }
            TemplateData a = TemplateData.a(map2);
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || n.a(charSequence))) {
                a.b(str);
            }
            return a;
        }

        public void a(View view, Object obj, boolean z) {
            com.bytedance.android.live.lynx.a aVar;
            l.d(view, "lynxView");
            l.d(obj, "data");
            if (ZeusTransformUtils.instanceOf(view, LynxView.class)) {
                if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                    ((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, "com.byted.broadcast.lite")).updateData((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite"));
                } else if (ZeusTransformUtils.instanceOf(obj, TemplateData.class)) {
                    if (z && (aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.lynx.c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite")) != null) {
                        aVar.a((TemplateData) ZeusTransformUtils.preCheckCast(obj, TemplateData.class, "com.byted.broadcast.lite"));
                    }
                    ((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, "com.byted.broadcast.lite")).updateData((TemplateData) ZeusTransformUtils.preCheckCast(obj, TemplateData.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    public void d() {
        com.bytedance.android.annie.c.c.a(com.bytedance.android.annie.service.l.a.d.class, (com.bytedance.android.annie.service.b) ZeusTransformUtils.preCheckCast(new a(), com.bytedance.android.annie.service.b.class, "com.byted.broadcast.lite"));
        com.bytedance.android.annie.lynx.a.a aVar = new com.bytedance.android.annie.lynx.a.a();
        aVar.a((com.bytedance.android.annie.lynx.d.a) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.android.annie.lynx.d.a.class, "com.byted.broadcast.lite"));
        aVar.a((com.bytedance.android.annie.lynx.a.c) ZeusTransformUtils.preCheckCast(new d(), com.bytedance.android.annie.lynx.a.c.class, "com.byted.broadcast.lite"));
        aVar.a((com.bytedance.android.annie.lynx.a.b) ZeusTransformUtils.preCheckCast(new e(), com.bytedance.android.annie.lynx.a.b.class, "com.byted.broadcast.lite"));
        aVar.a((com.bytedance.android.annie.lynx.d.c) ZeusTransformUtils.preCheckCast(new f(), com.bytedance.android.annie.lynx.d.c.class, "com.byted.broadcast.lite"));
        aVar.a((com.bytedance.android.annie.lynx.d.b) ZeusTransformUtils.preCheckCast(new g(), com.bytedance.android.annie.lynx.d.b.class, "com.byted.broadcast.lite"));
        XElementInitializerLite.Companion.a().setConfig(new XElementConfigLite.a().a((Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, "com.byted.broadcast.lite")).a());
        com.bytedance.android.annie.lynx.a.b.a(aVar);
    }

    /* compiled from: LynxService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/lynx/LynxService$initLynxConfig$lynxConfig$1$1", "Lcom/bytedance/android/annie/lynx/service/AnnieBehaviorProvider;", "provide", "", "Lcom/lynx/tasm/behavior/Behavior;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.annie.lynx.d.a {
        c() {
        }

        public List<com.lynx.tasm.behavior.a> a() {
            return LiveLynxBehaviorProvider.a.a();
        }
    }

    /* compiled from: LynxService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/LynxService$initLynxConfig$lynxConfig$1$2", "Lcom/bytedance/android/annie/lynx/config/LynxInitialize;", "init", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements com.bytedance.android.annie.lynx.a.c {
        d() {
        }

        public void a() {
            ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).initLynxEnv();
        }
    }

    /* compiled from: LynxService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JC\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/bytedance/android/live/lynx/LynxService$initLynxConfig$lynxConfig$1$3", "Lcom/bytedance/android/annie/lynx/config/LynxGroupProvider;", "provide", "Lcom/lynx/tasm/LynxGroup;", "name", "", "preloadJSPaths", "", "useProviderJsEnv", "", "enableCanvas", "enableDynamicV8", "(Ljava/lang/String;[Ljava/lang/String;ZZZ)Lcom/lynx/tasm/LynxGroup;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements com.bytedance.android.annie.lynx.a.b {
        e() {
        }

        public com.lynx.tasm.l a(String str, String[] strArr, boolean z, boolean z2, boolean z3) {
            com.bytedance.android.live.lynx.a aVar = (com.bytedance.android.live.lynx.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.lynx.c.a(com.bytedance.android.live.lynx.a.class), com.bytedance.android.live.lynx.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                return aVar.a(str, strArr, z, z2);
            }
            return null;
        }
    }

    /* compiled from: LynxService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/LynxService$initLynxConfig$lynxConfig$1$4", "Lcom/bytedance/android/annie/lynx/service/AnnieTemplateProvider;", "provide", "Lcom/lynx/tasm/provider/AbsTemplateProvider;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements com.bytedance.android.annie.lynx.d.c {
        f() {
        }

        public com.lynx.tasm.provider.a a() {
            return (com.lynx.tasm.provider.a) ZeusTransformUtils.preCheckCast(HostDefaultTemplateProvider.a, com.lynx.tasm.provider.a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LynxService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/lynx/LynxService$initLynxConfig$lynxConfig$1$5", "Lcom/bytedance/android/annie/lynx/service/AnnieTemplateFetcherProvider;", "provide", "Lcom/lynx/tasm/component/DynamicComponentFetcher;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements com.bytedance.android.annie.lynx.d.b {
        g() {
        }

        public com.lynx.tasm.component.a a() {
            return (com.lynx.tasm.component.a) ZeusTransformUtils.preCheckCast(new LynxViewTemplateFetcher(), com.lynx.tasm.component.a.class, "com.byted.broadcast.lite");
        }
    }

    public void a(View view, String str, String str2, int i, String str3) {
        l.d(view, "lynxView");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "method");
        if (((LynxView) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(view, LynxView.class) ? null : view, LynxView.class, "com.byted.broadcast.lite")) != null) {
            HostLynxMonitorHelper.a.a().a((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, "com.byted.broadcast.lite"), str, str2, i, str3);
        }
    }

    public void a(String str) {
        String decode = Uri.decode(str);
        LynxDevtoolGlobalHelper lynxDevtoolGlobalHelper = LynxDevtoolGlobalHelper.getInstance();
        l.b(lynxDevtoolGlobalHelper, "LynxDevtoolGlobalHelper.getInstance()");
        if (lynxDevtoolGlobalHelper.shouldPrepareRemoteDebug(decode)) {
            lynxDevtoolGlobalHelper.prepareRemoteDebug(decode);
        }
    }
}

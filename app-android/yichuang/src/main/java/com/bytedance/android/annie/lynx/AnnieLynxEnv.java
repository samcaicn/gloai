package com.bytedance.android.annie.lynx;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.b;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.lynx.config.LynxConfig;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.GlobalPropsParams;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.android.annie.service.monitor.ComponentMonitorProvider;
import com.bytedance.android.annie.service.monitor.MonitorInjectHelper;
import com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.web.jsbridge2.s;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieLynxEnv.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/annie/lynx/AnnieLynxEnv;", "", "()V", "LAST_LYNX_URL", "", "LYNX_SDK_VERSION", "isInit", "", "isInit$annie_lynx_release", "()Z", "setInit$annie_lynx_release", "(Z)V", "lastLynxUrl", "getLastLynxUrl", "()Ljava/lang/String;", "setLastLynxUrl", "(Ljava/lang/String;)V", "lynxConfig", "Lcom/bytedance/android/annie/lynx/config/LynxConfig;", "getLynxConfig$annie_lynx_release", "()Lcom/bytedance/android/annie/lynx/config/LynxConfig;", "setLynxConfig$annie_lynx_release", "(Lcom/bytedance/android/annie/lynx/config/LynxConfig;)V", "init", "", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieLynxEnv {

    /* renamed from: a, reason: collision with root package name */
    public static LynxConfig f1633a;

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f1635c;

    /* renamed from: b, reason: collision with root package name */
    public static final AnnieLynxEnv f1634b = new AnnieLynxEnv();
    private static String d = "";

    /* compiled from: AnnieLynxEnv.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "", "it", "Lcom/bytedance/crash/CrashType;", "kotlin.jvm.PlatformType", "getUserData"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements AttachUserData {

        /* renamed from: a, reason: collision with root package name */
        public static final c f1640a = new c();

        c() {
        }
    }

    /* compiled from: AnnieLynxEnv.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\b2\u000e\u0010\t\u001a\n \u0004*\u0004\u0018\u00010\n0\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/lynx/LynxComponent;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "cardParamVo", "Lcom/bytedance/android/annie/scheme/vo/CardParamVo;", "baseLifecycle", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "annieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "createComponent"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1639a = new a();

        a() {
        }

        @Override // com.bytedance.android.annie.card.b.a
        public /* synthetic */ IHybridComponent createComponent(Context context, CardParamVo cardParamVo, IBaseLifecycleCallback iBaseLifecycleCallback, AnnieContext annieContext) {
            return (IHybridComponent) ZeusTransformUtils.preCheckCast(a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), cardParamVo, (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite"), annieContext), IHybridComponent.class, "com.byted.broadcast.lite");
        }

        public final LynxComponent a(Context context, CardParamVo cardParamVo, IBaseLifecycleCallback iBaseLifecycleCallback, AnnieContext annieContext) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
            l.b(context2, "context");
            l.b(cardParamVo, "cardParamVo");
            l.b(iBaseLifecycleCallback2, "baseLifecycle");
            ComponentMonitorProvider componentMonitorProvider = (ComponentMonitorProvider) ZeusTransformUtils.preCheckCast(new ComponentMonitorProvider() { // from class: com.bytedance.android.annie.lynx.a.a.1
                @Override // com.bytedance.android.annie.service.monitor.ComponentMonitorProvider
                public List<s> a(View view) {
                    l.d(view, "view");
                    List<s> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                    list.addAll((Collection) ZeusTransformUtils.preCheckCast(MonitorInjectHelper.f1728a.b(), Collection.class, "com.byted.broadcast.lite"));
                    list.addAll((Collection) ZeusTransformUtils.preCheckCast(MonitorInjectHelper.f1728a.b(view), Collection.class, "com.byted.broadcast.lite"));
                    return list;
                }

                @Override // com.bytedance.android.annie.service.monitor.ComponentMonitorProvider
                public List<IBaseLifecycleCallback> a() {
                    return MonitorInjectHelper.f1728a.c();
                }
            }, ComponentMonitorProvider.class, "com.byted.broadcast.lite");
            l.b(annieContext, "annieContext");
            return new LynxComponent(context2, cardParamVo, iBaseLifecycleCallback2, componentMonitorProvider, annieContext);
        }
    }

    private AnnieLynxEnv() {
    }

    public final LynxConfig a() {
        LynxConfig lynxConfig = f1633a;
        if (lynxConfig == null) {
            l.c("lynxConfig");
        }
        return lynxConfig;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        d = str;
    }

    public final void a(LynxConfig lynxConfig) {
        l.d(lynxConfig, "lynxConfig");
        if (f1635c) {
            return;
        }
        f1633a = lynxConfig;
        AnnieEnv.f1249c.a(IHybridComponent.b.LYNX, (b.a) ZeusTransformUtils.preCheckCast(a.f1639a, b.a.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IInternalLynxService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new b(), IAnnieService.class, "com.byted.broadcast.lite"));
        try {
            Npth.addAttachUserData((AttachUserData) ZeusTransformUtils.preCheckCast(c.f1640a, AttachUserData.class, "com.byted.broadcast.lite"), CrashType.ALL);
        } catch (Throwable unused) {
            com.bytedance.services.apm.api.a.a("Npth addAttachUserData exception");
        }
        f1635c = true;
    }

    /* compiled from: AnnieLynxEnv.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¨\u0006\u0019"}, d2 = {"com/bytedance/android/annie/lynx/AnnieLynxEnv$init$2", "Lcom/bytedance/android/annie/service/prefetch/lynx/IInternalLynxService;", "createGlobalProps", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "originSchema", "", "url", "containerId", "annieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "isOffline", "", "getLynxVersion", "getTemplateUrl", "view", "Landroid/view/View;", "internalLog", "", "level", "", "tag", NotificationCompat.CATEGORY_MESSAGE, "isLynxView", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements IInternalLynxService {
        b() {
        }

        @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
        public void a(int i, String str, String str2) {
            l.d(str, "tag");
            l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
            LLog.a(i, str, str2);
        }

        @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
        public boolean a(View view) {
            return ZeusTransformUtils.instanceOf(view, LynxView.class);
        }

        @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
        public String b(View view) {
            if (!ZeusTransformUtils.instanceOf(view, LynxView.class)) {
                view = null;
            }
            LynxView lynxView = (LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, "com.byted.broadcast.lite");
            if (lynxView != null) {
                return lynxView.getTemplateUrl();
            }
            return null;
        }

        @Override // com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService
        public GlobalPropsParams a(Context context, String str, String str2, String str3, AnnieContext annieContext, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(str2, "url");
            l.d(str3, "containerId");
            l.d(annieContext, "annieContext");
            return LynxComponent.f1641b.a(context2, str, str2, str3, annieContext, z);
        }
    }
}

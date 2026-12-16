package com.bytedance.android.annie;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.b;
import com.bytedance.android.annie.config.CommonConfig;
import com.bytedance.android.annie.config.CompatConfig;
import com.bytedance.android.annie.config.FlavorConfig;
import com.bytedance.android.annie.config.MonitorConfig;
import com.bytedance.android.annie.config.WebConfig;
import com.bytedance.android.annie.param.GlobalPropsCacheManager;
import com.bytedance.android.annie.param.GlobalPropsParams;
import com.bytedance.android.annie.param.IGlobalPropsExtService;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.android.annie.service.log.AnnieLogDelegate;
import com.bytedance.android.annie.service.params.IHostParamsService;
import com.bytedance.android.annie.service.params.ILiveParamsService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieEnv.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010=\u001a\u00020>2\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0006\u0012\u0004\u0018\u00010\u00010@J,\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010A2\u0006\u0010G\u001a\u00020\"2\b\u0010H\u001a\u0004\u0018\u00010AJ%\u0010I\u001a\u0002HJ\"\b\b\u0000\u0010J*\u00020K2\u000e\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u0002HJ0M¢\u0006\u0002\u0010NJ\"\u0010O\u001a\u00020>2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u0010\u000f\u001a\u00020\u0010J,\u0010O\u001a\u00020>2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u00101\u001a\u000202J\u0006\u0010P\u001a\u00020\"J\u0006\u0010'\u001a\u00020\"J\u0016\u0010Q\u001a\u00020>2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020UJ\u001e\u0010V\u001a\u00020>2\u000e\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020K0M2\u0006\u0010W\u001a\u00020KJ\u000e\u0010X\u001a\u00020>2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010X\u001a\u00020>2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010X\u001a\u00020>2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010X\u001a\u00020>2\u0006\u00107\u001a\u000208R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u001a\u0010*\u001a\u00020\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\u0014\u0010-\u001a\u00020.X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006Y"}, d2 = {"Lcom/bytedance/android/annie/AnnieEnv;", "", "()V", "appContext", "Landroid/app/Application;", "getAppContext", "()Landroid/app/Application;", "setAppContext", "(Landroid/app/Application;)V", "commonConfig", "Lcom/bytedance/android/annie/config/CommonConfig;", "getCommonConfig", "()Lcom/bytedance/android/annie/config/CommonConfig;", "setCommonConfig", "(Lcom/bytedance/android/annie/config/CommonConfig;)V", "compatConfig", "Lcom/bytedance/android/annie/config/CompatConfig;", "getCompatConfig", "()Lcom/bytedance/android/annie/config/CompatConfig;", "setCompatConfig", "(Lcom/bytedance/android/annie/config/CompatConfig;)V", "componentFactory", "Lcom/bytedance/android/annie/card/ComponentFactory;", "getComponentFactory$annie_release", "()Lcom/bytedance/android/annie/card/ComponentFactory;", "setComponentFactory$annie_release", "(Lcom/bytedance/android/annie/card/ComponentFactory;)V", "flavorConfig", "Lcom/bytedance/android/annie/config/FlavorConfig;", "getFlavorConfig", "()Lcom/bytedance/android/annie/config/FlavorConfig;", "setFlavorConfig", "(Lcom/bytedance/android/annie/config/FlavorConfig;)V", "isFlavorInit", "", "isFlavorInit$annie_release", "()Z", "setFlavorInit$annie_release", "(Z)V", "isInit", "isInit$annie_release", "setInit$annie_release", "isLiveInit", "isLiveInit$annie_release", "setLiveInit$annie_release", "logService", "Lcom/bytedance/android/annie/service/log/AnnieLogDelegate;", "getLogService$annie_release", "()Lcom/bytedance/android/annie/service/log/AnnieLogDelegate;", "monitorConfig", "Lcom/bytedance/android/annie/config/MonitorConfig;", "getMonitorConfig", "()Lcom/bytedance/android/annie/config/MonitorConfig;", "setMonitorConfig", "(Lcom/bytedance/android/annie/config/MonitorConfig;)V", "webConfig", "Lcom/bytedance/android/annie/config/WebConfig;", "getWebConfig", "()Lcom/bytedance/android/annie/config/WebConfig;", "setWebConfig", "(Lcom/bytedance/android/annie/config/WebConfig;)V", "addExtGlobalProps", "", "mutableMap", "", "", "getCommonParams", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "originSchema", "checkPermission", "url", "getService", "T", "Lcom/bytedance/android/annie/service/IAnnieService;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/annie/service/IAnnieService;", "init", "isCommonConfigReady", "registerComponent", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "creator", "Lcom/bytedance/android/annie/card/ComponentFactory$ComponentCreator;", "registerService", NotificationCompat.CATEGORY_SERVICE, "update", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieEnv {

    /* renamed from: a, reason: collision with root package name */
    public static volatile CommonConfig f1247a;

    /* renamed from: b, reason: collision with root package name */
    public static com.bytedance.android.annie.card.b f1248b;

    /* renamed from: c, reason: collision with root package name */
    public static final AnnieEnv f1249c = new AnnieEnv();
    private static WebConfig d = new WebConfig();
    private static FlavorConfig e = new FlavorConfig();
    private static CompatConfig f = new CompatConfig();
    private static MonitorConfig g = new MonitorConfig();
    private static final AnnieLogDelegate h = new AnnieLogDelegate();
    private static volatile boolean i;
    private static volatile boolean j;
    private static volatile boolean k;

    private AnnieEnv() {
    }

    public final CommonConfig a() {
        CommonConfig commonConfig = f1247a;
        if (commonConfig == null) {
            l.c("commonConfig");
        }
        return commonConfig;
    }

    public final boolean b() {
        return f1247a != null;
    }

    public final WebConfig c() {
        return d;
    }

    public final FlavorConfig d() {
        return e;
    }

    public final CompatConfig e() {
        return f;
    }

    public final MonitorConfig f() {
        return g;
    }

    public final AnnieLogDelegate g() {
        return h;
    }

    public final boolean h() {
        return i;
    }

    public final com.bytedance.android.annie.card.b i() {
        com.bytedance.android.annie.card.b bVar = f1248b;
        if (bVar == null) {
            l.c("componentFactory");
        }
        return bVar;
    }

    public static /* synthetic */ void a(AnnieEnv annieEnv, CommonConfig commonConfig, WebConfig webConfig, CompatConfig compatConfig, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            webConfig = new WebConfig();
        }
        if ((i2 & 4) != 0) {
            compatConfig = new CompatConfig();
        }
        annieEnv.a(commonConfig, webConfig, compatConfig);
    }

    public final void a(CommonConfig commonConfig, WebConfig webConfig, CompatConfig compatConfig) {
        l.d(commonConfig, "commonConfig");
        l.d(webConfig, "webConfig");
        l.d(compatConfig, "compatConfig");
        a(commonConfig, webConfig, compatConfig, new MonitorConfig());
    }

    public final void a(CommonConfig commonConfig, WebConfig webConfig, CompatConfig compatConfig, MonitorConfig monitorConfig) {
        l.d(commonConfig, "commonConfig");
        l.d(webConfig, "webConfig");
        l.d(compatConfig, "compatConfig");
        l.d(monitorConfig, "monitorConfig");
        if (i) {
            return;
        }
        f1247a = commonConfig;
        d = webConfig;
        f = compatConfig;
        g = monitorConfig;
        f1248b = new com.bytedance.android.annie.card.b();
        i = true;
    }

    public final void update(CompatConfig compatConfig) {
        l.d(compatConfig, "compatConfig");
        if (j) {
            return;
        }
        f = compatConfig;
        j = true;
    }

    public final void update(FlavorConfig flavorConfig) {
        l.d(flavorConfig, "flavorConfig");
        if (k) {
            return;
        }
        e = flavorConfig;
        k = true;
    }

    public final void update(CommonConfig commonConfig) {
        l.d(commonConfig, "commonConfig");
        f1247a = commonConfig;
    }

    public final void update(WebConfig webConfig) {
        l.d(webConfig, "webConfig");
        d = webConfig;
    }

    public final boolean j() {
        return i;
    }

    public final void a(Class<? extends IAnnieService> cls, IAnnieService iAnnieService) {
        IAnnieService iAnnieService2 = (IAnnieService) ZeusTransformUtils.wrapperContextForParams(iAnnieService, IAnnieService.class, "com.byted.broadcast.lite");
        l.d(cls, "clazz");
        l.d(iAnnieService2, NotificationCompat.CATEGORY_SERVICE);
        AnnieServiceCenter.f1689a.a(cls, iAnnieService2);
    }

    public final void a(IHybridComponent.b bVar, b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        l.d(bVar, "type");
        l.d(aVar2, "creator");
        if (i) {
            com.bytedance.android.annie.card.b bVar2 = f1248b;
            if (bVar2 == null) {
                l.c("componentFactory");
            }
            bVar2.a(bVar, aVar2);
        }
    }

    public final <T extends IAnnieService> T a(Class<? extends T> cls) {
        l.d(cls, "clazz");
        return (T) AnnieServiceCenter.f1689a.a(cls);
    }

    public final GlobalPropsParams a(Context context, String str, boolean z, String str2) {
        boolean z2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis();
        GlobalPropsParams a2 = GlobalPropsCacheManager.f1463a.a();
        if (a2 != null) {
            z2 = true;
        } else {
            a2 = new GlobalPropsParams(null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, false, -1, -1, 127, null);
            z2 = false;
        }
        ((IHostParamsService) ZeusTransformUtils.preCheckCast(a(IHostParamsService.class), IHostParamsService.class, "com.byted.broadcast.lite")).a(a2, context2);
        ((ILiveParamsService) ZeusTransformUtils.preCheckCast(a(ILiveParamsService.class), ILiveParamsService.class, "com.byted.broadcast.lite")).a(a2, context2, str, z, str2);
        GlobalPropsCacheManager.f1463a.a(System.currentTimeMillis() - currentTimeMillis, str2, z2);
        return a2;
    }

    public final void a(Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "mutableMap");
        ((IGlobalPropsExtService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IGlobalPropsExtService.class), IGlobalPropsExtService.class, "com.byted.broadcast.lite")).a(map2);
    }
}

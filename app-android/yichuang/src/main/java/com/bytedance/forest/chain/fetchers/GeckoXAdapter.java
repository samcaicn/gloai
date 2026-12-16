package com.bytedance.forest.chain.fetchers;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.model.DynamicType;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.GeckoSource;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.e.k;
import kotlin.e.n;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.ranges.RangesKt;
import kotlin.t;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: GeckoXAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 02\u00020\u0001:\u00010B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rJ(\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u001fJ\u001e\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rJ*\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0#0#2\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0002J\"\u0010$\u001a\u0004\u0018\u00010\r2\u0006\u0010%\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0006\u0010&\u001a\u00020\rJ\u0018\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u0016H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001e\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/bytedance/forest/chain/fetchers/GeckoXAdapter;", "", HotsoonAd.AdType.TYPE_APP, "Landroid/app/Application;", "forestConfig", "Lcom/bytedance/forest/model/ForestConfig;", "(Landroid/app/Application;Lcom/bytedance/forest/model/ForestConfig;)V", "getApp", "()Landroid/app/Application;", "appFileDir", "Ljava/io/File;", "geckoClients", "Ljava/util/HashMap;", "", "Lcom/bytedance/geckox/GeckoClient;", "mStatisticMonitor", "Lcom/bytedance/geckox/statistic/IStatisticMonitor;", "buildChannelOptionParams", "Lcom/bytedance/geckox/OptionCheckUpdateParams;", "request", "Lcom/bytedance/forest/model/Request;", "lazyUpdate", "", "listener", "Lcom/bytedance/geckox/listener/GeckoUpdateListener;", "checkIsExists", "rootDir", "accessKey", Api.KEY_CHANNEL, "checkUpdate", "", "Lcom/bytedance/forest/chain/fetchers/OnUpdateListener;", "getChannelVersion", "", "getCustomParams", "", "getGeckoOfflineDir", "offlineDir", "relativePath", "getGeckoXOfflineRootDirFileWithoutAccessKey", "offlineRootDir", "isRelative", "getNormalGeckoXClient", "initGeckoXMultiClient", "isGeckoCDNAndMergeConfig", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "url", "Companion", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.chain.fetchers.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GeckoXAdapter {
    public static final a a = new a(null);
    private static final List<String> g = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static int h = -1;
    private static final g i = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private File b;
    private final HashMap<String, GeckoClient> c;
    private final IStatisticMonitor d;
    private final Application e;
    private final ForestConfig f;

    /* compiled from: GeckoXAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u0010\u0010\u001c\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005R)\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/forest/chain/fetchers/GeckoXAdapter$Companion;", "", "()V", "CDNMultiVersionCommonParams", "", "", "getCDNMultiVersionCommonParams", "()Ljava/util/Map;", "CDNMultiVersionCommonParams$delegate", "Lkotlin/Lazy;", "TAG", "fallbackCDNMultiVersionDomains", "", "geckoBucketId", "", "addDefaultCDNMultiVersionDomains", "", "domains", "", "canParsed", "", "url", "getGeckoBucketId", "deviceId", "", "(Ljava/lang/Long;)Ljava/lang/Integer;", "getPrefixAsGeckoCDN", "path", "isCDNMultiVersionResource", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.chain.fetchers.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        public final Map<String, String> a() {
            g gVar = GeckoXAdapter.i;
            a aVar = GeckoXAdapter.a;
            return (Map) ZeusTransformUtils.preCheckCast(gVar.a(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a(String str) {
            List<String> list;
            GlobalConfigSettings.CDNMultiVersion cDNMultiVersion;
            GlobalConfigSettings.ResourceMeta resourceMeta;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (charSequence == null || n.a(charSequence)) {
                return false;
            }
            GeckoGlobalManager inst = GeckoGlobalManager.inst();
            l.b(inst, "GeckoGlobalManager.inst()");
            GlobalConfigSettings globalSettings = inst.getGlobalSettings();
            Object obj = null;
            GlobalConfigSettings.CurrentLevelConfig config = (globalSettings == null || (resourceMeta = globalSettings.getResourceMeta()) == null) ? null : resourceMeta.getConfig();
            if (config == null || (cDNMultiVersion = config.getCDNMultiVersion()) == null || (list = cDNMultiVersion.getDomains()) == null) {
                list = GeckoXAdapter.g;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str2 = (String) ZeusTransformUtils.preCheckCast(next, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(str2, "it");
                if (n.c(charSequence2, (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            return obj != null;
        }

        public static /* synthetic */ Integer a(a aVar, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                l = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return aVar.a(l);
        }

        public final Integer a(Long l) {
            if (GeckoXAdapter.h >= 0) {
                return Integer.valueOf(GeckoXAdapter.h);
            }
            if (l == null) {
                GeckoGlobalManager inst = GeckoGlobalManager.inst();
                l.b(inst, "GeckoGlobalManager.inst()");
                GeckoGlobalConfig globalConfig = inst.getGlobalConfig();
                l.b(globalConfig, "GeckoGlobalManager.inst().globalConfig");
                String deviceId = globalConfig.getDeviceId();
                l.b(deviceId, "GeckoGlobalManager.inst().globalConfig.deviceId");
                l = n.d(deviceId);
            }
            if (l == null) {
                return null;
            }
            GeckoXAdapter.h = (int) ((l.longValue() % 100) / 10);
            return Integer.valueOf(GeckoXAdapter.h);
        }

        public final void a(List<String> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(list2, "domains");
            GeckoXAdapter.g.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final String b(String str) {
            l.d(str, "path");
            List b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"/"}, false, 0, 6, (Object) null);
            if (b.isEmpty() || b.size() < 6) {
                return "";
            }
            return '/' + ((String) ZeusTransformUtils.preCheckCast(b.get(1), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + '/' + ((String) ZeusTransformUtils.preCheckCast(b.get(2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + '/' + ((String) ZeusTransformUtils.preCheckCast(b.get(3), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + '/' + ((String) ZeusTransformUtils.preCheckCast(b.get(4), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + '/' + ((String) ZeusTransformUtils.preCheckCast(b.get(5), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public GeckoXAdapter(Application application, ForestConfig forestConfig) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(application2, HotsoonAd.AdType.TYPE_APP);
        l.d(forestConfig, "forestConfig");
        this.e = application2;
        this.f = forestConfig;
        this.c = new HashMap<>();
        this.d = (IStatisticMonitor) ZeusTransformUtils.preCheckCast(d.a, IStatisticMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: GeckoXAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.chain.fetchers.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<Map<String, ? extends String>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, String> invoke() {
            kotlin.n[] nVarArr = new kotlin.n[5];
            GeckoGlobalManager inst = GeckoGlobalManager.inst();
            l.b(inst, "GeckoGlobalManager.inst()");
            GeckoGlobalConfig globalConfig = inst.getGlobalConfig();
            nVarArr[0] = t.a("version_name", globalConfig != null ? globalConfig.getAppVersion() : null);
            nVarArr[1] = t.a("device_platform", "android");
            nVarArr[2] = t.a("os", "android");
            GeckoGlobalManager inst2 = GeckoGlobalManager.inst();
            l.b(inst2, "GeckoGlobalManager.inst()");
            GeckoGlobalConfig globalConfig2 = inst2.getGlobalConfig();
            nVarArr[3] = t.a(Api.KEY_AID, globalConfig2 != null ? String.valueOf(globalConfig2.getAppId()) : null);
            nVarArr[4] = t.a("gecko_bkt", String.valueOf(a.a(GeckoXAdapter.a, null, 1, null)));
            return ak.a(nVarArr);
        }
    }

    /* compiled from: GeckoXAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", Api.KEY_V1, "", "kotlin.jvm.PlatformType", "data", "Lorg/json/JSONObject;", "upload"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.chain.fetchers.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d implements IStatisticMonitor {
        public static final d a = new d();

        d() {
        }

        @Override // com.bytedance.geckox.statistic.IStatisticMonitor
        public final void upload(String str, JSONObject jSONObject) {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || jSONObject == null) {
                return;
            }
            LogUtils.a.b("GeckoXAdapter", "event:" + str + ",data:" + jSONObject);
        }
    }

    public final boolean a(Uri uri, String str, Request request) {
        List<GlobalConfigSettings.PipelineStep> pipeline;
        GlobalConfigSettings.CDNFallBackConfig cdnFallback;
        Map<String, GlobalConfigSettings.ChannelMetaInfo> channels;
        GlobalConfigSettings.ChannelMetaInfo channelMetaInfo;
        l.d(uri, AppConstants.BUNDLE_URI);
        l.d(str, "url");
        l.d(request, "request");
        GeckoGlobalManager inst = GeckoGlobalManager.inst();
        l.b(inst, "GeckoGlobalManager.inst()");
        GlobalConfigSettings globalSettings = inst.getGlobalSettings();
        GlobalConfigSettings.CDNFallBackConfig cDNFallBackConfig = null;
        GlobalConfigSettings.ResourceMeta resourceMeta = globalSettings != null ? globalSettings.getResourceMeta() : null;
        if (resourceMeta == null) {
            LogUtils.a(LogUtils.a, null, "could not get any valid resource meta", null, 5, null);
            return false;
        }
        a aVar = a;
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String b2 = aVar.b(path);
        GlobalConfigSettings.CurrentLevelConfig config = resourceMeta.getConfig();
        if (config == null) {
            LogUtils.a(LogUtils.a, null, "could not get any valid config", null, 5, null);
            return false;
        }
        Map<String, String> prefix2AccessKey = config.getPrefix2AccessKey();
        String str2 = prefix2AccessKey != null ? (String) ZeusTransformUtils.preCheckCast(prefix2AccessKey.get(b2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            LogUtils.a(LogUtils.a, null, "could not get any valid access key from remote settings", null, 5, null);
            return false;
        }
        request.getB().a(str2);
        GlobalConfigSettings.AccessKeyMetaInfo accessKeyMetaInfo = (GlobalConfigSettings.AccessKeyMetaInfo) ZeusTransformUtils.preCheckCast(resourceMeta.getAccessKeys().get(str2), GlobalConfigSettings.AccessKeyMetaInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GlobalConfigSettings.CurrentLevelConfig config2 = accessKeyMetaInfo != null ? accessKeyMetaInfo.getConfig() : null;
        GeckoModel a2 = UriParser.a.a(str, b2);
        if (a2 != null && !a2.a()) {
            request.a(GeckoSource.REMOTE_SETTING);
            request.getB().b(a2.getChannel());
            request.getB().c(a2.getBundle());
        }
        GlobalConfigSettings.AccessKeyMetaInfo accessKeyMetaInfo2 = (GlobalConfigSettings.AccessKeyMetaInfo) ZeusTransformUtils.preCheckCast(resourceMeta.getAccessKeys().get(str2), GlobalConfigSettings.AccessKeyMetaInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GlobalConfigSettings.CurrentLevelConfig config3 = (accessKeyMetaInfo2 == null || (channels = accessKeyMetaInfo2.getChannels()) == null || (channelMetaInfo = (GlobalConfigSettings.ChannelMetaInfo) ZeusTransformUtils.preCheckCast(channels.get(request.getB().getChannel()), GlobalConfigSettings.ChannelMetaInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : channelMetaInfo.getConfig();
        if (config3 == null || (pipeline = config3.getPipeline()) == null) {
            pipeline = config2 != null ? config2.getPipeline() : null;
        }
        if (pipeline == null) {
            pipeline = config.getPipeline();
        }
        if (pipeline != null && (!((Collection) ZeusTransformUtils.preCheckCast(pipeline, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty())) {
            List<FetcherType> r = request.r();
            r.clear();
            Iterator<GlobalConfigSettings.PipelineStep> it = pipeline.iterator();
            while (it.hasNext()) {
                GlobalConfigSettings.PipelineStep pipelineStep = (GlobalConfigSettings.PipelineStep) ZeusTransformUtils.preCheckCast(it.next(), GlobalConfigSettings.PipelineStep.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (pipelineStep != null) {
                    int type = pipelineStep.getType();
                    if (type == 1) {
                        r.add(FetcherType.GECKO);
                        request.a(DynamicType.a.a(pipelineStep.getUpdate()));
                    } else if (type == 2) {
                        r.add(FetcherType.CDN);
                        request.l(pipelineStep.getNoCache() != 1);
                    } else if (type == 3) {
                        r.add(FetcherType.BUILTIN);
                    }
                }
            }
        }
        if (config3 != null && (cdnFallback = config3.getCdnFallback()) != null) {
            cDNFallBackConfig = cdnFallback;
        } else if (config2 != null) {
            cDNFallBackConfig = config2.getCdnFallback();
        }
        if (cDNFallBackConfig == null) {
            cDNFallBackConfig = config.getCdnFallback();
        }
        if (cDNFallBackConfig != null && cDNFallBackConfig.getDomains() != null) {
            List<String> domains = cDNFallBackConfig.getDomains();
            l.b(domains, "fallbackConfig.domains");
            request.a(domains);
            request.a(RangesKt.coerceAtLeast(cDNFallBackConfig.getMaxAttempts(), 1) - 1);
            request.i(cDNFallBackConfig.getShuffle() == 1);
        }
        return true;
    }

    public final void a(Request request, String str, boolean z, OnUpdateListener onUpdateListener) {
        OnUpdateListener onUpdateListener2 = (OnUpdateListener) ZeusTransformUtils.wrapperContextForParams(onUpdateListener, OnUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(request, "request");
        l.d(str, Api.KEY_CHANNEL);
        l.d(onUpdateListener2, "listener");
        String accessKey = request.getB().getAccessKey();
        c cVar = new c(onUpdateListener2, str, accessKey);
        GeckoClient a2 = a(request);
        if (a2 != null) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CheckRequestBodyModel.TargetChannel(str));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(accessKey, arrayList);
            a2.checkUpdateMulti((String) null, (Map<String, List<CheckRequestBodyModel.TargetChannel>>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a(request, z, (GeckoUpdateListener) ZeusTransformUtils.preCheckCast(cVar, GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            return;
        }
        onUpdateListener2.a(str, new Throwable("GeckoXClient is null"));
    }

    /* compiled from: GeckoXAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J:\u0010\u000e\u001a\u00020\u00032&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016JL\u0010\u000f\u001a\u00020\u00032&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0018\u00010\u00072\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t\u0018\u00010\u0007H\u0016J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¨\u0006\u0019"}, d2 = {"com/bytedance/forest/chain/fetchers/GeckoXAdapter$checkUpdate$updateListener$1", "Lcom/bytedance/geckox/listener/GeckoUpdateListener;", "onCheckRequestIntercept", "", "code", "", "requestMap", "", "", "", "Landroid/util/Pair;", "", "e", "", "onCheckServerVersionFail", "onCheckServerVersionSuccess", "responseMap", "Lcom/bytedance/geckox/model/UpdatePackage;", "onLocalNewestVersion", "localPackage", "Lcom/bytedance/geckox/model/LocalPackageModel;", "onUpdateFailed", "updatePackage", "onUpdateSuccess", "version", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.chain.fetchers.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends GeckoUpdateListener {
        final /* synthetic */ OnUpdateListener a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        c(OnUpdateListener onUpdateListener, String str, String str2) {
            this.a = (OnUpdateListener) ZeusTransformUtils.wrapperContextForParams(onUpdateListener, OnUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = str;
            this.c = str2;
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onLocalNewestVersion(LocalPackageModel localPackage) {
            super.onLocalNewestVersion(localPackage);
            LogUtils.a(LogUtils.a, "GeckoXAdapter", "onLocalNewestVersion:localPackage:" + localPackage, null, 4, null);
            this.a.a(this.b, localPackage != null ? localPackage.getChannelPath() : null);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onUpdateSuccess(UpdatePackage updatePackage, long version) {
            LogUtils logUtils = LogUtils.a;
            StringBuilder sb = new StringBuilder();
            sb.append("onUpdateSuccess:channel:");
            sb.append(updatePackage != null ? updatePackage.getChannel() : null);
            sb.append(" version:");
            sb.append(version);
            logUtils.b("GeckoXAdapter", sb.toString());
            super.onUpdateSuccess(updatePackage, version);
            this.a.a(this.b, (String) null);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> requestMap, Map<String, List<UpdatePackage>> responseMap) {
            Pair pair;
            List list;
            List list2;
            Object obj;
            Map<String, List<Pair<String, Long>>> map = (Map) ZeusTransformUtils.wrapperContextForParams(requestMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map<String, List<UpdatePackage>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(responseMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            super.onCheckServerVersionSuccess(map, map2);
            LogUtils.a.b("GeckoXAdapter", "onCheckServerVersionSuccess:requestMap:" + map + " responseMap:" + map2);
            Object obj2 = null;
            if (map == null || (list2 = (List) ZeusTransformUtils.preCheckCast(map.get(this.c), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                pair = null;
            } else {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (l.a((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b)) {
                            break;
                        }
                    }
                }
                pair = (Pair) ZeusTransformUtils.preCheckCast(obj, Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (pair == null) {
                if (map2 != null && (list = (List) ZeusTransformUtils.preCheckCast(map2.get(this.c), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (l.a(((UpdatePackage) ZeusTransformUtils.preCheckCast(next, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChannel(), this.b)) {
                            obj2 = next;
                            break;
                        }
                    }
                    obj2 = (UpdatePackage) ZeusTransformUtils.preCheckCast(obj2, UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (obj2 == null) {
                    this.a.a(this.b, new Throwable("invalid channel"));
                }
            }
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onUpdateFailed(UpdatePackage updatePackage, Throwable e) {
            super.onUpdateFailed(updatePackage, e);
            OnUpdateListener onUpdateListener = this.a;
            String str = this.b;
            if (e == null) {
                e = new Throwable("geckox update failed", e);
            }
            onUpdateListener.a(str, e);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> requestMap, Throwable e) {
            Map map = (Map) ZeusTransformUtils.wrapperContextForParams(requestMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LogUtils.a.a("GeckoXAdapter", "onCheckServerVersionFail:requestMap:" + map, e);
            OnUpdateListener onUpdateListener = this.a;
            String str = this.b;
            if (e == null) {
                e = new Throwable("geckox update failed", e);
            }
            onUpdateListener.a(str, e);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onCheckRequestIntercept(int code, Map<String, List<Pair<String, Long>>> requestMap, Throwable e) {
            Map<String, List<Pair<String, Long>>> map = (Map) ZeusTransformUtils.wrapperContextForParams(requestMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            super.onCheckRequestIntercept(code, map, e);
            LogUtils.a.a("GeckoXAdapter", "onCheckRequestIntercept:code:" + code + " requestMap:" + map, e);
            OnUpdateListener onUpdateListener = this.a;
            String str = this.b;
            if (e == null) {
                e = new Throwable("geckox request intercept", e);
            }
            onUpdateListener.a(str, e);
        }
    }

    private final OptionCheckUpdateParams a(Request request, boolean z, GeckoUpdateListener geckoUpdateListener) {
        OptionCheckUpdateParams lazyUpdate = new OptionCheckUpdateParams().setCustomParam(a(request.getB().getAccessKey())).setListener(geckoUpdateListener).setLazyUpdate(z);
        if (request.getI()) {
            l.b(lazyUpdate, "result");
            lazyUpdate.setChannelUpdatePriority(3);
        }
        l.b(lazyUpdate, "result");
        return lazyUpdate;
    }

    private final Map<String, Map<String, String>> a(String str) {
        Map<String, Map<String, String>> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str2 = str != null ? str : "";
        Map<String, String> map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoConfig a2 = this.f.a(str);
        String c2 = a2.getC();
        if (c2 == null) {
            c2 = a2.getG();
        }
        map2.put(Constants.CUSTOM_KEY_BUSINESS_VERSION, c2);
        map.put(str2, map2);
        return map;
    }

    private final GeckoClient a(Request request) {
        String accessKey = request.getB().getAccessKey();
        GeckoClient geckoClient = (GeckoClient) ZeusTransformUtils.preCheckCast(this.c.get(accessKey), GeckoClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (geckoClient != null) {
            return geckoClient;
        }
        GeckoClient b2 = b(request);
        ((Map) ZeusTransformUtils.preCheckCast(this.c, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(accessKey, b2);
        return b2;
    }

    private final GeckoClient b(Request request) {
        String accessKey = request.getB().getAccessKey();
        GeckoConfig a2 = this.f.a(accessKey);
        try {
            return GeckoClient.create(new GeckoConfig.Builder((Context) ZeusTransformUtils.preCheckCast(this.e, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).host(this.f.getF()).appId(a2.getF()).appVersion(a2.getG()).netStack(a2.getA()).cacheConfig(a2.getB()).statisticMonitor(this.d).region(a2.getI()).accessKey(accessKey).allLocalAccessKeys(accessKey).deviceId(a2.getH()).resRootDir(a(a2.getE(), a2.getJ())).build());
        } catch (Exception e) {
            LogUtils.a.a("GeckoXAdapter", "GeckoClient.create error", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
    }

    public final long a(String str, String str2, String str3) {
        Long latestChannelVersion;
        l.d(str, "rootDir");
        l.d(str2, "accessKey");
        l.d(str3, Api.KEY_CHANNEL);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || (latestChannelVersion = ResLoadUtils.getLatestChannelVersion(a(str, this.f.a(str2).getJ()), str2, str3)) == null) {
            return 0L;
        }
        return latestChannelVersion.longValue();
    }

    public final String b(String str, String str2, String str3) {
        l.d(str, "offlineDir");
        l.d(str3, "relativePath");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!(charSequence == null || charSequence.length() == 0)) {
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0)) {
                if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "/", 0, false, 6, (Object) null) != 0) {
                    return ResLoadUtils.getChannelPath(a(str, this.f.a(str2).getJ()), str2, str3);
                }
                StringBuilder sb = new StringBuilder();
                Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(new k("/").c((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    if (strArr.length <= 1) {
                        return null;
                    }
                    String str4 = strArr[1];
                    int length = strArr.length;
                    for (int i2 = 2; i2 < length; i2++) {
                        sb.append(File.separator);
                        sb.append(strArr[i2]);
                    }
                    if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        return null;
                    }
                    try {
                        return ResLoadUtils.getChannelPath(a(str, this.f.a(str2).getJ()), str2, str4) + sb.toString();
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return null;
                    }
                }
                throw new u("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        return null;
    }

    private final File a(String str, boolean z) {
        if (!z) {
            return new File(str);
        }
        if (this.b == null) {
            this.b = this.e.getFilesDir();
        }
        try {
            File file = new File(this.b, str);
            if (file.exists()) {
                return file;
            }
            file.mkdirs();
            return file;
        } catch (Exception unused) {
            return new File(str);
        }
    }

    public final boolean c(String str, String str2, String str3) {
        l.d(str, "rootDir");
        l.d(str2, "accessKey");
        l.d(str3, Api.KEY_CHANNEL);
        return (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || ResLoadUtils.getLatestChannelVersion(a(str, this.f.a(str2).getJ()), str2, str3) == null) ? false : true;
    }
}

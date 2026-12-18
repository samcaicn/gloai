package com.bytedance.bdinstall;

import android.accounts.Account;
import android.app.Application;
import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BDInstall {
    private static final com.bytedance.bdinstall.a_.a sAppLifeCycleListener = new com.bytedance.bdinstall.a_.a();
    private static w sDefaultInstance = new j();

    public static final boolean isSupportMultiInstance() {
        return true;
    }

    public static w getInstance() {
        return sDefaultInstance;
    }

    public static boolean isMainInstance(w wVar) {
        return ((w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == sDefaultInstance;
    }

    public static boolean isMainInstance(String str) {
        return j.a(str) == sDefaultInstance;
    }

    public static w getInstance(String str) {
        return j.a(str);
    }

    public static w newInstance() {
        return new j();
    }

    public static com.bytedance.bdinstall.a_.a getAppLifeCycleListener() {
        return sAppLifeCycleListener;
    }

    public static void init(ai aiVar) {
        getInstance().a(aiVar, r.c);
    }

    public static void init(ai aiVar, r rVar) {
        getInstance().a(aiVar, rVar);
    }

    public static void start() {
        getInstance().e();
    }

    public static Map<String, String> getRequestHeader() {
        return getInstance().d();
    }

    public static r getCurrentEnv() {
        return getInstance().f();
    }

    public static void changeUriRuntimeAndReInstall(r rVar) {
        getInstance().a(rVar);
    }

    public static void setExecutor(s sVar, String str) {
        getInstance().a(sVar, str);
    }

    public static String addNetCommonParams(Context context, String str, boolean z, Level level) {
        return getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, z, level);
    }

    public static String addNetCommonParams(Context context, StringBuilder sb, boolean z, Level level) {
        return getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), sb, null, z, level);
    }

    public static String addNetCommonParams(Context context, StringBuilder sb, String str, boolean z, Level level) {
        return getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), sb, str, z, level);
    }

    public static void putCommonParams(Context context, Map<String, String> map, boolean z, Level level) {
        getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, level);
    }

    public static void setCommonExtraParam(ab abVar) {
        getInstance().a((ab) ZeusTransformUtils.wrapperContextForParams(abVar, ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void addCustomParamsWithLevel(String str, String str2, Level level) {
        getInstance().a(str, str2, level);
    }

    public static void removeCustomParamsWithLevel(String str, Level level) {
        getInstance().a(str, level);
    }

    public static void addInstallListener(boolean z, ac acVar) {
        getInstance().a(z, (ac) ZeusTransformUtils.wrapperContextForParams(acVar, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void removeInstallListener(ac acVar) {
        getInstance().a((ac) ZeusTransformUtils.wrapperContextForParams(acVar, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void addHeaderChangeListener(boolean z, u uVar) {
        getInstance().a(z, (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void removeHeaderChangeListener(u uVar) {
        getInstance().a((u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void addOaidObserver(boolean z, IOaidObserver iOaidObserver) {
        getInstance().a(z, (IOaidObserver) ZeusTransformUtils.wrapperContextForParams(iOaidObserver, IOaidObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void removeOaidObserver(IOaidObserver iOaidObserver) {
        getInstance().a((IOaidObserver) ZeusTransformUtils.wrapperContextForParams(iOaidObserver, IOaidObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void addOnDataObserver(y yVar) {
        getInstance().a((y) ZeusTransformUtils.wrapperContextForParams(yVar, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void removeOnDataObserver(y yVar) {
        getInstance().b((y) ZeusTransformUtils.wrapperContextForParams(yVar, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void setUserUniqueId(Context context, String str) {
        getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    public static void setCustomHeader(Context context, JSONObject jSONObject) {
        getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), jSONObject);
    }

    public static void updateLanguageAndRegion(Context context, String str, String str2) {
        getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, str2);
    }

    public static void setUserAgent(Context context, String str) {
        getInstance().b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    public static void setAppTrack(Context context, JSONObject jSONObject) {
        getInstance().b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), jSONObject);
    }

    public static void setAccount(Account account) {
        getInstance().a(account);
    }

    public static JSONObject loadOrGetHeader() {
        return getInstance().g();
    }

    public static boolean getCurrentHeader(JSONObject jSONObject) {
        return getInstance().a(jSONObject);
    }

    public static void getSSIDs(Map<String, String> map) {
        getInstance().a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static ah getInstallInfo() {
        return getInstance().h();
    }

    public static String getDid() {
        return getInstance().i();
    }

    private static ah tryGetFallbackInstallInfo(g gVar) {
        return getInstance().a((g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static ah waitingForInstallFinish(long j) throws InterruptedException {
        return getInstance().a(j);
    }

    public static ah waitingForInstallFinishWithOldWay() throws InterruptedException {
        return getInstance().j();
    }

    public static boolean activeManually() {
        return getInstance().k();
    }

    public static void setLogger(ad adVar) {
        q.a((ad) ZeusTransformUtils.wrapperContextForParams(adVar, ad.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void setDebuggable(Boolean bool) {
        q.a = bool.booleanValue();
    }

    public static com.bytedance.bdinstall.j_.d newUserMode() {
        return getInstance().l();
    }

    public static boolean isNewUserMode() {
        return getInstance().m();
    }

    public static boolean isNewUserModeAvailable() {
        try {
            return ZeusTransformUtils.forName("com.bytedance.bdinstall.nu.NUModeServiceImpl", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) != null;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Deprecated
    public static boolean isNewUserFirstLaunch() {
        return getInstance().n();
    }

    public static void setAppContext(g gVar) {
        getInstance().b((g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static g getAppContext() {
        return getInstance().s();
    }

    @Deprecated
    public static void setParamsFilter(com.bytedance.bdinstall.e_.c cVar) {
        getInstance().a((com.bytedance.bdinstall.e_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.bdinstall.e_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static com.bytedance.bdinstall.e_.c getParamsFilter() {
        return getInstance().p();
    }

    public static void setAdIdConfig(com.bytedance.bdinstall.e_.a aVar) {
        getInstance().a((com.bytedance.bdinstall.e_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.e_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static com.bytedance.bdinstall.e_.a getAdIdConfig() {
        return getInstance().q();
    }

    static ai getInstallOptions() {
        return getInstance().r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void registerLifeCycleListener(Application application) {
        ((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).registerActivityLifecycleCallbacks(sAppLifeCycleListener);
    }

    public static void setInstallInfo(ah ahVar) {
        getInstance().a(ahVar);
    }

    public static void clearAndSetEnv(r rVar) {
        getInstance().c(rVar);
    }

    public static void resetAndReInstall(Context context, r rVar, long j, am amVar) {
        getInstance().b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), rVar, j, (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void clearInstallInfoWhenSwitchChildMode(r rVar) {
        getInstance().c(rVar);
    }

    public static void resetInstallInfoWhenSwitchChildMode(Context context, r rVar, long j, am amVar) {
        getInstance().b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), rVar, j, (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void stopNetCommOpt(Context context) {
        getInstance().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}

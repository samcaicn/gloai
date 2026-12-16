package org.chromium;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient;
import com.bytedance.frameworks.baselib.network.http.cronet.TTAppStateManager;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.PacketLossMetrics;
import com.bytedance.frameworks.baselib.network.http.util.BoeUtils;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ttnet.org.chromium.base.Logger;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.ExperimentalCronetEngine;
import com.ttnet.org.chromium.net.RequestFinishedInfo;
import com.ttnet.org.chromium.net.TTAppInfoProvider;
import com.ttnet.org.chromium.net.TTEventListener;
import com.ttnet.org.chromium.net.TTMonitorProvider;
import com.ttnet.org.chromium.net.TTNetVersion;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.impl.CronetUrlRequest;
import com.ttnet.org.chromium.net.impl.CronetUrlRequestMapping;
import com.ttnet.org.chromium.net.impl.URLDispatch;
import com.ttnet.org.chromium.net.urlconnection.CronetHttpURLConnection;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CronetClient implements ICronetClient {
    private static final String BORINGSSL_LIBRARY_NAME = "ttboringssl";
    private static final String CRYPTO_LIBRARY_NAME = "ttcrypto";
    private static final int INVALID_THREAD_PRIORITY = 20;
    private static final String KEY_REQUEST_LOG = "request_log";
    public static final String TAG = "CronetClient";
    private static final String TTNET_ALOG_CLASS = "com.bytedance.ttnet.TTALog";
    private static final String TTNET_BOE_FLAG = "ttnet_boe.flag";
    private static final String TTNET_CACHE_DIR = "ttnet_storage/";
    private static final String TTNET_CONFIG_FILE = "ttnet_config.json";
    private static final String TTNET_INIT_CLASS = "com.bytedance.ttnet.TTNetInit";
    private static ICronetClient.ICronetBootFailureChecker sCronetBootFailureChecker = null;
    private static volatile CronetEngine sCronetEngine = null;
    private static volatile int sNetworkThreadPriority = 20;
    private static volatile RequestFinishedInfo.Listener sRequestFinishedInfoListener;

    public static void addClientOpaqueData(Context context, String[] strArr, byte[] bArr, byte[] bArr2) {
        try {
            if (d.c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"))) {
                if (CronetDependManager.inst().loggerDebug()) {
                    CronetDependManager.inst().loggerD(TAG, "addClientOpaqueData start");
                }
                if (ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
                    ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).addClientOpaqueData(strArr, bArr, bArr2);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static List<InetAddress> dnsLookup(String str) throws Exception {
        if (ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            return ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).dnsLookup(str);
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    public static void enableTTBizHttpDns(boolean z, String str, String str2, String str3, boolean z2, String str4) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).enableTTBizHttpDns(z, str, str2, str3, z2, str4);
    }

    private static long getALogFuncAddr() throws Exception {
        return ((Long) ZeusTransformUtils.preCheckCast(Reflect.on(ZeusTransformUtils.forName(TTNET_ALOG_CLASS, "com.byted.broadcast.lite").newInstance()).call("getALogFuncAddr").get(), Long.class, "com.byted.broadcast.lite")).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getCostTime(long j, long j2) {
        if (j2 == -1 || j == -1 || j2 > j) {
            return -1L;
        }
        return j - j2;
    }

    public static CronetEngine getCronetEngine() {
        Objects.requireNonNull(sCronetEngine, "Cronet engine is null.");
        return sCronetEngine;
    }

    private static String getDomainConfigByRegion() {
        String carrierRegion = CronetAppProviderManager.inst().getCarrierRegion();
        String sysRegion = CronetAppProviderManager.inst().getSysRegion();
        String region = CronetAppProviderManager.inst().getRegion();
        if (TextUtils.isEmpty(carrierRegion)) {
            carrierRegion = !TextUtils.isEmpty(sysRegion) ? sysRegion : region;
        }
        if (TextUtils.isEmpty(carrierRegion)) {
            return null;
        }
        try {
            return (String) ZeusTransformUtils.preCheckCast(Reflect.on(ZeusTransformUtils.forName(TTNET_INIT_CLASS, "com.byted.broadcast.lite").newInstance()).call("getGetDomainConfigByRegion", new Class[]{String.class}, new Object[]{carrierRegion}).get(), String.class, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            return null;
        }
    }

    public static int getEffectiveConnectionType() throws Exception {
        if (ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            return ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).getEffectiveConnectionType();
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    public static Map<String, int[]> getGroupRTTEstimates() throws Exception {
        if (ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            return ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).getGroupRttEstimates();
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    private static boolean getListenAppStateIndependently() {
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(Reflect.on(ZeusTransformUtils.forName(TTNET_INIT_CLASS, "com.byted.broadcast.lite").newInstance()).call("getListenAppStateIndependently").get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void getMappingRequestState(final String str) {
        try {
            CronetUrlRequest GetRequest = CronetUrlRequestMapping.GetRequest(str);
            if (GetRequest != null) {
                GetRequest.getStatus(new UrlRequest.StatusListener() { // from class: org.chromium.CronetClient.2
                    @Override // com.ttnet.org.chromium.net.UrlRequest.StatusListener
                    public void onStatus(int i) {
                        c.a().a(str, i);
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static int[] getNetworkQuality() throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ExperimentalCronetEngine experimentalCronetEngine = (ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite");
        return new int[]{experimentalCronetEngine.getTransportRttMs(), experimentalCronetEngine.getHttpRttMs(), experimentalCronetEngine.getDownstreamThroughputKbps()};
    }

    public static PacketLossMetrics getPacketLossRateMetrics(int i) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        PacketLossMetrics packetLossMetrics = new PacketLossMetrics();
        ExperimentalCronetEngine experimentalCronetEngine = (ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite");
        packetLossMetrics.protocol = i;
        packetLossMetrics.upstreamLossRate = experimentalCronetEngine.getUpstreamPacketLossRate(i);
        packetLossMetrics.upstreamLossRateVariance = experimentalCronetEngine.getUpstreamPacketLossRateVariance(i);
        packetLossMetrics.downstreamLossRate = experimentalCronetEngine.getDownstreamPacketLossRate(i);
        packetLossMetrics.downstreamLossRateVariance = experimentalCronetEngine.getDownstreamPacketLossRateVariance(i);
        return packetLossMetrics;
    }

    private String getProxyConfig(String str) {
        Throwable th;
        BufferedReader bufferedReader;
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    File file = new File(str + TTNET_CONFIG_FILE);
                    if (file.exists()) {
                        bufferedReader = new BufferedReader(new FileReader(file));
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                sb.append(readLine);
                            }
                            str2 = new JSONObject(sb.toString()).optString("ttnet_proxy", "");
                            bufferedReader2 = bufferedReader;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                th.printStackTrace();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return str2;
                            } catch (Throwable th3) {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                throw th3;
                            }
                        }
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
        }
        return str2;
    }

    private long getTime(Date date) {
        if (date == null) {
            return -1L;
        }
        return date.getTime();
    }

    private long getValue(Long l) {
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    public static void notifyStoreRegionUpdated(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).updateStoreRegionFromServer(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public static boolean notifySwitchToMultiNetwork(boolean z) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).notifySwitchToMultiNetwork(z);
        return true;
    }

    public static void notifyTNCConfigUpdated(String str, String str2, String str3, String str4, String str5, String str6) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).notifyTNCConfigUpdated(str, str2, str3, str4, str5, str6);
    }

    public static void preconnectUrl(String str) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).preconnectUrl(str, 1);
    }

    public static void reportNetDiagnosisUserLog(String str) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).reportNetDiagnosisUserLog(str);
    }

    public static void setAlogFuncAddr(long j) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).setAlogFuncAddr(j);
    }

    public static void setAppStartUpState(int i) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).setAppStartUpState(i);
    }

    public static void setHostResolverRules(String str) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).setHostResolverRules(str);
    }

    public static void setHttpDnsForTesting(boolean z, boolean z2, boolean z3) throws Exception {
    }

    public static void setNetworkThreadPriority(int i) {
        sNetworkThreadPriority = i;
    }

    public static void setProxy(String str) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).setProxy(str);
    }

    public static void triggerGetDomain(Context context, boolean z) {
        try {
            if (d.c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"))) {
                if (CronetDependManager.inst().loggerDebug()) {
                    CronetDependManager.inst().loggerD(TAG, "triggerGetDomain start");
                }
                if (ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
                    ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).triggerGetDomain(z);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void tryCreateCronetEngine(Context context, boolean z, boolean z2, boolean z3, boolean z4, String str, Executor executor, boolean z5) {
        ICronetClient.ICronetBootFailureChecker iCronetBootFailureChecker;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        if (sCronetEngine == null) {
            synchronized (CronetClient.class) {
                if (sCronetEngine == null) {
                    if (!z5 && (iCronetBootFailureChecker = sCronetBootFailureChecker) != null && !iCronetBootFailureChecker.isCronetBootFailureExpected()) {
                        Log.w(TAG, "isCronetBootFailureExpected return false.");
                        return;
                    }
                    Log.w(TAG, "CronetClient tryCreateCronetEngine");
                    TTNetInitMetrics.inst().createEngineStartTime = System.currentTimeMillis();
                    ExperimentalCronetEngine.Builder enableNetworkQualityEstimator = new ExperimentalCronetEngine.Builder(context2).enableQuic(z).enableHttp2(z2).enableSdch(z3).enableHttpDns(z4).listenAppStateIndependently(getListenAppStateIndependently()).enableHttpCache(0, 0L).enableNetworkQualityEstimator(true);
                    if (CronetDependManager.inst().loggerDebug()) {
                        enableNetworkQualityEstimator.enableVerboseLog();
                    }
                    if (sNetworkThreadPriority >= -20 && sNetworkThreadPriority <= 19) {
                        enableNetworkQualityEstimator.setThreadPriority(sNetworkThreadPriority);
                    }
                    if (CronetAppProviderManager.inst().isEnableBrotli()) {
                        enableNetworkQualityEstimator.enableBrotli(true);
                    }
                    if (CronetAppProviderManager.inst().isEnableQuic()) {
                        enableNetworkQualityEstimator.enableQuic(true);
                    }
                    if (CronetAppProviderManager.inst().isEnableHttp2()) {
                        enableNetworkQualityEstimator.enableHttp2(true);
                    }
                    enableNetworkQualityEstimator.setAppInfoProvider((TTAppInfoProvider) a.a(context2));
                    enableNetworkQualityEstimator.setEventListener((TTEventListener) c.a());
                    if (d.c(context2)) {
                        enableNetworkQualityEstimator.setAppMonitorProvider((TTMonitorProvider) b.a());
                        c.a().a(true);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        enableNetworkQualityEstimator.setUserAgent(str + " cronet/" + TTNetVersion.VERSION);
                    }
                    String domainConfigByRegion = getDomainConfigByRegion();
                    if (TextUtils.isEmpty(domainConfigByRegion)) {
                        domainConfigByRegion = CronetAppProviderManager.inst().getGetDomainDefaultJSON();
                    }
                    if (!TextUtils.isEmpty(domainConfigByRegion)) {
                        enableNetworkQualityEstimator.setGetDomainDefaultJSON(domainConfigByRegion);
                    }
                    ArrayList<byte[]> opaqueData = CronetAppProviderManager.inst().getOpaqueData();
                    if (opaqueData != null && !opaqueData.isEmpty()) {
                        enableNetworkQualityEstimator.setOpaqueData(opaqueData);
                    }
                    Map<String[], Pair<byte[], byte[]>> clientOpaqueData = CronetAppProviderManager.inst().getClientOpaqueData();
                    if (clientOpaqueData != null && !clientOpaqueData.isEmpty()) {
                        enableNetworkQualityEstimator.setClientOpaqueData(clientOpaqueData);
                    }
                    Map<String, Pair<Integer, Integer>> quicHint = CronetAppProviderManager.inst().getQuicHint();
                    if (quicHint != null && !quicHint.isEmpty()) {
                        Iterator<Map.Entry<String, Pair<Integer, Integer>>> it = quicHint.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                            enableNetworkQualityEstimator.addQuicHint((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), ((Integer) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(entry.getValue(), Pair.class, "com.byted.broadcast.lite")).first, Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(entry.getValue(), Pair.class, "com.byted.broadcast.lite")).second, Integer.class, "com.byted.broadcast.lite")).intValue());
                        }
                    }
                    String str2 = "";
                    try {
                        str2 = context2.getCacheDir().getPath() + "/";
                        enableNetworkQualityEstimator.setStoragePath(str2 + TTNET_CACHE_DIR);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (CronetAppProviderManager.inst().needCustomLoadLibrary()) {
                        enableNetworkQualityEstimator.setLibraryLoader(new CronetEngine.Builder.LibraryLoader() { // from class: org.chromium.CronetClient.1
                            @Override // com.ttnet.org.chromium.net.CronetEngine.Builder.LibraryLoader
                            public void loadLibrary(String str3) {
                                CronetAppProviderManager.inst().doLoadLibrary(str3);
                            }
                        });
                    }
                    String cronetSoPath = CronetAppProviderManager.inst().getCronetSoPath();
                    if (!TextUtils.isEmpty(cronetSoPath)) {
                        String substring = cronetSoPath.substring(cronetSoPath.lastIndexOf(File.separator) + 1);
                        String absolutePath = context2.getCacheDir().getAbsolutePath();
                        if (FileUtils.copyFile(cronetSoPath, absolutePath, substring)) {
                            enableNetworkQualityEstimator.setCronetSoPath(absolutePath + File.separator + substring);
                        }
                    }
                    boolean isBOEProxyEnabled = CronetAppProviderManager.inst().isBOEProxyEnabled();
                    if (isBOEProxyEnabled) {
                        enableNetworkQualityEstimator.enableBoeProxy(true);
                    }
                    if (!isBOEProxyEnabled) {
                        String configFromAssets = BoeUtils.getConfigFromAssets(context2, TTNET_CONFIG_FILE);
                        if (!TextUtils.isEmpty(configFromAssets)) {
                            try {
                                JSONObject jSONObject = new JSONObject(configFromAssets);
                                String optString = jSONObject.optString("ttnet_proxy", "");
                                if (!TextUtils.isEmpty(optString)) {
                                    enableNetworkQualityEstimator.setProxyConfig(optString);
                                }
                                isBOEProxyEnabled = jSONObject.optBoolean("boe_proxy_enabled", false);
                                if (isBOEProxyEnabled) {
                                    enableNetworkQualityEstimator.enableBoeProxy(true);
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                    }
                    if (!isBOEProxyEnabled && (isBOEProxyEnabled = BoeUtils.isBoeProxyEnabledByBoeFlag(context2))) {
                        enableNetworkQualityEstimator.enableBoeProxy(true);
                    }
                    if (isBOEProxyEnabled) {
                        String bypassBOEJSON = CronetAppProviderManager.inst().getBypassBOEJSON();
                        if (!TextUtils.isEmpty(bypassBOEJSON)) {
                            enableNetworkQualityEstimator.setBypassBOEJSON(bypassBOEJSON);
                        }
                        String proxyConfig = getProxyConfig(str2);
                        if (!TextUtils.isEmpty(proxyConfig)) {
                            Log.e(TAG, "set proxy config: " + proxyConfig);
                            enableNetworkQualityEstimator.setProxyConfig(proxyConfig);
                        }
                    }
                    String storeIdcRuleJSON = CronetAppProviderManager.inst().getStoreIdcRuleJSON();
                    if (!TextUtils.isEmpty(storeIdcRuleJSON)) {
                        enableNetworkQualityEstimator.setStoreIdcRuleJSON(storeIdcRuleJSON);
                    }
                    try {
                        long aLogFuncAddr = getALogFuncAddr();
                        if (aLogFuncAddr != 0) {
                            Log.e(TAG, "set alog address: " + aLogFuncAddr);
                            enableNetworkQualityEstimator.setALogFuncAddr(aLogFuncAddr);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (Build.VERSION.SDK_INT < 18) {
                        try {
                            System.loadLibrary(CRYPTO_LIBRARY_NAME);
                            System.loadLibrary(BORINGSSL_LIBRARY_NAME);
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    sCronetEngine = enableNetworkQualityEstimator.build();
                    TTNetInitMetrics.inst().builderBuildDuration = SystemClock.uptimeMillis() - uptimeMillis;
                    if (CronetDependManager.inst().loggerDebug()) {
                        Logger.setLogLevel(2);
                    } else {
                        Logger.setLogLevel(4);
                    }
                    if (ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
                        ExperimentalCronetEngine experimentalCronetEngine = (ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite");
                        try {
                            long aLogFuncAddr2 = getALogFuncAddr();
                            if (aLogFuncAddr2 != 0) {
                                Log.e(TAG, "ensure setting alog address: " + aLogFuncAddr2);
                                experimentalCronetEngine.setAlogFuncAddr(aLogFuncAddr2);
                            }
                            int appStartUpState = TTAppStateManager.getAppStartUpState();
                            if (appStartUpState >= 0 && appStartUpState <= 2) {
                                experimentalCronetEngine.setAppStartUpState(appStartUpState);
                            }
                            TTNetInitMetrics.inst().initMSSdk(context2, experimentalCronetEngine.getOpaqueFuncAddress());
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                }
                if (ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
                    ExperimentalCronetEngine experimentalCronetEngine2 = (ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite");
                    tryCreateRequestFinishedInfoListener(executor2);
                    experimentalCronetEngine2.addRequestFinishedListener(sRequestFinishedInfoListener);
                }
                TTNetInitMetrics.inst().createEngineEndTime = System.currentTimeMillis();
            }
        }
    }

    private void tryCreateRequestFinishedInfoListener(Executor executor) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        if (sRequestFinishedInfoListener == null) {
            synchronized (CronetClient.class) {
                if (sRequestFinishedInfoListener == null) {
                    sRequestFinishedInfoListener = new RequestFinishedInfo.Listener(this, executor2) { // from class: org.chromium.CronetClient.3
                        final /* synthetic */ CronetClient this$0;

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            /*
                                r2 = this;
                                java.lang.Class<java.util.concurrent.Executor> r0 = java.util.concurrent.Executor.class
                                java.lang.String r1 = "com.byted.broadcast.lite"
                                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                                java.util.concurrent.Executor r4 = (java.util.concurrent.Executor) r4
                                r2.this$0 = r3
                                r2.<init>(r4)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: org.chromium.CronetClient.AnonymousClass3.<init>(org.chromium.CronetClient, java.util.concurrent.Executor):void");
                        }

                        private long getTime(Date date) {
                            if (date == null) {
                                return -1L;
                            }
                            return date.getTime();
                        }

                        @Override // com.ttnet.org.chromium.net.RequestFinishedInfo.Listener
                        public void onRequestFinished(RequestFinishedInfo requestFinishedInfo) {
                            RequestFinishedInfo.Metrics metrics;
                            if (requestFinishedInfo == null || (metrics = requestFinishedInfo.getMetrics()) == null) {
                                return;
                            }
                            String str = "";
                            try {
                                if (CronetDependManager.inst().loggerDebug()) {
                                    try {
                                        if (requestFinishedInfo.getResponseInfo() != null) {
                                            str = " http status = " + requestFinishedInfo.getResponseInfo().getHttpStatusText();
                                        }
                                        str = str + " finishedReason = " + requestFinishedInfo.getFinishedReason();
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                    CronetDependManager.inst().loggerD(CronetClient.TAG, str + " url = " + requestFinishedInfo.getUrl());
                                    CronetDependManager.inst().loggerD(CronetClient.TAG, (((((((" dns_cost = " + this.this$0.getCostTime(getTime(metrics.getDnsEnd()), getTime(metrics.getDnsStart())) + " ms ") + " connect_cost = " + this.this$0.getCostTime(getTime(metrics.getConnectEnd()), getTime(metrics.getConnectStart())) + " ms ") + " ssl_cost = " + this.this$0.getCostTime(getTime(metrics.getSslEnd()), getTime(metrics.getSslStart())) + " ms ") + " sending_cost = " + this.this$0.getCostTime(getTime(metrics.getSendingEnd()), getTime(metrics.getSendingStart())) + " ms ") + " push_cost = " + this.this$0.getCostTime(getTime(metrics.getPushEnd()), getTime(metrics.getPushStart())) + " ms ") + " response_cost = " + this.this$0.getCostTime(getTime(metrics.getRequestEnd()), getTime(metrics.getResponseStart())) + " ms ") + " total_cost = " + metrics.getTotalTimeMs() + " ms ") + " remote_ip = " + metrics.getPeerAddr() + " : " + metrics.getPeerPort());
                                    try {
                                        if (requestFinishedInfo.getException() != null) {
                                            CronetDependManager.inst().loggerD(CronetClient.TAG, " exception = " + requestFinishedInfo.getException().getMessage());
                                        }
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    };
                }
            }
        }
    }

    public static void tryStartNetDetect(String[] strArr, int i, int i2) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).tryStartNetDetect(strArr, i, i2);
    }

    public static void ttDnsResolve(String str, int i, String str2) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).ttDnsResolve(str, i, str2);
    }

    public static String[] ttUrlDispatch(String str) throws Exception {
        if (!ZeusTransformUtils.instanceOf(sCronetEngine, ExperimentalCronetEngine.class)) {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
        Map<String, String> ttUrlDispatch = ((ExperimentalCronetEngine) ZeusTransformUtils.preCheckCast(sCronetEngine, ExperimentalCronetEngine.class, "com.byted.broadcast.lite")).ttUrlDispatch(str);
        return new String[]{(String) ZeusTransformUtils.preCheckCast(ttUrlDispatch.get(URLDispatch.KEY_FINAL_URL), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(ttUrlDispatch.get(URLDispatch.KEY_EPOCH), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(ttUrlDispatch.get(URLDispatch.KEY_ETAG), String.class, "com.byted.broadcast.lite")};
    }

    public String getCronetVersion() {
        return TTNetVersion.VERSION;
    }

    public void getRequestMetrics(HttpURLConnection httpURLConnection, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (httpURLConnection == null || map2 == null || !ZeusTransformUtils.instanceOf(httpURLConnection, CronetHttpURLConnection.class)) {
            return;
        }
        try {
            CronetHttpURLConnection cronetHttpURLConnection = (CronetHttpURLConnection) ZeusTransformUtils.preCheckCast(httpURLConnection, CronetHttpURLConnection.class, "com.byted.broadcast.lite");
            RequestFinishedInfo requestFinishedInfo = cronetHttpURLConnection.getRequestFinishedInfo();
            if (requestFinishedInfo != null && requestFinishedInfo.getMetrics() != null) {
                RequestFinishedInfo.Metrics metrics = requestFinishedInfo.getMetrics();
                map2.put("remote_ip", metrics.getPeerAddr() + ":" + metrics.getPeerPort());
                map2.put("dns_time", Long.valueOf(getCostTime(getTime(metrics.getDnsEnd()), getTime(metrics.getDnsStart()))));
                map2.put(MonitorConstants.CONNECT_TIME, Long.valueOf(getCostTime(getTime(metrics.getConnectEnd()), getTime(metrics.getConnectStart()))));
                map2.put("ssl_time", Long.valueOf(getCostTime(getTime(metrics.getSslEnd()), getTime(metrics.getSslStart()))));
                map2.put("send_time", Long.valueOf(getCostTime(getTime(metrics.getSendingEnd()), getTime(metrics.getSendingStart()))));
                map2.put("push_time", Long.valueOf(getCostTime(getTime(metrics.getPushEnd()), getTime(metrics.getPushStart()))));
                map2.put("receive_time", Long.valueOf(getCostTime(getTime(metrics.getRequestEnd()), getTime(metrics.getResponseStart()))));
                map2.put("socket_reused", Boolean.valueOf(metrics.getSocketReused()));
                map2.put("ttfb", Long.valueOf(getValue(metrics.getTtfbMs())));
                map2.put("total_time", Long.valueOf(getValue(metrics.getTotalTimeMs())));
                map2.put("send_byte_count", Long.valueOf(getValue(metrics.getSentByteCount())));
                map2.put("received_byte_count", Long.valueOf(getValue(metrics.getReceivedByteCount())));
                map2.put("retry_attempts", Long.valueOf(getValue(metrics.getRetryAttempts())));
                map2.put("request_headers", metrics.getRequestHeaders());
                map2.put("response_headers", metrics.getResponseHeaders());
                map2.put("request_start", Long.valueOf(getTime(metrics.getRequestStart())));
                map2.put("post_task_start", Long.valueOf(getTime(metrics.getPostTaskStartMs())));
                map2.put("wait_ctx", Long.valueOf(getCostTime(getTime(metrics.getRequestStart()), getTime(metrics.getPostTaskStartMs()))));
            }
            map2.put("request_log", cronetHttpURLConnection.getRequestLog());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isCronetHttpURLConnection(HttpURLConnection httpURLConnection) {
        return ZeusTransformUtils.instanceOf(httpURLConnection, CronetHttpURLConnection.class);
    }

    public HttpURLConnection openConnection(Context context, String str, boolean z, String str2, Executor executor) throws IOException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        try {
            if (sCronetEngine == null) {
                TTNetInitMetrics.inst().mode = TTNetInitMetrics.CronetInitMode.LAZY_INIT;
            }
            tryCreateCronetEngine(context2, false, false, false, z, str2, executor2, false);
            return (HttpURLConnection) ZeusTransformUtils.preCheckCast(sCronetEngine.openConnection(new URL(str)), HttpURLConnection.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, MalformedURLException.class)) {
                throw th;
            }
            if (ZeusTransformUtils.instanceOf(th, UnsupportedOperationException.class) && th.getMessage() != null && th.getMessage().contains("Unexpected protocol")) {
                throw new IOException("MalformedURLException", th);
            }
            throw new IOException(th);
        }
    }

    public void setCronetBootFailureChecker(ICronetClient.ICronetBootFailureChecker iCronetBootFailureChecker) {
        sCronetBootFailureChecker = (ICronetClient.ICronetBootFailureChecker) ZeusTransformUtils.wrapperContextForParams(iCronetBootFailureChecker, ICronetClient.ICronetBootFailureChecker.class, "com.byted.broadcast.lite");
    }

    public void setCronetEngine(Context context, boolean z, boolean z2, boolean z3, boolean z4, String str, Executor executor, boolean z5) {
        tryCreateCronetEngine((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), z, z2, z3, z4, str, (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite"), z5);
    }
}

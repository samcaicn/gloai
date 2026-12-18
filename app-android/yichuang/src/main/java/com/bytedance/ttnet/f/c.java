package com.bytedance.ttnet.f;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livesdkapi.model.VipRankSettingItem;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionBridge;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.geckox.net.Api;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.ITTNetDepend;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.cronet.CronetDataStorageAccess;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.t_;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements Ok3TncBridge {
    private static c o;
    private static String p;
    private Context c;
    private com.bytedance.ttnet.f.b d;
    private long a = 0;
    private boolean b = false;
    private int e = 0;
    private long f = 0;
    private int g = 0;
    private HashMap<String, Integer> h = new HashMap<>();
    private HashMap<String, Integer> i = new HashMap<>();
    private int j = 0;
    private HashMap<String, Integer> k = new HashMap<>();
    private HashMap<String, Integer> l = new HashMap<>();
    private boolean m = true;
    Handler n = new b(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements StoreRegionBridge {
        final /* synthetic */ ICronetAppProvider a;

        a(ICronetAppProvider iCronetAppProvider) {
            this.a = (ICronetAppProvider) ZeusTransformUtils.wrapperContextForParams(iCronetAppProvider, ICronetAppProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionBridge
        public void onStoreIdcChanged(String str, String str2, String str3) {
            CronetDataStorageAccess.inst().onStoreIdcChanged(str, str2, str3);
        }

        @Override // com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionBridge
        public void sendFeedbackLog(String str, String str2) {
            this.a.sendAppMonitorEvent(str, str2);
        }

        @Override // com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionBridge
        public void updateTncConfig(JSONObject jSONObject, String str, String str2, boolean z) {
            c.d().a(jSONObject, str, str2, z);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            boolean z = message.arg1 != 0;
            c cVar = c.this;
            cVar.a(z, cVar.c(message.arg2));
        }
    }

    /* renamed from: com.bytedance.ttnet.f.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0108c {
        TTRESUME(-2),
        TTHardCode(-1),
        TTCACHE(0),
        TTSERVER(1),
        TTERROR(2),
        TTPOLL(3),
        TTTNC(4),
        PORTRETRY(7),
        TTREGION(10),
        TTCRONET(20);

        public final int a;

        EnumC0108c(int i) {
            this.a = i;
        }

        public static EnumC0108c valueOf(String str) {
            return (EnumC0108c) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0108c.class, str), EnumC0108c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    private c() {
    }

    private String a(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString().toLowerCase();
    }

    public static void a(ICronetAppProvider iCronetAppProvider) {
        ICronetAppProvider iCronetAppProvider2 = (ICronetAppProvider) ZeusTransformUtils.wrapperContextForParams(iCronetAppProvider, ICronetAppProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String carrierRegion = iCronetAppProvider2.getCarrierRegion();
        String sysRegion = iCronetAppProvider2.getSysRegion();
        String region = iCronetAppProvider2.getRegion();
        if (TextUtils.isEmpty(carrierRegion)) {
            carrierRegion = !TextUtils.isEmpty(sysRegion) ? sysRegion : region;
        }
        StoreRegionManager.inst().initStoreRegionRuleConfig(carrierRegion, iCronetAppProvider2.getStoreIdcRuleJSON(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new a(iCronetAppProvider2));
        if (!TextUtils.isEmpty(carrierRegion)) {
            p = TTNetInit.getGetDomainConfigByRegion(carrierRegion);
        }
        Logger.d("TNCManager", "region: " + carrierRegion + " json: " + p);
    }

    private static void a(UrlBuilder urlBuilder) {
        Map<String, String> c;
        ITTNetDepend tTNetDepend = TTNetInit.getTTNetDepend();
        if (tTNetDepend == null || !ZeusTransformUtils.instanceOf(tTNetDepend, com.bytedance.ttnet.a.class) || (c = ((com.bytedance.ttnet.a) ZeusTransformUtils.preCheckCast(tTNetDepend, com.bytedance.ttnet.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()) == null || c.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, String>> it = c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            urlBuilder.addParam((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(glide.ac r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.f.c_.a(glide.ac, java.lang.String):void");
    }

    private void a(boolean z, long j, EnumC0108c enumC0108c) {
        if (this.n.hasMessages(10000)) {
            return;
        }
        Message obtainMessage = this.n.obtainMessage();
        obtainMessage.what = 10000;
        obtainMessage.arg1 = z ? 1 : 0;
        obtainMessage.arg2 = enumC0108c.a;
        if (j > 0) {
            this.n.sendMessageDelayed(obtainMessage, j);
        } else {
            this.n.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, EnumC0108c enumC0108c) {
        if (a() == null) {
            return;
        }
        if (Logger.debug()) {
            Logger.d("TNCManager", "doUpdateRemote, " + z);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (z || this.a + (r0.j * 1000) <= elapsedRealtime) {
            this.a = elapsedRealtime;
            AppConfig.getInstance(this.c).doRefresh(enumC0108c, false);
        } else if (Logger.debug()) {
            Logger.d("TNCManager", "doUpdateRemote, time limit");
        }
    }

    private boolean a(int i) {
        if (i < 100 || i >= 1000) {
            return true;
        }
        com.bytedance.ttnet.f.a a2 = a();
        if (a2 == null || TextUtils.isEmpty(a2.l)) {
            return false;
        }
        String str = a2.l;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(i);
        return str.contains(sb.toString());
    }

    public static boolean a(Context context, boolean z, EnumC0108c enumC0108c) {
        String str;
        String headerValueIgnoreCase;
        String headerValueIgnoreCase2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Logger.d("TNCManager", "getdomain internal, use retrofit okhttp: " + z + ", tnc source: " + enumC0108c);
        ArrayList arrayList = new ArrayList();
        if (AppConfig.getInstance(context2).getTncHostArrays() == null || AppConfig.getInstance(context2).getTncHostArrays().size() == 0) {
            arrayList.addAll(Arrays.asList(AppConfig.getInstance(context2).getConfigServers()));
        } else {
            arrayList.addAll(AppConfig.getInstance(context2).getTncHostArrays());
            for (String str2 : AppConfig.getInstance(context2).getConfigServers()) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            UrlBuilder urlBuilder = new UrlBuilder(Api.SCHEMA_HTTPS + ((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + "/get_domains/v5/");
            try {
                urlBuilder.addParam("abi", Build.VERSION.SDK_INT < 21 ? Build.CPU_ABI : Build.SUPPORTED_ABIS[0]);
                urlBuilder.addParam("tnc_src", enumC0108c.a);
                urlBuilder.addParam("okhttp_version", "4.0.68.2-tob");
                urlBuilder.addParam("ttnet_version", "4.0.68.2-tob");
                a(urlBuilder);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            HashMap hashMap = new HashMap();
            StoreRegionManager.inst().addStoreIdcHeaderForGetDomain(hashMap);
            if (z) {
                urlBuilder.addParam(com.bytedance.applog.server.Api.KEY_AID, TTNetInit.getTTNetDepend().getAppId());
                urlBuilder.addParam("device_platform", "android");
                if (TTNetInit.getCronetProvider() != null) {
                    urlBuilder.addParam(com.bytedance.applog.server.Api.KEY_VERSION_CODE, TTNetInit.getCronetProvider().getVersionCode());
                    urlBuilder.addParam(com.bytedance.applog.server.Api.KEY_CHANNEL, TTNetInit.getCronetProvider().getChannel());
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = hashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getValue(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        arrayList2.add(new Header((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                    }
                }
                String urlBuilder2 = urlBuilder.toString();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    Pair<String, String> parseUrl = UrlUtils.parseUrl(urlBuilder2, linkedHashMap);
                    String str3 = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str4 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    INetworkApi iNetworkApi = (INetworkApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createSsService(str3, INetworkApi.class), INetworkApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (iNetworkApi == null) {
                        continue;
                    } else {
                        Call<String> doGet = iNetworkApi.doGet(true, -1, str4, linkedHashMap, arrayList2, null);
                        try {
                            SsResponse<String> execute = doGet.execute();
                            List<Header> headers = execute.headers();
                            str = (String) ZeusTransformUtils.preCheckCast(execute.body(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            headerValueIgnoreCase = RetrofitUtils.getHeaderValueIgnoreCase(headers, StoreRegionManager.TNC_ETAG_HEADER);
                            headerValueIgnoreCase2 = RetrofitUtils.getHeaderValueIgnoreCase(headers, "x-tt-tnc-abtest");
                        } finally {
                            try {
                                if (doGet != null) {
                                    doGet.cancel();
                                }
                            } finally {
                            }
                        }
                        if (!StringUtils.isEmpty(str)) {
                            if (!StringUtils.isEmpty(headerValueIgnoreCase)) {
                                AppConfig.getInstance(context2).setTncEtag(headerValueIgnoreCase);
                            }
                            d().d.a(headerValueIgnoreCase2);
                            Logger.d("TNCManager", "okhttp tnc response success, etag is " + headerValueIgnoreCase);
                            boolean handleResponse = AppConfig.getInstance(context2).handleResponse(new JSONObject(str), enumC0108c, System.currentTimeMillis());
                            if (doGet != null) {
                                doGet.cancel();
                            }
                            return handleResponse;
                        }
                        if (doGet != null) {
                            doGet.cancel();
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                com.bytedance.ttnet.http.a aVar = new com.bytedance.ttnet.http.a();
                aVar.b = urlBuilder.toString();
                aVar.d = true;
                System.currentTimeMillis();
                try {
                    String a2 = com.bytedance.ttnet.http.b.a(aVar.b, hashMap, null, aVar);
                    System.currentTimeMillis();
                    if (!StringUtils.isEmpty(a2)) {
                        if (!StringUtils.isEmpty(aVar.f)) {
                            AppConfig.getInstance(context2).setTncEtag(aVar.f);
                        }
                        d().d.a(aVar.g);
                        return AppConfig.getInstance(context2).handleResponse(new JSONObject(a2), enumC0108c, System.currentTimeMillis());
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return false;
    }

    private boolean b(int i) {
        return i >= 200 && i < 400;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EnumC0108c c(int i) {
        if (i == 7) {
            return EnumC0108c.PORTRETRY;
        }
        if (i == 10) {
            return EnumC0108c.TTREGION;
        }
        if (i == 20) {
            return EnumC0108c.TTCRONET;
        }
        switch (i) {
            case VipRankSettingItem.LEVEL_VIP_UNSELECTED /* -2 */:
                return EnumC0108c.TTRESUME;
            case -1:
                return EnumC0108c.TTHardCode;
            case 0:
                return EnumC0108c.TTCACHE;
            case 1:
                return EnumC0108c.TTSERVER;
            case 2:
                return EnumC0108c.TTERROR;
            case 3:
                return EnumC0108c.TTPOLL;
            case 4:
                return EnumC0108c.TTTNC;
            default:
                return EnumC0108c.TTSERVER;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c() {
        return p;
    }

    public static synchronized c d() {
        c cVar;
        synchronized (c.class) {
            if (o == null) {
                o = new c();
            }
            cVar = o;
        }
        return cVar;
    }

    private void e() {
        SharedPreferences sharedPreferences = this.c.getSharedPreferences("ttnet_tnc_config", 0);
        this.e = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.f = sharedPreferences.getLong("tnc_probe_version", 0L);
    }

    private void f() {
        if (Logger.debug()) {
            Logger.d("TNCManager", "resetTNCControlState");
        }
        this.g = 0;
        this.h.clear();
        this.i.clear();
        this.j = 0;
        this.k.clear();
        this.l.clear();
    }

    public com.bytedance.ttnet.f.a a() {
        com.bytedance.ttnet.f.b bVar = this.d;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Deprecated
    public String a(String str) {
        return URLDispatcher.inst().handleHostMapping(str);
    }

    public synchronized void a(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!this.b) {
            this.c = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.m = z;
            this.d = new com.bytedance.ttnet.f.b(context2, z);
            if (z) {
                e();
            }
            if (Logger.debug()) {
                Logger.d("TNCManager", "initTnc, isMainProc: " + z + " probeCmd: " + this.e + " probeVersion: " + this.f);
            }
            this.b = true;
        }
    }

    public void a(JSONObject jSONObject, String str, String str2, boolean z) {
        boolean z2;
        com.bytedance.ttnet.f.b bVar;
        Logger.d("TNCManager", "data: " + jSONObject + " etag: " + str + " tncAttr: " + str2 + " needUpdateTnc: " + z);
        if (jSONObject == null || (bVar = this.d) == null) {
            z2 = false;
        } else {
            bVar.a("");
            z2 = this.d.a(jSONObject, EnumC0108c.TTSERVER, str, str2, System.currentTimeMillis());
        }
        if (!z || z2) {
            return;
        }
        Logger.d("TNCManager", "doUpdateRemote tnc");
        a(true, EnumC0108c.TTREGION);
    }

    public com.bytedance.ttnet.f.b b() {
        return this.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0128, code lost:
    
        if (r6.j <= 0) goto L71;
     */
    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void onOk3Response(glide.aa r7, glide.ac r8) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.f.c_.onOk3Response(glide.aa, glide.ac):void");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge
    public synchronized void onOk3Timeout(aa aaVar, Exception exc) {
        if (aaVar == null || exc == null) {
            return;
        }
        if (this.m) {
            if (NetworkUtils.isNetworkAvailable(this.c)) {
                t a2 = aaVar.a();
                String b2 = a2.b();
                String f = a2.f();
                String h = a2.h();
                String a3 = a(exc);
                if (HttpHost.DEFAULT_SCHEME_NAME.equals(b2) || "https".equals(b2)) {
                    if (TextUtils.isEmpty(f)) {
                        return;
                    }
                    if (!TextUtils.isEmpty(a3) && a3.contains("timeout") && a3.contains("time out") && !a3.contains("unreachable")) {
                        com.bytedance.ttnet.f.a a4 = a();
                        if (a4 != null && a4.a) {
                            Map<String, Integer> map = a4.c;
                            if (map != null && map.size() > 0 && a4.c.containsKey(f)) {
                                if (Logger.debug()) {
                                    Logger.d("TNCManager", "onOk3Timeout, url matched: " + b2 + "://" + f + "#" + a3 + " " + this.g + "#" + this.h.size() + "#" + this.i.size() + " " + this.j + "#" + this.k.size() + "#" + this.l.size());
                                }
                                this.g++;
                                this.h.put(h, 0);
                                this.i.put(f, 0);
                                if (this.g >= a4.d && this.h.size() >= a4.e && this.i.size() >= a4.f) {
                                    if (Logger.debug()) {
                                        Logger.d("TNCManager", "onOk3Timeout, url doUpate: " + b2 + "://" + f);
                                    }
                                    a(false, 0L, EnumC0108c.TTERROR);
                                    f();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

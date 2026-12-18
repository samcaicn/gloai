package com.bytedance.frameworks.baselib.network.http.storeregion;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ac;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StoreRegionManager {
    private static final String DISABLE_STORE_REGION = "disable_store_region";
    private static final String STORE_IDC = "store_idc";
    public static final String STORE_IDC_HEADER = "x-tt-store-idc";
    private static final String STORE_REGION = "store_region";
    private static final String STORE_REGION_DID = "store_region_did";
    public static final String STORE_REGION_DID_HEADER = "x-tt-store-region-did";
    private static final String STORE_REGION_DOMAIN = "add_store_idc_host_list";
    public static final String STORE_REGION_HEADER = "x-tt-store-region";
    public static final String STORE_REGION_LOCAL_HEADER = "x-tt-local-region";
    private static final String STORE_REGION_PATH = "update_store_idc_path_list";
    private static final String STORE_REGION_SP_NAME = "ttnet_store_region";
    private static final String STORE_REGION_SRC = "store_region_src";
    public static final String STORE_REGION_SRC_HEADER = "x-tt-store-region-src";
    private static final String STORE_REGION_UID = "store_region_uid";
    public static final String STORE_REGION_UID_HEADER = "x-tt-store-region-uid";
    private static final String TAG = "StoreRegionManager";
    public static final String TNC_ATTR_HEADER = "x-tt-tnc-attr";
    public static final String TNC_CONFIG_HEADER = "x-tt-tnc-config";
    public static final String TNC_ETAG_HEADER = "x-ss-etag";
    public static final String WITH_TNC_CONFIG_HEADER = "x-tt-with-tnc";
    private static volatile StoreRegionManager sInstance;
    private Context mContext;
    private StoreRegionBridge mStoreRegionBridge;
    private String mStoreRegion = "";
    private String mStoreIdc = "";
    private String mStoreRegionDid = "";
    private String mStoreRegionUid = "";
    private String mStoreRegionSrc = "";
    private String mStoreRegionLocal = "";
    private List<String> mStoreRegionPathList = new ArrayList();
    private List<String> mStoreRegionHostList = new ArrayList();
    private boolean mStoreRegionRuleEnabled = false;
    private boolean mDisableStoreRegion = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface StoreRegionCallback {
        void notifyStoreRegionUpdatedForCronet(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    private StoreRegionManager() {
    }

    private void UpdateCurrentStoreRegionAndSource() {
        String str;
        if (!this.mStoreRegionUid.isEmpty()) {
            this.mStoreRegion = this.mStoreRegionUid;
            str = Api.KEY_UID;
        } else if (!this.mStoreRegionDid.isEmpty()) {
            this.mStoreRegion = this.mStoreRegionDid;
            str = "did";
        } else if (this.mStoreRegionLocal.isEmpty()) {
            this.mStoreRegionSrc = "none";
            this.mStoreRegion = "";
            return;
        } else {
            this.mStoreRegion = this.mStoreRegionLocal;
            str = "local";
        }
        this.mStoreRegionSrc = str;
    }

    private void addExtraParamsForDidAndUidPath(Request request, Request.Builder builder, List<Header> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(request.getPath())) {
            return;
        }
        boolean z = false;
        Iterator<String> it = this.mStoreRegionPathList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (UrlUtils.matchPattern(request.getPath(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                z = true;
                break;
            }
        }
        if (z) {
            list2.add(!this.mStoreRegionDid.isEmpty() ? new Header(STORE_REGION_DID_HEADER, this.mStoreRegionDid) : new Header(STORE_REGION_DID_HEADER, "none"));
            list2.add(!this.mStoreRegionUid.isEmpty() ? new Header(STORE_REGION_UID_HEADER, this.mStoreRegionUid) : new Header(STORE_REGION_UID_HEADER, "none"));
            UrlBuilder urlBuilder = new UrlBuilder(request.getUrl());
            urlBuilder.addParam("okhttp_version", "4.0.68.2-tob");
            builder.url(urlBuilder.build());
        }
    }

    private boolean canUpdateStoreRegionFromPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = this.mStoreRegionPathList.iterator();
        while (it.hasNext()) {
            if (UrlUtils.matchPattern(str, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return true;
            }
        }
        return false;
    }

    private static String getHeaderValueIgnoreCase(HttpURLConnection httpURLConnection, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String headerField = httpURLConnection.getHeaderField(str);
        return TextUtils.isEmpty(headerField) ? httpURLConnection.getHeaderField(str.toLowerCase()) : headerField;
    }

    private String getStoreRegionChangeLog(ac acVar, String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str);
            jSONObject2.put("headers", acVar.g().toString());
            jSONObject.put("base", jSONObject2);
            jSONObject.put("report_time", System.currentTimeMillis());
            jSONObject.put("store_idc", this.mStoreIdc);
            jSONObject.put("store_region", this.mStoreRegion);
            jSONObject.put(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, this.mStoreRegionSrc);
            jSONObject.put("did_region", this.mStoreRegionDid);
            jSONObject.put("uid_region", this.mStoreRegionUid);
            jSONObject.put("local", this.mStoreRegionLocal);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static StoreRegionManager inst() {
        if (sInstance == null) {
            synchronized (StoreRegionManager.class) {
                if (sInstance == null) {
                    sInstance = new StoreRegionManager();
                }
            }
        }
        return sInstance;
    }

    private boolean isStoreRegionHeaderValid(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str2.equals(Api.KEY_UID) || str2.equals("did");
    }

    private boolean isStoreRegionSourceFromServer(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(Api.KEY_UID) || str.equals("did");
    }

    private void loadLocalConfig() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(STORE_REGION_SP_NAME, 0);
        this.mStoreIdc = sharedPreferences.getString("store_idc", "");
        this.mStoreRegion = sharedPreferences.getString("store_region", "");
        this.mStoreRegionUid = sharedPreferences.getString(STORE_REGION_UID, "");
        this.mStoreRegionDid = sharedPreferences.getString(STORE_REGION_DID, "");
        this.mStoreRegionSrc = sharedPreferences.getString(STORE_REGION_SRC, "");
        this.mDisableStoreRegion = sharedPreferences.getBoolean(DISABLE_STORE_REGION, false);
        UpdateCurrentStoreRegionAndSource();
        this.mStoreRegionBridge.onStoreIdcChanged(this.mStoreIdc, this.mStoreRegion, this.mStoreRegionSrc);
        Logger.d(TAG, "Init idc: " + this.mStoreIdc + " region: " + this.mStoreRegion + " source: " + this.mStoreRegionSrc + " did: " + this.mStoreRegionDid + " uid: " + this.mStoreRegionUid + " local: " + this.mStoreRegionLocal);
    }

    public void addStoreIdcHeaderForGetDomain(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!this.mStoreRegionRuleEnabled || this.mDisableStoreRegion || map2 == null) {
            return;
        }
        if (!this.mStoreIdc.isEmpty()) {
            map2.put(STORE_IDC_HEADER, this.mStoreIdc);
        }
        if (!this.mStoreRegion.isEmpty()) {
            map2.put(STORE_REGION_HEADER, this.mStoreRegion);
        }
        if (this.mStoreRegionSrc.isEmpty()) {
            return;
        }
        map2.put(STORE_REGION_SRC_HEADER, this.mStoreRegionSrc);
    }

    public Request addStoreRegionHeaderForOkHttp(Request request) {
        Header header;
        if (!this.mStoreRegionRuleEnabled || this.mDisableStoreRegion || TextUtils.isEmpty(request.getHost())) {
            return null;
        }
        boolean z = false;
        Iterator<String> it = this.mStoreRegionHostList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (UrlUtils.matchPattern(request.getHost(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                z = true;
                break;
            }
        }
        if (!z) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (request.getHeaders() != null) {
            arrayList.addAll(request.getHeaders());
        }
        if (!TextUtils.isEmpty(this.mStoreIdc)) {
            arrayList.add(new Header(STORE_IDC_HEADER, this.mStoreIdc));
        }
        if (TextUtils.isEmpty(this.mStoreRegion)) {
            header = new Header(STORE_REGION_LOCAL_HEADER, MagicNumber.UNKNOWN);
        } else {
            if (!isStoreRegionSourceFromServer(this.mStoreRegionSrc)) {
                if (this.mStoreRegionSrc.equals("local")) {
                    header = new Header(STORE_REGION_LOCAL_HEADER, this.mStoreRegionLocal);
                }
                Request.Builder newBuilder = request.newBuilder();
                addExtraParamsForDidAndUidPath(request, newBuilder, arrayList);
                newBuilder.headers(arrayList);
                return newBuilder.build();
            }
            arrayList.add(new Header(STORE_REGION_HEADER, this.mStoreRegion));
            header = new Header(STORE_REGION_SRC_HEADER, this.mStoreRegionSrc);
        }
        arrayList.add(header);
        Request.Builder newBuilder2 = request.newBuilder();
        addExtraParamsForDidAndUidPath(request, newBuilder2, arrayList);
        newBuilder2.headers(arrayList);
        return newBuilder2.build();
    }

    public void disableStoreRegionByTnc(boolean z) {
        Context context = this.mContext;
        if (context == null || !this.mStoreRegionRuleEnabled || this.mDisableStoreRegion == z) {
            return;
        }
        this.mDisableStoreRegion = z;
        SharedPreferences.Editor edit = context.getSharedPreferences(STORE_REGION_SP_NAME, 0).edit();
        edit.putBoolean(DISABLE_STORE_REGION, this.mDisableStoreRegion);
        edit.apply();
    }

    public String getStoreRegion() {
        return this.mStoreRegion;
    }

    public String getStoreRegionSrc() {
        return this.mStoreRegionSrc;
    }

    public void initStoreRegionRuleConfig(String str, String str2, Context context, StoreRegionBridge storeRegionBridge) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StoreRegionBridge storeRegionBridge2 = (StoreRegionBridge) ZeusTransformUtils.wrapperContextForParams(storeRegionBridge, StoreRegionBridge.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Logger.d(TAG, "rule json: " + str2);
        if (TextUtils.isEmpty(str2) || context2 == null || storeRegionBridge2 == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONArray optJSONArray = jSONObject.optJSONArray(STORE_REGION_PATH);
            for (int i = 0; i < optJSONArray.length(); i++) {
                String string = optJSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    this.mStoreRegionPathList.add(string);
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray(STORE_REGION_DOMAIN);
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                String string2 = optJSONArray2.getString(i2);
                if (!TextUtils.isEmpty(string2)) {
                    this.mStoreRegionHostList.add(string2);
                }
            }
            this.mContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mStoreRegionBridge = storeRegionBridge2;
            if (!TextUtils.isEmpty(str)) {
                this.mStoreRegionLocal = str;
            }
            if (this.mStoreRegionPathList.isEmpty() || this.mStoreRegionPathList.isEmpty()) {
                return;
            }
            this.mStoreRegionRuleEnabled = true;
            loadLocalConfig();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public boolean isStoreRegionRuleEnabled() {
        return this.mStoreRegionRuleEnabled && !this.mDisableStoreRegion;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:14|(7:20|21|22|23|24|25|26)|33|22|23|24|25|26) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ba, code lost:
    
        r10.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateStoreRegionForCronet(java.net.HttpURLConnection r10, byte[] r11, com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager.StoreRegionCallback r12) {
        /*
            r9 = this;
            java.lang.Class<com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager$StoreRegionCallback> r0 = com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager.StoreRegionCallback.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            r0 = r12
            com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager$StoreRegionCallback r0 = (com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager.StoreRegionCallback) r0
            if (r10 == 0) goto Lc4
            boolean r12 = r9.mStoreRegionRuleEnabled
            if (r12 == 0) goto Lc4
            boolean r12 = r9.mDisableStoreRegion
            if (r12 == 0) goto L17
            goto Lc4
        L17:
            java.net.URL r12 = r10.getURL()
            java.lang.String r12 = r12.getPath()
            boolean r12 = r9.canUpdateStoreRegionFromPath(r12)
            if (r12 != 0) goto L26
            return
        L26:
            java.lang.String r12 = "x-tt-store-region"
            java.lang.String r2 = getHeaderValueIgnoreCase(r10, r12)
            java.lang.String r12 = "x-tt-store-region-src"
            java.lang.String r3 = getHeaderValueIgnoreCase(r10, r12)
            boolean r12 = r9.isStoreRegionHeaderValid(r2, r3)
            if (r12 != 0) goto L39
            return
        L39:
            java.lang.String r12 = "x-tt-store-idc"
            java.lang.String r1 = getHeaderValueIgnoreCase(r10, r12)
            java.lang.String r12 = "x-tt-with-tnc"
            java.lang.String r12 = getHeaderValueIgnoreCase(r10, r12)
            java.lang.String r4 = "x-tt-tnc-attr"
            java.lang.String r4 = getHeaderValueIgnoreCase(r10, r4)
            java.lang.String r5 = "x-ss-etag"
            java.lang.String r5 = getHeaderValueIgnoreCase(r10, r5)
            java.lang.String r6 = "x-tt-tnc-config"
            java.lang.String r6 = getHeaderValueIgnoreCase(r10, r6)
            boolean r7 = android.text.TextUtils.isEmpty(r12)
            if (r7 != 0) goto L96
            java.lang.String r7 = "1"
            boolean r12 = r12.equals(r7)
            if (r12 == 0) goto L96
            boolean r12 = android.text.TextUtils.isEmpty(r4)
            if (r12 != 0) goto L96
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch: org.json.JSONException -> L92
            java.lang.String r7 = new java.lang.String     // Catch: org.json.JSONException -> L92
            r7.<init>(r11)     // Catch: org.json.JSONException -> L92
            r12.<init>(r7)     // Catch: org.json.JSONException -> L92
            java.lang.String r11 = "tnc_data"
            java.lang.String r11 = r12.getString(r11)     // Catch: org.json.JSONException -> L92
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L92
            r12.<init>()     // Catch: org.json.JSONException -> L92
            java.lang.String r7 = "{\"data\": "
            r12.append(r7)     // Catch: org.json.JSONException -> L92
            r12.append(r11)     // Catch: org.json.JSONException -> L92
            java.lang.String r11 = "}"
            r12.append(r11)     // Catch: org.json.JSONException -> L92
            java.lang.String r11 = r12.toString()     // Catch: org.json.JSONException -> L92
            goto L98
        L92:
            r11 = move-exception
            r11.printStackTrace()
        L96:
            java.lang.String r11 = ""
        L98:
            r7 = r11
            java.net.URL r11 = r10.getURL()
            java.lang.String r11 = r11.toString()
            java.util.Map r10 = r10.getHeaderFields()
            java.lang.String r10 = r10.toString()
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            java.lang.String r8 = "url"
            r12.put(r8, r11)     // Catch: org.json.JSONException -> Lb9
            java.lang.String r11 = "headers"
            r12.put(r11, r10)     // Catch: org.json.JSONException -> Lb9
            goto Lbd
        Lb9:
            r10 = move-exception
            r10.printStackTrace()
        Lbd:
            java.lang.String r8 = r12.toString()
            r0.notifyStoreRegionUpdatedForCronet(r1, r2, r3, r4, r5, r6, r7, r8)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager.updateStoreRegionForCronet(java.net.HttpURLConnection, byte[], com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager$StoreRegionCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateStoreRegionForOkHttp(glide.ac r16, java.lang.String r17, byte[] r18) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager.updateStoreRegionForOkHttp(glide.ac, java.lang.String, byte[]):void");
    }
}

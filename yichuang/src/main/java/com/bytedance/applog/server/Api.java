package com.bytedance.applog.server;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.sampling.EventSampling;
import com.bytedance.applog.store.Pack;
import com.bytedance.applog.util.BDNetworkTagManagerHelper;
import com.bytedance.applog.util.EncryptUtils;
import com.bytedance.applog.util.JsonUtils;
import com.bytedance.bdinstall.aq;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Api {
    private static final String BLOCK_LIST_KEY = "blocklist";
    private static final String BLOCK_LIST_V1 = "v1";
    private static final String BLOCK_LIST_V3 = "v3";
    private static final int CODE_HTTP_RESP_404 = 404;
    public static final String COL_CAT = "category";
    public static final String COL_EXT_VALUE = "ext_value";
    public static final String COL_FORWARD = "forward";
    public static final String COL_LABEL = "label";
    public static final String COL_PARAM = "params";
    public static final String COL_PRIORITY = "priority";
    public static final String COL_TAG = "tag";
    public static final String COL_VALUE = "value";
    public static final String CONTENT_TYPE = "application/json; charset=utf-8";
    public static final String FORBID_REPORT_PHONE_DETAIL_INFO = "forbid_report_phone_detail_info";
    public static final int HTTP_INIT = 10;
    public static final int HTTP_RESP_EXCEPTION_OTHER_CODE = 14;
    public static final int HTTP_RESP_LATE_PROPERTY_NOT_INIT = 15;
    public static final int HTTP_RESP_MAGIC_TAG_ERROR = 12;
    public static final int HTTP_RESP_MESSAGE_ERROR = 13;
    public static final int HTTP_RESP_NULL = 11;
    public static final String KEY_AB_SDK_VERSION = "ab_sdk_version";
    public static final String KEY_ACTIVITES = "activites";
    public static final String KEY_AID = "aid";
    public static final String KEY_APP_VERSION = "app_version";
    public static final String KEY_BG_SESSION = "bg_session";
    public static final String KEY_CHANNEL = "channel";
    public static final String KEY_C_UDID = "clientudid";
    public static final String KEY_DATETIME = "datetime";
    public static final String KEY_DEVICE_ID = "device_id";
    public static final String KEY_DISABLE_PERSONALIZATION = "disable_personalization";
    public static final String KEY_DURATION = "duration";
    public static final String KEY_ENCRYPT_RESP_IV = "iv";
    public static final String KEY_ENCRYPT_RESP_KEY = "key";
    public static final String KEY_EVENT_INDEX = "tea_event_index";
    public static final String KEY_EVENT_UID_ENABLE = "uid_enable";
    public static final String KEY_EXPECTED_BATCH_INTERVAL = "expected_batch_interval";
    public static final String KEY_FROM_SESSION = "from_session";
    public static final String KEY_GEN_TIME = "_gen_time";
    public static final String KEY_HEADER = "header";
    public static final String KEY_IMPRESSION = "item_impression";
    public static final String KEY_INSTALL_ID = "install_id";
    public static final String KEY_LAUNCH = "launch";
    public static final String KEY_LAUNCH_FROM = "launch_from";
    public static final String KEY_LOCAL_TIME = "local_time";
    public static final String KEY_LOCAL_TIME_MS = "local_time_ms";
    public static final String KEY_LOG_BACK = "log_back";
    public static final String KEY_MAGIC = "magic_tag";
    public static final String KEY_MISC = "log_data";
    private static final String KEY_MSG = "message";
    public static final String KEY_OPEN_UDID = "openudid";
    public static final String KEY_OPTIONS = "options";
    public static final String KEY_SDK_VERSION = "sdk_version";
    public static final String KEY_SDK_VERSION_CODE = "sdk_version_code";
    public static final String KEY_SDK_VERSION_NAME = "sdk_version_name";
    private static final String KEY_SERVER_TIME = "server_time";
    public static final String KEY_SESSION_ID = "session_id";
    public static final String KEY_SESSION_TYPE = "session_type";
    public static final String KEY_SET_COOKIE = "Set-Cookie";
    public static final String KEY_SIG_HASH = "sig_hash";
    public static final String KEY_SSID = "ssid";
    public static final String KEY_TERMINATE = "terminate";
    public static final String KEY_TIME_SYNC = "time_sync";
    public static final String KEY_TOUCH_POINT = "touch_point";
    public static final String KEY_TO_SESSION = "to_session";
    public static final String KEY_UID = "uid";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_USER_IS_AUTH = "user_is_auth";
    public static final String KEY_USER_IS_LOGIN = "user_is_login";
    public static final String KEY_USER_TYPE = "user_type";
    public static final String KEY_USER_UNIQUE_ID = "user_unique_id";
    public static final String KEY_V1 = "event";
    public static final String KEY_V3 = "event_v3";
    public static final String KEY_VERSION_CODE = "version_code";
    private static final int LENGTH_MAX = 10240;
    public static final int METHOD_GET = 0;
    public static final int METHOD_POST = 1;
    public static final String MSG_MAGIC = "ss_app_log";
    private static final String MSG_OK = "success";
    protected final AppLogInstance appLogInstance;
    protected final EncryptUtils encryptUtils;
    public JSONObject mTimeSync;
    private static final List<String> logTags = Collections.singletonList("Api");
    private static final String[] HTTP_METHOD = {"GET", "POST"};

    public static boolean checkIfJamMsg(int i) {
        return i >= 500 && i < 600;
    }

    public static boolean checkIfResp404(int i) {
        return 404 == i;
    }

    public Api(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
        this.encryptUtils = new EncryptUtils(appLogInstance);
    }

    public EncryptUtils getEncryptUtils() {
        return this.encryptUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class HttpResp {
        byte[] mRespByteArray;
        String mRespStr;
        int mType;

        HttpResp(int i) {
            this.mType = 0;
            this.mType = i;
        }
    }

    public static String filterQuery(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        HashMap hashMap = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                hashMap.put(str2, queryParameter);
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            buildUpon.appendQueryParameter(str3, (String) ZeusTransformUtils.preCheckCast(hashMap.get(str3), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return buildUpon.build().toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0287 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0294 A[Catch: all -> 0x029d, TRY_ENTER, TryCatch #5 {all -> 0x029d, blocks: (B:78:0x0272, B:81:0x0294, B:82:0x029c), top: B:77:0x0272 }] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.applog.server.Api.HttpResp httpRequestInner(int r17, java.lang.String r18, java.util.HashMap<java.lang.String, java.lang.String> r19, byte[] r20, int r21) throws com.bytedance.bdinstall.aq {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.server.Api.httpRequestInner(int, java.lang.String, java.util.HashMap, byte[], int):com.bytedance.applog.server.Api$HttpResp");
    }

    public String http(int i, String str, HashMap<String, String> hashMap, byte[] bArr) throws aq {
        return httpRequestInner(i, str, hashMap, bArr, 0).mRespStr;
    }

    public byte[] httpStream(int i, String str, HashMap<String, String> hashMap, byte[] bArr) throws aq {
        return httpRequestInner(i, str, hashMap, bArr, 1).mRespByteArray;
    }

    public JSONObject eventVerify(String str, JSONObject jSONObject) {
        String str2;
        JSONObject jSONObject2;
        HashMap<String, String> headers = getHeaders(false, false, -1, null);
        String uuid = UUID.randomUUID().toString();
        sendRequestStart2DevTools(str, uuid, jSONObject, 1, headers);
        try {
            str2 = this.appLogInstance.getNetClient().post(this.encryptUtils.encryptUrl(str), this.encryptUtils.transformStrToByte(jSONObject.toString()), headers);
        } catch (Throwable th) {
            this.appLogInstance.getMonitor().record(MonitorKey.register, MonitorState.f_net);
            this.appLogInstance.getLogger().error(11, "Send event to et failed", th, new Object[0]);
            str2 = null;
        }
        if (str2 != null) {
            try {
                jSONObject2 = new JSONObject(str2);
                try {
                    updateTimeDiff(jSONObject2);
                    sendRequestEnd2DevTools(uuid, 200, jSONObject2.toString().getBytes("UTF-8"), null);
                } catch (Throwable th2) {
                    th = th2;
                    this.appLogInstance.getLogger().error(11, "Parse et response failed", th, new Object[0]);
                    sendRequestEnd2DevTools(uuid, -1, null, "Parse et response failed");
                    return jSONObject2;
                }
            } catch (Throwable th3) {
                th = th3;
                jSONObject2 = null;
            }
            return jSONObject2;
        }
        this.appLogInstance.getMonitor().record(MonitorKey.register, MonitorState.f_resp_error);
        this.appLogInstance.getLogger().error(11, "Et response invalid", new Object[0]);
        sendRequestEnd2DevTools(uuid, -1, null, "Empty et response");
        return null;
    }

    public static void addParams(StringBuilder sb, String str, String str2) {
        if (sb == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (sb.toString().indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        sb.append(str);
        sb.append("=");
        sb.append(Uri.encode(str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0233  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r35v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int send(java.lang.String[] r30, byte[] r31, com.bytedance.applog.engine.Engine r32, java.lang.String[] r33, int r34, java.lang.String r35, java.util.Map<java.lang.String, java.lang.String> r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.server.Api.send(java.lang.String[], byte[], com.bytedance.applog.engine.Engine, java.lang.String[], int, java.lang.String, java.util.Map, boolean):int");
    }

    public boolean trySendForward(String str, Pack pack) {
        JSONObject jSONObject;
        if (pack == null || TextUtils.isEmpty(str)) {
            return true;
        }
        HashMap<String, String> headers = getHeaders(false, true, pack.encodeType, pack.encodeHeaders);
        String uuid = UUID.randomUUID().toString();
        if (this.appLogInstance.isDebugMode()) {
            try {
                jSONObject = new JSONObject(new String(pack.data));
            } catch (Throwable unused) {
                jSONObject = null;
            }
            sendRequestStart2DevTools(str, uuid, jSONObject, 1, headers);
        }
        try {
            String post = this.appLogInstance.getNetClient().post(str, pack.data, headers);
            this.appLogInstance.getLogger().debug(11, logTags, "trySendForward resp:{} ", post);
            sendRequestEnd2DevTools(uuid, TextUtils.isEmpty(post) ? -1 : 200, TextUtils.isEmpty(post) ? null : post.getBytes("UTF-8"), null);
            return true;
        } catch (Throwable th) {
            this.appLogInstance.getLogger().error(11, logTags, "trySendForward failed ", th, new Object[0]);
            this.appLogInstance.getMonitor().record(MonitorKey.log_send, MonitorState.f_forward_err);
            sendRequestEnd2DevTools(uuid, -1, null, "Send forward log error");
            return false;
        }
    }

    private void updateTimeDiff(JSONObject jSONObject) {
        try {
            long optLong = jSONObject.optLong(KEY_SERVER_TIME);
            if (optLong > 0) {
                final JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(KEY_SERVER_TIME, optLong);
                jSONObject2.put(KEY_LOCAL_TIME, System.currentTimeMillis() / 1000);
                this.mTimeSync = jSONObject2;
                if (LogUtils.isDisabled()) {
                    return;
                }
                LogUtils.sendJsonFetcher("server_time_sync", new EventBus.DataFetcher() { // from class: com.bytedance.applog.server.Api.1
                    @Override // com.bytedance.applog.log.EventBus.DataFetcher
                    public Object fetch() {
                        JSONObject jSONObject3 = new JSONObject();
                        JsonUtils.mergeJsonObject(jSONObject2, jSONObject3);
                        try {
                            jSONObject3.put("appId", Api.this.appLogInstance.getAppId());
                        } catch (Throwable unused) {
                        }
                        return jSONObject3;
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    private HashMap<String, String> getHeaders(boolean z, boolean z2, int i, String str) {
        HashMap<String, String> hashMap = new HashMap<>(2);
        if (this.appLogInstance.getEncryptAndCompress()) {
            hashMap.put(UrlUtils.CONTENT_TYPE, "application/octet-stream;tt-data=a");
        } else {
            hashMap.put(UrlUtils.CONTENT_TYPE, "application/json; charset=utf-8");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap.put(str2, jSONObject.optString(str2));
                }
            } catch (Throwable unused) {
                if (i == 0) {
                    hashMap.put("log-encode-type", "gzip");
                } else if (i == 1 || i == 2) {
                    hashMap.put("log-encode-type", MagicNumber.ZSTD);
                    hashMap.put("log-encode-token", String.valueOf(0));
                }
            }
        }
        if (!z2) {
            BDNetworkTagManagerHelper.addHeader(hashMap, z);
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject config(java.lang.String r12, org.json.JSONObject r13) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.server.Api.config(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject abConfig(java.lang.String r10, org.json.JSONObject r11) {
        /*
            r9 = this;
            r0 = 0
            r1 = -1
            r2 = 0
            java.util.HashMap r1 = r9.getHeaders(r0, r0, r1, r2)
            com.bytedance.applog.AppLogInstance r3 = r9.appLogInstance     // Catch: java.lang.Throwable -> L1c
            com.bytedance.bdinstall.ae r3 = r3.getNetClient()     // Catch: java.lang.Throwable -> L1c
            com.bytedance.applog.util.EncryptUtils r4 = r9.encryptUtils     // Catch: java.lang.Throwable -> L1c
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L1c
            byte[] r11 = r4.transformStrToByte(r11)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r10 = r3.post(r10, r11, r1)     // Catch: java.lang.Throwable -> L1c
            goto L3d
        L1c:
            r10 = move-exception
            r7 = r10
            com.bytedance.applog.AppLogInstance r10 = r9.appLogInstance
            com.bytedance.applog.monitor.AppLogMonitor r10 = r10.getMonitor()
            com.bytedance.applog.monitor.MonitorKey r11 = com.bytedance.applog.monitor.MonitorKey.ab_config
            com.bytedance.applog.monitor.MonitorState r1 = com.bytedance.applog.monitor.MonitorState.f_net
            r10.record(r11, r1)
            com.bytedance.applog.AppLogInstance r10 = r9.appLogInstance
            com.bytedance.applog.log.IAppLogLogger r3 = r10.getLogger()
            r4 = 11
            java.util.List<java.lang.String> r5 = com.bytedance.applog.server.Api.logTags
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r6 = "Request abconfig failed"
            r3.error(r4, r5, r6, r7, r8)
            r10 = r2
        L3d:
            if (r10 == 0) goto L60
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4b
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L4b
            r9.updateTimeDiff(r11)     // Catch: java.lang.Throwable -> L48
            goto L61
        L48:
            r10 = move-exception
            r7 = r10
            goto L4e
        L4b:
            r10 = move-exception
            r7 = r10
            r11 = r2
        L4e:
            com.bytedance.applog.AppLogInstance r10 = r9.appLogInstance
            com.bytedance.applog.log.IAppLogLogger r3 = r10.getLogger()
            r4 = 11
            java.util.List<java.lang.String> r5 = com.bytedance.applog.server.Api.logTags
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r6 = "Parse ab response failed"
            r3.error(r4, r5, r6, r7, r8)
            goto L61
        L60:
            r11 = r2
        L61:
            if (r11 == 0) goto L75
            java.lang.String r10 = "message"
            java.lang.String r1 = ""
            java.lang.String r10 = r11.optString(r10, r1)
            java.lang.String r1 = "success"
            boolean r10 = r1.equals(r10)
            if (r10 == 0) goto L75
            r10 = 1
            goto L76
        L75:
            r10 = 0
        L76:
            if (r10 == 0) goto L7f
            java.lang.String r10 = "data"
            org.json.JSONObject r10 = r11.optJSONObject(r10)
            return r10
        L7f:
            com.bytedance.applog.AppLogInstance r10 = r9.appLogInstance
            com.bytedance.applog.monitor.AppLogMonitor r10 = r10.getMonitor()
            com.bytedance.applog.monitor.MonitorKey r11 = com.bytedance.applog.monitor.MonitorKey.ab_config
            com.bytedance.applog.monitor.MonitorState r1 = com.bytedance.applog.monitor.MonitorState.f_resp_error
            r10.record(r11, r1)
            com.bytedance.applog.AppLogInstance r10 = r9.appLogInstance
            com.bytedance.applog.log.IAppLogLogger r10 = r10.getLogger()
            r11 = 11
            java.util.List<java.lang.String> r1 = com.bytedance.applog.server.Api.logTags
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r3 = "Ab response is invalid"
            r10.error(r11, r1, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.server.Api.abConfig(java.lang.String, org.json.JSONObject):org.json.JSONObject");
    }

    public static JSONObject getHeader(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_AID, str);
        jSONObject.put("os", "Android");
        jSONObject.put("os_version", String.valueOf(Build.VERSION.SDK_INT));
        jSONObject.put(KEY_SDK_VERSION, "5.6.10-bugfix.5");
        jSONObject.put(KEY_APP_VERSION, str2);
        return jSONObject;
    }

    public void fillKeyIvForEncryptResp(JSONObject jSONObject, boolean z) {
        boolean z2;
        JSONObject optJSONObject;
        try {
            if (z) {
                if (this.appLogInstance.getEnableEventUserId()) {
                    jSONObject.put(KEY_EVENT_UID_ENABLE, 1);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.appLogInstance.isEnableEventSampling()) {
                    jSONObject.put(EventSampling.KEY_SAMPLING_ENABLE, 1);
                    if (this.appLogInstance.getSamplingFilter() != null && (optJSONObject = jSONObject.optJSONObject(KEY_HEADER)) != null) {
                        optJSONObject.put(EventSampling.KEY_SAMPLING_VERSION, this.appLogInstance.getSamplingFilter().getSamplingVersion());
                        jSONObject.put(KEY_HEADER, optJSONObject);
                    }
                }
            } else if (this.appLogInstance.getInitConfig() == null || !this.appLogInstance.getInitConfig().isEventFilterEnable()) {
                z2 = false;
            } else {
                jSONObject.put(EncryptUtils.KEY_EVENT_FILTER, 1);
                z2 = true;
            }
            if (z2 && this.appLogInstance.getEncryptAndCompress()) {
                String[] genRandomKeyAndIv = EncryptUtils.genRandomKeyAndIv();
                if (EncryptUtils.isValidKeyIv(genRandomKeyAndIv)) {
                    jSONObject.put(KEY_ENCRYPT_RESP_KEY, genRandomKeyAndIv[0]);
                    jSONObject.put(KEY_ENCRYPT_RESP_IV, genRandomKeyAndIv[1]);
                }
            }
        } catch (JSONException e) {
            this.appLogInstance.getLogger().error(11, logTags, "fillKeyIvForEncryptResp error", e, new Object[0]);
        }
    }

    public void sendRequestStart2DevTools(String str, String str2, JSONObject jSONObject, int i, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("do_request_begin", new EventBus.DataFetcher(this, map2, str2, str, jSONObject, i, System.currentTimeMillis()) { // from class: com.bytedance.applog.server.Api.2
            final /* synthetic */ Api this$0;
            final /* synthetic */ JSONObject val$body;
            final /* synthetic */ Map val$headers;
            final /* synthetic */ int val$method;
            final /* synthetic */ String val$requestId;
            final /* synthetic */ long val$startTimestamp;
            final /* synthetic */ String val$url;

            {
                Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$headers = map3;
                this.val$requestId = str2;
                this.val$url = str;
                this.val$body = jSONObject;
                this.val$method = i;
                this.val$startTimestamp = r9;
            }

            @Override // com.bytedance.applog.log.EventBus.DataFetcher
            public Object fetch() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                Map map3 = this.val$headers;
                if (map3 != null) {
                    try {
                        Iterator it = map3.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            jSONObject3.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
                        }
                    } catch (Throwable unused) {
                    }
                }
                try {
                    jSONObject2.put("appId", this.this$0.appLogInstance.getAppId());
                    jSONObject2.put("nid", this.val$requestId);
                    jSONObject2.put("url", this.val$url);
                    jSONObject2.put("data", this.val$body);
                    jSONObject2.put(Api.KEY_HEADER, jSONObject3);
                    jSONObject2.put("method", this.val$method);
                    jSONObject2.put("time", this.val$startTimestamp);
                } catch (Throwable unused2) {
                }
                return jSONObject2;
            }
        });
    }

    public void sendRequestEnd2DevTools(final String str, final int i, final byte[] bArr, final String str2) {
        if (LogUtils.isDisabled()) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        LogUtils.sendJsonFetcher("do_request_end", new EventBus.DataFetcher() { // from class: com.bytedance.applog.server.Api.3
            @Override // com.bytedance.applog.log.EventBus.DataFetcher
            public Object fetch() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("appId", Api.this.appLogInstance.getAppId());
                    jSONObject.put("nid", str);
                    jSONObject.put("statusCode", i);
                    jSONObject.put("responseByte", bArr);
                    jSONObject.put("responseString", str2);
                    jSONObject.put("time", currentTimeMillis);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }
}

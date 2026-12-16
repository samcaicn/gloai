package com.bytedance.applog.store;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.CompressResult;
import com.bytedance.applog.engine.Session;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.applog.isolate.DataIsolateUtils;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.monitor.AppLogMonitor;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.priority.EventPriorityItem;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.util.DateUtils;
import com.bytedance.applog.util.JsonUtils;
import com.bytedance.applog.util.Utils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Pack extends BaseData {
    private static final String COL_DATA = "_data";
    private static final String COL_DATA_JSON = "data_json";
    private static final String COL_ENCODE_HEADERS = "encode_headers";
    private static final String COL_ENCODE_TYPE = "encode_type";
    private static final String COL_EVENT_COUNT = "event_count";
    public static final String COL_EVENT_LOCAL_IDS = "e_ids";
    static final String COL_FAIL = "_fail";
    static final String COL_ISOLATE_KEY = "isolate_key";
    static final String COL_ISOLATE_KEY_VALUE = "isolate_key_value";
    private static final String COL_IV_ENCRYPT_LOG_RESP = "iv";
    private static final String COL_KEY_ENCRYPT_LOG_RESP = "key";
    private static final SimpleDateFormat DATE_FORMAT_LAUNCH = DateUtils.getDateFormat();
    private static final boolean DEBUG_ACTIVITY = true;
    private static final String FLAG_FOREGROUND_LAUNCH = "foreground_launch";
    public static final String JSON_PARAM_EVENT_V1_COUNT = "EVENT_V1";
    public static final String JSON_PARAM_EVENT_V3_COUNT = "EVENT_V3";
    public static final String JSON_PARAM_IMPRESSION_COUNT = "IMPRESSION";
    public static final String JSON_PARAM_LAUNCH_COUNT = "LAUNCH";
    public static final String JSON_PARAM_MISC_COUNT = "MISC";
    public static final String JSON_PARAM_PAGE_COUNT = "PAGE";
    public static final String JSON_PARAM_TERMINATE_COUNT = "TERMINATE";
    private static final String KEY_HEADER = "header";
    static final String KEY_IMPRESSION = "item_impression";
    private static final String KEY_LAUNCH = "launch";
    private static final String KEY_LAUNCH_FROM = "launch_from";
    private static final String KEY_MISC = "log_data";
    private static final String KEY_PAGES = "activites";
    private static final String KEY_REQUEST_FROM = "request_from";
    private static final String KEY_TERMINATE = "terminate";
    private static final String KEY_V1 = "event";
    private static final String KEY_V3 = "event_v3";
    public static final int REQUEST_FROM_BACKGROUND_SESSION_START = 9;
    public static final int REQUEST_FROM_BACKGROUND_TIMER = 6;
    public static final int REQUEST_FROM_EMPTY = 0;
    public static final int REQUEST_FROM_EVENT_SIZE_OVERFLOW = 5;
    public static final int REQUEST_FROM_FLUSH = 4;
    public static final int REQUEST_FROM_FORGROUND_SESSION_END = 3;
    public static final int REQUEST_FROM_FORGROUND_SESSION_START = 1;
    public static final int REQUEST_FROM_HUNGER_REPORT = 12;
    public static final int REQUEST_FROM_OLD_APPLOG_DATA = 11;
    public static final int REQUEST_FROM_REAL_TIME = 8;
    public static final int REQUEST_FROM_START_WITH_DID = 7;
    public static final int REQUEST_FROM_SWITCH_UUID = 10;
    public static final int REQUEST_FROM_TIMER = 2;
    static final String TABLE = "pack";
    public byte[] data;
    public String encodeHeaders;
    public int encodeType;
    private String eventCountJSON;
    private String eventLocalIds;
    int fail;
    public int failHttpCode;
    private String isolateKey;
    private String isolateKeyValue;
    private String mDataJsonStr;
    JSONArray mEventMiscs;
    JSONArray mEventV3s;
    JSONArray mEvents;
    private JSONObject mHeader;
    private JSONArray mImpression;
    private String mIvEncryptLogResp;
    private String mKeyEncryptLogResp;
    Launch mLaunch;
    long mMaxEventId;
    long mMaxEventV3Id;
    long mMaxMiscId;
    JSONArray mPages;
    Terminate mTerm;
    private JSONObject migrateValue;
    private EventPriorityItem priorityItem;
    private JSONArray terminateJsonArray;
    private int priorityVersion = 0;
    private int mRequestFrom = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.applog.store.BaseData
    public String getTableName() {
        return TABLE;
    }

    public static Pack fromMigrateValue(String str, JSONObject jSONObject, long j, JSONObject jSONObject2) {
        Pack pack = new Pack();
        pack.setTs(j);
        pack.setAppId(str);
        pack.setHeader(jSONObject);
        pack.setMigrateValue(jSONObject2);
        return pack;
    }

    public static Pack fromTerminateArray(String str, JSONObject jSONObject, JSONArray jSONArray, int i) {
        Pack pack = new Pack();
        pack.setTs(0L);
        pack.setAppId(str);
        pack.setHeader(jSONObject);
        pack.setRequestFrom(i);
        pack.setTerminateJsonArray(jSONArray);
        return pack;
    }

    public static Pack realTimePack(AppLogInstance appLogInstance, List<BaseData> list, JSONObject jSONObject, EventPriorityItem eventPriorityItem) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Pack pack = new Pack();
        try {
            JSONArray[] jSONArrayArr = {null, new JSONArray(), null};
            long[] jArr = new long[3];
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                JSONObject packJson = ((BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toPackJson();
                packJson.remove(LogUtils.KEY_LOCAL_EVENT_ID);
                jSONArrayArr[1].put(packJson);
            }
            pack.setData(appLogInstance.getAppId(), jSONObject, null, null, null, jSONArrayArr, jArr, null, eventPriorityItem, 8);
            pack.toBytes();
        } catch (Throwable th) {
            appLogInstance.getLogger().error(4, "pack real time failed", th, new Object[0]);
        }
        return pack;
    }

    public void setData(String str, JSONObject jSONObject, Launch launch, Terminate terminate, JSONArray jSONArray, JSONArray[] jSONArrayArr, long[] jArr, JSONArray jSONArray2, EventPriorityItem eventPriorityItem, int i) {
        setTs(0L);
        this.mHeader = jSONObject;
        this.mLaunch = launch;
        this.mTerm = terminate;
        this.mPages = jSONArray;
        this.mEvents = jSONArrayArr[0];
        this.mMaxEventId = jArr[0];
        this.mEventV3s = jSONArrayArr[1];
        this.mMaxEventV3Id = jArr[1];
        this.mEventMiscs = jSONArrayArr[2];
        this.mMaxMiscId = jArr[2];
        this.mImpression = jSONArray2;
        this.priorityItem = eventPriorityItem;
        if (eventPriorityItem != null) {
            this.priorityVersion = eventPriorityItem.getPriorityVersion();
            this.priority = eventPriorityItem.getPriority();
        } else {
            this.priorityVersion = 0;
            this.priority = -1;
        }
        this.mRequestFrom = i;
        this.appId = str;
    }

    @Override // com.bytedance.applog.store.BaseData
    public List<String> getColumnDef() {
        return Arrays.asList("_id", "integer primary key autoincrement", Api.KEY_LOCAL_TIME_MS, "integer", COL_DATA, "blob", Api.KEY_SESSION_ID, "varchar", COL_FAIL, "integer", COL_EVENT_COUNT, "varchar", "key", "varchar", "iv", "varchar", COL_DATA_JSON, FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, "_app_id", "varchar", COL_ENCODE_TYPE, "integer", COL_ENCODE_HEADERS, "varchar", "priority", "integer", Api.COL_FORWARD, "integer", COL_EVENT_LOCAL_IDS, "varchar", COL_ISOLATE_KEY, "varchar", COL_ISOLATE_KEY_VALUE, "varchar");
    }

    @Override // com.bytedance.applog.store.BaseData
    public int readDb(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.dbId = cursor2.getLong(0);
        this.ts = cursor2.getLong(1);
        this.data = cursor2.getBlob(2);
        this.sid = cursor2.getString(3);
        this.fail = cursor2.getInt(4);
        this.eventCountJSON = cursor2.getString(5);
        this.mKeyEncryptLogResp = cursor2.getString(6);
        this.mIvEncryptLogResp = cursor2.getString(7);
        this.mDataJsonStr = cursor2.getString(8);
        this.appId = cursor2.getString(9);
        this.encodeType = cursor2.getInt(10);
        this.encodeHeaders = cursor2.getString(11);
        this.priority = cursor2.getInt(12);
        this.forward = cursor2.getInt(13);
        this.eventLocalIds = cursor2.getString(14);
        this.isolateKey = cursor2.getString(15);
        this.isolateKeyValue = cursor2.getString(16);
        this.mHeader = null;
        this.mLaunch = null;
        this.mTerm = null;
        this.mPages = null;
        this.mEvents = null;
        this.mEventV3s = null;
        this.mEventMiscs = null;
        this.mImpression = null;
        return 17;
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeDb(ContentValues contentValues) {
        try {
            contentValues.put(Api.KEY_LOCAL_TIME_MS, Long.valueOf(this.ts));
            contentValues.put(COL_DATA, toBytes());
            contentValues.put(Api.KEY_SESSION_ID, this.sid);
            contentValues.put(COL_EVENT_COUNT, this.eventCountJSON);
            contentValues.put("key", this.mKeyEncryptLogResp);
            contentValues.put("iv", this.mIvEncryptLogResp);
            contentValues.put(COL_ENCODE_TYPE, Integer.valueOf(this.encodeType));
            contentValues.put(COL_ENCODE_HEADERS, this.encodeHeaders);
            contentValues.put(COL_DATA_JSON, this.mDataJsonStr);
            contentValues.put("_app_id", this.appId);
            contentValues.put("priority", Integer.valueOf(this.priority));
            contentValues.put(Api.COL_FORWARD, Integer.valueOf(this.forward));
            contentValues.put(COL_EVENT_LOCAL_IDS, this.eventLocalIds);
            contentValues.put(COL_ISOLATE_KEY, this.isolateKey);
            contentValues.put(COL_ISOLATE_KEY_VALUE, this.isolateKeyValue);
        } catch (Throwable th) {
            getLogger().error(5, "write pack to db failed", th, new Object[0]);
        }
    }

    public byte[] toBytes() {
        try {
            String jSONObject = toPackJson().toString();
            jSONObject.length();
            return toBytes(jSONObject);
        } catch (OutOfMemoryError unused) {
            AppLogInstance instanceByAppId = AppLogHelper.getInstanceByAppId(this.appId);
            if (instanceByAppId != null) {
                instanceByAppId.getMonitor().record(MonitorKey.pack, MonitorState.f_to_bytes);
            }
            recordPackDetailLost(MonitorKey.f_to_bytes_event);
            return null;
        }
    }

    public byte[] toBytes(String str) {
        AppLogInstance instanceByAppId;
        this.data = null;
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str) && AppLogHelper.hasInstanceByAppId(this.appId) && (instanceByAppId = AppLogHelper.getInstanceByAppId(this.appId)) != null) {
            try {
                byte[] bytes = str.getBytes("UTF-8");
                this.data = bytes;
                if (bytes != null && bytes.length > 0) {
                    if (instanceByAppId.getLogCompressor() != null) {
                        try {
                            CompressResult compress = instanceByAppId.getLogCompressor().compress(this.data);
                            this.data = compress.getData();
                            this.encodeType = compress.getEncodeType();
                            hashMap.putAll(compress.getHeaders());
                        } catch (Throwable th) {
                            instanceByAppId.getMonitor().record(MonitorKey.pack, MonitorState.f_to_bytes_compress);
                            getLogger().error(4, this.loggerTags, "log compress toBytes failed", th, new Object[0]);
                        }
                    }
                    if (instanceByAppId.getEncryptAndCompress()) {
                        this.data = instanceByAppId.getApi().getEncryptUtils().encrypt(this.data);
                        hashMap.remove("Content-Encoding");
                        hashMap.put(UrlUtils.CONTENT_TYPE, "application/octet-stream;tt-data=a");
                    }
                }
            } catch (Throwable th2) {
                instanceByAppId.getMonitor().record(MonitorKey.pack, MonitorState.f_to_bytes);
                getLogger().error(4, this.loggerTags, "toBytes failed", th2, new Object[0]);
            }
            byte[] bArr = this.data;
            if (bArr == null || bArr.length == 0) {
                instanceByAppId.getMonitor().record(MonitorKey.pack, MonitorState.f_to_bytes);
            }
        }
        this.encodeHeaders = Utils.map2JsonString(hashMap);
        return this.data;
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeIpc(JSONObject jSONObject) {
        getLogger().error(4, this.loggerTags, "write ipc not implemented", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0172 A[LOOP:1: B:53:0x016a->B:55:0x0172, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0210  */
    @Override // com.bytedance.applog.store.BaseData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject writePack() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.Pack.writePack():org.json.JSONObject");
    }

    @Override // com.bytedance.applog.store.BaseData
    public BaseData readIpc(JSONObject jSONObject) {
        getLogger().error(4, this.loggerTags, "read ipc not implemented", new Object[0]);
        return null;
    }

    @Override // com.bytedance.applog.store.BaseData
    public String getDetail() {
        return String.valueOf(this.dbId);
    }

    public String getEventCountJSON() {
        return this.eventCountJSON;
    }

    public String[] getPackKeyAndIv() {
        return new String[]{this.mKeyEncryptLogResp, this.mIvEncryptLogResp};
    }

    private static int parseCount(JSONArray jSONArray) {
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private static String buildEventCountJSON(int i, int i2, int i3, int i4, int i5, int i6, int i7) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("LAUNCH", i);
        jSONObject.put("TERMINATE", i2);
        jSONObject.put(JSON_PARAM_PAGE_COUNT, i3);
        jSONObject.put(JSON_PARAM_EVENT_V1_COUNT, i4);
        jSONObject.put("EVENT_V3", i5);
        jSONObject.put(JSON_PARAM_MISC_COUNT, i6);
        jSONObject.put(JSON_PARAM_IMPRESSION_COUNT, i7);
        return jSONObject.toString();
    }

    public boolean interceptExpiredTerminate(Session session) {
        JSONObject optJSONObject;
        if (TextUtils.isEmpty(this.mDataJsonStr)) {
            return false;
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(this.mDataJsonStr);
        } catch (JSONException unused) {
        }
        if (jSONObject == null || jSONObject.isNull("terminate") || (optJSONObject = jSONObject.optJSONObject("terminate")) == null) {
            return false;
        }
        SimpleDateFormat simpleDateFormat = DATE_FORMAT_LAUNCH;
        String format = simpleDateFormat.format(new Date(System.currentTimeMillis()));
        if (format.equals(simpleDateFormat.format(Long.valueOf(session.getLatestForgroundSessionTime())))) {
            return false;
        }
        long optLong = optJSONObject.optLong(Api.KEY_LOCAL_TIME_MS, -1L);
        if (optLong < 0 || simpleDateFormat.format(new Date(optLong)).startsWith(format) || format.equals(simpleDateFormat.format(new Date(optJSONObject.optLong("stop_timestamp") * 1000)))) {
            return false;
        }
        AppLogInstance instanceByAppId = AppLogHelper.getInstanceByAppId(this.appId);
        if (instanceByAppId == null) {
            return true;
        }
        instanceByAppId.getMonitor().record(MonitorKey.pack, MonitorState.f_filter_terminate);
        return true;
    }

    public boolean hasForegroundLaunch() {
        return FLAG_FOREGROUND_LAUNCH.equalsIgnoreCase(this.mDataJsonStr);
    }

    public boolean hasTerminate() {
        if (TextUtils.isEmpty(this.mDataJsonStr)) {
            return false;
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(this.mDataJsonStr);
        } catch (JSONException unused) {
        }
        return (jSONObject == null || jSONObject.isNull("terminate")) ? false : true;
    }

    public long getPackDbId() {
        return this.dbId;
    }

    public void recordPackDetailLost(MonitorKey monitorKey) {
        AppLogInstance instanceByAppId = AppLogHelper.getInstanceByAppId(this.appId);
        if (instanceByAppId == null || !instanceByAppId.getMonitor().enabled()) {
            return;
        }
        instanceByAppId.getMonitor().recordCustomState(monitorKey, AppLogMonitor.extractEventName(this));
        if (this.mLaunch != null) {
            instanceByAppId.getMonitor().recordCustomState(monitorKey, "launch");
        }
        if (this.mTerm != null) {
            instanceByAppId.getMonitor().recordCustomState(monitorKey, "terminate");
        }
        if (this.mEvents != null) {
            for (int i = 0; i < this.mEvents.length(); i++) {
                JSONObject optJSONObject = this.mEvents.optJSONObject(i);
                if (optJSONObject != null) {
                    instanceByAppId.getMonitor().recordCustomState(monitorKey, optJSONObject.optString("tag", ""));
                }
            }
        }
        if (this.mEventMiscs != null) {
            for (int i2 = 0; i2 < this.mEventMiscs.length(); i2++) {
                JSONObject optJSONObject2 = this.mEventMiscs.optJSONObject(i2);
                if (optJSONObject2 != null) {
                    instanceByAppId.getMonitor().recordCustomState(monitorKey, optJSONObject2.optString("log_type", ""));
                }
            }
        }
        if (this.mEventV3s != null) {
            for (int i3 = 0; i3 < this.mEventV3s.length(); i3++) {
                JSONObject optJSONObject3 = this.mEventV3s.optJSONObject(i3);
                if (optJSONObject3 != null) {
                    instanceByAppId.getMonitor().recordCustomState(monitorKey, optJSONObject3.optString("event", ""));
                }
            }
        }
    }

    public Set<String> getEventLocalIds() {
        HashSet hashSet = new HashSet();
        if (TextUtils.isEmpty(this.eventLocalIds)) {
            return hashSet;
        }
        hashSet.addAll(Arrays.asList(this.eventLocalIds.split(",")));
        return hashSet;
    }

    public DataIsolateKey getIsolateKey() {
        if (!Utils.isNotEmpty(this.isolateKey)) {
            return null;
        }
        try {
            return DataIsolateKey.fromKey(this.isolateKey);
        } catch (Throwable th) {
            getLogger().error("Cannot parse isolate key:{}!", this.isolateKey, th);
            return null;
        }
    }

    public String getIsolateKeyValue() {
        return this.isolateKeyValue;
    }

    public Collection<Pack> splitByIsolateKey(DataIsolateKey dataIsolateKey) {
        HashMap hashMap = new HashMap();
        for (int i = 0; !JsonUtils.isJsonArrayEmpty(this.mEvents) && i < this.mEvents.length(); i++) {
            JSONObject optJSONObject = this.mEvents.optJSONObject(i);
            String isolateKeyValue = DataIsolateUtils.getIsolateKeyValue(dataIsolateKey, optJSONObject, "");
            if (!hashMap.containsKey(isolateKeyValue)) {
                hashMap.put(isolateKeyValue, cloneNewPackByIsolateKey(dataIsolateKey, isolateKeyValue));
            }
            ((Pack) ZeusTransformUtils.preCheckCast(hashMap.get(isolateKeyValue), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mEvents.put(optJSONObject);
        }
        for (int i2 = 0; !JsonUtils.isJsonArrayEmpty(this.mEventV3s) && i2 < this.mEventV3s.length(); i2++) {
            JSONObject optJSONObject2 = this.mEventV3s.optJSONObject(i2);
            String isolateKeyValue2 = DataIsolateUtils.getIsolateKeyValue(dataIsolateKey, optJSONObject2, "");
            if (!hashMap.containsKey(isolateKeyValue2)) {
                hashMap.put(isolateKeyValue2, cloneNewPackByIsolateKey(dataIsolateKey, isolateKeyValue2));
            }
            ((Pack) ZeusTransformUtils.preCheckCast(hashMap.get(isolateKeyValue2), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mEventV3s.put(optJSONObject2);
        }
        for (int i3 = 0; !JsonUtils.isJsonArrayEmpty(this.mEventMiscs) && i3 < this.mEventMiscs.length(); i3++) {
            JSONObject optJSONObject3 = this.mEventMiscs.optJSONObject(i3);
            String isolateKeyValue3 = DataIsolateUtils.getIsolateKeyValue(dataIsolateKey, optJSONObject3, "");
            if (!hashMap.containsKey(isolateKeyValue3)) {
                hashMap.put(isolateKeyValue3, cloneNewPackByIsolateKey(dataIsolateKey, isolateKeyValue3));
            }
            ((Pack) ZeusTransformUtils.preCheckCast(hashMap.get(isolateKeyValue3), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mEventMiscs.put(optJSONObject3);
        }
        Launch launch = this.mLaunch;
        if (launch != null) {
            String isolateKeyValue4 = DataIsolateUtils.getIsolateKeyValue(dataIsolateKey, launch, "");
            if (!hashMap.containsKey(isolateKeyValue4)) {
                hashMap.put(isolateKeyValue4, cloneNewPackByIsolateKey(dataIsolateKey, isolateKeyValue4));
            }
            ((Pack) ZeusTransformUtils.preCheckCast(hashMap.get(isolateKeyValue4), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mLaunch = this.mLaunch;
        }
        if (this.mTerm != null) {
            if (hashMap.isEmpty()) {
                String isolateKeyValue5 = DataIsolateUtils.getIsolateKeyValue(dataIsolateKey, this.mTerm, "");
                hashMap.put(isolateKeyValue5, cloneNewPackByIsolateKey(dataIsolateKey, isolateKeyValue5));
            }
            Iterator it = hashMap.keySet().iterator();
            if (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                ((Pack) ZeusTransformUtils.preCheckCast(hashMap.get(str), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mTerm = this.mTerm;
                if (!JsonUtils.isJsonArrayEmpty(this.mPages)) {
                    ((Pack) ZeusTransformUtils.preCheckCast(hashMap.get(str), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mPages = this.mPages;
                }
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        if (hashMap.size() == 1) {
            this.isolateKey = dataIsolateKey.getKey();
            this.isolateKeyValue = ((String[]) hashMap.keySet().toArray(new String[0]))[0];
            return null;
        }
        return hashMap.values();
    }

    private Pack cloneNewPackByIsolateKey(DataIsolateKey dataIsolateKey, String str) {
        Pack pack = new Pack();
        String str2 = this.appId;
        JSONObject jSONObject = this.mHeader;
        JSONArray jSONArray = JsonUtils.isJsonArrayEmpty(this.mPages) ? null : new JSONArray();
        JSONArray[] jSONArrayArr = new JSONArray[3];
        jSONArrayArr[0] = JsonUtils.isJsonArrayEmpty(this.mEvents) ? null : new JSONArray();
        jSONArrayArr[1] = JsonUtils.isJsonArrayEmpty(this.mEventV3s) ? null : new JSONArray();
        jSONArrayArr[2] = JsonUtils.isJsonArrayEmpty(this.mEventMiscs) ? null : new JSONArray();
        pack.setData(str2, jSONObject, null, null, jSONArray, jSONArrayArr, new long[]{this.mMaxEventId, this.mMaxEventV3Id, this.mMaxMiscId}, this.mImpression, this.priorityItem, this.mRequestFrom);
        pack.sid = this.sid;
        pack.isolateKey = dataIsolateKey.getKey();
        pack.isolateKeyValue = str;
        return pack;
    }

    public List<Pack> splitBySizeLimited(long j) {
        ArrayList arrayList = new ArrayList();
        if (toPackJson().toString().length() < j) {
            arrayList.add(this);
            return arrayList;
        }
        long length = this.mHeader != null ? r2.toString().length() : 0L;
        Pack pack = new Pack();
        pack.setData(this.appId, this.mHeader, this.mLaunch, this.mTerm, this.mPages, new JSONArray[]{null, null, null}, new long[]{this.mMaxEventId, this.mMaxEventV3Id, this.mMaxMiscId}, this.mImpression, this.priorityItem, this.mRequestFrom);
        pack.sid = this.sid;
        pack.isolateKey = this.isolateKey;
        pack.isolateKeyValue = this.isolateKeyValue;
        arrayList.add(pack);
        long j2 = j - length;
        long length2 = this.mLaunch != null ? j2 - r5.toPackJson().toString().length() : j2;
        if (this.mTerm != null) {
            length2 -= r7.toPackJson().toString().length();
        }
        if (this.mImpression != null) {
            length2 -= r7.toString().length();
        }
        for (int i = 0; !JsonUtils.isJsonArrayEmpty(this.mEvents) && i < this.mEvents.length(); i++) {
            JSONObject optJSONObject = this.mEvents.optJSONObject(i);
            if (optJSONObject != null) {
                long length3 = optJSONObject.toString().length();
                length2 -= length3;
                if (length2 > 0) {
                    if (pack.mEvents == null) {
                        pack.mEvents = new JSONArray();
                    }
                    pack.mEvents.put(optJSONObject);
                } else {
                    pack = forkEmptyPack();
                    arrayList.add(pack);
                    JSONArray jSONArray = new JSONArray();
                    pack.mEvents = jSONArray;
                    jSONArray.put(optJSONObject);
                    length2 = j2 - length3;
                }
            }
        }
        for (int i2 = 0; !JsonUtils.isJsonArrayEmpty(this.mEventV3s) && i2 < this.mEventV3s.length(); i2++) {
            JSONObject optJSONObject2 = this.mEventV3s.optJSONObject(i2);
            if (optJSONObject2 != null) {
                long length4 = optJSONObject2.toString().length();
                length2 -= length4;
                if (length2 > 0) {
                    if (pack.mEventV3s == null) {
                        pack.mEventV3s = new JSONArray();
                    }
                    pack.mEventV3s.put(optJSONObject2);
                } else {
                    pack = forkEmptyPack();
                    arrayList.add(pack);
                    JSONArray jSONArray2 = new JSONArray();
                    pack.mEventV3s = jSONArray2;
                    jSONArray2.put(optJSONObject2);
                    length2 = j2 - length4;
                }
            }
        }
        for (int i3 = 0; !JsonUtils.isJsonArrayEmpty(this.mEventMiscs) && i3 < this.mEventMiscs.length(); i3++) {
            JSONObject optJSONObject3 = this.mEventMiscs.optJSONObject(i3);
            if (optJSONObject3 != null) {
                long length5 = optJSONObject3.toString().length();
                length2 -= length5;
                if (length2 > 0) {
                    if (pack.mEventMiscs == null) {
                        pack.mEventMiscs = new JSONArray();
                    }
                    pack.mEventMiscs.put(optJSONObject3);
                } else {
                    pack = forkEmptyPack();
                    arrayList.add(pack);
                    JSONArray jSONArray3 = new JSONArray();
                    pack.mEventMiscs = jSONArray3;
                    jSONArray3.put(optJSONObject3);
                    length2 = j2 - length5;
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.applog.store.BaseData
    public String toString() {
        return "pack:{id=" + this.dbId + ", ts=" + this.ts + ", sid:" + this.sid + ", isolate:" + this.isolateKey + "->" + this.isolateKeyValue + "}";
    }

    public boolean isEmpty() {
        return this.mLaunch == null && this.mTerm == null && this.mImpression == null && this.mMaxEventId <= 0 && this.mMaxEventV3Id <= 0 && this.mMaxMiscId <= 0;
    }

    public boolean containsImpressionOnly() {
        JSONArray jSONArray;
        return this.mLaunch == null && this.mTerm == null && (jSONArray = this.mImpression) != null && jSONArray.length() > 0 && this.mMaxEventId <= 0 && this.mMaxEventV3Id <= 0 && this.mMaxMiscId <= 0;
    }

    private Pack forkEmptyPack() {
        Pack pack = new Pack();
        pack.setData(this.appId, this.mHeader, null, null, null, new JSONArray[]{new JSONArray(), null, null}, new long[]{this.mMaxEventId, this.mMaxEventV3Id, this.mMaxMiscId}, null, this.priorityItem, this.mRequestFrom);
        pack.sid = this.sid;
        pack.isolateKey = this.isolateKey;
        pack.isolateKeyValue = this.isolateKeyValue;
        return pack;
    }

    private void setMigrateValue(JSONObject jSONObject) {
        this.migrateValue = jSONObject;
    }

    private void setHeader(JSONObject jSONObject) {
        this.mHeader = jSONObject;
    }

    private void setRequestFrom(int i) {
        this.mRequestFrom = i;
    }

    private void setTerminateJsonArray(JSONArray jSONArray) {
        this.terminateJsonArray = jSONArray;
    }
}

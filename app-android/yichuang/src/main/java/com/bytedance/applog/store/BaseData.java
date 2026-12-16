package com.bytedance.applog.store;

import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.log.AbstractAppLogLogger;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.monitor.AppLogMonitor;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.util.AbsSingleton;
import com.bytedance.applog.util.Utils;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BaseData implements Cloneable {
    static final String COL_AB = "ab_sdk_version";
    static final String COL_APP_ID = "_app_id";
    static final String COL_DATE_TIME = "datetime";
    static final String COL_EID = "tea_event_index";
    static final String COL_FORWARD = "forward";
    static final String COL_ID = "_id";
    static final String COL_LOCAL_EVENT_ID = "_local_event_id";
    static final String COL_NT = "nt";
    static final String COL_PRIORITY = "priority";
    static final String COL_SID = "session_id";
    static final String COL_TS = "local_time_ms";
    static final String COL_UID = "uid";
    static final String COL_USER_ID = "user_id";
    static final String COL_USER_IS_AUTH = "user_is_auth";
    static final String COL_USER_IS_LOGIN = "user_is_login";
    static final String COL_USER_TYPE = "user_type";
    static final String COL_UUID = "user_unique_id";
    private static final String KEY_CLASS = "k_cls";
    public String abSdkVersion;
    protected String appId;
    long dbId;
    public long eid;
    public String localEventId;
    protected List<String> loggerTags;
    String mDT;
    public int nt;
    public String sid;
    public long ts;
    public long uid;
    public long user_id;
    public String uuid;
    private static final SimpleDateFormat DATE_FORMAT_MS = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    private static final AbsSingleton<HashMap<String, BaseData>> ZYGOTES = new AbsSingleton<HashMap<String, BaseData>>() { // from class: com.bytedance.applog.store.BaseData.1
        @Override // com.bytedance.applog.util.AbsSingleton
        public HashMap<String, BaseData> create(Object... objArr) {
            return BaseData.getAllBaseDataObj();
        }
    };
    public int userType = 0;
    public int userIsLogin = 0;
    public int userIsAuth = 0;
    int priority = -1;
    int forward = 0;

    public String getContent() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getTableName();

    public abstract JSONObject writePack() throws JSONException;

    public BaseData() {
        setTs(0L);
        this.loggerTags = Collections.singletonList(getTableName());
        if (LogUtils.isDisabled()) {
            return;
        }
        this.localEventId = Utils.getUniqueEventId();
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setTs(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.ts = j;
    }

    public static HashMap<String, BaseData> getAllBaseDataObj() {
        HashMap<String, BaseData> hashMap = new HashMap<>();
        registerZygote(hashMap, new Page());
        registerZygote(hashMap, new Launch());
        registerZygote(hashMap, new Terminate());
        registerZygote(hashMap, new Pack());
        for (BaseData baseData : getAllEventObj()) {
            registerZygote(hashMap, baseData);
        }
        return hashMap;
    }

    public static BaseData[] getAllEventObj() {
        return new BaseData[]{new Event(), new EventV3(null, null, false, null), new EventMisc(null, "", new JSONObject())};
    }

    private static void registerZygote(HashMap<String, BaseData> hashMap, BaseData baseData) {
        hashMap.put(baseData.getTableName(), baseData);
    }

    public List<String> getColumnDef() {
        return Arrays.asList(COL_ID, "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", COL_NT, "integer", "user_id", "integer", "uid", "integer", "session_id", "varchar", "user_unique_id", "varchar", "ab_sdk_version", "varchar", "user_type", "integer", "user_is_login", "integer", "user_is_auth", "integer", COL_APP_ID, "varchar", "priority", "integer", "forward", "integer", COL_LOCAL_EVENT_ID, "varchar");
    }

    public int readDb(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.dbId = cursor2.getLong(0);
        this.ts = cursor2.getLong(1);
        this.eid = cursor2.getLong(2);
        this.nt = cursor2.getInt(3);
        this.user_id = cursor2.getLong(4);
        this.uid = cursor2.getLong(5);
        this.sid = cursor2.getString(6);
        this.uuid = cursor2.getString(7);
        this.abSdkVersion = cursor2.getString(8);
        this.userType = cursor2.getInt(9);
        this.userIsLogin = cursor2.getInt(10);
        this.userIsAuth = cursor2.getInt(11);
        this.appId = cursor2.getString(12);
        this.priority = cursor2.getInt(13);
        this.forward = cursor2.getInt(14);
        this.localEventId = cursor2.getString(15);
        return 16;
    }

    public void writeDb(ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.ts));
        contentValues.put("tea_event_index", Long.valueOf(this.eid));
        contentValues.put(COL_NT, Integer.valueOf(this.nt));
        contentValues.put("user_id", Long.valueOf(this.user_id));
        contentValues.put("uid", Long.valueOf(this.uid));
        contentValues.put("session_id", this.sid);
        contentValues.put("user_unique_id", this.uuid);
        contentValues.put("ab_sdk_version", this.abSdkVersion);
        contentValues.put("user_type", Integer.valueOf(this.userType));
        contentValues.put("user_is_login", Integer.valueOf(this.userIsLogin));
        contentValues.put("user_is_auth", Integer.valueOf(this.userIsAuth));
        contentValues.put(COL_APP_ID, this.appId);
        contentValues.put("priority", Integer.valueOf(this.priority));
        contentValues.put("forward", Integer.valueOf(this.forward));
        contentValues.put(COL_LOCAL_EVENT_ID, this.localEventId);
    }

    public static String formatDateMS(long j) {
        return DATE_FORMAT_MS.format(new Date(j));
    }

    public void writeIpc(JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.ts);
        jSONObject.put(COL_APP_ID, this.appId);
        jSONObject.put("priority", this.priority);
        jSONObject.put("forward", this.forward);
        jSONObject.put(COL_LOCAL_EVENT_ID, this.localEventId);
    }

    public BaseData readIpc(JSONObject jSONObject) {
        this.ts = jSONObject.optLong("local_time_ms", 0L);
        this.dbId = 0L;
        this.eid = 0L;
        this.nt = 0;
        this.user_id = 0L;
        this.uid = 0L;
        this.sid = null;
        this.uuid = null;
        this.abSdkVersion = null;
        this.userType = 0;
        this.userIsLogin = 0;
        this.userIsAuth = 0;
        this.appId = jSONObject.optString(COL_APP_ID);
        this.priority = jSONObject.optInt("priority", -1);
        this.forward = jSONObject.optInt("forward");
        this.localEventId = jSONObject.optString(COL_LOCAL_EVENT_ID, Utils.getUniqueEventId());
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ContentValues toValues(ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        writeDb(contentValues);
        return contentValues;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String createTable() {
        List<String> columnDef = getColumnDef();
        if (columnDef == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(RoomErrorKt.ERROR_CODE_TEEN_MODE);
        sb.append("create table if not exists ");
        sb.append(getTableName());
        sb.append("(");
        for (int i = 0; i < columnDef.size(); i += 2) {
            sb.append((String) ZeusTransformUtils.preCheckCast(columnDef.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            sb.append(" ");
            sb.append((String) ZeusTransformUtils.preCheckCast(columnDef.get(i + 1), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            sb.append(",");
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    public final JSONObject toIpcJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(KEY_CLASS, getTableName());
            writeIpc(jSONObject);
        } catch (Throwable th) {
            getLogger().error(4, this.loggerTags, "toIpcJson failed", th, new Object[0]);
        }
        return jSONObject;
    }

    public final JSONObject toPackJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            this.mDT = formatDateMS(this.ts);
            return writePack();
        } catch (Throwable th) {
            AppLogInstance instanceByAppId = AppLogHelper.getInstanceByAppId(this.appId);
            if (instanceByAppId != null) {
                instanceByAppId.getMonitor().record(this, MonitorState.f_to_pack);
                instanceByAppId.getMonitor().recordCustomState(MonitorKey.f_to_pack_event, AppLogMonitor.extractEventName(this));
            }
            getLogger().error(4, this.loggerTags, "toPackJson failed", th, new Object[0]);
            return jSONObject;
        }
    }

    public static BaseData fromIpc(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(ZYGOTES.get(new Object[0]), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(jSONObject.optString(KEY_CLASS, "")), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (baseData == null) {
                LoggerImpl.global().warn(4, "from ipc class not recognized", new Object[0]);
                return null;
            }
            return baseData.m62clone().readIpc(jSONObject);
        } catch (Throwable th) {
            LoggerImpl.global().error(4, "from ipc failed", th, new Object[0]);
            return null;
        }
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BaseData m62clone() {
        try {
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(super.clone(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            baseData.localEventId = Utils.getUniqueEventId();
            return baseData;
        } catch (Throwable th) {
            getLogger().error(4, this.loggerTags, "Clone data failed", th, new Object[0]);
            return null;
        }
    }

    public String toString() {
        String tableName = getTableName();
        if (!getClass().getSimpleName().equalsIgnoreCase(tableName)) {
            tableName = tableName + ", " + getClass().getSimpleName();
        }
        String str = this.sid;
        String str2 = Constants.KEY_SEPARATOR;
        if (str != null) {
            int indexOf = str.indexOf(Constants.KEY_SEPARATOR);
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
            str2 = str;
        }
        return "{" + tableName + ", " + getDetail() + ", " + str2 + ", " + this.ts + "}";
    }

    public String getDetail() {
        return "sid:" + this.sid;
    }

    public final void fillUserInfo(JSONObject jSONObject) throws JSONException {
        AppLogInstance instanceByAppId = AppLogHelper.getInstanceByAppId(this.appId);
        boolean z = instanceByAppId != null && instanceByAppId.getEnableEventUserId();
        if (z || this.user_id > 0) {
            jSONObject.put("user_id", this.user_id);
        }
        if (z || this.uid > 0) {
            jSONObject.put("uid", this.uid);
        }
        if (z || this.userType > 0) {
            jSONObject.put("user_type", this.userType);
        }
        if (z || this.userIsLogin > 0) {
            jSONObject.put("user_is_login", this.userIsLogin);
        }
        if (z || this.userIsAuth > 0) {
            jSONObject.put("user_is_auth", this.userIsAuth);
        }
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public int getPriority() {
        return this.priority;
    }

    public void setForward(int i) {
        this.forward = i;
    }

    public int getForward() {
        return this.forward;
    }

    public IAppLogLogger getLogger() {
        IAppLogLogger logger = AbstractAppLogLogger.getLogger(this.appId);
        return logger != null ? logger : LoggerImpl.global();
    }
}

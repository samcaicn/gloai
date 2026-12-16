package com.bytedance.applog.store;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventMisc extends BaseData {
    static final String COL_LOG_TYPE = "log_type";
    static final String COL_PARAM = "params";
    static final String TABLE = "event_misc";
    private String logType;
    private String param;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.applog.store.BaseData
    public String getTableName() {
        return TABLE;
    }

    public EventMisc(String str, String str2, JSONObject jSONObject) {
        this.logType = str2;
        this.param = jSONObject.toString();
        this.appId = str;
    }

    @Override // com.bytedance.applog.store.BaseData
    public List<String> getColumnDef() {
        List<String> columnDef = super.getColumnDef();
        ArrayList arrayList = new ArrayList(columnDef.size());
        arrayList.addAll(columnDef);
        arrayList.addAll(Arrays.asList("params", "varchar", COL_LOG_TYPE, "varchar"));
        return arrayList;
    }

    @Override // com.bytedance.applog.store.BaseData
    public int readDb(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int readDb = super.readDb(cursor2);
        int i = readDb + 1;
        this.param = cursor2.getString(readDb);
        int i2 = i + 1;
        this.logType = cursor2.getString(i);
        return i2;
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeDb(ContentValues contentValues) {
        super.writeDb(contentValues);
        contentValues.put("params", this.param);
        contentValues.put(COL_LOG_TYPE, this.logType);
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeIpc(JSONObject jSONObject) throws JSONException {
        super.writeIpc(jSONObject);
        jSONObject.put("params", this.param);
        jSONObject.put(COL_LOG_TYPE, this.logType);
    }

    @Override // com.bytedance.applog.store.BaseData
    public JSONObject writePack() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Api.KEY_LOCAL_TIME_MS, this.ts);
        jSONObject.put(Api.KEY_EVENT_INDEX, this.eid);
        jSONObject.put(Api.KEY_SESSION_ID, this.sid);
        fillUserInfo(jSONObject);
        if (!TextUtils.isEmpty(this.uuid)) {
            jSONObject.put(Api.KEY_USER_UNIQUE_ID, this.uuid);
        }
        jSONObject.put(COL_LOG_TYPE, this.logType);
        try {
            JSONObject jSONObject2 = new JSONObject(this.param);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Object obj = jSONObject2.get(str);
                if (jSONObject.opt(str) != null) {
                    getLogger().warn(4, this.loggerTags, "misc event exists key already!", new Object[0]);
                }
                jSONObject.put(str, obj);
            }
        } catch (Exception e) {
            getLogger().error(4, "parse misc event params failed", e, new Object[0]);
        }
        jSONObject.put(LogUtils.KEY_LOCAL_EVENT_ID, this.localEventId);
        return jSONObject;
    }

    @Override // com.bytedance.applog.store.BaseData
    public BaseData readIpc(JSONObject jSONObject) {
        super.readIpc(jSONObject);
        this.param = jSONObject.optString("params", null);
        this.logType = jSONObject.optString(COL_LOG_TYPE, null);
        return this;
    }

    @Override // com.bytedance.applog.store.BaseData
    public String getDetail() {
        return "param:" + this.param + " logType:" + this.logType;
    }

    @Override // com.bytedance.applog.store.BaseData
    public String getContent() {
        return this.param;
    }

    public String getLogType() {
        return this.logType;
    }
}

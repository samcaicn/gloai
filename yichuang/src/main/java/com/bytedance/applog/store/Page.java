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
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Page extends BaseData {
    private static final String COL_BACK = "is_back";
    static final String COL_DURATION = "duration";
    private static final String COL_FROM = "refer_page_key";
    private static final String COL_LAST_SESSION = "last_session";
    static final String COL_NAME = "page_key";
    static final String TABLE = "page";
    public int back;
    public long duration;
    public String last;
    public String lastSession;
    public String name;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.applog.store.BaseData
    public String getTableName() {
        return TABLE;
    }

    @Override // com.bytedance.applog.store.BaseData
    public List<String> getColumnDef() {
        List<String> columnDef = super.getColumnDef();
        ArrayList arrayList = new ArrayList(columnDef.size());
        arrayList.addAll(columnDef);
        arrayList.addAll(Arrays.asList(COL_NAME, "varchar", COL_FROM, "varchar", "duration", "integer", COL_BACK, "integer", COL_LAST_SESSION, "varchar"));
        return arrayList;
    }

    @Override // com.bytedance.applog.store.BaseData
    public int readDb(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int readDb = super.readDb(cursor2);
        int i = readDb + 1;
        this.name = cursor2.getString(readDb);
        int i2 = i + 1;
        this.last = cursor2.getString(i);
        int i3 = i2 + 1;
        this.duration = cursor2.getLong(i2);
        int i4 = i3 + 1;
        this.back = cursor2.getInt(i3);
        int i5 = i4 + 1;
        this.lastSession = cursor2.getString(i4);
        return i5;
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeDb(ContentValues contentValues) {
        super.writeDb(contentValues);
        contentValues.put(COL_NAME, this.name);
        contentValues.put(COL_FROM, this.last);
        contentValues.put("duration", Long.valueOf(this.duration));
        contentValues.put(COL_BACK, Integer.valueOf(this.back));
        contentValues.put(COL_LAST_SESSION, this.lastSession);
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeIpc(JSONObject jSONObject) throws JSONException {
        super.writeIpc(jSONObject);
        jSONObject.put(COL_NAME, this.name);
        jSONObject.put(COL_FROM, this.last);
        jSONObject.put("duration", this.duration);
        jSONObject.put(COL_BACK, this.back);
    }

    @Override // com.bytedance.applog.store.BaseData
    public BaseData readIpc(JSONObject jSONObject) {
        super.readIpc(jSONObject);
        this.name = jSONObject.optString(COL_NAME, null);
        this.last = jSONObject.optString(COL_FROM, null);
        this.duration = jSONObject.optLong("duration", 0L);
        this.back = jSONObject.optInt(COL_BACK, 0);
        return this;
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
        jSONObject.put(Api.KEY_V1, "bav2b_page");
        jSONObject.put("is_bav", 1);
        jSONObject.put(Api.COL_PARAM, fillParam());
        jSONObject.put(Api.KEY_DATETIME, this.mDT);
        jSONObject.put(LogUtils.KEY_LOCAL_EVENT_ID, this.localEventId);
        return jSONObject;
    }

    private JSONObject fillParam() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(COL_NAME, this.name);
        jSONObject.put(COL_FROM, this.last);
        jSONObject.put(COL_BACK, this.back);
        jSONObject.put("duration", this.duration);
        return jSONObject;
    }

    public boolean isResumeEvent() {
        return this.duration == -1;
    }

    public boolean isActivity() {
        return this.name.contains(":");
    }

    @Override // com.bytedance.applog.store.BaseData
    public String getDetail() {
        return this.name + ", " + this.duration;
    }
}

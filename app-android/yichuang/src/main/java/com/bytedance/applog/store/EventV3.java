package com.bytedance.applog.store;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.priority.EventPriority;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventV3 extends BaseData {
    static final String COL_BAV = "is_bav";
    static final String COL_DISABLE_PERSONALIZATION = "disable_personalization";
    static final String COL_EVENT = "event";
    static final String COL_PARAM = "params";
    static final String TABLE = "eventv3";
    protected boolean bav;
    public String disablePersonalization;
    protected String event;
    protected String param;

    public void fillParam() throws JSONException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.applog.store.BaseData
    public String getTableName() {
        return TABLE;
    }

    public EventV3(String str, String str2, boolean z, String str3) {
        this.appId = str;
        this.event = str2;
        this.bav = z;
        this.param = str3;
        AppLogInstance instanceByAppId = AppLogHelper.getInstanceByAppId(str);
        if (instanceByAppId == null || instanceByAppId.getDisablePersonalization() == null) {
            return;
        }
        this.disablePersonalization = String.valueOf(instanceByAppId.getDisablePersonalization());
    }

    public EventV3(String str, String str2) {
        this.appId = str;
        this.event = str2;
    }

    @Override // com.bytedance.applog.store.BaseData
    public List<String> getColumnDef() {
        List<String> columnDef = super.getColumnDef();
        ArrayList arrayList = new ArrayList(columnDef.size());
        arrayList.addAll(columnDef);
        arrayList.addAll(Arrays.asList("event", "varchar", "params", "varchar", COL_BAV, "integer", "disable_personalization", "varchar"));
        return arrayList;
    }

    @Override // com.bytedance.applog.store.BaseData
    public int readDb(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int readDb = super.readDb(cursor2);
        int i = readDb + 1;
        this.event = cursor2.getString(readDb);
        int i2 = i + 1;
        this.param = cursor2.getString(i);
        int i3 = i2 + 1;
        this.bav = cursor2.getInt(i2) == 1;
        int i4 = i3 + 1;
        this.disablePersonalization = cursor2.getString(i3);
        return i4;
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeDb(ContentValues contentValues) {
        super.writeDb(contentValues);
        contentValues.put("event", this.event);
        if (this.bav && this.param == null) {
            try {
                fillParam();
            } catch (JSONException e) {
                getLogger().error(4, this.loggerTags, "write db failed", e, new Object[0]);
            }
        }
        contentValues.put("params", this.param);
        contentValues.put(COL_BAV, Integer.valueOf(this.bav ? 1 : 0));
        contentValues.put("disable_personalization", this.disablePersonalization);
    }

    @Override // com.bytedance.applog.store.BaseData
    public void writeIpc(JSONObject jSONObject) throws JSONException {
        super.writeIpc(jSONObject);
        jSONObject.put("event", this.event);
        if (this.bav && this.param == null) {
            fillParam();
        }
        jSONObject.put("params", this.param);
        jSONObject.put(COL_BAV, this.bav);
        jSONObject.put("disable_personalization", this.disablePersonalization);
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
        jSONObject.put("event", this.event);
        if (this.bav) {
            jSONObject.put(COL_BAV, 1);
        }
        if (!TextUtils.isEmpty(this.param)) {
            jSONObject.put("params", new JSONObject(this.param));
        }
        if (this.nt != NetworkUtils.NetworkType.UNKNOWN.getValue()) {
            jSONObject.put("nt", this.nt);
        }
        jSONObject.put(Api.KEY_DATETIME, this.mDT);
        if (!TextUtils.isEmpty(this.abSdkVersion)) {
            jSONObject.put(Api.KEY_AB_SDK_VERSION, this.abSdkVersion);
        }
        if (!TextUtils.isEmpty(this.disablePersonalization)) {
            jSONObject.put("disable_personalization", Integer.valueOf(this.disablePersonalization));
        }
        jSONObject.put(LogUtils.KEY_LOCAL_EVENT_ID, this.localEventId);
        return jSONObject;
    }

    @Override // com.bytedance.applog.store.BaseData
    public BaseData readIpc(JSONObject jSONObject) {
        super.readIpc(jSONObject);
        this.event = jSONObject.optString("event", null);
        this.param = jSONObject.optString("params", null);
        this.bav = jSONObject.optBoolean(COL_BAV, false);
        this.disablePersonalization = jSONObject.optString("disable_personalization", null);
        return this;
    }

    @Override // com.bytedance.applog.store.BaseData
    public String getDetail() {
        return this.event;
    }

    public String getEvent() {
        return this.event;
    }

    @Override // com.bytedance.applog.store.BaseData
    public String getContent() {
        return this.param;
    }

    public void updateEventPriority(EventPriority eventPriority) {
        if (eventPriority != null) {
            this.priority = eventPriority.getPriorityOfEvent(this.event, this.param);
        }
    }

    public void setParams(String str) {
        this.param = str;
    }
}

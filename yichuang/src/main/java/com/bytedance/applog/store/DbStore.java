package com.bytedance.applog.store;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.engine.Engine;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.monitor.LogReportMonitor;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.priority.EventPriorityItem;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.strategy.IReportDropStrategy;
import com.bytedance.applog.util.EventsSenderUtils;
import com.bytedance.applog.util.Utils;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DbStore {
    private static final int DB_VERSION = 52;
    public static final int LIMIT_EVENT_COUNT = 200;
    private static final int LIMIT_EVENT_SIZE = 50000;
    private static final long LIMIT_INTERVAL_SEND_FAIL_3_DAYS = 259200000;
    private static final int LIMIT_LAUNCH = 5;
    private static final int LIMIT_PACK_SIZE = 995000;
    public static final int LIMIT_SELECT_PACK = 8;
    public static final int LIMIT_SELECT_PACK_MAX = 16;
    private static final String SQL_DEL_LAUNCH = "DELETE FROM launch WHERE _id=?";
    private static final String SQL_SELECT_FORWARD_EVENT = "SELECT * FROM forward_eventv3 ORDER BY _id ASC LIMIT 1000";
    private static final String WHERE_ID_CLAUSE = "_id = ?";
    private final HashMap<String, BaseData> ZYGOTES = new HashMap<>();
    private final Engine mEngine;
    private Set<String> mIdSendSet;
    private final DbOpenHelper mOpenHelper;
    private final EventMonitor[] sEventMonitors;
    private final BaseData[] sEvents;

    public DbStore(Engine engine, String str) {
        BaseData[] allEventObj = BaseData.getAllEventObj();
        this.sEvents = allEventObj;
        this.mIdSendSet = new HashSet();
        this.mOpenHelper = new DbOpenHelper(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(engine.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, null, DB_VERSION);
        this.mEngine = engine;
        registerZygote(new Page());
        registerZygote(new Launch());
        registerZygote(new Terminate());
        registerZygote(new Pack());
        registerZygote(new ForwardEvent());
        for (BaseData baseData : allEventObj) {
            registerZygote(baseData);
        }
        this.sEventMonitors = new EventMonitor[]{new EventMonitor(), new EventMonitor(), new EventMonitor()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IAppLogLogger getLogger() {
        return this.mEngine.getAppLog().getLogger();
    }

    private String selLaunch(int i) {
        return "SELECT * FROM launch ORDER BY _id DESC LIMIT " + i;
    }

    private String selPage(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("' ORDER BY ");
        sb.append(z ? "session_id," : "");
        sb.append(Api.KEY_DURATION);
        sb.append(" DESC LIMIT 1000");
        return sb.toString();
    }

    private String delPage(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("'");
        return sb.toString();
    }

    private String selEvent(BaseData baseData, String str, boolean z, int i, EventPriorityItem eventPriorityItem) {
        StringBuilder sb = new StringBuilder("SELECT * FROM " + baseData.getTableName() + " WHERE " + Api.KEY_SESSION_ID);
        if (z) {
            sb.append("='");
        } else {
            sb.append("!='");
        }
        sb.append(str);
        if (eventPriorityItem != null) {
            int priority = eventPriorityItem.getPriority();
            if (-1 == priority) {
                sb.append("' AND (priority=" + priority + " OR priority>" + eventPriorityItem.getMaxPriority() + ")");
            } else {
                sb.append("' AND priority=" + priority);
            }
        } else {
            sb.append("'");
        }
        sb.append(" ORDER BY _id LIMIT " + i);
        return sb.toString();
    }

    private String selPriorityEvent(BaseData baseData, int i, int i2) {
        return "SELECT * FROM " + baseData.getTableName() + " WHERE priority=" + i2 + " ORDER BY _id LIMIT " + i;
    }

    private String delEvent(String str, String str2, boolean z, long j, EventPriorityItem eventPriorityItem) {
        StringBuilder sb = new StringBuilder("DELETE FROM " + str + " WHERE " + Api.KEY_SESSION_ID);
        if (z) {
            sb.append("='");
        } else {
            sb.append("!='");
        }
        sb.append(str2 + "' AND _id<=" + j);
        if (eventPriorityItem != null) {
            int priority = eventPriorityItem.getPriority();
            if (-1 == priority) {
                sb.append(" AND (priority=" + priority + " OR priority>" + eventPriorityItem.getMaxPriority() + ")");
            } else {
                sb.append(" AND priority=" + priority);
            }
        }
        return sb.toString();
    }

    private String delPriorityEvent(String str, long j, int i) {
        return "DELETE FROM " + str + " WHERE _id<=" + j + " AND priority=" + i;
    }

    private String selPack(int i, EventPriorityItem eventPriorityItem) {
        StringBuilder sb = new StringBuilder("SELECT * FROM pack");
        if (eventPriorityItem != null) {
            int priority = eventPriorityItem.getPriority();
            if (-1 == priority) {
                sb.append(" WHERE priority=" + priority + " OR priority>" + eventPriorityItem.getMaxPriority());
            } else {
                sb.append(" WHERE priority=" + priority);
            }
        }
        sb.append(" ORDER BY _id DESC LIMIT " + i);
        return sb.toString();
    }

    private String failPack(long j, int i) {
        return "UPDATE pack SET _fail=" + i + " WHERE _id=" + j;
    }

    private void registerZygote(BaseData baseData) {
        this.ZYGOTES.put(baseData.getTableName(), baseData);
    }

    private boolean needLaunch(String str) {
        boolean z;
        if (this.mIdSendSet.contains(str)) {
            z = false;
        } else {
            this.mIdSendSet.add(str);
            z = true;
        }
        getLogger().debug(5, "needLaunch, " + z + ", " + str, new Object[0]);
        return z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:3|4|5|6|7|8|9|(3:11|12|13)|(8:14|(5:16|17|(7:(1:20)|21|22|23|24|25|26)(6:65|66|67|68|69|70)|27|28)(1:77)|32|33|34|(2:40|41)|36|37)|78|79|80|(4:108|109|(6:112|113|114|115|116|110)|120)|82|83|84|(1:104)(4:88|89|90|91)|92|(2:94|95)|36|37) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f7, code lost:
    
        r16 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fd, code lost:
    
        r14 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01fb, code lost:
    
        r16 = r21;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void pack(org.json.JSONObject r28, com.bytedance.applog.priority.EventPriorityItem r29, int r30) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.pack(org.json.JSONObject, com.bytedance.applog.priority.EventPriorityItem, int):void");
    }

    public synchronized void packByPriority(JSONObject jSONObject, EventPriorityItem eventPriorityItem, int i) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            JSONArray[] jSONArrayArr = new JSONArray[3];
            long[] jArr = new long[3];
            sQLiteDatabase = this.mOpenHelper.getWritableDatabase();
            sQLiteDatabase.beginTransaction();
            int i2 = 200;
            for (int i3 = 200; i2 >= i3; i3 = 200) {
                queryEventByPriority(sQLiteDatabase, jSONArrayArr, jArr, eventPriorityItem.getPriority());
                int length = jSONArrayArr[1].length();
                if (length == 0) {
                    break;
                }
                Pack pack = new Pack();
                pack.setData(this.mEngine.getAppLog().getAppId(), jSONObject, null, null, null, jSONArrayArr, jArr, null, eventPriorityItem, i);
                saveAndDeleteDataFromPriorityPack(pack, sQLiteDatabase, eventPriorityItem.getPriority());
                i2 = length;
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    public synchronized List<ForwardEvent> queryForwardEvents() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.mOpenHelper.getWritableDatabase().rawQuery(SQL_SELECT_FORWARD_EVENT, null);
            while (cursor.moveToNext()) {
                ForwardEvent forwardEvent = new ForwardEvent();
                forwardEvent.readDb(cursor);
                arrayList.add(forwardEvent);
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    private JSONObject checkVersion(Launch launch, JSONObject jSONObject) {
        if (TextUtils.equals(launch.verName, this.mEngine.getDm().getVersionName()) && launch.verCode == this.mEngine.getDm().getVersionCode()) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            Utils.copy(jSONObject2, jSONObject);
            jSONObject2.put(Api.KEY_APP_VERSION, launch.verName);
            jSONObject2.put(Api.KEY_VERSION_CODE, launch.verCode);
            return jSONObject2;
        } catch (JSONException e) {
            getLogger().error(5, "check version failed", e, new Object[0]);
            return jSONObject;
        }
    }

    private void packCurrentData(JSONObject jSONObject, Launch launch, Pack pack, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr, HashMap<String, JSONObject> hashMap, EventPriorityItem eventPriorityItem, int i) {
        EventPriorityItem eventPriorityItem2;
        long[] jArr2;
        SQLiteDatabase sQLiteDatabase2;
        Pack pack2;
        EventPriorityItem eventPriorityItem3;
        SQLiteDatabase sQLiteDatabase3;
        Pack pack3;
        getLogger().debug(5, "packCurrentData, " + launch.sid, new Object[0]);
        int queryEvents = queryEvents(0, sQLiteDatabase, launch.sid, true, jSONArrayArr, jArr, eventPriorityItem);
        boolean needLaunch = needLaunch(launch.sid);
        JSONArray impression = getImpression(launch.sid, hashMap);
        if (needLaunch || hasEvent(jArr) || impression != null) {
            eventPriorityItem2 = eventPriorityItem;
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            pack2 = pack;
            pack.setData(this.mEngine.getAppLog().getAppId(), jSONObject, needLaunch ? launch : null, null, null, jSONArrayArr, jArr, impression, eventPriorityItem, i);
            saveAndDeleteDataFromPack(pack2, true, sQLiteDatabase2, eventPriorityItem2);
        } else {
            eventPriorityItem2 = eventPriorityItem;
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            pack2 = pack;
        }
        int i2 = queryEvents;
        while (i2 < this.sEvents.length) {
            Pack pack4 = pack2;
            SQLiteDatabase sQLiteDatabase4 = sQLiteDatabase2;
            EventPriorityItem eventPriorityItem4 = eventPriorityItem2;
            i2 = queryEvents(i2, sQLiteDatabase, launch.sid, true, jSONArrayArr, jArr, eventPriorityItem);
            if (hasEvent(jArr2)) {
                boolean needLaunch2 = needLaunch(launch.sid);
                String appId = this.mEngine.getAppLog().getAppId();
                eventPriorityItem3 = eventPriorityItem4;
                Launch launch2 = needLaunch2 ? launch : null;
                sQLiteDatabase3 = sQLiteDatabase4;
                pack3 = pack4;
                pack.setData(appId, jSONObject, launch2, null, null, jSONArrayArr, jArr, null, eventPriorityItem, i);
                saveAndDeleteDataFromPack(pack3, true, sQLiteDatabase3, eventPriorityItem3);
            } else {
                eventPriorityItem3 = eventPriorityItem4;
                sQLiteDatabase3 = sQLiteDatabase4;
                pack3 = pack4;
            }
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase3;
            eventPriorityItem2 = eventPriorityItem3;
            pack2 = pack3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void packHistoryData(org.json.JSONObject r22, com.bytedance.applog.store.Launch r23, com.bytedance.applog.store.Pack r24, com.bytedance.applog.store.Page r25, com.bytedance.applog.store.Terminate r26, android.database.sqlite.SQLiteDatabase r27, org.json.JSONArray[] r28, long[] r29, java.util.HashMap<java.lang.String, org.json.JSONObject> r30, com.bytedance.applog.priority.EventPriorityItem r31, int r32) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.packHistoryData(org.json.JSONObject, com.bytedance.applog.store.Launch, com.bytedance.applog.store.Pack, com.bytedance.applog.store.Page, com.bytedance.applog.store.Terminate, android.database.sqlite.SQLiteDatabase, org.json.JSONArray[], long[], java.util.HashMap, com.bytedance.applog.priority.EventPriorityItem, int):void");
    }

    private void packLostData(JSONObject jSONObject, Launch launch, Terminate terminate, Page page, Pack pack, SQLiteDatabase sQLiteDatabase, String str, JSONArray[] jSONArrayArr, long[] jArr, EventPriorityItem eventPriorityItem, int i) {
        EventPriorityItem eventPriorityItem2;
        long[] jArr2;
        SQLiteDatabase sQLiteDatabase2;
        Pack pack2;
        EventPriorityItem eventPriorityItem3;
        Pack pack3;
        SQLiteDatabase sQLiteDatabase3;
        getLogger().debug(5, "packLostData, " + str, new Object[0]);
        launch.sid = str;
        pack.sid = str;
        int queryEvents = queryEvents(0, sQLiteDatabase, str, false, jSONArrayArr, jArr, eventPriorityItem);
        JSONArray queryPage = queryPage(launch, false, terminate, page, sQLiteDatabase, eventPriorityItem, hasEvent(jArr));
        launch.mBg = queryPage.length() == 0;
        if (hasEvent(jArr) || !launch.mBg) {
            String appId = this.mEngine.getAppLog().getAppId();
            eventPriorityItem2 = eventPriorityItem;
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            pack2 = pack;
            pack.setData(appId, jSONObject, null, !launch.mBg ? terminate : null, launch.mBg ? null : queryPage, jSONArrayArr, jArr, null, eventPriorityItem, i);
            saveAndDeleteDataFromPack(pack2, false, sQLiteDatabase2, eventPriorityItem2);
        } else {
            eventPriorityItem2 = eventPriorityItem;
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            pack2 = pack;
        }
        int i2 = queryEvents;
        while (i2 < this.sEvents.length) {
            SQLiteDatabase sQLiteDatabase4 = sQLiteDatabase2;
            Pack pack4 = pack2;
            EventPriorityItem eventPriorityItem4 = eventPriorityItem2;
            i2 = queryEvents(i2, sQLiteDatabase, str, false, jSONArrayArr, jArr, eventPriorityItem);
            if (hasEvent(jArr2)) {
                eventPriorityItem3 = eventPriorityItem4;
                pack3 = pack4;
                sQLiteDatabase3 = sQLiteDatabase4;
                pack.setData(this.mEngine.getAppLog().getAppId(), jSONObject, null, null, null, jSONArrayArr, jArr, null, eventPriorityItem, i);
                saveAndDeleteDataFromPack(pack3, false, sQLiteDatabase3, eventPriorityItem3);
            } else {
                eventPriorityItem3 = eventPriorityItem4;
                pack3 = pack4;
                sQLiteDatabase3 = sQLiteDatabase4;
            }
            pack2 = pack3;
            sQLiteDatabase2 = sQLiteDatabase3;
            eventPriorityItem2 = eventPriorityItem3;
            jArr2 = jArr;
        }
    }

    private boolean hasEvent(long[] jArr) {
        return jArr[0] > 0 || jArr[1] > 0 || jArr[2] > 0;
    }

    private void collectImpression(SQLiteDatabase sQLiteDatabase, HashMap<String, JSONObject> hashMap) {
        Launch launch = (Launch) ZeusTransformUtils.preCheckCast(this.ZYGOTES.get(Api.KEY_LAUNCH), Launch.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (launch == null) {
            return;
        }
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery(selLaunch(3), null);
            for (boolean moveToLast = cursor.moveToLast(); moveToLast; moveToLast = cursor.moveToPrevious()) {
                launch.readDb(cursor);
                JSONObject jSONObject = new JSONObject();
                try {
                    this.mEngine.getAppLog().getSessionObserverHolder().onSessionBatchEvent(launch.dbId, launch.sid, jSONObject);
                } catch (Throwable th) {
                    getLogger().debug(5, "onSessionBatchEvent failed", th);
                }
                hashMap.put(launch.sid, jSONObject);
            }
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Throwable th2) {
                    getLogger().debug(5, "close cursor failed", th2);
                }
            }
        } catch (Throwable th3) {
            try {
                getLogger().debug(5, "collect impression failed", th3);
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Throwable th4) {
                        getLogger().debug(5, "close cursor failed", th4);
                    }
                }
            } catch (Throwable th5) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Throwable th6) {
                        getLogger().debug(5, "close cursor failed", th6);
                    }
                }
                throw th5;
            }
        }
    }

    private JSONArray getImpression(String str, HashMap<String, JSONObject> hashMap) {
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(hashMap.remove(str), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONArray jSONArray = null;
        if (jSONObject != null && ((optJSONArray = jSONObject.optJSONArray(Api.KEY_IMPRESSION)) == null || optJSONArray.length() != 0)) {
            jSONArray = optJSONArray;
        }
        if (jSONArray != null && jSONArray.length() != 0) {
            this.mEngine.getAppLog().getMonitor().recordCount(MonitorKey.item_impression, MonitorState.init, jSONArray.length());
        }
        if (EventsSenderUtils.isEnable(this.mEngine.getAppLog().getAppId()) && jSONArray != null) {
            EventsSenderUtils.putEvent(this.mEngine.getAppLog().getAppId(), Api.KEY_IMPRESSION, jSONArray);
        }
        return jSONArray;
    }

    private void checkLostImpression(HashMap<String, JSONObject> hashMap) {
        JSONArray optJSONArray;
        if (hashMap.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, JSONObject>> it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(entry.getValue(), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int length = (jSONObject == null || (optJSONArray = jSONObject.optJSONArray(Api.KEY_IMPRESSION)) == null || optJSONArray.length() <= 0) ? 0 : optJSONArray.length();
            getLogger().debug(5, "lost impression for launch: " + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + ", count: " + length, new Object[0]);
            this.mEngine.getAppLog().getMonitor().recordCount(MonitorKey.pack, MonitorState.f_lost_impression, length);
        }
    }

    private List<Pack> splitPackToList(Pack pack) {
        ArrayList arrayList = new ArrayList();
        if (this.mEngine.getAppLog().isDataIsolateEnabled() && this.mEngine.getAppLog().getDataIsolateKey() != null) {
            Collection<Pack> splitByIsolateKey = pack.splitByIsolateKey(this.mEngine.getAppLog().getDataIsolateKey());
            if (splitByIsolateKey != null) {
                getLogger().debug(5, "Pack split to {} packs for data isolate: {}", Integer.valueOf(splitByIsolateKey.size()), this.mEngine.getAppLog().getDataIsolateKey());
                arrayList.addAll(splitByIsolateKey);
            } else {
                arrayList.add(pack);
            }
        } else {
            arrayList.add(pack);
        }
        if (!this.mEngine.getConfig().isPackSizeLimitEnabled()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((Pack) ZeusTransformUtils.preCheckCast(it.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).splitBySizeLimited(this.mEngine.getConfig().getMaxPackSize()));
        }
        return arrayList2;
    }

    public long fastInsertPack(Pack pack) {
        return this.mOpenHelper.getWritableDatabase().insert("pack", null, pack.toValues(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveAndDeleteDataFromPack(com.bytedance.applog.store.Pack r17, boolean r18, android.database.sqlite.SQLiteDatabase r19, com.bytedance.applog.priority.EventPriorityItem r20) {
        /*
            r16 = this;
            r8 = r16
            r0 = r17
            r9 = 1
            r10 = 0
            if (r19 != 0) goto L17
            com.bytedance.applog.store.DbStore$DbOpenHelper r1 = r8.mOpenHelper     // Catch: java.lang.Throwable -> L11
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L11
            r11 = r1
            r12 = 1
            goto L1a
        L11:
            r0 = move-exception
            r11 = r19
            r12 = 0
            goto L99
        L17:
            r11 = r19
            r12 = 0
        L1a:
            if (r12 == 0) goto L1f
            r11.beginTransaction()     // Catch: java.lang.Throwable -> L98
        L1f:
            java.util.List r1 = r16.splitPackToList(r17)     // Catch: java.lang.Throwable -> L98
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L98
        L27:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L98
            if (r2 == 0) goto L41
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L98
            java.lang.Class<com.bytedance.applog.store.Pack> r3 = com.bytedance.applog.store.Pack.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r4)     // Catch: java.lang.Throwable -> L98
            com.bytedance.applog.store.Pack r2 = (com.bytedance.applog.store.Pack) r2     // Catch: java.lang.Throwable -> L98
            r13 = r18
            r8.insertPack(r11, r2, r13)     // Catch: java.lang.Throwable -> L98
            goto L27
        L41:
            r13 = r18
            long r1 = r0.mMaxEventId     // Catch: java.lang.Throwable -> L98
            r14 = 0
            int r3 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r3 <= 0) goto L5e
            java.lang.String r2 = "event"
            java.lang.String r3 = r0.sid     // Catch: java.lang.Throwable -> L98
            long r5 = r0.mMaxEventId     // Catch: java.lang.Throwable -> L98
            r1 = r16
            r4 = r18
            r7 = r20
            java.lang.String r1 = r1.delEvent(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L98
            r11.execSQL(r1)     // Catch: java.lang.Throwable -> L98
        L5e:
            long r1 = r0.mMaxEventV3Id     // Catch: java.lang.Throwable -> L98
            int r3 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r3 <= 0) goto L77
            java.lang.String r2 = "eventv3"
            java.lang.String r3 = r0.sid     // Catch: java.lang.Throwable -> L98
            long r5 = r0.mMaxEventV3Id     // Catch: java.lang.Throwable -> L98
            r1 = r16
            r4 = r18
            r7 = r20
            java.lang.String r1 = r1.delEvent(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L98
            r11.execSQL(r1)     // Catch: java.lang.Throwable -> L98
        L77:
            long r1 = r0.mMaxMiscId     // Catch: java.lang.Throwable -> L98
            int r3 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r3 <= 0) goto L90
            java.lang.String r2 = "event_misc"
            java.lang.String r3 = r0.sid     // Catch: java.lang.Throwable -> L98
            long r5 = r0.mMaxMiscId     // Catch: java.lang.Throwable -> L98
            r1 = r16
            r4 = r18
            r7 = r20
            java.lang.String r0 = r1.delEvent(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L98
            r11.execSQL(r0)     // Catch: java.lang.Throwable -> L98
        L90:
            if (r12 == 0) goto L95
            r11.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L98
        L95:
            if (r12 == 0) goto Laf
            goto Lac
        L98:
            r0 = move-exception
        L99:
            r8.recordSQLiteException(r0)     // Catch: java.lang.Throwable -> Lb0
            com.bytedance.applog.log.IAppLogLogger r1 = r16.getLogger()     // Catch: java.lang.Throwable -> Lb0
            r2 = 5
            java.lang.String r3 = "delete pack data failed"
            java.lang.Object[] r4 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lb0
            r4[r10] = r0     // Catch: java.lang.Throwable -> Lb0
            r1.debug(r2, r3, r4)     // Catch: java.lang.Throwable -> Lb0
            if (r12 == 0) goto Laf
        Lac:
            com.bytedance.applog.util.Utils.endDbTransactionSafely(r11)
        Laf:
            return
        Lb0:
            r0 = move-exception
            if (r12 == 0) goto Lb6
            com.bytedance.applog.util.Utils.endDbTransactionSafely(r11)
        Lb6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.saveAndDeleteDataFromPack(com.bytedance.applog.store.Pack, boolean, android.database.sqlite.SQLiteDatabase, com.bytedance.applog.priority.EventPriorityItem):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void saveAndDeleteDataFromPriorityPack(com.bytedance.applog.store.Pack r9, android.database.sqlite.SQLiteDatabase r10, int r11) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            if (r10 != 0) goto Lf
            com.bytedance.applog.store.DbStore$DbOpenHelper r2 = r8.mOpenHelper     // Catch: java.lang.Throwable -> Lc
            android.database.sqlite.SQLiteDatabase r10 = r2.getWritableDatabase()     // Catch: java.lang.Throwable -> Lc
            r2 = 1
            goto L10
        Lc:
            r9 = move-exception
            r2 = 0
            goto L51
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L15
            r10.beginTransaction()     // Catch: java.lang.Throwable -> L50
        L15:
            java.util.List r3 = r8.splitPackToList(r9)     // Catch: java.lang.Throwable -> L50
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L50
        L1d:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L35
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L50
            java.lang.Class<com.bytedance.applog.store.Pack> r5 = com.bytedance.applog.store.Pack.class
            java.lang.String r6 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r6)     // Catch: java.lang.Throwable -> L50
            com.bytedance.applog.store.Pack r4 = (com.bytedance.applog.store.Pack) r4     // Catch: java.lang.Throwable -> L50
            r8.insertPack(r10, r4, r1)     // Catch: java.lang.Throwable -> L50
            goto L1d
        L35:
            long r3 = r9.mMaxEventV3Id     // Catch: java.lang.Throwable -> L50
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L48
            java.lang.String r3 = "eventv3"
            long r4 = r9.mMaxEventV3Id     // Catch: java.lang.Throwable -> L50
            java.lang.String r9 = r8.delPriorityEvent(r3, r4, r11)     // Catch: java.lang.Throwable -> L50
            r10.execSQL(r9)     // Catch: java.lang.Throwable -> L50
        L48:
            if (r2 == 0) goto L4d
            r10.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L50
        L4d:
            if (r2 == 0) goto L67
            goto L64
        L50:
            r9 = move-exception
        L51:
            r8.recordSQLiteException(r9)     // Catch: java.lang.Throwable -> L68
            com.bytedance.applog.log.IAppLogLogger r11 = r8.getLogger()     // Catch: java.lang.Throwable -> L68
            r3 = 5
            java.lang.String r4 = "delete pack data failed"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L68
            r0[r1] = r9     // Catch: java.lang.Throwable -> L68
            r11.debug(r3, r4, r0)     // Catch: java.lang.Throwable -> L68
            if (r2 == 0) goto L67
        L64:
            com.bytedance.applog.util.Utils.endDbTransactionSafely(r10)
        L67:
            return
        L68:
            r9 = move-exception
            if (r2 == 0) goto L6e
            com.bytedance.applog.util.Utils.endDbTransactionSafely(r10)
        L6e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.saveAndDeleteDataFromPriorityPack(com.bytedance.applog.store.Pack, android.database.sqlite.SQLiteDatabase, int):void");
    }

    private void insertPack(SQLiteDatabase sQLiteDatabase, Pack pack, boolean z) {
        this.mEngine.getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.init);
        if (pack.isEmpty()) {
            this.mEngine.getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.empty);
        } else if (pack.containsImpressionOnly()) {
            this.mEngine.getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.only_impression);
        }
        long insert = sQLiteDatabase.insert("pack", null, pack.toValues(null));
        if (insert < 0) {
            if (pack.mLaunch != null && !pack.mLaunch.mBg) {
                this.mEngine.getAppLog().getMonitor().record(MonitorKey.launch, MonitorState.f_db_insert);
            }
            if (pack.mTerm != null && pack.mPages != null && pack.mPages.length() > 0) {
                this.mEngine.getAppLog().getMonitor().record(MonitorKey.terminate, MonitorState.f_db_insert);
            }
            this.mEngine.getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_db_insert);
            pack.recordPackDetailLost(MonitorKey.f_db_insert_event);
            getLogger().error(5, "insert to db failed, pack: " + pack + ", result: " + insert, new Object[0]);
            throw new SQLiteException("insert pack to db failed for result id < 0.");
        }
        if (pack.mTerm == null || pack.mPages == null || pack.mPages.length() <= 0) {
            return;
        }
        sQLiteDatabase.execSQL(delPage(pack.sid, z));
    }

    private int queryEvents(int i, SQLiteDatabase sQLiteDatabase, String str, boolean z, JSONArray[] jSONArrayArr, long[] jArr, EventPriorityItem eventPriorityItem) {
        resetEventMonitor();
        int i2 = 0;
        while (i2 < i) {
            jSONArrayArr[i2] = null;
            jArr[i2] = 0;
            i2++;
        }
        int i3 = i2;
        int i4 = 200;
        while (i4 > 0 && i3 < this.sEvents.length) {
            queryEvent(sQLiteDatabase, str, i4, i3, z, jSONArrayArr, jArr, eventPriorityItem);
            int length = jSONArrayArr[i3].length();
            i4 -= length;
            this.sEventMonitors[i3].mEventCount = length;
            if (i4 > 0) {
                i3++;
            }
        }
        for (int i5 = i3 + 1; i5 < jSONArrayArr.length; i5++) {
            jSONArrayArr[i5] = null;
            jArr[i5] = 0;
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
    
        r20[r18] = r9;
        r21[r18] = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        if (r11 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void queryEvent(android.database.sqlite.SQLiteDatabase r15, java.lang.String r16, int r17, int r18, boolean r19, org.json.JSONArray[] r20, long[] r21, com.bytedance.applog.priority.EventPriorityItem r22) {
        /*
            r14 = this;
            r7 = r14
            r8 = r18
            com.bytedance.applog.store.BaseData[] r0 = r7.sEvents
            r0 = r0[r8]
            org.json.JSONArray r9 = new org.json.JSONArray
            r9.<init>()
            r10 = 0
            r11 = 0
            r12 = 0
            r1 = r14
            r2 = r0
            r3 = r16
            r4 = r19
            r5 = r17
            r6 = r22
            java.lang.String r1 = r1.selEvent(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L51
            r2 = r15
            android.database.Cursor r11 = r15.rawQuery(r1, r11)     // Catch: java.lang.Throwable -> L51
            r1 = 0
        L24:
            boolean r2 = r11.moveToNext()     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto L4b
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 > r2) goto L4b
            r0.readDb(r11)     // Catch: java.lang.Throwable -> L51
            com.bytedance.applog.store.DbStore$EventMonitor[] r2 = r7.sEventMonitors     // Catch: java.lang.Throwable -> L51
            r2 = r2[r8]     // Catch: java.lang.Throwable -> L51
            com.bytedance.applog.store.DbStore.EventMonitor.access$000(r2, r0, r8)     // Catch: java.lang.Throwable -> L51
            org.json.JSONObject r2 = r0.toPackJson()     // Catch: java.lang.Throwable -> L51
            r9.put(r2)     // Catch: java.lang.Throwable -> L51
            long r2 = r0.dbId     // Catch: java.lang.Throwable -> L51
            int r4 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r4 <= 0) goto L48
            long r2 = r0.dbId     // Catch: java.lang.Throwable -> L51
            r12 = r2
        L48:
            int r1 = r1 + 1
            goto L24
        L4b:
            if (r11 == 0) goto L70
        L4d:
            r11.close()
            goto L70
        L51:
            r0 = move-exception
            java.lang.Class<android.database.sqlite.SQLiteBlobTooBigException> r1 = android.database.sqlite.SQLiteBlobTooBigException.class
            boolean r1 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r1)     // Catch: java.lang.Throwable -> L75
            if (r1 == 0) goto L61
            com.bytedance.applog.monitor.MonitorKey r1 = getMonitorKey(r18)     // Catch: java.lang.Throwable -> L75
            r14.tryIncreaseCursorWindowSize(r1)     // Catch: java.lang.Throwable -> L75
        L61:
            com.bytedance.applog.log.IAppLogLogger r1 = r14.getLogger()     // Catch: java.lang.Throwable -> L75
            r2 = 5
            java.lang.String r3 = "query event failed"
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch: java.lang.Throwable -> L75
            r1.error(r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L75
            if (r11 == 0) goto L70
            goto L4d
        L70:
            r20[r8] = r9
            r21[r8] = r12
            return
        L75:
            r0 = move-exception
            if (r11 == 0) goto L7b
            r11.close()
        L7b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.queryEvent(android.database.sqlite.SQLiteDatabase, java.lang.String, int, int, boolean, org.json.JSONArray[], long[], com.bytedance.applog.priority.EventPriorityItem):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        r12[1] = r2;
        r13[1] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        if (r5 == null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void queryEventByPriority(android.database.sqlite.SQLiteDatabase r11, org.json.JSONArray[] r12, long[] r13, int r14) {
        /*
            r10 = this;
            com.bytedance.applog.store.BaseData[] r0 = r10.sEvents
            r1 = 1
            r0 = r0[r1]
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            r3 = 200(0xc8, float:2.8E-43)
            r4 = 0
            r5 = 0
            r6 = 0
            java.lang.String r14 = r10.selPriorityEvent(r0, r3, r14)     // Catch: java.lang.Throwable -> L3c
            android.database.Cursor r5 = r11.rawQuery(r14, r5)     // Catch: java.lang.Throwable -> L3c
            r11 = 0
        L19:
            boolean r14 = r5.moveToNext()     // Catch: java.lang.Throwable -> L3c
            if (r14 == 0) goto L36
            if (r11 > r3) goto L36
            r0.readDb(r5)     // Catch: java.lang.Throwable -> L3c
            org.json.JSONObject r14 = r0.toPackJson()     // Catch: java.lang.Throwable -> L3c
            r2.put(r14)     // Catch: java.lang.Throwable -> L3c
            long r8 = r0.dbId     // Catch: java.lang.Throwable -> L3c
            int r14 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r14 <= 0) goto L33
            long r6 = r0.dbId     // Catch: java.lang.Throwable -> L3c
        L33:
            int r11 = r11 + 1
            goto L19
        L36:
            if (r5 == 0) goto L5b
        L38:
            r5.close()
            goto L5b
        L3c:
            r11 = move-exception
            java.lang.Class<android.database.sqlite.SQLiteBlobTooBigException> r14 = android.database.sqlite.SQLiteBlobTooBigException.class
            boolean r14 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r11, r14)     // Catch: java.lang.Throwable -> L60
            if (r14 == 0) goto L4c
            com.bytedance.applog.monitor.MonitorKey r14 = getMonitorKey(r1)     // Catch: java.lang.Throwable -> L60
            r10.tryIncreaseCursorWindowSize(r14)     // Catch: java.lang.Throwable -> L60
        L4c:
            com.bytedance.applog.log.IAppLogLogger r14 = r10.getLogger()     // Catch: java.lang.Throwable -> L60
            r0 = 5
            java.lang.String r3 = "query event failed"
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L60
            r14.error(r0, r3, r11, r4)     // Catch: java.lang.Throwable -> L60
            if (r5 == 0) goto L5b
            goto L38
        L5b:
            r12[r1] = r2
            r13[r1] = r6
            return
        L60:
            r11 = move-exception
            if (r5 == 0) goto L66
            r5.close()
        L66:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.queryEventByPriority(android.database.sqlite.SQLiteDatabase, org.json.JSONArray[], long[], int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f7, code lost:
    
        r0 = r17;
        r6 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ff, code lost:
    
        if (r5.length() <= 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0103, code lost:
    
        if (r15 <= 1000) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0105, code lost:
    
        r10 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        r23.localEventId = com.bytedance.applog.util.Utils.getUniqueEventId();
        r23.setAppId(r20.mEngine.getAppLog().getAppId());
        r23.duration = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011b, code lost:
    
        if (r22 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011d, code lost:
    
        r23.sid = r21.sid;
        r23.setTs(r21.ts);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0136, code lost:
    
        r20.mEngine.getSession().fillUserInfoAndAbSdkVersion(r23, r21.user_id);
        r23.uuid = r21.uuid;
        r23.stopTs = r23.ts + r10;
        r23.eid = r20.mEngine.getSession().nextEventId();
        r23.lastSession = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015f, code lost:
    
        if (android.text.TextUtils.isEmpty(r21.lastSession) != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0161, code lost:
    
        r23.lastSession = r21.lastSession;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0170, code lost:
    
        r20.mEngine.getAppLog().getSessionObserverHolder().onSessionTerminate(-1, r23.sid, r23.toPackJson());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0186, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0187, code lost:
    
        getLogger().error(5, "notify session terminate failed", r0, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x016a, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016c, code lost:
    
        r23.lastSession = r0;
        r23.uuid = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0127, code lost:
    
        r23.sid = java.util.UUID.randomUUID().toString();
        r23.setTs(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00d8, code lost:
    
        if (r13 != null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONArray queryPage(com.bytedance.applog.store.Launch r21, boolean r22, com.bytedance.applog.store.Terminate r23, com.bytedance.applog.store.Page r24, android.database.sqlite.SQLiteDatabase r25, com.bytedance.applog.priority.EventPriorityItem r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.queryPage(com.bytedance.applog.store.Launch, boolean, com.bytedance.applog.store.Terminate, com.bytedance.applog.store.Page, android.database.sqlite.SQLiteDatabase, com.bytedance.applog.priority.EventPriorityItem, boolean):org.json.JSONArray");
    }

    public ArrayList<Pack> queryPack(int i, EventPriorityItem eventPriorityItem) {
        Cursor cursor;
        Pack pack = (Pack) ZeusTransformUtils.preCheckCast(this.ZYGOTES.get("pack"), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SQLiteDatabase sQLiteDatabase = null;
        Cursor cursor2 = null;
        try {
            SQLiteDatabase writableDatabase = this.mOpenHelper.getWritableDatabase();
            try {
                cursor2 = writableDatabase.rawQuery(selPack(i, eventPriorityItem), null);
                ArrayList<Pack> arrayList = new ArrayList<>();
                while (cursor2.moveToNext()) {
                    pack = (Pack) ZeusTransformUtils.preCheckCast(pack.m62clone(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    pack.readDb(cursor2);
                    arrayList.add(pack);
                }
                if (cursor2 != null) {
                    cursor2.close();
                }
                Utils.endDbTransactionSafely(writableDatabase);
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursor = cursor2;
                sQLiteDatabase = writableDatabase;
                try {
                    boolean instanceOf = ZeusTransformUtils.instanceOf(th, SQLiteBlobTooBigException.class);
                    recordSQLiteException(th);
                    getLogger().error(5, "query pack failed", th, new Object[0]);
                    if (instanceOf) {
                        tryIncreaseCursorWindowSize(MonitorKey.pack);
                    }
                    return new ArrayList<>();
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                    Utils.endDbTransactionSafely(sQLiteDatabase);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }

    private void tryIncreaseCursorWindowSize(MonitorKey monitorKey) {
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(null);
            if (i > 0 && i <= 8388608) {
                declaredField.setInt(null, i * 2);
                this.mEngine.getAppLog().getMonitor().record(monitorKey, MonitorState.increase_cursor_window_size);
            } else {
                this.mEngine.getAppLog().getMonitor().record(monitorKey, MonitorState.cursor_window_size_overflow);
            }
        } catch (Throwable th) {
            getLogger().error(5, "tryIncreaseCursorWindowSize", th, new Object[0]);
        }
    }

    public void setResult(ArrayList<Pack> arrayList, ArrayList<Pack> arrayList2) {
        getLogger().debug(5, "setResult, " + arrayList + ", " + arrayList2, new Object[0]);
        Iterator<Pack> it = arrayList2.iterator();
        ArrayList arrayList3 = new ArrayList();
        IReportDropStrategy reportDropStrategy = this.mEngine.getAppLog().getReportDropStrategy();
        while (it.hasNext()) {
            Pack pack = (Pack) ZeusTransformUtils.preCheckCast(it.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long timeoutInMills = reportDropStrategy.getTimeoutInMills();
            if (timeoutInMills > 0 && Math.abs(System.currentTimeMillis() - pack.ts) >= timeoutInMills) {
                arrayList.add(pack);
                arrayList3.add(pack);
                it.remove();
            } else {
                int maxRetryTimes = reportDropStrategy.getMaxRetryTimes();
                if (maxRetryTimes >= 0 && pack.fail >= maxRetryTimes) {
                    arrayList.add(pack);
                    it.remove();
                }
            }
        }
        this.mEngine.getAppLog().getMonitor().recordCountInPack(arrayList3, MonitorState.f_expire);
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            ((Pack) ZeusTransformUtils.preCheckCast(it2.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).recordPackDetailLost(MonitorKey.f_expire_event);
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = this.mOpenHelper.getWritableDatabase();
            sQLiteDatabase.beginTransaction();
            Iterator<Pack> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Pack pack2 = (Pack) ZeusTransformUtils.preCheckCast(it3.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int delete = sQLiteDatabase.delete("pack", WHERE_ID_CLAUSE, new String[]{String.valueOf(pack2.dbId)});
                if (delete <= 0) {
                    this.mEngine.getAppLog().getMonitor().recordCountInPack(pack2, MonitorState.f_db_delete);
                    getLogger().error(5, "delete from db failed, pack: {}, rows: ", pack2, Integer.valueOf(delete));
                    this.mEngine.getAppLog().getLogReportMonitor().onDbError(LogReportMonitor.DB_DELETE_LOG_FAILED, "fail delete pack:" + pack2.dbId);
                }
            }
            Iterator<Pack> it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Pack pack3 = (Pack) ZeusTransformUtils.preCheckCast(it4.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                long j = pack3.dbId;
                int i = pack3.fail + 1;
                pack3.fail = i;
                sQLiteDatabase.execSQL(failPack(j, i));
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (r0 != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017f A[Catch: all -> 0x01c9, LOOP:1: B:57:0x0179->B:59:0x017f, LOOP_END, TryCatch #4 {all -> 0x01c9, blocks: (B:56:0x0175, B:57:0x0179, B:59:0x017f, B:61:0x019d, B:62:0x01a1, B:64:0x01a7), top: B:55:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a7 A[Catch: all -> 0x01c9, LOOP:2: B:62:0x01a1->B:64:0x01a7, LOOP_END, TRY_LEAVE, TryCatch #4 {all -> 0x01c9, blocks: (B:56:0x0175, B:57:0x0179, B:59:0x017f, B:61:0x019d, B:62:0x01a1, B:64:0x01a7), top: B:55:0x0175 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void save(java.util.ArrayList<com.bytedance.applog.store.BaseData> r21) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.save(java.util.ArrayList):void");
    }

    public void notifyEventObserver(List<BaseData> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mEngine.getAppLog().getEventObserverHolder().noStage(0)) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                if (Api.KEY_V1.equals(baseData.getTableName())) {
                    Event event = (Event) ZeusTransformUtils.preCheckCast(baseData, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.mEngine.getAppLog().getEventObserverHolder().onEvent(0, event.category, event.tag, event.label, event.value, event.extValue, event.param);
                } else {
                    if ("eventv3".equals(baseData.getTableName())) {
                        EventV3 eventV3 = (EventV3) ZeusTransformUtils.preCheckCast(baseData, EventV3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.mEngine.getAppLog().getEventObserverHolder().onEventV3(0, eventV3.event, eventV3.param != null ? new JSONObject(eventV3.param) : null);
                    } else if ("event_misc".equals(baseData.getTableName())) {
                        EventMisc eventMisc = (EventMisc) ZeusTransformUtils.preCheckCast(baseData, EventMisc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.mEngine.getAppLog().getEventObserverHolder().onMiscEvent(0, eventMisc.getLogType(), eventMisc.getContent() != null ? new JSONObject(eventMisc.getContent()) : null);
                    }
                }
            } catch (Throwable th) {
                getLogger().error(5, "notify event observer before store failed", th, new Object[0]);
            }
        }
    }

    private void recordSQLiteException(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, SQLiteException.class)) {
            this.mEngine.getAppLog().getMonitor().record(MonitorKey.database, MonitorState.f_exception);
        }
    }

    public void updatePackDataToDb(long j, ContentValues contentValues) {
        if (j < 0 || contentValues == null) {
            return;
        }
        try {
            this.mOpenHelper.getWritableDatabase().update("pack", contentValues, WHERE_ID_CLAUSE, new String[]{String.valueOf(j)});
        } catch (Throwable th) {
            recordSQLiteException(th);
            getLogger().error(5, "update pack failed", th, new Object[0]);
        }
    }

    public void insertTerminatePackToDb(ContentValues contentValues) {
        try {
            SQLiteDatabase writableDatabase = this.mOpenHelper.getWritableDatabase();
            this.mEngine.getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.init);
            if (writableDatabase.insert("pack", null, contentValues) < 0) {
                this.mEngine.getAppLog().getMonitor().record(MonitorKey.terminate, MonitorState.f_db_insert);
                this.mEngine.getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_db_insert);
            }
        } catch (Throwable th) {
            recordSQLiteException(th);
            getLogger().error(5, "insert terminate failed", th, new Object[0]);
        }
    }

    public void clearAllTables() {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        try {
            sQLiteDatabase = this.mOpenHelper.getWritableDatabase();
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<BaseData> it = this.ZYGOTES.values().iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.delete(((BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTableName(), null, null);
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Throwable th2) {
                th = th2;
                try {
                    getLogger().error(5, "clear tables failed", th, new Object[0]);
                } finally {
                    Utils.endDbTransactionSafely(sQLiteDatabase);
                }
            }
        } catch (Throwable th3) {
            sQLiteDatabase = null;
            th = th3;
        }
    }

    public void deleteForwardEvents(List<ForwardEvent> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        long j = 0;
        while (it.hasNext()) {
            ForwardEvent forwardEvent = (ForwardEvent) ZeusTransformUtils.preCheckCast(it.next(), ForwardEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (forwardEvent.dbId > j) {
                j = forwardEvent.dbId;
            }
        }
        try {
            this.mOpenHelper.getWritableDatabase().delete("forward_eventv3", "_id <= ?", new String[]{String.valueOf(j)});
        } catch (Throwable th) {
            getLogger().error(5, "delete forward events failed", th, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class DbOpenHelper extends SQLiteOpenHelper {
        final /* synthetic */ DbStore this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        DbOpenHelper(com.bytedance.applog.store.DbStore r3, android.content.Context r4, java.lang.String r5, android.database.sqlite.SQLiteDatabase.CursorFactory r6, int r7) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<android.database.sqlite.SQLiteDatabase$CursorFactory> r0 = android.database.sqlite.SQLiteDatabase.CursorFactory.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                android.database.sqlite.SQLiteDatabase$CursorFactory r6 = (android.database.sqlite.SQLiteDatabase.CursorFactory) r6
                r2.this$0 = r3
                r2.<init>(r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.store.DbStore.DbOpenHelper.<init>(com.bytedance.applog.store.DbStore, android.content.Context, java.lang.String, android.database.sqlite.SQLiteDatabase$CursorFactory, int):void");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.beginTransaction();
                Iterator it = this.this$0.ZYGOTES.values().iterator();
                while (it.hasNext()) {
                    String createTable = ((BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createTable();
                    if (createTable != null) {
                        sQLiteDatabase.execSQL(createTable);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.this$0.getLogger().debug(5, "onUpgrade, " + i + ", " + i2, new Object[0]);
            if (i < 51) {
                try {
                    sQLiteDatabase.beginTransaction();
                    Iterator it = this.this$0.ZYGOTES.values().iterator();
                    while (it.hasNext()) {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + ((BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTableName());
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                } finally {
                    try {
                    } finally {
                    }
                }
            }
            onCreate(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            onUpgrade(sQLiteDatabase, i, i2);
        }
    }

    private void resetEventMonitor() {
        for (EventMonitor eventMonitor : this.sEventMonitors) {
            eventMonitor.mMaxEventName = "";
            eventMonitor.mMaxEventSize = 0;
            eventMonitor.mEventCount = 0;
            eventMonitor.mTotalSize = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class EventMonitor {
        int mEventCount;
        String mMaxEventName;
        int mMaxEventSize;
        int mTotalSize;

        EventMonitor() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void monitorSize(BaseData baseData, int i) {
            String content = baseData.getContent();
            if (content != null) {
                if (content.length() > this.mMaxEventSize) {
                    this.mMaxEventName = baseData.getDetail();
                    this.mMaxEventSize = content.length();
                }
                if (content.length() >= DbStore.LIMIT_EVENT_SIZE) {
                    DbStore.this.mEngine.getAppLog().getMonitor().record(DbStore.getMonitorKey(i), MonitorState.f_log_size_limit);
                }
                this.mTotalSize += content.length();
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.mEventCount);
            sb.append(Constants.KEY_SEPARATOR);
            sb.append(this.mTotalSize);
            sb.append(Constants.KEY_SEPARATOR);
            sb.append(this.mMaxEventName);
            sb.append(Constants.KEY_SEPARATOR);
            sb.append(this.mMaxEventSize);
            return sb.toString();
        }

        public void reThrowMemoryException(Throwable th, int i) {
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            for (int i2 = 0; i2 < DbStore.this.sEventMonitors.length; i2++) {
                if (DbStore.this.sEventMonitors[i2] != null) {
                    if (DbStore.this.sEventMonitors[i2].mMaxEventSize >= DbStore.LIMIT_EVENT_SIZE) {
                        z = true;
                    }
                    sb.append(DbStore.this.sEventMonitors[i2].toString());
                    sb.append(";");
                }
            }
            DbStore.this.mEngine.getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_to_bytes);
            if (i >= DbStore.LIMIT_PACK_SIZE || z) {
                throw new RuntimeException(sb.toString(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MonitorKey getMonitorKey(int i) {
        MonitorKey monitorKey = MonitorKey.event_v3;
        if (i == 0) {
            return MonitorKey.event;
        }
        if (i == 2) {
            return MonitorKey.log_data;
        }
        return MonitorKey.event_v3;
    }
}

package com.bytedance.applog.adaptor;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.concurrent.AppLogExecutors;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.store.DbStore;
import com.bytedance.applog.store.Pack;
import com.bytedance.applog.util.DateUtils;
import com.bytedance.applog.util.Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OldAppLogDataMigrator {
    private static final String oldAppLogDbName = "ss_app_log.db";
    private static final String queryOldAppLogEventsSql = "SELECT event._id as _id, category, tag, label, event.value, ext_value, ext_json, user_id, event.timestamp, event.event_index as event_index, user_type, user_is_login, user_is_auth, uid, disable_personalization, s.value as session_id FROM event left join session s on event.session_id  = s._id order by event._id asc limit ?";
    private static final String queryOldAppLogLogsSql = "select _id, value, timestamp from queue order by _id asc limit 2";
    private static final String queryOldAppLogPagesSql = "select p.name, p.duration, s.value, s.timestamp from page p left join session as s on p.session_id  = s._id where s.value is not null and s.timestamp is not null";
    private static final List<String> logTags = Collections.singletonList("OldAppLogDataMigrator");
    private static volatile int queryEventMaxNum = 1000;
    private static volatile boolean enableMigrateEvent = false;
    private static volatile boolean enableMigrateStayDuration = false;
    private static volatile boolean enableMigrateLog = false;

    public static void setMaxEventNumOnceMigrate(int i) {
        queryEventMaxNum = i;
    }

    public static void setEventMigrateEnabled(boolean z) {
        enableMigrateEvent = z;
    }

    public static void setStayDurationMigrateEnabled(boolean z) {
        enableMigrateStayDuration = z;
    }

    public static void setLogMigrateEnabled(boolean z) {
        enableMigrateLog = z;
    }

    public static void migrateStayDuration(final AppLogInstance appLogInstance, final DbStore dbStore) {
        if (enableMigrateStayDuration && appLogInstance.isMigrateOldAppLogDataEnabled()) {
            appLogInstance.getLogger().info(logTags, "Start to migrate stay duration data with pages...", new Object[0]);
            AppLogExecutors.getSingleExecutor().submit(new Runnable() { // from class: com.bytedance.applog.adaptor.OldAppLogDataMigrator.1
                @Override // java.lang.Runnable
                public void run() {
                    Cursor rawQuery;
                    String str;
                    int i = 0;
                    AppLogInstance.this.getLogger().info(OldAppLogDataMigrator.logTags, "Start to do migrate stay duration data task...", new Object[0]);
                    Context context = AppLogInstance.this.getContext();
                    String str2 = BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
                    SQLiteDatabase writableDatabase = new EmptyDbOpenHelper((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), OldAppLogDataMigrator.oldAppLogDbName).getWritableDatabase();
                    int i2 = 2;
                    HashMap hashMap = new HashMap(2);
                    Cursor cursor = null;
                    try {
                        writableDatabase.beginTransaction();
                        rawQuery = writableDatabase.rawQuery(OldAppLogDataMigrator.queryOldAppLogPagesSql, null);
                        while (rawQuery.moveToNext()) {
                            try {
                                String string = rawQuery.getString(i);
                                long j = rawQuery.getLong(1);
                                String string2 = rawQuery.getString(i2);
                                long j2 = rawQuery.getLong(3);
                                JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(hashMap.get(string2), JSONObject.class, str2);
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                String str3 = str2;
                                jSONObject.put(Api.KEY_DURATION, jSONObject.optLong(Api.KEY_DURATION, 0L) + j);
                                jSONObject.put(Api.KEY_DATETIME, DateUtils.getDateTimeFormat().format(new Date(j2)));
                                jSONObject.put(Api.KEY_SESSION_ID, string2);
                                jSONObject.put(Api.KEY_LOCAL_TIME_MS, j2);
                                if (!TextUtils.isEmpty(AppLogInstance.this.getAbSdkVersion())) {
                                    jSONObject.put(Api.KEY_AB_SDK_VERSION, AppLogInstance.this.getAbSdkVersion());
                                }
                                if (!TextUtils.isEmpty(AppLogInstance.this.getUserUniqueID())) {
                                    jSONObject.put(Api.KEY_USER_UNIQUE_ID, AppLogInstance.this.getUserUniqueID());
                                }
                                jSONObject.put(Api.KEY_EVENT_INDEX, 0);
                                JSONArray optJSONArray = jSONObject.optJSONArray(Api.KEY_ACTIVITES);
                                if (optJSONArray == null) {
                                    optJSONArray = new JSONArray();
                                }
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(0, string);
                                jSONArray.put(1, j);
                                optJSONArray.put(jSONArray);
                                jSONObject.put(Api.KEY_ACTIVITES, optJSONArray);
                                hashMap.put(string2, jSONObject);
                                str2 = str3;
                                i = 0;
                                i2 = 2;
                            } catch (Throwable th) {
                                th = th;
                                cursor = rawQuery;
                                try {
                                    AppLogInstance.this.getLogger().error(OldAppLogDataMigrator.logTags, "Cannot migrate old applog sd data", th, new Object[0]);
                                    AppLogInstance.this.getMonitor().record(MonitorKey.migrate_old, MonitorState.f_migrate_old_sd_failed);
                                    Utils.endDbTransactionSafely(writableDatabase);
                                    Utils.closeSafely(cursor);
                                    Utils.closeSafely(writableDatabase);
                                } catch (Throwable th2) {
                                    Utils.endDbTransactionSafely(writableDatabase);
                                    Utils.closeSafely(cursor);
                                    Utils.closeSafely(writableDatabase);
                                    throw th2;
                                }
                            }
                        }
                        str = str2;
                        AppLogInstance.this.getLogger().info(OldAppLogDataMigrator.logTags, "Total {} terminate found.", Integer.valueOf(hashMap.size()));
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (hashMap.isEmpty()) {
                        AppLogInstance.this.getLogger().info(OldAppLogDataMigrator.logTags, "No terminate found.", new Object[0]);
                        writableDatabase.setTransactionSuccessful();
                        Utils.endDbTransactionSafely(writableDatabase);
                        Utils.closeSafely(rawQuery);
                        Utils.closeSafely(writableDatabase);
                        return;
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        String str4 = str;
                        jSONArray2.put((JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, str4));
                        AppLogInstance.this.getMonitor().record(MonitorKey.terminate, MonitorState.init);
                        str = str4;
                    }
                    dbStore.saveAndDeleteDataFromPack(Pack.fromTerminateArray(AppLogInstance.this.getAppId(), AppLogInstance.this.getHeader(), jSONArray2, 11), true, null, null);
                    AppLogInstance.this.getLogger().info(OldAppLogDataMigrator.logTags, "Pack saved.", new Object[0]);
                    AppLogInstance.this.getLogger().info(OldAppLogDataMigrator.logTags, "Old {} pages deleted.", Integer.valueOf(writableDatabase.delete("page", null, null)));
                    writableDatabase.setTransactionSuccessful();
                    Utils.endDbTransactionSafely(writableDatabase);
                    Utils.closeSafely(rawQuery);
                    Utils.closeSafely(writableDatabase);
                }
            });
        }
    }

    public static void migrateEvents(final AppLogInstance appLogInstance, final DbStore dbStore) {
        if (enableMigrateEvent && appLogInstance.isMigrateOldAppLogDataEnabled()) {
            appLogInstance.getLogger().info(logTags, "Start to migrate events...", new Object[0]);
            AppLogExecutors.getSingleExecutor().submit(new Runnable() { // from class: com.bytedance.applog.adaptor.OldAppLogDataMigrator.2
                /* JADX WARN: Can't wrap try/catch for region: R(33:(5:(2:26|(61:28|(1:30)|31|32|33|34|(1:36)(1:218)|37|38|39|40|(2:42|43)(1:215)|44|45|46|(1:48)(1:212)|49|(1:51)(1:211)|52|(1:54)(1:210)|55|56|(1:58)(1:209)|59|60|61|62|(2:64|(26:66|(1:68)|69|(1:71)|72|73|74|75|76|77|(1:137)|81|(1:136)|84|(1:135)|88|(1:134)|91|(1:133)|94|(1:96)|97|98|99|100|127)(1:144))(1:206)|145|146|147|148|149|150|151|152|153|154|(1:156)|157|(2:195|196)|159|(1:161)|162|(1:194)|166|(1:193)|169|170|(1:192)|174|(1:190)|177|(1:189)|180|(2:185|186)|182|183|184|100|127))|183|184|100|127)|147|148|149|150|151|152|153|154|(0)|157|(0)|159|(0)|162|(1:164)|194|166|(0)|193|169|170|(1:172)|192|174|(0)|190|177|(0)|189|180|(0)|182) */
                /* JADX WARN: Code restructure failed: missing block: B:201:0x0311, code lost:
                
                    r2 = r11;
                    r3 = r3;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:203:0x030f, code lost:
                
                    r3 = r10;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:114:0x044f A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:116:0x0450  */
                /* JADX WARN: Removed duplicated region for block: B:156:0x027a A[Catch: all -> 0x0311, TRY_LEAVE, TryCatch #9 {all -> 0x0311, blocks: (B:154:0x026c, B:156:0x027a, B:161:0x0295, B:162:0x0297, B:166:0x02a7, B:169:0x02b3, B:193:0x02b1, B:194:0x02a5), top: B:153:0x026c }] */
                /* JADX WARN: Removed duplicated region for block: B:161:0x0295 A[Catch: all -> 0x0311, TRY_ENTER, TryCatch #9 {all -> 0x0311, blocks: (B:154:0x026c, B:156:0x027a, B:161:0x0295, B:162:0x0297, B:166:0x02a7, B:169:0x02b3, B:193:0x02b1, B:194:0x02a5), top: B:153:0x026c }] */
                /* JADX WARN: Removed duplicated region for block: B:185:0x02e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:195:0x0286 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:206:0x0244  */
                /* JADX WARN: Removed duplicated region for block: B:209:0x0171  */
                /* JADX WARN: Removed duplicated region for block: B:210:0x0156  */
                /* JADX WARN: Removed duplicated region for block: B:211:0x0143  */
                /* JADX WARN: Removed duplicated region for block: B:212:0x0132  */
                /* JADX WARN: Removed duplicated region for block: B:215:0x0120  */
                /* JADX WARN: Removed duplicated region for block: B:218:0x00fd  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00e4 A[Catch: all -> 0x0345, TryCatch #1 {all -> 0x0345, blocks: (B:10:0x007d, B:15:0x009d, B:17:0x00a4, B:18:0x00aa, B:20:0x00b1, B:21:0x00ba, B:23:0x00c1, B:24:0x00ca, B:26:0x00d1, B:28:0x00db, B:30:0x00e4), top: B:9:0x007d }] */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00f8 A[Catch: all -> 0x0338, TryCatch #16 {all -> 0x0338, blocks: (B:34:0x00ee, B:36:0x00f8, B:37:0x00ff), top: B:33:0x00ee }] */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0119 A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #4 {all -> 0x032c, blocks: (B:40:0x010d, B:42:0x0119), top: B:39:0x010d }] */
                /* JADX WARN: Removed duplicated region for block: B:48:0x012b A[Catch: all -> 0x031d, TryCatch #19 {all -> 0x031d, blocks: (B:46:0x0125, B:48:0x012b, B:49:0x0134, B:51:0x013c, B:52:0x0145, B:54:0x014b, B:55:0x015a, B:58:0x016c, B:59:0x0173), top: B:45:0x0125 }] */
                /* JADX WARN: Removed duplicated region for block: B:51:0x013c A[Catch: all -> 0x031d, TryCatch #19 {all -> 0x031d, blocks: (B:46:0x0125, B:48:0x012b, B:49:0x0134, B:51:0x013c, B:52:0x0145, B:54:0x014b, B:55:0x015a, B:58:0x016c, B:59:0x0173), top: B:45:0x0125 }] */
                /* JADX WARN: Removed duplicated region for block: B:54:0x014b A[Catch: all -> 0x031d, TryCatch #19 {all -> 0x031d, blocks: (B:46:0x0125, B:48:0x012b, B:49:0x0134, B:51:0x013c, B:52:0x0145, B:54:0x014b, B:55:0x015a, B:58:0x016c, B:59:0x0173), top: B:45:0x0125 }] */
                /* JADX WARN: Removed duplicated region for block: B:58:0x016c A[Catch: all -> 0x031d, TRY_ENTER, TryCatch #19 {all -> 0x031d, blocks: (B:46:0x0125, B:48:0x012b, B:49:0x0134, B:51:0x013c, B:52:0x0145, B:54:0x014b, B:55:0x015a, B:58:0x016c, B:59:0x0173), top: B:45:0x0125 }] */
                /* JADX WARN: Removed duplicated region for block: B:64:0x0183 A[Catch: all -> 0x0318, TryCatch #15 {all -> 0x0318, blocks: (B:62:0x017b, B:64:0x0183, B:66:0x018d, B:68:0x0196, B:69:0x019d, B:71:0x01a5), top: B:61:0x017b }] */
                /* JADX WARN: Type inference failed for: r11v10 */
                /* JADX WARN: Type inference failed for: r11v11 */
                /* JADX WARN: Type inference failed for: r11v4 */
                /* JADX WARN: Type inference failed for: r11v8 */
                /* JADX WARN: Type inference failed for: r11v9, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r3v16 */
                /* JADX WARN: Type inference failed for: r3v27 */
                /* JADX WARN: Type inference failed for: r3v28 */
                /* JADX WARN: Type inference failed for: r3v29 */
                /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r9v10 */
                /* JADX WARN: Type inference failed for: r9v4 */
                /* JADX WARN: Type inference failed for: r9v5 */
                /* JADX WARN: Type inference failed for: r9v6, types: [org.json.JSONObject] */
                /* JADX WARN: Type inference failed for: r9v8, types: [org.json.JSONObject] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 1146
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.adaptor.OldAppLogDataMigrator.AnonymousClass2.run():void");
                }
            });
        }
    }

    public static void migrateQueueLogs(final AppLogInstance appLogInstance, final DbStore dbStore) {
        if (enableMigrateLog && appLogInstance.isMigrateOldAppLogDataEnabled()) {
            appLogInstance.getLogger().info(logTags, "Start to migrate packed logs data...", new Object[0]);
            AppLogExecutors.getSingleExecutor().submit(new Runnable() { // from class: com.bytedance.applog.adaptor.OldAppLogDataMigrator.3
                /* JADX WARN: Removed duplicated region for block: B:24:0x011c A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:26:0x011d  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 306
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.adaptor.OldAppLogDataMigrator.AnonymousClass3.run():void");
                }
            });
        }
    }
}

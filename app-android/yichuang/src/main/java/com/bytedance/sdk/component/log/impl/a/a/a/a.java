package com.bytedance.sdk.component.log.impl.a.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AdEventRepoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    protected List<String> a;
    private final Context b;
    private com.bytedance.sdk.component.log.impl.c.b.a c;

    public byte c() {
        return (byte) 2;
    }

    public byte d() {
        return (byte) 0;
    }

    public a(Context context, com.bytedance.sdk.component.log.impl.c.b.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = new ArrayList();
        this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = aVar;
    }

    public Context getContext() {
        return this.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (r1 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r1 != null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int a() {
        /*
            r11 = this;
            monitor-enter(r11)
            r0 = 0
            r1 = 0
            android.content.Context r2 = r11.getContext()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.lang.String r3 = "com.byted.broadcast.lite"
            android.content.Context r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r2, r3)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r4)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            r3 = r2
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.lang.String r4 = r11.b()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.lang.String r2 = "count(1)"
            java.lang.String[] r5 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.log.impl.a.a.c.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            if (r1 == 0) goto L34
            r1.moveToFirst()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
        L34:
            if (r1 == 0) goto L47
            goto L40
        L37:
            r0 = move-exception
            if (r1 == 0) goto L3d
            r1.close()     // Catch: java.lang.Exception -> L3d java.lang.Throwable -> L44
        L3d:
            throw r0     // Catch: java.lang.Throwable -> L44
        L3e:
            if (r1 == 0) goto L47
        L40:
            r1.close()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            goto L47
        L44:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        L47:
            monitor-exit(r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.log.impl.a.a.a.a.a():int");
    }

    public String b() {
        return i.d().b().b();
    }

    public synchronized List<com.bytedance.sdk.component.log.impl.c.a> a(int i, String str) {
        LinkedList linkedList;
        long a = com.bytedance.sdk.component.log.impl.core.a.a(i, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        String str2 = null;
        if (a > 0 && !TextUtils.isEmpty(str)) {
            str2 = str + " DESC limit " + a;
        }
        String str3 = str2;
        linkedList = new LinkedList();
        this.a.clear();
        Cursor query = com.bytedance.sdk.component.log.impl.a.a.c.query((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str3);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    try {
                        String string = query.getString(query.getColumnIndex("id"));
                        String string2 = query.getString(query.getColumnIndex("value"));
                        if (query.getInt(query.getColumnIndex("encrypt")) == 1) {
                            string2 = i.d().l().decryptWithCBC(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.a.add(string);
                        } else {
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.log.impl.c.a.a aVar = new com.bytedance.sdk.component.log.impl.c.a.a(string, jSONObject);
                            aVar.a(d());
                            aVar.b(c());
                            com.bytedance.sdk.component.log.impl.b.c.a("log_show_query :" + jSONObject.optString(Api.COL_LABEL) + " " + ((int) aVar.e()));
                            linkedList.add(aVar);
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.log.impl.b.c.b(th.getMessage());
                    }
                } catch (Throwable th2) {
                    if (query != null) {
                        try {
                            query.close();
                            if (!this.a.isEmpty()) {
                                a(this.a);
                                this.a.clear();
                            }
                        } catch (Exception unused) {
                        }
                    }
                    throw th2;
                }
            }
            if (query != null) {
                try {
                    query.close();
                    if (!this.a.isEmpty()) {
                        a(this.a);
                        this.a.clear();
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return linkedList;
    }

    public synchronized List<com.bytedance.sdk.component.log.impl.c.a> a(String str) {
        return a(this.c.b(), str);
    }

    public synchronized void a(com.bytedance.sdk.component.log.impl.c.a aVar) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject g = aVar2.g();
        if (g != null && !TextUtils.isEmpty(aVar2.c())) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", aVar2.c());
            String encryptWithCBC = i.d().l().encryptWithCBC(g.toString());
            if (!TextUtils.isEmpty(encryptWithCBC)) {
                contentValues.put("value", encryptWithCBC);
                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("retry", (Integer) 0);
                contentValues.put("encrypt", (Integer) 1);
                com.bytedance.sdk.component.log.impl.a.a.c.insert((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b(), contentValues);
            }
        } else {
            com.bytedance.sdk.component.log.impl.b.c.b("log_show_save", "save error");
        }
    }

    public synchronized void a(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.log.impl.b.c.a("adevent repo delete: " + list2.size());
        com.bytedance.sdk.component.log.impl.a.a.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "DELETE FROM " + b() + " WHERE " + a("id", list2, 1000, true));
        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.Y(), list2.size());
    }

    public synchronized void delete(List<com.bytedance.sdk.component.log.impl.c.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null && list2.size() != 0) {
            LinkedList linkedList = new LinkedList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!TextUtils.isEmpty(aVar.c())) {
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.Y(), 1);
                }
                linkedList.add(aVar.c());
            }
            com.bytedance.sdk.component.log.impl.a.a.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "DELETE FROM " + b() + " WHERE " + a("id", linkedList, 1000, true));
        }
    }

    public synchronized boolean a(int i) {
        return a() >= this.c.a();
    }

    public static String e() {
        return "CREATE TABLE IF NOT EXISTS " + i.d().b().b() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    private static String a(String str, List<?> list, int i, boolean z) {
        int i2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int min = Math.min(i, 1000);
        int size = list2.size();
        if (size % min == 0) {
            i2 = size / min;
        } else {
            i2 = (size / min) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * min;
            String a = a(TextUtils.join("','", list2.subList(i4, Math.min(i4 + min, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(a);
            sb.append("')");
        }
        return a(sb.toString(), str + str2 + "('')");
    }

    private static String a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}

package com.apm.insight.e.b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.l.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends a<com.apm.insight.e.a.a> {
    public b() {
        super("duplicatelog");
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public ContentValues a2(com.apm.insight.e.a.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", aVar.f594a);
        contentValues.put("insert_time", Long.valueOf(aVar.f595b));
        return contentValues;
    }

    @Override // com.apm.insight.e.b.a
    public /* synthetic */ ContentValues a(com.apm.insight.e.a.a aVar) {
        return a2((com.apm.insight.e.a.a) ZeusTransformUtils.preCheckCast(aVar, com.apm.insight.e.a.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.apm.insight.e.b.a
    public HashMap<String, String> a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("path", "TEXT");
        hashMap.put("insert_time", "INTEGER");
        hashMap.put("ext1", "TEXT");
        hashMap.put("ext2", "TEXT");
        return hashMap;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(SQLiteDatabase sQLiteDatabase, com.apm.insight.e.a.a aVar) {
        if (aVar == null || a(sQLiteDatabase, aVar.f594a)) {
            return;
        }
        super.a(sQLiteDatabase, (SQLiteDatabase) aVar);
        try {
            sQLiteDatabase.execSQL("delete from " + this.f597b + " where _id in (select _id from " + this.f597b + " order by insert_time desc limit 1000 offset 500)");
        } catch (Exception e) {
            q.b((Throwable) e);
        }
    }

    @Override // com.apm.insight.e.b.a
    public /* synthetic */ void a(SQLiteDatabase sQLiteDatabase, com.apm.insight.e.a.a aVar) {
        a2(sQLiteDatabase, (com.apm.insight.e.a.a) ZeusTransformUtils.preCheckCast(aVar, com.apm.insight.e.a.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(android.database.sqlite.SQLiteDatabase r11, java.lang.String r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L2e
            boolean r1 = android.text.TextUtils.isEmpty(r12)
            if (r1 == 0) goto La
            goto L2e
        La:
            r1 = 1
            java.lang.String r3 = r10.f597b     // Catch: java.lang.Throwable -> L26
            r4 = 0
            java.lang.String r5 = "path=?"
            java.lang.String[] r6 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L26
            r6[r0] = r12     // Catch: java.lang.Throwable -> L26
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L26
            int r12 = r11.getCount()     // Catch: java.lang.Throwable -> L26
            r11.close()     // Catch: java.lang.Throwable -> L24
            goto L2b
        L24:
            r11 = move-exception
            goto L28
        L26:
            r11 = move-exception
            r12 = 0
        L28:
            com.apm.insight.l.q.b(r11)
        L2b:
            if (r12 <= 0) goto L2e
            r0 = 1
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.e.b.b.a(android.database.sqlite.SQLiteDatabase, java.lang.String):boolean");
    }
}

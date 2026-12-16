package com.bytedance.android.live.effect;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.Metadata;

/* compiled from: LiveEffectSQLHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/effect/LiveEffectSQLHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "findEffectUseCount", "", "effectId", "", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "newVersion", "updateEffectUseCount", "count", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveEffectSQLHelper extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3947a = new a(null);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    /* compiled from: LiveEffectSQLHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/effect/LiveEffectSQLHelper$Companion;", "", "()V", "COUNT", "", "DATABASE_NAME", "EFFECT_COUNT_TABLE_NAME", "EFFECT_ID", "TAG", "VERSION", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveEffectSQLHelper(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "live_effect.db"
            r1 = 0
            r2 = 1
            r3.<init>(r4, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveEffectSQLHelper.<init>(android.content.Context):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        if (db != null) {
            db.execSQL("CREATE TABLE IF NOT EXISTS live_effect_count (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT ,effect_id TEXT,count INTEGER)");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r10 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r14, int r15) {
        /*
            r13 = this;
            java.lang.String r0 = "effectId"
            kotlin.jvm.internal.l.d(r14, r0)
            android.database.sqlite.SQLiteDatabase r0 = r13.getWritableDatabase()
            java.lang.Class<android.database.Cursor> r1 = android.database.Cursor.class
            r9 = 0
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r1, r2)
            r10 = r1
            android.database.Cursor r10 = (android.database.Cursor) r10
            java.lang.String r2 = "live_effect_count"
            r3 = 0
            java.lang.String r4 = "effect_id=?"
            r11 = 1
            java.lang.String[] r5 = new java.lang.String[r11]     // Catch: java.lang.Throwable -> L59
            r12 = 0
            r5[r12] = r14     // Catch: java.lang.Throwable -> L59
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L59
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L59
            r1.<init>()     // Catch: java.lang.Throwable -> L59
            java.lang.String r2 = "effect_id"
            r1.put(r2, r14)     // Catch: java.lang.Throwable -> L59
            java.lang.String r2 = "count"
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.Throwable -> L59
            r1.put(r2, r15)     // Catch: java.lang.Throwable -> L59
            java.lang.String r15 = "query"
            kotlin.jvm.internal.l.b(r10, r15)     // Catch: java.lang.Throwable -> L59
            int r15 = r10.getCount()     // Catch: java.lang.Throwable -> L59
            java.lang.String r2 = "live_effect_count"
            if (r15 != 0) goto L4c
            r0.insert(r2, r9, r1)     // Catch: java.lang.Throwable -> L59
            goto L55
        L4c:
            java.lang.String r15 = "effect_id=?"
            java.lang.String[] r3 = new java.lang.String[r11]     // Catch: java.lang.Throwable -> L59
            r3[r12] = r14     // Catch: java.lang.Throwable -> L59
            r0.update(r2, r1, r15, r3)     // Catch: java.lang.Throwable -> L59
        L55:
            r10.close()
            goto L62
        L59:
            r14 = move-exception
            java.lang.String r15 = "LiveEffectSQLHelper"
            com.bytedance.android.live.core.b.a.b(r15, r14)     // Catch: java.lang.Throwable -> L66
            if (r10 == 0) goto L62
            goto L55
        L62:
            r0.close()
            return
        L66:
            r14 = move-exception
            if (r10 == 0) goto L6c
            r10.close()
        L6c:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveEffectSQLHelper.a(java.lang.String, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004b, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r9 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "effectId"
            kotlin.jvm.internal.l.d(r12, r0)
            android.database.sqlite.SQLiteDatabase r0 = r11.getReadableDatabase()
            java.lang.Class<android.database.Cursor> r1 = android.database.Cursor.class
            r2 = 0
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r1, r3)
            r9 = r1
            android.database.Cursor r9 = (android.database.Cursor) r9
            r10 = 0
            java.lang.String r2 = "live_effect_count"
            r3 = 0
            java.lang.String r4 = "effect_id=?"
            r1 = 1
            java.lang.String[] r5 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L3f
            r5[r10] = r12     // Catch: java.lang.Throwable -> L3f
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r0
            android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L3f
            boolean r12 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L3f
            if (r12 == 0) goto L39
            java.lang.String r12 = "count"
            int r12 = r9.getColumnIndex(r12)     // Catch: java.lang.Throwable -> L3f
            int r12 = r9.getInt(r12)     // Catch: java.lang.Throwable -> L3f
            r10 = r12
        L39:
            if (r9 == 0) goto L48
        L3b:
            r9.close()
            goto L48
        L3f:
            r12 = move-exception
            java.lang.String r1 = "LiveEffectSQLHelper"
            com.bytedance.android.live.core.b.a.b(r1, r12)     // Catch: java.lang.Throwable -> L4c
            if (r9 == 0) goto L48
            goto L3b
        L48:
            r0.close()
            return r10
        L4c:
            r12 = move-exception
            if (r9 == 0) goto L52
            r9.close()
        L52:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveEffectSQLHelper.a(java.lang.String):int");
    }
}

package com.bytedance.android.live.effect.composer;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: LiveComposerSQLiteHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0014\u0010\u0010\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerSQLiteHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getComposerNodeList", "", "Lcom/bytedance/android/live/effect/composer/LiveComposerNode;", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "", "newVersion", "saveComposerNodeList", "list", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveComposerSQLiteHelper extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3961a = new a(null);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    /* compiled from: LiveComposerSQLiteHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerSQLiteHelper$Companion;", "", "()V", "DATABASE_NAME", "", "EFFECT_ID", "NODE_ID", "PANEL", "PATH", "TABLE_NAME", "TAG", "TAG_KEY", "TAG_TABLE_NAME", "UPDATE_TIME", "USE", "VALUE", "VERSION", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.d.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveComposerSQLiteHelper(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "live_composer.db"
            r1 = 0
            r2 = 2
            r3.<init>(r4, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerSQLiteHelper.<init>(android.content.Context):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        if (db != null) {
            db.execSQL("CREATE TABLE IF NOT EXISTS live_composer_node (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,panel TEXT,effect_id TEXT,path TEXT,update_time INTEGER,use INTEGER)");
        }
        if (db != null) {
            db.execSQL("CREATE TABLE IF NOT EXISTS live_composer_tag_node(id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,tag TEXT,value REAL,node_id INTEGER)");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.List<com.bytedance.android.live.effect.composer.LiveComposerNode> r14) {
        /*
            r13 = this;
            java.lang.String r0 = "name=?"
            java.lang.String r1 = "sqlite_sequence"
            java.lang.String r2 = "LiveComposerSQLiteHelper"
            java.lang.String r3 = "live_composer_tag_node"
            java.lang.String r4 = "live_composer_node"
            java.lang.Class<java.util.List> r5 = java.util.List.class
            java.lang.String r6 = "com.byted.broadcast.lite"
            java.lang.Object r14 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r14, r5, r6)
            java.util.List r14 = (java.util.List) r14
            java.lang.String r5 = "list"
            kotlin.jvm.internal.l.d(r14, r5)
            android.database.sqlite.SQLiteDatabase r5 = r13.getWritableDatabase()
            r5.beginTransaction()
            r7 = 0
            r5.delete(r4, r7, r7)     // Catch: java.lang.Throwable -> L3a
            java.lang.String[] r8 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L3a
            r5.delete(r1, r0, r8)     // Catch: java.lang.Throwable -> L3a
            r5.delete(r3, r7, r7)     // Catch: java.lang.Throwable -> L3a
            java.lang.String[] r8 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L3a
            r5.delete(r1, r0, r8)     // Catch: java.lang.Throwable -> L3a
            r5.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L3a
            goto L3e
        L3a:
            r0 = move-exception
            com.bytedance.android.live.core.b.a.b(r2, r0)     // Catch: java.lang.Throwable -> L10c
        L3e:
            r5.endTransaction()
            r5.close()
            android.database.sqlite.SQLiteDatabase r0 = r13.getWritableDatabase()
            java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
            java.lang.Object r14 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r14, r1, r6)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L54:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto L108
            java.lang.Object r1 = r14.next()
            java.lang.Class<com.bytedance.android.live.effect.d.c> r5 = com.bytedance.android.live.effect.composer.LiveComposerNode.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r6)
            com.bytedance.android.live.effect.d.c r1 = (com.bytedance.android.live.effect.composer.LiveComposerNode) r1
            r0.beginTransaction()
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch: java.lang.Throwable -> Lfa
            r5.<init>()     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r8 = "panel"
            java.lang.String r9 = r1.getPanel()     // Catch: java.lang.Throwable -> Lfa
            r5.put(r8, r9)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r8 = "effect_id"
            java.lang.String r9 = r1.getEffectId()     // Catch: java.lang.Throwable -> Lfa
            r5.put(r8, r9)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r8 = "path"
            java.lang.String r9 = r1.getPath()     // Catch: java.lang.Throwable -> Lfa
            r5.put(r8, r9)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r8 = "update_time"
            long r9 = r1.getUpdateTime()     // Catch: java.lang.Throwable -> Lfa
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> Lfa
            r5.put(r8, r9)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r8 = "use"
            boolean r9 = r1.getUse()     // Catch: java.lang.Throwable -> Lfa
            if (r9 == 0) goto La2
            r9 = 1
            goto La3
        La2:
            r9 = 0
        La3:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lfa
            r5.put(r8, r9)     // Catch: java.lang.Throwable -> Lfa
            long r8 = r0.insert(r4, r7, r5)     // Catch: java.lang.Throwable -> Lfa
            java.util.List r1 = r1.g()     // Catch: java.lang.Throwable -> Lfa
            java.lang.Class<java.lang.Iterable> r5 = java.lang.Iterable.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r6)     // Catch: java.lang.Throwable -> Lfa
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> Lfa
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lfa
        Lbe:
            boolean r5 = r1.hasNext()     // Catch: java.lang.Throwable -> Lfa
            if (r5 == 0) goto Lf6
            java.lang.Object r5 = r1.next()     // Catch: java.lang.Throwable -> Lfa
            java.lang.Class<com.bytedance.android.live.effect.d.f> r10 = com.bytedance.android.live.effect.composer.LiveComposerTagNode.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r10, r6)     // Catch: java.lang.Throwable -> Lfa
            com.bytedance.android.live.effect.d.f r5 = (com.bytedance.android.live.effect.composer.LiveComposerTagNode) r5     // Catch: java.lang.Throwable -> Lfa
            android.content.ContentValues r10 = new android.content.ContentValues     // Catch: java.lang.Throwable -> Lfa
            r10.<init>()     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r11 = "tag"
            java.lang.String r12 = r5.getTag()     // Catch: java.lang.Throwable -> Lfa
            r10.put(r11, r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r11 = "value"
            java.lang.Float r5 = r5.getValue()     // Catch: java.lang.Throwable -> Lfa
            r10.put(r11, r5)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r5 = "node_id"
            java.lang.Long r11 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> Lfa
            r10.put(r5, r11)     // Catch: java.lang.Throwable -> Lfa
            r0.insert(r3, r7, r10)     // Catch: java.lang.Throwable -> Lfa
            goto Lbe
        Lf6:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> Lfa
            goto Lfe
        Lfa:
            r1 = move-exception
            com.bytedance.android.live.core.b.a.b(r2, r1)     // Catch: java.lang.Throwable -> L103
        Lfe:
            r0.endTransaction()
            goto L54
        L103:
            r14 = move-exception
            r0.endTransaction()
            throw r14
        L108:
            r0.close()
            return
        L10c:
            r14 = move-exception
            r5.endTransaction()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerSQLiteHelper.a(java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0148, code lost:
    
        if (r16 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014a, code lost:
    
        r16.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015c, code lost:
    
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0167, code lost:
    
        return (java.util.List) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, java.util.List.class, "com.byted.broadcast.lite");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0159, code lost:
    
        if (r16 == null) goto L58;
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.live.effect.composer.LiveComposerNode> a() {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerSQLiteHelper.a():java.util.List");
    }
}

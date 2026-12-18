package e.b.a.l;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import e.b.a.m.q;
import e.b.a.m.r;
import e.b.a.m.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DbStore.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap<String, e.b.a.l.b> f330d;

    /* renamed from: e, reason: collision with root package name */
    public static final e.b.a.l.b[] f331e;

    /* renamed from: f, reason: collision with root package name */
    public static final b[] f332f;
    public final e.b.a.e.b a;
    public final a b;

    /* renamed from: c, reason: collision with root package name */
    public String f333c;

    /* compiled from: DbStore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends SQLiteOpenHelper {
        public a(@Nullable Context context, @Nullable String str, @Nullable SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(context, str, cursorFactory, i);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<e.b.a.l.b> it = d.f330d.values().iterator();
                while (it.hasNext()) {
                    String f2 = it.next().f();
                    if (f2 != null) {
                        sQLiteDatabase.execSQL(f2);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Throwable th) {
                try {
                    r.d(th);
                } finally {
                    t.d(sQLiteDatabase);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            onUpgrade(sQLiteDatabase, i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            r.c("onUpgrade, " + i + ", " + i2, null);
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<e.b.a.l.b> it = d.f330d.values().iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next().m());
                }
                sQLiteDatabase.setTransactionSuccessful();
            } finally {
                try {
                    t.d(sQLiteDatabase);
                    onCreate(sQLiteDatabase);
                } catch (Throwable th) {
                }
            }
            t.d(sQLiteDatabase);
            onCreate(sQLiteDatabase);
        }
    }

    /* compiled from: DbStore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b {
        public String a;
        public int b;

        /* renamed from: c, reason: collision with root package name */
        public int f334c;

        public final void a(e.b.a.l.b bVar) {
            String j = bVar.j();
            if (j == null || j.length() <= this.b) {
                return;
            }
            this.a = bVar.l();
            this.b = j.length();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.f334c);
            sb.append("-");
            sb.append(this.a);
            sb.append("-");
            sb.append(this.b);
            return sb.toString();
        }
    }

    static {
        HashMap<String, e.b.a.l.b> hashMap = new HashMap<>();
        f330d = hashMap;
        hashMap.put("page", new j());
        hashMap.put("launch", new h());
        hashMap.put("terminate", new m());
        hashMap.put("pack", new i());
        e.b.a.l.b[] bVarArr = {new e(), new g(null, false, null), new f(BuildConfig.FLAVOR, new JSONObject())};
        f331e = bVarArr;
        for (e.b.a.l.b bVar : bVarArr) {
            i(bVar);
        }
        f330d.put("profile", new k(null, null));
        f332f = new b[]{new b(), new b(), new b()};
    }

    public d(e.b.a.e.b bVar, String str) {
        this.b = new a(bVar.b, str, null, 39);
        this.a = bVar;
    }

    public static void i(e.b.a.l.b bVar) {
        f330d.put(bVar.m(), bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d3, code lost:
    
        if (r10 != null) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(int r18, android.database.sqlite.SQLiteDatabase r19, java.lang.String r20, boolean r21, org.json.JSONArray[] r22, long[] r23) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.l.d.a(int, android.database.sqlite.SQLiteDatabase, java.lang.String, boolean, org.json.JSONArray[], long[]):int");
    }

    public final String b(String str, String str2, boolean z, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM ");
        sb.append(str);
        sb.append(" WHERE ");
        sb.append("session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str2);
        sb.append("' AND ");
        sb.append("_id");
        sb.append("<=");
        sb.append(j);
        return sb.toString();
    }

    @NonNull
    public ArrayList<i> c() {
        Cursor cursor;
        ArrayList<i> arrayList = new ArrayList<>();
        i iVar = (i) f330d.get("pack");
        try {
            cursor = this.b.getWritableDatabase().rawQuery("SELECT * FROM pack ORDER BY _id DESC LIMIT 8", null);
            while (cursor.moveToNext()) {
                try {
                    iVar = (i) iVar.clone();
                    iVar.b(cursor);
                    arrayList.add(iVar);
                } catch (Throwable th) {
                    th = th;
                    try {
                        r.d(th);
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
        r.c("queryPack, " + arrayList, null);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0199 A[Catch: all -> 0x019d, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x019d, blocks: (B:43:0x0199, B:95:0x017f), top: B:6:0x002f, outer: #10 }] */
    /* JADX WARN: Type inference failed for: r12v1, types: [e.b.a.l.h, e.b.a.l.b] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r32v0, types: [e.b.a.l.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<e.b.a.l.i> d(org.json.JSONObject r33) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.l.d.d(org.json.JSONObject):java.util.ArrayList");
    }

    public final JSONArray e(h hVar, HashMap<String, JSONObject> hashMap) {
        e.b.a.m.l lVar;
        JSONArray optJSONArray;
        JSONObject jSONObject = hashMap.get(hVar.f327d);
        JSONArray jSONArray = null;
        if (jSONObject != null && ((optJSONArray = jSONObject.optJSONArray("item_impression")) == null || optJSONArray.length() != 0)) {
            jSONArray = optJSONArray;
        }
        e.b.a.m.l lVar2 = e.b.a.m.i.a;
        if ((lVar2 != null ? lVar2.a() : false) && jSONArray != null && (lVar = e.b.a.m.i.a) != null) {
            lVar.a("item_impression", jSONArray);
        }
        return jSONArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0124, code lost:
    
        if (r10 != null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONArray f(e.b.a.l.h r22, boolean r23, e.b.a.l.m r24, e.b.a.l.j r25, android.database.sqlite.SQLiteDatabase r26) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.l.d.f(e.b.a.l.h, boolean, e.b.a.l.m, e.b.a.l.j, android.database.sqlite.SQLiteDatabase):org.json.JSONArray");
    }

    public final JSONObject g(h hVar, JSONObject jSONObject) {
        if (TextUtils.equals(hVar.m, this.a.f279f.n()) && hVar.l == this.a.f279f.m()) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            t.c(jSONObject2, jSONObject);
            jSONObject2.put("app_version", hVar.m);
            jSONObject2.put("version_code", hVar.l);
            return jSONObject2;
        } catch (JSONException e2) {
            r.d(e2);
            return jSONObject;
        }
    }

    public final void h(SQLiteDatabase sQLiteDatabase, HashMap<String, JSONObject> hashMap) {
        h hVar = (h) f330d.get("launch");
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.rawQuery("SELECT * FROM launch ORDER BY _id LIMIT 5", null);
                while (cursor.moveToNext()) {
                    hVar.b(cursor);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        q.a().c(hVar.a, hVar.f327d, jSONObject);
                    } catch (Throwable th) {
                        r.d(th);
                    }
                    hashMap.put(hVar.f327d, jSONObject);
                }
                cursor.close();
            } catch (Throwable th2) {
                r.d(th2);
            }
        } catch (Throwable th3) {
            try {
                r.d(th3);
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th4) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Throwable th5) {
                        r.d(th5);
                    }
                }
                throw th4;
            }
        }
    }

    public void j(i iVar, boolean z, SQLiteDatabase sQLiteDatabase, boolean z2) {
        boolean z3;
        e.b.a.i.g gVar;
        boolean z4 = true;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.b.getWritableDatabase();
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            try {
                sQLiteDatabase.beginTransaction();
            } catch (Throwable th) {
                try {
                    r.d(th);
                    if (!z3) {
                        return;
                    }
                } finally {
                    if (z3) {
                        t.d(sQLiteDatabase);
                    }
                }
            }
        }
        if (z2) {
            e.b.a.e.b bVar = this.a;
            if (bVar != null && (gVar = bVar.f276c) != null && gVar.o) {
                if (iVar.s == null) {
                    z4 = false;
                }
                if (!z4) {
                    r.b("DbStore:Filter no launch event.");
                }
            }
            if (sQLiteDatabase.insert("pack", null, iVar.c(null)) < 0) {
                if (iVar.s != null) {
                    p(null);
                }
                if (z3) {
                    return;
                } else {
                    return;
                }
            }
        }
        long j = iVar.p;
        if (j > 0) {
            sQLiteDatabase.execSQL(b("event", iVar.f327d, z, j));
        }
        long j2 = iVar.r;
        if (j2 > 0) {
            sQLiteDatabase.execSQL(b("eventv3", iVar.f327d, z, j2));
        }
        long j3 = iVar.x;
        if (j3 > 0) {
            sQLiteDatabase.execSQL(b("event_misc", iVar.f327d, z, j3));
        }
        if (z3) {
            sQLiteDatabase.setTransactionSuccessful();
        }
        if (!z3) {
            return;
        }
        t.d(sQLiteDatabase);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0094 A[Catch: all -> 0x00db, TryCatch #4 {all -> 0x00db, blocks: (B:35:0x008a, B:36:0x008e, B:38:0x0094, B:53:0x00a4, B:41:0x00ba, B:44:0x00c4, B:46:0x00d0, B:47:0x00d7), top: B:34:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9 A[Catch: all -> 0x00fb, LOOP:2: B:57:0x00e3->B:59:0x00e9, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x00fb, blocks: (B:56:0x00df, B:57:0x00e3, B:59:0x00e9), top: B:55:0x00df }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(@androidx.annotation.NonNull java.util.ArrayList<e.b.a.l.b> r15) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.l.d.k(java.util.ArrayList):void");
    }

    public void l(ArrayList<i> arrayList, ArrayList<i> arrayList2, ArrayList<i> arrayList3) {
        SQLiteDatabase sQLiteDatabase = null;
        r.c("setResult, " + arrayList + ", " + arrayList2, null);
        Iterator<i> it = arrayList2.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!arrayList3.contains(next) && Math.abs(System.currentTimeMillis() - next.b) > 864000000) {
                arrayList.add(next);
                it.remove();
            }
        }
        try {
            SQLiteDatabase sQLiteDatabase2 = this.b.getWritableDatabase();
            try {
                sQLiteDatabase2.beginTransaction();
                try {
                    Iterator<i> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        i next2 = it2.next();
                        if (arrayList3.contains(next2)) {
                            j(next2, true, sQLiteDatabase2, false);
                        } else {
                            sQLiteDatabase2.execSQL("DELETE FROM pack WHERE _id=?", new String[]{String.valueOf(next2.a)});
                        }
                    }
                } catch (Throwable th) {
                    r.d(th);
                }
                Iterator<i> it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    i next3 = it3.next();
                    if (next3.s != null) {
                        p(null);
                    }
                    if (!arrayList3.contains(next3)) {
                        long j = next3.a;
                        int i = next3.m + 1;
                        next3.m = i;
                        sQLiteDatabase2.execSQL("UPDATE pack SET _fail=" + i + " WHERE _id=" + j);
                    }
                }
                sQLiteDatabase2.setTransactionSuccessful();
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = sQLiteDatabase2;
                try {
                    r.d(th);
                    sQLiteDatabase2 = sQLiteDatabase;
                } finally {
                    t.d(sQLiteDatabase);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void m(JSONObject jSONObject, h hVar, i iVar, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr, ArrayList<i> arrayList, HashMap<String, JSONObject> hashMap) {
        long[] jArr2;
        SQLiteDatabase sQLiteDatabase2;
        i iVar2;
        SQLiteDatabase sQLiteDatabase3;
        i iVar3;
        StringBuilder b2 = e.a.a.a.a_.b("packCurrentData, ");
        b2.append(hVar.f327d);
        r.b(b2.toString());
        boolean p = p(hVar.f327d);
        int a2 = a(0, sQLiteDatabase, hVar.f327d, true, jSONArrayArr, jArr);
        JSONArray e2 = e(hVar, hashMap);
        if (p || q(jArr) || e2 != null) {
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            iVar2 = iVar;
            iVar.p(jSONObject, p ? hVar : null, null, null, jSONArrayArr, jArr, e2);
            if (e2 == null && a2 >= f331e.length) {
                i iVar4 = (i) iVar.clone();
                iVar4.s();
                arrayList.add(iVar4);
            } else {
                j(iVar2, true, sQLiteDatabase2, true);
            }
        } else {
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            iVar2 = iVar;
        }
        int i = a2;
        while (i < f331e.length) {
            i iVar5 = iVar2;
            SQLiteDatabase sQLiteDatabase4 = sQLiteDatabase2;
            i = a(i, sQLiteDatabase, hVar.f327d, true, jSONArrayArr, jArr);
            if (q(jArr2)) {
                sQLiteDatabase3 = sQLiteDatabase4;
                iVar3 = iVar5;
                iVar.p(jSONObject, p(hVar.f327d) ? hVar : null, null, null, jSONArrayArr, jArr, null);
                j(iVar3, true, sQLiteDatabase3, true);
            } else {
                sQLiteDatabase3 = sQLiteDatabase4;
                iVar3 = iVar5;
            }
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase3;
            iVar2 = iVar3;
        }
    }

    public final void n(JSONObject jSONObject, h hVar, i iVar, j jVar, m mVar, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr, HashMap<String, JSONObject> hashMap) {
        SQLiteDatabase sQLiteDatabase2;
        i iVar2;
        boolean z;
        SQLiteDatabase sQLiteDatabase3;
        StringBuilder b2 = e.a.a.a.a_.b("packHistoryData, ");
        b2.append(hVar.f327d);
        r.b(b2.toString());
        JSONArray f2 = f(hVar, true, mVar, jVar, sQLiteDatabase);
        hVar.n = f2.length() == 0;
        int a2 = a(0, sQLiteDatabase, hVar.f327d, true, jSONArrayArr, jArr);
        JSONArray e2 = e(hVar, hashMap);
        if (hVar.n) {
            z = true;
            sQLiteDatabase2 = sQLiteDatabase;
            iVar2 = iVar;
            iVar.p(jSONObject, p(hVar.f327d) ? hVar : null, null, null, jSONArrayArr, jArr, e2);
        } else {
            sQLiteDatabase2 = sQLiteDatabase;
            iVar2 = iVar;
            z = true;
            iVar.p(jSONObject, null, mVar, f2, jSONArrayArr, jArr, e2);
        }
        j(iVar2, z, sQLiteDatabase2, z);
        int i = a2;
        while (i < f331e.length) {
            i iVar3 = iVar2;
            SQLiteDatabase sQLiteDatabase4 = sQLiteDatabase2;
            i = a(i, sQLiteDatabase, hVar.f327d, true, jSONArrayArr, jArr);
            if (q(jArr)) {
                sQLiteDatabase3 = sQLiteDatabase4;
                iVar2 = iVar3;
                iVar.p(jSONObject, null, null, null, jSONArrayArr, jArr, null);
                j(iVar2, true, sQLiteDatabase3, true);
            } else {
                sQLiteDatabase3 = sQLiteDatabase4;
                iVar2 = iVar3;
            }
            sQLiteDatabase2 = sQLiteDatabase3;
        }
    }

    public final void o(JSONObject jSONObject, h hVar, m mVar, j jVar, i iVar, SQLiteDatabase sQLiteDatabase, String str, JSONArray[] jSONArrayArr, long[] jArr) {
        long[] jArr2;
        SQLiteDatabase sQLiteDatabase2;
        i iVar2;
        SQLiteDatabase sQLiteDatabase3;
        i iVar3;
        r.b("packLostData, " + str);
        hVar.f327d = str;
        iVar.f327d = str;
        JSONArray f2 = f(hVar, false, mVar, jVar, sQLiteDatabase);
        int a2 = a(0, sQLiteDatabase, str, false, jSONArrayArr, jArr);
        hVar.n = f2.length() == 0;
        if (q(jArr) || !hVar.n) {
            boolean z = hVar.n;
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            iVar2 = iVar;
            iVar.p(jSONObject, null, !z ? mVar : null, z ? null : f2, jSONArrayArr, jArr, null);
            j(iVar2, false, sQLiteDatabase2, true);
        } else {
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase;
            iVar2 = iVar;
        }
        int i = a2;
        while (i < f331e.length) {
            i iVar4 = iVar2;
            SQLiteDatabase sQLiteDatabase4 = sQLiteDatabase2;
            i = a(i, sQLiteDatabase, str, false, jSONArrayArr, jArr);
            if (q(jArr2)) {
                sQLiteDatabase3 = sQLiteDatabase4;
                iVar3 = iVar4;
                iVar.p(jSONObject, null, null, null, jSONArrayArr, jArr, null);
                j(iVar3, false, sQLiteDatabase3, true);
            } else {
                sQLiteDatabase3 = sQLiteDatabase4;
                iVar3 = iVar4;
            }
            jArr2 = jArr;
            sQLiteDatabase2 = sQLiteDatabase3;
            iVar2 = iVar3;
        }
    }

    public final boolean p(String str) {
        StringBuilder b2 = e.a.a.a.a_.b("needLaunch, ");
        b2.append(this.f333c);
        b2.append(", ");
        b2.append(str);
        r.b(b2.toString());
        if (TextUtils.equals(str, this.f333c)) {
            return false;
        }
        this.f333c = str;
        return true;
    }

    public final boolean q(long[] jArr) {
        return jArr[0] > 0 || jArr[1] > 0 || jArr[2] > 0;
    }
}

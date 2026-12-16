package f.l.b.a.a;

import android.database.Cursor;
import android.database.SQLException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MigrationHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a {
    public static boolean a = false;
    public static String b = "MigrationHelper";

    /* renamed from: c, reason: collision with root package name */
    public static WeakReference<InterfaceC0078a> f1434c;

    /* compiled from: MigrationHelper.java */
    /* renamed from: f.l.b.a.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface InterfaceC0078a {
        void a(q.a.b.g.a aVar, boolean z);

        void b(q.a.b.g.a aVar, boolean z);
    }

    /* compiled from: MigrationHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b {
        public int a;
        public String b;

        /* renamed from: c, reason: collision with root package name */
        public String f1435c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1436d;

        /* renamed from: e, reason: collision with root package name */
        public String f1437e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f1438f;

        public static List<b> b(q.a.b.g.a aVar, String str) {
            String str2 = "PRAGMA table_info(`" + str + "`)";
            a.i(str2);
            Cursor f2 = aVar.f(str2, (String[]) null);
            if (f2 == null) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            while (f2.moveToNext()) {
                b bVar = new b();
                boolean z = false;
                bVar.a = f2.getInt(0);
                bVar.b = f2.getString(1);
                bVar.f1435c = f2.getString(2);
                bVar.f1436d = f2.getInt(3) == 1;
                bVar.f1437e = f2.getString(4);
                if (f2.getInt(5) == 1) {
                    z = true;
                }
                bVar.f1438f = z;
                arrayList.add(bVar);
            }
            f2.close();
            return arrayList;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj != null && b.class == obj.getClass() && this.b.equals(((b) obj).b));
        }

        public String toString() {
            return "TableInfo{cid=" + this.a + ", name='" + this.b + "', type='" + this.f1435c + "', notnull=" + this.f1436d + ", dfltValue='" + this.f1437e + "', pk=" + this.f1438f + '}';
        }
    }

    public static void b(q.a.b.g.a aVar, boolean z, @NonNull Class<? extends q.a.b.a<?, ?>>... clsArr) {
        j(aVar, "createTable", z, clsArr);
        i("【Create all table by reflect】");
    }

    public static void c(q.a.b.g.a aVar, boolean z, @NonNull Class<? extends q.a.b.a<?, ?>>... clsArr) {
        j(aVar, "dropTable", z, clsArr);
        i("【Drop all table by reflect】");
    }

    public static void d(q.a.b.g.a aVar, Class<? extends q.a.b.a<?, ?>>... clsArr) {
        for (Class<? extends q.a.b.a<?, ?>> cls : clsArr) {
            String str = null;
            q.a.b.i.a aVar2 = new q.a.b.i.a(aVar, cls);
            String str2 = aVar2.b;
            if (f(aVar, false, str2)) {
                try {
                    str = aVar2.b.concat("_TEMP");
                    aVar.b("DROP TABLE IF EXISTS " + str + ";");
                    aVar.b("CREATE TEMPORARY TABLE " + str + " AS SELECT * FROM `" + str2 + "`;");
                    StringBuilder sb = new StringBuilder();
                    sb.append("【Table】");
                    sb.append(str2);
                    sb.append("\n ---Columns-->");
                    sb.append(e(aVar2));
                    i(sb.toString());
                    i("【Generate temp table】" + str);
                } catch (SQLException e2) {
                    Log.e(b, "【Failed to generate temp table】" + str, e2);
                }
            } else {
                i("【New Table】" + str2);
            }
        }
    }

    public static String e(q.a.b.i.a aVar) {
        if (aVar == null) {
            return "no columns";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            String[] strArr = aVar.d;
            if (i >= strArr.length) {
                break;
            }
            sb.append(strArr[i]);
            sb.append(",");
            i++;
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean f(q.a.b.g.a r5, boolean r6, java.lang.String r7) {
        /*
            r0 = 0
            if (r5 == 0) goto L65
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 == 0) goto La
            goto L65
        La:
            if (r6 == 0) goto Lf
            java.lang.String r6 = "sqlite_temp_master"
            goto L11
        Lf:
            java.lang.String r6 = "sqlite_master"
        L11:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "SELECT COUNT(*) FROM `"
            r1.append(r2)
            r1.append(r6)
            java.lang.String r6 = "` WHERE type = ? AND name = ?"
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r1 = 0
            r2 = 2
            r3 = 1
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            java.lang.String r4 = "table"
            r2[r0] = r4     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r2[r3] = r7     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            android.database.Cursor r1 = r5.f(r6, r2)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            if (r1 == 0) goto L49
            boolean r5 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            if (r5 != 0) goto L3f
            goto L49
        L3f:
            int r5 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            if (r1 == 0) goto L5b
            r1.close()
            goto L5b
        L49:
            if (r1 == 0) goto L4e
            r1.close()
        L4e:
            return r0
        L4f:
            r5 = move-exception
            goto L5f
        L51:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L5a
            r1.close()
        L5a:
            r5 = 0
        L5b:
            if (r5 <= 0) goto L5e
            r0 = 1
        L5e:
            return r0
        L5f:
            if (r1 == 0) goto L64
            r1.close()
        L64:
            throw r5
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f.l.b.a.a.a.f(q.a.b.g.a, boolean, java.lang.String):boolean");
    }

    public static void g(q.a.b.g.a aVar, InterfaceC0078a interfaceC0078a, Class<? extends q.a.b.a<?, ?>>... clsArr) {
        f1434c = new WeakReference<>(interfaceC0078a);
        h(aVar, clsArr);
    }

    public static void h(q.a.b.g.a aVar, Class<? extends q.a.b.a<?, ?>>... clsArr) {
        i("【Generate temp table】start");
        d(aVar, clsArr);
        i("【Generate temp table】complete");
        WeakReference<InterfaceC0078a> weakReference = f1434c;
        InterfaceC0078a interfaceC0078a = weakReference != null ? weakReference.get() : null;
        if (interfaceC0078a != null) {
            interfaceC0078a.b(aVar, true);
            i("【Drop all table by listener】");
            interfaceC0078a.a(aVar, false);
            i("【Create all table by listener】");
        } else {
            c(aVar, true, clsArr);
            b(aVar, false, clsArr);
        }
        i("【Restore data】start");
        k(aVar, clsArr);
        i("【Restore data】complete");
    }

    public static void i(String str) {
        if (a) {
            Log.d(b, str);
        }
    }

    public static void j(q.a.b.g.a aVar, String str, boolean z, @NonNull Class<? extends q.a.b.a<?, ?>>... clsArr) {
        if (clsArr.length < 1) {
            return;
        }
        try {
            for (Class<? extends q.a.b.a<?, ?>> cls : clsArr) {
                cls.getDeclaredMethod(str, q.a.b.g.a.class, Boolean.TYPE).invoke(null, aVar, Boolean.valueOf(z));
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    public static void k(q.a.b.g.a aVar, Class<? extends q.a.b.a<?, ?>>... clsArr) {
        for (Class<? extends q.a.b.a<?, ?>> cls : clsArr) {
            String str = new q.a.b.i.a(aVar, cls).b;
            String concat = str.concat("_TEMP");
            if (f(aVar, true, concat)) {
                try {
                    List<b> b2 = b.b(aVar, str);
                    List<b> b3 = b.b(aVar, concat);
                    ArrayList arrayList = new ArrayList(b2.size());
                    ArrayList arrayList2 = new ArrayList(b2.size());
                    for (b bVar : b3) {
                        if (b2.contains(bVar)) {
                            String str2 = '`' + bVar.b + '`';
                            arrayList2.add(str2);
                            arrayList.add(str2);
                        }
                    }
                    for (b bVar2 : b2) {
                        if (bVar2.f1436d && !b3.contains(bVar2)) {
                            String str3 = '`' + bVar2.b + '`';
                            arrayList2.add(str3);
                            arrayList.add((bVar2.f1437e != null ? "'" + bVar2.f1437e + "' AS " : "'' AS ") + str3);
                        }
                    }
                    if (arrayList2.size() != 0) {
                        aVar.b("REPLACE INTO `" + str + "` (" + TextUtils.join(",", arrayList2) + ") SELECT " + TextUtils.join(",", arrayList) + " FROM " + concat + ";");
                        StringBuilder sb = new StringBuilder();
                        sb.append("【Restore data】 to ");
                        sb.append(str);
                        i(sb.toString());
                    }
                    aVar.b("DROP TABLE " + concat);
                    i("【Drop temp table】" + concat);
                } catch (SQLException e2) {
                    Log.e(b, "【Failed to restore data from temp table 】" + concat, e2);
                }
            }
        }
    }
}

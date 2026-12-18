package glide.d_.b.i.c;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import glide.d_.b.d;
import glide.d_.b.u.p;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a<T> {
    public final String a;

    public a(String str) {
        this.a = str;
    }

    public abstract ContentValues a(T t);

    public abstract HashMap<String, String> b();

    public void c(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.a);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> b = b();
            if (b != null) {
                for (String str : b.keySet()) {
                    sb.append(str);
                    sb.append(" ");
                    sb.append(b.get(str));
                    sb.append(",");
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Throwable th) {
            d.a().c("NPTH_CATCH", th);
        }
    }

    public void d(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase == null || t == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.a, null, a(t));
        } catch (Throwable th) {
            p.h(th);
        }
    }
}

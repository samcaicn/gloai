package q.a.b;

import android.database.Cursor;
import java.util.List;

/* compiled from: InternalQueryDaoAccess.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e<T> {
    public final a<T, ?> a;

    public e(a<T, ?> aVar) {
        this.a = aVar;
    }

    public List<T> a(Cursor cursor) {
        return this.a.B(cursor);
    }

    public T b(Cursor cursor) {
        return this.a.G(cursor);
    }
}

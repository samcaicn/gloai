package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassifyEntityDao extends a<PendantClassifyEntity, Long> {
    public static final String TABLENAME = "PENDANT_CLASSIFY_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f PendantClassifyName = new f(1, String.class, "pendantClassifyName", false, "pendant_classify_name");
        public static final f PendantClassifyListIdsJson = new f(2, String.class, "pendantClassifyListIdsJson", false, "pendant_classify_list_ids_json");
        public static final f OrderTime = new f(3, Long.TYPE, "orderTime", false, "order_time");
        public static final f Type = new f(4, Integer.TYPE, "type", false, "type");
    }

    public PendantClassifyEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"PENDANT_CLASSIFY_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"pendant_classify_name\" TEXT,\"pendant_classify_list_ids_json\" TEXT,\"order_time\" INTEGER NOT NULL ,\"type\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"PENDANT_CLASSIFY_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, PendantClassifyEntity pendantClassifyEntity) {
        sQLiteStatement.clearBindings();
        Long id = pendantClassifyEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String pendantClassifyName = pendantClassifyEntity.getPendantClassifyName();
        if (pendantClassifyName != null) {
            sQLiteStatement.bindString(2, pendantClassifyName);
        }
        String pendantClassifyListIdsJson = pendantClassifyEntity.getPendantClassifyListIdsJson();
        if (pendantClassifyListIdsJson != null) {
            sQLiteStatement.bindString(3, pendantClassifyListIdsJson);
        }
        sQLiteStatement.bindLong(4, pendantClassifyEntity.getOrderTime());
        sQLiteStatement.bindLong(5, pendantClassifyEntity.getType());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, PendantClassifyEntity pendantClassifyEntity) {
        cVar.e();
        Long id = pendantClassifyEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String pendantClassifyName = pendantClassifyEntity.getPendantClassifyName();
        if (pendantClassifyName != null) {
            cVar.b(2, pendantClassifyName);
        }
        String pendantClassifyListIdsJson = pendantClassifyEntity.getPendantClassifyListIdsJson();
        if (pendantClassifyListIdsJson != null) {
            cVar.b(3, pendantClassifyListIdsJson);
        }
        cVar.d(4, pendantClassifyEntity.getOrderTime());
        cVar.d(5, pendantClassifyEntity.getType());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(PendantClassifyEntity pendantClassifyEntity) {
        if (pendantClassifyEntity != null) {
            return pendantClassifyEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public PendantClassifyEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        return new PendantClassifyEntity(valueOf, string, cursor.isNull(i4) ? null : cursor.getString(i4), cursor.getLong(i + 3), cursor.getInt(i + 4));
    }

    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public Long K(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public final Long O(PendantClassifyEntity pendantClassifyEntity, long j) {
        pendantClassifyEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

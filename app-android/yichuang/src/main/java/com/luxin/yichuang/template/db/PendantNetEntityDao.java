package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.PendantNetEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantNetEntityDao extends a<PendantNetEntity, Long> {
    public static final String TABLENAME = "PENDANT_NET_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f PendantId = new f(1, Integer.TYPE, "pendantId", false, "pendant_id");
        public static final f PendantName = new f(2, String.class, "pendantName", false, "pendant_name");
        public static final f PendantJson = new f(3, String.class, "pendantJson", false, "pendant_bean_json");
    }

    public PendantNetEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"PENDANT_NET_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"pendant_id\" INTEGER NOT NULL ,\"pendant_name\" TEXT,\"pendant_bean_json\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"PENDANT_NET_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, PendantNetEntity pendantNetEntity) {
        sQLiteStatement.clearBindings();
        Long id = pendantNetEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, pendantNetEntity.getPendantId());
        String pendantName = pendantNetEntity.getPendantName();
        if (pendantName != null) {
            sQLiteStatement.bindString(3, pendantName);
        }
        String pendantJson = pendantNetEntity.getPendantJson();
        if (pendantJson != null) {
            sQLiteStatement.bindString(4, pendantJson);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, PendantNetEntity pendantNetEntity) {
        cVar.e();
        Long id = pendantNetEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, pendantNetEntity.getPendantId());
        String pendantName = pendantNetEntity.getPendantName();
        if (pendantName != null) {
            cVar.b(3, pendantName);
        }
        String pendantJson = pendantNetEntity.getPendantJson();
        if (pendantJson != null) {
            cVar.b(4, pendantJson);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(PendantNetEntity pendantNetEntity) {
        if (pendantNetEntity != null) {
            return pendantNetEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public PendantNetEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = cursor.getInt(i + 1);
        int i4 = i + 2;
        int i5 = i + 3;
        return new PendantNetEntity(valueOf, i3, cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5));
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
    public final Long O(PendantNetEntity pendantNetEntity, long j) {
        pendantNetEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.SuoLueTuEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SuoLueTuEntityDao extends a<SuoLueTuEntity, Long> {
    public static final String TABLENAME = "SUO_LUE_TU_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f CreateTime = new f(1, Long.TYPE, "createTime", false, "create_time");
        public static final f SltUrl = new f(2, String.class, "sltUrl", false, "slt_url");
        public static final f SltName = new f(3, String.class, "sltName", false, "slt_name");
        public static final f SltPath = new f(4, String.class, "sltPath", false, "slt_path");
    }

    public SuoLueTuEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"SUO_LUE_TU_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"create_time\" INTEGER NOT NULL ,\"slt_url\" TEXT,\"slt_name\" TEXT,\"slt_path\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"SUO_LUE_TU_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, SuoLueTuEntity suoLueTuEntity) {
        sQLiteStatement.clearBindings();
        Long id = suoLueTuEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, suoLueTuEntity.getCreateTime());
        String sltUrl = suoLueTuEntity.getSltUrl();
        if (sltUrl != null) {
            sQLiteStatement.bindString(3, sltUrl);
        }
        String sltName = suoLueTuEntity.getSltName();
        if (sltName != null) {
            sQLiteStatement.bindString(4, sltName);
        }
        String sltPath = suoLueTuEntity.getSltPath();
        if (sltPath != null) {
            sQLiteStatement.bindString(5, sltPath);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, SuoLueTuEntity suoLueTuEntity) {
        cVar.e();
        Long id = suoLueTuEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, suoLueTuEntity.getCreateTime());
        String sltUrl = suoLueTuEntity.getSltUrl();
        if (sltUrl != null) {
            cVar.b(3, sltUrl);
        }
        String sltName = suoLueTuEntity.getSltName();
        if (sltName != null) {
            cVar.b(4, sltName);
        }
        String sltPath = suoLueTuEntity.getSltPath();
        if (sltPath != null) {
            cVar.b(5, sltPath);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(SuoLueTuEntity suoLueTuEntity) {
        if (suoLueTuEntity != null) {
            return suoLueTuEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public SuoLueTuEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        int i3 = i + 2;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 3;
        int i5 = i + 4;
        return new SuoLueTuEntity(valueOf, j, string, cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5));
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
    public final Long O(SuoLueTuEntity suoLueTuEntity, long j) {
        suoLueTuEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

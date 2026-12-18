package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.ProspectEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ProspectEntityDao extends a<ProspectEntity, Long> {
    public static final String TABLENAME = "PROSPECT_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f ProspectIsDefault;
        public static final f ProspectIsSel;
        public static final f ProspectOrder;
        public static final f ProspectType;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f UserId = new f(1, String.class, "userId", false, "user_id");
        public static final f CreateTime = new f(2, Long.TYPE, "createTime", false, "create_time");
        public static final f ProspectCoverPath = new f(3, String.class, "prospectCoverPath", false, "prospect_cover_path");
        public static final f ProspectName = new f(4, String.class, "prospectName", false, "prospect_name");

        static {
            Class cls = Integer.TYPE;
            ProspectOrder = new f(5, cls, "prospectOrder", false, "prospect_order");
            Class cls2 = Boolean.TYPE;
            ProspectIsSel = new f(6, cls2, "prospectIsSel", false, "is_sel");
            ProspectType = new f(7, cls, "prospectType", false, "prospect_type");
            ProspectIsDefault = new f(8, cls2, "prospectIsDefault", false, "is_default_prospect");
        }
    }

    public ProspectEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"PROSPECT_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"user_id\" TEXT,\"create_time\" INTEGER NOT NULL ,\"prospect_cover_path\" TEXT,\"prospect_name\" TEXT,\"prospect_order\" INTEGER NOT NULL ,\"is_sel\" INTEGER NOT NULL ,\"prospect_type\" INTEGER NOT NULL ,\"is_default_prospect\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"PROSPECT_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, ProspectEntity prospectEntity) {
        sQLiteStatement.clearBindings();
        Long id = prospectEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String userId = prospectEntity.getUserId();
        if (userId != null) {
            sQLiteStatement.bindString(2, userId);
        }
        sQLiteStatement.bindLong(3, prospectEntity.getCreateTime());
        String prospectCoverPath = prospectEntity.getProspectCoverPath();
        if (prospectCoverPath != null) {
            sQLiteStatement.bindString(4, prospectCoverPath);
        }
        String prospectName = prospectEntity.getProspectName();
        if (prospectName != null) {
            sQLiteStatement.bindString(5, prospectName);
        }
        sQLiteStatement.bindLong(6, prospectEntity.getProspectOrder());
        sQLiteStatement.bindLong(7, prospectEntity.getProspectIsSel() ? 1L : 0L);
        sQLiteStatement.bindLong(8, prospectEntity.getProspectType());
        sQLiteStatement.bindLong(9, prospectEntity.getProspectIsDefault() ? 1L : 0L);
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, ProspectEntity prospectEntity) {
        cVar.e();
        Long id = prospectEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String userId = prospectEntity.getUserId();
        if (userId != null) {
            cVar.b(2, userId);
        }
        cVar.d(3, prospectEntity.getCreateTime());
        String prospectCoverPath = prospectEntity.getProspectCoverPath();
        if (prospectCoverPath != null) {
            cVar.b(4, prospectCoverPath);
        }
        String prospectName = prospectEntity.getProspectName();
        if (prospectName != null) {
            cVar.b(5, prospectName);
        }
        cVar.d(6, prospectEntity.getProspectOrder());
        cVar.d(7, prospectEntity.getProspectIsSel() ? 1L : 0L);
        cVar.d(8, prospectEntity.getProspectType());
        cVar.d(9, prospectEntity.getProspectIsDefault() ? 1L : 0L);
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(ProspectEntity prospectEntity) {
        if (prospectEntity != null) {
            return prospectEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public ProspectEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        long j = cursor.getLong(i + 2);
        int i4 = i + 3;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 4;
        return new ProspectEntity(valueOf, string, j, string2, cursor.isNull(i5) ? null : cursor.getString(i5), cursor.getInt(i + 5), cursor.getShort(i + 6) != 0, cursor.getInt(i + 7), cursor.getShort(i + 8) != 0);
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
    public final Long O(ProspectEntity prospectEntity, long j) {
        prospectEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

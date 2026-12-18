package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusEntityDao extends a<LocusEntity, Long> {
    public static final String TABLENAME = "LOCUS_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f IsCustom;
        public static final f IsLoop;
        public static final f LocusBeanListJson;
        public static final f Px;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f LocusAnimCreateTime = new f(1, Long.TYPE, "locusAnimCreateTime", false, "locus_anim_create_time");
        public static final f LocusAnimName = new f(2, String.class, "locusAnimName", false, "locus_anim_name");

        static {
            Class cls = Boolean.TYPE;
            IsCustom = new f(3, cls, "isCustom", false, "is_custom");
            LocusBeanListJson = new f(4, String.class, "locusBeanListJson", false, "locus_bean_list_json");
            IsLoop = new f(5, cls, "isLoop", false, "is_loop");
            Px = new f(6, Integer.TYPE, "px", false, "px");
        }
    }

    public LocusEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"LOCUS_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"locus_anim_create_time\" INTEGER NOT NULL ,\"locus_anim_name\" TEXT,\"is_custom\" INTEGER NOT NULL ,\"locus_bean_list_json\" TEXT,\"is_loop\" INTEGER NOT NULL ,\"px\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"LOCUS_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, LocusEntity locusEntity) {
        sQLiteStatement.clearBindings();
        Long id = locusEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, locusEntity.getLocusAnimCreateTime());
        String locusAnimName = locusEntity.getLocusAnimName();
        if (locusAnimName != null) {
            sQLiteStatement.bindString(3, locusAnimName);
        }
        sQLiteStatement.bindLong(4, locusEntity.getIsCustom() ? 1L : 0L);
        String locusBeanListJson = locusEntity.getLocusBeanListJson();
        if (locusBeanListJson != null) {
            sQLiteStatement.bindString(5, locusBeanListJson);
        }
        sQLiteStatement.bindLong(6, locusEntity.getIsLoop() ? 1L : 0L);
        sQLiteStatement.bindLong(7, locusEntity.getPx());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, LocusEntity locusEntity) {
        cVar.e();
        Long id = locusEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, locusEntity.getLocusAnimCreateTime());
        String locusAnimName = locusEntity.getLocusAnimName();
        if (locusAnimName != null) {
            cVar.b(3, locusAnimName);
        }
        cVar.d(4, locusEntity.getIsCustom() ? 1L : 0L);
        String locusBeanListJson = locusEntity.getLocusBeanListJson();
        if (locusBeanListJson != null) {
            cVar.b(5, locusBeanListJson);
        }
        cVar.d(6, locusEntity.getIsLoop() ? 1L : 0L);
        cVar.d(7, locusEntity.getPx());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(LocusEntity locusEntity) {
        if (locusEntity != null) {
            return locusEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public LocusEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        int i3 = i + 2;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 4;
        return new LocusEntity(valueOf, j, string, cursor.getShort(i + 3) != 0, cursor.isNull(i4) ? null : cursor.getString(i4), cursor.getShort(i + 5) != 0, cursor.getInt(i + 6));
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
    public final Long O(LocusEntity locusEntity, long j) {
        locusEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

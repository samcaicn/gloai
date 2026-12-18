package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.GameAncientEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameAncientEntityDao extends a<GameAncientEntity, Long> {
    public static final String TABLENAME = "GAME_ANCIENT_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f AncientType = new f(1, Integer.TYPE, "ancientType", false, "ancient_type");
        public static final f AncientMethod = new f(2, String.class, "ancientMethod", false, "ancient_method");
        public static final f AncientYears = new f(3, String.class, "ancientYears", false, "ancient_years");
        public static final f AncientName = new f(4, String.class, "ancientName", false, "ancient_name");
        public static final f AncientSex = new f(5, String.class, "ancientSex", false, "ancient_sex");
        public static final f AncientId = new f(6, String.class, "ancientId", false, "ancient_id");
        public static final f AncientOrigin = new f(7, String.class, "ancientOrigin", false, "ancient_origin");
        public static final f AncientProperty = new f(8, String.class, "ancientProperty", false, "ancient_property");
        public static final f AncientFamilyHeirloom = new f(9, String.class, "ancientFamilyHeirloom", false, "ancient_family_heirloom");
        public static final f AncientWorkIng = new f(10, String.class, "ancientWorkIng", false, "ancient_work_ing");
    }

    public GameAncientEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"GAME_ANCIENT_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"ancient_type\" INTEGER NOT NULL ,\"ancient_method\" TEXT,\"ancient_years\" TEXT,\"ancient_name\" TEXT,\"ancient_sex\" TEXT,\"ancient_id\" TEXT,\"ancient_origin\" TEXT,\"ancient_property\" TEXT,\"ancient_family_heirloom\" TEXT,\"ancient_work_ing\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"GAME_ANCIENT_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, GameAncientEntity gameAncientEntity) {
        sQLiteStatement.clearBindings();
        Long id = gameAncientEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, gameAncientEntity.getAncientType());
        String ancientMethod = gameAncientEntity.getAncientMethod();
        if (ancientMethod != null) {
            sQLiteStatement.bindString(3, ancientMethod);
        }
        String ancientYears = gameAncientEntity.getAncientYears();
        if (ancientYears != null) {
            sQLiteStatement.bindString(4, ancientYears);
        }
        String ancientName = gameAncientEntity.getAncientName();
        if (ancientName != null) {
            sQLiteStatement.bindString(5, ancientName);
        }
        String ancientSex = gameAncientEntity.getAncientSex();
        if (ancientSex != null) {
            sQLiteStatement.bindString(6, ancientSex);
        }
        String ancientId = gameAncientEntity.getAncientId();
        if (ancientId != null) {
            sQLiteStatement.bindString(7, ancientId);
        }
        String ancientOrigin = gameAncientEntity.getAncientOrigin();
        if (ancientOrigin != null) {
            sQLiteStatement.bindString(8, ancientOrigin);
        }
        String ancientProperty = gameAncientEntity.getAncientProperty();
        if (ancientProperty != null) {
            sQLiteStatement.bindString(9, ancientProperty);
        }
        String ancientFamilyHeirloom = gameAncientEntity.getAncientFamilyHeirloom();
        if (ancientFamilyHeirloom != null) {
            sQLiteStatement.bindString(10, ancientFamilyHeirloom);
        }
        String ancientWorkIng = gameAncientEntity.getAncientWorkIng();
        if (ancientWorkIng != null) {
            sQLiteStatement.bindString(11, ancientWorkIng);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, GameAncientEntity gameAncientEntity) {
        cVar.e();
        Long id = gameAncientEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, gameAncientEntity.getAncientType());
        String ancientMethod = gameAncientEntity.getAncientMethod();
        if (ancientMethod != null) {
            cVar.b(3, ancientMethod);
        }
        String ancientYears = gameAncientEntity.getAncientYears();
        if (ancientYears != null) {
            cVar.b(4, ancientYears);
        }
        String ancientName = gameAncientEntity.getAncientName();
        if (ancientName != null) {
            cVar.b(5, ancientName);
        }
        String ancientSex = gameAncientEntity.getAncientSex();
        if (ancientSex != null) {
            cVar.b(6, ancientSex);
        }
        String ancientId = gameAncientEntity.getAncientId();
        if (ancientId != null) {
            cVar.b(7, ancientId);
        }
        String ancientOrigin = gameAncientEntity.getAncientOrigin();
        if (ancientOrigin != null) {
            cVar.b(8, ancientOrigin);
        }
        String ancientProperty = gameAncientEntity.getAncientProperty();
        if (ancientProperty != null) {
            cVar.b(9, ancientProperty);
        }
        String ancientFamilyHeirloom = gameAncientEntity.getAncientFamilyHeirloom();
        if (ancientFamilyHeirloom != null) {
            cVar.b(10, ancientFamilyHeirloom);
        }
        String ancientWorkIng = gameAncientEntity.getAncientWorkIng();
        if (ancientWorkIng != null) {
            cVar.b(11, ancientWorkIng);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(GameAncientEntity gameAncientEntity) {
        if (gameAncientEntity != null) {
            return gameAncientEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public GameAncientEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = cursor.getInt(i + 1);
        int i4 = i + 2;
        String string = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string2 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 4;
        String string3 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 5;
        String string4 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 6;
        String string5 = cursor.isNull(i8) ? null : cursor.getString(i8);
        int i9 = i + 7;
        String string6 = cursor.isNull(i9) ? null : cursor.getString(i9);
        int i10 = i + 8;
        String string7 = cursor.isNull(i10) ? null : cursor.getString(i10);
        int i11 = i + 9;
        int i12 = i + 10;
        return new GameAncientEntity(valueOf, i3, string, string2, string3, string4, string5, string6, string7, cursor.isNull(i11) ? null : cursor.getString(i11), cursor.isNull(i12) ? null : cursor.getString(i12));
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
    public final Long O(GameAncientEntity gameAncientEntity, long j) {
        gameAncientEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

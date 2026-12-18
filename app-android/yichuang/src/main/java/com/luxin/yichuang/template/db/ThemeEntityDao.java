package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeEntityDao extends a<ThemeEntity, Long> {
    public static final String TABLENAME = "THEME_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f ThemeId = new f(1, Integer.TYPE, "themeId", false, "theme_id");
        public static final f ThemeName = new f(2, String.class, "themeName", false, "theme_name");
        public static final f ThemeBeanJson = new f(3, String.class, "themeBeanJson", false, "theme_bean_json");
    }

    public ThemeEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"THEME_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"theme_id\" INTEGER NOT NULL ,\"theme_name\" TEXT,\"theme_bean_json\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"THEME_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, ThemeEntity themeEntity) {
        sQLiteStatement.clearBindings();
        Long id = themeEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, themeEntity.getThemeId());
        String themeName = themeEntity.getThemeName();
        if (themeName != null) {
            sQLiteStatement.bindString(3, themeName);
        }
        String themeBeanJson = themeEntity.getThemeBeanJson();
        if (themeBeanJson != null) {
            sQLiteStatement.bindString(4, themeBeanJson);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, ThemeEntity themeEntity) {
        cVar.e();
        Long id = themeEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, themeEntity.getThemeId());
        String themeName = themeEntity.getThemeName();
        if (themeName != null) {
            cVar.b(3, themeName);
        }
        String themeBeanJson = themeEntity.getThemeBeanJson();
        if (themeBeanJson != null) {
            cVar.b(4, themeBeanJson);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(ThemeEntity themeEntity) {
        if (themeEntity != null) {
            return themeEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public ThemeEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = cursor.getInt(i + 1);
        int i4 = i + 2;
        int i5 = i + 3;
        return new ThemeEntity(valueOf, i3, cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5));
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
    public final Long O(ThemeEntity themeEntity, long j) {
        themeEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

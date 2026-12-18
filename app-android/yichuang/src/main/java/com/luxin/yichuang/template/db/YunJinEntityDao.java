package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinEntityDao extends a<YunJinEntity, Long> {
    public static final String TABLENAME = "YUN_JIN_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f CreateTime = new f(1, Long.TYPE, "createTime", false, "create_time");
        public static final f YunJinName = new f(2, String.class, "yunJinName", false, "yun_jin_name");
        public static final f YunJinListJson = new f(3, String.class, "yunJinListJson", false, "yun_jin_list_json");
        public static final f IsOpenLoop = new f(4, Boolean.TYPE, "isOpenLoop", false, "is_open_loop");
        public static final f YunJinSelListJson = new f(5, String.class, "yunJinSelListJson", false, "yun_jin_sel_list_json");
        public static final f Px = new f(6, Integer.TYPE, "px", false, "px");
    }

    public YunJinEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"YUN_JIN_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"create_time\" INTEGER NOT NULL ,\"yun_jin_name\" TEXT,\"yun_jin_list_json\" TEXT,\"is_open_loop\" INTEGER NOT NULL ,\"yun_jin_sel_list_json\" TEXT,\"px\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"YUN_JIN_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, YunJinEntity yunJinEntity) {
        sQLiteStatement.clearBindings();
        Long id = yunJinEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, yunJinEntity.getCreateTime());
        String yunJinName = yunJinEntity.getYunJinName();
        if (yunJinName != null) {
            sQLiteStatement.bindString(3, yunJinName);
        }
        String yunJinListJson = yunJinEntity.getYunJinListJson();
        if (yunJinListJson != null) {
            sQLiteStatement.bindString(4, yunJinListJson);
        }
        sQLiteStatement.bindLong(5, yunJinEntity.getIsOpenLoop() ? 1L : 0L);
        String yunJinSelListJson = yunJinEntity.getYunJinSelListJson();
        if (yunJinSelListJson != null) {
            sQLiteStatement.bindString(6, yunJinSelListJson);
        }
        sQLiteStatement.bindLong(7, yunJinEntity.getPx());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, YunJinEntity yunJinEntity) {
        cVar.e();
        Long id = yunJinEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, yunJinEntity.getCreateTime());
        String yunJinName = yunJinEntity.getYunJinName();
        if (yunJinName != null) {
            cVar.b(3, yunJinName);
        }
        String yunJinListJson = yunJinEntity.getYunJinListJson();
        if (yunJinListJson != null) {
            cVar.b(4, yunJinListJson);
        }
        cVar.d(5, yunJinEntity.getIsOpenLoop() ? 1L : 0L);
        String yunJinSelListJson = yunJinEntity.getYunJinSelListJson();
        if (yunJinSelListJson != null) {
            cVar.b(6, yunJinSelListJson);
        }
        cVar.d(7, yunJinEntity.getPx());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(YunJinEntity yunJinEntity) {
        if (yunJinEntity != null) {
            return yunJinEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public YunJinEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        int i3 = i + 2;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 3;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 5;
        return new YunJinEntity(valueOf, j, string, string2, cursor.getShort(i + 4) != 0, cursor.isNull(i5) ? null : cursor.getString(i5), cursor.getInt(i + 6));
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
    public final Long O(YunJinEntity yunJinEntity, long j) {
        yunJinEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

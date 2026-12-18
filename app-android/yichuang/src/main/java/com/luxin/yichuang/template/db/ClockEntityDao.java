package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ClockEntityDao extends a<ClockEntity, Long> {
    public static final String TABLENAME = "CLOCK_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f ProtoHeight;
        public static final f ProtoTextMarginLeft;
        public static final f ProtoTextMarginTop;
        public static final f ProtoWidth;
        public static final f Px;
        public static final f ScaleRet;
        public static final f TranslationX;
        public static final f TranslationY;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f CreateTime = new f(1, Long.TYPE, "createTime", false, "create_time");
        public static final f ClockName = new f(2, String.class, "clockName", false, "clock_name");

        static {
            Class cls = Float.TYPE;
            TranslationX = new f(3, cls, "translationX", false, "translation_x");
            TranslationY = new f(4, cls, "translationY", false, "translation_y");
            ScaleRet = new f(5, cls, "scaleRet", false, "scaleRet");
            Class cls2 = Integer.TYPE;
            ProtoWidth = new f(6, cls2, "protoWidth", false, "proto_width");
            ProtoHeight = new f(7, cls2, "protoHeight", false, "proto_height");
            ProtoTextMarginTop = new f(8, cls2, "protoTextMarginTop", false, "proto_text_margin_top");
            ProtoTextMarginLeft = new f(9, cls2, "protoTextMarginLeft", false, "proto_text_margin_left");
            Px = new f(10, cls2, "px", false, "px");
        }
    }

    public ClockEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"CLOCK_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"create_time\" INTEGER NOT NULL ,\"clock_name\" TEXT,\"translation_x\" REAL NOT NULL ,\"translation_y\" REAL NOT NULL ,\"scaleRet\" REAL NOT NULL ,\"proto_width\" INTEGER NOT NULL ,\"proto_height\" INTEGER NOT NULL ,\"proto_text_margin_top\" INTEGER NOT NULL ,\"proto_text_margin_left\" INTEGER NOT NULL ,\"px\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"CLOCK_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, ClockEntity clockEntity) {
        sQLiteStatement.clearBindings();
        Long id = clockEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, clockEntity.getCreateTime());
        String clockName = clockEntity.getClockName();
        if (clockName != null) {
            sQLiteStatement.bindString(3, clockName);
        }
        sQLiteStatement.bindDouble(4, clockEntity.getTranslationX());
        sQLiteStatement.bindDouble(5, clockEntity.getTranslationY());
        sQLiteStatement.bindDouble(6, clockEntity.getScaleRet());
        sQLiteStatement.bindLong(7, clockEntity.getProtoWidth());
        sQLiteStatement.bindLong(8, clockEntity.getProtoHeight());
        sQLiteStatement.bindLong(9, clockEntity.getProtoTextMarginTop());
        sQLiteStatement.bindLong(10, clockEntity.getProtoTextMarginLeft());
        sQLiteStatement.bindLong(11, clockEntity.getPx());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, ClockEntity clockEntity) {
        cVar.e();
        Long id = clockEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, clockEntity.getCreateTime());
        String clockName = clockEntity.getClockName();
        if (clockName != null) {
            cVar.b(3, clockName);
        }
        cVar.c(4, clockEntity.getTranslationX());
        cVar.c(5, clockEntity.getTranslationY());
        cVar.c(6, clockEntity.getScaleRet());
        cVar.d(7, clockEntity.getProtoWidth());
        cVar.d(8, clockEntity.getProtoHeight());
        cVar.d(9, clockEntity.getProtoTextMarginTop());
        cVar.d(10, clockEntity.getProtoTextMarginLeft());
        cVar.d(11, clockEntity.getPx());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(ClockEntity clockEntity) {
        if (clockEntity != null) {
            return clockEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public ClockEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 2;
        return new ClockEntity(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.getLong(i + 1), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.getFloat(i + 3), cursor.getFloat(i + 4), cursor.getFloat(i + 5), cursor.getInt(i + 6), cursor.getInt(i + 7), cursor.getInt(i + 8), cursor.getInt(i + 9), cursor.getInt(i + 10));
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
    public final Long O(ClockEntity clockEntity, long j) {
        clockEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

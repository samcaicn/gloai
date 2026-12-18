package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FenShenEntityDao extends a<FenShenEntity, Long> {
    public static final String TABLENAME = "FEN_SHEN_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f AddFenShenType;
        public static final f CopyRxAlpha;
        public static final f CopyRxHeight;
        public static final f CopyRxWidth;
        public static final f CopyRxX;
        public static final f CopyRxY;
        public static final f FenShenType;
        public static final f FollowRxType;
        public static final f Px;
        public static final f RxAlpha;
        public static final f RxHeight;
        public static final f RxWidth;
        public static final f RxX;
        public static final f RxY;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f CreateTime = new f(1, Long.TYPE, "createTime", false, "create_time");
        public static final f FenShenName = new f(2, String.class, "fenShenName", false, "fen_shen_name");

        static {
            Class cls = Float.TYPE;
            RxX = new f(3, cls, "rxX", false, "rx_x");
            RxY = new f(4, cls, "rxY", false, "rx_y");
            RxWidth = new f(5, cls, "rxWidth", false, "rx_width");
            RxHeight = new f(6, cls, "rxHeight", false, "rx_height");
            Class cls2 = Integer.TYPE;
            RxAlpha = new f(7, cls2, "rxAlpha", false, "rx_alpha");
            CopyRxX = new f(8, cls, "copyRxX", false, "copy_rx_x");
            CopyRxY = new f(9, cls, "copyRxY", false, "copy_rx_y");
            CopyRxWidth = new f(10, cls, "copyRxWidth", false, "copy_rx_width");
            CopyRxHeight = new f(11, cls, "copyRxHeight", false, "copy_rx_height");
            CopyRxAlpha = new f(12, cls2, "copyRxAlpha", false, "copy_rx_alpha");
            FollowRxType = new f(13, cls2, "followRxType", false, "follow_rx_type");
            FenShenType = new f(14, cls2, "fenShenType", false, "fen_shen_type");
            Px = new f(15, cls2, "px", false, "px");
            AddFenShenType = new f(16, cls2, "addFenShenType", false, "add_fenShen_type");
        }
    }

    public FenShenEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"FEN_SHEN_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"create_time\" INTEGER NOT NULL ,\"fen_shen_name\" TEXT,\"rx_x\" REAL NOT NULL ,\"rx_y\" REAL NOT NULL ,\"rx_width\" REAL NOT NULL ,\"rx_height\" REAL NOT NULL ,\"rx_alpha\" INTEGER NOT NULL ,\"copy_rx_x\" REAL NOT NULL ,\"copy_rx_y\" REAL NOT NULL ,\"copy_rx_width\" REAL NOT NULL ,\"copy_rx_height\" REAL NOT NULL ,\"copy_rx_alpha\" INTEGER NOT NULL ,\"follow_rx_type\" INTEGER NOT NULL ,\"fen_shen_type\" INTEGER NOT NULL ,\"px\" INTEGER NOT NULL ,\"add_fenShen_type\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"FEN_SHEN_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, FenShenEntity fenShenEntity) {
        sQLiteStatement.clearBindings();
        Long id = fenShenEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, fenShenEntity.getCreateTime());
        String fenShenName = fenShenEntity.getFenShenName();
        if (fenShenName != null) {
            sQLiteStatement.bindString(3, fenShenName);
        }
        sQLiteStatement.bindDouble(4, fenShenEntity.getRxX());
        sQLiteStatement.bindDouble(5, fenShenEntity.getRxY());
        sQLiteStatement.bindDouble(6, fenShenEntity.getRxWidth());
        sQLiteStatement.bindDouble(7, fenShenEntity.getRxHeight());
        sQLiteStatement.bindLong(8, fenShenEntity.getRxAlpha());
        sQLiteStatement.bindDouble(9, fenShenEntity.getCopyRxX());
        sQLiteStatement.bindDouble(10, fenShenEntity.getCopyRxY());
        sQLiteStatement.bindDouble(11, fenShenEntity.getCopyRxWidth());
        sQLiteStatement.bindDouble(12, fenShenEntity.getCopyRxHeight());
        sQLiteStatement.bindLong(13, fenShenEntity.getCopyRxAlpha());
        sQLiteStatement.bindLong(14, fenShenEntity.getFollowRxType());
        sQLiteStatement.bindLong(15, fenShenEntity.getFenShenType());
        sQLiteStatement.bindLong(16, fenShenEntity.getPx());
        sQLiteStatement.bindLong(17, fenShenEntity.getAddFenShenType());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, FenShenEntity fenShenEntity) {
        cVar.e();
        Long id = fenShenEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, fenShenEntity.getCreateTime());
        String fenShenName = fenShenEntity.getFenShenName();
        if (fenShenName != null) {
            cVar.b(3, fenShenName);
        }
        cVar.c(4, fenShenEntity.getRxX());
        cVar.c(5, fenShenEntity.getRxY());
        cVar.c(6, fenShenEntity.getRxWidth());
        cVar.c(7, fenShenEntity.getRxHeight());
        cVar.d(8, fenShenEntity.getRxAlpha());
        cVar.c(9, fenShenEntity.getCopyRxX());
        cVar.c(10, fenShenEntity.getCopyRxY());
        cVar.c(11, fenShenEntity.getCopyRxWidth());
        cVar.c(12, fenShenEntity.getCopyRxHeight());
        cVar.d(13, fenShenEntity.getCopyRxAlpha());
        cVar.d(14, fenShenEntity.getFollowRxType());
        cVar.d(15, fenShenEntity.getFenShenType());
        cVar.d(16, fenShenEntity.getPx());
        cVar.d(17, fenShenEntity.getAddFenShenType());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(FenShenEntity fenShenEntity) {
        if (fenShenEntity != null) {
            return fenShenEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public FenShenEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 2;
        return new FenShenEntity(valueOf, cursor.getLong(i + 1), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.getFloat(i + 3), cursor.getFloat(i + 4), cursor.getFloat(i + 5), cursor.getFloat(i + 6), cursor.getInt(i + 7), cursor.getFloat(i + 8), cursor.getFloat(i + 9), cursor.getFloat(i + 10), cursor.getFloat(i + 11), cursor.getInt(i + 12), cursor.getInt(i + 13), cursor.getInt(i + 14), cursor.getInt(i + 15), cursor.getInt(i + 16));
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
    public final Long O(FenShenEntity fenShenEntity, long j) {
        fenShenEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

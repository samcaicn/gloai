package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.RxTsEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RxTsEntityDao extends a<RxTsEntity, Long> {
    public static final String TABLENAME = "RX_TS_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f CreateTime = new f(1, Long.TYPE, "createTime", false, "create_time");
        public static final f RxTsName = new f(2, String.class, "rxTsName", false, "rx_ts_name");
        public static final f RxTsPath = new f(3, String.class, "rxTsPath", false, "rx_ts_path");
        public static final f RxTsUrl = new f(4, String.class, "rxTsUrl", false, "rx_ts_url");
        public static final f IsUserAdd = new f(5, Boolean.TYPE, "isUserAdd", false, "is_user_add");
        public static final f Px = new f(6, Integer.TYPE, "px", false, "px");
    }

    public RxTsEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"RX_TS_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"create_time\" INTEGER NOT NULL ,\"rx_ts_name\" TEXT,\"rx_ts_path\" TEXT,\"rx_ts_url\" TEXT,\"is_user_add\" INTEGER NOT NULL ,\"px\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"RX_TS_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, RxTsEntity rxTsEntity) {
        sQLiteStatement.clearBindings();
        Long id = rxTsEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, rxTsEntity.getCreateTime());
        String rxTsName = rxTsEntity.getRxTsName();
        if (rxTsName != null) {
            sQLiteStatement.bindString(3, rxTsName);
        }
        String rxTsPath = rxTsEntity.getRxTsPath();
        if (rxTsPath != null) {
            sQLiteStatement.bindString(4, rxTsPath);
        }
        String rxTsUrl = rxTsEntity.getRxTsUrl();
        if (rxTsUrl != null) {
            sQLiteStatement.bindString(5, rxTsUrl);
        }
        sQLiteStatement.bindLong(6, rxTsEntity.getIsUserAdd() ? 1L : 0L);
        sQLiteStatement.bindLong(7, rxTsEntity.getPx());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, RxTsEntity rxTsEntity) {
        cVar.e();
        Long id = rxTsEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, rxTsEntity.getCreateTime());
        String rxTsName = rxTsEntity.getRxTsName();
        if (rxTsName != null) {
            cVar.b(3, rxTsName);
        }
        String rxTsPath = rxTsEntity.getRxTsPath();
        if (rxTsPath != null) {
            cVar.b(4, rxTsPath);
        }
        String rxTsUrl = rxTsEntity.getRxTsUrl();
        if (rxTsUrl != null) {
            cVar.b(5, rxTsUrl);
        }
        cVar.d(6, rxTsEntity.getIsUserAdd() ? 1L : 0L);
        cVar.d(7, rxTsEntity.getPx());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(RxTsEntity rxTsEntity) {
        if (rxTsEntity != null) {
            return rxTsEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public RxTsEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        int i3 = i + 2;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 3;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 4;
        return new RxTsEntity(valueOf, j, string, string2, cursor.isNull(i5) ? null : cursor.getString(i5), cursor.getShort(i + 5) != 0, cursor.getInt(i + 6));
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
    public final Long O(RxTsEntity rxTsEntity, long j) {
        rxTsEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

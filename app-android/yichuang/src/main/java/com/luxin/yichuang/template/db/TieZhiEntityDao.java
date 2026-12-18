package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.TieZhiEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiEntityDao extends a<TieZhiEntity, Long> {
    public static final String TABLENAME = "TIE_ZHI_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f LoopMode;
        public static final f RxUpDown;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f PendantListJson = new f(1, String.class, "pendantListJson", false, "pendant_list_json");
        public static final f IsOpenLoop = new f(2, Boolean.TYPE, "isOpenLoop", false, "is_open_loop");

        static {
            Class cls = Integer.TYPE;
            LoopMode = new f(3, cls, "loopMode", false, "loop_mode");
            RxUpDown = new f(4, cls, "rxUpDown", false, "rx_up_down");
        }
    }

    public TieZhiEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"TIE_ZHI_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"pendant_list_json\" TEXT,\"is_open_loop\" INTEGER NOT NULL ,\"loop_mode\" INTEGER NOT NULL ,\"rx_up_down\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"TIE_ZHI_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, TieZhiEntity tieZhiEntity) {
        sQLiteStatement.clearBindings();
        Long id = tieZhiEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String pendantListJson = tieZhiEntity.getPendantListJson();
        if (pendantListJson != null) {
            sQLiteStatement.bindString(2, pendantListJson);
        }
        sQLiteStatement.bindLong(3, tieZhiEntity.getIsOpenLoop() ? 1L : 0L);
        sQLiteStatement.bindLong(4, tieZhiEntity.getLoopMode());
        sQLiteStatement.bindLong(5, tieZhiEntity.getRxUpDown());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, TieZhiEntity tieZhiEntity) {
        cVar.e();
        Long id = tieZhiEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String pendantListJson = tieZhiEntity.getPendantListJson();
        if (pendantListJson != null) {
            cVar.b(2, pendantListJson);
        }
        cVar.d(3, tieZhiEntity.getIsOpenLoop() ? 1L : 0L);
        cVar.d(4, tieZhiEntity.getLoopMode());
        cVar.d(5, tieZhiEntity.getRxUpDown());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(TieZhiEntity tieZhiEntity) {
        if (tieZhiEntity != null) {
            return tieZhiEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public TieZhiEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        return new TieZhiEntity(valueOf, cursor.isNull(i3) ? null : cursor.getString(i3), cursor.getShort(i + 2) != 0, cursor.getInt(i + 3), cursor.getInt(i + 4));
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
    public final Long O(TieZhiEntity tieZhiEntity, long j) {
        tieZhiEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

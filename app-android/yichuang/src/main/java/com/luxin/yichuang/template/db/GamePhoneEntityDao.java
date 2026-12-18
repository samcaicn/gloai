package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.GamePhoneEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GamePhoneEntityDao extends a<GamePhoneEntity, Long> {
    public static final String TABLENAME = "GAME_PHONE_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f PhoneNum = new f(1, String.class, "phoneNum", false, "phone_num");
        public static final f PhonePrice = new f(2, String.class, "phonePrice", false, "phone_price");
        public static final f PhoneLevel = new f(3, String.class, "phoneLevel", false, "phone_level");
        public static final f PhoneProposal = new f(4, String.class, "phoneProposal", false, "phone_proposal");
    }

    public GamePhoneEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"GAME_PHONE_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"phone_num\" TEXT,\"phone_price\" TEXT,\"phone_level\" TEXT,\"phone_proposal\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"GAME_PHONE_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, GamePhoneEntity gamePhoneEntity) {
        sQLiteStatement.clearBindings();
        Long id = gamePhoneEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String phoneNum = gamePhoneEntity.getPhoneNum();
        if (phoneNum != null) {
            sQLiteStatement.bindString(2, phoneNum);
        }
        String phonePrice = gamePhoneEntity.getPhonePrice();
        if (phonePrice != null) {
            sQLiteStatement.bindString(3, phonePrice);
        }
        String phoneLevel = gamePhoneEntity.getPhoneLevel();
        if (phoneLevel != null) {
            sQLiteStatement.bindString(4, phoneLevel);
        }
        String phoneProposal = gamePhoneEntity.getPhoneProposal();
        if (phoneProposal != null) {
            sQLiteStatement.bindString(5, phoneProposal);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, GamePhoneEntity gamePhoneEntity) {
        cVar.e();
        Long id = gamePhoneEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String phoneNum = gamePhoneEntity.getPhoneNum();
        if (phoneNum != null) {
            cVar.b(2, phoneNum);
        }
        String phonePrice = gamePhoneEntity.getPhonePrice();
        if (phonePrice != null) {
            cVar.b(3, phonePrice);
        }
        String phoneLevel = gamePhoneEntity.getPhoneLevel();
        if (phoneLevel != null) {
            cVar.b(4, phoneLevel);
        }
        String phoneProposal = gamePhoneEntity.getPhoneProposal();
        if (phoneProposal != null) {
            cVar.b(5, phoneProposal);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(GamePhoneEntity gamePhoneEntity) {
        if (gamePhoneEntity != null) {
            return gamePhoneEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public GamePhoneEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        int i6 = i + 4;
        return new GamePhoneEntity(valueOf, string, string2, cursor.isNull(i5) ? null : cursor.getString(i5), cursor.isNull(i6) ? null : cursor.getString(i6));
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
    public final Long O(GamePhoneEntity gamePhoneEntity, long j) {
        gamePhoneEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

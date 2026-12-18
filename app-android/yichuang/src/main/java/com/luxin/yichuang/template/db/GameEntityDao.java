package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.GameEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameEntityDao extends a<GameEntity, Long> {
    public static final String TABLENAME = "GAME_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f CreateTime = new f(1, Long.TYPE, "createTime", false, "create_time");
        public static final f GameType = new f(2, Integer.TYPE, "gameType", false, "game_type");
        public static final f Name = new f(3, String.class, "name", false, "name");
        public static final f Sex = new f(4, String.class, "sex", false, "sex");
        public static final f BbHeight = new f(5, String.class, "bbHeight", false, "bb_height");
        public static final f MmHeight = new f(6, String.class, "mmHeight", false, "mm_height");
        public static final f TestHeight = new f(7, String.class, "testHeight", false, "test_height");
        public static final f PhoneNum = new f(8, String.class, "phoneNum", false, "phone_num");
        public static final f PhonePrice = new f(9, String.class, "phonePrice", false, "phone_price");
        public static final f PhoneLevel = new f(10, String.class, "phoneLevel", false, "phone_level");
        public static final f PhoneProposal = new f(11, String.class, "phoneProposal", false, "phone_proposal");
        public static final f IdCard = new f(12, String.class, "idCard", false, "id_card");
        public static final f BankCardBalance = new f(13, String.class, "bankCardBalance", false, "bank_card_balance");
    }

    public GameEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"GAME_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"create_time\" INTEGER NOT NULL ,\"game_type\" INTEGER NOT NULL ,\"name\" TEXT,\"sex\" TEXT,\"bb_height\" TEXT,\"mm_height\" TEXT,\"test_height\" TEXT,\"phone_num\" TEXT,\"phone_price\" TEXT,\"phone_level\" TEXT,\"phone_proposal\" TEXT,\"id_card\" TEXT,\"bank_card_balance\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"GAME_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, GameEntity gameEntity) {
        sQLiteStatement.clearBindings();
        Long id = gameEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, gameEntity.getCreateTime());
        sQLiteStatement.bindLong(3, gameEntity.getGameType());
        String name = gameEntity.getName();
        if (name != null) {
            sQLiteStatement.bindString(4, name);
        }
        String sex = gameEntity.getSex();
        if (sex != null) {
            sQLiteStatement.bindString(5, sex);
        }
        String bbHeight = gameEntity.getBbHeight();
        if (bbHeight != null) {
            sQLiteStatement.bindString(6, bbHeight);
        }
        String mmHeight = gameEntity.getMmHeight();
        if (mmHeight != null) {
            sQLiteStatement.bindString(7, mmHeight);
        }
        String testHeight = gameEntity.getTestHeight();
        if (testHeight != null) {
            sQLiteStatement.bindString(8, testHeight);
        }
        String phoneNum = gameEntity.getPhoneNum();
        if (phoneNum != null) {
            sQLiteStatement.bindString(9, phoneNum);
        }
        String phonePrice = gameEntity.getPhonePrice();
        if (phonePrice != null) {
            sQLiteStatement.bindString(10, phonePrice);
        }
        String phoneLevel = gameEntity.getPhoneLevel();
        if (phoneLevel != null) {
            sQLiteStatement.bindString(11, phoneLevel);
        }
        String phoneProposal = gameEntity.getPhoneProposal();
        if (phoneProposal != null) {
            sQLiteStatement.bindString(12, phoneProposal);
        }
        String idCard = gameEntity.getIdCard();
        if (idCard != null) {
            sQLiteStatement.bindString(13, idCard);
        }
        String bankCardBalance = gameEntity.getBankCardBalance();
        if (bankCardBalance != null) {
            sQLiteStatement.bindString(14, bankCardBalance);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, GameEntity gameEntity) {
        cVar.e();
        Long id = gameEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, gameEntity.getCreateTime());
        cVar.d(3, gameEntity.getGameType());
        String name = gameEntity.getName();
        if (name != null) {
            cVar.b(4, name);
        }
        String sex = gameEntity.getSex();
        if (sex != null) {
            cVar.b(5, sex);
        }
        String bbHeight = gameEntity.getBbHeight();
        if (bbHeight != null) {
            cVar.b(6, bbHeight);
        }
        String mmHeight = gameEntity.getMmHeight();
        if (mmHeight != null) {
            cVar.b(7, mmHeight);
        }
        String testHeight = gameEntity.getTestHeight();
        if (testHeight != null) {
            cVar.b(8, testHeight);
        }
        String phoneNum = gameEntity.getPhoneNum();
        if (phoneNum != null) {
            cVar.b(9, phoneNum);
        }
        String phonePrice = gameEntity.getPhonePrice();
        if (phonePrice != null) {
            cVar.b(10, phonePrice);
        }
        String phoneLevel = gameEntity.getPhoneLevel();
        if (phoneLevel != null) {
            cVar.b(11, phoneLevel);
        }
        String phoneProposal = gameEntity.getPhoneProposal();
        if (phoneProposal != null) {
            cVar.b(12, phoneProposal);
        }
        String idCard = gameEntity.getIdCard();
        if (idCard != null) {
            cVar.b(13, idCard);
        }
        String bankCardBalance = gameEntity.getBankCardBalance();
        if (bankCardBalance != null) {
            cVar.b(14, bankCardBalance);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(GameEntity gameEntity) {
        if (gameEntity != null) {
            return gameEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public GameEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        long j = cursor.getLong(i + 1);
        int i3 = cursor.getInt(i + 2);
        int i4 = i + 3;
        String string = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 4;
        String string2 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 5;
        String string3 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 6;
        String string4 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 7;
        String string5 = cursor.isNull(i8) ? null : cursor.getString(i8);
        int i9 = i + 8;
        String string6 = cursor.isNull(i9) ? null : cursor.getString(i9);
        int i10 = i + 9;
        String string7 = cursor.isNull(i10) ? null : cursor.getString(i10);
        int i11 = i + 10;
        String string8 = cursor.isNull(i11) ? null : cursor.getString(i11);
        int i12 = i + 11;
        String string9 = cursor.isNull(i12) ? null : cursor.getString(i12);
        int i13 = i + 12;
        String string10 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i + 13;
        return new GameEntity(valueOf, j, i3, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, cursor.isNull(i14) ? null : cursor.getString(i14));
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
    public final Long O(GameEntity gameEntity, long j) {
        gameEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

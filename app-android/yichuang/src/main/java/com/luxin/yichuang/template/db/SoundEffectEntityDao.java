package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectEntityDao extends a<SoundEffectEntity, Long> {
    public static final String TABLENAME = "SOUND_EFFECT_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f CreateTime;
        public static final f OrderTime;
        public static final f SoundEffectDuration;
        public static final f SoundEffectLyricPath;
        public static final f SoundEffectType;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f SoundEffectName = new f(1, String.class, "soundEffectName", false, "sound_effect_name");
        public static final f SoundEffectPath = new f(2, String.class, "soundEffectPath", false, "sound_effect_path");

        static {
            Class cls = Long.TYPE;
            CreateTime = new f(3, cls, "createTime", false, "create_time");
            OrderTime = new f(4, cls, "orderTime", false, "order_time");
            SoundEffectDuration = new f(5, cls, "soundEffectDuration", false, "sound_effect_duration");
            SoundEffectLyricPath = new f(6, String.class, "soundEffectLyricPath", false, "sound_effect_lyric_path");
            SoundEffectType = new f(7, Integer.TYPE, "soundEffectType", false, "sound_effect_type");
        }
    }

    public SoundEffectEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"SOUND_EFFECT_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"sound_effect_name\" TEXT,\"sound_effect_path\" TEXT,\"create_time\" INTEGER NOT NULL ,\"order_time\" INTEGER NOT NULL ,\"sound_effect_duration\" INTEGER NOT NULL ,\"sound_effect_lyric_path\" TEXT,\"sound_effect_type\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"SOUND_EFFECT_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, SoundEffectEntity soundEffectEntity) {
        sQLiteStatement.clearBindings();
        Long id = soundEffectEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String soundEffectName = soundEffectEntity.getSoundEffectName();
        if (soundEffectName != null) {
            sQLiteStatement.bindString(2, soundEffectName);
        }
        String soundEffectPath = soundEffectEntity.getSoundEffectPath();
        if (soundEffectPath != null) {
            sQLiteStatement.bindString(3, soundEffectPath);
        }
        sQLiteStatement.bindLong(4, soundEffectEntity.getCreateTime());
        sQLiteStatement.bindLong(5, soundEffectEntity.getOrderTime());
        sQLiteStatement.bindLong(6, soundEffectEntity.getSoundEffectDuration());
        String soundEffectLyricPath = soundEffectEntity.getSoundEffectLyricPath();
        if (soundEffectLyricPath != null) {
            sQLiteStatement.bindString(7, soundEffectLyricPath);
        }
        sQLiteStatement.bindLong(8, soundEffectEntity.getSoundEffectType());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, SoundEffectEntity soundEffectEntity) {
        cVar.e();
        Long id = soundEffectEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String soundEffectName = soundEffectEntity.getSoundEffectName();
        if (soundEffectName != null) {
            cVar.b(2, soundEffectName);
        }
        String soundEffectPath = soundEffectEntity.getSoundEffectPath();
        if (soundEffectPath != null) {
            cVar.b(3, soundEffectPath);
        }
        cVar.d(4, soundEffectEntity.getCreateTime());
        cVar.d(5, soundEffectEntity.getOrderTime());
        cVar.d(6, soundEffectEntity.getSoundEffectDuration());
        String soundEffectLyricPath = soundEffectEntity.getSoundEffectLyricPath();
        if (soundEffectLyricPath != null) {
            cVar.b(7, soundEffectLyricPath);
        }
        cVar.d(8, soundEffectEntity.getSoundEffectType());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(SoundEffectEntity soundEffectEntity) {
        if (soundEffectEntity != null) {
            return soundEffectEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public SoundEffectEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 6;
        return new SoundEffectEntity(valueOf, string, string2, cursor.getLong(i + 3), cursor.getLong(i + 4), cursor.getLong(i + 5), cursor.isNull(i5) ? null : cursor.getString(i5), cursor.getInt(i + 7));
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
    public final Long O(SoundEffectEntity soundEffectEntity, long j) {
        soundEffectEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

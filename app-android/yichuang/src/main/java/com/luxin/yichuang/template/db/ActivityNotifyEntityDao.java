package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.ActivityNotifyEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivityNotifyEntityDao extends a<ActivityNotifyEntity, Long> {
    public static final String TABLENAME = "ACTIVITY_NOTIFY_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f Interval;
        public static final f Push_count;
        public static final f Push_count_type;
        public static final f Show_Moment;
        public static final f Show_count;

        static {
            Class cls = Integer.TYPE;
            Push_count = new f(1, cls, "push_count", false, "push_count");
            Push_count_type = new f(2, cls, "push_count_type", false, "push_count_type");
            Interval = new f(3, cls, "interval", false, "interval");
            Show_Moment = new f(4, Long.class, "show_Moment", false, "show_Moment");
            Show_count = new f(5, cls, "show_count", false, "show_count");
        }
    }

    public ActivityNotifyEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"ACTIVITY_NOTIFY_ENTITY\" (\"_id\" INTEGER PRIMARY KEY ,\"push_count\" INTEGER NOT NULL ,\"push_count_type\" INTEGER NOT NULL ,\"interval\" INTEGER NOT NULL ,\"show_Moment\" INTEGER,\"show_count\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"ACTIVITY_NOTIFY_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, ActivityNotifyEntity activityNotifyEntity) {
        sQLiteStatement.clearBindings();
        Long id = activityNotifyEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, activityNotifyEntity.getPush_count());
        sQLiteStatement.bindLong(3, activityNotifyEntity.getPush_count_type());
        sQLiteStatement.bindLong(4, activityNotifyEntity.getInterval());
        Long show_Moment = activityNotifyEntity.getShow_Moment();
        if (show_Moment != null) {
            sQLiteStatement.bindLong(5, show_Moment.longValue());
        }
        sQLiteStatement.bindLong(6, activityNotifyEntity.getShow_count());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, ActivityNotifyEntity activityNotifyEntity) {
        cVar.e();
        Long id = activityNotifyEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        cVar.d(2, activityNotifyEntity.getPush_count());
        cVar.d(3, activityNotifyEntity.getPush_count_type());
        cVar.d(4, activityNotifyEntity.getInterval());
        Long show_Moment = activityNotifyEntity.getShow_Moment();
        if (show_Moment != null) {
            cVar.d(5, show_Moment.longValue());
        }
        cVar.d(6, activityNotifyEntity.getShow_count());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(ActivityNotifyEntity activityNotifyEntity) {
        if (activityNotifyEntity != null) {
            return activityNotifyEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public ActivityNotifyEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 4;
        return new ActivityNotifyEntity(valueOf, cursor.getInt(i + 1), cursor.getInt(i + 2), cursor.getInt(i + 3), cursor.isNull(i3) ? null : Long.valueOf(cursor.getLong(i3)), cursor.getInt(i + 5));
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
    public final Long O(ActivityNotifyEntity activityNotifyEntity, long j) {
        activityNotifyEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

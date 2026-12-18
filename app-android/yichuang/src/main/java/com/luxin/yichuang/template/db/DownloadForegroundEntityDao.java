package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.DownloadForegroundEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DownloadForegroundEntityDao extends a<DownloadForegroundEntity, Long> {
    public static final String TABLENAME = "DOWNLOAD_FOREGROUND_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f Name = new f(1, String.class, "name", false, "name");
        public static final f ForegroundJson = new f(2, String.class, "foregroundJson", false, "foreground_json");
        public static final f Service_id = new f(3, Long.TYPE, "service_id", false, "service_id");
        public static final f ProductPath = new f(4, String.class, "productPath", false, "product_path");
    }

    public DownloadForegroundEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"DOWNLOAD_FOREGROUND_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"name\" TEXT,\"foreground_json\" TEXT,\"service_id\" INTEGER NOT NULL ,\"product_path\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"DOWNLOAD_FOREGROUND_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, DownloadForegroundEntity downloadForegroundEntity) {
        sQLiteStatement.clearBindings();
        Long id = downloadForegroundEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String name = downloadForegroundEntity.getName();
        if (name != null) {
            sQLiteStatement.bindString(2, name);
        }
        String foregroundJson = downloadForegroundEntity.getForegroundJson();
        if (foregroundJson != null) {
            sQLiteStatement.bindString(3, foregroundJson);
        }
        sQLiteStatement.bindLong(4, downloadForegroundEntity.getService_id());
        String productPath = downloadForegroundEntity.getProductPath();
        if (productPath != null) {
            sQLiteStatement.bindString(5, productPath);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, DownloadForegroundEntity downloadForegroundEntity) {
        cVar.e();
        Long id = downloadForegroundEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String name = downloadForegroundEntity.getName();
        if (name != null) {
            cVar.b(2, name);
        }
        String foregroundJson = downloadForegroundEntity.getForegroundJson();
        if (foregroundJson != null) {
            cVar.b(3, foregroundJson);
        }
        cVar.d(4, downloadForegroundEntity.getService_id());
        String productPath = downloadForegroundEntity.getProductPath();
        if (productPath != null) {
            cVar.b(5, productPath);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(DownloadForegroundEntity downloadForegroundEntity) {
        if (downloadForegroundEntity != null) {
            return downloadForegroundEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public DownloadForegroundEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        long j = cursor.getLong(i + 3);
        int i5 = i + 4;
        return new DownloadForegroundEntity(valueOf, string, string2, j, cursor.isNull(i5) ? null : cursor.getString(i5));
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
    public final Long O(DownloadForegroundEntity downloadForegroundEntity, long j) {
        downloadForegroundEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.DownloadedSceneEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DownloadedSceneEntityDao extends a<DownloadedSceneEntity, Long> {
    public static final String TABLENAME = "DOWNLOADED_SCENE_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f BgBeanJson;
        public static final f FileSize;
        public static final f ForePic;
        public static final f Id;
        public static final f IsHot;
        public static final f LiveType;
        public static final f MaterialTypeId;
        public static final f Name;
        public static final f PicUrl;
        public static final f PicUrlTwo;
        public static final f Pid = new f(0, Long.class, "pid", true, "_id");
        public static final f Remark;
        public static final f SketchUrl;
        public static final f Tips;
        public static final f Type;
        public static final f VideoUrl;
        public static final f Vip;

        static {
            Class cls = Integer.TYPE;
            Id = new f(1, cls, "id", false, "id");
            Name = new f(2, String.class, "name", false, "name");
            PicUrl = new f(3, String.class, "picUrl", false, "picUrl");
            PicUrlTwo = new f(4, String.class, "picUrlTwo", false, "picUrlTwo");
            VideoUrl = new f(5, String.class, "videoUrl", false, "videoUrl");
            Vip = new f(6, cls, "vip", false, "vip");
            IsHot = new f(7, cls, "isHot", false, "isHot");
            Tips = new f(8, String.class, "tips", false, "tips");
            SketchUrl = new f(9, String.class, "sketchUrl", false, "sketchUrl");
            FileSize = new f(10, String.class, "fileSize", false, "fileSize");
            Type = new f(11, cls, "type", false, "type");
            Remark = new f(12, String.class, "remark", false, "remark");
            ForePic = new f(13, String.class, "forePic", false, "forePic");
            MaterialTypeId = new f(14, cls, "materialTypeId", false, "materialTypeId");
            LiveType = new f(15, cls, "liveType", false, "liveType");
            BgBeanJson = new f(16, String.class, "bgBeanJson", false, "bgBeanJson");
        }
    }

    public DownloadedSceneEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"DOWNLOADED_SCENE_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"id\" INTEGER NOT NULL ,\"name\" TEXT,\"picUrl\" TEXT,\"picUrlTwo\" TEXT,\"videoUrl\" TEXT,\"vip\" INTEGER NOT NULL ,\"isHot\" INTEGER NOT NULL ,\"tips\" TEXT,\"sketchUrl\" TEXT,\"fileSize\" TEXT,\"type\" INTEGER NOT NULL ,\"remark\" TEXT,\"forePic\" TEXT,\"materialTypeId\" INTEGER NOT NULL ,\"liveType\" INTEGER NOT NULL ,\"bgBeanJson\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"DOWNLOADED_SCENE_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, DownloadedSceneEntity downloadedSceneEntity) {
        sQLiteStatement.clearBindings();
        Long pid = downloadedSceneEntity.getPid();
        if (pid != null) {
            sQLiteStatement.bindLong(1, pid.longValue());
        }
        sQLiteStatement.bindLong(2, downloadedSceneEntity.getId());
        String name = downloadedSceneEntity.getName();
        if (name != null) {
            sQLiteStatement.bindString(3, name);
        }
        String picUrl = downloadedSceneEntity.getPicUrl();
        if (picUrl != null) {
            sQLiteStatement.bindString(4, picUrl);
        }
        String picUrlTwo = downloadedSceneEntity.getPicUrlTwo();
        if (picUrlTwo != null) {
            sQLiteStatement.bindString(5, picUrlTwo);
        }
        String videoUrl = downloadedSceneEntity.getVideoUrl();
        if (videoUrl != null) {
            sQLiteStatement.bindString(6, videoUrl);
        }
        sQLiteStatement.bindLong(7, downloadedSceneEntity.getVip());
        sQLiteStatement.bindLong(8, downloadedSceneEntity.getIsHot());
        String tips = downloadedSceneEntity.getTips();
        if (tips != null) {
            sQLiteStatement.bindString(9, tips);
        }
        String sketchUrl = downloadedSceneEntity.getSketchUrl();
        if (sketchUrl != null) {
            sQLiteStatement.bindString(10, sketchUrl);
        }
        String fileSize = downloadedSceneEntity.getFileSize();
        if (fileSize != null) {
            sQLiteStatement.bindString(11, fileSize);
        }
        sQLiteStatement.bindLong(12, downloadedSceneEntity.getType());
        String remark = downloadedSceneEntity.getRemark();
        if (remark != null) {
            sQLiteStatement.bindString(13, remark);
        }
        String forePic = downloadedSceneEntity.getForePic();
        if (forePic != null) {
            sQLiteStatement.bindString(14, forePic);
        }
        sQLiteStatement.bindLong(15, downloadedSceneEntity.getMaterialTypeId());
        sQLiteStatement.bindLong(16, downloadedSceneEntity.getLiveType());
        String bgBeanJson = downloadedSceneEntity.getBgBeanJson();
        if (bgBeanJson != null) {
            sQLiteStatement.bindString(17, bgBeanJson);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, DownloadedSceneEntity downloadedSceneEntity) {
        cVar.e();
        Long pid = downloadedSceneEntity.getPid();
        if (pid != null) {
            cVar.d(1, pid.longValue());
        }
        cVar.d(2, downloadedSceneEntity.getId());
        String name = downloadedSceneEntity.getName();
        if (name != null) {
            cVar.b(3, name);
        }
        String picUrl = downloadedSceneEntity.getPicUrl();
        if (picUrl != null) {
            cVar.b(4, picUrl);
        }
        String picUrlTwo = downloadedSceneEntity.getPicUrlTwo();
        if (picUrlTwo != null) {
            cVar.b(5, picUrlTwo);
        }
        String videoUrl = downloadedSceneEntity.getVideoUrl();
        if (videoUrl != null) {
            cVar.b(6, videoUrl);
        }
        cVar.d(7, downloadedSceneEntity.getVip());
        cVar.d(8, downloadedSceneEntity.getIsHot());
        String tips = downloadedSceneEntity.getTips();
        if (tips != null) {
            cVar.b(9, tips);
        }
        String sketchUrl = downloadedSceneEntity.getSketchUrl();
        if (sketchUrl != null) {
            cVar.b(10, sketchUrl);
        }
        String fileSize = downloadedSceneEntity.getFileSize();
        if (fileSize != null) {
            cVar.b(11, fileSize);
        }
        cVar.d(12, downloadedSceneEntity.getType());
        String remark = downloadedSceneEntity.getRemark();
        if (remark != null) {
            cVar.b(13, remark);
        }
        String forePic = downloadedSceneEntity.getForePic();
        if (forePic != null) {
            cVar.b(14, forePic);
        }
        cVar.d(15, downloadedSceneEntity.getMaterialTypeId());
        cVar.d(16, downloadedSceneEntity.getLiveType());
        String bgBeanJson = downloadedSceneEntity.getBgBeanJson();
        if (bgBeanJson != null) {
            cVar.b(17, bgBeanJson);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(DownloadedSceneEntity downloadedSceneEntity) {
        if (downloadedSceneEntity != null) {
            return downloadedSceneEntity.getPid();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public DownloadedSceneEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 2;
        int i4 = i + 3;
        int i5 = i + 4;
        int i6 = i + 5;
        int i7 = i + 8;
        int i8 = i + 9;
        int i9 = i + 10;
        int i10 = i + 12;
        int i11 = i + 13;
        int i12 = i + 16;
        return new DownloadedSceneEntity(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.getInt(i + 1), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5), cursor.isNull(i6) ? null : cursor.getString(i6), cursor.getInt(i + 6), cursor.getInt(i + 7), cursor.isNull(i7) ? null : cursor.getString(i7), cursor.isNull(i8) ? null : cursor.getString(i8), cursor.isNull(i9) ? null : cursor.getString(i9), cursor.getInt(i + 11), cursor.isNull(i10) ? null : cursor.getString(i10), cursor.isNull(i11) ? null : cursor.getString(i11), cursor.getInt(i + 14), cursor.getInt(i + 15), cursor.isNull(i12) ? null : cursor.getString(i12));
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
    public final Long O(DownloadedSceneEntity downloadedSceneEntity, long j) {
        downloadedSceneEntity.setPid(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

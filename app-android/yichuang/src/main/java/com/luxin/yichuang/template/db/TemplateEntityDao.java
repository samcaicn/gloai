package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateEntityDao extends a<TemplateEntity, Long> {
    public static final String TABLENAME = "TEMPLATE_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f BgBeanJson;
        public static final f CreateTime;
        public static final f ForeBeanJson;
        public static final f IsChangeFull;
        public static final f IsHide;
        public static final f IsShootScene;
        public static final f IsYanBo;
        public static final f LoopTime;
        public static final f LoopType;
        public static final f PhotoAlbumPath;
        public static final f RecentlyUsedTime;
        public static final f ServiceId;
        public static final f ShineeTime;
        public static final f TemplateBgCarouselTime;
        public static final f TemplateCarouselMode;
        public static final f TemplateCarouselSwitch;
        public static final f TemplateCoverPath;
        public static final f TemplateIsDefault;
        public static final f TemplateIsSel;
        public static final f TemplateName;
        public static final f TemplateOrder;
        public static final f TemplateThumbnailUrl;
        public static final f TemplateVideoCarouselMode;
        public static final f TemplateVideoCarouselTime;
        public static final f ZtType;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f UserId = new f(1, String.class, "userId", false, "user_id");

        static {
            Class cls = Long.TYPE;
            CreateTime = new f(2, cls, "createTime", false, "create_time");
            TemplateCoverPath = new f(3, String.class, "templateCoverPath", false, "template_cover_path");
            TemplateName = new f(4, String.class, "templateName", false, "template_name");
            Class cls2 = Integer.TYPE;
            TemplateOrder = new f(5, cls2, "templateOrder", false, "template_order");
            Class cls3 = Boolean.TYPE;
            TemplateIsSel = new f(6, cls3, "templateIsSel", false, "is_sel");
            BgBeanJson = new f(7, String.class, "bgBeanJson", false, "bg_bean_json");
            TemplateIsDefault = new f(8, cls3, "templateIsDefault", false, "is_default_template");
            IsHide = new f(9, cls3, "isHide", false, "is_hide");
            ForeBeanJson = new f(10, String.class, "foreBeanJson", false, "fore_bean_json");
            TemplateCarouselSwitch = new f(11, cls3, "templateCarouselSwitch", false, "template_carousel_switch");
            TemplateBgCarouselTime = new f(12, cls2, "templateBgCarouselTime", false, "template_bg_carousel_time");
            TemplateVideoCarouselMode = new f(13, cls2, "templateVideoCarouselMode", false, "template_video_carousel_mode");
            TemplateVideoCarouselTime = new f(14, cls2, "templateVideoCarouselTime", false, "template_video_carousel_time");
            TemplateCarouselMode = new f(15, cls2, "templateCarouselMode", false, "template_carousel_mode");
            TemplateThumbnailUrl = new f(16, String.class, "templateThumbnailUrl", false, "template_thumbnail_url");
            RecentlyUsedTime = new f(17, cls, "recentlyUsedTime", false, "recently_used_time");
            IsYanBo = new f(18, cls3, "isYanBo", false, "is_yanbo");
            ServiceId = new f(19, cls, "serviceId", false, "server_id");
            IsShootScene = new f(20, cls3, "isShootScene", false, "is_shoot_scene");
            ShineeTime = new f(21, cls, "shineeTime", false, "shinee_time");
            PhotoAlbumPath = new f(22, String.class, "photoAlbumPath", false, "photo_album_path");
            IsChangeFull = new f(23, cls2, "isChangeFull", false, "is_change_full");
            LoopTime = new f(24, cls, "loopTime", false, "loop_time");
            LoopType = new f(25, cls2, "loopType", false, "loop_type");
            ZtType = new f(26, cls2, "ztType", false, "zt_type");
        }
    }

    public TemplateEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"TEMPLATE_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"user_id\" TEXT,\"create_time\" INTEGER NOT NULL ,\"template_cover_path\" TEXT,\"template_name\" TEXT,\"template_order\" INTEGER NOT NULL ,\"is_sel\" INTEGER NOT NULL ,\"bg_bean_json\" TEXT,\"is_default_template\" INTEGER NOT NULL ,\"is_hide\" INTEGER NOT NULL ,\"fore_bean_json\" TEXT,\"template_carousel_switch\" INTEGER NOT NULL ,\"template_bg_carousel_time\" INTEGER NOT NULL ,\"template_video_carousel_mode\" INTEGER NOT NULL ,\"template_video_carousel_time\" INTEGER NOT NULL ,\"template_carousel_mode\" INTEGER NOT NULL ,\"template_thumbnail_url\" TEXT,\"recently_used_time\" INTEGER NOT NULL ,\"is_yanbo\" INTEGER NOT NULL ,\"server_id\" INTEGER NOT NULL ,\"is_shoot_scene\" INTEGER NOT NULL ,\"shinee_time\" INTEGER NOT NULL ,\"photo_album_path\" TEXT,\"is_change_full\" INTEGER NOT NULL ,\"loop_time\" INTEGER NOT NULL ,\"loop_type\" INTEGER NOT NULL ,\"zt_type\" INTEGER NOT NULL );");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"TEMPLATE_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, TemplateEntity templateEntity) {
        sQLiteStatement.clearBindings();
        Long id = templateEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String userId = templateEntity.getUserId();
        if (userId != null) {
            sQLiteStatement.bindString(2, userId);
        }
        sQLiteStatement.bindLong(3, templateEntity.getCreateTime());
        String templateCoverPath = templateEntity.getTemplateCoverPath();
        if (templateCoverPath != null) {
            sQLiteStatement.bindString(4, templateCoverPath);
        }
        String templateName = templateEntity.getTemplateName();
        if (templateName != null) {
            sQLiteStatement.bindString(5, templateName);
        }
        sQLiteStatement.bindLong(6, templateEntity.getTemplateOrder());
        sQLiteStatement.bindLong(7, templateEntity.getTemplateIsSel() ? 1L : 0L);
        String bgBeanJson = templateEntity.getBgBeanJson();
        if (bgBeanJson != null) {
            sQLiteStatement.bindString(8, bgBeanJson);
        }
        sQLiteStatement.bindLong(9, templateEntity.getTemplateIsDefault() ? 1L : 0L);
        sQLiteStatement.bindLong(10, templateEntity.getIsHide() ? 1L : 0L);
        String foreBeanJson = templateEntity.getForeBeanJson();
        if (foreBeanJson != null) {
            sQLiteStatement.bindString(11, foreBeanJson);
        }
        sQLiteStatement.bindLong(12, templateEntity.getTemplateCarouselSwitch() ? 1L : 0L);
        sQLiteStatement.bindLong(13, templateEntity.getTemplateBgCarouselTime());
        sQLiteStatement.bindLong(14, templateEntity.getTemplateVideoCarouselMode());
        sQLiteStatement.bindLong(15, templateEntity.getTemplateVideoCarouselTime());
        sQLiteStatement.bindLong(16, templateEntity.getTemplateCarouselMode());
        String templateThumbnailUrl = templateEntity.getTemplateThumbnailUrl();
        if (templateThumbnailUrl != null) {
            sQLiteStatement.bindString(17, templateThumbnailUrl);
        }
        sQLiteStatement.bindLong(18, templateEntity.getRecentlyUsedTime());
        sQLiteStatement.bindLong(19, templateEntity.getIsYanBo() ? 1L : 0L);
        sQLiteStatement.bindLong(20, templateEntity.getServiceId());
        sQLiteStatement.bindLong(21, templateEntity.getIsShootScene() ? 1L : 0L);
        sQLiteStatement.bindLong(22, templateEntity.getShineeTime());
        String photoAlbumPath = templateEntity.getPhotoAlbumPath();
        if (photoAlbumPath != null) {
            sQLiteStatement.bindString(23, photoAlbumPath);
        }
        sQLiteStatement.bindLong(24, templateEntity.getIsChangeFull());
        sQLiteStatement.bindLong(25, templateEntity.getLoopTime());
        sQLiteStatement.bindLong(26, templateEntity.getLoopType());
        sQLiteStatement.bindLong(27, templateEntity.getZtType());
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, TemplateEntity templateEntity) {
        cVar.e();
        Long id = templateEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String userId = templateEntity.getUserId();
        if (userId != null) {
            cVar.b(2, userId);
        }
        cVar.d(3, templateEntity.getCreateTime());
        String templateCoverPath = templateEntity.getTemplateCoverPath();
        if (templateCoverPath != null) {
            cVar.b(4, templateCoverPath);
        }
        String templateName = templateEntity.getTemplateName();
        if (templateName != null) {
            cVar.b(5, templateName);
        }
        cVar.d(6, templateEntity.getTemplateOrder());
        cVar.d(7, templateEntity.getTemplateIsSel() ? 1L : 0L);
        String bgBeanJson = templateEntity.getBgBeanJson();
        if (bgBeanJson != null) {
            cVar.b(8, bgBeanJson);
        }
        cVar.d(9, templateEntity.getTemplateIsDefault() ? 1L : 0L);
        cVar.d(10, templateEntity.getIsHide() ? 1L : 0L);
        String foreBeanJson = templateEntity.getForeBeanJson();
        if (foreBeanJson != null) {
            cVar.b(11, foreBeanJson);
        }
        cVar.d(12, templateEntity.getTemplateCarouselSwitch() ? 1L : 0L);
        cVar.d(13, templateEntity.getTemplateBgCarouselTime());
        cVar.d(14, templateEntity.getTemplateVideoCarouselMode());
        cVar.d(15, templateEntity.getTemplateVideoCarouselTime());
        cVar.d(16, templateEntity.getTemplateCarouselMode());
        String templateThumbnailUrl = templateEntity.getTemplateThumbnailUrl();
        if (templateThumbnailUrl != null) {
            cVar.b(17, templateThumbnailUrl);
        }
        cVar.d(18, templateEntity.getRecentlyUsedTime());
        cVar.d(19, templateEntity.getIsYanBo() ? 1L : 0L);
        cVar.d(20, templateEntity.getServiceId());
        cVar.d(21, templateEntity.getIsShootScene() ? 1L : 0L);
        cVar.d(22, templateEntity.getShineeTime());
        String photoAlbumPath = templateEntity.getPhotoAlbumPath();
        if (photoAlbumPath != null) {
            cVar.b(23, photoAlbumPath);
        }
        cVar.d(24, templateEntity.getIsChangeFull());
        cVar.d(25, templateEntity.getLoopTime());
        cVar.d(26, templateEntity.getLoopType());
        cVar.d(27, templateEntity.getZtType());
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(TemplateEntity templateEntity) {
        if (templateEntity != null) {
            return templateEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public TemplateEntity J(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        long j = cursor.getLong(i + 2);
        int i4 = i + 3;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 4;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = cursor.getInt(i + 5);
        boolean z = cursor.getShort(i + 6) != 0;
        int i7 = i + 7;
        String string4 = cursor.isNull(i7) ? null : cursor.getString(i7);
        boolean z2 = cursor.getShort(i + 8) != 0;
        boolean z3 = cursor.getShort(i + 9) != 0;
        int i8 = i + 10;
        String string5 = cursor.isNull(i8) ? null : cursor.getString(i8);
        boolean z4 = cursor.getShort(i + 11) != 0;
        int i9 = cursor.getInt(i + 12);
        int i10 = cursor.getInt(i + 13);
        int i11 = cursor.getInt(i + 14);
        int i12 = cursor.getInt(i + 15);
        int i13 = i + 16;
        String string6 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i + 22;
        return new TemplateEntity(valueOf, string, j, string2, string3, i6, z, string4, z2, z3, string5, z4, i9, i10, i11, i12, string6, cursor.getLong(i + 17), cursor.getShort(i + 18) != 0, cursor.getLong(i + 19), cursor.getShort(i + 20) != 0, cursor.getLong(i + 21), cursor.isNull(i14) ? null : cursor.getString(i14), cursor.getInt(i + 23), cursor.getLong(i + 24), cursor.getInt(i + 25), cursor.getInt(i + 26));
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
    public final Long O(TemplateEntity templateEntity, long j) {
        templateEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

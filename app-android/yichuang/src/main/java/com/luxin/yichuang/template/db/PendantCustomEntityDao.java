package com.luxin.yichuang.template.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.r_.a.n.f.b_;
import q.a.b.a;
import q.a.b.f;
import q.a.b.g.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantCustomEntityDao extends a<PendantCustomEntity, Long> {
    public static final String TABLENAME = "PENDANT_CUSTOM_ENTITY";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class Properties {
        public static final f Alpha;
        public static final f CenterPositionX;
        public static final f CenterPositionY;
        public static final f ChromaticAberration;
        public static final f CoverUrl;
        public static final f CreateTime;
        public static final f DelayShowTime;
        public static final f DownloadUrl;
        public static final f IsAutoPlay;
        public static final f IsCustom;
        public static final f IsFullScreen;
        public static final f IsOpenVoice;
        public static final f IsPickGreen;
        public static final f IsRecentUse;
        public static final f IsSetBottom;
        public static final f IsVideo;
        public static final f KtColorType;
        public static final f MaxYz;
        public static final f PendantBgPath;
        public static final f PendantHeight;
        public static final f PendantId;
        public static final f PendantName;
        public static final f PendantOrder;
        public static final f PendantRotation;
        public static final f PendantWidth;
        public static final f PlayType;
        public static final f RecentUseTime;
        public static final f ScreenHeight;
        public static final f ScreenWidth;
        public static final f ServiceId;
        public static final f Strength;
        public static final f SvgaAudioPath;
        public static final f ThumbnailUrl;
        public static final f TransitionsSel;
        public static final f TransitionsTime;
        public static final f VideoTime;
        public static final f VoiceNum;
        public static final f Id = new f(0, Long.class, "id", true, "_id");
        public static final f UserId = new f(1, String.class, "userId", false, "user_id");

        static {
            Class cls = Long.TYPE;
            CreateTime = new f(2, cls, "createTime", false, "create_time");
            PendantBgPath = new f(3, String.class, "pendantBgPath", false, "pendant_bg_path");
            PendantName = new f(4, String.class, "pendantName", false, "pendant_name");
            Class cls2 = Integer.TYPE;
            PendantId = new f(5, cls2, "pendantId", false, "pendant_id");
            Class cls3 = Boolean.TYPE;
            IsCustom = new f(6, cls3, "isCustom", false, "is_custom");
            Class cls4 = Float.TYPE;
            CenterPositionX = new f(7, cls4, "centerPositionX", false, "center_position_x");
            CenterPositionY = new f(8, cls4, "centerPositionY", false, "center_position_y");
            PendantWidth = new f(9, cls4, "pendantWidth", false, "pendant_width");
            PendantHeight = new f(10, cls4, "pendantHeight", false, "pendant_height");
            PendantRotation = new f(11, cls4, "pendantRotation", false, "pendant_rotation");
            PendantOrder = new f(12, cls2, "pendantOrder", false, "pendant_order");
            IsFullScreen = new f(13, cls3, "isFullScreen", false, "is_full_screen");
            IsPickGreen = new f(14, cls3, "isPickGreen", false, "is_pick_green");
            IsRecentUse = new f(15, cls3, "isRecentUse", false, "is_recent_use");
            RecentUseTime = new f(16, cls, "recentUseTime", false, "recent_use_time");
            IsSetBottom = new f(17, cls3, "isSetBottom", false, "is_set_bottom");
            PlayType = new f(18, cls2, "playType", false, "play_type");
            IsAutoPlay = new f(19, cls3, "isAutoPlay", false, "is_auto_play");
            ThumbnailUrl = new f(20, String.class, "thumbnailUrl", false, "thumbnail_url");
            Strength = new f(21, cls2, "strength", false, "strength");
            ChromaticAberration = new f(22, cls2, "chromaticAberration", false, "chromaticAberration");
            VideoTime = new f(23, cls, "videoTime", false, "video_time");
            IsVideo = new f(24, cls3, "isVideo", false, "is_video");
            IsOpenVoice = new f(25, cls3, "isOpenVoice", false, "is_open_voice");
            KtColorType = new f(26, cls2, "ktColorType", false, "kt_color_type");
            CoverUrl = new f(27, String.class, "coverUrl", false, "cover_url");
            VoiceNum = new f(28, Integer.class, "voiceNum", false, "voice_num");
            TransitionsTime = new f(29, cls, "transitionsTime", false, "transitions_time");
            TransitionsSel = new f(30, String.class, "transitionsSel", false, "transitions_sel");
            DownloadUrl = new f(31, String.class, "downloadUrl", false, "download_url");
            ScreenWidth = new f(32, cls4, "screenWidth", false, "screen_width");
            ScreenHeight = new f(33, cls4, "screenHeight", false, "screen_height");
            ServiceId = new f(34, cls, "serviceId", false, "service_id");
            MaxYz = new f(35, cls2, "maxYz", false, "max_yz");
            DelayShowTime = new f(36, cls, "delayShowTime", false, "delay_show_time");
            Alpha = new f(37, cls2, "alpha", false, "alpha");
            SvgaAudioPath = new f(38, String.class, "svgaAudioPath", false, "svga_audio_path");
        }
    }

    public PendantCustomEntityDao(q.a.b.i.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void S(q.a.b.g.a aVar, boolean z) {
        aVar.b("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"PENDANT_CUSTOM_ENTITY\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"user_id\" TEXT,\"create_time\" INTEGER NOT NULL ,\"pendant_bg_path\" TEXT,\"pendant_name\" TEXT,\"pendant_id\" INTEGER NOT NULL ,\"is_custom\" INTEGER NOT NULL ,\"center_position_x\" REAL NOT NULL ,\"center_position_y\" REAL NOT NULL ,\"pendant_width\" REAL NOT NULL ,\"pendant_height\" REAL NOT NULL ,\"pendant_rotation\" REAL NOT NULL ,\"pendant_order\" INTEGER NOT NULL ,\"is_full_screen\" INTEGER NOT NULL ,\"is_pick_green\" INTEGER NOT NULL ,\"is_recent_use\" INTEGER NOT NULL ,\"recent_use_time\" INTEGER NOT NULL ,\"is_set_bottom\" INTEGER NOT NULL ,\"play_type\" INTEGER NOT NULL ,\"is_auto_play\" INTEGER NOT NULL ,\"thumbnail_url\" TEXT,\"strength\" INTEGER NOT NULL ,\"chromaticAberration\" INTEGER NOT NULL ,\"video_time\" INTEGER NOT NULL ,\"is_video\" INTEGER NOT NULL ,\"is_open_voice\" INTEGER NOT NULL ,\"kt_color_type\" INTEGER NOT NULL ,\"cover_url\" TEXT,\"voice_num\" INTEGER,\"transitions_time\" INTEGER NOT NULL ,\"transitions_sel\" TEXT,\"download_url\" TEXT,\"screen_width\" REAL NOT NULL ,\"screen_height\" REAL NOT NULL ,\"service_id\" INTEGER NOT NULL ,\"max_yz\" INTEGER NOT NULL ,\"delay_show_time\" INTEGER NOT NULL ,\"alpha\" INTEGER NOT NULL ,\"svga_audio_path\" TEXT);");
    }

    public static void T(q.a.b.g.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"PENDANT_CUSTOM_ENTITY\"");
        aVar.b(sb.toString());
    }

    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void d(SQLiteStatement sQLiteStatement, PendantCustomEntity pendantCustomEntity) {
        sQLiteStatement.clearBindings();
        Long id = pendantCustomEntity.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String userId = pendantCustomEntity.getUserId();
        if (userId != null) {
            sQLiteStatement.bindString(2, userId);
        }
        sQLiteStatement.bindLong(3, pendantCustomEntity.getCreateTime());
        String pendantBgPath = pendantCustomEntity.getPendantBgPath();
        if (pendantBgPath != null) {
            sQLiteStatement.bindString(4, pendantBgPath);
        }
        String pendantName = pendantCustomEntity.getPendantName();
        if (pendantName != null) {
            sQLiteStatement.bindString(5, pendantName);
        }
        sQLiteStatement.bindLong(6, pendantCustomEntity.getPendantId());
        sQLiteStatement.bindLong(7, pendantCustomEntity.getIsCustom() ? 1L : 0L);
        sQLiteStatement.bindDouble(8, pendantCustomEntity.getCenterPositionX());
        sQLiteStatement.bindDouble(9, pendantCustomEntity.getCenterPositionY());
        sQLiteStatement.bindDouble(10, pendantCustomEntity.getPendantWidth());
        sQLiteStatement.bindDouble(11, pendantCustomEntity.getPendantHeight());
        sQLiteStatement.bindDouble(12, pendantCustomEntity.getPendantRotation());
        sQLiteStatement.bindLong(13, pendantCustomEntity.getPendantOrder());
        sQLiteStatement.bindLong(14, pendantCustomEntity.getIsFullScreen() ? 1L : 0L);
        sQLiteStatement.bindLong(15, pendantCustomEntity.getIsPickGreen() ? 1L : 0L);
        sQLiteStatement.bindLong(16, pendantCustomEntity.getIsRecentUse() ? 1L : 0L);
        sQLiteStatement.bindLong(17, pendantCustomEntity.getRecentUseTime());
        sQLiteStatement.bindLong(18, pendantCustomEntity.getIsSetBottom() ? 1L : 0L);
        sQLiteStatement.bindLong(19, pendantCustomEntity.getPlayType());
        sQLiteStatement.bindLong(20, pendantCustomEntity.getIsAutoPlay() ? 1L : 0L);
        String thumbnailUrl = pendantCustomEntity.getThumbnailUrl();
        if (thumbnailUrl != null) {
            sQLiteStatement.bindString(21, thumbnailUrl);
        }
        sQLiteStatement.bindLong(22, pendantCustomEntity.getStrength());
        sQLiteStatement.bindLong(23, pendantCustomEntity.getChromaticAberration());
        sQLiteStatement.bindLong(24, pendantCustomEntity.getVideoTime());
        sQLiteStatement.bindLong(25, pendantCustomEntity.getIsVideo() ? 1L : 0L);
        sQLiteStatement.bindLong(26, pendantCustomEntity.getIsOpenVoice() ? 1L : 0L);
        sQLiteStatement.bindLong(27, pendantCustomEntity.getKtColorType());
        String coverUrl = pendantCustomEntity.getCoverUrl();
        if (coverUrl != null) {
            sQLiteStatement.bindString(28, coverUrl);
        }
        if (pendantCustomEntity.getVoiceNum() != null) {
            sQLiteStatement.bindLong(29, r0.intValue());
        }
        sQLiteStatement.bindLong(30, pendantCustomEntity.getTransitionsTime());
        String transitionsSel = pendantCustomEntity.getTransitionsSel();
        if (transitionsSel != null) {
            sQLiteStatement.bindString(31, transitionsSel);
        }
        String downloadUrl = pendantCustomEntity.getDownloadUrl();
        if (downloadUrl != null) {
            sQLiteStatement.bindString(32, downloadUrl);
        }
        sQLiteStatement.bindDouble(33, pendantCustomEntity.getScreenWidth());
        sQLiteStatement.bindDouble(34, pendantCustomEntity.getScreenHeight());
        sQLiteStatement.bindLong(35, pendantCustomEntity.getServiceId());
        sQLiteStatement.bindLong(36, pendantCustomEntity.getMaxYz());
        sQLiteStatement.bindLong(37, pendantCustomEntity.getDelayShowTime());
        sQLiteStatement.bindLong(38, pendantCustomEntity.getAlpha());
        String svgaAudioPath = pendantCustomEntity.getSvgaAudioPath();
        if (svgaAudioPath != null) {
            sQLiteStatement.bindString(39, svgaAudioPath);
        }
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void e(c cVar, PendantCustomEntity pendantCustomEntity) {
        cVar.e();
        Long id = pendantCustomEntity.getId();
        if (id != null) {
            cVar.d(1, id.longValue());
        }
        String userId = pendantCustomEntity.getUserId();
        if (userId != null) {
            cVar.b(2, userId);
        }
        cVar.d(3, pendantCustomEntity.getCreateTime());
        String pendantBgPath = pendantCustomEntity.getPendantBgPath();
        if (pendantBgPath != null) {
            cVar.b(4, pendantBgPath);
        }
        String pendantName = pendantCustomEntity.getPendantName();
        if (pendantName != null) {
            cVar.b(5, pendantName);
        }
        cVar.d(6, pendantCustomEntity.getPendantId());
        cVar.d(7, pendantCustomEntity.getIsCustom() ? 1L : 0L);
        cVar.c(8, pendantCustomEntity.getCenterPositionX());
        cVar.c(9, pendantCustomEntity.getCenterPositionY());
        cVar.c(10, pendantCustomEntity.getPendantWidth());
        cVar.c(11, pendantCustomEntity.getPendantHeight());
        cVar.c(12, pendantCustomEntity.getPendantRotation());
        cVar.d(13, pendantCustomEntity.getPendantOrder());
        cVar.d(14, pendantCustomEntity.getIsFullScreen() ? 1L : 0L);
        cVar.d(15, pendantCustomEntity.getIsPickGreen() ? 1L : 0L);
        cVar.d(16, pendantCustomEntity.getIsRecentUse() ? 1L : 0L);
        cVar.d(17, pendantCustomEntity.getRecentUseTime());
        cVar.d(18, pendantCustomEntity.getIsSetBottom() ? 1L : 0L);
        cVar.d(19, pendantCustomEntity.getPlayType());
        cVar.d(20, pendantCustomEntity.getIsAutoPlay() ? 1L : 0L);
        String thumbnailUrl = pendantCustomEntity.getThumbnailUrl();
        if (thumbnailUrl != null) {
            cVar.b(21, thumbnailUrl);
        }
        cVar.d(22, pendantCustomEntity.getStrength());
        cVar.d(23, pendantCustomEntity.getChromaticAberration());
        cVar.d(24, pendantCustomEntity.getVideoTime());
        cVar.d(25, pendantCustomEntity.getIsVideo() ? 1L : 0L);
        cVar.d(26, pendantCustomEntity.getIsOpenVoice() ? 1L : 0L);
        cVar.d(27, pendantCustomEntity.getKtColorType());
        String coverUrl = pendantCustomEntity.getCoverUrl();
        if (coverUrl != null) {
            cVar.b(28, coverUrl);
        }
        if (pendantCustomEntity.getVoiceNum() != null) {
            cVar.d(29, r0.intValue());
        }
        cVar.d(30, pendantCustomEntity.getTransitionsTime());
        String transitionsSel = pendantCustomEntity.getTransitionsSel();
        if (transitionsSel != null) {
            cVar.b(31, transitionsSel);
        }
        String downloadUrl = pendantCustomEntity.getDownloadUrl();
        if (downloadUrl != null) {
            cVar.b(32, downloadUrl);
        }
        cVar.c(33, pendantCustomEntity.getScreenWidth());
        cVar.c(34, pendantCustomEntity.getScreenHeight());
        cVar.d(35, pendantCustomEntity.getServiceId());
        cVar.d(36, pendantCustomEntity.getMaxYz());
        cVar.d(37, pendantCustomEntity.getDelayShowTime());
        cVar.d(38, pendantCustomEntity.getAlpha());
        String svgaAudioPath = pendantCustomEntity.getSvgaAudioPath();
        if (svgaAudioPath != null) {
            cVar.b(39, svgaAudioPath);
        }
    }

    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Long r(PendantCustomEntity pendantCustomEntity) {
        if (pendantCustomEntity != null) {
            return pendantCustomEntity.getId();
        }
        return null;
    }

    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public PendantCustomEntity J(Cursor cursor, int i) {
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
        float f2 = cursor.getFloat(i + 7);
        float f3 = cursor.getFloat(i + 8);
        float f4 = cursor.getFloat(i + 9);
        float f5 = cursor.getFloat(i + 10);
        float f6 = cursor.getFloat(i + 11);
        int i7 = cursor.getInt(i + 12);
        boolean z2 = cursor.getShort(i + 13) != 0;
        boolean z3 = cursor.getShort(i + 14) != 0;
        boolean z4 = cursor.getShort(i + 15) != 0;
        long j2 = cursor.getLong(i + 16);
        boolean z5 = cursor.getShort(i + 17) != 0;
        int i8 = cursor.getInt(i + 18);
        boolean z6 = cursor.getShort(i + 19) != 0;
        int i9 = i + 20;
        String string4 = cursor.isNull(i9) ? null : cursor.getString(i9);
        int i10 = cursor.getInt(i + 21);
        int i11 = cursor.getInt(i + 22);
        long j3 = cursor.getLong(i + 23);
        boolean z7 = cursor.getShort(i + 24) != 0;
        boolean z8 = cursor.getShort(i + 25) != 0;
        int i12 = cursor.getInt(i + 26);
        int i13 = i + 27;
        String string5 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i + 28;
        Integer valueOf2 = cursor.isNull(i14) ? null : Integer.valueOf(cursor.getInt(i14));
        long j4 = cursor.getLong(i + 29);
        int i15 = i + 30;
        String string6 = cursor.isNull(i15) ? null : cursor.getString(i15);
        int i16 = i + 31;
        String string7 = cursor.isNull(i16) ? null : cursor.getString(i16);
        int i17 = i + 38;
        return new PendantCustomEntity(valueOf, string, j, string2, string3, i6, z, f2, f3, f4, f5, f6, i7, z2, z3, z4, j2, z5, i8, z6, string4, i10, i11, j3, z7, z8, i12, string5, valueOf2, j4, string6, string7, cursor.getFloat(i + 32), cursor.getFloat(i + 33), cursor.getLong(i + 34), cursor.getInt(i + 35), cursor.getLong(i + 36), cursor.getInt(i + 37), cursor.isNull(i17) ? null : cursor.getString(i17));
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
    public final Long O(PendantCustomEntity pendantCustomEntity, long j) {
        pendantCustomEntity.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public final boolean z() {
        return true;
    }
}

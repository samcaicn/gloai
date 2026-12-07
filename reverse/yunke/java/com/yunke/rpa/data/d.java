package com.yunke.rpa.data;
public final class d {
    public int a;

    public d()
    {
        return;
    }

    public static Object a(long p7, String p9, kotlin.coroutines.jvm.internal.ContinuationImpl p10)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$findBarrage$2(p7, p9, 1, 0), p10);
    }

    public static Object b(long p3, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$updateEndLiveUploadState$2(p3, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public static Object e(com.yunke.rpa.model.db.EndLiveEntity p3, kotlin.coroutines.c p4)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$saveEndLive$2(p3, 0), p4);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public static Object h(com.yunke.rpa.model.db.LiveSingleDataEntity p3, kotlin.coroutines.c p4)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$saveLiveSingleData$2(p3, 0), p4);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object c(com.yunke.rpa.model.db.AudienceEntity p4, kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        com.yunke.rpa.data.LivingDataRepository$saveAudience$2 v0_1 = (this.a + 1);
        this.a = v0_1;
        int v1_4 = new StringBuilder();
        v1_4.append("观众数量：");
        v1_4.append(v0_1);
        int v1_1 = new Object[0];
        timber.log.Timber.a.p(v1_4.toString(), v1_1);
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$saveAudience$2(p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object d(com.yunke.rpa.model.db.BarrageEntity p3, kotlin.coroutines.jvm.internal.ContinuationImpl p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$saveBarrage$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object f(com.yunke.rpa.model.db.FollowEntity p3, kotlin.coroutines.jvm.internal.ContinuationImpl p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$saveFollow$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object g(com.yunke.rpa.model.db.LikeEntity p3, kotlin.coroutines.jvm.internal.ContinuationImpl p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$saveLike$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object i(com.yunke.rpa.model.db.ShareEntity p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.LivingDataRepository$saveShare$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }
}

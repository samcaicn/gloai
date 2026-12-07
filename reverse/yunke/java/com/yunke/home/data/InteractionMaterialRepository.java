package com.yunke.home.data;
public final class InteractionMaterialRepository {

    public InteractionMaterialRepository()
    {
        return;
    }

    public static final synthetic boolean a(com.yunke.home.data.InteractionMaterialRepository p0)
    {
        return p0.q();
    }

    public final Object b(com.yunke.home.model.db.table.InteractionMaterialEntity p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$delete$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object c(int p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$deleteGroup$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object d(kotlin.coroutines.c p3)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$getAllGroup$2(0), p3);
    }

    public final Object e(int p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$getGroup$2(p3, 0), p4);
    }

    public final Object f(int p11, int p12, int p13, int p14, int p15, com.yunke.api.live.model.RoomType p16, kotlin.coroutines.c p17)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$4(p16, this, p13, p12, p11, p15, p14, 0), p17);
    }

    public final Object g(int p9, int p10, int p11, int p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$2(this, p10, p9, p12, p11, 0), p13);
    }

    public final Object h(long p3, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$getInteractionVoiceList$2(p3, 0), p5);
    }

    public final Object i(kotlin.coroutines.c p3)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$handleTableMigration$2(0), p3);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object j(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$isGroupExist$2(p3, 0), p4);
    }

    public final Object k(String p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$newGroup$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object l(long p3, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$rename$2(p3, p5, 0), p6);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object m(int p3, String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$renameGroup$2(p4, p3, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object n(com.yunke.home.model.db.table.InteractionMaterialEntity p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$saveInteraction$2(p3, 0), p4);
    }

    public final Object o(java.util.List p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$saveInteractionVoice$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object p(com.yunke.home.model.db.table.InteractionMaterialEntity p3, com.yunke.home.model.db.table.InteractionMaterialEntity p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionMaterialRepository$switchOrder$2(p3, p4, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final boolean q()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService();
    }
}

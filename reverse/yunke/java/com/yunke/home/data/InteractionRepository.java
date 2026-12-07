package com.yunke.home.data;
public final class InteractionRepository {
    public final com.yunke.home.data.f a;

    public InteractionRepository(com.yunke.home.data.f p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "homeApi");
        this.a = p2;
        return;
    }

    public static final synthetic com.yunke.home.data.f a(com.yunke.home.data.InteractionRepository p0)
    {
        return p0.a;
    }

    public final Object b(String p4, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionRepository$addGroup$2(this, p5, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object c(com.yunke.api.live.model.InteractionAction p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionRepository$addInteraction$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object d(String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionRepository$deleteGroup$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object e(String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionRepository$deleteInteraction$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object f(int p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.InteractionRepository$getGroup$2(this, p4, p5, 0), p6);
    }
}

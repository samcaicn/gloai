package com.yunke.api.live;
final class LanSoContext$writeAuthLogSync$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LanSoContext$writeAuthLogSync$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.api.live.LanSoContext$writeAuthLogSync$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.live.LanSoContext$writeAuthLogSync$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_6 = new IllegalStateException;
            v2_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_6;
        } else {
            kotlin.e.b(p3);
            try {
                kotlin.l v2_14 = com.yunke.base.YKAppContext.Companion;
                String v3_3 = v2_14.getContext().getFilesDir().getAbsolutePath();
                kotlin.l v2_3 = v2_14.getContext().getPackageName();
                int v0_1 = new StringBuilder();
                v0_1.append(v3_3);
                v0_1.append("/");
                v0_1.append(v2_3);
                v0_1.append("_LanSongSDKLogNet.log");
                String v3_6 = new java.io.File(v0_1.toString());
            } catch (kotlin.l v2_12) {
                timber.log.Timber.a.s(v2_12);
                return kotlin.l.a;
            }
            if (w.b.a(v3_6)) {
                kotlin.io.g.b(v3_6, 0, com.yunke.api.live.LanSoContext$writeAuthLogSync$2$1.INSTANCE, 1, 0);
                return kotlin.l.a;
            } else {
                int v0_4 = new Object[0];
                timber.log.Timber.a.v("copyLanSo").r("file not exists", v0_4);
                return kotlin.l.a;
            }
        }
    }
}

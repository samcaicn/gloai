package com.yunke.rpa.business.scripts.facebook;
final class FacebookScript$captureLiveData$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;

    public FacebookScript$captureLiveData$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p27)
    {
        com.yunke.rpa.model.db.EndLiveEntity v0_8;
        Object v7 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.model.db.EndLiveEntity v0_5 = this.label;
        if (v0_5 == null) {
            String v4_2;
            kotlin.e.b(p27);
            com.yunke.rpa.business.scripts.facebook.e.i = 1;
            String v5_0 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").a("触发直播结束页面", v5_0);
            com.yunke.rpa.business.scripts.facebook.e.b = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
            com.yunke.rpa.business.scripts.facebook.e.b();
            com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
            com.yunke.rpa.model.db.EndLiveEntity v0_4 = com.yunke.rpa.business.scripts.facebook.e.f;
            if (v0_4 == null) {
                v4_2 = 0;
            } else {
                v4_2 = v0_4.longValue();
            }
            com.yunke.rpa.model.db.EndLiveEntity v0_6 = com.yunke.rpa.business.scripts.facebook.e.g;
            if (v0_6 == null) {
                v0_6 = "";
            }
            com.yunke.rpa.model.db.EndLiveEntity v8_2 = new com.yunke.rpa.model.db.EndLiveEntity(v4_2, v0_6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16380, 0);
            this.L$0 = v8_2;
            this.label = 1;
            if (com.yunke.rpa.data.d.e(v8_2, this) != v7) {
                v0_8 = v8_2;
                com.yunke.rpa.business.d.e(v0_8);
                com.yunke.rpa.model.db.EndLiveEntity v0_11 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                this.L$0 = 0;
                this.label = 2;
                if (v0_11.i(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.rpa.business.scripts.facebook.e.g, com.yunke.api.live.model.LivePlatform.FACEBOOK, "others", "直播结束页面", this) == v7) {
                    return v7;
                }
            }
        } else {
            if (v0_5 == 1) {
                v0_8 = ((com.yunke.rpa.model.db.EndLiveEntity) this.L$0);
                kotlin.e.b(p27);
            } else {
                if (v0_5 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p27);
                }
            }
        }
        com.yunke.rpa.business.scripts.facebook.e.i();
        return kotlin.l.a;
    }
}

package com.yunke.helper.script.tiktok;
final class TokerTiktokVideoScript$j0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScript b;

    TokerTiktokVideoScript$j0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$j0(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$j0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p18);
            kotlin.Unit v1_2 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.b).m0().iterator();
            while (v1_2.hasNext()) {
                String v2_2 = ((String) v1_2.next());
                com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v4_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao v3_2 = com.yunke.repository.db.AppDB.Companion.get(v4_0).getTiktokLocalityLookHistoryDao();
                com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v4_2 = new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v4_2.setKey(v2_2);
                v3_2.insertLookHistory(v4_2);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}

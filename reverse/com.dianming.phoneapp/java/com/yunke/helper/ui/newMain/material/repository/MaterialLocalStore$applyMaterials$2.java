package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$applyMaterials$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;
    final synthetic String c;

    MaterialLocalStore$applyMaterials$2(java.util.List p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$applyMaterials$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$applyMaterials$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.app.Application v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            Object v7_9 = this.b;
            android.app.Application v1_4 = new java.util.ArrayList();
            Object v7_1 = v7_9.iterator();
            while (v7_1.hasNext()) {
                java.util.ArrayList v3_3 = v7_1.next();
                if (((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v3_3).getId().length() > 0) {
                    v1_4.add(v3_3);
                }
            }
            Object v7_2 = this.c;
            java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_4, 10));
            android.app.Application v1_1 = v1_4.iterator();
            while (v1_1.hasNext()) {
                v3_2.add(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v1_1.next()), v7_2));
            }
            android.app.Application v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            Object v7_5 = com.yunke.repository.db.AppDB.Companion.get(v1_2).getNewPhraseryDao();
            this.a = 1;
            Object v7_6 = v7_5.applyMaterialsIfNewer(v3_2, this);
            if (v7_6 != v0_0) {
                return v7_6;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
                return p7;
            }
        }
    }
}

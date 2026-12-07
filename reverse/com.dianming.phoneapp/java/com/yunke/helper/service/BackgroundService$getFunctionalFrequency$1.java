package com.yunke.helper.service;
public final class BackgroundService$getFunctionalFrequency$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.BackgroundService a;

    BackgroundService$getFunctionalFrequency$1(com.yunke.helper.service.BackgroundService p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.helper.service.BackgroundService p0, com.yunke.entity.DataEntity p1)
    {
        com.yunke.helper.service.BackgroundService$getFunctionalFrequency$1.b(p0, p1);
        return;
    }

    private static final void b(com.yunke.helper.service.BackgroundService p2, com.yunke.entity.DataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.repository.db.dao.FunctionalFrequencyDao v2_2 = com.yunke.repository.db.AppDB.Companion.get(p2).getFunctionalFrequencyDao();
        Object v3_1 = p3.getData();
        com.yunke.repository.db.table.FunctionalFrequencyModel v0_1 = ((com.yunke.repository.db.table.FunctionalFrequencyModel) v3_1);
        v0_1.setKey(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.data.apply {\n      …                        }");
        v2_2.insertAll(v0_1);
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_3 = new StringBuilder();
        v0_3.append("---onError--");
        v0_3.append(v3_2);
        com.yunke.util.j.c("BackgroundService", v0_3.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c("BackgroundService", "---onFailure---");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        com.yunke.util.j.c("BackgroundService", "---onSuccess---");
        if ((p5 != null) && (p5.getData() != null)) {
            com.yunke.repository.db.AppDB v0_1 = com.yunke.util.GsonUtils.a.d(p5.getData());
            com.yunke.helper.service.a v2_1 = new StringBuilder();
            v2_1.append("---body.data--");
            v2_1.append(v0_1);
            com.yunke.util.j.c("BackgroundService", v2_1.toString());
            com.yunke.repository.db.AppDB.Companion.get(this.a).runInTransaction(new com.yunke.helper.service.a(this.a, p5));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}

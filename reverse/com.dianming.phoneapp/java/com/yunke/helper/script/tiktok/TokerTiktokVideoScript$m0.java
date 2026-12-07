package com.yunke.helper.script.tiktok;
final class TokerTiktokVideoScript$m0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.repository.db.table.TokerTiktokAvatarModel a;

    TokerTiktokVideoScript$m0(com.yunke.repository.db.table.TokerTiktokAvatarModel p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(com.yunke.repository.db.table.TokerTiktokAvatarModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p2.getTiktokId(), this.a.getTiktokId()));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.TokerTiktokAvatarModel) p1));
    }
}

package com.yunke.home.data;
final class PasterLayerConfigRepository$groupDao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.PasterLayerConfigRepository$groupDao$2 INSTANCE;

    static PasterLayerConfigRepository$groupDao$2()
    {
        com.yunke.home.data.PasterLayerConfigRepository$groupDao$2.INSTANCE = new com.yunke.home.data.PasterLayerConfigRepository$groupDao$2();
        return;
    }

    public PasterLayerConfigRepository$groupDao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.model.db.dao.PasterLayerGroupDao invoke()
    {
        return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().pasterLayerGroupDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

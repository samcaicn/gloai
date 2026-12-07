package com.yunke.home.data;
final class PasterLayerConfigRepository$dao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.PasterLayerConfigRepository$dao$2 INSTANCE;

    static PasterLayerConfigRepository$dao$2()
    {
        com.yunke.home.data.PasterLayerConfigRepository$dao$2.INSTANCE = new com.yunke.home.data.PasterLayerConfigRepository$dao$2();
        return;
    }

    public PasterLayerConfigRepository$dao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.model.db.dao.PasterLayerConfigDao invoke()
    {
        return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().pasterLayerConfigDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

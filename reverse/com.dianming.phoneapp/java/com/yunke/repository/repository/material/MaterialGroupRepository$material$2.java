package com.yunke.repository.repository.material;
final class MaterialGroupRepository$material$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.repository.repository.material.MaterialGroupRepository$material$2 INSTANCE;

    static MaterialGroupRepository$material$2()
    {
        com.yunke.repository.repository.material.MaterialGroupRepository$material$2.INSTANCE = new com.yunke.repository.repository.material.MaterialGroupRepository$material$2();
        return;
    }

    MaterialGroupRepository$material$2()
    {
        super(0);
        return;
    }

    public final com.yunke.repository.net.api.Material invoke()
    {
        return com.yunke.repository.net.host.PhoneApi.Companion.getInstance().getMaterial();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}

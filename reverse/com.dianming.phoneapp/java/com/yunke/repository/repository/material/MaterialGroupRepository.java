package com.yunke.repository.repository.material;
public final class MaterialGroupRepository extends com.yunke.repository.repository.BaseRepository {
    private final kotlin.Lazy material$delegate;

    public MaterialGroupRepository()
    {
        this.material$delegate = kotlin.LazyKt.lazy(com.yunke.repository.repository.material.MaterialGroupRepository$material$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.repository.net.api.Material access$getMaterial(com.yunke.repository.repository.material.MaterialGroupRepository p0)
    {
        return p0.getMaterial();
    }

    private final com.yunke.repository.net.api.Material getMaterial()
    {
        return ((com.yunke.repository.net.api.Material) this.material$delegate.getValue());
    }

    public final Object getMeterialGroup(kotlin.coroutines.Continuation p3)
    {
        return this.callRequest(new com.yunke.repository.repository.material.MaterialGroupRepository$getMeterialGroup$2(this, 0), p3);
    }
}

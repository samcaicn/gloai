package com.yunke.live.model.info;
public class ProgramInfo {
    private final Object data;
    private final com.yunke.api.rpa.model.MaterialType materialType;

    public ProgramInfo(Object p2, com.yunke.api.rpa.model.MaterialType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "materialType");
        this.data = p2;
        this.materialType = p3;
        return;
    }

    public synthetic ProgramInfo(Object p1, com.yunke.api.rpa.model.MaterialType p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.api.rpa.model.MaterialType.BACK;
        }
        this(p1, p2);
        return;
    }

    public final Object getData()
    {
        return this.data;
    }

    public final com.yunke.api.rpa.model.MaterialType getMaterialType()
    {
        return this.materialType;
    }
}

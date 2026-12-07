package com.yunke.api.live.model;
public final class LayerItemInfo$Companion {

    private LayerItemInfo$Companion()
    {
        return;
    }

    public synthetic LayerItemInfo$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final String getImagePath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "path");
        if (!com.yunke.base.utils.u.a.a(p2)) {
            return p2;
        } else {
            return com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p2);
        }
    }
}

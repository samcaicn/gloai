package com.yunke.home.ui.pasterbank.add.local.layer;
public final class LayerItem$Companion {

    private LayerItem$Companion()
    {
        return;
    }

    public synthetic LayerItem$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.pasterbank.add.local.layer.LayerItem fromLayer(com.LanSongSDK.box.LSOCamLayer p12, String p13, String p14, int p15)
    {
        int v11_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "layer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        String v1 = String.valueOf(p12.hashCode());
        if (p12.getVisibility() != 0) {
            v11_2 = 0;
        } else {
            v11_2 = 1;
        }
        return new com.yunke.home.ui.pasterbank.add.local.layer.LayerItem(v1, p13, p12, p14, 0, v11_2, 0, p15, 80, 0);
    }
}

package com.yunke.helper.ui.newMain.material.model;
public final class MaterialMatchFieldType$Companion {

    private MaterialMatchFieldType$Companion()
    {
        return;
    }

    public synthetic MaterialMatchFieldType$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType a(int p6)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType[] v0 = com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.values();
        int v2 = 0;
        while (v2 < v0.length) {
            com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType v3 = v0[v2];
            if (v3.b() != p6) {
                v2++;
            } else {
                return v3;
            }
        }
        return 0;
    }
}

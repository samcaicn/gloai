package com.yunke.api.studio.model;
public final class ComponentType$Companion {

    private ComponentType$Companion()
    {
        return;
    }

    public synthetic ComponentType$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.api.studio.model.ComponentType fromValue(int p3)
    {
        java.util.Iterator v2_1 = com.yunke.api.studio.model.ComponentType.getEntries().iterator();
        while (v2_1.hasNext()) {
            com.yunke.api.studio.model.ComponentType v0_2 = v2_1.next();
            if (((com.yunke.api.studio.model.ComponentType) v0_2).getValue() == p3) {
            }
            return ((com.yunke.api.studio.model.ComponentType) v0_2);
        }
        v0_2 = 0;
        return ((com.yunke.api.studio.model.ComponentType) v0_2);
    }
}

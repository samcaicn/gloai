package com.yunke.home.ui.pasterbank.add.local.layer;
public final class LayerListAdapter$a$b extends com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a {
    public final String a;

    public LayerListAdapter$a$b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "layerId");
        super(0);
        super.a = p2;
        return;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$b) p4).a)) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return this.a.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.a;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("MoveDown(layerId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}

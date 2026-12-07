package com.yunke.home.ui.pasterbank.add.local.layer;
public final class LayerListAdapter$a$e extends com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a {
    public final int a;

    public LayerListAdapter$a$e(int p2)
    {
        super(0);
        super.a = p2;
        return;
    }

    public final int a()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$e)) {
                if (this.a == ((com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$e) p4).a) {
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
        return Integer.hashCode(this.a);
    }

    public String toString()
    {
        String v2_1 = this.a;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("ToggleVisibility(position=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}

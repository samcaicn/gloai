package com.yunke.material;
 class b1$a implements android.content.DialogInterface$OnClickListener {
    final synthetic java.util.ArrayList a;
    final synthetic com.yunke.material.b1 b;

    b1$a(com.yunke.material.b1 p1, java.util.ArrayList p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.content.DialogInterface p2, int p3)
    {
        com.yunke.material.b1.a(this.b, ((com.yunke.common.net.entity.MaterialTypeEnum) this.a.get(p3)).getType());
        return;
    }
}

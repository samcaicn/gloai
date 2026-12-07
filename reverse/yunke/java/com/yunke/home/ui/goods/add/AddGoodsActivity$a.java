package com.yunke.home.ui.goods.add;
public final class AddGoodsActivity$a implements p1.l {
    public final synthetic j4.l a;

    public AddGoodsActivity$a(j4.l p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            java.util.ArrayList v6_3 = kotlin.collections.CollectionsKt___CollectionsKt.Z(p6);
            boolean v0_3 = new java.util.ArrayList();
            java.util.ArrayList v6_4 = v6_3.iterator();
            while (v6_4.hasNext()) {
                int v1_3 = ((com.luck.picture.lib.entity.LocalMedia) v6_4.next());
                int v2_1 = v1_3.getRealPath();
                if (v2_1 == 0) {
                    v2_1 = v1_3.getPath();
                }
                if (v2_1 != 0) {
                    v0_3.add(v2_1);
                }
            }
            java.util.ArrayList v6_2 = new java.util.ArrayList();
            int v1_1 = v0_3.size();
            int v2_0 = 0;
            while (v2_0 < v1_1) {
                Object v3 = v0_3.get(v2_0);
                v2_0++;
                if (!kotlin.text.StringsKt__StringsKt.W(((String) v3))) {
                    v6_2.add(v3);
                }
            }
            if (!v6_2.isEmpty()) {
                this.a.invoke(v6_2);
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}

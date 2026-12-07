package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarDigitalGoodsView$a implements com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView a;
    public final synthetic j4.l b;

    public ShopCarDigitalGoodsView$a(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p1, j4.l p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p8)
    {
        String v0_1;
        if (p8 == null) {
            v0_1 = 0;
        } else {
            Object v8_1 = kotlin.text.StringsKt__StringsKt.z0(p8, new String[] {"，"}), 0, 0, 6, 0);
            if (v8_1 == null) {
            } else {
                v0_1 = new java.util.ArrayList();
                Object v8_2 = v8_1.iterator();
                while (v8_2.hasNext()) {
                    Object v1_2 = v8_2.next();
                    if (((String) v1_2).length() > 0) {
                        v0_1.add(v1_2);
                    }
                }
            }
        }
        if (v0_1 == null) {
            v0_1 = kotlin.collections.o.j();
        }
        if (v0_1.size() == 1) {
            this.b.invoke(v0_1.get(0));
            return;
        } else {
            j4.l v7_3 = this.a.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v7_3, "请输入单个商品序号");
            return;
        }
    }
}

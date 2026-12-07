package com.yunke.home.ui.goods.add;
final class AddGoodsActivity$setupViews$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.goods.add.AddGoodsActivity this$0;

    public AddGoodsActivity$setupViews$5(com.yunke.home.ui.goods.add.AddGoodsActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof com.android.lib.base.data.a)) {
            if (!(p4 instanceof p.a)) {
                if (!(p4 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    android.widget.Toast v4_3;
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.goods.add.AddGoodsActivity v0_1 = this.this$0;
                    android.widget.Toast v4_2 = ((p.b) p4).a();
                    if (v4_2 == null) {
                        v4_3 = 0;
                    } else {
                        v4_3 = v4_2.getMessage();
                    }
                    int v1_1 = new StringBuilder();
                    v1_1.append("加载商品失败：");
                    v1_1.append(v4_3);
                    android.widget.Toast.makeText(v0_1, v1_1.toString(), 0).show();
                    this.this$0.finish();
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.yunke.home.ui.goods.add.AddGoodsActivity.C(this.this$0, ((com.yunke.home.model.response.GoodsBean) ((p.a) p4).c()));
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}

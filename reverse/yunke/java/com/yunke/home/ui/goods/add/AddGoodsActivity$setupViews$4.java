package com.yunke.home.ui.goods.add;
final class AddGoodsActivity$setupViews$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.goods.add.AddGoodsActivity this$0;

    public AddGoodsActivity$setupViews$4(com.yunke.home.ui.goods.add.AddGoodsActivity p1)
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
                    String v0_3;
                    this.this$0.dismissLoadingDialog();
                    android.widget.Toast v3_1 = this.this$0;
                    if (!com.yunke.home.ui.goods.add.AddGoodsActivity.B(v3_1)) {
                        v0_3 = "提交";
                    } else {
                        v0_3 = "修改";
                    }
                    String v4_3;
                    String v4_2 = ((p.b) p4).a();
                    if (v4_2 == null) {
                        v4_3 = 0;
                    } else {
                        v4_3 = v4_2.getMessage();
                    }
                    StringBuilder v2_1 = new StringBuilder();
                    v2_1.append(v0_3);
                    v2_1.append("失败：");
                    v2_1.append(v4_3);
                    android.widget.Toast.makeText(v3_1, v2_1.toString(), 0).show();
                    return;
                }
            } else {
                String v0_8;
                this.this$0.dismissLoadingDialog();
                this.this$0.setResult(-1);
                String v4_7 = this.this$0;
                if (!com.yunke.home.ui.goods.add.AddGoodsActivity.B(v4_7)) {
                    v0_8 = "提交成功";
                } else {
                    v0_8 = "修改成功";
                }
                android.widget.Toast.makeText(v4_7, v0_8, 0).show();
                this.this$0.finish();
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}

package com.yunke.rpa.business.scripts;
final class ChangeShopCarMqttMessageManager$changeGoodsExplain$1$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic j4.a $onFailure;
    final synthetic j4.a $onSuccess;

    public ChangeShopCarMqttMessageManager$changeGoodsExplain$1$1(j4.a p1, j4.a p2)
    {
        this.$onSuccess = p1;
        this.$onFailure = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Boolean) p1).booleanValue(), ((Exception) p2));
        return kotlin.l.a;
    }

    public final void invoke(boolean p4, Exception p5)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("讲解：");
        v1_1.append(p4);
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.c(p5, v1_1.toString(), v2_2);
        if (!p4) {
            j4.a v3_1 = this.$onFailure;
            if (v3_1 != null) {
                v3_1.invoke();
            }
        } else {
            j4.a v3_2 = this.$onSuccess;
            if (v3_2 != null) {
                v3_2.invoke();
                return;
            }
        }
        return;
    }
}

package com.yunke.rpa.business;
final class RPAManager$changeGoodsExplain$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic int $index;
    final synthetic j4.a $innerOnFailure;
    final synthetic j4.a $innerOnSuccess;
    final synthetic int $type;

    public RPAManager$changeGoodsExplain$3(int p1, int p2, j4.a p3, j4.a p4)
    {
        this.$type = p1;
        this.$index = p2;
        this.$innerOnSuccess = p3;
        this.$innerOnFailure = p4;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        if (this.$type == 0) {
            try {
                com.yunke.rpa.business.scripts.kuaishou.e.a(this.$index, this.$innerOnSuccess, this.$innerOnFailure);
                return;
            } catch (Throwable v3_2) {
                timber.log.Timber.a.s(v3_2);
                return;
            }
        } else {
            return;
        }
    }
}

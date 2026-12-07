package com.yunke.rpa.business.scripts;
final class ChangeShopCarMqttMessageManager$changeGoodsExplain$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $index;
    final synthetic j4.a $onFailure;
    final synthetic j4.a $onSuccess;
    final synthetic String $topic;
    final synthetic int $type;
    int label;

    public ChangeShopCarMqttMessageManager$changeGoodsExplain$1(int p1, int p2, String p3, j4.a p4, j4.a p5, kotlin.coroutines.c p6)
    {
        this.$type = p1;
        this.$index = p2;
        this.$topic = p3;
        this.$onSuccess = p4;
        this.$onFailure = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.rpa.business.scripts.ChangeShopCarMqttMessageManager$changeGoodsExplain$1(this.$type, this.$index, this.$topic, this.$onSuccess, this.$onFailure, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.ChangeShopCarMqttMessageManager$changeGoodsExplain$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.mqtt.f v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p8);
            String v8_4 = this.$type;
            com.yunke.mqtt.f v1_2 = this.$index;
            String v3_2 = new StringBuilder();
            v3_2.append("currentNo#");
            v3_2.append(v8_4);
            v3_2.append("#");
            v3_2.append(v1_2);
            String v8_2 = v3_2.toString();
            String v3_0 = this.$topic;
            com.yunke.rpa.business.scripts.ChangeShopCarMqttMessageManager$changeGoodsExplain$1$1 v4_2 = new com.yunke.rpa.business.scripts.ChangeShopCarMqttMessageManager$changeGoodsExplain$1$1(this.$onSuccess, this.$onFailure);
            this.label = 1;
            if (com.yunke.mqtt.f.i.a(v3_0, v8_2, v4_2, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v7_2 = new IllegalStateException;
                v7_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_2;
            } else {
                kotlin.e.b(p8);
            }
        }
        return kotlin.l.a;
    }
}

package com.yunke.home.ui.goods;
public final class b {
    public static final com.yunke.home.ui.goods.b a;
    public static final java.util.List b;

    static b()
    {
        com.yunke.home.ui.goods.b.a = new com.yunke.home.ui.goods.b();
        com.yunke.home.ui.goods.a v4 = "童装";
        com.yunke.home.ui.goods.a v6 = "鞋靴";
        com.yunke.home.ui.goods.a v1_0 = new com.yunke.home.ui.goods.a("服饰鞋包", kotlin.collections.o.m(new String[] {"男装", "运动服饰"})));
        com.yunke.home.ui.goods.a v5 = "香水";
        com.yunke.home.ui.goods.a v7 = "美发";
        new com.yunke.home.ui.goods.a("美妆个护", kotlin.collections.o.m(new String[] {"护肤", "身体护理"})));
        v6 = "平板";
        com.yunke.home.ui.goods.a v8 = "大家电";
        new com.yunke.home.ui.goods.a("数码家电", kotlin.collections.o.m(new String[] {"手机", "个护健康电器"})));
        v7 = "酒水饮料";
        com.yunke.home.ui.goods.a v9 = "生鲜果蔬";
        new com.yunke.home.ui.goods.a("食品饮料", kotlin.collections.o.m(new String[] {"休闲零食", "方便速食"})));
        v8 = "厨卫用具";
        com.yunke.home.ui.goods.a v10 = "收纳整理";
        new com.yunke.home.ui.goods.a("家居家装", kotlin.collections.o.m(new String[] {"家纺", "灯具"})));
        v9 = "婴儿服饰";
        com.yunke.home.ui.goods.a v11 = "玩具";
        new com.yunke.home.ui.goods.a("母婴用品", kotlin.collections.o.m(new String[] {"奶粉辅食", "孕产用品"})));
        v10 = "户外装备";
        com.yunke.home.ui.goods.a v12 = "游泳用品";
        new com.yunke.home.ui.goods.a("运动户外", kotlin.collections.o.m(new String[] {"运动鞋服", "垂钓用品"})));
        v11 = "汽车装饰";
        String v13 = "洗车工具";
        new com.yunke.home.ui.goods.a("汽车用品", kotlin.collections.o.m(new String[] {"汽车配件", "机油"})));
        v12 = "音像制品";
        new com.yunke.home.ui.goods.a("图书音像", kotlin.collections.o.m(new String[] {"图书", "教育音像"})));
        new com.yunke.home.ui.goods.a("礼品钟表珠宝", kotlin.collections.o.m(new String[] {"礼品", "钟表", "珠宝首饰", "眼镜", "奢侈品"})));
        String v14 = "宠物服饰";
        new com.yunke.home.ui.goods.a("宠物用品", kotlin.collections.o.m(new String[] {"宠物食品", "水族用品"})));
        String v15 = "票务";
        com.yunke.home.ui.goods.b.b = kotlin.collections.o.m(new com.yunke.home.ui.goods.a[] {v1_0, new com.yunke.home.ui.goods.a("虚拟 / 服务类", kotlin.collections.o.m(new String[] {"话费充值", "居家维修"})))}));
        return;
    }

    private b()
    {
        return;
    }

    public final java.util.List a()
    {
        java.util.Iterator v2_0 = com.yunke.home.ui.goods.b.b;
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.p.t(v2_0, 10));
        java.util.Iterator v2_1 = v2_0.iterator();
        while (v2_1.hasNext()) {
            v0_1.add(((com.yunke.home.ui.goods.a) v2_1.next()).a());
        }
        return v0_1;
    }

    public final java.util.List b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "firstLevel");
        java.util.List v2_4 = com.yunke.home.ui.goods.b.b.iterator();
        while (v2_4.hasNext()) {
            com.yunke.home.ui.goods.a v0_0 = v2_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.goods.a) v0_0).a(), p3)) {
            }
            com.yunke.home.ui.goods.a v0_1 = ((com.yunke.home.ui.goods.a) v0_0);
            if (v0_1 != null) {
                java.util.List v2_2 = v0_1.b();
                if (v2_2 != null) {
                    return v2_2;
                }
            }
            return kotlin.collections.o.j();
        }
        v0_0 = 0;
    }
}

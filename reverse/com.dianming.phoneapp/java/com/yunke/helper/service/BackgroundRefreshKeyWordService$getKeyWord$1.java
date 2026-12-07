package com.yunke.helper.service;
public final class BackgroundRefreshKeyWordService$getKeyWord$1 extends com.yunke.net.a {

    BackgroundRefreshKeyWordService$getKeyWord$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-----关键词获取---");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p5)
    {
        if (p5 != null) {
            com.yunke.util.GsonUtils v0 = com.yunke.util.GsonUtils.a;
            int v1_3 = v0.d(p5);
            String v2_2 = new StringBuilder();
            v2_2.append("-----关键词获取---");
            v2_2.append(v1_3);
            com.yunke.util.j.d(v2_2.toString());
            if (p5.getData().size() <= 0) {
                com.yunke.common.utils.b0.s("key_voice_keyword", "");
            } else {
                com.yunke.common.utils.b0.s("key_voice_keyword", v0.d(p5.getData()));
                return;
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_3 = com.yunke.util.GsonUtils.a.d(p3.getMessage());
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("-----关键词获取---");
        v3_2.append(v2_3);
        com.yunke.util.j.d(v3_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}

package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$fetchVoiceKeywords$1 extends com.yunke.net.a {

    MainViewModel$fetchVoiceKeywords$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        super.onError(p2);
        com.yunke.common.utils.b0.s("key_voice_keyword", "");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p5)
    {
        String v0_0 = com.yunke.util.GsonUtils.a;
        String v1_1 = v0_0.d(p5);
        boolean v2_2 = new StringBuilder();
        v2_2.append("----首页---语音关键词---");
        v2_2.append(v1_1);
        com.yunke.util.j.d(v2_2.toString());
        String v1_0 = 0;
        if (p5 != null) {
            String v5_1 = p5.getData();
            if ((v5_1 != null) && (!v5_1.isEmpty())) {
                v1_0 = v5_1;
            }
        }
        String v5_2;
        if (v1_0 == null) {
            v5_2 = "";
        } else {
            v5_2 = v0_0.d(v1_0);
            if (v5_2 == null) {
            }
        }
        com.yunke.common.utils.b0.s("key_voice_keyword", v5_2);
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
        com.yunke.common.utils.b0.s("key_voice_keyword", "");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}

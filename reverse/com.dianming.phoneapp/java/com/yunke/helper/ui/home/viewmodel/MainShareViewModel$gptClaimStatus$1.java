package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$gptClaimStatus$1 extends com.yunke.net.a {

    MainShareViewModel$gptClaimStatus$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if ((p2) && (p2.getData() != null)) {
            com.yunke.common.utils.b0.p("key_gpt_chatting_claim", ((com.yunke.common.net.entity.gpt.GptClaimEntity) p2.getData()).isClaim());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}

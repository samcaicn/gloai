package com.yunke.helper.ui.wxWindows.chatGpt.viewModel;
public final class GptChattingResultViewModel$getResultList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel a;
    final synthetic boolean b;

    GptChattingResultViewModel$getResultList$1(com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.d().setError("加载异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.d().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p20)
    {
        if ((p20 != null) && (p20.getData() != null)) {
            androidx.lifecycle.MutableLiveData v1_4 = new java.util.ArrayList();
            Boolean v2_0 = ((com.yunke.entity.YunkePageListCountEntity) p20.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "body.data.pageList");
            com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel v3_1 = this.a;
            Boolean v2_1 = v2_0.iterator();
            while (v2_1.hasNext()) {
                Integer v4_2 = ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) v2_1.next());
                if ((v4_2.getQuestionType() != 20) && (!android.text.TextUtils.isEmpty(v4_2.getQuestion()))) {
                    v1_4.add(new com.yunke.common.net.entity.gpt.GptChattingResultEntity(0, 20, v4_2.getQuestion(), 0, 0, 0, 0, 0, 0, 0, 1017, 0));
                }
                v1_4.add(v4_2);
                if (v4_2.getSubType() > 0) {
                    v3_1.f().setValue(Integer.valueOf(v4_2.getSubType()));
                }
            }
            this.a.d().setValueState(v1_4);
            this.a.e().setValue(Boolean.valueOf(this.b));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}

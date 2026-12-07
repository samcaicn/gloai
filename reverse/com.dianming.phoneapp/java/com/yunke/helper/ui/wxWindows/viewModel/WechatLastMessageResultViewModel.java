package com.yunke.helper.ui.wxWindows.viewModel;
public final class WechatLastMessageResultViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int b = 8;
    private final androidx.lifecycle.MutableLiveData a;

    static WechatLastMessageResultViewModel()
    {
        return;
    }

    public WechatLastMessageResultViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final java.util.ArrayList a(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "data");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            String v1_1 = ((com.yunke.helper.entity.LastMessageMqttItemEntity) v5_1.next());
            com.yunke.common.net.entity.DownloadModel v2_0 = v1_1.getAnswer_type();
            switch (v2_0.hashCode()) {
                case 50:
                    if (v2_0.equals("2")) {
                        v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_1.getFile_url(), "image"));
                    }
                    break;
                case 51:
                    if (v2_0.equals("3")) {
                        v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_1.getFile_url(), "video"));
                    }
                    break;
                case 52:
                    if (v2_0.equals("4")) {
                        v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_1.getFile_url(), "file"));
                    }
                    break;
                default:
            }
        }
        return v0_2;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.a;
    }

    public final void c(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        if (p3.length() != 0) {
            retrofit2.Call v3_2 = ((com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody) com.yunke.util.GsonUtils.a.a(p3, com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody));
            if (v3_2 != null) {
                v3_2.setBatchId(p4);
            }
            com.yunke.common.net.d.witchNewWxz().B0(v3_2).enqueue(new com.yunke.helper.ui.wxWindows.viewModel.WechatLastMessageResultViewModel$regenerateMessage$1(this));
            return;
        } else {
            this.a.setValue(Integer.valueOf(-3));
            return;
        }
    }
}

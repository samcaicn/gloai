package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity$addScript$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity a;
    final synthetic java.util.ArrayList b;
    final synthetic java.util.List c;

    AddIndividualScriptActivity$addScript$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p1, java.util.ArrayList p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        super.onError(p4);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.O(this.a);
        if (v0_1 != null) {
            v0_1.t();
        }
        String v4_1;
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v0_2 = this.a;
        if (p4 == null) {
            v4_1 = 0;
        } else {
            v4_1 = p4.getMessage();
        }
        if (v4_1 == null) {
            v4_1 = "";
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("上传失败，");
        v1_1.append(v4_1);
        com.yunke.common.util.a.b(v0_2, v1_1.toString());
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
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v2_3 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.O(this.a);
        if (v2_3 != null) {
            v2_3.t();
        }
        com.yunke.common.util.a.b(this.a, "网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p9)
    {
        if ((p9 != null) && (p9.getData() != null)) {
            String v1_3 = ((com.yunke.common.net.entity.StringIdEntity) p9.getData()).getId();
            com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil v2_1 = new StringBuilder();
            v2_1.append("---xxx----");
            v2_1.append(v1_3);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil v2_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v3_1 = this.a;
            String v4 = ((com.yunke.common.net.entity.StringIdEntity) p9.getData()).getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "body.data.id");
            String v5 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "getNotNullAPPUser().userId");
            v2_2.p(v3_1, v4, v5, this.b, v2_2.f(this.c));
        }
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v9_8 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.O(this.a);
        if (v9_8 != null) {
            v9_8.t();
        }
        this.a.finish();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}

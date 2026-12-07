package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryViewModel$getAllGroup$1 extends com.yunke.net.a {
    final synthetic java.util.ArrayList a;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel b;

    ScriptLibraryViewModel$getAllGroup$1(java.util.ArrayList p1, com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.b.r().setValue(this.a);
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
        this.b.r().setValue(this.a);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        if ((p7 != null) && (p7.getData() != null)) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.g()) {
                this.a.addAll(((com.yunke.common.net.entity.ScriptLibraryGroupEntity) p7.getData()).getVisible());
            } else {
                java.util.ArrayList v0_0 = this.a;
                androidx.lifecycle.MutableLiveData v7_6 = ((com.yunke.common.net.entity.ScriptLibraryGroupEntity) p7.getData()).getVisible();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "body.data.visible");
                java.util.ArrayList v1_2 = new java.util.ArrayList();
                androidx.lifecycle.MutableLiveData v7_7 = v7_6.iterator();
                while (v7_7.hasNext()) {
                    Object v2_1 = v7_7.next();
                    boolean v3_1 = ((com.yunke.common.net.entity.ScriptGroupEntity) v2_1);
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getName(), "企业")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getName(), "部门"))) {
                        v1_2.add(v2_1);
                    }
                }
                v0_0.addAll(v1_2);
            }
            this.b.r().setValue(this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}

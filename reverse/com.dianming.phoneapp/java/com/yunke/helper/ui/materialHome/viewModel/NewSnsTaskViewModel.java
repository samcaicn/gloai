package com.yunke.helper.ui.materialHome.viewModel;
public final class NewSnsTaskViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int c = 8;
    private final androidx.lifecycle.MediatorLiveData a;
    private final androidx.lifecycle.MediatorLiveData b;

    static NewSnsTaskViewModel()
    {
        return;
    }

    public NewSnsTaskViewModel()
    {
        this.a = new androidx.lifecycle.MediatorLiveData();
        this.b = new androidx.lifecycle.MediatorLiveData();
        return;
    }

    public final androidx.lifecycle.MediatorLiveData a()
    {
        return this.b;
    }

    public final void b(java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "data");
        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel$getUrl$1 v0_6 = new okhttp3.MultipartBody$Builder(0, 1, 0);
        retrofit2.Call v9_5 = p9.iterator();
        int v3_1 = 0;
        while (v9_5.hasNext()) {
            okhttp3.RequestBody v4_2 = ((com.luck.picture.lib.entity.LocalMedia) v9_5.next());
            if (!android.text.TextUtils.isEmpty(v4_2.getRealPath())) {
                String v5_3 = new java.io.File(v4_2.getRealPath());
                if (v5_3.exists()) {
                    v0_6.addFormDataPart("files", v4_2.getFileName(), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), v5_3));
                    v3_1 = 1;
                }
            }
        }
        if (v3_1 != 0) {
            com.yunke.common.net.d.witchNewWxz().e0(v0_6.build().parts()).enqueue(new com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel$getUrl$1(this));
            return;
        } else {
            this.a.setValue(0);
            com.yunke.helper.util.f.a("没有可上传的文件，请选择文件后重试！");
            return;
        }
    }

    public final androidx.lifecycle.MediatorLiveData c()
    {
        return this.a;
    }

    public final void d()
    {
        com.yunke.common.net.d.C().i(new com.yunke.common.net.request.WxzTreeBody().showUser(0).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel$getWxzTree$1(this));
        return;
    }
}

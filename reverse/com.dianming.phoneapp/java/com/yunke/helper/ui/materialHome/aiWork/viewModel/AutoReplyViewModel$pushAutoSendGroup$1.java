package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoReplyViewModel$pushAutoSendGroup$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel b;

    AutoReplyViewModel$pushAutoSendGroup$1(String p1, com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        androidx.lifecycle.MutableLiveData v3_5 = com.yunke.util.GsonUtils.a.d(p3);
        Integer v0_6 = new StringBuilder();
        v0_6.append("--上传智能回复分组---onError");
        v0_6.append(v3_5);
        com.yunke.util.j.d(v0_6.toString());
        this.b.g(Integer.parseInt(this.a), 0);
        this.b.q().postValue(Integer.valueOf(5));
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
        com.yunke.util.j.d("--上传智能回复分组---onFailure");
        this.b.g(Integer.parseInt(this.a), 0);
        this.b.q().postValue(Integer.valueOf(4));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        com.yunke.repository.db.dao.AutoReplyGroupDao v0_5 = com.yunke.util.GsonUtils.a.d(p4);
        int v1_3 = new StringBuilder();
        v1_3.append("--上传智能回复分组---onSuccess");
        v1_3.append(v0_5);
        com.yunke.util.j.d(v1_3.toString());
        if ((p4 != null) && ((p4.getData() != null) && ((!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.StringIdEntity) p4.getData()).getId())) && (!android.text.TextUtils.isEmpty(this.a))))) {
            com.yunke.repository.db.dao.AutoReplyGroupDao v0_11 = com.yunke.repository.db.AppDB.Companion.get(this.b.getApplication()).getAutoReplyGroupDao();
            String v4_3 = ((com.yunke.common.net.entity.StringIdEntity) p4.getData()).getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "body.data.id");
            v0_11.autoReplyGroupQueryGroupUpdatePid(v4_3, Integer.parseInt(this.a), this.b.t());
        }
        this.b.q().postValue(Integer.valueOf(2));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}

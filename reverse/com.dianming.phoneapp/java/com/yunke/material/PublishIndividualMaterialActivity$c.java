package com.yunke.material;
 class PublishIndividualMaterialActivity$c extends com.yunke.net.a {
    final synthetic boolean a;
    final synthetic com.yunke.common.net.request.material.PublishEventBody b;
    final synthetic com.yunke.material.PublishIndividualMaterialActivity c;

    PublishIndividualMaterialActivity$c(com.yunke.material.PublishIndividualMaterialActivity p1, boolean p2, com.yunke.common.net.request.material.PublishEventBody p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a(p1.getMessage());
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        com.yunke.common.utils.f.a();
        if ((android.text.TextUtils.isEmpty(p3)) || (!p3.contains("413"))) {
            com.yunke.helper.util.f.a("网络异常");
            return;
        } else {
            String v2_2 = new StringBuilder();
            v2_2.append("网络异常 ");
            v2_2.append(p3);
            com.yunke.helper.util.f.a(v2_2.toString());
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        com.yunke.common.utils.f.a();
        if (!this.a) {
            com.yunke.material.PublishIndividualMaterialActivity.R(this.c, this.b.content(((com.yunke.common.net.entity.FileEntity) p3.getData()).getFilePath()));
            return;
        } else {
            com.yunke.material.PublishIndividualMaterialActivity.R(this.c, this.b.imagePath(((com.yunke.common.net.entity.FileEntity) p3.getData()).getFilePath()));
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}

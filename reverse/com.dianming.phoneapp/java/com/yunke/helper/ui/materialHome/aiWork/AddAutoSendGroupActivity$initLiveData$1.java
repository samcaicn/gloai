package com.yunke.helper.ui.materialHome.aiWork;
final class AddAutoSendGroupActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;

    AddAutoSendGroupActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p3)
    {
        com.yunke.common.utils.f.a();
        if ((p3 == null) || (p3.intValue() != 1)) {
            if ((p3 == null) || (p3.intValue() != 2)) {
                if ((p3 == null) || (p3.intValue() != 3)) {
                    if ((p3 == null) || (p3.intValue() != 4)) {
                        if ((p3 == null) || (p3.intValue() != 5)) {
                            if ((p3 != null) && (p3.intValue() == 6)) {
                                com.yunke.common.util.a.b(this.a, "删除失败！");
                            }
                            return;
                        } else {
                            com.yunke.common.util.a.b(this.a, "上传失败！");
                            return;
                        }
                    } else {
                        com.yunke.common.util.a.b(this.a, "网络异常！");
                        return;
                    }
                } else {
                    this.a.finish();
                    return;
                }
            } else {
                this.a.finish();
                return;
            }
        } else {
            com.yunke.helper.util.f.a("方案名称重复！");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}

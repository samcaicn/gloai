package com.yunke.aioutbound.view.prompt;
public final class PromptWordViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public PromptWordViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final Long b(com.yunke.aioutbound.view.prompt.PromptWordViewModel p3, long p4, String p6)
    {
        p3.getClass();
        if (p4 <= 0) {
            if (p6 == null) {
                p6 = "";
            }
            long v4_1 = new com.yunke.module_db.bean.PromptDbBean("", p6, System.currentTimeMillis());
            v4_1.setDataSource(com.yunke.module_db.bean.DataSourceEnum.LOCAL.getType());
            p4 = com.yunke.module_db.manage.PromptManage.INSTANCE.insert(v4_1);
        } else {
            if (p6 == null) {
                p6 = "";
            }
            com.yunke.module_db.manage.PromptManage.INSTANCE.update(p4, p6);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxLong(p4);
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        return;
    }
}

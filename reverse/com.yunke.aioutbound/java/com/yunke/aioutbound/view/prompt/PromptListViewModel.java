package com.yunke.aioutbound.view.prompt;
public final class PromptListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public String e;

    public PromptListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = "";
        return;
    }

    public static final kotlin.Unit b(com.yunke.aioutbound.view.prompt.PromptListViewModel p15)
    {
        p15.getClass();
        boolean v0_9 = com.yunke.lib_common.util.SharedManage.INSTANCE.getLong("key_prompt_id", 0);
        java.util.ArrayList v2_2 = new java.util.ArrayList();
        java.util.Iterator v3_0 = com.yunke.module_db.manage.PromptManage.INSTANCE.query(com.yunke.module_db.bean.DataSourceEnum.LOCAL.getType());
        int v4_1 = 0;
        String v5 = 0;
        if (v3_0 != null) {
            java.util.Iterator v3_1 = ((Iterable) v3_0);
            java.util.ArrayList v6_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_1));
            java.util.Iterator v3_2 = v3_1.iterator();
            while (v3_2.hasNext()) {
                Boolean v7_3 = ((com.yunke.module_db.bean.PromptDbBean) v3_2.next());
                long v8_2 = kotlin.text.StringsKt.trimIndent(v7_3.getContent()).toString();
                if (v7_3.getId() == v0_9) {
                    v5 = v8_2;
                }
                if (v8_2.length() > 200) {
                    v8_2 = v8_2.substring(0, 200);
                }
                Boolean v7_5;
                String v13 = v8_2;
                if (v7_3.getId() != v0_9) {
                    v7_5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_2.add(new com.yunke.aioutbound.bean.PromptBean(v7_3.getId(), v7_3.getName(), v13, 0)));
                } else {
                    v2_2.add(0, new com.yunke.aioutbound.bean.PromptBean(v7_3.getId(), v7_3.getName(), v13, 1));
                    v7_5 = kotlin.Unit.INSTANCE;
                }
                v6_1.add(v7_5);
            }
        }
        p15.a.postValue(v2_2);
        if ((!kotlin.text.StringsKt.isBlank(p15.e)) && ((v5 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.trim(p15.e).toString(), kotlin.text.StringsKt.trim(v5).toString())))) {
            v4_1 = 1;
        }
        p15.d.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_1));
        return kotlin.Unit.INSTANCE;
    }

    public final void c()
    {
        this.getShowLoading().postValue(0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new ig3(this, 0), 2, 0);
        return;
    }

    public final void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new jg3(2, 0), new eb3(this, 2), 0, 0, 0, 0, 0, 124, 0);
        this.c();
        return;
    }
}

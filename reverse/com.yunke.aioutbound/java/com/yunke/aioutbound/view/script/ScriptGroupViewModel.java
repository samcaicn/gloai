package com.yunke.aioutbound.view.script;
public final class ScriptGroupViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public ScriptGroupViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.script.ScriptGroupViewModel p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.aioutbound.view.script.d v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.aioutbound.view.script.d)) {
            v0_1 = new com.yunke.aioutbound.view.script.d(p5, p6);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.script.d) p6);
            Object v1_2 = ((com.yunke.aioutbound.view.script.d) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.script.d) p6).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v6_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_1.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            java.util.List v6_2 = p5.getTAG();
            v6_2.getClass();
            com.yunke.lib_common.util.LogUtil.w(v6_2, "加载问题库话术组数据  删除本地来自服务端的数据");
            int v2_2 = com.yunke.module_db.bean.DataSourceEnum.SERVER;
            com.yunke.module_db.manage.ScriptGroupDbManage.INSTANCE.delete(v2_2.getType());
            com.yunke.module_db.manage.ScriptListDbManage.INSTANCE.delete(v2_2.getType());
            com.yunke.module_db.manage.ScriptTagDbManage.INSTANCE.delete(v2_2.getType());
            v0_1.label = 1;
            if (zp1.a.a(v0_1) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        p5.a.postValue(com.yunke.module_db.manage.ScriptGroupDbManage.INSTANCE.query());
        return kotlin.Unit.INSTANCE;
    }

    public final void loadData(android.content.Context p7)
    {
        p7.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new g04(this, 0), 2, 0);
        return;
    }
}

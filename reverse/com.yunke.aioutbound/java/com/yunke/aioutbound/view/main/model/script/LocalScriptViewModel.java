package com.yunke.aioutbound.view.main.model.script;
public final class LocalScriptViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public LocalScriptViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(java.util.ArrayList p5, o p6, v04 p7)
    {
        boolean v0_0 = this.getTAG();
        v0_0.getClass();
        ee.B("查询数据库  话术类型 name=", p6.e(), " ", v0_0);
        StringBuilder v1_0 = 1;
        String v7_2 = com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE.query(p7.a(), 1, 1);
        if ((v7_2 == null) || ((((java.util.Collection) v7_2).isEmpty() ^ 1) != 1)) {
            v1_0 = 0;
        }
        p6.o(v1_0);
        String v4_1 = this.getTAG();
        v4_1.getClass();
        String v7_6 = p6.e();
        boolean v0_2 = p6.k();
        StringBuilder v1_2 = new StringBuilder("查询数据库  话术类型 name=");
        v1_2.append(v7_6);
        v1_2.append("       ");
        v1_2.append(v0_2);
        com.yunke.lib_common.util.LogUtil.i(v4_1, v1_2.toString());
        p5.add(p6);
        return;
    }

    public final void loadData(android.content.Context p7)
    {
        p7.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new oe2(this, 0), 2, 0);
        return;
    }
}

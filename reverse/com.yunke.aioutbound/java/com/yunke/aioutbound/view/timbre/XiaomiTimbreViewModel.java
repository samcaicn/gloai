package com.yunke.aioutbound.view.timbre;
public final class XiaomiTimbreViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public int c;
    public String d;
    public int e;

    public XiaomiTimbreViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.d = "";
        this.c();
        this.e = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final void b(com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel p10, String p11, String p12)
    {
        p10.getClass();
        kotlinx.coroutines.CoroutineScope v0_1 = new com.yunke.module_api.bean.TimbreBean(p11, p12, "", "", "", "", 0, 64, 0);
        v0_1.setCallType(p10.e);
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_xiaomi_voice").postLiveData(v0_1);
        p10.getToastLd().postValue("小蜜音色克隆成功");
        p10.setContext(p10.getContext());
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(p10), kotlinx.coroutines.Dispatchers.getIO(), 0, new s45(p10, 0), 2, 0);
        return;
    }

    public final void c()
    {
        int v0_2 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_text");
        if (v0_2 == 0) {
            v0_2 = "";
        }
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new r45(v0_2, 0), new nt4(this, 2), 0, 0, 0, 0, 0, 124, 0);
        return;
    }

    public final void d(int p7, android.content.Context p8)
    {
        p8.getClass();
        this.e = p7;
        super.loadData(p8);
        this.setContext(this.getContext());
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new s45(this, 0), 2, 0);
        return;
    }
}

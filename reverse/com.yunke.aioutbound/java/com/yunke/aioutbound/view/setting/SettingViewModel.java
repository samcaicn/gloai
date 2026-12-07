package com.yunke.aioutbound.view.setting;
public final class SettingViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public z34 f;
    public final java.util.ArrayList g;

    public SettingViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.g = new java.util.ArrayList();
        return;
    }

    public static final String b(com.yunke.aioutbound.view.setting.SettingViewModel p6, java.util.ArrayList p7)
    {
        p6.getClass();
        String v6_2 = new org.json.JSONArray();
        int v0 = p7.size();
        int v1 = 0;
        while (v1 < v0) {
            String v2_0 = p7.get(v1);
            v1++;
            String v2_1 = ((vl4) v2_0);
            String v3_1 = new org.json.JSONArray();
            org.json.JSONObject v4_2 = ((Iterable) v2_1.c()).iterator();
            while (v4_2.hasNext()) {
                v3_1.put(String.valueOf(((Number) v4_2.next()).intValue()));
            }
            org.json.JSONObject v4_4 = new org.json.JSONObject();
            v4_4.put("weeker", v3_1);
            v4_4.put("startTime", v2_1.b());
            v4_4.put("endTime", v2_1.a());
            v6_2.put(v4_4);
        }
        String v6_3 = v6_2.toString();
        v6_3.getClass();
        return v6_3;
    }

    public static String c(android.content.Context p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "callcenter")) {
            String v1_2 = p1.getString(com.yunke.lib_common.R$string.ai_ambient_sound_office);
            v1_2.getClass();
            return v1_2;
        } else {
            String v1_1 = p1.getString(com.yunke.lib_common.R$string.ai_ambient_sound_callcenter);
            v1_1.getClass();
            return v1_1;
        }
    }

    public final void d(android.content.Context p7)
    {
        p7.getClass();
        this.setContext(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getDefault(), 0, new b54(this, p7, 0), 2, 0);
        return;
    }

    public final void e()
    {
        z34 v0 = this.f;
        if ((v0 != null) && (com.yunke.lib_http.account.AccountManage.INSTANCE.isKangvapour())) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new c54(v0, this, 0), 2, 0);
        }
        return;
    }
}

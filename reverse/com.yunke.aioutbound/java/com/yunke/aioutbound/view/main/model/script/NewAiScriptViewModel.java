package com.yunke.aioutbound.view.main.model.script;
public final class NewAiScriptViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public static final java.util.Set h;
    public f9 a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final java.util.List e;
    public final java.util.List f;
    public final java.util.List g;

    static NewAiScriptViewModel()
    {
        com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel.h = kotlin.collections.SetsKt.setOf(new String[] {"mp3", "wav", "m4a"}));
        return;
    }

    public NewAiScriptViewModel()
    {
        this.a = new f9();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        new androidx.lifecycle.MutableLiveData(Integer.valueOf(0));
        this.e = kotlin.collections.CollectionsKt.listOf(new t9[] {new t9(u9.a, "基础设置"), new t9(u9.b, "开场白设置"), new t9(u9.c, "对话提示词"), new t9(u9.d, "目标知识库")}));
        this.f = kotlin.collections.CollectionsKt.listOf(new s9[] {new s9("crm", "CRM客户信息(在客户列表直接创建外呼)"), new s9("custom", "自定义(API、Excel线索或手动输入场景)")}));
        java.util.List v0_19 = com.yunke.lib_common.BaseApplication.getContext();
        aa v2_8 = v0_19.getString(com.yunke.lib_common.R$string.script_variable_tab_customer);
        v2_8.getClass();
        aa v1_9 = new aa("custom", v2_8, kotlin.collections.CollectionsKt.listOf(new String[] {v0_19.getString(com.yunke.lib_common.R$string.opening_greeting_var_customer_name), v0_19.getString(com.yunke.lib_common.R$string.opening_greeting_var_customer_remark), v0_19.getString(com.yunke.lib_common.R$string.opening_greeting_var_company_name)})));
        String v3_6 = v0_19.getString(com.yunke.lib_common.R$string.script_variable_tab_persona);
        v3_6.getClass();
        String v5_3 = v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_name);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_phone);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_nickname);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_wechat);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_position);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_skills);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_remark1);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_remark2);
        v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_remark3);
        this.g = kotlin.collections.CollectionsKt.listOf(new aa[] {v1_9, new aa("persona", v3_6, kotlin.collections.CollectionsKt.listOf(new String[] {v5_3, v0_19.getString(com.yunke.lib_common.R$string.script_var_persona_remark4)})))}));
        return;
    }

    public final void b(kotlin.jvm.functions.Function1 p2)
    {
        this.a = ((f9) p2.invoke(this.a));
        return;
    }
}

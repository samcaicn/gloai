package com.yunke.helper.ui.materialHome.frag;
public final class HomeIntelligentAssistantFragment$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    public HomeIntelligentAssistantFragment$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p3)
    {
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v3_4;
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v3_1 = p3.getData();
        if (v3_1 == null) {
            v3_4 = 0;
        } else {
            v3_4 = Boolean.valueOf(v3_1.getBooleanExtra("isRefresh", 0));
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_4, Boolean.TRUE)) {
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.E(this.a, 1);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}

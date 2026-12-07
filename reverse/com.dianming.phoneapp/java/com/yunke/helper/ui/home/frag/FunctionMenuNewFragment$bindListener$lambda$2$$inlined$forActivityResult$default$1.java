package com.yunke.helper.ui.home.frag;
public final class FunctionMenuNewFragment$bindListener$lambda$2$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.home.frag.FunctionMenuNewFragment a;

    public FunctionMenuNewFragment$bindListener$lambda$2$$inlined$forActivityResult$default$1(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p3)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment v3_4;
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment v3_1 = p3.getData();
        if (v3_1 == null) {
            v3_4 = 0;
        } else {
            v3_4 = Boolean.valueOf(v3_1.getBooleanExtra("refresh", 0));
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_4, Boolean.TRUE)) {
            com.yunke.helper.ui.home.frag.FunctionMenuNewFragment.o(this.a);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}

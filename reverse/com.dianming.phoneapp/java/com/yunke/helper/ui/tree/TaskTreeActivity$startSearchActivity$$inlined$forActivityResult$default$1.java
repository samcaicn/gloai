package com.yunke.helper.ui.tree;
public final class TaskTreeActivity$startSearchActivity$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.tree.TaskTreeActivity a;

    public TaskTreeActivity$startSearchActivity$$inlined$forActivityResult$default$1(com.yunke.helper.ui.tree.TaskTreeActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p4)
    {
        com.yunke.helper.ui.tree.TaskTreeActivity v4_1 = p4.getData();
        if (v4_1 != null) {
            com.yunke.helper.ui.tree.TaskTreeActivity v4_2 = v4_1.getStringExtra("data");
            if (v4_2 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "it");
                if (v4_2.length() <= 0) {
                    v4_2 = 0;
                }
                if (v4_2 != null) {
                    com.yunke.helper.ui.tree.TaskTreeActivity v4_3 = new com.google.gson.Gson().fromJson(v4_2, new com.yunke.helper.ui.tree.TaskTreeActivity$startSearchActivity$2$2$type$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "Gson().fromJson(json, type)");
                    com.yunke.helper.ui.tree.TaskTreeActivity v4_4 = ((java.util.List) v4_3);
                    if (!v4_4.isEmpty()) {
                        com.yunke.helper.ui.tree.TaskTreeActivity.K(this.a).i();
                        com.yunke.helper.ui.tree.TaskTreeActivity v4_5 = v4_4.iterator();
                        while (v4_5.hasNext()) {
                            com.yunke.helper.ui.tree.TaskTreeActivity.K(this.a).l(1, ((com.yunke.common.net.entity.WxzTreeEntity) v4_5.next()));
                        }
                        this.a.Q();
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}

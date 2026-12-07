package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryGroupSettingActivity$startForActivity$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity a;

    public ScriptLibraryGroupSettingActivity$startForActivity$$inlined$forActivityResult$default$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p10)
    {
        String v1_3;
        String v10_1 = p10.getData();
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v0_1 = "";
        if (v10_1 == null) {
            v1_3 = "";
        } else {
            v1_3 = v10_1.getStringExtra("name");
            if (v1_3 == null) {
            }
        }
        String v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "it?.getStringExtra(\"name\") ?: \"\"");
        if (v10_1 == null) {
            v2_1 = "";
        } else {
            v2_1 = v10_1.getStringExtra("label");
            if (v2_1 == null) {
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "it?.getStringExtra(\"label\") ?: \"\"");
        if (v10_1 != null) {
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v3_4 = v10_1.getStringExtra("id");
            if (v3_4 != null) {
                v0_1 = v3_4;
            }
        }
        String v10_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it?.getStringExtra(\"id\") ?: \"\"");
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v3_6 = 0;
        if (v10_1 == null) {
            v10_3 = 0;
        } else {
            v10_3 = Integer.valueOf(v10_1.getIntExtra("type", 0));
        }
        if ((v10_3 != null) && (v10_3.intValue() == 1)) {
            java.util.Iterator v4_4 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_4 = 0;
            }
            java.util.Iterator v4_5 = v4_4.getData();
            if ((v4_5 == null) || (!v4_5.isEmpty())) {
                java.util.Iterator v4_6 = v4_5.iterator();
                while (v4_6.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.ScriptGroupNameEntity) v4_6.next()).getName(), v1_3)) {
                        com.yunke.common.util.a.b(this.a, "该分组重复");
                        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v3_1 = new StringBuilder();
                        v3_1.append("name: ");
                        v3_1.append(v1_3);
                        v3_1.append("  label:");
                        v3_1.append(v2_1);
                        v3_1.append("  type:");
                        v3_1.append(v10_3);
                        com.yunke.util.LogUtils.a.c(v3_1.toString());
                        return;
                    }
                }
            }
            com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.L(this.a).f(v0_1, v1_3);
            java.util.Iterator v4_10 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
            if (v4_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_10 = 0;
            }
            java.util.Iterator v4_12 = v4_10.getData().iterator();
            while (v4_12.hasNext()) {
                com.yunke.common.net.entity.ScriptGroupNameEntity v6_8 = ((com.yunke.common.net.entity.ScriptGroupNameEntity) v4_12.next());
                if (v6_8.getId() == Integer.parseInt(v0_1)) {
                    v6_8.setName(v1_3);
                }
            }
            com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v0_4 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
            if (v0_4 != null) {
                v3_6 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3_6.notifyDataSetChanged();
        }
        v3_1 = new StringBuilder();
        v3_1.append("name: ");
        v3_1.append(v1_3);
        v3_1.append("  label:");
        v3_1.append(v2_1);
        v3_1.append("  type:");
        v3_1.append(v10_3);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}

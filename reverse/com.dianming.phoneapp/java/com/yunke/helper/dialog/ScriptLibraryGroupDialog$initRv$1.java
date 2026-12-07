package com.yunke.helper.dialog;
public final class ScriptLibraryGroupDialog$initRv$1 extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    final synthetic com.yunke.helper.dialog.ScriptLibraryGroupDialog a;

    ScriptLibraryGroupDialog$initRv$1(com.yunke.helper.dialog.ScriptLibraryGroupDialog p1)
    {
        this.a = p1;
        return;
    }

    public int getSpanSize(int p3)
    {
        int v0_1 = com.yunke.helper.dialog.ScriptLibraryGroupDialog.a0(this.a);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        int v3_2 = v0_1.getItemViewType(p3);
        if ((v3_2 == 3) || (v3_2 == 4)) {
            return 1;
        } else {
            return 3;
        }
    }
}

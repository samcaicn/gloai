package com.yunke.module_base.util;
public final class ToastUtils {
    public static final com.yunke.module_base.util.ToastUtils INSTANCE;

    static ToastUtils()
    {
        com.yunke.module_base.util.ToastUtils.INSTANCE = new com.yunke.module_base.util.ToastUtils();
        return;
    }

    private ToastUtils()
    {
        return;
    }

    public final void show(android.content.Context p4, String p5)
    {
        if ((p4 != 0) && ((p5 != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "")))) {
            android.widget.Toast v3_2 = new android.widget.Toast;
            v3_2(p4);
            v3_2.setDuration(0);
            android.view.View v1_1 = android.view.View.inflate(p4, com.yunke.module_base.R$layout.view_toast, 0);
            ((android.widget.TextView) v1_1.findViewById(com.yunke.module_base.R$id.toast_tv)).setText(p5);
            v3_2.setView(v1_1);
            v3_2.setGravity(17, 0, com.yunke.lib_common.util.DisplayUtil.dip2px(p4, 1112014848));
            v3_2.show();
        }
        return;
    }
}

package com.yunke.lib_common.util;
public final class ToastUtils {
    public static final com.yunke.lib_common.util.ToastUtils INSTANCE;
    private static final android.os.Handler mainHandler;

    static ToastUtils()
    {
        com.yunke.lib_common.util.ToastUtils.INSTANCE = new com.yunke.lib_common.util.ToastUtils();
        com.yunke.lib_common.util.ToastUtils.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private ToastUtils()
    {
        return;
    }

    public static synthetic void a(android.content.Context p0, String p1, boolean p2)
    {
        com.yunke.lib_common.util.ToastUtils.show$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic void show$default(com.yunke.lib_common.util.ToastUtils p0, android.content.Context p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.show(p1, p2, p3);
        return;
    }

    private static final void show$lambda$0(android.content.Context p1, String p2, boolean p3)
    {
        com.yunke.lib_common.util.ToastUtils.INSTANCE.showInternal(p1, p2, p3);
        return;
    }

    private final void showInternal(android.content.Context p2, String p3, boolean p4)
    {
        this = new android.widget.Toast;
        this(p2);
        this.setDuration((p4 ^ 1));
        int v4_4 = android.view.View.inflate(p2, com.yunke.lib_common.R$layout.view_toast, 0);
        ((android.widget.TextView) v4_4.findViewById(com.yunke.lib_common.R$id.toast_tv)).setText(p3);
        this.setView(v4_4);
        this.setGravity(17, 0, com.yunke.lib_common.util.DisplayUtil.dip2px(p2, 1112014848));
        this.show();
        return;
    }

    public final void show(android.content.Context p3, String p4, boolean p5)
    {
        if ((p3 != null) && ((p4 != null) && (p4.length() != 0))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                com.yunke.lib_common.util.ToastUtils.mainHandler.post(new vu(p5, p4, 3, p3));
            } else {
                this.showInternal(p3, p4, p5);
                return;
            }
        }
        return;
    }
}

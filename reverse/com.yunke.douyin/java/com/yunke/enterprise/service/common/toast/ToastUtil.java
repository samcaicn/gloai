package com.yunke.enterprise.service.common.toast;
public class ToastUtil {

    public ToastUtil()
    {
        return;
    }

    public static void showToast(int p2)
    {
        com.yunke.enterprise.service.common.toast.ToastUtil.showToast(com.yunke.enterprise.service.common.AppEnv.getContext(), p2, 0);
        return;
    }

    public static void showToast(android.content.Context p1, int p2)
    {
        com.yunke.enterprise.service.common.toast.ToastUtil.showToast(p1, p1.getString(p2), 0);
        return;
    }

    public static void showToast(android.content.Context p0, int p1, int p2)
    {
        com.yunke.enterprise.service.common.toast.ToastUtil.showToast(p0, p0.getString(p1), p2);
        return;
    }

    public static void showToast(android.content.Context p1, String p2)
    {
        com.yunke.enterprise.service.common.toast.ToastUtil.showToast(p1, p2, 0);
        return;
    }

    public static void showToast(android.content.Context p2, String p3, int p4)
    {
        if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
            com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.toast.ToastUtil$1(p2, p3, p4));
            return;
        } else {
            android.widget.Toast.makeText(p2, p3, 0).show();
            return;
        }
    }

    public static void showToast(String p2)
    {
        android.util.Log.e("", p2);
        com.yunke.enterprise.service.common.toast.ToastUtil.showToast(com.yunke.enterprise.service.common.AppEnv.getContext(), p2, 0);
        return;
    }
}

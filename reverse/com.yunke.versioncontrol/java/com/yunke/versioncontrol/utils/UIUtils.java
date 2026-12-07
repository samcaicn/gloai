package com.yunke.versioncontrol.utils;
public class UIUtils {
    public static android.app.Dialog dialog;

    public UIUtils()
    {
        return;
    }

    public static int dip2px(float p4)
    {
        return ((int) (((double) (com.yunke.versioncontrol.utils.UIUtils.getContext().getResources().getDisplayMetrics().density * p4)) + 4602678819172646912));
    }

    public static int getColor(int p1)
    {
        return com.yunke.versioncontrol.utils.UIUtils.getContext().getResources().getColor(p1);
    }

    public static android.content.res.ColorStateList getColorStateList(int p1)
    {
        return com.yunke.versioncontrol.utils.UIUtils.getContext().getResources().getColorStateList(p1);
    }

    public static declared_synchronized android.content.Context getContext()
    {
        return com.yunke.versioncontrol.VersionApp.getContext();
    }

    public static int getDimen(int p1)
    {
        return com.yunke.versioncontrol.utils.UIUtils.getContext().getResources().getDimensionPixelSize(p1);
    }

    public static android.graphics.drawable.Drawable getDrawable(int p1)
    {
        return com.yunke.versioncontrol.utils.UIUtils.getContext().getResources().getDrawable(p1);
    }

    public static android.os.Handler getHandler()
    {
        return com.yunke.versioncontrol.VersionApp.getHandler();
    }

    public static int getMainThreadId()
    {
        return com.yunke.versioncontrol.VersionApp.getMainThreadId();
    }

    public static String[] getStringArray(int p1)
    {
        return com.yunke.versioncontrol.utils.UIUtils.getContext().getResources().getStringArray(p1);
    }

    public static android.view.View inflate(int p2)
    {
        return android.view.View.inflate(com.yunke.versioncontrol.utils.UIUtils.getContext(), p2, 0);
    }

    public static boolean isRunOnUiThread()
    {
        if (com.yunke.versioncontrol.utils.UIUtils.getMainThreadId() != android.os.Process.myTid()) {
            return 0;
        } else {
            return 1;
        }
    }

    public static float px2dip(float p1)
    {
        return (p1 / com.yunke.versioncontrol.utils.UIUtils.getContext().getResources().getDisplayMetrics().density);
    }

    public static void runOnUiThread(Runnable p1)
    {
        if (!com.yunke.versioncontrol.utils.UIUtils.isRunOnUiThread()) {
            com.yunke.versioncontrol.utils.UIUtils.getHandler().post(p1);
            return;
        } else {
            p1.run();
            return;
        }
    }

    public static declared_synchronized void setListViewHeightBasedOnChildren(android.widget.ListView p6, android.app.Activity p7)
    {
        int v2_0 = p6.getAdapter();
        if (v2_0 != 0) {
            int v4_2 = new StringBuilder("adapter count:");
            v4_2.append(v2_0.getCount());
            com.elvishew.xlog.XLog$Log.d("adapter", v4_2.toString());
            if (v2_0.getCount() != 0) {
                int v7_4 = android.view.View$MeasureSpec.makeMeasureSpec(p7.getWindowManager().getDefaultDisplay().getWidth(), -2147483648);
                int v3_0 = 0;
                int v4_0 = 0;
                while (v3_0 < v2_0.getCount()) {
                    int v5_2 = v2_0.getView(v3_0, 0, p6);
                    v5_2.measure(v7_4, 0);
                    v4_0 += v5_2.getMeasuredHeight();
                    v3_0++;
                }
                int v7_8 = ((p6.getPaddingTop() + p6.getPaddingBottom()) + (((v2_0.getCount() - 1) * p6.getDividerHeight()) + v4_0));
                android.view.ViewGroup$LayoutParams v0_9 = p6.getLayoutParams();
                v0_9.height = (v7_8 + com.yunke.versioncontrol.utils.UIUtils.dip2px(1092616192));
                p6.setLayoutParams(v0_9);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public static void showSystemNotificationDialog(android.app.Activity p8)
    {
        com.yunke.versioncontrol.utils.UIUtils$2 v0_0 = com.yunke.versioncontrol.utils.UIUtils.dialog;
        if (v0_0 != null) {
            v0_0.dismiss();
        }
        com.yunke.versioncontrol.utils.UIUtils$2 v0_3 = new android.app.Dialog(p8);
        com.yunke.versioncontrol.utils.UIUtils.dialog = v0_3;
        v0_3.requestWindowFeature(1);
        com.yunke.versioncontrol.utils.UIUtils$2 v0_1 = android.view.LayoutInflater.from(p8).inflate(2131427382, 0);
        com.yunke.versioncontrol.utils.UIUtils.dialog.setContentView(v0_1);
        com.yunke.versioncontrol.utils.UIUtils$1 v2_3 = com.yunke.versioncontrol.utils.UIUtils.dialog.getWindow();
        if (v2_3 != null) {
            v2_3.setBackgroundDrawableResource(17170445);
        }
        if (v2_3 != null) {
            android.view.WindowManager$LayoutParams v3_2 = v2_3.getAttributes();
            v3_2.width = ((int) (((double) p8.getResources().getDisplayMetrics().widthPixels) * 4605831338911806259));
            v2_3.setAttributes(v3_2);
        }
        ((android.widget.TextView) v0_1.findViewById(2131230827)).setOnClickListener(new com.yunke.versioncontrol.utils.UIUtils$1());
        ((android.widget.TextView) v0_1.findViewById(2131230833)).setOnClickListener(new com.yunke.versioncontrol.utils.UIUtils$2());
        com.yunke.versioncontrol.utils.UIUtils.dialog.setCancelable(1);
        com.yunke.versioncontrol.utils.UIUtils.dialog.setCanceledOnTouchOutside(1);
        com.yunke.versioncontrol.utils.UIUtils.dialog.show();
        return;
    }
}

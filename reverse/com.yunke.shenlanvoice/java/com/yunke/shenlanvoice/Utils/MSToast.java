package com.yunke.shenlanvoice.Utils;
public class MSToast {

    public MSToast()
    {
        return;
    }

    static synthetic void lambda$show$0(String p2)
    {
        com.hjq.toast.ToastParams v0_1 = new com.hjq.toast.ToastParams();
        if (android.text.TextUtils.isEmpty(p2)) {
            p2 = "加载失败,<br>请稍后再试！";
        }
        v0_1.text = android.text.Html.fromHtml(p2);
        v0_1.style = new com.hjq.toast.style.BlackToastStyle();
        com.hjq.toast.Toaster.show(v0_1);
        return;
    }

    static synthetic void lambda$showBottom$1(String p2)
    {
        com.hjq.toast.ToastParams v0_1 = new com.hjq.toast.ToastParams();
        if (android.text.TextUtils.isEmpty(p2)) {
            p2 = "加载失败,<br>请稍后再试！";
        }
        v0_1.text = android.text.Html.fromHtml(p2);
        v0_1.style = new com.hjq.toast.style.BlackToastStyle();
        com.hjq.toast.Toaster.setGravity(80);
        com.hjq.toast.Toaster.show(v0_1);
        return;
    }

    public static void show(android.content.Context p0, String p1)
    {
        if ((p0) && (!android.text.TextUtils.isEmpty(p1))) {
            com.yunke.shenlanvoice.Utils.MSToast.showCenter(p1);
        }
        return;
    }

    public static void show(android.view.View p0, String p1)
    {
        com.yunke.shenlanvoice.Utils.MSToast.showCenter(p1);
        return;
    }

    public static void show(String p2)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.shenlanvoice.Utils.MSToast$$ExternalSyntheticLambda0(p2));
        return;
    }

    public static void showBottom(String p2)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.shenlanvoice.Utils.MSToast$$ExternalSyntheticLambda1(p2));
        return;
    }

    public static void showCenter(String p0)
    {
        com.yunke.shenlanvoice.Utils.MSToast.show(p0);
        return;
    }
}

package com.yunke.helper.ui.scheme;
public final class ShareBridgeActivity$popupMonitoringRunnable implements java.lang.Runnable {
    private final java.util.ArrayList a;
    final synthetic com.yunke.helper.ui.scheme.ShareBridgeActivity b;

    public ShareBridgeActivity$popupMonitoringRunnable(com.yunke.helper.ui.scheme.ShareBridgeActivity p19)
    {
        this.b = p19;
        com.yunke.helper.ui.scheme.ShareBridgeActivity$popupMonitoringRunnable v0_1 = ;
java.util.ArrayList v1_8 = new kotlin.Pair("我知道了", "text");
        new kotlin.Pair("下次再说", "text");
        new kotlin.Pair("以后再说", "text");
        new kotlin.Pair("仅在使用中允许", "desc");
        new kotlin.Pair("仅在使用中允许", "text");
        new kotlin.Pair("始终允许", "text");
        kotlin.Pair v9_2 = new kotlin.Pair("打开", "text");
        new kotlin.Pair("允许", "text");
        kotlin.Pair v11_1 = v9_2;
        new kotlin.Pair("好的", "text");
        new kotlin.Pair("忽略", "text");
        kotlin.Pair v13_1 = v11_1;
        new kotlin.Pair("同意并使用", "text");
        new kotlin.Pair("暂时不要", "text");
        kotlin.Pair v15_1 = v13_1;
        kotlin.Pair v19_1 = v1_8;
        new kotlin.Pair("同意", "text");
        new kotlin.Pair("同意授权", "text");
        kotlin.Pair v17 = v15_1;
        new kotlin.Pair("同意授权", "text");
        kotlin.Pair v7 = v17;
        v0_1.a = kotlin.collections.CollectionsKt.arrayListOf(new kotlin.Pair[] {v19_1, new kotlin.Pair("同意授权", "desc")}));
        return;
    }

    public final java.util.ArrayList a()
    {
        return this.a;
    }

    public void run()
    {
        do {
            java.util.Iterator v0_1 = this.a.iterator();
            if (v0_1.hasNext()) {
                break;
            }
        } while(v0_1.hasNext());
        com.yunke.rpa.uni.UiObject v1_10 = ((kotlin.Pair) v0_1.next());
        if (!android.text.TextUtils.equals(((CharSequence) v1_10.getSecond()), "text")) {
            com.yunke.rpa.uni.UiObject v1_3 = com.yunke.rpa.api.By.a.z(((String) v1_10.getFirst())).P(10);
            if (v1_3 != null) {
                v1_3.s();
                while (!v0_1.hasNext()) {
                }
            }
        } else {
            com.yunke.rpa.uni.UiObject v1_7 = com.yunke.rpa.api.By.a.R0(((String) v1_10.getFirst())).P(10);
            if (v1_7 != null) {
                v1_7.s();
            }
        }
    }
}

package com.yunke.helper.ui.wxWindows;
public final class ShenLanWebViewActivity$AndroidInterface {
    public static final int b = 8;
    private final com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity a;

    static ShenLanWebViewActivity$AndroidInterface()
    {
        return;
    }

    public ShenLanWebViewActivity$AndroidInterface(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.a = p2;
        return;
    }

    public final com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity a()
    {
        return this.a;
    }

    public final void callAppFunction(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "jsonData");
        boolean v3_7 = new StringBuilder();
        v3_7.append("js返回的数据展示 ==== ");
        v3_7.append(p9);
        com.yunke.util.j.d(v3_7.toString());
        try {
            boolean v3_2 = new org.json.JSONObject(p9);
            String v9_1 = v3_2.optString("callbackFn");
            String v4_1 = v3_2.optString("fnName");
            boolean v3_3 = v3_2.optJSONObject("params");
        } catch (String v9_2) {
            String v9_3 = v9_2.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("----解析失败--");
            v1_2.append(v9_3);
            com.yunke.util.LogUtils.a.c(v1_2.toString());
            return;
        }
        if (!android.text.TextUtils.equals("shareMaterial", v4_1)) {
            return;
        } else {
            String v4_3 = v3_3.optString("shareType");
            String v5_2 = v3_3.optString("content");
            boolean v3_5 = v3_3.optBoolean("isAccessibility", 0);
            com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity v6_2 = new StringBuilder();
            v6_2.append("---shareType--");
            v6_2.append(v4_3);
            v6_2.append("---content--");
            v6_2.append(v5_2);
            v6_2.append("---isAccessibility--");
            v6_2.append(v3_5);
            com.yunke.util.j.d(v6_2.toString());
            com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity v6_4 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "shareType");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "content");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "callbackFn");
            v6_4.S(v4_3, v5_2, v3_5, v9_1);
            return;
        }
    }

    public final String getWorkPhone()
    {
        if (!com.yunke.common.utils.y.u(this.a)) {
            return "0";
        } else {
            return "1";
        }
    }
}

package com.yunke.rpa.business.scripts.tiktok;
final class TiktokListener$onAccessibilityEvent$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.rpa.business.scripts.tiktok.c this$0;

    public TiktokListener$onAccessibilityEvent$1(com.yunke.rpa.business.scripts.tiktok.c p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        if (com.yunke.api.live.d.a.a()) {
            long v0_5 = com.yunke.rpa.util.By.a.c("androidx.recyclerview.widget.RecyclerView").L(1).C(0).c(0, 500, ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue()).s(800);
            if (v0_5 != 0) {
                java.util.ArrayList v3_6 = new java.util.ArrayList();
                int v4_0 = (v0_5.getChildCount() - 1);
                while (-1 < v4_0) {
                    String v5_10 = v0_5.child(v4_0);
                    if ((v5_10 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v5_10.className(), "android.view.ViewGroup"))) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_10, "uiObject");
                        com.yunke.rpa.model.TikTokBarrageInfo v7_2 = new com.yunke.rpa.model.TikTokBarrageInfo(0, 0, 0, 7, 0);
                        if (v5_10.getChildCount() > 0) {
                            String v5_11 = v5_10.find(com.yunke.rpa.util.By.a.c("TextView"));
                            if ((v5_11 != null) && (v5_11.size() == 2)) {
                                v7_2.setBarrage(kotlin.text.StringsKt__StringsKt.m0(((com.yunke.rpa.model.UiObject) v5_11.get(0)).text(), "￼ "));
                                v7_2.setMsg(kotlin.text.StringsKt__StringsKt.m0(((com.yunke.rpa.model.UiObject) v5_11.get(0)).text(), "￼ "));
                                v7_2.setName(kotlin.text.StringsKt__StringsKt.m0(((com.yunke.rpa.model.UiObject) v5_11.get(1)).text(), "￼ "));
                            }
                        }
                        if (((!kotlin.jvm.internal.Intrinsics.areEqual(v7_2.getName(), "Go")) && (!android.text.TextUtils.isEmpty(v7_2.getName()))) || (!android.text.TextUtils.isEmpty(v7_2.getMsg()))) {
                            v3_6.add(v7_2);
                        }
                    }
                    v4_0--;
                }
                com.yunke.rpa.business.scripts.tiktok.b.e(v3_6);
            }
        }
        String v13_1 = this.this$0;
        com.yunke.rpa.business.scripts.tiktok.b.c(v13_1.a, v13_1.b);
        return;
    }
}

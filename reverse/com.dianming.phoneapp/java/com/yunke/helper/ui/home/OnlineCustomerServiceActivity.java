package com.yunke.helper.ui.home;
public final class OnlineCustomerServiceActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int h = 8;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private android.view.View$OnClickListener g;

    static OnlineCustomerServiceActivity()
    {
        return;
    }

    public OnlineCustomerServiceActivity()
    {
        this.g = new com.yunke.helper.ui.home.n(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.home.OnlineCustomerServiceActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.OnlineCustomerServiceActivity.L(p0, p1);
        return;
    }

    private final void K(String p4, String p5)
    {
        com.yunke.helper.ui.home.OnlineCustomerServiceActivity$download$1 v1_5;
        com.yunke.helper.ui.home.OnlineCustomerServiceActivity$download$1 v1_4 = this.getExternalCacheDir();
        if (v1_4 == null) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.getPath();
        }
        java.io.File v0_1 = new java.io.File(v1_5, "QRCode");
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        com.yunke.common.net.d.with().downloadFile(p4).enqueue(new com.yunke.helper.ui.home.OnlineCustomerServiceActivity$download$1(v0_1, p5, this));
        return;
    }

    private static final void L(com.yunke.helper.ui.home.OnlineCustomerServiceActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        switch (p4.getId()) {
            case 2131363471:
                String v0_3 = p3.a;
                String v1_1 = new StringBuilder();
                v1_1.append("tel:");
                v1_1.append(v0_3);
                p3.startActivity(new android.content.Intent("android.intent.action.DIAL", android.net.Uri.parse(v1_1.toString())));
                return;
            case 2131365819:
                String v4_5 = p3.b;
                if ((v4_5 != null) && (!android.text.TextUtils.isEmpty(v4_5))) {
                    String v4_7 = p3.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
                    p3 = p3.K(v4_7, "CustomerServiceQRCode.png");
                }
                String v4_9 = p3.d;
                if ((v4_9 == null) || (android.text.TextUtils.isEmpty(v4_9))) {
                } else {
                    String v4_11 = p3.d;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_11);
                    p3.M(v4_11);
                }
                break;
            case 2131365820:
                String v4_13 = p3.c;
                if ((v4_13 != null) && (!android.text.TextUtils.isEmpty(v4_13))) {
                    String v4_1 = p3.c;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                    p3 = p3.K(v4_1, "QImage.png");
                }
                String v4_2 = p3.e;
                if ((v4_2 == null) || (android.text.TextUtils.isEmpty(v4_2))) {
                } else {
                    String v4_4 = p3.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
                    p3.M(v4_4);
                    return;
                }
            default:
        }
        return;
    }

    private final void N(String p2, android.widget.ImageView p3)
    {
        com.bumptech.glide.b.I(this).O(com.yunke.common.utils.o.e(p2)).p1(p3);
        return;
    }

    public final void M(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        android.content.ClipboardManager v0_2 = this.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((android.content.ClipboardManager) v0_2).setPrimaryClip(android.content.ClipData.newPlainText(com.blankj.utilcode.util.h.l(), p3));
        return;
    }

    protected void initView()
    {
        return;
    }

    protected void onResume()
    {
        super.onResume();
        com.yunke.common.net.d.witchNewWxz().K2().enqueue(new com.yunke.helper.ui.home.OnlineCustomerServiceActivity$onResume$1());
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558623;
    }
}

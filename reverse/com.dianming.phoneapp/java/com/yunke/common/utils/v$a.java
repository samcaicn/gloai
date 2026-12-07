package com.yunke.common.utils;
 class v$a extends android.text.style.ClickableSpan {
    private int a;
    private int b;
    private String c;
    private String d;

    v$a(String p1, String p2)
    {
        this.d = p1;
        this.c = p2;
        return;
    }

    static bridge synthetic int a(com.yunke.common.utils.v$a p0)
    {
        return p0.b;
    }

    static bridge synthetic int b(com.yunke.common.utils.v$a p0)
    {
        return p0.a;
    }

    public String c()
    {
        return this.d;
    }

    public void d(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        try {
            if (!android.text.TextUtils.isEmpty(this.c)) {
                if (android.text.TextUtils.isEmpty(android.net.Uri.parse(this.c).getScheme())) {
                    String v2_3 = new StringBuilder();
                    v2_3.append("http://");
                    v2_3.append(this.c);
                    this.c = v2_3.toString();
                }
            } else {
            }
        } catch (Exception) {
        }
        return;
    }

    public void updateDrawState(android.text.TextPaint p2)
    {
        super.updateDrawState(p2);
        p2.setUnderlineText(1);
        return;
    }
}

package com.yunke.view.verificationEditView;
public final enum class VerificationCodeView$c extends java.lang.Enum {
    public static final enum com.yunke.view.verificationEditView.VerificationCodeView$c a;
    public static final enum com.yunke.view.verificationEditView.VerificationCodeView$c b;
    public static final enum com.yunke.view.verificationEditView.VerificationCodeView$c c;
    public static final enum com.yunke.view.verificationEditView.VerificationCodeView$c d;
    private static final synthetic com.yunke.view.verificationEditView.VerificationCodeView$c[] e;

    static VerificationCodeView$c()
    {
        com.yunke.view.verificationEditView.VerificationCodeView$c.a = new com.yunke.view.verificationEditView.VerificationCodeView$c("NUMBER", 0);
        com.yunke.view.verificationEditView.VerificationCodeView$c.b = new com.yunke.view.verificationEditView.VerificationCodeView$c("NUMBERPASSWORD", 1);
        com.yunke.view.verificationEditView.VerificationCodeView$c.c = new com.yunke.view.verificationEditView.VerificationCodeView$c("TEXT", 2);
        com.yunke.view.verificationEditView.VerificationCodeView$c.d = new com.yunke.view.verificationEditView.VerificationCodeView$c("TEXTPASSWORD", 3);
        com.yunke.view.verificationEditView.VerificationCodeView$c.e = com.yunke.view.verificationEditView.VerificationCodeView$c.a();
        return;
    }

    private VerificationCodeView$c(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static synthetic com.yunke.view.verificationEditView.VerificationCodeView$c[] a()
    {
        return new com.yunke.view.verificationEditView.VerificationCodeView$c[] {com.yunke.view.verificationEditView.VerificationCodeView$c.a, com.yunke.view.verificationEditView.VerificationCodeView$c.b, com.yunke.view.verificationEditView.VerificationCodeView$c.c, com.yunke.view.verificationEditView.VerificationCodeView$c.d});
    }

    public static com.yunke.view.verificationEditView.VerificationCodeView$c valueOf(String p1)
    {
        return ((com.yunke.view.verificationEditView.VerificationCodeView$c) Enum.valueOf(com.yunke.view.verificationEditView.VerificationCodeView$c, p1));
    }

    public static com.yunke.view.verificationEditView.VerificationCodeView$c[] values()
    {
        return ((com.yunke.view.verificationEditView.VerificationCodeView$c[]) com.yunke.view.verificationEditView.VerificationCodeView$c.e.clone());
    }
}

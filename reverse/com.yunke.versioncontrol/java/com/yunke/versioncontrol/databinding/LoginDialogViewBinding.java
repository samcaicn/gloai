package com.yunke.versioncontrol.databinding;
public final class LoginDialogViewBinding {
    public final android.widget.Button dialogCancel;
    public final android.widget.LinearLayout dialogCancelThree;
    public final android.widget.Button dialogConfirm;
    public final android.widget.LinearLayout dialogConfirmThree;
    public final android.widget.TextView dialogContent;
    public final android.widget.TextView dialogTitle;
    public final android.widget.TextView dialogTitleThree;
    public final android.widget.LinearLayout llOne;
    public final android.widget.LinearLayout llThreeButton;
    public final android.widget.LinearLayout oneButton;
    private final android.widget.LinearLayout rootView;
    public final android.widget.LinearLayout twoButton;
    public final android.widget.Button updateVersion;

    private LoginDialogViewBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.LinearLayout p3, android.widget.Button p4, android.widget.LinearLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.LinearLayout p9, android.widget.LinearLayout p10, android.widget.LinearLayout p11, android.widget.LinearLayout p12, android.widget.Button p13)
    {
        this.rootView = p1;
        this.dialogCancel = p2;
        this.dialogCancelThree = p3;
        this.dialogConfirm = p4;
        this.dialogConfirmThree = p5;
        this.dialogContent = p6;
        this.dialogTitle = p7;
        this.dialogTitleThree = p8;
        this.llOne = p9;
        this.llThreeButton = p10;
        this.oneButton = p11;
        this.twoButton = p12;
        this.updateVersion = p13;
        return;
    }

    public static com.yunke.versioncontrol.databinding.LoginDialogViewBinding bind(android.view.View p17)
    {
        int v1_0 = 2131230898;
        android.widget.Button v5_1 = ((android.widget.Button) o2.i.e(p17, 2131230898));
        if (v5_1 != null) {
            v1_0 = 2131230899;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) o2.i.e(p17, 2131230899));
            if (v6_1 != null) {
                v1_0 = 2131230900;
                android.widget.Button v7_1 = ((android.widget.Button) o2.i.e(p17, 2131230900));
                if (v7_1 != null) {
                    v1_0 = 2131230901;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) o2.i.e(p17, 2131230901));
                    if (v8_1 != null) {
                        v1_0 = 2131230902;
                        android.widget.TextView v9_1 = ((android.widget.TextView) o2.i.e(p17, 2131230902));
                        if (v9_1 != null) {
                            v1_0 = 2131230903;
                            android.widget.TextView v10_1 = ((android.widget.TextView) o2.i.e(p17, 2131230903));
                            if (v10_1 != null) {
                                v1_0 = 2131230904;
                                android.widget.TextView v11_1 = ((android.widget.TextView) o2.i.e(p17, 2131230904));
                                if (v11_1 != null) {
                                    v1_0 = 2131231035;
                                    android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) o2.i.e(p17, 2131231035));
                                    if (v12_1 != null) {
                                        v1_0 = 2131231037;
                                        android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) o2.i.e(p17, 2131231037));
                                        if (v13_1 != null) {
                                            v1_0 = 2131231098;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) o2.i.e(p17, 2131231098));
                                            if (v14_1 != null) {
                                                v1_0 = 2131231343;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) o2.i.e(p17, 2131231343));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131231349;
                                                    android.widget.Button v16_1 = ((android.widget.Button) o2.i.e(p17, 2131231349));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.versioncontrol.databinding.LoginDialogViewBinding(((android.widget.LinearLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.versioncontrol.databinding.LoginDialogViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.LoginDialogViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.LoginDialogViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.LoginDialogViewBinding v2_1 = p2.inflate(2131427400, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.LoginDialogViewBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}

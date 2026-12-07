package com.yunke.versioncontrol.databinding;
public final class HisListItemBinding {
    public final android.widget.TextView companyCodeTv;
    public final android.widget.TableLayout dashboardListItemTableLayout;
    public final android.widget.TextView failCountTv;
    public final android.widget.TextView msgTotalTv;
    public final android.widget.TextView nowTimeTv;
    public final android.widget.TextView progressTv;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView startEndTv;
    public final android.widget.TextView userIdTv;

    private HisListItemBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TableLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.companyCodeTv = p2;
        this.dashboardListItemTableLayout = p3;
        this.failCountTv = p4;
        this.msgTotalTv = p5;
        this.nowTimeTv = p6;
        this.progressTv = p7;
        this.startEndTv = p8;
        this.userIdTv = p9;
        return;
    }

    public static com.yunke.versioncontrol.databinding.HisListItemBinding bind(android.view.View p12)
    {
        int v0_0 = 2131230869;
        android.widget.TextView v4_1 = ((android.widget.TextView) o2.i.e(p12, 2131230869));
        if (v4_1 != null) {
            v0_0 = 2131230883;
            android.widget.TableLayout v5_0 = ((android.widget.TableLayout) o2.i.e(p12, 2131230883));
            if (v5_0 != null) {
                v0_0 = 2131230938;
                android.widget.TextView v6_1 = ((android.widget.TextView) o2.i.e(p12, 2131230938));
                if (v6_1 != null) {
                    v0_0 = 2131231056;
                    android.widget.TextView v7_1 = ((android.widget.TextView) o2.i.e(p12, 2131231056));
                    if (v7_1 != null) {
                        v0_0 = 2131231094;
                        android.widget.TextView v8_1 = ((android.widget.TextView) o2.i.e(p12, 2131231094));
                        if (v8_1 != null) {
                            v0_0 = 2131231120;
                            android.widget.TextView v9_1 = ((android.widget.TextView) o2.i.e(p12, 2131231120));
                            if (v9_1 != null) {
                                v0_0 = 2131231219;
                                android.widget.TextView v10_1 = ((android.widget.TextView) o2.i.e(p12, 2131231219));
                                if (v10_1 != null) {
                                    v0_0 = 2131231351;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) o2.i.e(p12, 2131231351));
                                    if (v11_1 != null) {
                                        return new com.yunke.versioncontrol.databinding.HisListItemBinding(((android.widget.LinearLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.HisListItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.HisListItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.HisListItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.HisListItemBinding v2_1 = p2.inflate(2131427388, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.HisListItemBinding.bind(v2_1);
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

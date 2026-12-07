package com.yunke.versioncontrol.databinding;
public final class HisHeaderBinding {
    public final android.widget.TableRow dashboardListHeaderRow;
    private final android.widget.LinearLayout rootView;

    private HisHeaderBinding(android.widget.LinearLayout p1, android.widget.TableRow p2)
    {
        this.rootView = p1;
        this.dashboardListHeaderRow = p2;
        return;
    }

    public static com.yunke.versioncontrol.databinding.HisHeaderBinding bind(android.view.View p2)
    {
        String v1_2 = ((android.widget.TableRow) o2.i.e(p2, 2131230882));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131230882)));
        } else {
            return new com.yunke.versioncontrol.databinding.HisHeaderBinding(((android.widget.LinearLayout) p2), v1_2);
        }
    }

    public static com.yunke.versioncontrol.databinding.HisHeaderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.HisHeaderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.HisHeaderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.HisHeaderBinding v2_1 = p2.inflate(2131427387, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.HisHeaderBinding.bind(v2_1);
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

package com.yunke.versioncontrol.databinding;
public final class FileExplorerListBinding {
    public final android.widget.ScrollView dropdownNavigation;
    public final android.widget.LinearLayout dropdownNavigationList;
    public final android.widget.TextView emptyFile;
    public final android.widget.LinearLayout emptyView;
    public final android.widget.LinearLayout fileBrowseFrame;
    public final android.widget.ListView filePathList;
    private final android.widget.LinearLayout rootView;

    private FileExplorerListBinding(android.widget.LinearLayout p1, android.widget.ScrollView p2, android.widget.LinearLayout p3, android.widget.TextView p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.ListView p7)
    {
        this.rootView = p1;
        this.dropdownNavigation = p2;
        this.dropdownNavigationList = p3;
        this.emptyFile = p4;
        this.emptyView = p5;
        this.fileBrowseFrame = p6;
        this.filePathList = p7;
        return;
    }

    public static com.yunke.versioncontrol.databinding.FileExplorerListBinding bind(android.view.View p10)
    {
        int v0_0 = 2131230920;
        android.widget.ScrollView v4_1 = ((android.widget.ScrollView) o2.i.e(p10, 2131230920));
        if (v4_1 != null) {
            v0_0 = 2131230921;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) o2.i.e(p10, 2131230921));
            if (v5_0 != null) {
                v0_0 = 2131230928;
                android.widget.TextView v6_1 = ((android.widget.TextView) o2.i.e(p10, 2131230928));
                if (v6_1 != null) {
                    v0_0 = 2131230929;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) o2.i.e(p10, 2131230929));
                    if (v7_1 != null) {
                        v0_0 = 2131230947;
                        android.widget.ListView v9_1 = ((android.widget.ListView) o2.i.e(p10, 2131230947));
                        if (v9_1 != null) {
                            return new com.yunke.versioncontrol.databinding.FileExplorerListBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, ((android.widget.LinearLayout) p10), v9_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.FileExplorerListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.FileExplorerListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.FileExplorerListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.FileExplorerListBinding v2_1 = p2.inflate(2131427386, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.FileExplorerListBinding.bind(v2_1);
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

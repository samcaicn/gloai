package com.yunke.versioncontrol.databinding;
public final class FileBrowserItemBinding {
    public final android.widget.ImageView fileCheckbox;
    public final android.widget.FrameLayout fileCheckboxArea;
    public final android.widget.TextView fileCount;
    public final android.widget.ImageView fileImage;
    public final android.widget.ImageView fileImageFrame;
    public final android.widget.LinearLayout fileInfoLayout;
    public final android.widget.TextView fileName;
    public final android.widget.TextView fileSize;
    public final android.widget.TextView modifiedTime;
    private final android.widget.LinearLayout rootView;

    private FileBrowserItemBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.FrameLayout p3, android.widget.TextView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.LinearLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.fileCheckbox = p2;
        this.fileCheckboxArea = p3;
        this.fileCount = p4;
        this.fileImage = p5;
        this.fileImageFrame = p6;
        this.fileInfoLayout = p7;
        this.fileName = p8;
        this.fileSize = p9;
        this.modifiedTime = p10;
        return;
    }

    public static com.yunke.versioncontrol.databinding.FileBrowserItemBinding bind(android.view.View p13)
    {
        int v0_0 = 2131230940;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) o2.i.e(p13, 2131230940));
        if (v4_1 != null) {
            v0_0 = 2131230941;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) o2.i.e(p13, 2131230941));
            if (v5_0 != null) {
                v0_0 = 2131230942;
                android.widget.TextView v6_1 = ((android.widget.TextView) o2.i.e(p13, 2131230942));
                if (v6_1 != null) {
                    v0_0 = 2131230943;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) o2.i.e(p13, 2131230943));
                    if (v7_1 != null) {
                        v0_0 = 2131230944;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) o2.i.e(p13, 2131230944));
                        if (v8_1 != null) {
                            v0_0 = 2131230945;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) o2.i.e(p13, 2131230945));
                            if (v9_1 != null) {
                                v0_0 = 2131230946;
                                android.widget.TextView v10_1 = ((android.widget.TextView) o2.i.e(p13, 2131230946));
                                if (v10_1 != null) {
                                    v0_0 = 2131230948;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) o2.i.e(p13, 2131230948));
                                    if (v11_1 != null) {
                                        v0_0 = 2131231048;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) o2.i.e(p13, 2131231048));
                                        if (v12_1 != null) {
                                            return new com.yunke.versioncontrol.databinding.FileBrowserItemBinding(((android.widget.LinearLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.FileBrowserItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.FileBrowserItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.FileBrowserItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.FileBrowserItemBinding v2_1 = p2.inflate(2131427385, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.FileBrowserItemBinding.bind(v2_1);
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

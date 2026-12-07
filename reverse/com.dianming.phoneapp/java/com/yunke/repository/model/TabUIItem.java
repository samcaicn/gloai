package com.yunke.repository.model;
public final class TabUIItem {
    private final android.widget.ImageView imageView;
    private final String tabKey;
    private final android.widget.TextView textView;

    public TabUIItem(android.widget.TextView p2, android.widget.ImageView p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "textView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imageView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabKey");
        this.textView = p2;
        this.imageView = p3;
        this.tabKey = p4;
        return;
    }

    public static synthetic com.yunke.repository.model.TabUIItem copy$default(com.yunke.repository.model.TabUIItem p0, android.widget.TextView p1, android.widget.ImageView p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.textView;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.imageView;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.tabKey;
        }
        return p0.copy(p1, p2, p3);
    }

    public final android.widget.TextView component1()
    {
        return this.textView;
    }

    public final android.widget.ImageView component2()
    {
        return this.imageView;
    }

    public final String component3()
    {
        return this.tabKey;
    }

    public final com.yunke.repository.model.TabUIItem copy(android.widget.TextView p2, android.widget.ImageView p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "textView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imageView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabKey");
        return new com.yunke.repository.model.TabUIItem(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TabUIItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.textView, ((com.yunke.repository.model.TabUIItem) p5).textView)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.imageView, ((com.yunke.repository.model.TabUIItem) p5).imageView)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tabKey, ((com.yunke.repository.model.TabUIItem) p5).tabKey)) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final android.widget.ImageView getImageView()
    {
        return this.imageView;
    }

    public final String getTabKey()
    {
        return this.tabKey;
    }

    public final android.widget.TextView getTextView()
    {
        return this.textView;
    }

    public int hashCode()
    {
        return ((((this.textView.hashCode() * 31) + this.imageView.hashCode()) * 31) + this.tabKey.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.textView;
        android.widget.ImageView v1 = this.imageView;
        String v2 = this.tabKey;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("TabUIItem(textView=");
        v3_1.append(v0_0);
        v3_1.append(", imageView=");
        v3_1.append(v1);
        v3_1.append(", tabKey=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}

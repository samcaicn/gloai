package com.yunke.lib_common.listener;
public final class ViewClick {
    public static final com.yunke.lib_common.listener.ViewClick INSTANCE;
    private static String activityName;

    static ViewClick()
    {
        com.yunke.lib_common.listener.ViewClick.INSTANCE = new com.yunke.lib_common.listener.ViewClick();
        com.yunke.lib_common.listener.ViewClick.activityName = "";
        return;
    }

    private ViewClick()
    {
        return;
    }

    private final String getText(android.view.View p2)
    {
        try {
            if (!(p2 instanceof android.widget.TextView)) {
                if (!(p2 instanceof android.view.ViewGroup)) {
                    return this.getTextInfo(p2);
                } else {
                    return this.getViewGroupText(((android.view.ViewGroup) p2));
                }
            } else {
                android.view.ViewGroup v2_3;
                String v1_1 = this.getTextInfo(p2);
                android.view.ViewGroup v2_2 = ((android.widget.TextView) p2).getText();
                if (v2_2 == null) {
                    v2_3 = 0;
                } else {
                    v2_3 = v2_2.toString();
                }
                StringBuilder v0_3 = new StringBuilder();
                v0_3.append(v1_1);
                v0_3.append(" text=");
                v0_3.append(v2_3);
                return v0_3.toString();
            }
        } catch (String v1_4) {
            v1_4.printStackTrace();
            return "";
        }
    }

    private final String getTextInfo(android.view.View p5)
    {
        String v0 = 0;
        try {
            if (p5 != null) {
                int v2 = p5.getId();
                if (v2 > 0) {
                    String v3_1 = p5.getClass().getSimpleName();
                    StringBuilder v5_3 = p5.getResources();
                    if (v5_3 != null) {
                        v0 = v5_3.getResourceName(v2);
                    }
                    StringBuilder v5_5 = new StringBuilder("{view=");
                    v5_5.append(v3_1);
                    v5_5.append("  ");
                    v5_5.append(v0);
                    v5_5.append("}");
                    return v5_5.toString();
                }
            }
        } catch (String v4_3) {
            v4_3.printStackTrace();
            return "";
        }
        if (p5 != null) {
            v0 = p5.getClass().getSimpleName();
        }
        StringBuilder v5_2 = new StringBuilder("{view=");
        v5_2.append(v0);
        v5_2.append("}");
        return v5_2.toString();
    }

    private final String getViewGroupText(android.view.ViewGroup p4)
    {
        try {
            int v0 = p4.getChildCount();
            int v1 = 0;
        } catch (String v3_2) {
            v3_2.printStackTrace();
            return "";
        }
        while (v1 < v0) {
            if ((p4.getChildAt(v1) instanceof android.widget.TextView)) {
                int v2_0 = p4.getChildAt(v1);
                v2_0.getClass();
                int v2_2 = ((android.widget.TextView) v2_0).getText();
                if ((v2_2 != 0) && (v2_2.length() > 0)) {
                    return this.getText(p4.getChildAt(v1));
                }
            }
            v1++;
        }
        return this.getTextInfo(p4);
    }

    public final void setActivityName(String p1)
    {
        p1.getClass();
        com.yunke.lib_common.listener.ViewClick.activityName = p1;
        return;
    }

    public final void setOnClickListener(android.view.View p1, kotlin.jvm.functions.Function0 p2)
    {
        p2.getClass();
        if (p1 != null) {
            this = new com.yunke.lib_common.listener.ViewClick$setOnClickListener$1;
            this(p2);
            p1.setOnClickListener(this);
        }
        return;
    }

    public final void setOnTouchListener(android.view.View p1, kotlin.jvm.functions.Function0 p2)
    {
        p2.getClass();
        if (p1 != null) {
            this = new com.yunke.lib_common.listener.ViewClick$setOnTouchListener$1;
            this(p2);
            p1.setOnTouchListener(this);
        }
        return;
    }
}

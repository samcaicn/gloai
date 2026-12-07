package com.yunke.helper.ui;
public class VideoWatermarkAdapter extends android.widget.BaseAdapter {
    private final android.content.Context a;
    private final String[] b;
    private final int[] c;

    public VideoWatermarkAdapter(android.content.Context p15)
    {
        String v2 = "微视";
        String v4 = "微博";
        String v6 = "映客";
        String v8 = "西瓜";
        String v10 = "小咖秀";
        this.b = new String[] {"抖音", "内涵段子"});
        int[] v0_2 = new int[14];
        v0_2 = {2131233226, 2131233227, 2131233228, 2131233229, 2131233230, 2131233231, 2131233232, 2131233233, 2131233234, 2131233235, 2131233236, 2131233237, 2131233238, 2131233239};
        this.c = v0_2;
        this.a = p15;
        return;
    }

    public int getCount()
    {
        return this.b.length;
    }

    public Object getItem(int p2)
    {
        return this.b[p2];
    }

    public long getItemId(int p3)
    {
        return 0;
    }

    public android.view.View getView(int p4, android.view.View p5, android.view.ViewGroup p6)
    {
        String v5_1 = this.b[p4];
        int v4_1 = this.c[p4];
        android.view.View v6_2 = android.view.View.inflate(this.a, 2131560490, 0);
        v6_2.setLayoutParams(new android.widget.AbsListView$LayoutParams(((com.yunke.helper.ui.DpUtil.c(this.a) - (com.yunke.helper.ui.DpUtil.a(this.a, 12) * 2)) / 5), -1));
        android.widget.TextView v1_7 = ((android.widget.TextView) v6_2.findViewById(2131364149));
        ((android.widget.ImageView) v6_2.findViewById(2131363333)).setImageResource(v4_1);
        v1_7.setText(v5_1);
        return v6_2;
    }
}

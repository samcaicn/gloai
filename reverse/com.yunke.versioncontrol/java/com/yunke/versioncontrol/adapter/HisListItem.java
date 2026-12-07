package com.yunke.versioncontrol.adapter;
public class HisListItem extends android.widget.LinearLayout {

    public HisListItem(android.content.Context p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        super(p2);
        android.view.LayoutInflater.from(p2).inflate(2131427388, super);
        ((android.widget.TextView) super.findViewById(2131231351)).setText(p3);
        ((android.widget.TextView) super.findViewById(2131230869)).setText(p4);
        android.widget.TextView v2_6 = ((android.widget.TextView) super.findViewById(2131231219));
        String v3_2 = new StringBuilder();
        v3_2.append(p5);
        v3_2.append("\n");
        v3_2.append(p6);
        v2_6.setText(v3_2.toString());
        ((android.widget.TextView) super.findViewById(2131231094)).setText(p7);
        ((android.widget.TextView) super.findViewById(2131231120)).setText(p8);
        ((android.widget.TextView) super.findViewById(2131230938)).setText(p9);
        ((android.widget.TextView) super.findViewById(2131231056)).setText(p10);
        return;
    }
}

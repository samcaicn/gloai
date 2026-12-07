package com.yunke.versioncontrol.menu;
public class DropMenu {
    private static final String TAG = "DropMenu";
    private android.view.View$OnClickListener clickListener;
    private float iconSize;
    private float itemHeight;
    private android.view.View mAnchor;
    private android.widget.LinearLayout mContainerLayout;
    private android.content.Context mContext;
    private int mGravity;
    private android.widget.PopupWindow mPopupWindow;
    private android.content.res.ColorStateList mTitleTextColor;
    private float menuHeight;
    private com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange menuItemChange;
    private com.yunke.versioncontrol.menu.DropMenu$OnMenuItemClickListener menuItemClickListener;
    private float menuWidth;
    private float offset;
    private float spaceWidth;
    private android.widget.CompoundButton$OnCheckedChangeListener switchChangeListener;
    private com.yunke.versioncontrol.menu.DropMenu$OnSwitchCheckedChangeListener switchCheckedChangeListener;
    private int xOffset;
    private int yOffset;

    public DropMenu(android.content.Context p2, android.view.View p3)
    {
        this(p2, p3, 0);
        return;
    }

    public DropMenu(android.content.Context p7, android.view.View p8, int p9)
    {
        this(p7, p8, 0, 0, p9);
        return;
    }

    public DropMenu(android.content.Context p7, android.view.View p8, int p9, int p10)
    {
        this(p7, p8, 0, 0, 0);
        return;
    }

    public DropMenu(android.content.Context p3, android.view.View p4, int p5, int p6, int p7)
    {
        this.mPopupWindow = 0;
        this.mAnchor = 0;
        this.mGravity = 0;
        this.xOffset = 0;
        this.yOffset = 0;
        this.mContainerLayout = 0;
        this.mTitleTextColor = android.content.res.ColorStateList.valueOf(-16777216);
        this.menuItemClickListener = 0;
        this.switchCheckedChangeListener = 0;
        this.menuItemChange = new com.yunke.versioncontrol.menu.DropMenu$1(this);
        this.switchChangeListener = new com.yunke.versioncontrol.menu.DropMenu$2(this);
        this.clickListener = new com.yunke.versioncontrol.menu.DropMenu$3(this);
        this.mContext = p3;
        this.mAnchor = p4;
        this.xOffset = p5;
        this.yOffset = p6;
        this.mGravity = p7;
        this.menuWidth = this.dp2px(p3, 1120403456);
        this.menuHeight = this.dp2px(p3, 1084227584);
        this.itemHeight = this.dp2px(p3, 1107296256);
        this.offset = this.dp2px(p3, 1084227584);
        this.iconSize = this.dp2px(p3, 1103101952);
        this.spaceWidth = this.dp2px(p3, 1107296256);
        this.createPopup();
        return;
    }

    public static synthetic android.widget.LinearLayout access$000(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.mContainerLayout;
    }

    public static synthetic com.yunke.versioncontrol.menu.DropMenu$OnSwitchCheckedChangeListener access$1000(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.switchCheckedChangeListener;
    }

    public static synthetic android.widget.PopupWindow access$1100(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.mPopupWindow;
    }

    public static synthetic float access$116(com.yunke.versioncontrol.menu.DropMenu p1, float p2)
    {
        float v0_1 = (p1.menuHeight + p2);
        p1.menuHeight = v0_1;
        return v0_1;
    }

    public static synthetic com.yunke.versioncontrol.menu.DropMenu$OnMenuItemClickListener access$1200(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.menuItemClickListener;
    }

    public static synthetic float access$124(com.yunke.versioncontrol.menu.DropMenu p1, float p2)
    {
        float v0_1 = (p1.menuHeight - p2);
        p1.menuHeight = v0_1;
        return v0_1;
    }

    public static synthetic float access$200(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.offset;
    }

    public static synthetic float access$300(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.itemHeight;
    }

    public static synthetic android.content.Context access$400(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.mContext;
    }

    public static synthetic android.widget.CompoundButton$OnCheckedChangeListener access$500(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.switchChangeListener;
    }

    public static synthetic float access$600(com.yunke.versioncontrol.menu.DropMenu p0, android.widget.LinearLayout p1)
    {
        return p0.getMenuItemWidth(p1);
    }

    public static synthetic float access$700(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.menuWidth;
    }

    public static synthetic float access$702(com.yunke.versioncontrol.menu.DropMenu p0, float p1)
    {
        p0.menuWidth = p1;
        return p1;
    }

    public static synthetic void access$800(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        p0.setMenuWidth();
        return;
    }

    public static synthetic float access$900(com.yunke.versioncontrol.menu.DropMenu p0)
    {
        return p0.iconSize;
    }

    private void createMenuItemView(int p18, com.yunke.versioncontrol.menu.MenuItem p19)
    {
        android.widget.LinearLayout v3_1 = new android.widget.LinearLayout(this.mContext);
        v3_1.setOrientation(0);
        float v10_0 = 0;
        if (!p19.isSplitLine()) {
            int v14_0;
            int v16;
            int v12_4;
            v3_1.setClickable(1);
            v3_1.setFocusable(1);
            v3_1.setBackgroundResource(2131165369);
            v3_1.setLayoutParams(new android.widget.LinearLayout$LayoutParams(-1, -2, 0));
            boolean v11_14 = this.offset;
            v3_1.setPadding(0, ((int) v11_14), 0, ((int) v11_14));
            v3_1.setGravity(16);
            android.widget.Switch v13_1 = 0;
            if (p19.getItemIcon() == null) {
                v16 = 1073741824;
                v12_4 = 0;
                v14_0 = 0;
            } else {
                v12_4 = new android.widget.ImageView(this.mContext);
                v12_4.setImageDrawable(p19.getItemIcon());
                int v15_2 = this.iconSize;
                v16 = 1073741824;
                v14_0 = new android.widget.LinearLayout$LayoutParams(((int) v15_2), ((int) v15_2), 0);
                boolean v8_9 = this.offset;
                v14_0.leftMargin = ((int) v8_9);
                v14_0.rightMargin = (((int) v8_9) / 2);
                v12_4.setLayoutParams(v14_0);
            }
            boolean v8_13 = new android.widget.TextView(this.mContext);
            v8_13.setTextColor(this.mTitleTextColor);
            v8_13.setText(p19.getItemTitle());
            v8_13.setGravity(16);
            v8_13.setSingleLine(1);
            v8_13.setEllipsize(android.text.TextUtils$TruncateAt.END);
            float v5_9 = new android.widget.LinearLayout$LayoutParams(-1, ((int) this.itemHeight), 1065353216);
            float v7_8 = this.offset;
            if (v12_4 != 0) {
                v7_8 /= v16;
            }
            v5_9.leftMargin = ((int) v7_8);
            v5_9.rightMargin = ((int) this.offset);
            v8_13.setLayoutParams(v5_9);
            float v7_13 = v8_13.getPaint().measureText(p19.getItemTitle());
            float v9_13 = new StringBuilder("标题宽度:");
            v9_13.append(v7_13);
            android.util.Log.e("DropMenu", v9_13.toString());
            float v9_16 = new android.widget.Space(this.mContext);
            v9_16.setLayoutParams(new android.widget.LinearLayout$LayoutParams(((int) this.spaceWidth), 0));
            if (v12_4 != 0) {
                v3_1.addView(v12_4);
            }
            float v9_0;
            v3_1.addView(v8_13);
            v3_1.addView(v9_16);
            if (!p19.isSwitchItem()) {
                v9_0 = 0;
            } else {
                v13_1 = new android.widget.Switch(this.mContext);
                boolean v8_5 = ((int) this.dp2px(com.yunke.versioncontrol.menu.DropMenu v0.mContext, 1112014848));
                float v9_3 = new android.widget.LinearLayout$LayoutParams(v8_5, ((int) this.itemHeight), 0);
                v9_3.rightMargin = ((int) this.offset);
                v13_1.setLayoutParams(v9_3);
                v13_1.setChecked(p19.isSwitchChecked());
                v9_0 = (v9_3.rightMargin + v8_5);
                v3_1.addView(v13_1);
            }
            v3_1.setSelected(p19.isSelected());
            v3_1.setTag(p19);
            v3_1.setEnabled(p19.isEnabled());
            if (!p19.isVisibility()) {
                v3_1.setVisibility(8);
            } else {
                v3_1.setVisibility(0);
                if (v14_0 != 0) {
                    v10_0 = ((this.iconSize + ((float) v14_0.leftMargin)) + ((float) v14_0.rightMargin));
                }
                float v7_5 = (((((v7_13 + ((float) v5_9.leftMargin)) + ((float) v5_9.rightMargin)) + v10_0) + this.spaceWidth) + ((float) v9_0));
                if (v7_5 > this.menuWidth) {
                    this.menuWidth = ((float) ((int) v7_5));
                }
                this.menuHeight = (((this.offset * v16) + this.itemHeight) + this.menuHeight);
            }
            if ((p18 >= 0) && (p18 < this.mContainerLayout.getChildCount())) {
                this.mContainerLayout.addView(v3_1, p18);
            } else {
                this.mContainerLayout.addView(v3_1);
            }
            if (v13_1 != null) {
                v13_1.setOnCheckedChangeListener(this.switchChangeListener);
            }
            v3_1.setOnClickListener(this.clickListener);
            return;
        } else {
            float v5_6 = new android.view.View(this.mContext);
            v5_6.setBackgroundColor(1619560584);
            boolean v11_11 = new android.widget.LinearLayout$LayoutParams(-1, 2, 0);
            float v7_6 = this.offset;
            v11_11.setMargins((((int) v7_6) * 2), ((int) v7_6), (((int) v7_6) * 2), ((int) v7_6));
            v5_6.setLayoutParams(v11_11);
            v3_1.setTag(p19);
            v3_1.addView(v5_6);
            if (!p19.isVisibility()) {
                v3_1.setVisibility(8);
            } else {
                v3_1.setVisibility(0);
                this.menuHeight = (((this.offset * 1073741824) + 1073741824) + this.menuHeight);
            }
            if (p18 < 0) {
                this.mContainerLayout.addView(v3_1);
                return;
            } else {
                this.mContainerLayout.addView(v3_1, p18);
                return;
            }
        }
    }

    private void createPopup()
    {
        android.widget.PopupWindow v0_1 = new android.widget.PopupWindow();
        this.mPopupWindow = v0_1;
        v0_1.setOutsideTouchable(1);
        this.mPopupWindow.setFocusable(1);
        this.mPopupWindow.setElevation(0);
        this.mPopupWindow.setTouchable(1);
        this.mContainerLayout = new android.widget.LinearLayout(this.mContext);
        this.mContainerLayout.setLayoutParams(new android.widget.LinearLayout$LayoutParams(-1, -2));
        this.mContainerLayout.setElevation(this.dp2px(this.mContext, 1084227584));
        this.mContainerLayout.setBackgroundColor(-1);
        this.mContainerLayout.setOrientation(1);
        this.mPopupWindow.setContentView(this.mContainerLayout);
        return;
    }

    private float dp2px(android.content.Context p1, float p2)
    {
        return (p2 * p1.getResources().getDisplayMetrics().density);
    }

    private float getMenuItemWidth(android.widget.LinearLayout p8)
    {
        float v0_0 = 0;
        float v2_0 = 0;
        int v3 = 0;
        float v1_3 = 0;
        while (v3 < p8.getChildCount()) {
            float v4_0 = p8.getChildAt(v3);
            int v5_1 = ((android.widget.LinearLayout$LayoutParams) v4_0.getLayoutParams());
            if (!(v4_0 instanceof android.widget.TextView)) {
                if (!(v4_0 instanceof android.widget.ImageView)) {
                    if ((v4_0 instanceof android.widget.Switch)) {
                        v2_0 = (this.dp2px(this.mContext, 1112014848) + ((float) v5_1.rightMargin));
                    }
                } else {
                    v1_3 = ((this.iconSize + ((float) v5_1.leftMargin)) + ((float) v5_1.rightMargin));
                }
            } else {
                float v4_9 = ((android.widget.TextView) v4_0);
                v0_0 = (v4_9.getPaint().measureText(v4_9.getText().toString()) + ((float) (v5_1.leftMargin + v5_1.rightMargin)));
            }
            v3++;
        }
        return (((v0_0 + v1_3) + this.spaceWidth) + v2_0);
    }

    private boolean isMenuItemKeyOnly(String p4)
    {
        int v1 = 0;
        while (v1 < this.mContainerLayout.getChildCount()) {
            boolean v2_2 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(v1).getTag());
            if ((!v2_2) || (!v2_2.getItemKey().equals(p4))) {
                v1++;
            } else {
                return 0;
            }
        }
        return 1;
    }

    private void setMenuWidth()
    {
        float v0 = 0;
        int v1 = 0;
        while (v1 < this.mContainerLayout.getChildCount()) {
            float v2_2 = this.getMenuItemWidth(((android.widget.LinearLayout) this.mContainerLayout.getChildAt(v1)));
            if (v2_2 > v0) {
                v0 = v2_2;
            }
            v1++;
        }
        this.menuWidth = v0;
        return;
    }

    private float sp2px(android.content.Context p1, float p2)
    {
        return (p2 * p1.getResources().getDisplayMetrics().scaledDensity);
    }

    public boolean addMenuItem(int p4, com.yunke.versioncontrol.menu.MenuItem p5)
    {
        if (!this.isMenuItemKeyOnly(p5.getItemKey())) {
            return 0;
        } else {
            if (p5.isSelected()) {
                int v0_1 = 0;
                while (v0_1 < this.mContainerLayout.getChildCount()) {
                    com.yunke.versioncontrol.menu.MenuItem v2_5 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(v0_1).getTag());
                    if (v2_5 != null) {
                        v2_5.setSelected(0);
                    }
                    v0_1++;
                }
            }
            this.createMenuItemView(p4, p5);
            p5.setOnMenuItemChange(this.menuItemChange);
            return 1;
        }
    }

    public boolean addMenuItem(int p2, String p3, String p4)
    {
        return this.addMenuItem(p2, p3, p4, 0);
    }

    public boolean addMenuItem(int p8, String p9, String p10, int p11)
    {
        return this.addMenuItem(p8, p9, p10, p11, 0, 0);
    }

    public boolean addMenuItem(int p9, String p10, String p11, int p12, boolean p13, boolean p14)
    {
        return this.addMenuItem(p9, p10, p11, p12, p13, p14, 0);
    }

    public boolean addMenuItem(int p9, String p10, String p11, int p12, boolean p13, boolean p14, boolean p15)
    {
        return this.addMenuItem(p9, p10, p11, this.mContext.getResources().getDrawable(p12), p13, p14, p15);
    }

    public boolean addMenuItem(int p8, String p9, String p10, android.graphics.drawable.Drawable p11)
    {
        return this.addMenuItem(p8, p9, p10, p11, 0, 0);
    }

    public boolean addMenuItem(int p9, String p10, String p11, android.graphics.drawable.Drawable p12, boolean p13, boolean p14)
    {
        return this.addMenuItem(p9, p10, p11, p12, p13, p14, 0);
    }

    public boolean addMenuItem(int p7, String p8, String p9, android.graphics.drawable.Drawable p10, boolean p11, boolean p12, boolean p13)
    {
        com.yunke.versioncontrol.menu.MenuItem v0_1 = new com.yunke.versioncontrol.menu.MenuItem(p8, p9, p10, p11, p13);
        v0_1.setSwitchChecked(p12);
        return this.addMenuItem(p7, v0_1);
    }

    public boolean addMenuItem(com.yunke.versioncontrol.menu.MenuItem p2)
    {
        return this.addMenuItem(-1, p2);
    }

    public boolean addMenuItem(String p2, int p3)
    {
        return this.addMenuItem(p2, p3, 0);
    }

    public boolean addMenuItem(String p7, int p8, int p9)
    {
        return this.addMenuItem(p7, p8, p9, 0, 0);
    }

    public boolean addMenuItem(String p8, int p9, int p10, boolean p11, boolean p12)
    {
        return this.addMenuItem(p8, p9, p10, p11, p12, 0);
    }

    public boolean addMenuItem(String p9, int p10, int p11, boolean p12, boolean p13, boolean p14)
    {
        return this.addMenuItem(p9, this.mContext.getResources().getString(p10), this.mContext.getResources().getDrawable(p11), p12, p13, p14);
    }

    public boolean addMenuItem(String p2, String p3)
    {
        return this.addMenuItem(p2, p3, 0);
    }

    public boolean addMenuItem(String p7, String p8, int p9)
    {
        return this.addMenuItem(p7, p8, p9, 0, 0);
    }

    public boolean addMenuItem(String p8, String p9, int p10, boolean p11, boolean p12)
    {
        return this.addMenuItem(p8, p9, p10, p11, p12, 0);
    }

    public boolean addMenuItem(String p9, String p10, int p11, boolean p12, boolean p13, boolean p14)
    {
        return this.addMenuItem(p9, p10, this.mContext.getResources().getDrawable(p11), p12, p13, p14);
    }

    public boolean addMenuItem(String p7, String p8, android.graphics.drawable.Drawable p9)
    {
        return this.addMenuItem(p7, p8, p9, 0, 0);
    }

    public boolean addMenuItem(String p8, String p9, android.graphics.drawable.Drawable p10, boolean p11, boolean p12)
    {
        return this.addMenuItem(p8, p9, p10, p11, p12, 0);
    }

    public boolean addMenuItem(String p9, String p10, android.graphics.drawable.Drawable p11, boolean p12, boolean p13, boolean p14)
    {
        return this.addMenuItem(-1, p9, p10, p11, p12, p13, p14);
    }

    public boolean addSplitLine()
    {
        return this.addSplitLine(-1);
    }

    public boolean addSplitLine(int p4)
    {
        String v0_0 = 0;
        do {
            v0_0++;
        } while(!this.isMenuItemKeyOnly(B2.a.d(v0_0, "splitLine")));
        StringBuilder v2_3 = new StringBuilder("splitLine");
        v2_3.append(v0_0);
        return this.addSplitLine(v2_3.toString(), p4);
    }

    public boolean addSplitLine(String p2)
    {
        return this.addSplitLine(p2, -1);
    }

    public boolean addSplitLine(String p4, int p5)
    {
        if (!this.isMenuItemKeyOnly(p4)) {
            return 0;
        } else {
            com.yunke.versioncontrol.menu.MenuItem v0_2 = new com.yunke.versioncontrol.menu.MenuItem(p4, 1);
            v0_2.setVisibility(1);
            v0_2.setEnabled(0);
            this.createMenuItemView(p5, v0_2);
            return 1;
        }
    }

    public void dismiss()
    {
        android.widget.PopupWindow v0 = this.mPopupWindow;
        if (v0 != null) {
            v0.dismiss();
        }
        return;
    }

    public float getItemHeight()
    {
        return this.itemHeight;
    }

    public float getMenuHeight()
    {
        return this.menuHeight;
    }

    public float getMenuWidth()
    {
        return this.menuWidth;
    }

    public boolean removeMenuItem(int p5)
    {
        if ((p5 >= 0) && (p5 < this.mContainerLayout.getChildCount())) {
            android.widget.LinearLayout v0_1 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(p5).getTag());
            if (v0_1 != null) {
                if (!v0_1.isSplitLine()) {
                    this.menuHeight = (this.menuHeight - ((this.offset * 1073741824) + this.itemHeight));
                } else {
                    this.menuHeight = (this.menuHeight - ((this.offset * 1073741824) + 1073741824));
                }
                this.mContainerLayout.removeViewAt(p5);
                return 1;
            }
        }
        return 0;
    }

    public boolean removeMenuItem(com.yunke.versioncontrol.menu.MenuItem p4)
    {
        if (p4) {
            int v1 = 0;
            while (v1 < this.mContainerLayout.getChildCount()) {
                if (!p4.equals(this.mContainerLayout.getChildAt(v1).getTag())) {
                    v1++;
                } else {
                    return this.removeMenuItem(v1);
                }
            }
        }
        return 0;
    }

    public void setMenuItemBackgroundColor(int p3)
    {
        int v0 = 0;
        while (v0 < this.mContainerLayout.getChildCount()) {
            this.mContainerLayout.getChildAt(v0).setBackgroundColor(p3);
            v0++;
        }
        return;
    }

    public void setMenuItemBackgroundColor(int p2, int p3)
    {
        this.mContainerLayout.getChildAt(p3).setBackgroundColor(p2);
        return;
    }

    public void setMenuItemBackgroundDrawable(android.graphics.drawable.Drawable p3)
    {
        int v0 = 0;
        while (v0 < this.mContainerLayout.getChildCount()) {
            this.mContainerLayout.getChildAt(v0).setBackground(p3);
            v0++;
        }
        return;
    }

    public void setMenuItemBackgroundDrawable(android.graphics.drawable.Drawable p2, int p3)
    {
        this.mContainerLayout.getChildAt(p3).setBackground(p2);
        return;
    }

    public void setMenuItemBackgroundResource(int p3)
    {
        int v0 = 0;
        while (v0 < this.mContainerLayout.getChildCount()) {
            this.mContainerLayout.getChildAt(v0).setBackgroundResource(p3);
            v0++;
        }
        return;
    }

    public void setMenuItemBackgroundResource(int p2, int p3)
    {
        this.mContainerLayout.getChildAt(p3).setBackgroundResource(p2);
        return;
    }

    public boolean setMenuItemEnabled(int p2, boolean p3)
    {
        if ((p2 >= 0) && (p2 < this.mContainerLayout.getChildCount())) {
            int v2_1 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(p2).getTag());
            if ((v2_1 != 0) && ((!v2_1.isSplitLine()) && (v2_1.isEnabled() != p3))) {
                v2_1.setEnabled(p3);
                return 1;
            }
        }
        return 0;
    }

    public boolean setMenuItemIcon(int p2, int p3)
    {
        return this.setMenuItemIcon(p2, this.mContext.getResources().getDrawable(p3));
    }

    public boolean setMenuItemIcon(int p2, android.graphics.drawable.Drawable p3)
    {
        if ((p2 >= 0) && (p2 < this.mContainerLayout.getChildCount())) {
            int v2_1 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(p2).getTag());
            if ((v2_1 != 0) && ((!v2_1.isSplitLine()) && (!v2_1.getItemIcon().equals(p3)))) {
                v2_1.setItemIcon(p3);
                return 1;
            }
        }
        return 0;
    }

    public void setMenuItemIconTint(int p7)
    {
        int v1 = 0;
        while (v1 < this.mContainerLayout.getChildCount()) {
            android.widget.LinearLayout v2_0 = ((android.widget.LinearLayout) this.mContainerLayout.getChildAt(v1));
            int v3_1 = ((com.yunke.versioncontrol.menu.MenuItem) v2_0.getTag());
            if ((v3_1 != 0) && ((!v3_1.isSplitLine()) && (v2_0.getChildCount() > 0))) {
                int v3_4 = 0;
                while (v3_4 < v2_0.getChildCount()) {
                    if ((v2_0.getChildAt(v3_4) instanceof android.widget.ImageView)) {
                        ((android.widget.ImageView) v2_0.getChildAt(v3_4)).setColorFilter(p7, android.graphics.PorterDuff$Mode.SRC_IN);
                    }
                    v3_4++;
                }
            }
            v1++;
        }
        return;
    }

    public boolean setMenuItemSelected(int p2, boolean p3)
    {
        if ((p2 >= 0) && (p2 < this.mContainerLayout.getChildCount())) {
            int v2_1 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(p2).getTag());
            if ((v2_1 != 0) && ((!v2_1.isSplitLine()) && (v2_1.isSelected() != p3))) {
                v2_1.setSelected(p3);
                return 1;
            }
        }
        return 0;
    }

    public boolean setMenuItemSwitch(int p2, boolean p3)
    {
        if ((p2 >= 0) && (p2 < this.mContainerLayout.getChildCount())) {
            int v2_1 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(p2).getTag());
            if ((v2_1 != 0) && ((!v2_1.isSplitLine()) && (v2_1.isSwitchItem() != p3))) {
                v2_1.setSwitchItem(p3);
                return 1;
            }
        }
        return 0;
    }

    public void setMenuItemTextColor(int p1)
    {
        this.setMenuItemTextColor(android.content.res.ColorStateList.valueOf(p1));
        return;
    }

    public void setMenuItemTextColor(android.content.res.ColorStateList p6)
    {
        if (p6 != null) {
            this.mTitleTextColor = p6;
        }
        int v1 = 0;
        while (v1 < this.mContainerLayout.getChildCount()) {
            android.widget.LinearLayout v2_1 = ((android.widget.LinearLayout) this.mContainerLayout.getChildAt(v1));
            int v3_1 = ((com.yunke.versioncontrol.menu.MenuItem) v2_1.getTag());
            if ((v3_1 != 0) && ((!v3_1.isSplitLine()) && (v2_1.getChildCount() > 0))) {
                int v3_4 = 0;
                while (v3_4 < v2_1.getChildCount()) {
                    if ((v2_1.getChildAt(v3_4) instanceof android.widget.TextView)) {
                        ((android.widget.TextView) v2_1.getChildAt(v3_4)).setTextColor(p6);
                    }
                    v3_4++;
                }
            }
            v1++;
        }
        return;
    }

    public boolean setMenuItemTitle(int p2, String p3)
    {
        if ((p2 >= 0) && (p2 < this.mContainerLayout.getChildCount())) {
            int v2_1 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(p2).getTag());
            if ((v2_1 != 0) && ((!v2_1.isSplitLine()) && (!v2_1.getItemTitle().equals(p3)))) {
                v2_1.setItemTitle(p3);
                return 1;
            }
        }
        return 0;
    }

    public boolean setMenuItemVisibility(int p2, boolean p3)
    {
        if ((p2 >= 0) && (p2 < this.mContainerLayout.getChildCount())) {
            int v2_1 = ((com.yunke.versioncontrol.menu.MenuItem) this.mContainerLayout.getChildAt(p2).getTag());
            if ((v2_1 != 0) && (v2_1.isVisibility() != p3)) {
                v2_1.setVisibility(p3);
                return 1;
            }
        }
        return 0;
    }

    public void setOnMenuItemClickListener(com.yunke.versioncontrol.menu.DropMenu$OnMenuItemClickListener p1)
    {
        this.menuItemClickListener = p1;
        return;
    }

    public void setOnSwitchCheckedChangeListener(com.yunke.versioncontrol.menu.DropMenu$OnSwitchCheckedChangeListener p1)
    {
        this.switchCheckedChangeListener = p1;
        return;
    }

    public void setSplitLineColor(int p5)
    {
        int v1 = 0;
        while (v1 < this.mContainerLayout.getChildCount()) {
            android.view.View v2_0 = ((android.widget.LinearLayout) this.mContainerLayout.getChildAt(v1));
            int v3_1 = ((com.yunke.versioncontrol.menu.MenuItem) v2_0.getTag());
            if ((v3_1 != 0) && ((v3_1.isSplitLine()) && (v2_0.getChildCount() > 0))) {
                v2_0.getChildAt(0).setBackgroundColor(p5);
            }
            v1++;
        }
        return;
    }

    public void setSplitLineDrawable(android.graphics.drawable.Drawable p5)
    {
        int v1 = 0;
        while (v1 < this.mContainerLayout.getChildCount()) {
            android.view.View v2_0 = ((android.widget.LinearLayout) this.mContainerLayout.getChildAt(v1));
            int v3_1 = ((com.yunke.versioncontrol.menu.MenuItem) v2_0.getTag());
            if ((v3_1 != 0) && ((v3_1.isSplitLine()) && (v2_0.getChildCount() > 0))) {
                v2_0.getChildAt(0).setBackground(p5);
            }
            v1++;
        }
        return;
    }

    public void setSplitLineResource(int p5)
    {
        int v1 = 0;
        while (v1 < this.mContainerLayout.getChildCount()) {
            android.view.View v2_0 = ((android.widget.LinearLayout) this.mContainerLayout.getChildAt(v1));
            int v3_1 = ((com.yunke.versioncontrol.menu.MenuItem) v2_0.getTag());
            if ((v3_1 != 0) && ((v3_1.isSplitLine()) && (v2_0.getChildCount() > 0))) {
                v2_0.getChildAt(0).setBackgroundResource(p5);
            }
            v1++;
        }
        return;
    }

    public void show()
    {
        int v0_0 = this.mPopupWindow;
        if (v0_0 != 0) {
            v0_0.setHeight(((int) this.menuHeight));
            this.mPopupWindow.setWidth(((int) this.menuWidth));
            int v0_6 = this.xOffset;
            if ((v0_6 != 0) || ((this.yOffset != 0) || (this.mGravity != 0))) {
                android.widget.PopupWindow v1_3 = this.mGravity;
                if ((v1_3 != 3) && ((v1_3 != 8388611) && ((v1_3 != 83) && (v1_3 != 8388691)))) {
                    if ((v1_3 != 5) && ((v1_3 != 8388613) && ((v1_3 != 85) && (v1_3 != 8388693)))) {
                        if ((v1_3 != 51) && (v1_3 != 8388659)) {
                            if ((v1_3 != 53) && (v1_3 != 8388661)) {
                                this.mPopupWindow.showAsDropDown(this.mAnchor, v0_6, this.yOffset);
                                return;
                            } else {
                                this.mPopupWindow.showAsDropDown(this.mAnchor, (v0_6 + (- ((int) (this.menuWidth - ((float) this.mAnchor.getWidth()))))), (this.yOffset + (- ((int) (this.menuHeight + ((float) this.mAnchor.getHeight()))))));
                                return;
                            }
                        } else {
                            this.mPopupWindow.showAsDropDown(this.mAnchor, this.xOffset, (this.yOffset + (- ((int) (this.menuHeight + ((float) this.mAnchor.getHeight()))))));
                            return;
                        }
                    } else {
                        this.mPopupWindow.showAsDropDown(this.mAnchor, (v0_6 + (- ((int) (this.menuWidth - ((float) this.mAnchor.getWidth()))))), this.yOffset);
                        return;
                    }
                } else {
                    this.mPopupWindow.showAsDropDown(this.mAnchor, v0_6, this.yOffset);
                }
            } else {
                this.mPopupWindow.showAsDropDown(this.mAnchor);
                return;
            }
        }
        return;
    }
}

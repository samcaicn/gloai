package com.yunke.versioncontrol.menu;
public class MenuItem {
    private boolean enabled;
    private android.graphics.drawable.Drawable itemIcon;
    private String itemKey;
    private String itemTitle;
    private com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange onMenuItemChange;
    private boolean selected;
    private boolean splitLine;
    private boolean switchChecked;
    private boolean switchItem;
    private boolean visibility;

    public MenuItem(String p3)
    {
        this.itemTitle = 0;
        this.itemIcon = 0;
        this.splitLine = 0;
        this.switchItem = 0;
        this.switchChecked = 0;
        this.selected = 0;
        this.visibility = 1;
        this.enabled = 1;
        this.onMenuItemChange = 0;
        this.itemKey = p3;
        return;
    }

    public MenuItem(String p2, String p3)
    {
        this(p2, p3, 0);
        return;
    }

    public MenuItem(String p2, String p3, android.graphics.drawable.Drawable p4)
    {
        this(p2, p3, p4, 0);
        return;
    }

    public MenuItem(String p7, String p8, android.graphics.drawable.Drawable p9, boolean p10)
    {
        this(p7, p8, p9, p10, 0);
        return;
    }

    public MenuItem(String p2, String p3, android.graphics.drawable.Drawable p4, boolean p5, boolean p6)
    {
        this.splitLine = 0;
        this.switchChecked = 0;
        this.visibility = 1;
        this.enabled = 1;
        this.onMenuItemChange = 0;
        this.itemKey = p2;
        this.itemTitle = p3;
        this.itemIcon = p4;
        this.switchItem = p5;
        this.selected = p6;
        return;
    }

    public MenuItem(String p4, boolean p5)
    {
        this.itemTitle = 0;
        this.itemIcon = 0;
        this.switchItem = 0;
        this.switchChecked = 0;
        this.visibility = 1;
        this.enabled = 1;
        this.onMenuItemChange = 0;
        this.itemKey = p4;
        this.splitLine = p5;
        this.selected = 0;
        return;
    }

    public android.graphics.drawable.Drawable getItemIcon()
    {
        return this.itemIcon;
    }

    public String getItemKey()
    {
        return this.itemKey;
    }

    public String getItemTitle()
    {
        return this.itemTitle;
    }

    public boolean isEnabled()
    {
        return this.enabled;
    }

    public boolean isSelected()
    {
        return this.selected;
    }

    public boolean isSplitLine()
    {
        return this.splitLine;
    }

    public boolean isSwitchChecked()
    {
        return this.switchChecked;
    }

    public boolean isSwitchItem()
    {
        return this.switchItem;
    }

    public boolean isVisibility()
    {
        return this.visibility;
    }

    public void setEnabled(boolean p3)
    {
        if (!this.isSplitLine()) {
            if (this.enabled != p3) {
                this.enabled = p3;
                com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_2 = this.onMenuItemChange;
                if (v0_2 != null) {
                    v0_2.onChange(this, "enabled", Boolean.valueOf(p3));
                }
            }
            return;
        } else {
            this.enabled = 1;
            return;
        }
    }

    public void setItemIcon(android.graphics.drawable.Drawable p3)
    {
        if (!this.isSplitLine()) {
            com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_3 = this.itemIcon;
            if ((v0_3 != null) || (p3 == 0)) {
                if ((v0_3 != null) && (!v0_3.equals(p3))) {
                    this.itemIcon = p3;
                    com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_1 = this.onMenuItemChange;
                    if (v0_1 != null) {
                        v0_1.onChange(this, "itemIcon", p3);
                    }
                }
            } else {
                this.itemIcon = p3;
                com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_2 = this.onMenuItemChange;
                if (v0_2 != null) {
                    v0_2.onChange(this, "itemIcon", p3);
                    return;
                }
            }
            return;
        } else {
            this.itemIcon = 0;
            return;
        }
    }

    public void setItemKey(String p1)
    {
        this.itemKey = p1;
        return;
    }

    public void setItemTitle(String p3)
    {
        if (!this.isSplitLine()) {
            com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_7 = this.itemTitle;
            if ((v0_7 != null) && (v0_7.length() != 0)) {
                com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_9 = this.itemTitle;
                if (((v0_9 != null) || (v0_9.length() > 0)) && (!this.itemTitle.equals(p3))) {
                    this.itemTitle = p3;
                    com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_4 = this.onMenuItemChange;
                    if (v0_4 != null) {
                        v0_4.onChange(this, "itemTitle", p3);
                        return;
                    }
                }
            } else {
                if ((p3 != 0) && (p3.length() > 0)) {
                    this.itemTitle = p3;
                    com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_6 = this.onMenuItemChange;
                    if (v0_6 != null) {
                        v0_6.onChange(this, "itemTitle", p3);
                    }
                }
            }
            return;
        } else {
            this.itemTitle = 0;
            return;
        }
    }

    public void setOnMenuItemChange(com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange p1)
    {
        this.onMenuItemChange = p1;
        return;
    }

    public void setSelected(boolean p3)
    {
        if (!this.isSplitLine()) {
            if (this.selected != p3) {
                this.selected = p3;
                com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_2 = this.onMenuItemChange;
                if (v0_2 != null) {
                    v0_2.onChange(this, "selected", Boolean.valueOf(p3));
                }
            }
            return;
        } else {
            this.selected = 0;
            return;
        }
    }

    public void setSwitchChecked(boolean p2)
    {
        if (this.isSwitchItem()) {
            if (this.switchChecked != p2) {
                this.switchChecked = p2;
            }
            return;
        } else {
            this.switchChecked = 0;
            return;
        }
    }

    public void setSwitchItem(boolean p3)
    {
        if (!this.isSplitLine()) {
            if (this.switchItem != p3) {
                this.switchItem = p3;
                com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_2 = this.onMenuItemChange;
                if (v0_2 != null) {
                    v0_2.onChange(this, "switchItem", Boolean.valueOf(p3));
                }
            }
            return;
        } else {
            this.switchItem = 0;
            return;
        }
    }

    public void setVisibility(boolean p3)
    {
        if (this.visibility != p3) {
            this.visibility = p3;
            com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange v0_1 = this.onMenuItemChange;
            if (v0_1 != null) {
                v0_1.onChange(this, "visibility", Boolean.valueOf(p3));
            }
        }
        return;
    }
}

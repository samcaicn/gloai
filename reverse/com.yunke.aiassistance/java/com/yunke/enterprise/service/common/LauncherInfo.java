package com.yunke.enterprise.service.common;
public class LauncherInfo {
    public android.content.ComponentName componentName;
    public android.graphics.drawable.Drawable icon;
    public boolean isDefault;
    public String label;
    public int priority;

    public LauncherInfo()
    {
        return;
    }

    public String getClassName()
    {
        String v0_0 = this.componentName;
        if (v0_0 == null) {
            return "";
        } else {
            return v0_0.getClassName();
        }
    }

    public String getPackageName()
    {
        String v0_0 = this.componentName;
        if (v0_0 == null) {
            return "";
        } else {
            return v0_0.getPackageName();
        }
    }

    public String getShortClassName()
    {
        String v0_0 = this.componentName;
        if (v0_0 != null) {
            String v0_1 = v0_0.getClassName();
            int v1_1 = v0_1.lastIndexOf(46);
            if (v1_1 >= 0) {
                v0_1 = v0_1.substring((v1_1 + 1));
            }
            return v0_1;
        } else {
            return "";
        }
    }

    public String toString()
    {
        return new StringBuilder("LauncherInfo{componentName=").append(this.componentName).append(", label=\'").append(this.label).append("\', priority=").append(this.priority).append(", isDefault=").append(this.isDefault).append(125).toString();
    }
}

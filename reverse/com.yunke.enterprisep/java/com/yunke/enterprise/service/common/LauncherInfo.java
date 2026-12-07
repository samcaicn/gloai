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
        String v0_1;
        String v0_0 = this.componentName;
        if (v0_0 == null) {
            v0_1 = "";
        } else {
            v0_1 = v0_0.getClassName();
        }
        return v0_1;
    }

    public String getPackageName()
    {
        String v0_1;
        String v0_0 = this.componentName;
        if (v0_0 == null) {
            v0_1 = "";
        } else {
            v0_1 = v0_0.getPackageName();
        }
        return v0_1;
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
        String v0_2 = new StringBuilder("LauncherInfo{componentName=");
        v0_2.append(this.componentName);
        v0_2.append(", label=\'");
        v0_2.append(this.label);
        v0_2.append("\', priority=");
        v0_2.append(this.priority);
        v0_2.append(", isDefault=");
        return androidx.constraintlayout.core.motion.utils.a.r(v0_2, this.isDefault, 125);
    }
}

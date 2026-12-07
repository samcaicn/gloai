package com.yunke.versioncontrol.menu;
 class DropMenu$2 implements android.widget.CompoundButton$OnCheckedChangeListener {
    final synthetic com.yunke.versioncontrol.menu.DropMenu this$0;

    public DropMenu$2(com.yunke.versioncontrol.menu.DropMenu p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCheckedChanged(android.widget.CompoundButton p3, boolean p4)
    {
        if (com.yunke.versioncontrol.menu.DropMenu.access$1000(this.this$0) != null) {
            com.yunke.versioncontrol.menu.MenuItem v0_4 = ((android.widget.LinearLayout) p3.getParent());
            if (v0_4 != null) {
                com.yunke.versioncontrol.menu.DropMenu.access$1000(this.this$0).onCheckedChanged(((com.yunke.versioncontrol.menu.MenuItem) v0_4.getTag()), p3, p4);
            }
        }
        String v4_2 = new StringBuilder();
        v4_2.append(((com.yunke.versioncontrol.menu.MenuItem) ((android.widget.LinearLayout) p3.getParent()).getTag()).getItemKey());
        v4_2.append("项菜单复选按钮改变");
        android.util.Log.e("DropMenu", v4_2.toString());
        return;
    }
}

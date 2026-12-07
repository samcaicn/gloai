package com.yunke.versioncontrol.menu;
 class DropMenu$3 implements android.view.View$OnClickListener {
    final synthetic com.yunke.versioncontrol.menu.DropMenu this$0;

    public DropMenu$3(com.yunke.versioncontrol.menu.DropMenu p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.versioncontrol.menu.DropMenu.access$1100(this.this$0).dismiss();
        if (com.yunke.versioncontrol.menu.DropMenu.access$1200(this.this$0) != null) {
            com.yunke.versioncontrol.menu.DropMenu.access$1200(this.this$0).onMenuItemClick(((com.yunke.versioncontrol.menu.MenuItem) p3.getTag()), p3);
        }
        String v0_3 = new StringBuilder("按下");
        v0_3.append(((com.yunke.versioncontrol.menu.MenuItem) p3.getTag()).getItemKey());
        v0_3.append("项菜单");
        android.util.Log.e("DropMenu", v0_3.toString());
        return;
    }
}

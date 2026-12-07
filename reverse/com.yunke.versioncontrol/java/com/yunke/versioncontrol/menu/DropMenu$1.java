package com.yunke.versioncontrol.menu;
 class DropMenu$1 implements com.yunke.versioncontrol.menu.MenuItem$OnMenuItemChange {
    final synthetic com.yunke.versioncontrol.menu.DropMenu this$0;

    public DropMenu$1(com.yunke.versioncontrol.menu.DropMenu p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onChange(com.yunke.versioncontrol.menu.MenuItem p6, String p7, Object p8)
    {
        int v0_0 = 0;
        int v1_0 = 0;
        while (v1_0 < com.yunke.versioncontrol.menu.DropMenu.access$000(this.this$0).getChildCount()) {
            android.widget.LinearLayout v2_2 = ((android.widget.LinearLayout) com.yunke.versioncontrol.menu.DropMenu.access$000(this.this$0).getChildAt(v1_0));
            int v3_1 = ((com.yunke.versioncontrol.menu.MenuItem) v2_2.getTag());
            if (!p6.equals(v3_1)) {
                v1_0++;
            } else {
                if (!p7.equals("selected")) {
                    if (!p7.equals("enabled")) {
                        if (!p7.equals("visibility")) {
                            if (!p7.equals("switchItem")) {
                                if (!p7.equals("itemIcon")) {
                                    if (!p7.equals("itemTitle")) {
                                        break;
                                    }
                                    String v8_16 = ((String) p8);
                                    if (((String) p8) == null) {
                                        v8_16 = "";
                                    }
                                    while (v0_0 < v2_2.getChildCount()) {
                                        if ((v2_2.getChildAt(v0_0) instanceof android.widget.TextView)) {
                                            com.yunke.versioncontrol.menu.DropMenu v6_43 = ((android.widget.TextView) v2_2.getChildAt(v0_0));
                                            if (!v6_43.getText().equals(v8_16)) {
                                                v6_43.setText(v8_16);
                                                com.yunke.versioncontrol.menu.DropMenu.access$800(this.this$0);
                                                return;
                                            }
                                        }
                                        v0_0++;
                                    }
                                } else {
                                    if (((android.graphics.drawable.Drawable) p8) != null) {
                                        if (!(v2_2.getChildAt(0) instanceof android.widget.ImageView)) {
                                            com.yunke.versioncontrol.menu.DropMenu v6_48 = new android.widget.ImageView(com.yunke.versioncontrol.menu.DropMenu.access$400(this.this$0));
                                            v6_48.setImageDrawable(v3_1.getItemIcon());
                                            boolean v7_36 = new android.widget.LinearLayout$LayoutParams(((int) com.yunke.versioncontrol.menu.DropMenu.access$900(this.this$0)), ((int) com.yunke.versioncontrol.menu.DropMenu.access$900(this.this$0)), 0);
                                            v7_36.leftMargin = ((int) com.yunke.versioncontrol.menu.DropMenu.access$200(this.this$0));
                                            v7_36.rightMargin = (((int) com.yunke.versioncontrol.menu.DropMenu.access$200(this.this$0)) / 2);
                                            v6_48.setLayoutParams(v7_36);
                                            v2_2.addView(v6_48, 0);
                                            com.yunke.versioncontrol.menu.DropMenu v6_2 = com.yunke.versioncontrol.menu.DropMenu.access$600(this.this$0, v2_2);
                                            if (v6_2 <= com.yunke.versioncontrol.menu.DropMenu.access$700(this.this$0)) {
                                                break;
                                            }
                                            com.yunke.versioncontrol.menu.DropMenu.access$702(this.this$0, v6_2);
                                            return;
                                        } else {
                                            com.yunke.versioncontrol.menu.DropMenu v6_4 = ((android.widget.ImageView) v2_2.getChildAt(0));
                                            if (v6_4.getDrawable().equals(((android.graphics.drawable.Drawable) p8))) {
                                                break;
                                            }
                                            v6_4.setImageDrawable(((android.graphics.drawable.Drawable) p8));
                                            return;
                                        }
                                    } else {
                                        if (!(v2_2.getChildAt(0) instanceof android.widget.ImageView)) {
                                            break;
                                        }
                                        v2_2.removeViewAt(0);
                                        com.yunke.versioncontrol.menu.DropMenu.access$800(this.this$0);
                                        return;
                                    }
                                }
                            } else {
                                if (!((Boolean) p8).booleanValue()) {
                                    if (!(v2_2.getChildAt((v2_2.getChildCount() - 1)) instanceof android.widget.Switch)) {
                                        break;
                                    }
                                    v2_2.removeViewAt((v2_2.getChildCount() - 1));
                                    com.yunke.versioncontrol.menu.DropMenu.access$800(this.this$0);
                                    return;
                                } else {
                                    if (!(v2_2.getChildAt((v2_2.getChildCount() - 1)) instanceof android.widget.Switch)) {
                                        boolean v7_13 = new android.widget.Switch(com.yunke.versioncontrol.menu.DropMenu.access$400(this.this$0));
                                        v7_13.setChecked(p6.isSwitchChecked());
                                        v2_2.addView(v7_13);
                                        v7_13.setOnCheckedChangeListener(com.yunke.versioncontrol.menu.DropMenu.access$500(this.this$0));
                                    }
                                    com.yunke.versioncontrol.menu.DropMenu v6_19 = com.yunke.versioncontrol.menu.DropMenu.access$600(this.this$0, v2_2);
                                    if (v6_19 <= com.yunke.versioncontrol.menu.DropMenu.access$700(this.this$0)) {
                                        break;
                                    }
                                    com.yunke.versioncontrol.menu.DropMenu.access$702(this.this$0, v6_19);
                                    return;
                                }
                            }
                        } else {
                            int v1_1 = 1073741824;
                            if (!((Boolean) p8).booleanValue()) {
                                if (v2_2.getVisibility() == 8) {
                                    break;
                                }
                                if (!p6.isSplitLine()) {
                                    com.yunke.versioncontrol.menu.DropMenu v6_21 = this.this$0;
                                    com.yunke.versioncontrol.menu.DropMenu.access$116(v6_21, ((com.yunke.versioncontrol.menu.DropMenu.access$200(this.this$0) * 1073741824) + com.yunke.versioncontrol.menu.DropMenu.access$300(v6_21)));
                                } else {
                                    com.yunke.versioncontrol.menu.DropMenu v6_22 = this.this$0;
                                    com.yunke.versioncontrol.menu.DropMenu.access$116(v6_22, ((com.yunke.versioncontrol.menu.DropMenu.access$200(v6_22) * v1_1) + v1_1));
                                }
                                v2_2.setVisibility(8);
                                return;
                            } else {
                                if (v2_2.getVisibility() != 8) {
                                    break;
                                }
                                if (!p6.isSplitLine()) {
                                    com.yunke.versioncontrol.menu.DropMenu v6_24 = this.this$0;
                                    com.yunke.versioncontrol.menu.DropMenu.access$124(v6_24, ((com.yunke.versioncontrol.menu.DropMenu.access$200(this.this$0) * 1073741824) + com.yunke.versioncontrol.menu.DropMenu.access$300(v6_24)));
                                } else {
                                    com.yunke.versioncontrol.menu.DropMenu v6_25 = this.this$0;
                                    com.yunke.versioncontrol.menu.DropMenu.access$124(v6_25, ((com.yunke.versioncontrol.menu.DropMenu.access$200(v6_25) * v1_1) + 1073741824));
                                }
                                v2_2.setVisibility(0);
                                return;
                            }
                        }
                    } else {
                        boolean v7_29 = ((Boolean) p8).booleanValue();
                        v2_2.setEnabled(v7_29);
                        if ((p6.isSplitLine()) || ((!p6.isSwitchItem()) || (!(v2_2.getChildAt((v2_2.getChildCount() - 1)) instanceof android.widget.Switch)))) {
                            break;
                        }
                        v2_2.getChildAt((v2_2.getChildCount() - 1)).setEnabled(v7_29);
                        return;
                    }
                } else {
                    v2_2.setSelected(((Boolean) p8).booleanValue());
                    return;
                }
            }
        }
        return;
    }
}

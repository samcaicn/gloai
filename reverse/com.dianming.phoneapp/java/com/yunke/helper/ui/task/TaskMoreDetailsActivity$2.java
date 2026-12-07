package com.yunke.helper.ui.task;
 class TaskMoreDetailsActivity$2 implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    final synthetic com.yunke.helper.ui.task.TaskMoreDetailsActivity a;

    TaskMoreDetailsActivity$2(com.yunke.helper.ui.task.TaskMoreDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p7, android.view.View p8, int p9)
    {
        if (p8.getId() != 2131365664) {
            if (p8.getId() != 2131363820) {
                if (p8.getId() != 2131362468) {
                    p8.getId();
                    return;
                } else {
                    String v7_17 = ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p7.getData().get(p9));
                    if ((v7_17 == null) || ((v7_17.getItem() == null) || (android.text.TextUtils.isEmpty(v7_17.getItem().getContent())))) {
                        com.yunke.helper.util.f.a("链接异常");
                        return;
                    } else {
                        com.yunke.common.module.web.WebActivity.N(this.a, v7_17.getItem().getContent());
                        return;
                    }
                }
            } else {
                String v7_22 = ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p7.getData().get(p9));
                if ((v7_22 == null) || ((v7_22.getItem() == null) || (android.text.TextUtils.isEmpty(v7_22.getItem().getContent())))) {
                    com.yunke.helper.util.f.a("链接异常");
                    return;
                } else {
                    com.yunke.material.tools.photo.a.i(this.a, v7_22.getItem().getContent());
                    return;
                }
            }
        } else {
            String v7_27 = ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p7.getData().get(p9));
            com.yunke.helper.ui.task.TaskMoreDetailsActivity v8_26 = v7_27.isOpen();
            v7_27.setOpen((v7_27.isOpen() ^ 1));
            com.yunke.helper.ui.task.TaskMoreDetailsActivity.K(this.a).setData(p9, v7_27);
            if (v7_27.getTitle() != null) {
                String v7_28 = v7_27.getTitle();
                v7_28.getClass();
                int v4_0 = -1;
                switch (v7_28.hashCode()) {
                    case 719625:
                        if (v7_28.equals("图片")) {
                            v4_0 = 0;
                        } else {
                        }
                    case 825935:
                        if (v7_28.equals("文件")) {
                            v4_0 = 1;
                        } else {
                        }
                        break;
                    case 832133:
                        if (v7_28.equals("文本")) {
                            v4_0 = 2;
                        } else {
                        }
                        break;
                    case 1132427:
                        if (v7_28.equals("视频")) {
                            v4_0 = 3;
                        } else {
                        }
                        break;
                    case 1207911:
                        if (v7_28.equals("链接")) {
                            v4_0 = 4;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v4_0) {
                    case 0:
                        String v7_15 = new java.util.ArrayList(((java.util.Collection) com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).get(String.valueOf(2))));
                        if (v8_26 == null) {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.K(this.a).addData((p9 + 1), v7_15);
                        } else {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.N(this.a, v7_15);
                            return;
                        }
                    case 1:
                        String v7_12 = new java.util.ArrayList(((java.util.Collection) com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).get(String.valueOf(5))));
                        if (v8_26 == null) {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.K(this.a).addData((p9 + 1), v7_12);
                            return;
                        } else {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.N(this.a, v7_12);
                            return;
                        }
                    case 2:
                        String v7_10 = new java.util.ArrayList(((java.util.Collection) com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).get(String.valueOf(1))));
                        if (v8_26 == null) {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.K(this.a).addData((p9 + 1), v7_10);
                            return;
                        } else {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.N(this.a, v7_10);
                            return;
                        }
                    case 3:
                        String v7_8 = new java.util.ArrayList(((java.util.Collection) com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).get(String.valueOf(3))));
                        if (v8_26 == null) {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.K(this.a).addData((p9 + 1), v7_8);
                            return;
                        } else {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.N(this.a, v7_8);
                            return;
                        }
                    case 4:
                        String v7_6 = new java.util.ArrayList(((java.util.Collection) com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).get(String.valueOf(4))));
                        if (v8_26 == null) {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.K(this.a).addData((p9 + 1), v7_6);
                            return;
                        } else {
                            com.yunke.helper.ui.task.TaskMoreDetailsActivity.N(this.a, v7_6);
                            return;
                        }
                    default:
                }
            }
            return;
        }
    }
}

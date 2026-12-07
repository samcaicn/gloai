package com.yunke.helper.ui.task;
 class TaskMoreDetailsActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.task.TaskMoreDetailsActivity a;

    TaskMoreDetailsActivity$1(com.yunke.helper.ui.task.TaskMoreDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p15)
    {
        if ((p15.getData() != null) && ((((com.yunke.common.net.entity.TaskEntity) p15.getData()).getMaterials() != null) && (((com.yunke.common.net.entity.TaskEntity) p15.getData()).getMaterials().size() > 0))) {
            com.yunke.helper.ui.task.adapter.TaskMoreDetailsAdapter v15_4 = ((com.yunke.common.net.entity.TaskEntity) p15.getData()).getMaterials().iterator();
            while (v15_4.hasNext()) {
                java.util.List v5_11 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v15_4.next());
                com.yunke.helper.entity.TaskMoreDetailsMultiEntity v11_1 = new com.yunke.helper.entity.TaskMoreDetailsMultiEntity();
                int v12_3 = ((java.util.ArrayList) com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).get(String.valueOf(v5_11.getType())));
                v11_1.setType(v5_11.getType());
                v11_1.setItem(v5_11);
                String v13_3 = v5_11.getType();
                if (v13_3 == 1) {
                    v11_1.setTitle("文本");
                } else {
                    if (v13_3 == 2) {
                        v11_1.setTitle("图片");
                    } else {
                        if (v13_3 == 3) {
                            v11_1.setTitle("视频");
                        } else {
                            if (v13_3 == 4) {
                                v11_1.setTitle("链接");
                            } else {
                                if (v13_3 == 5) {
                                    v11_1.setTitle("文件");
                                }
                            }
                        }
                    }
                }
                if (v12_3 != 0) {
                    v12_3.add(v11_1);
                } else {
                    int v6_2 = new java.util.ArrayList();
                    v6_2.add(v11_1);
                    com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).put(String.valueOf(v5_11.getType()), v6_2);
                }
            }
            com.yunke.helper.ui.task.adapter.TaskMoreDetailsAdapter v15_8 = com.yunke.helper.ui.task.TaskMoreDetailsActivity.L(this.a).keySet().iterator();
            while (v15_8.hasNext()) {
                java.util.List v5_21 = ((String) v15_8.next());
                com.yunke.helper.entity.TaskMoreDetailsMultiEntity v11_3 = new com.yunke.helper.entity.TaskMoreDetailsMultiEntity();
                v5_21.getClass();
                int v12_4 = -1;
                switch (v5_21.hashCode()) {
                    case 49:
                        if (v5_21.equals("1")) {
                            v12_4 = 0;
                        } else {
                        }
                        break;
                    case 50:
                        if (v5_21.equals("2")) {
                            v12_4 = 1;
                        } else {
                        }
                        break;
                    case 51:
                        if (v5_21.equals("3")) {
                            v12_4 = 2;
                        } else {
                        }
                        break;
                    case 52:
                        if (v5_21.equals("4")) {
                            v12_4 = 3;
                        } else {
                        }
                        break;
                    case 53:
                        if (v5_21.equals("5")) {
                            v12_4 = 4;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v12_4) {
                    case 0:
                        v11_3.setTitle("文本");
                        v11_3.setType(0);
                        v11_3.setItem(new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean());
                        break;
                    case 1:
                        v11_3.setTitle("图片");
                        v11_3.setType(0);
                        v11_3.setItem(new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean());
                        break;
                    case 2:
                        v11_3.setTitle("视频");
                        v11_3.setType(0);
                        v11_3.setItem(new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean());
                        break;
                    case 3:
                        v11_3.setTitle("链接");
                        v11_3.setType(0);
                        v11_3.setItem(new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean());
                        break;
                    case 4:
                        v11_3.setTitle("文件");
                        v11_3.setType(0);
                        v11_3.setItem(new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean());
                        break;
                    default:
                }
                com.yunke.helper.ui.task.TaskMoreDetailsActivity.M(this.a).add(v11_3);
            }
            com.yunke.helper.ui.task.TaskMoreDetailsActivity.K(this.a).setNewInstance(com.yunke.helper.ui.task.TaskMoreDetailsActivity.M(this.a));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}

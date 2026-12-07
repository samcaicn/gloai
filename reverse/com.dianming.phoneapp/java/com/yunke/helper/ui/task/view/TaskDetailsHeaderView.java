package com.yunke.helper.ui.task.view;
public class TaskDetailsHeaderView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.FrameLayout i;
    private com.yunke.common.net.entity.TaskEntity j;
    private androidx.constraintlayout.widget.Group k;
    private androidx.constraintlayout.widget.Group l;
    private androidx.constraintlayout.widget.ConstraintLayout m;

    public TaskDetailsHeaderView(android.content.Context p2)
    {
        super(p2);
        android.view.LayoutInflater.from(super.getContext()).inflate(2131560475, super);
        super.a = ((android.widget.TextView) super.findViewById(2131365988));
        super.b = ((android.widget.TextView) super.findViewById(2131365981));
        super.i = ((android.widget.FrameLayout) super.findViewById(2131363226));
        super.c = ((android.widget.TextView) super.findViewById(2131365766));
        super.d = ((android.widget.TextView) super.findViewById(2131365196));
        super.e = ((android.widget.TextView) super.findViewById(2131365195));
        super.f = ((android.widget.TextView) super.findViewById(2131365744));
        super.g = ((android.widget.TextView) super.findViewById(2131365742));
        super.k = ((androidx.constraintlayout.widget.Group) super.findViewById(2131363238));
        super.l = ((androidx.constraintlayout.widget.Group) super.findViewById(2131363236));
        super.m = ((androidx.constraintlayout.widget.ConstraintLayout) super.findViewById(2131362673));
        super.h = ((android.widget.TextView) super.findViewById(2131365983));
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.task.view.TaskDetailsHeaderView p2, String p3, android.view.View p4)
    {
        p2.getClass();
        android.content.Intent v4_1 = new android.content.Intent(p2.getContext(), com.yunke.helper.ui.task.TaskMoreDetailsActivity);
        v4_1.putExtra("task_key", p3);
        p2.getContext().startActivity(v4_1);
        return;
    }

    private String c(Double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.##");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        return v0_1.format(p3);
    }

    private void d(int p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        if (p2 == 1) {
            com.yunke.helper.ui.task.view.TaskDefaultView v2_10 = new com.yunke.helper.ui.task.view.TaskDetailsTextView(this.getContext());
            v2_10.setData(p3);
            this.i.addView(v2_10);
            return;
        } else {
            if (p2 != 2) {
                if (p2 == 3) {
                    com.yunke.helper.ui.task.view.TaskDefaultView v2_2 = new com.yunke.helper.ui.task.view.TaskDetailsVideoView(this.getContext());
                    v2_2.setData(p3);
                    this.i.addView(v2_2);
                    return;
                } else {
                    if (p2 != 4) {
                        if (p2 == 5) {
                            com.yunke.helper.ui.task.view.TaskDefaultView v2_5 = new com.yunke.helper.ui.task.view.TaskDefaultView(this.getContext());
                            v2_5.setData(p3);
                            this.i.addView(v2_5);
                            return;
                        } else {
                            if (p2 != 8) {
                                if (p2 != 9) {
                                    return;
                                }
                                com.yunke.helper.ui.task.view.TaskDefaultView v2_9 = new com.yunke.helper.ui.task.view.TaskDetailsImgView(this.getContext());
                                v2_9.setData(p3);
                                this.i.addView(v2_9);
                                return;
                            }
                        }
                    }
                    com.yunke.helper.ui.task.view.TaskDefaultView v2_7 = new com.yunke.helper.ui.task.view.TaskDetailsLinkView(this.getContext());
                    v2_7.setData(p3);
                    this.i.addView(v2_7);
                    return;
                }
            }
            v2_9 = new com.yunke.helper.ui.task.view.TaskDetailsImgView(this.getContext());
            v2_9.setData(p3);
            this.i.addView(v2_9);
            return;
        }
    }

    public void e(com.yunke.common.net.entity.TaskEntity p14, String p15)
    {
        com.yunke.helper.ui.task.view.TaskDetailsMaterialView v2_0 = 3;
        this.j = p14;
        if (p14.getReward() == null) {
            this.m.setVisibility(8);
        } else {
            if (this.j.getReward().getIsEnable() != 1) {
                this.m.setVisibility(8);
            } else {
                this.m.setVisibility(0);
                String v5_8 = p14.getReward().getStatus();
                if (v5_8 == 1) {
                    String v8_4;
                    String v5_9 = this.h;
                    if (p14.getReward().getType() != 1) {
                        StringBuilder v10_3 = new StringBuilder();
                        v10_3.append("奖励￥");
                        v10_3.append(this.c(Double.valueOf((((double) p14.getReward().getMin()) / 4636737291354636288))));
                        v8_4 = v10_3.toString();
                    } else {
                        v8_4 = "最高￥99";
                    }
                    v5_9.setText(v8_4);
                } else {
                    if (v5_8 == 2) {
                        String v5_10 = this.h;
                        StringBuilder v10_5 = new StringBuilder();
                        v10_5.append("已到账￥");
                        v10_5.append(this.c(Double.valueOf((((double) p14.getReward().getMoney()) / 4636737291354636288))));
                        v5_10.setText(v10_5.toString());
                    } else {
                        if (v5_8 == 3) {
                            this.h.setText("错过一笔任务奖金");
                        }
                    }
                }
            }
        }
        String v5_14 = this.j.getTaskType();
        v5_14.getClass();
        switch (v5_14.hashCode()) {
            case 49:
                if (v5_14.equals("1")) {
                    v2_0 = 0;
                } else {
                    v2_0 = -1;
                }
                break;
            case 50:
                if (v5_14.equals("2")) {
                    v2_0 = 1;
                } else {
                }
                break;
            case 51:
                if (v5_14.equals("3")) {
                    v2_0 = 2;
                } else {
                }
                break;
            case 52:
                if (v5_14.equals("4")) {
                } else {
                }
                break;
            case 53:
                if (v5_14.equals("5")) {
                    v2_0 = 4;
                } else {
                }
                break;
            case 54:
                if (v5_14.equals("6")) {
                    v2_0 = 5;
                } else {
                }
                break;
            case 55:
                if (v5_14.equals("7")) {
                    v2_0 = 6;
                } else {
                }
                break;
            case 56:
                if (v5_14.equals("8")) {
                    v2_0 = 7;
                } else {
                }
                break;
            case 57:
                if (v5_14.equals("9")) {
                    v2_0 = 8;
                } else {
                }
                break;
            default:
        }
        switch (v2_0) {
            case 0:
            case 1:
            case 4:
                this.i.setVisibility(0);
                this.d(this.j.getType(), p14);
                break;
            case 2:
                this.i.setVisibility(0);
                this.k.setVisibility(8);
                String v15_13 = new com.yunke.helper.ui.task.view.TaskDetailsAddFriendView(this.getContext());
                v15_13.setData(p14);
                this.i.addView(v15_13);
                break;
            case 3:
                this.i.setVisibility(0);
                this.k.setVisibility(8);
                if (this.j.getType() != 8) {
                    if ((p14.getMaterials() == null) || (p14.getMaterials().size() <= 0)) {
                    } else {
                        com.yunke.helper.ui.task.view.TaskDetailsMaterialView v2_19 = new com.yunke.helper.ui.task.view.TaskDetailsMaterialView(this.getContext());
                        v2_19.setData(p14);
                        v2_19.setOnClickListener(new com.yunke.helper.ui.task.view.a(this, p15));
                        this.i.addView(v2_19);
                    }
                } else {
                    String v15_9 = new com.yunke.helper.ui.task.view.TaskDetailsLinkView(this.getContext());
                    v15_9.setData(p14);
                    this.i.addView(v15_9);
                }
                break;
            case 5:
                this.k.setVisibility(8);
                this.i.setVisibility(8);
                break;
            case 6:
            case 7:
            case 8:
                this.i.setVisibility(0);
                this.k.setVisibility(8);
                String v15_4 = new com.yunke.helper.ui.task.view.TaskDetailsBatchView(this.getContext());
                v15_4.setData(p14);
                this.i.addView(v15_4);
                break;
            default:
        }
        if (!android.text.TextUtils.isEmpty(p14.getTaskName())) {
            this.b.setText(p14.getTaskName());
        }
        this.a.setText(com.yunke.helper.ui.task.TaskDataUtils.a.A(p14.getTaskType(), p14.getTaskTypeQ(), p14.getIsCondition(), ""));
        if (!android.text.TextUtils.isEmpty(p14.getCreateTime())) {
            this.c.setText(p14.getCreateTime());
        }
        if (!android.text.TextUtils.isEmpty(this.j.getTaskStatus())) {
            if ((!this.j.getTaskStatus().equals("3")) && (!this.j.getTaskStatus().equals("6"))) {
                if ((android.text.TextUtils.isEmpty(this.j.getDoStatus())) || (!this.j.getDoStatus().equals("3"))) {
                    this.l.setVisibility(8);
                    return;
                } else {
                    this.l.setVisibility(0);
                    this.d.setText("完成时间");
                    this.e.setText(this.j.getFinishTime());
                    return;
                }
            } else {
                this.l.setVisibility(0);
                if (android.text.TextUtils.isEmpty(this.j.getDoStatus())) {
                    this.e.setText(this.j.getEndTime());
                    this.d.setText("失效时间");
                } else {
                    if (!this.j.getDoStatus().equals("3")) {
                        this.e.setText(this.j.getEndTime());
                        this.d.setText("失效时间");
                        return;
                    } else {
                        this.e.setText(this.j.getFinishTime());
                        this.d.setText("完成时间");
                        return;
                    }
                }
            }
        }
        return;
    }

    public void f(int p5, int p6)
    {
        if ((p5 == null) && (p6 == null)) {
            return;
        } else {
            this.k.setVisibility(0);
            StringBuilder v0_3 = this.f;
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("浏览时长");
            v1_2.append(com.yunke.common.utils.e.q(((long) p5)));
            v0_3.setText(v1_2.toString());
            android.widget.TextView v5_3 = this.g;
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append(p6);
            v0_1.append("人");
            v5_3.setText(v0_1.toString());
            return;
        }
    }
}

package com.yunke.helper.ui.task.view;
public class TaskDetailsLinkView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private android.widget.ImageView b;
    private android.widget.TextView c;
    private androidx.constraintlayout.widget.ConstraintLayout d;
    private com.yunke.common.net.entity.TaskEntity e;

    public TaskDetailsLinkView(android.content.Context p1)
    {
        super(p1);
        super.e();
        return;
    }

    static bridge synthetic com.yunke.common.net.entity.TaskEntity b(com.yunke.helper.ui.task.view.TaskDetailsLinkView p0)
    {
        return p0.e;
    }

    static bridge synthetic void c(com.yunke.helper.ui.task.view.TaskDetailsLinkView p0, String p1)
    {
        p0.d(p1);
        return;
    }

    private void d(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if ((!p3.startsWith("http://")) && (!p3.startsWith("https://"))) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("http://");
                v1_1.append(p3);
                p3 = v1_1.toString();
            }
            com.yunke.common.module.web.WebActivity.N(((android.app.Activity) this.getContext()), p3);
            return;
        } else {
            return;
        }
    }

    private void e()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560477, this);
        this.a = ((android.widget.TextView) this.findViewById(2131365770));
        this.d = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362468));
        this.b = ((android.widget.ImageView) this.findViewById(2131363594));
        android.widget.TextView v0_9 = ((android.widget.TextView) this.findViewById(2131365479));
        this.c = v0_9;
        v0_9.setOnClickListener(new com.yunke.helper.ui.task.view.TaskDetailsLinkView$1(this));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p6)
    {
        this.e = p6;
        if (android.text.TextUtils.isEmpty(p6.getRemark())) {
            this.a.setVisibility(8);
        } else {
            this.a.setVisibility(0);
            this.a.setText(this.e.getRemark());
        }
        if (android.text.TextUtils.isEmpty(this.e.getImagePath())) {
            this.b.setVisibility(8);
        } else {
            this.b.setVisibility(0);
            com.yunke.common.h.a().i(this.getContext(), com.yunke.material.tools.photo.a.a(this.e.getImagePath()), this.b);
        }
        if (android.text.TextUtils.isEmpty(this.e.getTitle())) {
            this.c.setVisibility(8);
            return;
        } else {
            this.c.setVisibility(0);
            this.c.setText(this.e.getTitle());
            return;
        }
    }
}

package com.yunke.helper.dialog;
public class PosterDialog extends androidx.fragment.app.DialogFragment implements android.view.View$OnClickListener {
    private static android.app.Activity i;
    private android.view.View a;
    private int b;
    private android.widget.ImageView c;
    private android.widget.ImageView d;
    private android.widget.TextView e;
    private android.widget.TextView f;
    private androidx.constraintlayout.widget.ConstraintLayout g;
    private com.yunke.helper.dialog.PosterDialog$a h;

    public PosterDialog()
    {
        this.b = 0;
        return;
    }

    public static com.yunke.helper.dialog.PosterDialog m(android.app.Activity p1, int p2)
    {
        com.yunke.helper.dialog.PosterDialog.i = p1;
        android.os.Bundle v1_2 = new android.os.Bundle();
        v1_2.putInt("type", p2);
        com.yunke.helper.dialog.PosterDialog v2_2 = new com.yunke.helper.dialog.PosterDialog();
        v2_2.setArguments(v1_2);
        return v2_2;
    }

    public void n(com.yunke.helper.dialog.PosterDialog$a p1)
    {
        this.h = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.helper.dialog.PosterDialog$a v2_1 = p2.getId();
        if (v2_1 == 2131362623) {
            com.yunke.helper.dialog.PosterDialog$a v2_3 = this.h;
            if (v2_3 != null) {
                v2_3.b();
            }
            this.dismiss();
            return;
        } else {
            if (v2_1 == 2131362627) {
                com.yunke.helper.dialog.PosterDialog$a v2_2 = this.h;
                if (v2_2 != null) {
                    v2_2.a();
                }
                this.dismiss();
                return;
            } else {
                if (v2_1 == 2131365893) {
                    this.dismiss();
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        v5_1.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(this.getActivity()).inflate(2131559180, 0, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_2 = v5_1.getWindow();
        int v1_3 = v0_2.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_2.setAttributes(v1_3);
        v0_2.setGravity(80);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        android.widget.ImageView v2_11 = p2.inflate(2131559180, p3, 0);
        this.a = v2_11;
        this.g = ((androidx.constraintlayout.widget.ConstraintLayout) v2_11.findViewById(2131362623));
        this.e = ((android.widget.TextView) this.a.findViewById(2131365894));
        this.c = ((android.widget.ImageView) this.a.findViewById(2131363748));
        this.f = ((android.widget.TextView) this.a.findViewById(2131365898));
        this.d = ((android.widget.ImageView) this.a.findViewById(2131363752));
        this.a.findViewById(2131362623).setOnClickListener(this);
        this.a.findViewById(2131362627).setOnClickListener(this);
        this.a.findViewById(2131365893).setOnClickListener(this);
        android.widget.ImageView v2_20 = this.getArguments();
        if (v2_20 != null) {
            android.widget.ImageView v2_21 = v2_20.getInt("type", 0);
            this.b = v2_21;
            if (v2_21 == null) {
                this.e.setText("群发微信好友");
                this.c.setImageResource(2131232394);
                this.f.setText("群发微信群");
                this.d.setImageResource(2131232395);
            } else {
                if (v2_21 == 1) {
                    this.e.setText("分享朋友圈");
                    this.c.setImageResource(2131232396);
                    this.f.setText("分享好友");
                    this.d.setImageResource(2131232394);
                } else {
                    if (v2_21 == 2) {
                        this.g.setVisibility(8);
                        this.f.setText("删除");
                        this.d.setImageResource(2131232388);
                    }
                }
            }
        }
        return this.a;
    }

    public void onViewCreated(android.view.View p1, android.os.Bundle p2)
    {
        super.onViewCreated(p1, p2);
        return;
    }
}

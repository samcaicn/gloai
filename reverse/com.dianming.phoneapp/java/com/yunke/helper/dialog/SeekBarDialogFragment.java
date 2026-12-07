package com.yunke.helper.dialog;
public class SeekBarDialogFragment extends androidx.fragment.app.DialogFragment {
    private static android.app.Activity b;
    private android.view.View a;

    public SeekBarDialogFragment()
    {
        return;
    }

    public static com.yunke.helper.dialog.SeekBarDialogFragment m(android.app.Activity p1)
    {
        com.yunke.helper.dialog.SeekBarDialogFragment.b = p1;
        android.os.Bundle v1_2 = new android.os.Bundle();
        com.yunke.helper.dialog.SeekBarDialogFragment v0_1 = new com.yunke.helper.dialog.SeekBarDialogFragment();
        v0_1.setArguments(v1_2);
        return v0_1;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        v5_1.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(this.getContext()).inflate(2131559103, 0, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_2 = v5_1.getWindow();
        int v1_3 = v0_2.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_2.setAttributes(v1_3);
        v0_2.setGravity(17);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        android.view.View v2_1 = p2.inflate(2131559103, p3, 0);
        this.a = v2_1;
        return v2_1;
    }
}

package com.yunke.helper.dialog;
public class PosterEditDialog extends androidx.fragment.app.DialogFragment {
    private static android.app.Activity d;
    private com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding a;
    private android.view.View$OnClickListener b;
    private com.yunke.helper.dialog.PosterEditDialog$b c;

    public PosterEditDialog()
    {
        this.b = new com.yunke.helper.dialog.PosterEditDialog$a(this);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding m(com.yunke.helper.dialog.PosterEditDialog p0)
    {
        return p0.a;
    }

    static bridge synthetic com.yunke.helper.dialog.PosterEditDialog$b n(com.yunke.helper.dialog.PosterEditDialog p0)
    {
        return p0.c;
    }

    public static com.yunke.helper.dialog.PosterEditDialog p(android.app.Activity p1)
    {
        com.yunke.helper.dialog.PosterEditDialog.d = p1;
        android.os.Bundle v1_2 = new android.os.Bundle();
        com.yunke.helper.dialog.PosterEditDialog v0_1 = new com.yunke.helper.dialog.PosterEditDialog();
        v0_1.setArguments(v1_2);
        return v0_1;
    }

    public void o(android.widget.EditText p3)
    {
        android.view.inputmethod.InputMethodManager v3_2 = ((android.view.inputmethod.InputMethodManager) this.requireActivity().getSystemService("input_method"));
        android.os.IBinder v0_0 = this.requireActivity().getWindow().peekDecorView();
        if (v0_0 != null) {
            v3_2.hideSoftInputFromWindow(v0_0.getWindowToken(), 0);
        }
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        v5_1.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.LayoutInflater.from(this.getActivity()).inflate(2131559181, 0, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_2 = v5_1.getWindow();
        int v1_3 = v0_2.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_2.setAttributes(v1_3);
        v0_2.setGravity(17);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentDialogPosterEditBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        this.a = v1_2;
        return v1_2.getRoot();
    }

    public void onViewCreated(android.view.View p1, android.os.Bundle p2)
    {
        super.onViewCreated(p1, p2);
        this.a.tvEditCancel.setOnClickListener(this.b);
        this.a.tvEditConfirm.setOnClickListener(this.b);
        return;
    }

    public void q(com.yunke.helper.dialog.PosterEditDialog$b p1)
    {
        this.c = p1;
        return;
    }

    public void r(android.widget.EditText p3)
    {
        p3.requestFocus();
        ((android.view.inputmethod.InputMethodManager) this.requireActivity().getSystemService("input_method")).showSoftInput(p3, 1);
        return;
    }
}

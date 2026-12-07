package com.yunke.login;
public class HelperEditText extends androidx.appcompat.widget.AppCompatEditText {
    private android.view.View$OnKeyListener a;

    public HelperEditText(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public HelperEditText(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        return;
    }

    public HelperEditText(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        return;
    }

    static bridge synthetic android.view.View$OnKeyListener a(com.yunke.login.HelperEditText p0)
    {
        return p0.a;
    }

    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo p3)
    {
        return new com.yunke.login.HelperEditText$a(this, super.onCreateInputConnection(p3), 1);
    }

    public void setDeleteEventListener(android.view.View$OnKeyListener p1)
    {
        this.a = p1;
        return;
    }
}

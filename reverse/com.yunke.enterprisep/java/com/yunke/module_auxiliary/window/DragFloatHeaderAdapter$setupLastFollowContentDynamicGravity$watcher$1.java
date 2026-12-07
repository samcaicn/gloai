package com.yunke.module_auxiliary.window;
public final class DragFloatHeaderAdapter$setupLastFollowContentDynamicGravity$watcher$1 implements android.text.TextWatcher {
    final synthetic Runnable $sync;
    final synthetic android.widget.TextView $tv;

    public DragFloatHeaderAdapter$setupLastFollowContentDynamicGravity$watcher$1(android.widget.TextView p1, Runnable p2)
    {
        this.$tv = p1;
        this.$sync = p2;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        this.$tv.post(this.$sync);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}

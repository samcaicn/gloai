package com.yunke.helper.dialog.adapter;
public final class SnsTaskCommentContentAdapter$convert$textWatcher$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.dialog.adapter.CommentItem a;
    final synthetic com.chad.library.adapter.base.viewholder.BaseViewHolder b;

    SnsTaskCommentContentAdapter$convert$textWatcher$1(com.yunke.helper.dialog.adapter.CommentItem p1, com.chad.library.adapter.base.viewholder.BaseViewHolder p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void afterTextChanged(android.text.Editable p6)
    {
        int v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "s");
        this.a.h(p6.toString());
        int v2 = 0;
        if (p6.length() != 0) {
            v1_0 = 0;
        } else {
            v1_0 = 1;
        }
        this.b.setGone(2131364598, v1_0);
        if (p6.length() == 0) {
            v2 = 1;
        }
        this.b.setGone(2131364585, v2);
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

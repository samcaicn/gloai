package com.yunke.helper.dialog.adapter;
public final class SnsTaskCommentContentAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static SnsTaskCommentContentAdapter()
    {
        return;
    }

    public SnsTaskCommentContentAdapter()
    {
        super(2131559705, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.dialog.adapter.CommentItem p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        android.widget.EditText v0_4 = ((android.widget.EditText) p6.getView(2131362946));
        com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter$convert$textWatcher$1 v1_10 = v0_4.getTag();
        if (v1_10 != null) {
            com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter$convert$textWatcher$1 v1_0;
            if (!(v1_10 instanceof android.text.TextWatcher)) {
                v1_0 = 0;
            } else {
                v1_0 = ((android.text.TextWatcher) v1_10);
            }
            if (v1_0 != null) {
                v0_4.removeTextChangedListener(v1_0);
            }
        }
        com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter$convert$textWatcher$1 v1_4;
        v0_4.setText(p7.f());
        com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter$convert$textWatcher$1 v1_2 = p7.f();
        int v2_1 = 1;
        if ((v1_2 != null) && (v1_2.length() != 0)) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        p6.setGone(2131364598, v1_4);
        com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter$convert$textWatcher$1 v1_5 = p7.f();
        if ((v1_5 != null) && (v1_5.length() != 0)) {
            v2_1 = 0;
        }
        p6.setGone(2131364585, v2_1);
        com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter$convert$textWatcher$1 v1_9 = new com.yunke.helper.dialog.adapter.SnsTaskCommentContentAdapter$convert$textWatcher$1(p7, p6);
        v0_4.addTextChangedListener(v1_9);
        v0_4.setTag(v1_9);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.dialog.adapter.CommentItem) p2));
        return;
    }
}

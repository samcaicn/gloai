package com.yunke.helper.dialog;
 class PosterEditDialog$a implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.dialog.PosterEditDialog a;

    PosterEditDialog$a(com.yunke.helper.dialog.PosterEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.helper.dialog.PosterEditDialog v3_1 = p3.getId();
        if (v3_1 == 2131365297) {
            this.a.dismiss();
            com.yunke.helper.dialog.PosterEditDialog v3_14 = this.a;
            v3_14.o(com.yunke.helper.dialog.PosterEditDialog.m(v3_14).etPosterEdit);
            return;
        } else {
            if (v3_1 == 2131365299) {
                com.yunke.helper.dialog.PosterEditDialog v3_7 = com.yunke.helper.dialog.PosterEditDialog.m(this.a).etPosterEdit.getText().toString().trim();
                if (!android.text.TextUtils.isEmpty(v3_7)) {
                    if (com.yunke.helper.dialog.PosterEditDialog.n(this.a) != null) {
                        com.yunke.helper.dialog.PosterEditDialog.n(this.a).a(v3_7);
                    }
                    this.a.dismiss();
                    com.yunke.helper.dialog.PosterEditDialog v3_9 = this.a;
                    v3_9.o(com.yunke.helper.dialog.PosterEditDialog.m(v3_9).etPosterEdit);
                    return;
                } else {
                    android.widget.Toast.makeText(this.a.requireActivity(), "名称不能为空", 1).show();
                    return;
                }
            } else {
                return;
            }
        }
    }
}

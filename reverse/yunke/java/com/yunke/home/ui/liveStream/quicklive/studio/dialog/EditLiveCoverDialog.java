package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class EditLiveCoverDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog$a A;
    public com.yunke.home.databinding.DialogEditLiveCoverBinding B;
    public String C;
    public final com.yunke.api.live.model.LivePlatform w;
    public final String x;
    public final String y;
    public final Boolean z;

    public EditLiveCoverDialog(android.content.Context p2, com.yunke.api.live.model.LivePlatform p3, String p4, String p5, Boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.y = p5;
        super.z = p6;
        super.C = p5;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog.V(p0, p1, p2);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.view.View p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog.Y(p0, p1, p2);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog.Z(p0, p1);
        return;
    }

    public static synthetic boolean Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog.X(p0, p1, p2, p3);
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog.W(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog.b0(p0, p1);
        return;
    }

    public static synthetic void T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog.a0(p0, p1);
        return;
    }

    private final void U()
    {
        com.yunke.home.databinding.DialogEditLiveCoverBinding v3 = 0;
        if (this.w != com.yunke.api.live.model.LivePlatform.XHS) {
            android.widget.Button v0_39 = this.B;
            if (v0_39 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_39 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.i0 v1_9;
            android.widget.Button v0_1 = v0_39.btnCoverSwitch;
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.i0 v1_4 = this.z;
            if (v1_4 == null) {
                v1_9 = 1;
            } else {
                v1_9 = v1_4.booleanValue();
            }
            v0_1.setChecked(v1_9);
            android.widget.Button v0_20 = this.B;
            if (v0_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_20 = 0;
            }
            v0_20.btnCoverSwitch.setEnabled(1);
        } else {
            android.widget.Button v0_29 = this.B;
            if (v0_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_29 = 0;
            }
            v0_29.btnCoverSwitch.setChecked(1);
            android.widget.Button v0_31 = this.B;
            if (v0_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_31 = 0;
            }
            v0_31.btnCoverSwitch.setEnabled(0);
        }
        if (android.text.TextUtils.isEmpty(this.x)) {
            android.widget.Button v0_35 = this.B;
            if (v0_35 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_35 = 0;
            }
            v0_35.tvLiveTitle.setText(this.getContext().getString(com.yunke.home.R$string.look_my_live));
            android.widget.Button v0_37 = this.B;
            if (v0_37 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_37 = 0;
            }
            v0_37.etLiveTitle.setText(this.getContext().getString(com.yunke.home.R$string.look_my_live));
        } else {
            android.widget.Button v0_40 = this.B;
            if (v0_40 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_40 = 0;
            }
            v0_40.tvLiveTitle.setText(this.x);
            android.widget.Button v0_42 = this.B;
            if (v0_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_42 = 0;
            }
            v0_42.etLiveTitle.setText(this.x);
        }
        if (android.text.TextUtils.isEmpty(this.y)) {
            android.widget.Button v0_49 = com.bumptech.glide.Glide.with(this.getContext()).load(Integer.valueOf(a3.a.a.b(this.w)));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.i0 v1_36 = this.B;
            if (v1_36 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_36 = 0;
            }
            v0_49.into(v1_36.ivCover);
        } else {
            android.widget.Button v0_7 = ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.getContext()).load(this.y).error(com.yunke.home.R$drawable.icon_mr_tk_bg)).placeholder(com.yunke.home.R$drawable.icon_mr_tk_bg));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.i0 v1_5 = this.B;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            v0_7.into(v1_5.ivCover);
        }
        android.widget.Button v0_8 = this.B;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.etLiveTitle.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(a3.a.a.d(this.w))})));
        android.widget.Button v0_10 = this.B;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.btnCoverSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.c0(this));
        android.widget.Button v0_12 = this.B;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        this.f0(v0_12.btnCoverSwitch.isChecked());
        android.widget.Button v0_15 = this.B;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvLiveTitle.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.d0(this));
        android.widget.Button v0_17 = this.B;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.etLiveTitle.setOnEditorActionListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.e0(this));
        android.widget.Button v0_19 = this.B;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.etLiveTitle.setOnFocusChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.f0(this));
        android.widget.Button v0_22 = this.B;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.slCoverBase.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.g0(this));
        android.widget.Button v0_24 = this.B;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.h0(this));
        android.widget.Button v0_26 = this.B;
        if (v0_26 != null) {
            v3 = v0_26;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.btnCommit.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.i0(this));
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        p1.f0(p3);
        return;
    }

    public static final void W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        androidx.appcompat.widget.AppCompatEditText v4_4 = p3.B;
        com.yunke.home.databinding.DialogEditLiveCoverBinding v0 = 0;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        if (v4_4.btnCoverSwitch.isChecked()) {
            androidx.appcompat.widget.AppCompatEditText v4_2 = p3.B;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            androidx.appcompat.widget.AppCompatEditText v4_3 = v4_2.tvLiveTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "tvLiveTitle");
            x.c.e(v4_3);
            androidx.appcompat.widget.AppCompatEditText v4_5 = p3.B;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            androidx.appcompat.widget.AppCompatEditText v4_6 = v4_5.etLiveTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "etLiveTitle");
            x.c.r(v4_6);
            androidx.appcompat.widget.AppCompatEditText v4_7 = p3.B;
            if (v4_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_7 = 0;
            }
            v4_7.etLiveTitle.requestFocus();
            androidx.appcompat.widget.AppCompatEditText v4_9 = p3.B;
            if (v4_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_9 = 0;
            }
            androidx.appcompat.widget.AppCompatEditText v4_10 = v4_9.etLiveTitle;
            int v3_1 = p3.B;
            if (v3_1 != 0) {
                v0 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_10.setSelection(v0.etLiveTitle.length());
        }
        return;
    }

    public static final boolean X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p3, android.widget.TextView p4, int p5, android.view.KeyEvent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 != 6) {
            return 0;
        } else {
            android.view.inputmethod.InputMethodManager v4_1 = p3.B;
            com.yunke.home.databinding.DialogEditLiveCoverBinding v5_1 = 0;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            android.view.inputmethod.InputMethodManager v4_4;
            android.view.inputmethod.InputMethodManager v4_3 = v4_1.etLiveTitle.getText();
            if (v4_3 == null) {
                v4_4 = "";
            } else {
                v4_4 = v4_3.toString();
                if (v4_4 == null) {
                }
            }
            String v1_0 = p3.B;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            String v1_1 = v1_0.tvLiveTitle;
            if (v4_4.length() == 0) {
                v4_4 = p3.getContext().getString(com.yunke.home.R$string.look_my_live);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getString(...)");
            }
            v1_1.setText(v4_4);
            android.view.inputmethod.InputMethodManager v4_7 = p3.B;
            if (v4_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_7 = 0;
            }
            android.view.inputmethod.InputMethodManager v4_8 = v4_7.etLiveTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "etLiveTitle");
            x.c.e(v4_8);
            android.view.inputmethod.InputMethodManager v4_9 = p3.B;
            if (v4_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_9 = 0;
            }
            android.view.inputmethod.InputMethodManager v4_10 = v4_9.tvLiveTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "tvLiveTitle");
            x.c.r(v4_10);
            android.view.inputmethod.InputMethodManager v4_12 = p3.getContext().getSystemService("input_method");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_12, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            android.view.inputmethod.InputMethodManager v4_13 = ((android.view.inputmethod.InputMethodManager) v4_12);
            int v3_1 = p3.B;
            if (v3_1 != 0) {
                v5_1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_13.hideSoftInputFromWindow(v5_1.etLiveTitle.getWindowToken(), 0);
            return 1;
        }
    }

    public static final void Y(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_4 = p3.B;
            com.yunke.home.databinding.DialogEditLiveCoverBinding v5_1 = 0;
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            String v4_2;
            String v4_1 = v4_4.etLiveTitle.getText();
            if (v4_1 == null) {
                v4_2 = "";
            } else {
                v4_2 = v4_1.toString();
                if (v4_2 == null) {
                }
            }
            String v1_0 = p3.B;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            String v1_1 = v1_0.tvLiveTitle;
            if (v4_2.length() == 0) {
                v4_2 = p3.getContext().getString(com.yunke.home.R$string.look_my_live);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getString(...)");
            }
            v1_1.setText(v4_2);
            String v4_5 = p3.B;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            String v4_6 = v4_5.etLiveTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "etLiveTitle");
            x.c.e(v4_6);
            androidx.appcompat.widget.AppCompatTextView v3_1 = p3.B;
            if (v3_1 != null) {
                v5_1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            androidx.appcompat.widget.AppCompatTextView v3_2 = v5_1.tvLiveTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "tvLiveTitle");
            x.c.r(v3_2);
        }
        return;
    }

    public static final void Z(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        boolean v1_1 = p0.B;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        if (v1_1.btnCoverSwitch.isChecked()) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog$a v0_1 = p0.A;
            if (v0_1 != null) {
                v0_1.b();
            }
        }
        return;
    }

    public static final void a0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void b0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (!p3.c0()) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog$a v4_6 = p3.A;
            if (v4_6 != null) {
                v4_6.a(0, 0, 0);
            }
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog$a v4_1 = p3.getCurrentTitle();
            if ((v4_1 != null) && (v4_1.length() != 0)) {
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog$a v4_3 = p3.A;
                if (v4_3 != null) {
                    v4_3.a(p3.getCurrentTitle(), p3.C, 1);
                }
            } else {
                android.content.Context v3_1 = p3.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v3_1, "请设置封面和标题");
                return;
            }
        }
        p3.p();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogEditLiveCoverBinding v0_1 = com.yunke.home.databinding.DialogEditLiveCoverBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.B = v0_1;
        this.U();
        return;
    }

    public final boolean c0()
    {
        boolean v0_1 = this.B;
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        return v0_1.btnCoverSwitch.isChecked();
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog d0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return this;
    }

    public final void e0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "coverUrl");
        this.C = p2;
        com.bumptech.glide.RequestBuilder v2_4 = ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.getContext()).load(p2).error(com.yunke.home.R$drawable.icon_mr_tk_bg)).placeholder(com.yunke.home.R$drawable.icon_mr_tk_bg));
        androidx.appcompat.widget.AppCompatImageView v1_1 = this.B;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v2_4.into(v1_1.ivCover);
        return;
    }

    public final void f0(boolean p4)
    {
        androidx.appcompat.widget.AppCompatImageView v0_0 = this.B;
        com.yunke.home.databinding.DialogEditLiveCoverBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etLiveTitle.setEnabled(p4);
        androidx.appcompat.widget.AppCompatImageView v0_1 = this.B;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvLiveTitle.setEnabled(p4);
        androidx.appcompat.widget.AppCompatImageView v0_3 = this.B;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.slCoverBase.setEnabled(p4);
        androidx.appcompat.widget.AppCompatImageView v0_5 = this.B;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.ivCover.setEnabled(p4);
        androidx.appcompat.widget.AppCompatTextView v3_1 = this.B;
        if (v3_1 != null) {
            v1 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvUpdateCover.setEnabled(p4);
        return;
    }

    public final String getCurrentCoverUrl()
    {
        return this.C;
    }

    public final String getCurrentTitle()
    {
        int v2_1 = this.B;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v2_2;
        int v2_5 = v2_1.etLiveTitle.getText();
        if (v2_5 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_5.toString();
        }
        if (!android.text.TextUtils.isEmpty(v2_2)) {
            return v2_2;
        } else {
            return 0;
        }
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_live_cover;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}

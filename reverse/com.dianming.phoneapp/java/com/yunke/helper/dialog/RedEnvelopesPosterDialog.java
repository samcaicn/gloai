package com.yunke.helper.dialog;
public final class RedEnvelopesPosterDialog extends androidx.fragment.app.DialogFragment {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding a;
    private com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity b;
    private final int[] c;

    static RedEnvelopesPosterDialog()
    {
        return;
    }

    public RedEnvelopesPosterDialog()
    {
        this.c = new int[] {2131232426, 2131232427, 2131232428, 2131232429});
        return;
    }

    public static synthetic void m(com.yunke.helper.dialog.RedEnvelopesPosterDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.RedEnvelopesPosterDialog.s(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding n(com.yunke.helper.dialog.RedEnvelopesPosterDialog p0)
    {
        return p0.a;
    }

    private final android.graphics.Bitmap p()
    {
        android.graphics.Bitmap v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.graphics.Bitmap v0_3 = v0_0.clPoster.getWidth();
        android.graphics.Canvas v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        android.graphics.Bitmap v0_1 = android.graphics.Bitmap.createBitmap(v0_3, v3_0.clPoster.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
        android.graphics.Canvas v3_4 = new android.graphics.Canvas(v0_1);
        com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding v4_1 = this.a;
        if (v4_1 != null) {
            v1_0 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clPoster.draw(v3_4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bmp");
        return v0_1;
    }

    private final void q()
    {
        retrofit2.Call v0_0 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.dialog.RedEnvelopesPosterDialog$getWxQRCode$1 v1_5 = new com.yunke.common.net.request.redenvelopes.SmallProgramCodeBody();
        String v2_2 = this.b;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
            v2_2 = 0;
        }
        v0_0.r(v1_5.setRedEnvelopeId(v2_2.getId()).setPage("pages/red-envelope/draw/index")).enqueue(new com.yunke.helper.dialog.RedEnvelopesPosterDialog$getWxQRCode$1(this));
        return;
    }

    private final void r()
    {
        int v0_0 = this.getDialog();
        if (v0_0 != 0) {
            v0_0.setCanceledOnTouchOutside(1);
        }
        int v0_3 = this.getDialog();
        if (v0_3 != 0) {
            v0_3.setCancelable(1);
        }
        int v0_2;
        int v0_1 = this.getDialog();
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.getWindow();
        }
        int v2_0 = this.getDialog();
        if (v2_0 != 0) {
            int v2_1 = v2_0.getWindow();
            if (v2_1 != 0) {
                v2_1.requestFeature(1);
            }
        }
        if (v0_2 != 0) {
            v0_2.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.view.WindowManager$LayoutParams v1_4 = new android.view.WindowManager$LayoutParams();
        v1_4.width = -1;
        v1_4.height = -1;
        if (v0_2 != 0) {
            v0_2.setGravity(17);
        }
        if (v0_2 != 0) {
            v0_2.setAttributes(v1_4);
            return;
        } else {
            return;
        }
    }

    private static final void s(com.yunke.helper.dialog.RedEnvelopesPosterDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.graphics.Bitmap v3_1 = p2.p();
        p2.t(v3_1);
        com.yunke.helper.vip.c.d(p2.requireActivity()).n(p2.requireActivity(), v3_1, "");
        return;
    }

    private final String t(android.graphics.Bitmap p7)
    {
        java.io.File v2_0;
        java.io.File v2_5 = this.requireActivity().getExternalCacheDir();
        if (v2_5 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_5.getPath();
        }
        String v1_1 = new java.io.File(v2_0, "海报");
        if (!v1_1.exists()) {
            v1_1.mkdirs();
        }
        try {
            java.io.File v2_3 = new java.io.File(v1_1, "RedEnvelopes.png");
            String v1_3 = new java.io.FileOutputStream(v2_3);
            p7.compress(android.graphics.Bitmap$CompressFormat.PNG, 90, v1_3);
            v1_3.flush();
            v1_3.close();
            android.provider.MediaStore$Images$Media.insertImage(this.requireActivity().getContentResolver(), v2_3.getAbsolutePath(), "RedEnvelopes.png", 0);
            com.yunke.common.utils.m.D(this.requireActivity(), v2_3.getAbsolutePath());
            String v7_4 = v2_3.getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "file.absolutePath");
            return v7_4;
        } catch (Exception) {
            return "";
        }
    }

    public final int[] o()
    {
        return this.c;
    }

    public void onActivityCreated(android.os.Bundle p11)
    {
        super.onActivityCreated(p11);
        android.widget.TextView v11_1 = 0;
        try {
            android.widget.TextView v1_34;
            android.widget.TextView v1_29 = this.getArguments();
        } catch (Exception) {
            StringBuilder v3_20 = this.b;
            if (v3_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                v3_20 = 0;
            }
            com.yunke.util.GsonUtils.a.d(v3_20);
            java.util.Objects.toString(kotlin.Unit.INSTANCE);
            android.widget.TextView v1_26 = this.a;
            if (v1_26 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_26 = 0;
            }
            v1_26.tvHelp.setText(com.blankj.utilcode.util.h.l());
            this.q();
            android.widget.TextView v1_28 = this.b;
            if (v1_28 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                v1_28 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_28.getHeaderUrl())) {
                android.widget.TextView v1_33 = com.bumptech.glide.b.I(this.requireActivity());
                kotlin.random.Random$Default v8 = kotlin.random.Random.Default;
                StringBuilder v3_30 = this.getResources().getDrawable(this.c[kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 3), v8)]);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_30, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                android.widget.TextView v1_35 = v1_33.I(((android.graphics.drawable.BitmapDrawable) v3_30).getBitmap());
                StringBuilder v3_33 = this.a;
                if (v3_33 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_33 = 0;
                }
                v1_35.p1(v3_33.civHeader);
                android.widget.TextView v1_37 = com.bumptech.glide.b.I(this.requireActivity());
                StringBuilder v3_36 = this.getResources().getDrawable(this.c[kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 3), v8)]);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_36, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                android.widget.TextView v1_38 = v1_37.I(((android.graphics.drawable.BitmapDrawable) v3_36).getBitmap());
                StringBuilder v3_39 = this.a;
                if (v3_39 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_39 = 0;
                }
                v1_38.p1(v3_39.ivHead);
            } else {
                android.widget.TextView v1_1 = com.bumptech.glide.b.I(this.requireActivity());
                StringBuilder v3_0 = this.b;
                if (v3_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                    v3_0 = 0;
                }
                android.widget.TextView v1_3 = v1_1.O(com.yunke.common.utils.o.e(v3_0.getHeaderUrl()));
                StringBuilder v3_3 = this.a;
                if (v3_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_3 = 0;
                }
                v1_3.p1(v3_3.civHeader);
                android.widget.TextView v1_5 = com.bumptech.glide.b.I(this.requireActivity());
                StringBuilder v3_5 = this.b;
                if (v3_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                    v3_5 = 0;
                }
                android.widget.TextView v1_6 = v1_5.O(com.yunke.common.utils.o.e(v3_5.getHeaderUrl()));
                StringBuilder v3_8 = this.a;
                if (v3_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_8 = 0;
                }
                v1_6.p1(v3_8.ivHead);
            }
            android.widget.TextView v1_7 = this.b;
            if (v1_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                v1_7 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_7.getCoverSmallUrl())) {
                android.widget.TextView v1_11 = com.bumptech.glide.b.I(this.requireActivity());
                StringBuilder v3_10 = this.b;
                if (v3_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                    v3_10 = 0;
                }
                android.widget.TextView v1_12 = v1_11.O(com.yunke.common.utils.o.e(v3_10.getCoverUrl()));
                StringBuilder v3_13 = this.a;
                if (v3_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_13 = 0;
                }
                v1_12.p1(v3_13.ivCover);
            } else {
                android.widget.TextView v1_15 = com.bumptech.glide.b.I(this.requireActivity());
                StringBuilder v3_15 = this.b;
                if (v3_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                    v3_15 = 0;
                }
                android.widget.TextView v1_16 = v1_15.O(com.yunke.common.utils.o.e(v3_15.getCoverSmallUrl()));
                StringBuilder v3_18 = this.a;
                if (v3_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_18 = 0;
                }
                v1_16.p1(v3_18.ivCover);
            }
            android.widget.TextView v1_17 = this.b;
            if (v1_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                v1_17 = 0;
            }
            if (android.text.TextUtils.isEmpty(v1_17.getNickName())) {
                com.yunke.helper.dialog.w2 v0_1 = this.a;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_1 = 0;
                }
                v0_1.tvRedEnvelopeDescription.setText("红包");
                com.yunke.helper.dialog.w2 v0_3 = this.a;
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_3 = 0;
                }
                v0_3.tvMessage.setText("好友给您发了一个定制封面红包，快收下吧！");
            } else {
                android.widget.TextView v1_22 = this.a;
                if (v1_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_22 = 0;
                }
                android.widget.TextView v1_23 = v1_22.tvRedEnvelopeDescription;
                StringBuilder v3_21 = this.b;
                if (v3_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                    v3_21 = 0;
                }
                StringBuilder v3_22 = v3_21.getNickName();
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append(v3_22);
                v4_1.append("的红包");
                v1_23.setText(v4_1.toString());
                android.widget.TextView v1_24 = this.a;
                if (v1_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_24 = 0;
                }
                android.widget.TextView v1_25 = v1_24.tvMessage;
                StringBuilder v3_25 = this.b;
                if (v3_25 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                    v3_25 = 0;
                }
                com.yunke.helper.dialog.w2 v0_5 = v3_25.getNickName();
                StringBuilder v3_27 = new StringBuilder();
                v3_27.append(v0_5);
                v3_27.append("给您发了一个定制封面红包，快收下吧！");
                v1_25.setText(v3_27.toString());
            }
            com.yunke.helper.dialog.w2 v0_8 = this.a;
            if (v0_8 != null) {
                v11_1 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v11_1.tvBtn.setOnClickListener(new com.yunke.helper.dialog.w2(this));
            return;
        }
        if (v1_29 == null) {
            v1_34 = 0;
        } else {
            v1_34 = v1_29.getSerializable("data");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_34, "null cannot be cast to non-null type com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity");
        android.widget.TextView v1_2 = ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity) v1_34);
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
            v1_2 = 0;
        }
        com.yunke.util.GsonUtils.a.d(v1_2);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        this.r();
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentRedEvelopesShareDialogBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }
}

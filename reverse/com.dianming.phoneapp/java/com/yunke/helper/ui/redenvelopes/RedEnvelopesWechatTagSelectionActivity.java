package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesWechatTagSelectionActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding a;
    private com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity b;
    private int c;
    private android.view.View$OnClickListener d;
    private final android.widget.RadioGroup$OnCheckedChangeListener e;

    static RedEnvelopesWechatTagSelectionActivity()
    {
        return;
    }

    public RedEnvelopesWechatTagSelectionActivity()
    {
        this.d = new com.yunke.helper.ui.redenvelopes.n(this);
        this.e = new com.yunke.helper.ui.redenvelopes.o(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.d0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.c0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.f0(p0);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.e0(p0);
        return;
    }

    public static final synthetic void N(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0, android.graphics.Bitmap p1, android.graphics.Bitmap p2, String p3)
    {
        p0.T(p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding O(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0)
    {
        return p0.a;
    }

    public static final synthetic android.graphics.Bitmap P(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0, android.graphics.Bitmap p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic int Q(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0)
    {
        return p0.c;
    }

    public static final synthetic android.graphics.Bitmap R(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p0, android.graphics.Bitmap p1, int p2, int p3)
    {
        return p0.g0(p1, p2, p3);
    }

    private final android.graphics.Bitmap S()
    {
        android.graphics.Bitmap v0_1 = new android.graphics.BitmapFactory$Options();
        v0_1.inJustDecodeBounds = 1;
        String v1_1 = this.getExternalCacheDir();
        java.io.File v2_12 = new StringBuilder();
        v2_12.append(v1_1);
        v2_12.append("/WechatCover.jpg");
        java.io.File v2_1 = android.graphics.BitmapFactory.decodeFile(v2_12.toString(), v0_1);
        if (v2_1 == null) {
            System.out.println("kong");
        } else {
            java.io.File v2_3 = v2_1.getByteCount();
            StringBuilder v3_1 = v0_1.outHeight;
            int v4 = v0_1.outWidth;
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("bitmap=========1>>>>");
            v5_1.append(v2_3);
            v5_1.append(">>>>高");
            v5_1.append(v3_1);
            v5_1.append(">>>>宽");
            v5_1.append(v4);
            System.out.println(v5_1.toString());
        }
        v0_1.inJustDecodeBounds = 0;
        v0_1.inSampleSize = 2;
        v0_1.inPreferredConfig = android.graphics.Bitmap$Config.RGB_565;
        java.io.File v2_10 = this.getExternalCacheDir();
        StringBuilder v3_4 = new StringBuilder();
        v3_4.append(v2_10);
        v3_4.append("/WechatCover.jpg");
        android.graphics.Bitmap v0_2 = android.graphics.BitmapFactory.decodeFile(v3_4.toString(), v0_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "bitmap");
        return v0_2;
    }

    private final void T(android.graphics.Bitmap p6, android.graphics.Bitmap p7, String p8)
    {
        if (p6 == null) {
            p6 = android.graphics.BitmapFactory.decodeResource(this.getResources(), 2131232431);
        }
        if (p7 == null) {
            android.graphics.Bitmap v7_2 = this.getResources().getDrawable(new int[] {2131232426, 2131232427, 2131232428, 2131232429})[kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 3), kotlin.random.Random.Default)]);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            android.graphics.Bitmap v7_4 = ((android.graphics.drawable.BitmapDrawable) v7_2).getBitmap();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "resources.getDrawable(av…as BitmapDrawable).bitmap");
            p7 = this.Y(v7_4);
        }
        String v8_2;
        android.graphics.Bitmap v0_4 = this.getResources().getDrawable(2131232430);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        android.graphics.Bitmap v0_6 = ((android.graphics.drawable.BitmapDrawable) v0_4).getBitmap();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "resources.getDrawable(R.…as BitmapDrawable).bitmap");
        android.graphics.Bitmap v0_7 = this.g0(v0_6, 660, 528);
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v1_6 = new StringBuilder();
            v1_6.append(p8);
            v1_6.append("的红包");
            v8_2 = v1_6.toString();
        } else {
            v8_2 = "收到一个红包";
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "coverBitmap");
        this.b0(p6, v0_7, p7, v8_2);
        return;
    }

    private final boolean U()
    {
        if (((com.yunke.common.net.entity.WxUserInfoEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_wechat_auth_user_info", ""), com.yunke.common.net.entity.WxUserInfoEntity)) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final String V()
    {
        String v0_1;
        String v0_5 = ((com.yunke.common.net.entity.WxUserInfoEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_wechat_auth_user_info", ""), com.yunke.common.net.entity.WxUserInfoEntity));
        if (v0_5 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_5.getNickname();
        }
        return String.valueOf(v0_1);
    }

    private final void W(com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity p3)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1 v1_0;
        com.bumptech.glide.l v0_2 = com.bumptech.glide.b.I(this).u();
        if (!android.text.TextUtils.isEmpty(p3.getCoverSmallUrl())) {
            v1_0 = p3.getCoverSmallUrl();
        } else {
            v1_0 = p3.getCoverUrl();
        }
        v0_2.y1(v1_0).m1(new com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1(this, p3));
        return;
    }

    private final String X(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.00");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        return v0_1.format(p3);
    }

    private final android.graphics.Bitmap Y(android.graphics.Bitmap p8)
    {
        android.graphics.Bitmap v0_1 = android.graphics.Bitmap.createBitmap(124, 124, android.graphics.Bitmap$Config.ARGB_8888);
        android.graphics.Canvas v1_2 = new android.graphics.Canvas(v0_1);
        String v8_4 = this.g0(p8, 123, 123);
        android.graphics.Paint v3_0 = new android.graphics.Paint();
        android.graphics.Rect v4_1 = new android.graphics.Rect(0, 0, 123, 123);
        int v2_1 = new android.graphics.RectF(v4_1);
        v3_0.setAntiAlias(1);
        v1_2.drawOval(v2_1, v3_0);
        v3_0.setXfermode(new android.graphics.PorterDuffXfermode(android.graphics.PorterDuff$Mode.SRC_IN));
        v1_2.drawBitmap(v8_4, v4_1, v4_1, v3_0);
        String v8_2 = new android.graphics.Paint();
        v8_2.setAntiAlias(1);
        v8_2.setFilterBitmap(1);
        v8_2.setDither(1);
        v8_2.setColor(android.graphics.Color.parseColor("#FFAC32"));
        v8_2.setStyle(android.graphics.Paint$Style.STROKE);
        v8_2.setStrokeWidth(1073741824);
        v1_2.drawCircle(1115160576, 1115160576, 1115160576, v8_2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "output");
        return v0_1;
    }

    private final void Z()
    {
        android.widget.RadioButton v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.RadioButton v3_0;
        if (this.c != 1) {
            v3_0 = "选择群发群组";
        } else {
            v3_0 = "选择群发好友";
        }
        android.widget.RadioButton v3_7;
        v0_0.tvText3.setText(v3_0);
        if (this.c != 1) {
            v3_7 = "所有好友\n通讯录好友";
        } else {
            v3_7 = "所有群组\n通讯录群组";
        }
        android.widget.RadioButton v0_4 = new android.text.SpannableStringBuilder(v3_7);
        v0_4.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#ffffff")), 0, v0_4.length(), 33);
        v0_4.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
        v0_4.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v0_4.length(), 17);
        android.widget.RadioButton v3_14 = this.a;
        if (v3_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_14 = 0;
        }
        android.widget.RadioButton v3_17;
        v3_14.rbAllFriends.setText(v0_4);
        if (this.c != 1) {
            v3_17 = "部分好友\n选择选中标签";
        } else {
            v3_17 = "部分群组\n选择选中群组";
        }
        android.widget.RadioButton v0_6 = new android.text.SpannableStringBuilder(v3_17);
        v0_6.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 6, 33);
        v0_6.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
        v0_6.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 5, v0_6.length(), 33);
        v0_6.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v0_6.length(), 17);
        android.widget.RadioButton v3_27 = this.a;
        if (v3_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_27 = 0;
        }
        android.widget.RadioButton v3_30;
        v3_27.rbSelectedFriends.setText(v0_6);
        if (this.c != 1) {
            v3_30 = "屏蔽部分好友\n选择屏蔽标签";
        } else {
            v3_30 = "屏蔽部分群组\n选择屏蔽群组";
        }
        android.widget.RadioButton v0_9 = new android.text.SpannableStringBuilder(v3_30);
        v0_9.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 8, 33);
        v0_9.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 8, 17);
        v0_9.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 7, v0_9.length(), 33);
        v0_9.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 7, v0_9.length(), 17);
        android.widget.RadioButton v3_4 = this.a;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.rbShieldFriends.setText(v0_9);
        android.widget.RadioButton v0_1 = this.a;
        if (v0_1 != null) {
            v1 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.rbAllFriends.setChecked(1);
        return;
    }

    private final void a0()
    {
        android.widget.TextView v0_0 = this.a;
        StringBuilder v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.TextView v0_9 = v0_0.tvMoney;
        String v3_0 = this.b;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
            v3_0 = 0;
        }
        v0_9.setText(this.X((((double) v3_0.getAmount()) / 4636737291354636288)));
        android.widget.TextView v0_1 = com.bumptech.glide.b.I(this);
        String v3_3 = this.b;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
            v3_3 = 0;
        }
        android.widget.TextView v0_4 = ((com.bumptech.glide.l) v0_1.O(v3_3.getCoverUrl()).i());
        String v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v0_4.p1(v3_5.ivCover);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        android.widget.TextView v0_6 = v0_5.tvRedType;
        String v3_7 = this.b;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
            v3_7 = 0;
        }
        String v3_9;
        if (v3_7.getType() != 1) {
            v3_9 = "普通红包";
        } else {
            v3_9 = "拼手气红包";
        }
        v0_6.setText(v3_9);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        android.widget.TextView v0_8 = v0_7.tvPeopleCount;
        String v1_1 = this.b;
        if (v1_1 != null) {
            v2_0 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        String v1_2 = v2_0.getPaidPeopleNum();
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append(v1_2);
        v2_2.append("人已抢");
        v0_8.setText(v2_2.toString());
        return;
    }

    private final void b0(android.graphics.Bitmap p15, android.graphics.Bitmap p16, android.graphics.Bitmap p17, String p18)
    {
        String v1_23 = android.graphics.Bitmap.createBitmap(660, 528, android.graphics.Bitmap$Config.ARGB_8888);
        String v4_7 = new android.graphics.Canvas(v1_23);
        String v5_3 = new android.graphics.Paint();
        v5_3.setAntiAlias(1);
        v4_7.drawBitmap(p15, new android.graphics.Matrix(), v5_3);
        v4_7.drawBitmap(p16, 0, 1132920832, v5_3);
        String v8_4 = ((float) ((528 - p17.getHeight()) / 2));
        com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity v13 = 0;
        v4_7.drawBitmap(this.Y(p17), ((float) ((660 - p17.getWidth()) / 2)), (((float) 100) + v8_4), 0);
        v5_3.setTextSize(1104150528);
        v5_3.setStrokeWidth(1077936128);
        v5_3.setTextAlign(android.graphics.Paint$Align.CENTER);
        v5_3.setColor(android.graphics.Color.parseColor("#FFAC32"));
        v4_7.drawText(p18, ((float) 330), ((((float) ((528 - p17.getHeight()) / 2)) + v8_4) + ((float) 70)), v5_3);
        String v2_16 = this.getExternalCacheDir();
        int v3_18 = new StringBuilder();
        v3_18.append(v2_16);
        v3_18.append("/WechatCover.jpg");
        int v3_20 = new java.io.File(v3_18.toString());
        if (v3_20.exists()) {
            v3_20.delete();
        }
        int v3_22 = new java.io.BufferedOutputStream(new java.io.FileOutputStream(v3_20));
        v1_23.compress(android.graphics.Bitmap$CompressFormat.JPEG, 100, v3_22);
        v3_22.flush();
        v3_22.close();
        v1_23.recycle();
        String v1_24 = this.a;
        if (v1_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_24 = 0;
        }
        String v1_26 = v1_24.rgSelectFriendsLabel.getCheckedRadioButtonId();
        int v3_23 = this.a;
        if (v3_23 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_23 = 0;
        }
        if (v1_26 != v3_23.rbAllFriends.getId()) {
            int v3_0 = this.a;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_0 = 0;
            }
            if (v1_26 != v3_0.rbSelectedFriends.getId()) {
                int v3_3 = this.a;
                if (v3_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_3 = 0;
                }
                if (v1_26 != v3_3.rbShieldFriends.getId()) {
                    String v10_0 = "";
                    int v11_0 = 0;
                } else {
                    String v1_1 = this.a;
                    if (v1_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_1 = 0;
                    }
                    v10_0 = kotlin.text.StringsKt.trim(v1_1.tvShieldFriendsLabels.getText().toString()).toString();
                    v11_0 = 2;
                }
            } else {
                String v1_7 = this.a;
                if (v1_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_7 = 0;
                }
                v10_0 = kotlin.text.StringsKt.trim(v1_7.tvSelectedFriendsLabels.getText().toString()).toString();
                v11_0 = 1;
            }
        }
        if (this.c != 1) {
            String v1_14 = this.b;
            if (v1_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                v1_14 = 0;
            }
            String v1_15 = v1_14.getNickName();
            int v3_8 = new StringBuilder();
            v3_8.append(v1_15);
            v3_8.append("给您发了一个定制封面红包，快收下吧！");
            String v1_16 = v3_8.toString();
            int v3_9 = this.S();
            String v2_2 = this.b;
            if (v2_2 != null) {
                v13 = v2_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (com.yunke.helper.task.m4.A4(this, v1_16, "", v3_9, v13.getId(), this.V())) {
                com.yunke.helper.task.data.o.H("", 0, v10_0, String.valueOf(v11_0), 1);
                com.yunke.helper.task.data.o0.v(0);
                this.finish();
            }
        } else {
            String v1_18 = this.b;
            if (v1_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                v1_18 = 0;
            }
            String v1_19 = v1_18.getNickName();
            String v4_3 = new StringBuilder();
            v4_3.append(v1_19);
            v4_3.append("给您发了一个定制封面红包，快收下吧！");
            String v1_20 = v4_3.toString();
            int v3_11 = this.S();
            String v2_5 = this.b;
            if (v2_5 != null) {
                v13 = v2_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (com.yunke.helper.task.m4.A4(this, v1_20, "", v3_11, v13.getId(), this.V())) {
                com.yunke.helper.task.data.o.H("", 0, v10_0, String.valueOf(v11_0), 2);
                com.yunke.helper.task.data.o0.v(0);
                this.finish();
            }
        }
        return;
    }

    private static final void c0(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p16, android.widget.RadioGroup p17, int p18)
    {
        android.widget.TextView v0_0 = p16;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "this$0");
        android.widget.RadioButton v2_48 = p16.a;
        if (v2_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_48 = 0;
        }
        int v5_0 = "屏蔽部分好友\n选择屏蔽标签";
        int v7_1 = "部分好友\n选择选中标签";
        int v10_3 = "所有好友\n通讯录好友";
        if (p18 != v2_48.rbAllFriends.getId()) {
            android.widget.RadioButton v2_27 = p16.a;
            if (v2_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_27 = 0;
            }
            if (p18 != v2_27.rbSelectedFriends.getId()) {
                android.widget.RadioButton v2_46 = p16.a;
                if (v2_46 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_46 = 0;
                }
                if (p18 == v2_46.rbShieldFriends.getId()) {
                    android.widget.TextView v1_46 = p16.a;
                    if (v1_46 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_46 = 0;
                    }
                    v1_46.rbShieldFriends.setTextColor(androidx.core.content.ContextCompat.getColor(p16, 2131100721));
                    if (p16.c == 1) {
                        v10_3 = "所有群组\n通讯录所有";
                    }
                    android.widget.TextView v1_53 = new android.text.SpannableStringBuilder(v10_3);
                    v1_53.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 6, 33);
                    v1_53.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
                    v1_53.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 5, v1_53.length(), 33);
                    v1_53.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v1_53.length(), 17);
                    android.widget.RadioButton v2_90 = p16.a;
                    if (v2_90 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_90 = 0;
                    }
                    v2_90.rbAllFriends.setText(v1_53);
                    if (p16.c == 1) {
                        v7_1 = "部分群组\n选择选中群组";
                    }
                    android.widget.TextView v1_55 = new android.text.SpannableStringBuilder(v7_1);
                    v1_55.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 6, 33);
                    v1_55.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
                    v1_55.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 5, v1_55.length(), 33);
                    v1_55.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v1_55.length(), 17);
                    android.widget.RadioButton v2_7 = p16.a;
                    if (v2_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_7 = 0;
                    }
                    v2_7.rbSelectedFriends.setText(v1_55);
                    if (p16.c == 1) {
                        v5_0 = "屏蔽部分群组\n选择屏蔽群组";
                    }
                    android.widget.TextView v1_2 = new android.text.SpannableStringBuilder(v5_0);
                    v1_2.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#ffffff")), 0, v1_2.length(), 33);
                    v1_2.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 8, 17);
                    v1_2.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 7, v1_2.length(), 17);
                    android.widget.RadioButton v2_16 = p16.a;
                    if (v2_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_16 = 0;
                    }
                    v2_16.rbShieldFriends.setText(v1_2);
                    android.widget.TextView v1_3 = p16.a;
                    if (v1_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_3 = 0;
                    }
                    v1_3.clSettingLabel.setVisibility(0);
                    android.widget.TextView v1_5 = p16.a;
                    if (v1_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_5 = 0;
                    }
                    v1_5.tvSelectedFriendsLabels.setVisibility(8);
                    android.widget.TextView v1_7 = p16.a;
                    if (v1_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_7 = 0;
                    }
                    if (android.text.TextUtils.isEmpty(v1_7.tvShieldFriendsLabels.getText().toString())) {
                        android.widget.TextView v1_12 = p16.a;
                        if (v1_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_12 = 0;
                        }
                        if (v1_12.rbShieldFriends.isChecked()) {
                            v0_0 = p16.i0();
                        }
                        android.widget.TextView v1_15 = v0_0.a;
                        if (v1_15 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_15 = 0;
                        }
                        int v3_10;
                        v1_15.tvSelectLabels.setVisibility(0);
                        android.widget.TextView v0_1 = v0_0.a;
                        if (v0_1 != null) {
                            v3_10 = v0_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_10 = 0;
                        }
                        v3_10.tvShieldFriendsLabels.setVisibility(8);
                    } else {
                        android.widget.TextView v1_17 = p16.a;
                        if (v1_17 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_17 = 0;
                        }
                        int v3_13;
                        v1_17.tvSelectLabels.setVisibility(8);
                        android.widget.TextView v0_3 = p16.a;
                        if (v0_3 != null) {
                            v3_13 = v0_3;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_13 = 0;
                        }
                        v3_13.tvShieldFriendsLabels.setVisibility(0);
                        return;
                    }
                }
                return;
            } else {
                if (p16.c == 1) {
                    v10_3 = "所有群组\n通讯录所有";
                }
                android.widget.TextView v1_20 = new android.text.SpannableStringBuilder(v10_3);
                v1_20.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 6, 33);
                v1_20.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
                v1_20.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 5, v1_20.length(), 33);
                v1_20.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v1_20.length(), 17);
                android.widget.RadioButton v2_29 = p16.a;
                if (v2_29 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_29 = 0;
                }
                v2_29.rbAllFriends.setText(v1_20);
                if (p16.c == 1) {
                    v7_1 = "部分群组\n选择选中群组";
                }
                android.widget.RadioButton v2_32 = new android.text.SpannableStringBuilder(v7_1);
                v2_32.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#ffffff")), 0, v2_32.length(), 33);
                v2_32.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
                v2_32.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v1_20.length(), 17);
                android.widget.TextView v1_22 = p16.a;
                if (v1_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_22 = 0;
                }
                v1_22.rbSelectedFriends.setText(v2_32);
                if (p16.c == 1) {
                    v5_0 = "屏蔽部分群组\n选择屏蔽群组";
                }
                android.widget.TextView v1_25 = new android.text.SpannableStringBuilder(v5_0);
                v1_25.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 8, 33);
                v1_25.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 8, 17);
                v1_25.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 7, v1_25.length(), 33);
                v1_25.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 7, v1_25.length(), 17);
                android.widget.RadioButton v2_44 = p16.a;
                if (v2_44 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_44 = 0;
                }
                v2_44.rbShieldFriends.setText(v1_25);
                android.widget.TextView v1_26 = p16.a;
                if (v1_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_26 = 0;
                }
                v1_26.clSettingLabel.setVisibility(0);
                android.widget.TextView v1_28 = p16.a;
                if (v1_28 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_28 = 0;
                }
                v1_28.tvShieldFriendsLabels.setVisibility(8);
                android.widget.TextView v1_30 = p16.a;
                if (v1_30 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_30 = 0;
                }
                if (android.text.TextUtils.isEmpty(v1_30.tvSelectedFriendsLabels.getText().toString())) {
                    android.widget.TextView v1_35 = p16.a;
                    if (v1_35 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_35 = 0;
                    }
                    if (v1_35.rbSelectedFriends.isChecked()) {
                        v0_0 = p16.i0();
                    }
                    android.widget.TextView v1_38 = v0_0.a;
                    if (v1_38 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_38 = 0;
                    }
                    int v3_34;
                    v1_38.tvSelectLabels.setVisibility(0);
                    android.widget.TextView v0_5 = v0_0.a;
                    if (v0_5 != null) {
                        v3_34 = v0_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_34 = 0;
                    }
                    v3_34.tvSelectedFriendsLabels.setVisibility(8);
                    return;
                } else {
                    android.widget.TextView v1_40 = p16.a;
                    if (v1_40 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_40 = 0;
                    }
                    int v3_37;
                    v1_40.tvSelectLabels.setVisibility(8);
                    android.widget.TextView v0_7 = p16.a;
                    if (v0_7 != null) {
                        v3_37 = v0_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_37 = 0;
                    }
                    v3_37.tvSelectedFriendsLabels.setVisibility(0);
                    return;
                }
            }
        } else {
            android.widget.TextView v1_42 = p16.a;
            if (v1_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_42 = 0;
            }
            v1_42.clSettingLabel.setVisibility(8);
            if (p16.c == 1) {
                v10_3 = "所有群组\n通讯录群组";
            }
            android.widget.TextView v1_45 = new android.text.SpannableStringBuilder(v10_3);
            v1_45.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#ffffff")), 0, v1_45.length(), 33);
            v1_45.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
            v1_45.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v1_45.length(), 17);
            android.widget.RadioButton v2_57 = p16.a;
            if (v2_57 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_57 = 0;
            }
            v2_57.rbAllFriends.setText(v1_45);
            if (p16.c == 1) {
                v7_1 = "部分群组\n选择选中群组";
            }
            android.widget.TextView v1_48 = new android.text.SpannableStringBuilder(v7_1);
            v1_48.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 6, 33);
            v1_48.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 6, 17);
            v1_48.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 5, v1_48.length(), 33);
            v1_48.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 5, v1_48.length(), 17);
            android.widget.RadioButton v2_68 = p16.a;
            if (v2_68 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_68 = 0;
            }
            v2_68.rbSelectedFriends.setText(v1_48);
            if (p16.c == 1) {
                v5_0 = "屏蔽部分群组\n选择屏蔽群组";
            }
            int v3_49;
            android.widget.TextView v1_51 = new android.text.SpannableStringBuilder(v5_0);
            v1_51.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#333333")), 0, 8, 33);
            v1_51.setSpan(new android.text.style.AbsoluteSizeSpan(15, 1), 0, 8, 17);
            v1_51.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#A8A8A8")), 7, v1_51.length(), 33);
            v1_51.setSpan(new android.text.style.AbsoluteSizeSpan(13, 1), 7, v1_51.length(), 17);
            android.widget.TextView v0_9 = p16.a;
            if (v0_9 != null) {
                v3_49 = v0_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_49 = 0;
            }
            v3_49.rbShieldFriends.setText(v1_51);
            return;
        }
    }

    private static final void d0(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v4_1 = p4.getId();
        com.yunke.helper.ui.redenvelopes.q v0_12 = p3.a;
        String v2_0 = 0;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        if (v4_1 != v0_12.tvSelectLabels.getId()) {
            com.yunke.helper.ui.redenvelopes.q v0_3 = p3.a;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            if (v4_1 != v0_3.tvSelectedFriendsLabels.getId()) {
                com.yunke.helper.ui.redenvelopes.q v0_6 = p3.a;
                if (v0_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_6 = 0;
                }
                if (v4_1 != v0_6.tvShieldFriendsLabels.getId()) {
                    com.yunke.helper.ui.redenvelopes.q v0_9 = p3.a;
                    if (v0_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_9 = 0;
                    }
                    if (v4_1 == v0_9.tvGiveRedEnvelopes.getId()) {
                        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                            if (p3.U()) {
                                String v4_5 = p3.b;
                                if (v4_5 != null) {
                                    v2_0 = v4_5;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
                                }
                                p3.W(v2_0);
                            } else {
                                new com.yunke.view.dialog.SelectOpenServiceDialog(p3, "微信授权", "请完成微信授权来帮您快速群发", "去授权").e(new com.yunke.helper.ui.redenvelopes.q(p3)).show();
                                return;
                            }
                        } else {
                            com.yunke.helper.ui.redenvelopes.q v0_16 = com.blankj.utilcode.util.h.l();
                            String v1_3 = new StringBuilder();
                            v1_3.append("到【设置>辅助功能>无障碍>");
                            v1_3.append(v0_16);
                            v1_3.append("辅助服务】去开启辅助功能服务。\n如果已开启，请重启手机重试。");
                            new com.yunke.view.dialog.SelectOpenServiceDialog(p3, "开启辅助服务", v1_3.toString(), "去开启").e(new com.yunke.helper.ui.redenvelopes.p(p3)).show();
                            return;
                        }
                    }
                    return;
                }
            }
        }
        p3.i0();
        return;
    }

    private static final void e0(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.accessibility.n.I0(p1);
        return;
    }

    private static final void f0(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.vip.c.h(p1);
        return;
    }

    private final android.graphics.Bitmap g0(android.graphics.Bitmap p5, int p6, int p7)
    {
        float v2_0 = ((((float) p6) * 1065353216) / ((float) p5.getWidth()));
        android.graphics.Matrix v0_2 = ((((float) p7) * 1065353216) / ((float) p5.getHeight()));
        if (v2_0 >= v0_2) {
            v2_0 = v0_2;
        }
        android.graphics.Matrix v0_4 = new android.graphics.Matrix();
        v0_4.postScale(v2_0, v2_0, 0, 0);
        android.graphics.Bitmap v6_1 = android.graphics.Bitmap.createBitmap(p6, p7, android.graphics.Bitmap$Config.ARGB_8888);
        new android.graphics.Canvas(v6_1).drawBitmap(p5, v0_4, new android.graphics.Paint());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "bmpRet");
        return v6_1;
    }

    private final void h0()
    {
        android.widget.RadioGroup v0_0 = this.a;
        android.widget.RadioGroup$OnCheckedChangeListener v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvGiveRedEnvelopes.setOnClickListener(this.d);
        android.widget.RadioGroup v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvSelectLabels.setOnClickListener(this.d);
        android.widget.RadioGroup v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvSelectedFriendsLabels.setOnClickListener(this.d);
        android.widget.RadioGroup v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvShieldFriendsLabels.setOnClickListener(this.d);
        android.widget.RadioGroup v0_7 = this.a;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.rgSelectFriendsLabel.setOnCheckedChangeListener(this.e);
        return;
    }

    private final void i0()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        com.yunke.helper.ui.SelectLabel2Dialog v0_3 = this.a;
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2 v1_4 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_0 = v0_3.rgSelectFriendsLabel.getCheckedRadioButtonId();
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_4;
        if (v0_0 != v3_1.rbSelectedFriends.getId()) {
            com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity v3_4 = this.a;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_4 = 0;
            }
            if (v0_0 != v3_4.rbShieldFriends.getId()) {
                v0_4 = "";
            } else {
                com.yunke.helper.ui.SelectLabel2Dialog v0_5 = this.a;
                if (v0_5 != null) {
                    v1_4 = v0_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_4 = kotlin.text.StringsKt.trim(v1_4.tvShieldFriendsLabels.getText().toString()).toString();
            }
        } else {
            com.yunke.helper.ui.SelectLabel2Dialog v0_10 = this.a;
            if (v0_10 != null) {
                v1_4 = v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_4 = kotlin.text.StringsKt.trim(v1_4.tvSelectedFriendsLabels.getText().toString()).toString();
        }
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2 v1_10;
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2 v1_7 = new String[0];
        com.yunke.helper.ui.SelectLabel2Dialog v0_17 = ((String[]) new kotlin.text.Regex(",").split(v0_4, 0).toArray(v1_7));
        v4_1.addAll(kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v0_17, v0_17.length)));
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        if (this.c != 1) {
            v1_10 = "key_wechat_friend_label";
        } else {
            v1_10 = "key_wechat_group_name";
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_22 = com.yunke.common.utils.b0.h(v1_10, "");
        if (!android.text.TextUtils.isEmpty(v0_22)) {
            v5_2.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_22, new com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$showSelectLabel$1().getType())));
        }
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity v3_10;
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2 v1_14 = this.c;
        if (v1_14 != 1) {
            v3_10 = "选择微信标签";
        } else {
            v3_10 = "选择微信群组";
        }
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2 v1_0;
        if (v1_14 != 1) {
            v1_0 = "更新微信好友标签";
        } else {
            v1_0 = "更新微信群组列表";
        }
        new com.yunke.helper.ui.SelectLabel2Dialog(v3_10, v1_0, this, v4_1, v5_2).g(new com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2(this)).show();
        return;
    }

    protected void initView()
    {
        com.yunke.util.GsonUtils v0_7 = this.getIntent().getSerializableExtra("data");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7, "null cannot be cast to non-null type com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity");
        this.b = ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity) v0_7);
        this.c = this.getIntent().getIntExtra("type", 0);
        com.yunke.util.GsonUtils v0_3 = this.a;
        com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity v2_1 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.a(this, "发红包");
        com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity v3_2 = this.b;
        if (v3_2 != null) {
            v2_1 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        com.yunke.util.GsonUtils.a.d(v2_1);
        this.Z();
        this.a0();
        this.h0();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…hatTagSelectionActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}

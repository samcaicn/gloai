package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity a;

    RedEnvelopesWechatTagSelectionActivity$showSelectLabel$2(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "labels");
        android.widget.TextView v0_28 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding v1 = 0;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        android.widget.TextView v0_9 = v0_28.rgSelectFriendsLabel.getCheckedRadioButtonId();
        int v3_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        if (v0_9 != v3_1.rbAllFriends.getId()) {
            int v3_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
            if (v3_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_5 = 0;
            }
            if (v0_9 != v3_5.rbSelectedFriends.getId()) {
                int v3_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v3_9 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_9 = 0;
                }
                if (v0_9 == v3_9.rbShieldFriends.getId()) {
                    android.widget.TextView v0_30 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_30 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_30 = 0;
                    }
                    v0_30.clSettingLabel.setVisibility(0);
                    android.widget.TextView v0_33 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_33 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_33 = 0;
                    }
                    v0_33.tvSelectedFriendsLabels.setVisibility(8);
                    if (android.text.TextUtils.isEmpty(p8)) {
                        android.widget.RadioButton v8_17 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v8_17 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_17 = 0;
                        }
                        v8_17.tvSelectLabels.setVisibility(0);
                        android.widget.RadioButton v8_20 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v8_20 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_20 = 0;
                        }
                        v8_20.tvSelectedFriendsLabels.setVisibility(8);
                        android.widget.RadioButton v8_23 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v8_23 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_23 = 0;
                        }
                        v8_23.tvShieldFriendsLabels.setVisibility(8);
                        android.widget.RadioButton v8_26 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v8_26 != null) {
                            v1 = v8_26;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1.rbAllFriends.setChecked(1);
                    } else {
                        android.widget.TextView v0_2 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_2 = 0;
                        }
                        v0_2.tvSelectLabels.setVisibility(8);
                        android.widget.TextView v0_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_5 = 0;
                        }
                        v0_5.tvShieldFriendsLabels.setVisibility(0);
                        android.widget.TextView v0_8 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_8 != null) {
                            v1 = v0_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1.tvShieldFriendsLabels.setText(p8);
                        return;
                    }
                }
                return;
            } else {
                android.widget.TextView v0_12 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v0_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_12 = 0;
                }
                v0_12.clSettingLabel.setVisibility(0);
                android.widget.TextView v0_15 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v0_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_15 = 0;
                }
                v0_15.tvShieldFriendsLabels.setVisibility(8);
                if (android.text.TextUtils.isEmpty(p8)) {
                    android.widget.RadioButton v8_2 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v8_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_2 = 0;
                    }
                    v8_2.tvSelectLabels.setVisibility(0);
                    android.widget.RadioButton v8_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v8_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_5 = 0;
                    }
                    v8_5.tvShieldFriendsLabels.setVisibility(8);
                    android.widget.RadioButton v8_8 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v8_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_8 = 0;
                    }
                    v8_8.tvSelectedFriendsLabels.setVisibility(8);
                    android.widget.RadioButton v8_11 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v8_11 != null) {
                        v1 = v8_11;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1.rbAllFriends.setChecked(1);
                    return;
                } else {
                    android.widget.TextView v0_19 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_19 = 0;
                    }
                    v0_19.tvSelectLabels.setVisibility(8);
                    android.widget.TextView v0_22 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_22 = 0;
                    }
                    v0_22.tvSelectedFriendsLabels.setVisibility(0);
                    android.widget.TextView v0_25 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_25 != null) {
                        v1 = v0_25;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1.tvSelectedFriendsLabels.setText(p8);
                    return;
                }
            }
        } else {
            android.widget.RadioButton v8_14 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
            if (v8_14 != null) {
                v1 = v8_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.clSettingLabel.setVisibility(8);
            return;
        }
    }

    public void b()
    {
        if (com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.Q(this.a) != 1) {
            if (com.yunke.helper.task.m4.A3(this.a, "RedEnvelopesWechatTagSelectionActivity")) {
                this.a.finish();
            }
        } else {
            if (com.yunke.helper.task.m4.x3(this.a, "RedEnvelopesWechatTagSelectionActivity")) {
                this.a.finish();
                return;
            }
        }
        return;
    }

    public void c()
    {
        android.widget.TextView v0_2 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        int v1_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        android.widget.TextView v0_1 = v0_2.rgSelectFriendsLabel.getCheckedRadioButtonId();
        com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding v3_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        if (v0_1 != v3_1.rbSelectedFriends.getId()) {
            com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding v3_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_5 = 0;
            }
            if (v0_1 == v3_5.rbShieldFriends.getId()) {
                android.widget.TextView v0_4 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v0_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_4 = 0;
                }
                v0_4.tvShieldFriendsLabels.setText("");
                android.widget.TextView v0_7 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_7 = 0;
                }
                v0_7.tvSelectLabels.setVisibility(0);
            }
        } else {
            android.widget.TextView v0_10 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            v0_10.tvSelectedFriendsLabels.setText("");
            android.widget.TextView v0_13 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.tvSelectLabels.setVisibility(0);
        }
        android.widget.TextView v0_16 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        android.widget.TextView v0_17 = v0_16.rgSelectFriendsLabel;
        com.yunke.helper.ui.databinding.ActivityRedEnvelopesWechatTagSelectionBinding v3_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        if (v3_9 != null) {
            v1_0 = v3_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_17.check(v1_0.rbAllFriends.getId());
        return;
    }

    public void onSelectCancel()
    {
        android.widget.RadioButton v0_37 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        android.widget.TextView v1 = 0;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        android.widget.RadioButton v0_1 = v0_37.rgSelectFriendsLabel.getCheckedRadioButtonId();
        int v3_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        if (v0_1 != v3_1.rbAllFriends.getId()) {
            int v3_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
            if (v3_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_5 = 0;
            }
            if (v0_1 != v3_5.rbSelectedFriends.getId()) {
                int v3_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v3_9 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_9 = 0;
                }
                if (v0_1 == v3_9.rbShieldFriends.getId()) {
                    android.widget.RadioButton v0_39 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_39 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_39 = 0;
                    }
                    v0_39.clSettingLabel.setVisibility(0);
                    android.widget.RadioButton v0_42 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_42 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_42 = 0;
                    }
                    v0_42.tvSelectedFriendsLabels.setVisibility(8);
                    android.widget.RadioButton v0_45 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_45 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_45 = 0;
                    }
                    if (android.text.TextUtils.isEmpty(v0_45.tvShieldFriendsLabels.getText().toString())) {
                        android.widget.RadioButton v0_51 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_51 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_51 = 0;
                        }
                        v0_51.tvSelectLabels.setVisibility(0);
                        android.widget.RadioButton v0_55 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_55 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_55 = 0;
                        }
                        v0_55.tvShieldFriendsLabels.setVisibility(8);
                        android.widget.RadioButton v0_58 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_58 != null) {
                            v1 = v0_58;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1.rbAllFriends.setChecked(1);
                    } else {
                        android.widget.RadioButton v0_2 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_2 = 0;
                        }
                        v0_2.tvSelectLabels.setVisibility(8);
                        android.widget.RadioButton v0_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                        if (v0_5 != null) {
                            v1 = v0_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1.tvShieldFriendsLabels.setVisibility(0);
                        return;
                    }
                }
                return;
            } else {
                android.widget.RadioButton v0_8 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v0_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_8 = 0;
                }
                v0_8.clSettingLabel.setVisibility(0);
                android.widget.RadioButton v0_11 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v0_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_11 = 0;
                }
                v0_11.tvShieldFriendsLabels.setVisibility(8);
                android.widget.RadioButton v0_14 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                if (v0_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_14 = 0;
                }
                if (android.text.TextUtils.isEmpty(v0_14.tvSelectedFriendsLabels.getText().toString())) {
                    android.widget.RadioButton v0_20 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_20 = 0;
                    }
                    v0_20.tvSelectLabels.setVisibility(0);
                    android.widget.RadioButton v0_23 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_23 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_23 = 0;
                    }
                    v0_23.tvSelectedFriendsLabels.setVisibility(8);
                    android.widget.RadioButton v0_26 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_26 != null) {
                        v1 = v0_26;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1.rbAllFriends.setChecked(1);
                    return;
                } else {
                    android.widget.RadioButton v0_29 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_29 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_29 = 0;
                    }
                    v0_29.tvSelectLabels.setVisibility(8);
                    android.widget.RadioButton v0_32 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
                    if (v0_32 != null) {
                        v1 = v0_32;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1.tvSelectedFriendsLabels.setVisibility(0);
                    return;
                }
            }
        } else {
            android.widget.RadioButton v0_35 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.O(this.a);
            if (v0_35 != null) {
                v1 = v0_35;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.clSettingLabel.setVisibility(8);
            return;
        }
    }
}

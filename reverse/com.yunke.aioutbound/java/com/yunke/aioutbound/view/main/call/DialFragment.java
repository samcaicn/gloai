package com.yunke.aioutbound.view.main.call;
public final class DialFragment extends com.yunke.module_base.view.fragment.BaseListFragment implements com.yunke.lib_common.listener.OnItemClickListener {
    public boolean A;
    public boolean B;
    public final int C;
    public final fs2 E;
    public final xs3 F;
    public final kotlin.Lazy a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final int n;
    public final java.util.Set o;
    public android.os.Vibrator p;
    public android.media.ToneGenerator q;
    public Boolean r;
    public Integer s;
    public Integer t;
    public Integer u;
    public Integer v;
    public boolean w;
    public qh x;
    public pq y;
    public final java.util.ArrayList z;

    public DialFragment()
    {
        this.a = kotlin.LazyKt.lazy(new j41(this, 0));
        this.b = "*#8001#";
        this.c = "*#8002#";
        this.d = "*#8003#";
        this.e = "*#8004#";
        this.f = "*#8005#";
        this.g = "*#8006#";
        this.h = "com.android.mydb";
        this.i = "io.github.huskydg.magisk";
        this.j = "com.chiller3.bcr";
        this.k = "com.yunke.versioncontrol";
        this.l = "com.yunke.enterprisep";
        this.m = "com.ykmk.manager";
        this.n = 32;
        String v3 = "021";
        String v5 = "023";
        String v7 = "025";
        this.o = kotlin.collections.SetsKt.setOf(new String[] {"010", "029"}));
        this.z = new java.util.ArrayList();
        this.C = 1001;
        this.E = new fs2(this, 15);
        this.F = new xs3(this, 15);
        return;
    }

    public static String D(String p6)
    {
        if (p6.length() != 0) {
            StringBuilder v0_2 = new StringBuilder(p6.length());
            int v1_1 = p6.length();
            int v2 = 0;
            while (v2 < v1_1) {
                kotlin.Unit v3 = p6.charAt(v2);
                if (!Character.isDigit(v3)) {
                    if ((v3 != 43) && (v3 != 65291)) {
                        if ((v3 != 42) && (v3 != 35)) {
                            if ((v3 != 44) && ((v3 != 65292) && (v3 != 12289))) {
                                if ((v3 != 59) && (v3 != 65307)) {
                                    // Both branches of the condition point to the same code.
                                    // if ((!kotlin.text.CharsKt.isWhitespace(v3)) && ((v3 != 45) && ((v3 != 65293) && ((v3 != 40) && ((v3 != 41) && ((v3 != 65288) && (v3 != 65289))))))) {
                                    // }
                                } else {
                                    v0_2.append(59);
                                }
                            } else {
                                v0_2.append(44);
                            }
                        } else {
                            v0_2.append(v3);
                        }
                    } else {
                        v0_2.append(43);
                    }
                } else {
                    v0_2.append(v3);
                }
                v2++;
            }
            return v0_2.toString();
        } else {
            return p6;
        }
    }

    public static final void n(com.yunke.aioutbound.view.main.call.DialFragment p5)
    {
        int v2_0;
        p5.getClass();
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = p5.getMContext();
        int v2_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) p5.viewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.dialLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new o41(p5));
        return;
    }

    public static final void o(com.yunke.aioutbound.view.main.call.DialFragment p1, String p2)
    {
        String v2_1 = com.yunke.aioutbound.view.main.call.DialFragment.D(p2);
        if (v2_1.length() != 0) {
            p1.E(p1.r().concat(v2_1), 0);
            return;
        } else {
            return;
        }
    }

    public static final void p(com.yunke.aioutbound.view.main.call.DialFragment p2, android.view.View p3)
    {
        p3.performHapticFeedback(3);
        android.os.VibrationEffect v3_2 = p2.p;
        if ((v3_2 != null) && (v3_2.hasVibrator() == 1)) {
            android.os.VibrationEffect vtmp3 = android.os.VibrationEffect.createOneShot(30, -1);
            android.os.Vibrator v2_1 = p2.p;
            if (v2_1 != null) {
                v2_1.vibrate(vtmp3);
            }
        }
        return;
    }

    public static varargs String v(String p7, int[] p8)
    {
        if (p7.length() != 0) {
            StringBuilder v0_2 = new StringBuilder((p7.length() + p8.length));
            int v1_2 = p8.length;
            int v2_0 = 0;
            int v3_0 = 0;
            while (v2_0 < v1_2) {
                int v5_0 = p8[v2_0];
                if (v3_0 >= p7.length()) {
                    break;
                }
                if (v3_0 > 0) {
                    v0_2.append(32);
                }
                int v4_2 = kotlin.ranges.RangesKt.coerceAtMost((v5_0 + v3_0), p7.length());
                v0_2.append(p7.substring(v3_0, v4_2));
                v2_0++;
                v3_0 = v4_2;
            }
            if (v3_0 < p7.length()) {
                v0_2.append(32);
                v0_2.append(p7.substring(v3_0));
            }
            return v0_2.toString();
        } else {
            return p7;
        }
    }

    public static void y()
    {
        com.alibaba.android.arouter.facade.Postcard v0_2;
        if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isOutbotEarphoneMode()) {
            v0_2 = "/Ble/BleDeviceActivity";
        } else {
            v0_2 = "/Ble/EarphoneDeviceActivity";
        }
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build(v0_2).navigation();
        return;
    }

    public static void z(com.yunke.aioutbound.view.main.call.DialFragment p1, char p2)
    {
        int v2_2;
        if (p2 == 35) {
            v2_2 = Integer.valueOf(11);
        } else {
            if (p2 == 42) {
                v2_2 = Integer.valueOf(10);
            } else {
                switch (p2) {
                    case 48:
                        v2_2 = Integer.valueOf(0);
                        break;
                    case 49:
                        v2_2 = Integer.valueOf(1);
                        break;
                    case 50:
                        v2_2 = Integer.valueOf(2);
                        break;
                    case 51:
                        v2_2 = Integer.valueOf(3);
                        break;
                    case 52:
                        v2_2 = Integer.valueOf(4);
                        break;
                    case 53:
                        v2_2 = Integer.valueOf(5);
                        break;
                    case 54:
                        v2_2 = Integer.valueOf(6);
                        break;
                    case 55:
                        v2_2 = Integer.valueOf(7);
                        break;
                    case 56:
                        v2_2 = Integer.valueOf(8);
                        break;
                    case 57:
                        v2_2 = Integer.valueOf(9);
                        break;
                    default:
                        v2_2 = 0;
                }
            }
        }
        if (v2_2 != 0) {
            int v2_13 = v2_2.intValue();
            android.media.ToneGenerator v1_1 = p1.q;
            if (v1_1 != null) {
                v1_1.startTone(v2_13, 120);
            }
        }
        return;
    }

    public final void A(String p9, String p10)
    {
        ul.b();
        com.yunke.module_base.view.dialog.MessageDialog v0_6 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (v0_6.isNormalAppMode()) {
            if (!v0_6.isTutuMode()) {
                if (!tm2.g0()) {
                    if (!v0_6.isOutbotEarphoneMode()) {
                        if ((!s63.r()) || (tm2.Y(0))) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new v41(this, p9, p10, 0), 3, 0);
                            return;
                        } else {
                            com.yunke.module_base.view.dialog.MessageDialog v0_10 = new com.yunke.module_base.view.dialog.MessageDialog(this.getMContext()).onShow();
                            z41 v1_5 = this.getString(com.yunke.lib_common.R$string.dial_hint);
                            v1_5.getClass();
                            v0_10.setTitle(v1_5).setContent(this.getString(com.yunke.lib_common.R$string.dial_unmanaged_message)).setCancel(this.getString(com.yunke.lib_common.R$string.dial_continue_dial)).setConfirm(this.getString(com.yunke.lib_common.R$string.dial_use_local_phone)).setOnClickListener(new z41(this, p9, p10));
                            return;
                        }
                    } else {
                        com.yunke.module_base.view.dialog.MessageDialog v0_15 = this.getActivity();
                        if (((v0_15 == null) || ((!fc1.O.o(this.getMContext()).h()) || (!y35.C0(v0_15, "拨号")))) && ((v0_15 == null) || (!q40.F(v0_15, "拨号", 1)))) {
                            com.yunke.module_base.view.dialog.MessageDialog v0_18 = ((com.yunke.aioutbound.view.main.call.DialViewModel) this.viewModel());
                            if (v0_18 != null) {
                                android.content.Context v8_3 = this.requireContext();
                                v8_3.getClass();
                                v0_18.e(v8_3, p9, p10);
                            }
                        }
                    }
                } else {
                    com.yunke.module_base.view.dialog.MessageDialog v0_20 = ((com.yunke.aioutbound.view.main.call.DialViewModel) this.viewModel());
                    if (v0_20 != null) {
                        android.content.Context v8_4 = this.requireContext();
                        v8_4.getClass();
                        v0_20.e(v8_4, p9, p10);
                        return;
                    }
                }
            } else {
                com.yunke.module_base.view.dialog.MessageDialog v0_1 = ((com.yunke.aioutbound.view.main.call.DialViewModel) this.viewModel());
                if (v0_1 != null) {
                    android.content.Context v8_1 = this.requireContext();
                    v8_1.getClass();
                    v0_1.e(v8_1, p9, p10);
                    return;
                }
            }
        } else {
            com.yunke.module_base.view.dialog.MessageDialog v0_3 = ((com.yunke.aioutbound.view.main.call.DialViewModel) this.viewModel());
            if (v0_3 != null) {
                android.content.Context v8_2 = this.requireContext();
                v8_2.getClass();
                v0_3.e(v8_2, p9, p10);
                return;
            }
        }
        return;
    }

    public final void B()
    {
        android.widget.ImageButton v4_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v4_2 != null) {
            int v0_1;
            int v1 = 1;
            int v2 = 0;
            if ((!tm2.e0()) || (!c32.a())) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            if (v4_2.dialLayout.getVisibility() != 0) {
                v1 = 0;
            }
            if ((v0_1 == 0) || (v1 != 0)) {
                v2 = 8;
            }
            v4_2.ibSms.setVisibility(v2);
            return;
        } else {
            return;
        }
    }

    public final void C()
    {
        if (!this.A) {
            this.A = 1;
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_tutu_ready").observerSticky(this, 1, new z(20, new k41(this, 8)));
            return;
        } else {
            return;
        }
    }

    public final void E(String p7, boolean p8)
    {
        String v7_6 = kotlin.text.StringsKt.take(com.yunke.aioutbound.view.main.call.DialFragment.D(p7), this.n);
        if (v7_6.length() != 0) {
            int v8_20;
            if (this.r().length() != 0) {
                v8_20 = 0;
            } else {
                v8_20 = 1;
            }
            String v2_1 = this.u(v7_6);
            int v3_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v3_2 != 0) {
                int v3_3 = v3_2.tvPhone;
                if (v3_3 != 0) {
                    v3_3.setVisibility(0);
                }
            }
            int v3_5 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v3_5 != 0) {
                int v3_6 = v3_5.tvPhone;
                if (v3_6 != 0) {
                    v3_6.setText(v2_1);
                }
            }
            String v2_3 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v2_3 != null) {
                String v2_4 = v2_3.ibDelete;
                if (v2_4 != null) {
                    v2_4.setVisibility(0);
                }
            }
            com.yunke.lib_common.util.ToastUtils v0_6 = 0;
            if (v8_20 != 0) {
                int v3_9;
                int v8_27 = new com.yunke.lib_common.animation.AnimationUtil();
                String v2_5 = this.getMContext();
                int v3_8 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                if (v3_8 == 0) {
                    v3_9 = 0;
                } else {
                    v3_9 = v3_8.tvPhone;
                }
                v8_27.startAnimation(v2_5, v3_9, com.yunke.module_base.R$anim.view_in_from_down, 0);
            }
            String v7_7 = kotlin.text.StringsKt.P(v7_6, " ", "");
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.b)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.c)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.d)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.e)) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.f)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v7_7, this.g)) {
                                    v0_6 = this.m;
                                }
                            } else {
                                v0_6 = this.l;
                            }
                        } else {
                            v0_6 = this.k;
                        }
                    } else {
                        v0_6 = this.j;
                    }
                } else {
                    v0_6 = this.i;
                }
            } else {
                v0_6 = this.h;
            }
            String v7_9 = v0_6;
            if (v7_9 != null) {
                com.yunke.lib_common.util.ToastUtils v0_10 = this.getMContext().getPackageManager().getLaunchIntentForPackage(v7_9);
                if (v0_10 == null) {
                    com.yunke.lib_common.util.ToastUtils v0_11 = this.getTAG();
                    v0_11.getClass();
                    com.yunke.lib_common.util.LogUtil.e(v0_11, "App not found: ".concat(v7_9));
                    int v8_4 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                    if (v8_4 != 0) {
                        int v8_5 = v8_4.tvPhone;
                        if (v8_5 != 0) {
                            v8_5.setText("");
                        }
                    }
                    int v8_7 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                    if (v8_7 != 0) {
                        int v8_8 = v8_7.tvPhone;
                        if (v8_8 != 0) {
                            v8_8.setVisibility(8);
                        }
                    }
                    int v8_11 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                    if (v8_11 != 0) {
                        int v8_12 = v8_11.ibDelete;
                        if (v8_12 != 0) {
                            v8_12.setVisibility(8);
                        }
                    }
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getMContext(), this.getString(com.yunke.lib_common.R$string.dial_app_not_found), 0, 4, 0);
                    return;
                } else {
                    this.startActivity(v0_10);
                    int v8_15 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                    if (v8_15 != 0) {
                        int v8_16 = v8_15.tvPhone;
                        if (v8_16 != 0) {
                            v8_16.setText("");
                        }
                    }
                    int v8_18 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                    if (v8_18 != 0) {
                        int v8_19 = v8_18.tvPhone;
                        if (v8_19 != 0) {
                            v8_19.setVisibility(8);
                        }
                    }
                    int v8_22 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                    if (v8_22 != 0) {
                        int v8_23 = v8_22.ibDelete;
                        if (v8_23 != 0) {
                            v8_23.setVisibility(8);
                            return;
                        }
                    }
                }
            }
        } else {
            if (p8 != 0) {
                String v7_4 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                if (v7_4 != null) {
                    String v7_5 = v7_4.tvPhone;
                    if (v7_5 != null) {
                        v7_5.setText("");
                    }
                }
                this.q();
                return;
            }
        }
        return;
    }

    public final void F()
    {
        android.widget.LinearLayout v0_5 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.LinearLayout v0_9 = v0_5.ibDial;
            if (v0_9 != null) {
                v0_9.setVisibility(8);
            }
        }
        android.widget.LinearLayout v0_1 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.ibSms;
            if (v0_2 != null) {
                v0_2.setVisibility(8);
            }
        }
        int v2_2;
        android.widget.LinearLayout v0_4 = new com.yunke.lib_common.animation.AnimationUtil();
        int v1_0 = this.getMContext();
        int v2_1 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.dialLayout;
        }
        v0_4.startAnimation(v1_0, v2_2, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.LinearLayout v0_7 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_7 != null) {
            android.widget.LinearLayout v0_8 = v0_7.dialLayout;
            if (v0_8 != null) {
                v0_8.setVisibility(0);
            }
        }
        this.s();
        return;
    }

    public final void G(String p8, String p9)
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_11;
        if (!this.B) {
            v0_11 = (this.x().isEmpty() ^ 1);
        } else {
            v0_11 = 0;
        }
        if (v0_11 == null) {
            this.A(p8, p9);
            return;
        } else {
            java.util.ArrayList v1 = this.x();
            if (!v1.isEmpty()) {
                com.yunke.module_base.view.dialog.MessageDialog v0_3 = kotlin.collections.CollectionsKt.o(v1, "、", 0, 0, new t70(this, 20), 30);
                y41 v2_4 = new com.yunke.module_base.view.dialog.MessageDialog(this.getMContext()).onShow().setTitle("权限提示");
                StringBuilder v3_4 = new StringBuilder("检测到未授予【");
                v3_4.append(v0_3);
                v3_4.append("】权限，可能导致本通的通话记录、录音无法正常上传到后台。\n\n你可以先去授权，也可以忽略并继续拨号（继续拨号将以兜底方式生成通话标识）。");
                v2_4.setContent(v3_4.toString()).setCancel(this.getString(com.yunke.lib_common.R$string.special_perm_go_grant)).setConfirm("忽略并继续").setOnClickListener(new y41(this, p8, p9, v1));
                return;
            } else {
                this.A(p8, p9);
                return;
            }
        }
    }

    public final void H()
    {
        try {
            rs v1_2 = pq.o.l(this.getMContext()).a;
        } catch (Exception) {
            this.x = 0;
            return;
        }
        if (v1_2.P != this.x) {
            this.x = 0;
            return;
        } else {
            v1_2.P = 0;
            this.x = 0;
            return;
        }
    }

    public final void I(lr p7)
    {
        android.widget.ImageButton v0_1 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibBluetooth;
            if (v0_2 != null) {
                boolean v7_2;
                if (!(p7 instanceof fr)) {
                    if ((!(p7 instanceof gr)) && ((!(p7 instanceof kr)) && (!(p7 instanceof jr)))) {
                        v7_2 = 0;
                    } else {
                        v7_2 = 1;
                    }
                } else {
                    if (!this.w) {
                    } else {
                        v7_2 = 2;
                    }
                }
                int v6_1 = this.requireContext();
                v6_1.getClass();
                int v6_4 = -14575885;
                if (!pq.o.l(v6_1).a.N0) {
                    if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isOutbotBtMode()) {
                        v0_2.setImageTintList(0);
                        if (v7_2 == 1) {
                            int v6_6 = co3.ic_bluetooth_connecting;
                        } else {
                            if (v7_2 == 2) {
                                v6_6 = co3.ic_bluetooth_connected;
                            } else {
                                v6_6 = co3.ic_bluetooth_disconnected;
                            }
                        }
                        v0_2.setImageResource(v6_6);
                    } else {
                        v0_2.setImageResource(co3.ic_outbot_bt);
                        if (v7_2 != 1) {
                            if (v7_2 == 2) {
                                v6_4 = -11751600;
                            } else {
                                v6_4 = -6381922;
                            }
                        }
                        v0_2.setImageTintList(android.content.res.ColorStateList.valueOf(v6_4));
                    }
                } else {
                    v0_2.setImageResource(co3.ic_usb);
                    if (v7_2 != 1) {
                        if (v7_2 == 2) {
                            v6_4 = -11751600;
                        } else {
                            v6_4 = -6381922;
                        }
                    }
                    v0_2.setImageTintList(android.content.res.ColorStateList.valueOf(v6_4));
                }
            }
        }
        return;
    }

    public final void J(mb1 p2)
    {
        android.widget.ImageButton v1_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v1_2 != null) {
            android.widget.ImageButton v1_3 = v1_2.ibBluetooth;
            if (v1_3 != null) {
                int v2_2;
                v1_3.setImageResource(co3.ic_outbot_earphone);
                if ((!p2.c()) || ((p2.h != 0) && (p2.m == null))) {
                    if (!p2.c()) {
                        int v2_1 = p2.a;
                        if ((v2_1 != bb1.e) && ((v2_1 != bb1.c) && ((v2_1 != bb1.d) && (v2_1 != bb1.b)))) {
                            v2_2 = -6381922;
                        } else {
                            v2_2 = -14575885;
                        }
                    } else {
                        v2_2 = -11751600;
                    }
                } else {
                    v2_2 = -26624;
                }
                v1_3.setImageTintList(android.content.res.ColorStateList.valueOf(v2_2));
            }
        }
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.call.CallLogAdapter(this);
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        super.initData();
        kotlinx.coroutines.CoroutineScope v0_16 = this.getMContext().getSystemService("vibrator");
        v0_16.getClass();
        this.p = ((android.os.Vibrator) v0_16);
        java.util.WeakHashMap v2_0 = 8;
        this.q = new android.media.ToneGenerator(8, 80);
        kotlinx.coroutines.CoroutineScope v0_4 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_4 != null) {
            kotlinx.coroutines.CoroutineScope v0_5 = v0_4.rvDial;
            if (v0_5 != null) {
                c51 v3_2 = this.getMContext();
                v3_2.getClass();
                v0_5.setLayoutManager(new com.yunke.aioutbound.view.main.call.NoScrollGridLayoutManager(v3_2, 3));
            }
        }
        kotlinx.coroutines.CoroutineScope v0_8 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_8 != null) {
            kotlinx.coroutines.CoroutineScope v0_9 = v0_8.rvDial;
            if (v0_9 != null) {
                v0_9.setNestedScrollingEnabled(0);
            }
        }
        kotlinx.coroutines.CoroutineScope v0_11 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_11 != null) {
            kotlinx.coroutines.CoroutineScope v0_12 = v0_11.rvDial;
            if (v0_12 != null) {
                v0_12.setOverScrollMode(2);
            }
        }
        kotlinx.coroutines.CoroutineScope v0_14 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_14 != null) {
            kotlinx.coroutines.CoroutineScope v0_15 = v0_14.rvDial;
            if (v0_15 != null) {
                v0_15.setAdapter(((com.yunke.aioutbound.view.main.call.DialAdapter) this.a.getValue()));
            }
        }
        kotlinx.coroutines.CoroutineScope v0_18 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_18 != null) {
            kotlinx.coroutines.CoroutineScope v0_19 = v0_18.refreshLayout;
            if (v0_19 != null) {
                v0_19.setEnableLoadMore(0);
            }
        }
        this.w();
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()) {
            kotlinx.coroutines.CoroutineScope v0_23 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v0_23 != null) {
                kotlinx.coroutines.CoroutineScope v0_25 = v0_23.ibTutu;
                if (v0_25 != null) {
                    if (gp4.h) {
                        v2_0 = 0;
                    }
                    v0_25.setVisibility(v2_0);
                }
            }
            this.C();
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_call_end").observe(this, new z(20, new k41(this, 9)));
        } else {
            kotlinx.coroutines.CoroutineScope v0_30 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v0_30 != null) {
                kotlinx.coroutines.CoroutineScope v0_31 = v0_30.ibTutu;
                if (v0_31 != null) {
                    v0_31.setVisibility(8);
                }
            }
        }
        this.B();
        kotlinx.coroutines.CoroutineScope v0_33 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_33 != null) {
            kotlinx.coroutines.CoroutineScope v0_0 = v0_33.getRoot();
            if (v0_0 != null) {
                if (this.s == null) {
                    this.s = Integer.valueOf(v0_0.getPaddingTop());
                    this.t = Integer.valueOf(v0_0.getPaddingLeft());
                    this.u = Integer.valueOf(v0_0.getPaddingRight());
                    this.v = Integer.valueOf(v0_0.getPaddingBottom());
                }
                cx4.u(v0_0, new b31(this, v0_0));
                ax4.c(v0_0);
            }
        }
        com.yunke.aioutbound.view.main.call.DialViewModel v6_2 = ((com.yunke.aioutbound.view.main.call.DialViewModel) this.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getDefault(), 0, new c51(v6_2, 0), 2, 0);
        }
        return;
    }

    public final void loadData()
    {
        if (af2.m(this.getMContext(), "android.permission.READ_CALL_LOG") == 0) {
            String v0_6 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v0_6 != null) {
                String v0_1 = v0_6.refreshLayout;
                if (v0_1 != null) {
                    v0_1.autoRefresh();
                }
            }
            String v2_1 = this.getTAG();
            v2_1.getClass();
            com.yunke.lib_common.util.LogUtil.w(v2_1, "通讯录  refreshLayout?.autoRefresh()");
            return;
        } else {
            af2.e0(this.getMActivity(), new String[] {"android.permission.READ_CALL_LOG"}), 1);
            return;
        }
    }

    public final void onDestroy()
    {
        this.H();
        super.onDestroy();
        int v0_0 = this.q;
        if (v0_0 != 0) {
            v0_0.release();
        }
        this.q = 0;
        return;
    }

    public final void onDestroyView()
    {
        this.H();
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0_1 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_1 != null) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v0_2 = v0_1.getRoot();
            if (v0_2 != null) {
                cx4.u(v0_2, 0);
            }
        }
        super.onDestroyView();
        return;
    }

    public final void onItemClick(android.view.View p4, int p5, Object p6)
    {
        p4.getClass();
        ((com.yunke.module_api.bean.CallLogBean) p6).getClass();
        String v4_6 = p4.getId();
        String v1 = "";
        if (v4_6 != jo3.ibCall) {
            if (v4_6 != jo3.ibAddWx) {
                if (v4_6 != jo3.ibWhatsApp) {
                    android.content.Context v3_1 = this.getMContext();
                    String v4_2 = new android.os.Bundle();
                    v4_2.putString("phoneNumber", ((com.yunke.module_api.bean.CallLogBean) p6).getNumber());
                    ee.z(v3_1, "/App/CallDetailActivity", v4_2, v3_1);
                    return;
                } else {
                    String v4_3 = ((com.yunke.module_api.bean.CallLogBean) p6).getNumber();
                    if (v4_3 == null) {
                        v4_3 = "";
                    }
                    String v4_4 = kotlin.text.StringsKt.P(v4_3, " ", "");
                    if (v4_4.length() > 0) {
                        r05.a(this.getMContext(), v4_4);
                    }
                }
            } else {
                if ((((com.yunke.module_api.bean.CallLogBean) p6).getType() != 1) && (((com.yunke.module_api.bean.CallLogBean) p6).getType() != 3)) {
                    String v4_8 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
                } else {
                    v4_8 = com.yunke.module_api.bean.CallTypeEnum.CALL_IN;
                }
                String v4_10 = tm2.o(v4_8.getType(), com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType());
                if (v4_10 != null) {
                    android.content.Context v3_3 = this.getMContext();
                    String v5_9 = ((com.yunke.module_api.bean.CallLogBean) p6).getName();
                    if (v5_9 == null) {
                        v5_9 = "";
                    }
                    String v6_3 = ((com.yunke.module_api.bean.CallLogBean) p6).getNumber();
                    if (v6_3 != null) {
                        v1 = v6_3;
                    }
                    p35.a(v3_3, v5_9, v1, v4_10);
                    return;
                }
            }
        } else {
            String v4_13;
            String v4_11 = ((com.yunke.module_api.bean.CallLogBean) p6).getName();
            if ((v4_11 == null) || (v4_11.length() <= 0)) {
                v4_13 = ((com.yunke.module_api.bean.CallLogBean) p6).getNumber();
            } else {
                v4_13 = ((com.yunke.module_api.bean.CallLogBean) p6).getName();
            }
            com.yunke.lib_common.util.LogUtil.w("CallTaskQueue", "addTask  0000000  ");
            String v5_11 = ((com.yunke.module_api.bean.CallLogBean) p6).getNumber();
            if (v5_11 == null) {
                v5_11 = "";
            }
            String v5_12 = kotlin.text.StringsKt.P(v5_11, " ", "");
            if (v5_12.length() != 0) {
                if (v4_13 == null) {
                    v4_13 = v5_12;
                }
                this.G(v5_12, v4_13);
                return;
            }
        }
        return;
    }

    public final void onPause()
    {
        this.H();
        super.onPause();
        return;
    }

    public final void onResume()
    {
        String v0_0 = pq.o;
        super.onResume();
        qh v1_2 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if ((v1_2.isBleOutbotAudioMode()) || ((v1_2.isTutuMode()) && (!gp4.h))) {
            qh v1_0 = this.y;
            if ((v1_0 != null) && (v1_0 != v0_0.l(this.getMContext()))) {
                qh v1_1 = this.getTAG();
                v1_1.getClass();
                com.yunke.lib_common.util.LogUtil.w(v1_1, "onResume: BleAudioBridge 已重建（退出登录后），重新订阅蓝牙图标状态");
                this.w();
            }
            String v0_2 = v0_0.l(this.getMContext()).a;
            qh v1_4 = this.x;
            if ((v1_4 == null) || (v0_2.P != v1_4)) {
                qh v1_6 = new qh(this, 9);
                this.x = v1_6;
                v0_2.P = v1_6;
                return;
            }
        }
        return;
    }

    public final void q()
    {
        int v4_3;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getMContext();
        int v4_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v4_2 == 0) {
            v4_3 = 0;
        } else {
            v4_3 = v4_2.tvPhone;
        }
        v0_1.startAnimation(v1, v4_3, com.yunke.module_base.R$anim.view_out_from_down, new n41());
        return;
    }

    public final String r()
    {
        String v2_3;
        String v2_4 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v2_4 == null) {
            v2_3 = 0;
        } else {
            String v2_5 = v2_4.tvPhone;
            if (v2_5 == null) {
            } else {
                String v2_6 = v2_5.getText();
                if (v2_6 == null) {
                } else {
                    String v2_2 = v2_6.toString();
                    if (v2_2 == null) {
                    } else {
                        v2_3 = kotlin.text.StringsKt.P(v2_2, " ", "");
                    }
                }
            }
        }
        if (v2_3 != null) {
            return v2_3;
        } else {
            return "";
        }
    }

    public final void s()
    {
        com.yunke.lib_common.animation.AnimationUtil v0_3 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_3 != null) {
            com.yunke.lib_common.animation.AnimationUtil v0_4 = v0_3.dialLayout;
            if ((v0_4 != null) && (v0_4.getVisibility() == 8)) {
                int v4_3;
                com.yunke.lib_common.animation.AnimationUtil v0_2 = new com.yunke.lib_common.animation.AnimationUtil();
                android.content.Context v1_0 = this.getMContext();
                int v4_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                if (v4_2 == 0) {
                    v4_3 = 0;
                } else {
                    v4_3 = v4_2.ibDial;
                }
                v0_2.startAnimation(v1_0, v4_3, com.yunke.module_base.R$anim.view_in_from_down2, 0);
            }
        }
        return;
    }

    public final void setListener()
    {
        a9 v1_18;
        super.setListener();
        android.widget.EditText v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        a9 v1_9 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        int v2_0 = 0;
        if (v1_9 == null) {
            v1_18 = 0;
        } else {
            v1_18 = v1_9.dialLayout;
        }
        v0_0.setOnTouchListener(v1_18, new g70(20));
        a9 v1_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if ((v1_0.isBleOutbotAudioMode()) || (v1_0.isOutbotEarphoneMode())) {
            a9 v1_4;
            a9 v1_3 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v1_3 == null) {
                v1_4 = 0;
            } else {
                v1_4 = v1_3.ibBluetooth;
            }
            v0_0.setOnClickListener(v1_4, new g70(this, 21));
        }
        a9 v1_8;
        a9 v1_7 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.ibDial;
        }
        a9 v1_12;
        v0_0.setOnTouchListener(v1_8, new j41(this, 2));
        a9 v1_11 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v1_11 == null) {
            v1_12 = 0;
        } else {
            v1_12 = v1_11.ibSms;
        }
        v0_0.setOnTouchListener(v1_12, new j41(this, 3));
        a9 v1_14 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v1_14 != null) {
            v2_0 = v1_14.ibCustomTask;
        }
        v0_0.setOnTouchListener(v2_0, new j41(this, 4));
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.ibDelete;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new t01(this, 1));
            }
        }
        android.widget.EditText v0_5 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.EditText v0_6 = v0_5.ibDelete;
            if (v0_6 != null) {
                v0_6.setOnLongClickListener(new m41(this, 0));
            }
        }
        android.widget.EditText v0_8 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_8 != null) {
            android.widget.EditText v0_9 = v0_8.tvPhone;
            if (v0_9 != null) {
                v0_9.setOnLongClickListener(new m41(this, 1));
            }
        }
        android.widget.EditText v0_11 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
        if (v0_11 != null) {
            android.widget.EditText v0_12 = v0_11.searchView;
            if (v0_12 != null) {
                android.widget.EditText v0_13 = v0_12.etSearch;
                if (v0_13 != null) {
                    v0_13.addTextChangedListener(new a9(this, 8));
                }
            }
        }
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_0 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_0.with("event_device_mode_changed").observe(this, new z(20, new k41(this, 0)));
        v0_0.with("event_sip_mode_changed").observe(this, new z(20, new k41(this, 1)));
        v0_0.with("event_sip_account_changed").observe(this, new z(20, new k41(this, 2)));
        v0_0.with("event_khb_bind_invalid").observe(this, new z(20, new k41(this, 3)));
        k41 v1_9 = ((com.yunke.aioutbound.view.main.call.DialViewModel) this.viewModel());
        if (v1_9 != null) {
            k41 v1_10 = v1_9.b;
            if (v1_10 != null) {
                v1_10.observe(this, new z(20, new k41(this, 4)));
            }
        }
        k41 v1_12 = ((com.yunke.aioutbound.view.main.call.DialViewModel) this.viewModel());
        if (v1_12 != null) {
            k41 v1_13 = v1_12.a;
            if (v1_13 != null) {
                v1_13.observe(this, new z(20, new k41(this, 5)));
            }
        }
        v0_0.with("event_call_end").observe(this, new z(20, new k41(this, 6)));
        v0_0.with("event_custom_task_result").observe(this, new z(20, new k41(this, 7)));
        return;
    }

    public final String t(String p6)
    {
        if (p6.length() > 1) {
            int v2 = 3;
            int v3 = 0;
            if (kotlin.text.StringsKt.Y(p6, "+")) {
                String v5_7 = kotlin.text.StringsKt.r(p6);
                while (v3 < v5_7.length()) {
                    if (Character.isDigit(v5_7.charAt(v3))) {
                        v3++;
                    }
                    return p6;
                }
                return "+".concat(com.yunke.aioutbound.view.main.call.DialFragment.v(v5_7, new int[] {3, 4, 4, 4})));
            }
            while (v3 < p6.length()) {
                if (Character.isDigit(p6.charAt(v3))) {
                    v3++;
                }
            }
            if (!kotlin.text.StringsKt.Y(p6, "1")) {
                if (kotlin.text.StringsKt.Y(p6, "0")) {
                    if ((p6.length() < 3) || (!this.o.contains(kotlin.text.StringsKt.take(p6, 3)))) {
                        v2 = 4;
                    }
                    return com.yunke.aioutbound.view.main.call.DialFragment.v(p6, new int[] {v2, 4, 4}));
                }
            } else {
                return com.yunke.aioutbound.view.main.call.DialFragment.v(p6, new int[] {3, 4, 4}));
            }
        }
        return p6;
    }

    public final String u(String p6)
    {
        if ((p6.length() > 1) && ((!kotlin.text.StringsKt.Y(p6, "*")) && (!kotlin.text.StringsKt.Y(p6, "#")))) {
            String v0_2 = p6.length();
            int v2 = 0;
            while (v2 < v0_2) {
                char v3 = p6.charAt(v2);
                if ((v3 != 44) && (v3 != 59)) {
                    v2++;
                }
                if (v2 < 0) {
                    return this.t(p6);
                } else {
                    return this.t(p6.substring(0, v2)).concat(p6.substring(v2));
                }
            }
            v2 = -1;
        } else {
            return p6;
        }
    }

    public final void w()
    {
        String v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        int v2_2 = 0;
        if (!v0_0.isOutbotEarphoneMode()) {
            if ((!v0_0.isBleOutbotAudioMode()) && ((!v0_0.isTutuMode()) || (gp4.h))) {
                this = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                if (this != null) {
                    this = this.ibBluetooth;
                    if (this != null) {
                        this.setVisibility(8);
                        return;
                    }
                }
            } else {
                String v0_13 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
                if (v0_13 != null) {
                    String v0_14 = v0_13.ibBluetooth;
                    if (v0_14 != null) {
                        v0_14.setVisibility(0);
                    }
                }
                String v0_16 = pq.o.l(this.getMContext());
                qh v1_10 = this.z;
                androidx.lifecycle.LifecycleCoroutineScope v4_2 = v1_10.size();
                while (v2_2 < v4_2) {
                    int v5_3 = v1_10.get(v2_2);
                    v2_2++;
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(((kotlinx.coroutines.Job) v5_3), 0, 1, 0);
                }
                this.z.clear();
                this.y = v0_16;
                qh v1_12 = v0_16.a;
                this.w = v1_12.M;
                this.I(((lr) v1_12.c.getValue()));
                this.z.add(kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new q41(v0_16, this, 0), 3, 0));
                this.z.add(kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new s41(v0_16, this, 0), 3, 0));
                String v0_17 = v0_16.a;
                qh v1_19 = this.x;
                if ((v1_19 == null) || (v0_17.P != v1_19)) {
                    qh v1_21 = new qh(this, 9);
                    this.x = v1_21;
                    v0_17.P = v1_21;
                    return;
                }
            }
            return;
        } else {
            String v0_3 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v0_3 != null) {
                String v0_4 = v0_3.ibBluetooth;
                if (v0_4 != null) {
                    v0_4.setVisibility(0);
                }
            }
            qh v1_2;
            qh v1_1 = ((com.yunke.aioutbound.databinding.FragmentDialBinding) this.viewBinding());
            if (v1_1 == null) {
                v1_2 = 0;
            } else {
                v1_2 = v1_1.ibBluetooth;
            }
            com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_2, new g70(this, 22));
            try {
                String v0_8 = fc1.O.o(this.getMContext());
                this.J(((mb1) v0_8.j.getValue()));
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new u41(v0_8, this, 0), 3, 0);
                return;
            } catch (String v0_9) {
                String v10_1 = this.getTAG();
                v10_1.getClass();
                ec4.n("Init earphone button failed: ", v0_9.getMessage(), v10_1);
                return;
            }
        }
    }

    public final java.util.ArrayList x()
    {
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        java.util.Iterator v0_1 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {"android.permission.READ_CALL_LOG", "android.permission.RECORD_AUDIO"}))).iterator();
        while (v0_1.hasNext()) {
            Object v2_1 = v0_1.next();
            if (af2.m(this.getMContext(), ((String) v2_1)) != 0) {
                v1_2.add(v2_1);
            }
        }
        return v1_2;
    }
}

package com.yunke.lib_call.ble;
public final class BtDataModeDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int h;
    public final pq a;
    public final kotlinx.coroutines.CoroutineScope b;
    public Byte c;
    public Byte d;
    public byte e;
    public kotlinx.coroutines.Job f;
    public kotlinx.coroutines.Job g;

    public BtDataModeDialog(android.content.Context p1, pq p2, kotlinx.coroutines.CoroutineScope p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        super(p1);
        super.a = p2;
        super.b = p3;
        return;
    }

    public static final Object c(com.yunke.lib_call.ble.BtDataModeDialog p12, byte p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        String v0_1;
        p12.getClass();
        if (!(p14 instanceof com.yunke.lib_call.ble.b)) {
            v0_1 = new com.yunke.lib_call.ble.b(p12, p14);
        } else {
            v0_1 = ((com.yunke.lib_call.ble.b) p14);
            String v1_2 = ((com.yunke.lib_call.ble.b) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.ble.b) p14).label = (v1_2 - -2147483648);
            }
        }
        long v2_6;
        String v14_6;
        String v14_4 = v0_1.result;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_1.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_4);
            if (p13 != 3) {
                v14_6 = 0;
            } else {
                v14_6 = 1;
            }
            long v2_2;
            if (v14_6 == null) {
                long v9_0 = new Object[0];
                v2_2 = p12.j(com.yunke.lib_common.R$string.bt_data_mode_rebooting, v9_0);
            } else {
                long v9_1 = new Object[0];
                v2_2 = p12.j(com.yunke.lib_common.R$string.bt_data_mode_rebooting_usb, v9_1);
            }
            p12.i(v2_2, 1);
            long v2_5 = new v10(p12, 0);
            v0_1.B$0 = p13;
            v0_1.I$0 = v14_6;
            v0_1.label = 1;
            v2_6 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(30000, v2_5, v0_1);
            if (v2_6 != v1_1) {
                long v2_8;
                if (v2_6 == 0) {
                    v2_8 = 0;
                } else {
                    v2_8 = 1;
                }
                if (v2_8 != 0) {
                    o10 v5_2 = new o10(p12, 0);
                    v0_1.B$0 = p13;
                    v0_1.I$0 = v14_6;
                    v0_1.I$1 = v2_8;
                    v0_1.label = 2;
                    v14_4 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(1500, new r10(v5_2, p12, 0), v0_1);
                    if (v14_4 == v1_1) {
                        return v1_1;
                    }
                } else {
                    String v13_15;
                    if (((byte) p13) != 0) {
                        if (((byte) p13) != 1) {
                            if (((byte) p13) != 2) {
                                if (((byte) p13) != 3) {
                                    v13_15 = ee.i("UNKNOWN(0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(((byte) p13))}), 1)), ")");
                                } else {
                                    v13_15 = "USB";
                                }
                            } else {
                                v13_15 = "DUAL";
                            }
                        } else {
                            v13_15 = "BLE";
                        }
                    } else {
                        v13_15 = "CLASSIC";
                    }
                    String v13_1;
                    com.yunke.lib_common.util.LogUtil.w("BtDataModeDialog", "数据通道切换后等待重连超时(30000ms) target=".concat(v13_15));
                    if (v14_6 == null) {
                        String v14_1 = new Object[0];
                        v13_1 = p12.j(com.yunke.lib_common.R$string.bt_data_mode_reconnect_timeout, v14_1);
                    } else {
                        String v14_2 = new Object[0];
                        v13_1 = p12.j(com.yunke.lib_common.R$string.bt_data_mode_reconnect_timeout_usb, v14_2);
                    }
                    p12.i(v13_1, 0);
                    p12.g(0);
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                String v13_9 = v0_1.I$0;
                long v2_7 = v0_1.B$0;
                kotlin.ResultKt.throwOnFailure(v14_4);
                v14_6 = v13_9;
                p13 = v2_7;
                v2_6 = v14_4;
            } else {
                if (v2_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p13 = v0_1.B$0;
                    kotlin.ResultKt.throwOnFailure(v14_4);
                }
            }
        }
        String v0_2;
        String v14_3 = ((vs) v14_4);
        if (v14_3 == null) {
            v0_2 = ((byte) p13);
        } else {
            v0_2 = ((byte) v14_3.a);
        }
        p12.c = kotlin.coroutines.jvm.internal.Boxing.boxByte(v0_2);
        if (v14_3 != null) {
            p13 = v14_3.b;
        }
        String v13_7;
        p12.d = kotlin.coroutines.jvm.internal.Boxing.boxByte(((byte) p13));
        String v0_5 = p12.c;
        v0_5.getClass();
        p12.k(p12.j(com.yunke.lib_common.R$string.bt_data_mode_switched_to, new Object[] {p12.e(v0_5.byteValue())})));
        if (v14_3 == null) {
            v13_7 = "未确认(按目标值处理)";
        } else {
            v13_7 = v14_3.a();
        }
        com.yunke.lib_common.util.LogUtil.i("BtDataModeDialog", "数据通道切换完成，cur=".concat(v13_7));
        p12.dismiss();
        return kotlin.Unit.INSTANCE;
    }

    public final void d(byte p10)
    {
        this.h(0);
        this.g(0);
        kotlinx.coroutines.Job v0_1 = new Object[0];
        this.i(this.j(com.yunke.lib_common.R$string.bt_data_mode_switching, v0_1), 1);
        kotlinx.coroutines.Job v0_3 = this.g;
        if (v0_3 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_3, 0, 1, 0);
        }
        this.g = kotlinx.coroutines.BuildersKt.launch$default(this.b, 0, 0, new s10(this, p10, 0), 3, 0);
        return;
    }

    public final String e(byte p3)
    {
        if (p3 != 0) {
            if (p3 != 1) {
                if (p3 != 2) {
                    if (p3 != 3) {
                        Object[] v0_5 = new Object[0];
                        return this.j(com.yunke.lib_common.R$string.bt_data_mode_unknown, v0_5);
                    } else {
                        Object[] v0_1 = new Object[0];
                        return this.j(com.yunke.lib_common.R$string.bt_data_mode_usb, v0_1);
                    }
                } else {
                    Object[] v0_2 = new Object[0];
                    return this.j(com.yunke.lib_common.R$string.bt_data_mode_dual, v0_2);
                }
            } else {
                Object[] v0_3 = new Object[0];
                return this.j(com.yunke.lib_common.R$string.bt_data_mode_ble, v0_3);
            }
        } else {
            Object[] v0_4 = new Object[0];
            return this.j(com.yunke.lib_common.R$string.bt_data_mode_classic, v0_4);
        }
    }

    public final void f(byte p5)
    {
        this.e = p5;
        int v0_7 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        int v1 = 0;
        if (v0_7 != 0) {
            int v0_9 = v0_7.optionClassic;
            if (v0_9 != 0) {
                int v3_0;
                if (p5 != 0) {
                    v3_0 = 0;
                } else {
                    v3_0 = 1;
                }
                v0_9.setSelected(v3_0);
            }
        }
        int v0_1 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            int v0_2 = v0_1.optionBle;
            if (v0_2 != 0) {
                int v3_1;
                if (p5 != 1) {
                    v3_1 = 0;
                } else {
                    v3_1 = 1;
                }
                v0_2.setSelected(v3_1);
            }
        }
        int v0_5 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_5 != 0) {
            int v0_6 = v0_5.optionUsb;
            if (v0_6 != 0) {
                int v3_3;
                if (p5 != 3) {
                    v3_3 = 0;
                } else {
                    v3_3 = 1;
                }
                v0_6.setSelected(v3_3);
            }
        }
        android.widget.LinearLayout v4_2 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v4_2 != null) {
            android.widget.LinearLayout v4_3 = v4_2.optionDual;
            if (v4_3 != null) {
                if (p5 == 2) {
                    v1 = 1;
                }
                v4_3.setSelected(v1);
            }
        }
        return;
    }

    public final void g(boolean p1)
    {
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                int v1_1;
                v0_3.setEnabled(p1);
                if (p1 == 0) {
                    v1_1 = 1056964608;
                } else {
                    v1_1 = 1065353216;
                }
                v0_3.setAlpha(v1_1);
            }
        }
        return;
    }

    public final void h(boolean p3)
    {
        int v0;
        if (!p3) {
            v0 = 1056964608;
        } else {
            v0 = 1065353216;
        }
        android.widget.LinearLayout v1_7 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v1_7 != null) {
            android.widget.LinearLayout v1_8 = v1_7.optionClassic;
            if (v1_8 != null) {
                v1_8.setEnabled(p3);
                v1_8.setAlpha(v0);
            }
        }
        android.widget.LinearLayout v1_1 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v1_1 != null) {
            android.widget.LinearLayout v1_2 = v1_1.optionBle;
            if (v1_2 != null) {
                v1_2.setEnabled(p3);
                v1_2.setAlpha(v0);
            }
        }
        android.widget.LinearLayout v1_4 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v1_4 != null) {
            android.widget.LinearLayout v1_5 = v1_4.optionUsb;
            if (v1_5 != null) {
                v1_5.setEnabled(p3);
                v1_5.setAlpha(v0);
            }
        }
        android.widget.LinearLayout v2_2 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v2_2 != null) {
            android.widget.LinearLayout v2_3 = v2_2.optionDual;
            if (v2_3 != null) {
                v2_3.setEnabled(p3);
                v2_3.setAlpha(v0);
            }
        }
        return;
    }

    public final void i(String p3, boolean p4)
    {
        android.widget.TextView v0_3 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        int v1 = 0;
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.layoutStatus;
            if (v0_4 != null) {
                v0_4.setVisibility(0);
            }
        }
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvStatus;
            if (v0_2 != null) {
                v0_2.setText(p3);
            }
        }
        android.widget.ProgressBar v2_2 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v2_2 != null) {
            android.widget.ProgressBar v2_3 = v2_2.progressStatus;
            if (v2_3 != null) {
                if (!p4) {
                    v1 = 8;
                }
                v2_3.setVisibility(v1);
            }
        }
        return;
    }

    public final void initData()
    {
        int v3_1;
        dx v0_2 = this.a.a.Q;
        if ((v0_2 == null) || ((v0_2.d != 16) || (v0_2.a("1.1.4") < 0))) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        String v4_1 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v4_1 != null) {
            String v4_2 = v4_1.optionUsb;
            if (v4_2 != null) {
                String v5_0;
                if (v3_1 == 0) {
                    v5_0 = 8;
                } else {
                    v5_0 = 0;
                }
                v4_2.setVisibility(v5_0);
            }
        }
        if (v3_1 == 0) {
            dx v0_3;
            if (v0_2 == null) {
                v0_3 = "未知";
            } else {
                v0_3 = v0_2.c;
            }
            ee.B("固件 ", v0_3, " 低于 1.1.4，隐藏 USB 数据模式选项", "BtDataModeDialog");
        }
        dx v0_5 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_5 != null) {
            dx v0_6 = v0_5.optionClassic;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new l10(this, 0));
            }
        }
        dx v0_8 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_8 != null) {
            dx v0_9 = v0_8.optionBle;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new l10(this, 1));
            }
        }
        dx v0_11 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_11 != null) {
            dx v0_12 = v0_11.optionUsb;
            if (v0_12 != null) {
                v0_12.setOnClickListener(new l10(this, 2));
            }
        }
        dx v0_14 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_14 != null) {
            dx v0_15 = v0_14.optionDual;
            if (v0_15 != null) {
                v0_15.setOnClickListener(new l10(this, 3));
            }
        }
        dx v0_17 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_17 != null) {
            dx v0_18 = v0_17.tvCancel;
            if (v0_18 != null) {
                v0_18.setOnClickListener(new l10(this, 4));
            }
        }
        dx v0_20 = ((com.yunke.module_call.databinding.DialogBtDataModeBinding) this.getMViewBinding());
        if (v0_20 != null) {
            dx v0_21 = v0_20.tvConfirm;
            if (v0_21 != null) {
                v0_21.setOnClickListener(new l10(this, 5));
            }
        }
        this.setOnDismissListener(new dx(this, 1));
        return;
    }

    public final varargs String j(int p2, Object[] p3)
    {
        String v1_1;
        int v0_0 = p3.length;
        String v1_2 = this.getContext();
        if (v0_0 != 0) {
            v1_1 = v1_2.getString(p2, java.util.Arrays.copyOf(p3, p3.length));
        } else {
            v1_1 = v1_2.getString(p2);
        }
        v1_1.getClass();
        return v1_1;
    }

    public final void k(String p2)
    {
        android.widget.Toast.makeText(this.getContext(), p2, 0).show();
        return;
    }
}

package com.yunke.lib_call.ble;
public final class UacProfileDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int g;
    public final pq a;
    public final kotlinx.coroutines.CoroutineScope b;
    public Byte c;
    public byte d;
    public kotlinx.coroutines.Job e;
    public kotlinx.coroutines.Job f;

    public UacProfileDialog(android.content.Context p1, pq p2, kotlinx.coroutines.CoroutineScope p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        super(p1);
        super.a = p2;
        super.b = p3;
        return;
    }

    public static final Object c(com.yunke.lib_call.ble.UacProfileDialog p9, byte p10, kotlin.coroutines.jvm.internal.ContinuationImpl p11)
    {
        String v0_1;
        p9.getClass();
        if (!(p11 instanceof com.yunke.lib_call.ble.c)) {
            v0_1 = new com.yunke.lib_call.ble.c(p9, p11);
        } else {
            v0_1 = ((com.yunke.lib_call.ble.c) p11);
            String v1_2 = ((com.yunke.lib_call.ble.c) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.ble.c) p11).label = (v1_2 - -2147483648);
            }
        }
        String v11_2 = v0_1.result;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_1.label;
        if (v2_0 == 0) {
            String v11_3;
            kotlin.ResultKt.throwOnFailure(v11_2);
            if (p10 != 2) {
                v11_3 = "设备重启中，等待重连…";
            } else {
                v11_3 = "设备重启中，请在弹出 USB 授权时点允许…";
            }
            p9.h(v11_3, 1);
            String v11_5 = new sr4(p9, 0);
            v0_1.B$0 = p10;
            v0_1.label = 1;
            v11_2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(30000, v11_5, v0_1);
            if (v11_2 != v1_1) {
                String v11_6;
                if (v11_2 == null) {
                    v11_6 = 0;
                } else {
                    v11_6 = 1;
                }
                if (v11_6 != null) {
                    kr4 v7_2 = new kr4(p9, 0);
                    v0_1.B$0 = p10;
                    v0_1.I$0 = v11_6;
                    v0_1.label = 2;
                    v11_2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(1500, new or4(v7_2, p9, -28, 0), v0_1);
                    if (v11_2 == v1_1) {
                        return v1_1;
                    }
                } else {
                    String v11_14;
                    if (((byte) p10) != 0) {
                        if (((byte) p10) != 1) {
                            if (((byte) p10) != 2) {
                                v11_14 = ee.i("UNKNOWN(0x", String.format("%02X", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(((byte) p10))}), 1)), ")");
                            } else {
                                v11_14 = "PURE_USB";
                            }
                        } else {
                            v11_14 = "ANDROID_V2";
                        }
                    } else {
                        v11_14 = "LEGACY";
                    }
                    String v10_6;
                    com.yunke.lib_common.util.LogUtil.w("UacProfileDialog", "UAC 切换后等待重连超时(30000ms) target=".concat(v11_14));
                    if (p10 != 2) {
                        v10_6 = "重连超时，请手动重新连接外呼宝";
                    } else {
                        v10_6 = "重连超时，请拔插一次数据线；若连续多次失败，设备会自动退回稳定模式";
                    }
                    p9.h(v10_6, 0);
                    p9.f(0);
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = v0_1.B$0;
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v2_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p10 = v0_1.B$0;
                    kotlin.ResultKt.throwOnFailure(v11_2);
                }
            }
        }
        String v11_16 = ((kt) v11_2);
        if (v11_16 != null) {
            p10 = v11_16.b;
        }
        String v10_2;
        String v10_8 = kotlin.coroutines.jvm.internal.Boxing.boxByte(((byte) p10));
        p9.c = v10_8;
        v10_8.getClass();
        String v10_1 = v10_8.byteValue();
        if (v10_1 != 1) {
            if (v10_1 != 2) {
                v10_2 = "稳定模式";
            } else {
                v10_2 = "USB 数据模式";
            }
        } else {
            v10_2 = "增强兼容（实验）";
        }
        String v10_4;
        p9.i("已切换至".concat(v10_2));
        if (v11_16 == null) {
            v10_4 = "未确认(按目标值处理)";
        } else {
            v10_4 = v11_16.b();
        }
        com.yunke.lib_common.util.LogUtil.i("UacProfileDialog", "UAC 切换完成，当前 Profile=".concat(v10_4));
        p9.dismiss();
        return kotlin.Unit.INSTANCE;
    }

    public final void d(byte p10)
    {
        this.g(0);
        this.f(0);
        this.h("正在切换…", 1);
        kotlinx.coroutines.Job v0_2 = this.f;
        if (v0_2 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_2, 0, 1, 0);
        }
        this.f = kotlinx.coroutines.BuildersKt.launch$default(this.b, 0, 0, new pr4(this, p10, 0), 3, 0);
        return;
    }

    public final void e(byte p5)
    {
        this.d = p5;
        int v0_5 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        int v1 = 0;
        if (v0_5 != 0) {
            int v0_6 = v0_5.optionLegacy;
            if (v0_6 != 0) {
                int v3_0;
                if (p5 != 0) {
                    v3_0 = 0;
                } else {
                    v3_0 = 1;
                }
                v0_6.setSelected(v3_0);
            }
        }
        int v0_1 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            int v0_2 = v0_1.optionV2;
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
        android.widget.LinearLayout v4_2 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v4_2 != null) {
            android.widget.LinearLayout v4_3 = v4_2.optionUsb;
            if (v4_3 != null) {
                if (p5 == 2) {
                    v1 = 1;
                }
                v4_3.setSelected(v1);
            }
        }
        return;
    }

    public final void f(boolean p1)
    {
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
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

    public final void g(boolean p3)
    {
        int v0;
        if (!p3) {
            v0 = 1056964608;
        } else {
            v0 = 1065353216;
        }
        android.widget.LinearLayout v1_4 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v1_4 != null) {
            android.widget.LinearLayout v1_5 = v1_4.optionLegacy;
            if (v1_5 != null) {
                v1_5.setEnabled(p3);
                v1_5.setAlpha(v0);
            }
        }
        android.widget.LinearLayout v1_1 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v1_1 != null) {
            android.widget.LinearLayout v1_2 = v1_1.optionV2;
            if (v1_2 != null) {
                v1_2.setEnabled(p3);
                v1_2.setAlpha(v0);
            }
        }
        android.widget.LinearLayout v2_2 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v2_2 != null) {
            android.widget.LinearLayout v2_3 = v2_2.optionUsb;
            if (v2_3 != null) {
                v2_3.setEnabled(p3);
                v2_3.setAlpha(v0);
            }
        }
        return;
    }

    public final void h(String p3, boolean p4)
    {
        android.widget.TextView v0_3 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        int v1 = 0;
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.layoutStatus;
            if (v0_4 != null) {
                v0_4.setVisibility(0);
            }
        }
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvStatus;
            if (v0_2 != null) {
                v0_2.setText(p3);
            }
        }
        android.widget.ProgressBar v2_2 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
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

    public final void i(String p2)
    {
        android.widget.Toast.makeText(this.getContext(), p2, 0).show();
        return;
    }

    public final void initData()
    {
        ir4 v3_0;
        dx v0_2 = this.a.a.Q;
        if ((v0_2 == null) || (v0_2.a("0.4.1") < 0)) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        String v4_1 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v4_1 != null) {
            String v4_2 = v4_1.optionUsb;
            if (v4_2 != null) {
                String v6_0;
                if (v3_0 == null) {
                    v6_0 = 8;
                } else {
                    v6_0 = 0;
                }
                v4_2.setVisibility(v6_0);
            }
        }
        if (v3_0 == null) {
            dx v0_3;
            if (v0_2 == null) {
                v0_3 = "未知";
            } else {
                v0_3 = v0_2.c;
            }
            ee.B("固件 ", v0_3, " 低于 0.4.1，隐藏 USB 数据模式选项", "UacProfileDialog");
        }
        dx v0_5 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v0_5 != null) {
            dx v0_6 = v0_5.optionLegacy;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new ir4(this, 0));
            }
        }
        dx v0_8 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v0_8 != null) {
            dx v0_9 = v0_8.optionV2;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new ir4(this, 1));
            }
        }
        dx v0_11 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v0_11 != null) {
            dx v0_12 = v0_11.optionUsb;
            if (v0_12 != null) {
                v0_12.setOnClickListener(new ir4(this, 2));
            }
        }
        dx v0_14 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v0_14 != null) {
            dx v0_15 = v0_14.tvCancel;
            if (v0_15 != null) {
                v0_15.setOnClickListener(new ir4(this, 3));
            }
        }
        dx v0_17 = ((com.yunke.module_call.databinding.DialogUacProfileBinding) this.getMViewBinding());
        if (v0_17 != null) {
            dx v0_18 = v0_17.tvConfirm;
            if (v0_18 != null) {
                v0_18.setOnClickListener(new ir4(this, 4));
            }
        }
        this.setOnDismissListener(new dx(this, 8));
        return;
    }
}

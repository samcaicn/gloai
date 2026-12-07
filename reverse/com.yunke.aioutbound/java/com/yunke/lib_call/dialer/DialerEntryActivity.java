package com.yunke.lib_call.dialer;
public final class DialerEntryActivity extends android.app.Activity {
    public String a;

    public DialerEntryActivity()
    {
        return;
    }

    public final void a(android.content.Intent p7)
    {
        if (p7 != null) {
            String v4_1;
            boolean v1_5 = p7.getData();
            String v3 = 0;
            if ((!v1_5) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_5.getScheme(), "tel"))) {
                v4_1 = 0;
            } else {
                v4_1 = v1_5.getSchemeSpecificPart();
                if (v4_1 != null) {
                    boolean v1_1 = v1_5.getFragment();
                    if (v1_1) {
                        v4_1 = ec4.c(v4_1, "#", v1_1);
                    }
                }
            }
            boolean v1_3 = new StringBuilder("提取的电话号码: ");
            v1_3.append(v4_1);
            com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", v1_3.toString());
            boolean v1_6 = p7.getAction();
            if (v1_6) {
                switch (v1_6.hashCode()) {
                    case -1173745501:
                        if (v1_6.equals("android.intent.action.CALL")) {
                            com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "ACTION_CALL: 外部APP直接拨打");
                            if (af2.m(this, "android.permission.CALL_PHONE") != 0) {
                                this.a = v4_1;
                                this.requestPermissions(new String[] {"android.permission.CALL_PHONE"}), 100);
                                return;
                            } else {
                                this.c(v4_1);
                                return;
                            }
                        }
                    case -1173708363:
                        if (v1_6.equals("android.intent.action.DIAL")) {
                            if ((v4_1 != null) && (v4_1.length() != 0)) {
                                com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "ACTION_DIAL: 外部APP带号码拨号 -> placeCall");
                                this.c(v4_1);
                                return;
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "ACTION_DIAL: 无号码，打开拨号盘");
                                this.d();
                                this.finish();
                                return;
                            }
                        }
                    case -1173171990:
                        if (v1_6.equals("android.intent.action.VIEW")) {
                            String v7_4 = p7.getData();
                            if (v7_4 != null) {
                                v3 = v7_4.getScheme();
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3, "tel")) {
                                this.finish();
                                return;
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "ACTION_VIEW with tel: 外部APP查看号码 -> placeCall");
                                this.c(v4_1);
                                return;
                            }
                        }
                    case 348691022:
                        if (v1_6.equals("android.intent.action.CALL_BUTTON")) {
                            com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "CALL_BUTTON: 打开拨号盘");
                            this.d();
                            this.finish();
                            return;
                        }
                    default:
                }
            }
            String v7_13 = p7.getAction();
            boolean v1_0 = new StringBuilder("未知 Action: ");
            v1_0.append(v7_13);
            com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", v1_0.toString());
            this.finish();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.e("DialerEntryActivity", "Intent 为空");
            this.finish();
            return;
        }
    }

    public final void b(String p7)
    {
        if ((p7 != null) && (p7.length() != 0)) {
            int v3_0;
            int v3_2 = this.getSystemService("telecom");
            if (!(v3_2 instanceof android.telecom.TelecomManager)) {
                v3_0 = 0;
            } else {
                v3_0 = ((android.telecom.TelecomManager) v3_2);
            }
            if (v3_0 != 0) {
                android.os.Bundle v4_2 = new android.os.Bundle();
                String v6_1 = jb3.f(this);
                if (v6_1 == null) {
                    com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "placeCall 未指定 SIM（无权限或无可用卡）");
                } else {
                    v4_2.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", v6_1);
                    String v6_3 = v6_1.getId();
                    StringBuilder v5_2 = new StringBuilder("placeCall 使用 SIM: ");
                    v5_2.append(v6_3);
                    com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", v5_2.toString());
                }
                v3_0.placeCall(com.yunke.lib_common.util.PhoneUtil.INSTANCE.toTelUri(p7), v4_2);
                com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "已通过 TelecomManager.placeCall 发起拨号: ".concat(p7));
                return;
            } else {
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.e("DialerEntryActivity", "电话号码为空，无法拨打");
            return;
        }
    }

    public final void c(String p4)
    {
        if ((p4 != null) && (p4.length() != 0)) {
            hy.s("DialerEntry:外部拨号", 1);
            com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "已标记为普通电话，准备拨号: ".concat(p4));
            this.b(p4);
            this.finish();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.e("DialerEntryActivity", "电话号码为空，无法拨打");
            this.finish();
            return;
        }
    }

    public final void d()
    {
        try {
            String v1_2 = this.getPackageManager().getLaunchIntentForPackage(this.getPackageName());
        } catch (String v4_3) {
            ec4.n("跳转到拨号盘失败: ", v4_3.getMessage(), "DialerEntryActivity");
            return;
        }
        if (v1_2 == null) {
            return;
        } else {
            v1_2.putExtra("phone_number", 0);
            v1_2.addFlags(335544320);
            this.startActivity(v1_2);
            com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "已跳转到主应用拨号盘");
            return;
        }
    }

    public final void onCreate(android.os.Bundle p5)
    {
        android.content.Intent v5_2;
        super.onCreate(p5);
        com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "========== 拨号入口 ==========");
        android.content.Intent v5_9 = this.getIntent();
        android.net.Uri v1 = 0;
        if (v5_9 == null) {
            v5_2 = 0;
        } else {
            v5_2 = v5_9.getAction();
        }
        String v2_1 = new StringBuilder("Action: ");
        v2_1.append(v5_2);
        com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", v2_1.toString());
        android.content.Intent v5_4 = this.getIntent();
        if (v5_4 != null) {
            v1 = v5_4.getData();
        }
        android.content.Intent v5_6 = new StringBuilder("Data: ");
        v5_6.append(v1);
        com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", v5_6.toString());
        this.a(this.getIntent());
        return;
    }

    public final void onNewIntent(android.content.Intent p5)
    {
        String v1_2;
        super.onNewIntent(p5);
        String v0_0 = 0;
        if (p5 == null) {
            v1_2 = 0;
        } else {
            v1_2 = p5.getAction();
        }
        if (p5 != null) {
            v0_0 = p5.getData();
        }
        StringBuilder v2_0 = new StringBuilder("onNewIntent: ");
        v2_0.append(v1_2);
        v2_0.append(", ");
        v2_0.append(v0_0);
        com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", v2_0.toString());
        this.a(p5);
        return;
    }

    public final void onRequestPermissionsResult(int p1, String[] p2, int[] p3)
    {
        p2.getClass();
        p3.getClass();
        super.onRequestPermissionsResult(p1, p2, p3);
        if (p1 == 100) {
            if ((p3.length == 0) || (p3[0] != 0)) {
                com.yunke.lib_common.util.LogUtil.w("DialerEntryActivity", "拨号权限被拒绝");
                this.a = 0;
                this.finish();
            } else {
                String v1_1 = this.a;
                this.a = 0;
                if ((v1_1 != null) && (v1_1.length() != 0)) {
                    hy.s("DialerEntry:权限回调拨号", 1);
                    this.b(v1_1);
                    this.finish();
                    return;
                } else {
                    this.finish();
                    return;
                }
            }
        }
        return;
    }
}

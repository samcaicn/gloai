package com.yunke.aioutbound.view.browser;
public final class BrowserActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private android.view.ViewTreeObserver$OnGlobalLayoutListener keyboardLayoutListener;

    public BrowserActivity()
    {
        return;
    }

    public static synthetic boolean A(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1, android.view.MotionEvent p2)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$1(p0, p1, p2);
    }

    public static synthetic void B(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$10(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$3(p0, p1, p2);
        return;
    }

    public static synthetic void D(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$13(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$11(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit F(com.yunke.aioutbound.view.browser.BrowserActivity p0, r8 p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic void G(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$15(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit H(com.yunke.aioutbound.view.browser.BrowserActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic void I(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic void J(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$9(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$12(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$20(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit M(com.yunke.aioutbound.view.browser.BrowserActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic void N(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$7(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$5(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$18(p0, p1);
        return;
    }

    private final void hideKeyboard()
    {
        int v0_2;
        int v0_1 = this.getSystemService("input_method");
        if (!(v0_1 instanceof android.view.inputmethod.InputMethodManager)) {
            v0_2 = 0;
        } else {
            v0_2 = ((android.view.inputmethod.InputMethodManager) v0_1);
        }
        if (v0_2 != 0) {
            android.view.View v1_1 = this.getCurrentFocus();
            if (v1_1 == null) {
                android.os.IBinder v3_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
                if (v3_2 != null) {
                    android.os.IBinder v3_3 = v3_2.getRoot();
                    if (v3_3 != null) {
                        android.os.IBinder v3_4 = v3_3.getWindowToken();
                        if (v3_4 != null) {
                            v0_2.hideSoftInputFromWindow(v3_4, 0);
                        }
                    }
                }
            } else {
                v0_2.hideSoftInputFromWindow(v1_1.getWindowToken(), 0);
                v1_1.clearFocus();
                return;
            }
        }
        return;
    }

    public static synthetic void l(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$8(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.browser.BrowserActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic void n(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$14(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$4(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.browser.BrowserActivity p0, q8 p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.browser.BrowserActivity p0, l34 p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.browser.BrowserActivity p0, oz p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    private static final boolean setListener$lambda$1(com.yunke.aioutbound.view.browser.BrowserActivity p9, android.view.View p10, android.view.MotionEvent p11)
    {
        if (p11.getAction() == 0) {
            p9 = p9.hideKeyboard();
        }
        if (p11.getAction() == 1) {
            String v0_6 = c00.b;
            if (v0_6.e != null) {
                int v2_2 = ((float) p10.getWidth());
                int v10_2 = ((float) p10.getHeight());
                if ((v2_2 > 0) && (v10_2 > 0)) {
                    int v2_5;
                    String v11_2;
                    kotlinx.coroutines.CoroutineScope v3_2 = v0_6.f;
                    String v0_1 = v0_6.g;
                    int v4_1 = ((float) v3_2);
                    int v5_0 = ((float) v0_1);
                    v00 v6_0 = (v4_1 / v5_0);
                    if (v6_0 <= (v2_2 / v10_2)) {
                        v00 v6_1 = (v6_0 * v10_2);
                        v2_5 = ((int) (((p11.getX() - ((v2_2 - v6_1) / 1073741824)) / v6_1) * v4_1));
                        v11_2 = (p11.getY() / v10_2);
                    } else {
                        v00 v6_2 = (v2_2 / v6_0);
                        v2_5 = ((int) ((p11.getX() / v2_2) * v4_1));
                        v11_2 = ((p11.getY() - ((v10_2 - v6_2) / 1073741824)) / v6_2);
                    }
                    int v10_5 = ((int) (v11_2 * v5_0));
                    if ((v2_5 >= 0) && ((v2_5 <= v3_2) && ((v10_5 >= 0) && (v10_5 <= v0_1)))) {
                        int v9_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p9.viewModel());
                        if (v9_2 != 0) {
                            String v11_6 = v9_2.getTAG();
                            String v0_4 = new StringBuilder("click: x=");
                            v0_4.append(v2_5);
                            v0_4.append(", y=");
                            v0_4.append(v10_5);
                            android.util.Log.d(v11_6, v0_4.toString());
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_2), 0, 0, new v00(v2_5, v10_5, 0), 3, 0);
                        }
                    }
                }
            }
        }
        return 1;
    }

    private static final void setListener$lambda$10(com.yunke.aioutbound.view.browser.BrowserActivity p6, android.view.View p7)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v6_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p6.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), 0, 0, new j10(v6_2, 0), 3, 0);
        }
        return;
    }

    private static final void setListener$lambda$11(com.yunke.aioutbound.view.browser.BrowserActivity p7, android.view.View p8)
    {
        String v8_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p7.viewBinding());
        if (v8_2 != null) {
            String v8_3 = v8_2.etTextInput;
            if (v8_3 != null) {
                String v8_4 = v8_3.getText();
                if (v8_4 != null) {
                    String v8_1 = v8_4.toString();
                    if ((v8_1 != null) && (v8_1.length() > 0)) {
                        int v0_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p7.viewModel());
                        if (v0_2 != 0) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_2), 0, 0, new k10(v8_1, 0), 3, 0);
                        }
                        android.text.Editable v7_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p7.viewBinding());
                        if (v7_2 != null) {
                            android.text.Editable v7_3 = v7_2.etTextInput;
                            if (v7_3 != null) {
                                android.text.Editable v7_4 = v7_3.getText();
                                if (v7_4 != null) {
                                    v7_4.clear();
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$12(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.c("Enter");
        }
        return;
    }

    private static final void setListener$lambda$13(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.c("Tab");
        }
        return;
    }

    private static final void setListener$lambda$14(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.c("Escape");
        }
        return;
    }

    private static final void setListener$lambda$15(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.c("Backspace");
        }
        return;
    }

    private static final void setListener$lambda$16(com.yunke.aioutbound.view.browser.BrowserActivity p6, android.view.View p7)
    {
        int v6_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p6.viewModel());
        if (v6_2 != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), 0, 0, new g10(2, 0), 3, 0);
        }
        return;
    }

    private static final void setListener$lambda$17(com.yunke.aioutbound.view.browser.BrowserActivity p9, android.view.View p10)
    {
        String v10_2;
        String v10_4 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p9.viewBinding());
        if (v10_4 == null) {
            v10_2 = 0;
        } else {
            String v10_5 = v10_4.etAgentInstruction;
            if (v10_5 == null) {
            } else {
                String v10_6 = v10_5.getText();
                if (v10_6 == null) {
                } else {
                    String v10_1 = v10_6.toString();
                    if (v10_1 == null) {
                    } else {
                        v10_2 = kotlin.text.StringsKt.trim(v10_1).toString();
                    }
                }
            }
        }
        if ((v10_2 != null) && (v10_2.length() != 0)) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v9_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p9.viewModel());
            if (v9_2 != null) {
                android.util.Log.d(v9_2.getTAG(), "startAgentTask: ".concat(v10_2));
                kotlin.text.StringsKt.n(v9_2.k);
                v9_2.h.postValue("");
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_2), 0, 0, new h10(v9_2, v10_2, 0), 3, 0);
            }
        }
        return;
    }

    private static final void setListener$lambda$18(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        if (((com.yunke.aioutbound.view.browser.BrowserViewModel) p0.viewModel()) != null) {
            c00.c.d = 1;
        }
        return;
    }

    private static final void setListener$lambda$19(com.yunke.aioutbound.view.browser.BrowserActivity p7, android.view.View p8)
    {
        String v8_2;
        String v8_4 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p7.viewBinding());
        if (v8_4 == null) {
            v8_2 = 0;
        } else {
            String v8_6 = v8_4.etStorageName;
            if (v8_6 == null) {
            } else {
                String v8_7 = v8_6.getText();
                if (v8_7 == null) {
                } else {
                    String v8_1 = v8_7.toString();
                    if (v8_1 == null) {
                    } else {
                        v8_2 = kotlin.text.StringsKt.trim(v8_1).toString();
                    }
                }
            }
        }
        if ((v8_2 != null) && (v8_2.length() != 0)) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v7_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p7.viewModel());
            if (v7_2 != null) {
                v8_2.getClass();
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), 0, 0, new f10(v7_2, v8_2, 0), 3, 0);
            }
            return;
        } else {
            android.widget.Toast.makeText(p7, "请输入登录态名称", 0).show();
            return;
        }
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        p0.hideKeyboard();
        return;
    }

    private static final void setListener$lambda$20(com.yunke.aioutbound.view.browser.BrowserActivity p7, android.view.View p8)
    {
        String v8_2;
        String v8_4 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p7.viewBinding());
        if (v8_4 == null) {
            v8_2 = 0;
        } else {
            String v8_6 = v8_4.etStorageName;
            if (v8_6 == null) {
            } else {
                String v8_7 = v8_6.getText();
                if (v8_7 == null) {
                } else {
                    String v8_1 = v8_7.toString();
                    if (v8_1 == null) {
                    } else {
                        v8_2 = kotlin.text.StringsKt.trim(v8_1).toString();
                    }
                }
            }
        }
        if ((v8_2 != null) && (v8_2.length() != 0)) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v7_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p7.viewModel());
            if (v7_2 != null) {
                v8_2.getClass();
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), 0, 0, new e10(v7_2, v8_2, 0), 3, 0);
            }
            return;
        } else {
            android.widget.Toast.makeText(p7, "请输入要恢复的登录态名称", 0).show();
            return;
        }
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        android.widget.TextView v1_1 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p0.viewModel());
        if (v1_1 != null) {
            v1_1.d(p2);
        }
        android.widget.TextView v1_3 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p0.viewBinding());
        if (v1_3 != null) {
            android.widget.TextView v1_4 = v1_3.tvAutoRefresh;
            if (v1_4 != null) {
                int v2_1;
                if (p2 == 0) {
                    v2_1 = com.yunke.lib_common.R$color.color_ADBACC;
                } else {
                    v2_1 = 17170453;
                }
                v1_4.setTextColor(fn0.a(p0, v2_1));
            }
        }
        return;
    }

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.browser.BrowserActivity p8, android.view.View p9)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v8_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p8.viewModel());
        if (v8_2 != null) {
            p9 = v8_2.getTAG();
            String v0_2 = new StringBuilder("launchSession: storage=");
            v0_2.append(0);
            android.util.Log.d(p9, v0_2.toString());
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_2), 0, 0, new a10(v8_2, 0, 0), 3, 0);
        }
        return;
    }

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.browser.BrowserActivity p6, android.view.View p7)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v6_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p6.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), 0, 0, new w00(v6_2, 0), 3, 0);
        }
        return;
    }

    private static final void setListener$lambda$6(com.yunke.aioutbound.view.browser.BrowserActivity p1, android.view.View p2)
    {
        String v2_2;
        String v2_4 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p1.viewBinding());
        if (v2_4 == null) {
            v2_2 = 0;
        } else {
            String v2_5 = v2_4.etUrl;
            if (v2_5 == null) {
            } else {
                String v2_6 = v2_5.getText();
                if (v2_6 == null) {
                } else {
                    String v2_1 = v2_6.toString();
                    if (v2_1 == null) {
                    } else {
                        v2_2 = kotlin.text.StringsKt.trim(v2_1).toString();
                    }
                }
            }
        }
        if ((v2_2 != null) && (v2_2.length() != 0)) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v1_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p1.viewModel());
            if (v1_2 != null) {
                v1_2.b(v2_2);
            }
        }
        return;
    }

    private static final void setListener$lambda$7(com.yunke.aioutbound.view.browser.BrowserActivity p6, android.view.View p7)
    {
        int v6_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p6.viewModel());
        if (v6_2 != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), 0, 0, new y00(2, 0), 3, 0);
        }
        return;
    }

    private static final void setListener$lambda$8(com.yunke.aioutbound.view.browser.BrowserActivity p6, android.view.View p7)
    {
        int v6_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p6.viewModel());
        if (v6_2 != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), 0, 0, new z00(2, 0), 3, 0);
        }
        return;
    }

    private static final void setListener$lambda$9(com.yunke.aioutbound.view.browser.BrowserActivity p6, android.view.View p7)
    {
        int v6_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) p6.viewModel());
        if (v6_2 != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), 0, 0, new d10(2, 0), 3, 0);
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.browser.BrowserActivity p2, oz p3)
    {
        try {
            int v3_3 = android.util.Base64.decode(p3.a, 0);
            int v3_4 = android.graphics.BitmapFactory.decodeByteArray(v3_3, 0, v3_3.length);
            android.widget.ImageView v0_3 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p2.viewBinding());
        } catch (Exception) {
            return kotlin.Unit.INSTANCE;
        }
        if (v0_3 != null) {
            android.widget.ImageView v0_1 = v0_3.ivScreenshot;
            if (v0_1 != null) {
                v0_1.setImageBitmap(v3_4);
            }
        }
        android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p2.viewBinding());
        if (v2_2 == null) {
            return kotlin.Unit.INSTANCE;
        } else {
            android.widget.TextView v2_3 = v2_2.tvPlaceholder;
            if (v2_3 == null) {
                return kotlin.Unit.INSTANCE;
            } else {
                v2_3.setVisibility(8);
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.browser.BrowserActivity p0, l34 p1)
    {
        p1.getClass();
        p0.updateSessionUI(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.browser.BrowserActivity p0, r8 p1)
    {
        p1.getClass();
        p0.updateAgentUI(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.browser.BrowserActivity p1, String p2)
    {
        kotlin.Unit v1_4 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p1.viewBinding());
        if (v1_4 != null) {
            kotlin.Unit v1_5 = v1_4.etUrl;
            if (v1_5 != null) {
                if (!v1_5.hasFocus()) {
                    v1_5.setText(p2);
                }
                return kotlin.Unit.INSTANCE;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.browser.BrowserActivity p2, String p3)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p2.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTitle;
            if (v0_2 != null) {
                if (p3.length() == 0) {
                    p3 = p2.getString(com.yunke.lib_common.R$string.browser_assistant);
                }
                v0_2.setText(p3);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.browser.BrowserActivity p1, String p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p1.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvAgentLog;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        kotlin.Unit v1_4 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p1.viewBinding());
        if (v1_4 != null) {
            kotlin.Unit v1_1 = v1_4.tvAgentLog;
            if (v1_1 != null) {
                if ((p2 != 0) && (p2.length() != 0)) {
                    int v2_2 = 0;
                } else {
                    v2_2 = 8;
                }
                v1_1.setVisibility(v2_2);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.browser.BrowserActivity p1, q8 p2)
    {
        String v2_2;
        if (!p2.a) {
            v2_2 = ee.h("任务失败: ", p2.d);
        } else {
            v2_2 = ee.h("任务完成: ", p2.b);
        }
        android.widget.Toast.makeText(p1, v2_2, 1).show();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.browser.BrowserActivity p1, String p2)
    {
        android.widget.Toast.makeText(p1, p2, 0).show();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.browser.BrowserActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.progressLoading;
            if (v0_4 != null) {
                int v1_1;
                if (!p1.booleanValue()) {
                    v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v0_4.setVisibility(v1_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setupKeyboardVisibilityListener()
    {
        android.view.ViewTreeObserver v0_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_2 != null) {
            android.view.ViewTreeObserver v0_3 = v0_2.getRoot();
            if (v0_3 != null) {
                this.keyboardLayoutListener = new my(v0_3, this);
                v0_3.getViewTreeObserver().addOnGlobalLayoutListener(this.keyboardLayoutListener);
            }
        }
        return;
    }

    private static final void setupKeyboardVisibilityListener$lambda$0(android.widget.LinearLayout p6, com.yunke.aioutbound.view.browser.BrowserActivity p7)
    {
        int v6_2;
        int v0_1 = new android.graphics.Rect();
        p6.getWindowVisibleDisplayFrame(v0_1);
        int v6_4 = p6.getRootView().getHeight();
        int v0_2 = 0;
        if (((double) (v6_4 - v0_1.bottom)) <= (((double) v6_4) * 4594572339843380019)) {
            v6_2 = 0;
        } else {
            v6_2 = 1;
        }
        android.widget.TextView v7_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) p7.viewBinding());
        if (v7_2 != null) {
            android.widget.TextView v7_3 = v7_2.btnHideKeyboard;
            if (v7_3 != null) {
                if (v6_2 == 0) {
                    v0_2 = 8;
                }
                v7_3.setVisibility(v0_2);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.browser.BrowserActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.browser.BrowserActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.browser.BrowserActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    private final void updateAgentUI(r8 p4)
    {
        if (ny.$EnumSwitchMapping$1[p4.ordinal()] != 1) {
            android.widget.TextView v4_1 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v4_1 != null) {
                android.widget.TextView v4_2 = v4_1.btnAgentRun;
                if (v4_2 != null) {
                    v4_2.setVisibility(0);
                }
            }
            android.widget.TextView v3_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v3_2 != null) {
                android.widget.TextView v3_3 = v3_2.btnAgentCancel;
                if (v3_3 != null) {
                    v3_3.setVisibility(8);
                }
            }
        } else {
            android.widget.TextView v4_5 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v4_5 != null) {
                android.widget.TextView v4_6 = v4_5.btnAgentRun;
                if (v4_6 != null) {
                    v4_6.setVisibility(8);
                }
            }
            android.widget.TextView v4_9 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v4_9 != null) {
                android.widget.TextView v4_10 = v4_9.btnAgentCancel;
                if (v4_10 != null) {
                    v4_10.setVisibility(0);
                }
            }
            android.widget.TextView v3_5 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v3_5 != null) {
                android.widget.TextView v3_6 = v3_5.tvAgentLog;
                if (v3_6 != null) {
                    v3_6.setVisibility(0);
                    return;
                }
            }
        }
        return;
    }

    private final void updateSessionUI(l34 p6)
    {
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_2;
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_0 = p6.ordinal();
        int v1 = 1;
        if (v0_0 == null) {
            v0_2 = this.getString(com.yunke.lib_common.R$string.ble_disconnected);
        } else {
            if (v0_0 == 1) {
                v0_2 = "启动中...";
            } else {
                if (v0_0 == 2) {
                    v0_2 = this.getString(com.yunke.lib_common.R$string.device_connected);
                } else {
                    if (v0_0 == 3) {
                        v0_2 = "导航中...";
                    } else {
                        if (v0_0 != 4) {
                            wq1.q();
                            return;
                        } else {
                            v0_2 = "关闭中...";
                        }
                    }
                }
            }
        }
        v0_2.getClass();
        int v2_3 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v2_3 != 0) {
            int v2_4 = v2_3.tvSessionStatus;
            if (v2_4 != 0) {
                v2_4.setText(v0_2);
            }
        }
        if ((p6 != l34.c) && (p6 != l34.d)) {
            v1 = 0;
        }
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_6 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        int v3 = 8;
        if (v0_6 != null) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v0_8 = v0_6.btnLaunch;
            if (v0_8 != null) {
                int v4;
                if (v1 == 0) {
                    v4 = 0;
                } else {
                    v4 = 8;
                }
                v0_8.setVisibility(v4);
            }
        }
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_10 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_10 != null) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v0_11 = v0_10.btnClose;
            if (v0_11 != null) {
                if (v1 != 0) {
                    v3 = 0;
                }
                v0_11.setVisibility(v3);
            }
        }
        com.yunke.aioutbound.view.browser.BrowserViewModel v0_13 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_13 != null) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v0_14 = v0_13.switchAutoRefresh;
            if (v0_14 != null) {
                v0_14.setEnabled(v1);
            }
        }
        if (v1 == 0) {
            com.yunke.aioutbound.view.browser.BrowserViewModel v0_16 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v0_16 != null) {
                com.yunke.aioutbound.view.browser.BrowserViewModel v0_17 = v0_16.switchAutoRefresh;
                if (v0_17 != null) {
                    v0_17.setChecked(0);
                }
            }
            com.yunke.aioutbound.view.browser.BrowserViewModel v0_19 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
            if (v0_19 != null) {
                v0_19.d(0);
            }
        }
        if (p6 == l34.a) {
            int v6_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v6_2 != 0) {
                int v6_3 = v6_2.tvPlaceholder;
                if (v6_3 != 0) {
                    v6_3.setVisibility(0);
                }
            }
            android.widget.ImageView v5_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v5_2 != null) {
                android.widget.ImageView v5_3 = v5_2.ivScreenshot;
                if (v5_3 != null) {
                    v5_3.setImageBitmap(0);
                }
            }
        }
        return;
    }

    public static synthetic void v(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$16(p0, p1);
        return;
    }

    public static synthetic void w(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$19(p0, p1);
        return;
    }

    public static synthetic void x(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$17(p0, p1);
        return;
    }

    public static synthetic void y(android.widget.LinearLayout p0, com.yunke.aioutbound.view.browser.BrowserActivity p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setupKeyboardVisibilityListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void z(com.yunke.aioutbound.view.browser.BrowserActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.browser.BrowserActivity.setListener$lambda$6(p0, p1);
        return;
    }

    public void initData()
    {
        l34 v0_1 = this.viewModel();
        v0_1.getClass();
        l34 v0_3 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) v0_1).l;
        v0_3.getClass();
        java.util.ArrayList v1 = c00.d;
        if (!v1.contains(v0_3)) {
            v1.add(v0_3);
        }
        this.updateSessionUI(l34.a);
        this.setupKeyboardVisibilityListener();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 0;
    }

    public void onDestroy()
    {
        x00 v0_0 = this.keyboardLayoutListener;
        if (v0_0 != null) {
            java.util.ArrayList v1_4 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
            if (v1_4 != null) {
                java.util.ArrayList v1_5 = v1_4.getRoot();
                if (v1_5 != null) {
                    java.util.ArrayList v1_0 = v1_5.getViewTreeObserver();
                    if (v1_0 != null) {
                        v1_0.removeOnGlobalLayoutListener(v0_0);
                    }
                }
            }
        }
        x00 v0_2 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.d(0);
        }
        x00 v0_4 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_4 != null) {
            x00 v0_5 = v0_4.l;
            v0_5.getClass();
            c00.d.remove(v0_5);
        }
        super.onDestroy();
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_35 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_35 != null) {
            android.widget.TextView v0_44 = v0_35.ivBack;
            if (v0_44 != null) {
                v0_44.setOnClickListener(new ky(this, 0));
            }
        }
        android.widget.TextView v0_8 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_8 != null) {
            android.widget.TextView v0_18 = v0_8.ivScreenshot;
            if (v0_18 != null) {
                v0_18.setOnTouchListener(new c1(this, 1));
            }
        }
        android.widget.TextView v0_39 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_39 != null) {
            android.widget.TextView v0_40 = v0_39.btnHideKeyboard;
            if (v0_40 != null) {
                v0_40.setOnClickListener(new ky(this, 3));
            }
        }
        android.widget.TextView v0_42 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_42 != null) {
            android.widget.TextView v0_43 = v0_42.switchAutoRefresh;
            if (v0_43 != null) {
                v0_43.setOnCheckedChangeListener(new xj(this, 1));
            }
        }
        android.widget.TextView v0_46 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_46 != null) {
            android.widget.TextView v0_47 = v0_46.btnLaunch;
            if (v0_47 != null) {
                v0_47.setOnClickListener(new ky(this, 4));
            }
        }
        android.widget.TextView v0_49 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_49 != null) {
            android.widget.TextView v0_50 = v0_49.btnClose;
            if (v0_50 != null) {
                v0_50.setOnClickListener(new ky(this, 5));
            }
        }
        android.widget.TextView v0_52 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_52 != null) {
            android.widget.TextView v0_53 = v0_52.btnGo;
            if (v0_53 != null) {
                v0_53.setOnClickListener(new ky(this, 6));
            }
        }
        android.widget.TextView v0_55 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_55 != null) {
            android.widget.TextView v0_56 = v0_55.btnBack;
            if (v0_56 != null) {
                v0_56.setOnClickListener(new ky(this, 7));
            }
        }
        android.widget.TextView v0_58 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_58 != null) {
            android.widget.TextView v0_59 = v0_58.btnForward;
            if (v0_59 != null) {
                v0_59.setOnClickListener(new ky(this, 8));
            }
        }
        android.widget.TextView v0_61 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_61 != null) {
            android.widget.TextView v0_62 = v0_61.btnRefresh;
            if (v0_62 != null) {
                v0_62.setOnClickListener(new ky(this, 10));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btnScreenshot;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new ky(this, 9));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.btnType;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new ky(this, 11));
            }
        }
        android.widget.TextView v0_10 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_10 != null) {
            android.widget.TextView v0_11 = v0_10.btnEnter;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new ky(this, 12));
            }
        }
        android.widget.TextView v0_13 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_13 != null) {
            android.widget.TextView v0_14 = v0_13.btnTab;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new ky(this, 13));
            }
        }
        android.widget.TextView v0_16 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_16 != null) {
            android.widget.TextView v0_17 = v0_16.btnEsc;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new ky(this, 14));
            }
        }
        android.widget.TextView v0_20 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_20 != null) {
            android.widget.TextView v0_21 = v0_20.btnBackspace;
            if (v0_21 != null) {
                v0_21.setOnClickListener(new ky(this, 15));
            }
        }
        android.widget.TextView v0_23 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_23 != null) {
            android.widget.TextView v0_24 = v0_23.btnScrollDown;
            if (v0_24 != null) {
                v0_24.setOnClickListener(new ky(this, 16));
            }
        }
        android.widget.TextView v0_26 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_26 != null) {
            android.widget.TextView v0_27 = v0_26.btnAgentRun;
            if (v0_27 != null) {
                v0_27.setOnClickListener(new ky(this, 17));
            }
        }
        android.widget.TextView v0_29 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_29 != null) {
            android.widget.TextView v0_30 = v0_29.btnAgentCancel;
            if (v0_30 != null) {
                v0_30.setOnClickListener(new ky(this, 18));
            }
        }
        android.widget.TextView v0_32 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_32 != null) {
            android.widget.TextView v0_33 = v0_32.btnSaveStorage;
            if (v0_33 != null) {
                v0_33.setOnClickListener(new ky(this, 1));
            }
        }
        android.widget.TextView v0_36 = ((com.yunke.aioutbound.databinding.ActivityBrowserBinding) this.viewBinding());
        if (v0_36 != null) {
            android.widget.TextView v0_37 = v0_36.btnRestoreStorage;
            if (v0_37 != null) {
                v0_37.setOnClickListener(new ky(this, 2));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_12 = v0_5.c;
            if (v0_12 != null) {
                v0_12.observe(this, new z(4, new ly(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_3 != null) {
            androidx.lifecycle.MutableLiveData v0_4 = v0_3.d;
            if (v0_4 != null) {
                v0_4.observe(this, new z(4, new ly(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_7.e;
            if (v0_8 != null) {
                v0_8.observe(this, new z(4, new ly(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_10 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_10 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_10.f;
            if (v0_11 != null) {
                v0_11.observe(this, new z(4, new ly(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_14 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_14 != null) {
            androidx.lifecycle.MutableLiveData v0_15 = v0_14.g;
            if (v0_15 != null) {
                v0_15.observe(this, new z(4, new ly(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_17 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_17 != null) {
            androidx.lifecycle.MutableLiveData v0_18 = v0_17.h;
            if (v0_18 != null) {
                v0_18.observe(this, new z(4, new ly(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_20 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_20 != null) {
            androidx.lifecycle.MutableLiveData v0_21 = v0_20.i;
            if (v0_21 != null) {
                v0_21.observe(this, new z(4, new ly(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_23 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_23 != null) {
            androidx.lifecycle.MutableLiveData v0_24 = v0_23.getToastLd();
            if (v0_24 != null) {
                v0_24.observe(this, new z(4, new ly(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_26 = ((com.yunke.aioutbound.view.browser.BrowserViewModel) this.viewModel());
        if (v0_26 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = v0_26.j;
            if (v0_1 != null) {
                v0_1.observe(this, new z(4, new ly(this, 8)));
            }
        }
        return;
    }
}

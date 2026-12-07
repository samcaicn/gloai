package com.yunke.aioutbound.view.pay;
public final class PayActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private com.lakala.unionpay.LKLUnionCashier mLKLUnionCashier;

    public PayActivity()
    {
        return;
    }

    public void initData()
    {
        android.webkit.WebView v1_27 = android.net.Uri.encode("https://crm.yunkecn.com/cashier-h5/?code=081G37ll2tv9hh47MIll2eoyxR0G37la&state=3#/pages/receiving-code/online-payments/index?id=58C585DEFF2A48339FA53C472B7858AE&orderId=20260228112743135312");
        o93 v2_4 = new StringBuilder("alipays://platformapi/startapp?appId=20000067&url=");
        v2_4.append(v1_27);
        android.net.Uri.parse(v2_4.toString());
        android.webkit.WebView v1_9 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_9 != null) {
            android.webkit.WebView v1_22 = v1_9.webView;
            if (v1_22 != null) {
                android.webkit.WebView v1_26 = v1_22.getSettings();
                if (v1_26 != null) {
                    v1_26.setUseWideViewPort(1);
                }
            }
        }
        android.webkit.WebView v1_29 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_29 != null) {
            android.webkit.WebView v1_30 = v1_29.webView;
            if (v1_30 != null) {
                android.webkit.WebView v1_31 = v1_30.getSettings();
                if (v1_31 != null) {
                    v1_31.setLoadWithOverviewMode(1);
                }
            }
        }
        android.webkit.WebView v1_33 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_33 != null) {
            android.webkit.WebView v1_34 = v1_33.webView;
            if (v1_34 != null) {
                android.webkit.WebView v1_35 = v1_34.getSettings();
                if (v1_35 != null) {
                    v1_35.setBlockNetworkImage(0);
                }
            }
        }
        android.webkit.WebView v1_37 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_37 != null) {
            android.webkit.WebView v1_38 = v1_37.webView;
            if (v1_38 != null) {
                android.webkit.WebView v1_39 = v1_38.getSettings();
                if (v1_39 != null) {
                    v1_39.setBlockNetworkLoads(0);
                }
            }
        }
        android.webkit.WebView v1_41 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_41 != null) {
            android.webkit.WebView v1_42 = v1_41.webView;
            if (v1_42 != null) {
                android.webkit.WebView v1_43 = v1_42.getSettings();
                if (v1_43 != null) {
                    v1_43.setDomStorageEnabled(1);
                }
            }
        }
        android.webkit.WebView v1_45 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_45 != null) {
            android.webkit.WebView v1_46 = v1_45.webView;
            if (v1_46 != null) {
                android.webkit.WebView v1_47 = v1_46.getSettings();
                if (v1_47 != null) {
                    v1_47.setBuiltInZoomControls(1);
                }
            }
        }
        android.webkit.WebView v1_49 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_49 != null) {
            android.webkit.WebView v1_50 = v1_49.webView;
            if (v1_50 != null) {
                android.webkit.WebView v1_51 = v1_50.getSettings();
                if (v1_51 != null) {
                    v1_51.setDisplayZoomControls(0);
                }
            }
        }
        android.webkit.WebView v1_54 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_54 != null) {
            android.webkit.WebView v1_55 = v1_54.webView;
            if (v1_55 != null) {
                android.webkit.WebView v1_56 = v1_55.getSettings();
                if (v1_56 != null) {
                    v1_56.setGeolocationEnabled(1);
                }
            }
        }
        android.webkit.WebView v1_58 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_58 != null) {
            android.webkit.WebView v1_59 = v1_58.webView;
            if (v1_59 != null) {
                android.webkit.WebView v1_60 = v1_59.getSettings();
                if (v1_60 != null) {
                    v1_60.setSupportZoom(1);
                }
            }
        }
        android.webkit.WebView v1_1 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_1 != null) {
            android.webkit.WebView v1_2 = v1_1.webView;
            if (v1_2 != null) {
                android.webkit.WebView v1_3 = v1_2.getSettings();
                if (v1_3 != null) {
                    v1_3.setJavaScriptEnabled(1);
                }
            }
        }
        android.webkit.WebView v1_6 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_6 != null) {
            android.webkit.WebView v1_7 = v1_6.webView;
            if (v1_7 != null) {
                android.webkit.WebView v1_8 = v1_7.getSettings();
                if (v1_8 != null) {
                    v1_8.setAllowFileAccess(1);
                }
            }
        }
        android.webkit.WebView v1_11 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_11 != null) {
            android.webkit.WebView v1_12 = v1_11.webView;
            if (v1_12 != null) {
                android.webkit.WebView v1_13 = v1_12.getSettings();
                if (v1_13 != null) {
                    v1_13.setAllowFileAccessFromFileURLs(1);
                }
            }
        }
        android.webkit.WebView v1_15 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_15 != null) {
            android.webkit.WebView v1_16 = v1_15.webView;
            if (v1_16 != null) {
                android.webkit.WebView v1_17 = v1_16.getSettings();
                if (v1_17 != null) {
                    v1_17.setAllowUniversalAccessFromFileURLs(1);
                }
            }
        }
        android.webkit.WebView v1_19 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_19 != null) {
            android.webkit.WebView v1_20 = v1_19.webView;
            if (v1_20 != null) {
                android.webkit.WebView v1_21 = v1_20.getSettings();
                if (v1_21 != null) {
                    v1_21.setJavaScriptCanOpenWindowsAutomatically(1);
                }
            }
        }
        android.webkit.WebView v1_24 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v1_24 != null) {
            android.webkit.WebView v1_25 = v1_24.webView;
            if (v1_25 != null) {
                v1_25.addJavascriptInterface(new o93(this.getContext()), "LKLWebObject");
            }
        }
        android.webkit.WebView v4_2 = ((com.yunke.aioutbound.databinding.ActivityPayBinding) this.viewBinding());
        if (v4_2 != null) {
            android.webkit.WebView v4_3 = v4_2.webView;
            if (v4_3 != null) {
                v4_3.loadUrl("https://crm.yunkecn.com/cashier-h5/?code=081G37ll2tv9hh47MIll2eoyxR0G37la&state=3#/pages/receiving-code/online-payments/index?id=58C585DEFF2A48339FA53C472B7858AE&orderId=20260228112743135312");
            }
        }
        return;
    }

    public void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        com.lakala.unionpay.LKLUnionCashier v0_1 = this.mLKLUnionCashier;
        if (v0_1 != null) {
            v0_1.onActivityResult(p1, p2, p3);
        }
        return;
    }

    public void setListener()
    {
        return;
    }
}

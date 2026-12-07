package com.yunke.aioutbound.view.prompt;
public final class PromptWizardViewModel$polish$1 {
    public final synthetic com.yunke.aioutbound.view.prompt.PromptWizardViewModel a;

    public PromptWizardViewModel$polish$1(com.yunke.aioutbound.view.prompt.PromptWizardViewModel p1)
    {
        this.a = p1;
        return;
    }

    public final void a(String p10, String p11, String p12, boolean p13)
    {
        androidx.lifecycle.MutableLiveData v9_1 = this.a;
        String v1 = 0;
        v9_1.getDismissLoading().postValue(0);
        if ((p13 != 0) && ((p10 != null) && (!kotlin.text.StringsKt.isBlank(p10)))) {
            if (com.yunke.aioutbound.view.prompt.PromptWizardViewModel.b(p10) > 12000) {
                androidx.lifecycle.MutableLiveData v11_4 = new StringBuilder();
                int v13_1 = 0;
                int v0_0 = 0;
                while ((v13_1 < p10.length()) && (v0_0 < 12000)) {
                    int v2_3 = p10.charAt(v13_1);
                    if ((v2_3 <= 19968) || (v2_3 >= 40959)) {
                        if (!Character.isLetterOrDigit(v2_3)) {
                            if (!kotlin.text.CharsKt.isWhitespace(v2_3)) {
                                v0_0++;
                                if (v0_0 > 12000) {
                                    break;
                                }
                                v11_4.append(v2_3);
                            } else {
                                v11_4.append(v2_3);
                            }
                        } else {
                            int v2_4 = v13_1;
                            while ((v2_4 < p10.length()) && (Character.isLetterOrDigit(p10.charAt(v2_4)))) {
                                v2_4++;
                            }
                            int v3_8 = (v2_4 - v13_1);
                            int v4_4 = (Math.max(1, ((v3_8 + 3) / 4)) + v0_0);
                            if (v4_4 <= 12000) {
                                v11_4.append(p10.substring(v13_1, v2_4));
                                v13_1 = v2_4;
                                v0_0 = v4_4;
                            } else {
                                v11_4.append(p10.substring(v13_1, (Math.min(v3_8, ((12000 - v0_0) * 4)) + v13_1)));
                                break;
                            }
                        }
                    } else {
                        v0_0++;
                        if (v0_0 > 12000) {
                            break;
                        }
                        v11_4.append(v2_3);
                    }
                    v13_1++;
                }
                p10 = v11_4.toString();
            }
            androidx.lifecycle.MutableLiveData v11_5 = v9_1.getToastLd();
            int v12_6 = v9_1.getContext();
            if (v12_6 != 0) {
                v1 = v12_6.getString(com.yunke.lib_common.R$string.polish_completed);
            }
            v11_5.postValue(v1);
            v9_1.c.postValue(p10);
            return;
        } else {
            if ((p11 != null) && (p11.length() > 0)) {
                try {
                    if (com.yunke.lib_common.util.GSonUtil.fromJson(p11, xc3) != null) {
                        throw new ClassCastException();
                    } else {
                        p12 = 0;
                    }
                } catch (int v0_2) {
                    v0_2.printStackTrace();
                }
            }
            int v4_0;
            String v10_2 = v9_1.getTipMsgLd();
            if (p12 != 0) {
                v4_0 = p12;
            } else {
                androidx.lifecycle.MutableLiveData v9_2 = v9_1.getContext();
                if (v9_2 != null) {
                    v1 = v9_2.getString(com.yunke.lib_common.R$string.polish_failed_retry_later);
                }
                v4_0 = v1;
            }
            v10_2.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v4_0, 0, 0, 13, 0));
            return;
        }
    }
}

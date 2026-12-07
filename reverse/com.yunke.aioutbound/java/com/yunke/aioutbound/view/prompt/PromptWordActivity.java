package com.yunke.aioutbound.view.prompt;
public final class PromptWordActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public int callType;
    private boolean hasWarnedNearLimit;
    private boolean hasWarnedOverLimit;
    public long id;
    private int maxToken;
    public String title;

    public PromptWordActivity()
    {
        this.maxToken = 12000;
        this.title = "";
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final synthetic int access$estimateTokens(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, String p1)
    {
        return p0.estimateTokens(p1);
    }

    public static final synthetic String access$getClosingRemarks(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        return p0.getClosingRemarks();
    }

    public static final synthetic boolean access$getHasWarnedNearLimit$p(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        return p0.hasWarnedNearLimit;
    }

    public static final synthetic boolean access$getHasWarnedOverLimit$p(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        return p0.hasWarnedOverLimit;
    }

    public static final synthetic int access$getMaxToken$p(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        return p0.maxToken;
    }

    public static final synthetic void access$onSave(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        p0.onSave();
        return;
    }

    public static final synthetic void access$setCountText(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, int p1)
    {
        p0.setCountText(p1);
        return;
    }

    public static final synthetic void access$setHasWarnedNearLimit$p(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, boolean p1)
    {
        p0.hasWarnedNearLimit = p1;
        return;
    }

    public static final synthetic void access$setHasWarnedOverLimit$p(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, boolean p1)
    {
        p0.hasWarnedOverLimit = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityPromptWordBinding access$viewBinding(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.prompt.PromptWordViewModel access$viewModel(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        return ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) p0.viewModel());
    }

    private final int estimateTokens(String p4)
    {
        boolean v3_0 = 0;
        int v0 = 0;
        while (v3_0 < p4.length()) {
            int v1_3 = p4.charAt(v3_0);
            if ((v1_3 <= 19968) || (v1_3 >= 40959)) {
                if (!Character.isLetterOrDigit(v1_3)) {
                    if (!kotlin.text.CharsKt.isWhitespace(v1_3)) {
                        v0++;
                    }
                } else {
                    int v1_1 = v3_0;
                    while ((v1_1 < p4.length()) && (Character.isLetterOrDigit(p4.charAt(v1_1)))) {
                        v1_1++;
                    }
                    v0 += Math.max(1, (((v1_1 - v3_0) + 3) / 4));
                    v3_0 = v1_1;
                }
            }
            v3_0++;
        }
        return v0;
    }

    private final String getClosingRemarks()
    {
        String v1_1 = this.getString(com.yunke.lib_common.R$string.prompt_default_closing_remarks_template);
        v1_1.getClass();
        return v1_1;
    }

    private final void jumpToTest(long p4)
    {
        this.id = p4;
        android.content.Context v4_1 = this.getContext();
        android.os.Bundle v5_1 = new android.os.Bundle();
        v5_1.putLong("id", this.id);
        v5_1.putInt("type", this.callType);
        ee.z(v4_1, "/App/PromptChatActivity", v5_1, v4_1);
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWordActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWordActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic boolean n(android.view.View p0, android.view.MotionEvent p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWordActivity.setListener$lambda$1(p0, p1);
    }

    private final String normalizeEscapedContent(String p6)
    {
        if (kotlin.text.StringsKt.q(p6, "\\")) {
            StringBuilder v0_1 = new StringBuilder(p6.length());
            int v5_4 = 0;
            while (v5_4 < p6.length()) {
                int v1_1 = p6.charAt(v5_4);
                if (v1_1 == 92) {
                    int v3_0 = (v5_4 + 1);
                    if (v3_0 < p6.length()) {
                        int v1_2 = p6.charAt(v3_0);
                        if ((v1_2 == 34) || ((v1_2 == 39) || (v1_2 == 47))) {
                            v0_1.append(v1_2);
                        } else {
                            if (v1_2 == 92) {
                                v0_1.append(92);
                            } else {
                                if (v1_2 == 110) {
                                    v0_1.append(10);
                                } else {
                                    if (v1_2 == 114) {
                                        v0_1.append(13);
                                    } else {
                                        if (v1_2 == 116) {
                                            v0_1.append(9);
                                        } else {
                                            v0_1.append(v1_2);
                                        }
                                    }
                                }
                            }
                        }
                        v5_4 += 2;
                    }
                }
                v0_1.append(v1_1);
                v5_4++;
            }
            return com.yunke.lib_common.util.PromptTextSanitizer.INSTANCE.stripRsChars(v0_1.toString());
        } else {
            return com.yunke.lib_common.util.PromptTextSanitizer.INSTANCE.stripRsChars(p6);
        }
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWordActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void onSave()
    {
        androidx.lifecycle.MutableLiveData v0_1;
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_4 == null) {
            v0_1 = "";
        } else {
            androidx.lifecycle.MutableLiveData v0_7 = v0_4.etContent;
            if (v0_7 == null) {
            } else {
                androidx.lifecycle.MutableLiveData v0_8 = v0_7.getText();
                if (v0_8 == null) {
                } else {
                    v0_1 = v0_8.toString();
                    if (v0_1 == null) {
                    }
                }
            }
        }
        if (v0_1.length() <= 0) {
            androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) this.viewModel());
            if (v0_3 != null) {
                androidx.lifecycle.MutableLiveData v0_5 = v0_3.getToastLd();
                if (v0_5 != null) {
                    v0_5.postValue(this.getString(com.yunke.lib_common.R$string.please_add_prompt_words));
                }
            }
            return;
        } else {
            androidx.lifecycle.MutableLiveData v0_6 = this.normalizeEscapedContent(v0_1);
            if ((this.estimateTokens(v0_6) > this.maxToken) && (!this.hasWarnedOverLimit)) {
                int v1_5 = ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) this.viewModel());
                if (v1_5 != 0) {
                    int v1_6 = v1_5.getToastLd();
                    if (v1_6 != 0) {
                        v1_6.postValue(this.getString(com.yunke.lib_common.R$string.prompt_over_model_limit));
                    }
                }
                this.hasWarnedOverLimit = 1;
            }
            this.selectSave(v0_6);
            return;
        }
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptWordActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, Long p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWordActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private final void selectSave(String p3)
    {
        new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow().setContent(this.getString(com.yunke.lib_common.R$string.save_or_test)).setConfirm(this.getString(com.yunke.lib_common.R$string.save)).setCancel(this.getString(com.yunke.lib_common.R$string.test_dialogue)).setOnClickListener(new qg3(this, p3));
        return;
    }

    private final void setContentLayout(String p3)
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_13 = v0_4.etContent;
            if (v0_13 != null) {
                v0_13.setText(p3);
            }
        }
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_1 = v0_15.etContent;
            if (v0_1 != null) {
                v0_1.setSelection(p3.length());
            }
        }
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_5 = v0_3.nullLayout;
            if (v0_5 != null) {
                android.widget.TextView v0_6 = v0_5.clNullRoot;
                if (v0_6 != null) {
                    v0_6.setVisibility(8);
                }
            }
        }
        android.widget.TextView v0_8 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_8 != null) {
            android.widget.TextView v0_9 = v0_8.etContent;
            if (v0_9 != null) {
                v0_9.setVisibility(0);
            }
        }
        android.widget.TextView v0_11 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_11 != null) {
            android.widget.TextView v0_12 = v0_11.tvAdd;
            if (v0_12 != null) {
                v0_12.setVisibility(0);
            }
        }
        this.setCountText(this.estimateTokens(p3));
        return;
    }

    private final void setCountText(int p7)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvCount;
        }
        String v2_1 = this.maxToken;
        String v3_2 = new StringBuilder();
        v3_2.append(p7);
        v3_2.append("/");
        v3_2.append(v2_1);
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v1_2, v3_2.toString(), String.valueOf(p7), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptWordActivity p0)
    {
        p0.showPrompt();
        return kotlin.Unit.INSTANCE;
    }

    private static final boolean setListener$lambda$1(android.view.View p3, android.view.MotionEvent p4)
    {
        int v4_1;
        if (p4 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = Integer.valueOf(p4.getAction());
        }
        if (((v4_1 == 0) || (v4_1.intValue() != 0)) && ((v4_1 == 0) || (v4_1.intValue() != 2))) {
            if ((v4_1 != 0) && ((v4_1.intValue() == 1) && (p3 != 0))) {
                p3.performClick();
            }
        } else {
            if (p3 != 0) {
                int v3_1 = p3.getParent();
                if (v3_1 != 0) {
                    v3_1.requestDisallowInterceptTouchEvent(1);
                }
            }
        }
        return 0;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.onBackPressed();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.prompt.PromptWordActivity p3, String p4)
    {
        String v0 = p3.getTAG();
        v0.getClass();
        ax3.z(p4.length(), "测试  设置提示词 设置  ", v0);
        p3.setContentLayout(p4);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.prompt.PromptWordActivity p2, Long p3)
    {
        p3.getClass();
        p2.jumpToTest(p3.longValue());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.prompt.PromptWordActivity p0, boolean p1)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private final void showPrompt()
    {
        com.yunke.aioutbound.view.prompt.PromptEditDialog v0_1 = new com.yunke.aioutbound.view.prompt.PromptEditDialog(this.getContext());
        v0_1.setWindow();
        fs2 v1_7 = this.getClosingRemarks();
        int v2_9 = ((com.yunke.aioutbound.databinding.DialogPromptEditBinding) v0_1.getMViewBinding());
        if (v2_9 != 0) {
            int v2_0 = v2_9.etContent;
            if (v2_0 != 0) {
                v2_0.setHint(v1_7);
            }
        }
        fs2 v1_1 = this.getString(com.yunke.lib_common.R$string.prompt_ending_remarks_title);
        v1_1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogPromptEditBinding) v0_1.getMViewBinding());
        if (v2_2 != 0) {
            int v2_3 = v2_2.tvTitle;
            if (v2_3 != 0) {
                v2_3.setText(v1_1);
            }
        }
        fs2 v1_4 = this.getString(com.yunke.lib_common.R$string.add);
        int v2_5 = ((com.yunke.aioutbound.databinding.DialogPromptEditBinding) v0_1.getMViewBinding());
        if (v2_5 != 0) {
            int v2_6 = v2_5.tvConfirm;
            if (v2_6 != 0) {
                v2_6.setText(v1_4);
            }
        }
        v0_1.a = new fs2(this, 27);
        return;
    }

    private final String truncateByToken(String p7, int p8)
    {
        if (this.estimateTokens(p7) > p8) {
            String v6_2 = new StringBuilder;
            v6_2();
            int v0_1 = 0;
            int v1 = 0;
            while ((v0_1 < p7.length()) && (v1 < p8)) {
                int v2_0 = p7.charAt(v0_1);
                if ((v2_0 <= 19968) || (v2_0 >= 40959)) {
                    if (!Character.isLetterOrDigit(v2_0)) {
                        if (!kotlin.text.CharsKt.isWhitespace(v2_0)) {
                            v1++;
                            if (v1 > p8) {
                                break;
                            }
                            v6_2.append(v2_0);
                        } else {
                            v6_2.append(v2_0);
                        }
                    } else {
                        int v2_1 = v0_1;
                        while ((v2_1 < p7.length()) && (Character.isLetterOrDigit(p7.charAt(v2_1)))) {
                            v2_1++;
                        }
                        int v3_7 = (v2_1 - v0_1);
                        int v4_3 = (Math.max(1, ((v3_7 + 3) / 4)) + v1);
                        if (v4_3 <= p8) {
                            v6_2.append(p7.substring(v0_1, v2_1));
                            v0_1 = v2_1;
                            v1 = v4_3;
                        } else {
                            v6_2.append(p7.substring(v0_1, (Math.min(v3_7, ((p8 - v1) * 4)) + v0_1)));
                            break;
                        }
                    }
                } else {
                    v1++;
                    if (v1 > p8) {
                        break;
                    }
                    v6_2.append(v2_0);
                }
                v0_1++;
            }
            return v6_2.toString();
        } else {
            return p7;
        }
    }

    public void initData()
    {
        com.yunke.module_base.vm.BaseViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            sg3 v1_10 = this.getContext().getString(com.yunke.lib_common.R$string.save);
            v1_10.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v0_0, v1_10, 0, 0, 6, 0);
        }
        com.yunke.module_base.vm.BaseViewModel v0_2 = ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.loadData(this.getContext());
        }
        if (this.title.length() <= 0) {
            com.yunke.module_base.vm.BaseViewModel v0_5 = this.getToolBarView();
            if (v0_5 != null) {
                sg3 v1_2 = this.getString(com.yunke.lib_common.R$string.prompt);
                v1_2.getClass();
                v0_5.setTitleText(v1_2);
            }
        } else {
            com.yunke.module_base.vm.BaseViewModel v0_6 = this.getToolBarView();
            if (v0_6 != null) {
                v0_6.setTitleText(this.title);
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.title, this.getString(com.yunke.lib_common.R$string.custom_prompt_words))) {
            com.yunke.aioutbound.view.prompt.PromptWordViewModel v2_2 = ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) this.viewModel());
            if (v2_2 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v2_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new sg3(v2_2, this.id, this.callType, 0), 2, 0);
            }
            return;
        } else {
            com.yunke.module_base.vm.BaseViewModel v0_10 = this.getTAG();
            v0_10.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_10, "测试  设置提示词 设置null");
            this.setContentLayout("");
            return;
        }
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void setListener()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            v0_0.setMenuListener(new b0(this, 18));
        }
        rg3 v1_1;
        rg3 v1_0 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.tvAdd;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_1, new ef2(this, 10));
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.etContent;
            if (v0_3 != 0) {
                v0_3.setOnTouchListener(new h41(1));
            }
        }
        int v0_11;
        if (!tm2.c0(this.callType)) {
            if ((!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOuFamily(tm2.F(this.callType))) && (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(this.callType), com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode()))) {
                v0_11 = 1000000;
            } else {
                v0_11 = 50000;
            }
        } else {
            v0_11 = 12000;
        }
        this.maxToken = v0_11;
        int v0_13 = ((com.yunke.aioutbound.databinding.ActivityPromptWordBinding) this.viewBinding());
        if (v0_13 != 0) {
            int v0_14 = v0_13.etContent;
            if (v0_14 != 0) {
                v0_14.addTextChangedListener(new rg3(this));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_6.c;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(22, new pg3(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(22, new pg3(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.prompt.PromptWordViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.b;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(22, new pg3(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_save_prompt").observe(this, new l32(22, new pg3(this, 3)));
        return;
    }
}

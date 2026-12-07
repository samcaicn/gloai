package com.yunke.aioutbound.view.main.mine;
public final class FeedbackActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private String dateText;
    private java.util.ArrayList mDateList;
    private final int maxNum;

    public FeedbackActivity()
    {
        this.maxNum = 150;
        this.mDateList = new java.util.ArrayList();
        return;
    }

    public static final synthetic String access$getDateText$p(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0)
    {
        return p0.dateText;
    }

    public static final synthetic java.util.ArrayList access$getMDateList$p(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0)
    {
        return p0.mDateList;
    }

    public static final synthetic void access$setCountText(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0, int p1)
    {
        p0.setCountText(p1);
        return;
    }

    public static final synthetic void access$setDateText$p(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0, String p1)
    {
        p0.dateText = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityFeedbackBinding access$viewBinding(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) p0.viewBinding());
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.FeedbackActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.FeedbackActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.mine.FeedbackActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.mine.FeedbackActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void setCountText(int p7)
    {
        android.text.Editable v1_0 = 0;
        if (p7 <= this.maxNum) {
            int v2_3 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) this.viewBinding());
            if (v2_3 != 0) {
                v1_0 = v2_3.tvCount;
            }
            int v2_4 = this.maxNum;
            String v3_1 = new StringBuilder();
            v3_1.append(p7);
            v3_1.append("/");
            v3_1.append(v2_4);
            com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v1_0, v3_1.toString(), String.valueOf(p7), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        } else {
            android.widget.EditText v7_4 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) this.viewBinding());
            if (v7_4 != null) {
                android.widget.EditText v7_5 = v7_4.etContent;
                if (v7_5 != null) {
                    String v0_3 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) this.viewBinding());
                    if (v0_3 != null) {
                        String v0_4 = v0_3.etContent;
                        if (v0_4 != null) {
                            v1_0 = v0_4.getText();
                        }
                    }
                    v7_5.setText(String.valueOf(v1_0).substring(0, this.maxNum));
                }
            }
            android.widget.EditText v7_7 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) this.viewBinding());
            if (v7_7 != null) {
                android.widget.EditText v7_8 = v7_7.etContent;
                if (v7_8 != null) {
                    v7_8.setSelection(this.maxNum);
                }
            }
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.mine.FeedbackActivity p13)
    {
        com.yunke.aioutbound.view.main.mine.FeedbackViewModel v2_1 = ((com.yunke.aioutbound.view.main.mine.FeedbackViewModel) p13.viewModel());
        if (v2_1 != null) {
            String v0_2;
            String v0_6 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) p13.viewBinding());
            if (v0_6 == null) {
                v0_2 = "";
            } else {
                String v0_7 = v0_6.etContent;
                if (v0_7 == null) {
                } else {
                    String v0_1 = v0_7.getText();
                    if (v0_1 == null) {
                    } else {
                        v0_2 = v0_1.toString();
                        if (v0_2 == null) {
                        }
                    }
                }
            }
            String v13_4;
            android.text.Editable v5 = v0_2;
            String v13_1 = p13.dateText;
            if ((v13_1 == null) || (v13_1.length() <= 0)) {
                v13_4 = ee.h("log_", com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"yyyy-MM-dd"})));
            } else {
                v13_4 = "log_".concat(v13_1);
            }
            String v4 = v13_4;
            java.io.File v3_4 = new java.io.File(a65.a(com.yunke.lib_common.file.FileUtil.INSTANCE.getLogPath(), v4));
            String v13_8 = v2_1.getTAG();
            v13_8.getClass();
            qq0.s("上传日志 text=", v5, "  上传日志 path=", v3_4.getAbsolutePath(), v13_8);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v2_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new oh1(v2_1, v3_4, v4, v5, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0)
    {
        p0.showDate();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.mine.FeedbackActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.onBackPressed();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.mine.FeedbackActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.mDateList.clear();
            p1.mDateList.addAll(((java.util.Collection) p2));
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showDate()
    {
        com.yunke.aioutbound.dialog.DateWheelDialog v0_1 = new com.yunke.aioutbound.dialog.DateWheelDialog(this.getContext());
        v0_1.show();
        com.github.gzuliyujiang.wheelview.widget.WheelView v1_5 = v0_1.getWindow();
        if (v1_5 != null) {
            int v2_0;
            int v2_6 = v0_1.getWindow();
            if (v2_6 == 0) {
                v2_0 = 0;
            } else {
                v2_0 = v2_6.getAttributes();
                if (v2_0 == 0) {
                } else {
                    v2_0.width = ((com.yunke.lib_common.util.DisplayUtil.getWidth(v0_1.getContext()) * 300) / 375);
                    v2_0.height = ((int) ((((double) com.yunke.lib_common.util.DisplayUtil.getWidth(v0_1.getContext())) * 4614388178203810202) / 4613937818241073152));
                }
            }
            v1_5.setAttributes(v2_0);
        }
        com.github.gzuliyujiang.wheelview.widget.WheelView v1_2 = this.getString(com.yunke.lib_common.R$string.select_date);
        v1_2.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogWheelDateBinding) v0_1.getMViewBinding());
        if (v2_2 != 0) {
            int v2_3 = v2_2.tvTitle;
            if (v2_3 != 0) {
                v2_3.setText(v1_2);
            }
        }
        com.github.gzuliyujiang.wheelview.widget.WheelView v1_3 = this.mDateList;
        v1_3.getClass();
        v0_1.a = 0;
        com.github.gzuliyujiang.wheelview.widget.WheelView v3_11 = ((com.yunke.aioutbound.databinding.DialogWheelDateBinding) v0_1.getMViewBinding());
        if (v3_11 != null) {
            com.github.gzuliyujiang.wheelview.widget.WheelView v3_12 = v3_11.wheelView;
            if (v3_12 != null) {
                v3_12.setData(v1_3);
            }
        }
        if (v1_3.size() <= 0) {
            com.github.gzuliyujiang.wheelview.widget.WheelView v1_7 = ((com.yunke.aioutbound.databinding.DialogWheelDateBinding) v0_1.getMViewBinding());
            if (v1_7 != null) {
                com.github.gzuliyujiang.wheelview.widget.WheelView v1_8 = v1_7.wheelView;
                if (v1_8 != null) {
                    v1_8.setDefaultPosition(0);
                }
            }
        } else {
            com.github.gzuliyujiang.wheelview.widget.WheelView v1_10 = ((com.yunke.aioutbound.databinding.DialogWheelDateBinding) v0_1.getMViewBinding());
            if (v1_10 != null) {
                com.github.gzuliyujiang.wheelview.widget.WheelView v1_11 = v1_10.wheelView;
                if (v1_11 != null) {
                    v1_11.setDefaultPosition(0);
                }
            }
        }
        v0_1.b = new xs3(this, 17);
        return;
    }

    public void initData()
    {
        kotlinx.coroutines.CoroutineScope v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        kotlinx.coroutines.CoroutineScope v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            kotlinx.coroutines.CoroutineDispatcher v1_0 = this.getString(com.yunke.lib_common.R$string.feedback);
            v1_0.getClass();
            v0_3.setTitleText(v1_0);
        }
        this.setCountText(0);
        com.yunke.aioutbound.view.main.mine.FeedbackViewModel v6_2 = ((com.yunke.aioutbound.view.main.mine.FeedbackViewModel) this.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new nh1(v6_2, 0), 2, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        com.yunke.lib_common.listener.ViewClick v0_2 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.lib_common.listener.ViewClick v0_3 = v0_2.etContent;
            if (v0_3 != null) {
                v0_3.addTextChangedListener(new a9(this, 9));
            }
        }
        mh1 v1_2;
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        mh1 v1_1 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) this.viewBinding());
        android.widget.TextView v2_0 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvSubmit;
        }
        v0_1.setOnTouchListener(v1_2, new mh1(this, 0));
        mh1 v1_4 = ((com.yunke.aioutbound.databinding.ActivityFeedbackBinding) this.viewBinding());
        if (v1_4 != null) {
            v2_0 = v1_4.tvDate;
        }
        v0_1.setOnTouchListener(v2_0, new mh1(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.main.mine.FeedbackViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(24, new lh1(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.mine.FeedbackViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(24, new lh1(this, 1)));
            }
        }
        return;
    }
}

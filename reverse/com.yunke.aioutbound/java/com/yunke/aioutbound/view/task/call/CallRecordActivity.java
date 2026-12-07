package com.yunke.aioutbound.view.task.call;
public final class CallRecordActivity extends com.yunke.module_base.view.activity.BaseListActivity {
    public String callActionId;
    private com.yunke.module_db.bean.CallRecordDbBean dbBean;
    private int endTime;
    private final android.os.Handler handler;
    public long id;
    private android.media.MediaPlayer mMediaPlayer;
    private boolean pendingTagPopup;
    public String phone;
    private String playUrl;
    private Runnable runnable;
    public String taskId;
    public String title;
    private float wkDownRawX;
    private float wkDownRawY;
    private float wkDownX;
    private float wkDownY;
    private float wxDownRawX;
    private float wxDownRawY;
    private float wxDownX;
    private float wxDownY;

    public CallRecordActivity()
    {
        this.title = "";
        this.taskId = "";
        this.phone = "";
        this.callActionId = "";
        this.playUrl = "";
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic boolean B(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, int p1, android.view.View p2, android.view.MotionEvent p3)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setListener$lambda$3(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, com.yunke.module_api.bean.SystemTagBean p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static final synthetic android.media.MediaPlayer access$getMMediaPlayer$p(com.yunke.aioutbound.view.task.call.CallRecordActivity p0)
    {
        return p0.mMediaPlayer;
    }

    public static final synthetic void access$setPlayProgress(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, int p1, int p2)
    {
        p0.setPlayProgress(p1, p2);
        return;
    }

    public static final synthetic void access$showIntentionTagDialog(com.yunke.aioutbound.view.task.call.CallRecordActivity p0)
    {
        p0.showIntentionTagDialog();
        return;
    }

    public static final synthetic void access$startProgressUpdate(com.yunke.aioutbound.view.task.call.CallRecordActivity p0)
    {
        p0.startProgressUpdate();
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.call.CallRecordActivity p0)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setListener$lambda$5(p0);
    }

    private final void onWeixinClick()
    {
        String v0_0 = this.getTAG();
        v0_0.getClass();
        String v1_1 = this.dbBean;
        com.yunke.module_api.bean.HangupTaskConfigBean v2_5 = new StringBuilder("手动加微信 dbBean=");
        v2_5.append(v1_1);
        com.yunke.lib_common.util.LogUtil.w(v0_0, v2_5.toString());
        String v0_1 = this.dbBean;
        if (v0_1 != null) {
            String v1_0 = v0_1.getCustomerName();
            if (v1_0.length() == 0) {
                v1_0 = v0_1.getPhone();
            }
            String v0_2 = v0_1.getPhone();
            v1_0.getClass();
            v0_2.getClass();
            com.yunke.module_api.bean.HangupTaskConfigBean v2_3 = tm2.o(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType());
            if (v2_3 != null) {
                p35.a(this, v1_0, v0_2, v2_3);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.call.CallRecordActivity p0)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setListener$lambda$0(p0);
    }

    private final void playRecord()
    {
        if (oz4.g != nc3.d) {
            if ((oz4.g != nc3.a) && (oz4.g != nc3.c)) {
                if (oz4.g == nc3.b) {
                    android.widget.ImageButton v0_3 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
                    if (v0_3 != null) {
                        android.widget.ImageButton v0_4 = v0_3.ibPlay;
                        if (v0_4 != null) {
                            v0_4.setImageResource(ep3.ic_call_record_stop);
                        }
                    }
                    oz4.i();
                    this.startProgressUpdate();
                }
                return;
            } else {
                android.widget.ImageButton v0_6 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
                if (v0_6 != null) {
                    android.widget.ImageButton v0_7 = v0_6.ibPlay;
                    if (v0_7 != null) {
                        v0_7.setImageResource(ep3.ic_call_record_play);
                    }
                }
                oz4.c();
                this.stopProgressUpdate();
                return;
            }
        } else {
            android.widget.ImageButton v0_9 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
            if (v0_9 != null) {
                android.widget.ImageButton v0_10 = v0_9.ibPlay;
                if (v0_10 != null) {
                    v0_10.setImageResource(ep3.ic_call_record_stop);
                }
            }
            this.startPlay();
            return;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.startPlay$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit r()
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setListener$lambda$2();
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    private final void setChatData()
    {
        android.widget.TextView v1_1 = this.getToolBarView();
        String v7 = 0;
        if (v1_1 != null) {
            android.widget.TextView v3_0;
            android.widget.TextView v3_9 = this.dbBean;
            if (v3_9 == null) {
                v3_0 = 0;
            } else {
                v3_0 = v3_9.getIntention();
            }
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v1_1, com.yunke.lib_common.util.CallTagI18n.INSTANCE.localize(this, v3_0), 0, 0, 6, 0);
        }
        android.widget.TextView v1_0 = this.getToolBarView();
        if (v1_0 != null) {
            v1_0.setMenuEndIcon(Integer.valueOf(ep3.ic_script_edit_icon));
        }
        android.widget.TextView v1_3;
        android.widget.TextView v1_2 = this.dbBean;
        if (v1_2 == null) {
            v1_3 = "";
        } else {
            v1_3 = v1_2.getPath();
            if (v1_3 == null) {
            }
        }
        this.playUrl = v1_3;
        oz4.b(v1_3, new a50(this, 3));
        android.widget.TextView v1_5 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v1_5 != null) {
            android.widget.TextView v1_6 = v1_5.tvSummary;
            if (v1_6 != null) {
                String v0_1;
                android.widget.TextView v3_3 = this.dbBean;
                if (v3_3 == null) {
                    v0_1 = 8;
                } else {
                    android.widget.TextView v3_4 = v3_3.getSummary();
                    if ((v3_4 == null) || (v3_4.length() <= 0)) {
                    } else {
                        android.widget.TextView v3_7 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
                        if (v3_7 != null) {
                            android.widget.TextView v3_8 = v3_7.tvSummary;
                            if (v3_8 != null) {
                                StringBuilder v4_1 = this.dbBean;
                                if (v4_1 != null) {
                                    v7 = v4_1.getSummary();
                                }
                                StringBuilder v4_3 = new StringBuilder("AI总结：");
                                v4_3.append(v7);
                                v3_8.setText(v4_3.toString());
                            }
                        }
                        v0_1 = 0;
                    }
                }
                v1_6.setVisibility(v0_1);
            }
        }
        String v0_4 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v0_4 != null) {
            String v0_5 = v0_4.tvUsage;
            if (v0_5 != null) {
                v0_5.setVisibility(8);
            }
        }
        return;
    }

    private static final kotlin.Unit setChatData$lambda$0(com.yunke.aioutbound.view.task.call.CallRecordActivity p1, int p2)
    {
        p1.endTime = p2;
        p1.setPlayProgress(0, 100).setupProgressListener();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.task.call.CallRecordActivity p0)
    {
        p0.playRecord();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1()
    {
        android.media.MediaPlayer v0_0 = oz4.d;
        if ((v0_0 == null) || (v0_0.isPlaying())) {
            android.media.MediaPlayer v0_1;
            android.media.MediaPlayer v0_6 = oz4.d;
            int v1 = 0;
            if (v0_6 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v0_6.getCurrentPosition();
            }
            android.media.MediaPlayer v0_2 = (v0_1 + -10000);
            if (v0_2 >= null) {
                v1 = v0_2;
            }
            android.media.MediaPlayer v0_3 = oz4.d;
            if (v0_3 != null) {
                v0_3.seekTo(v1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2()
    {
        int v0_0 = oz4.d;
        if ((v0_0 == 0) || (v0_0.isPlaying())) {
            int v0_1;
            int v0_6 = oz4.d;
            int v1_0 = 0;
            if (v0_6 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = v0_6.getCurrentPosition();
            }
            int v2_1;
            int v0_2 = (v0_1 + 10000);
            int v2_0 = oz4.d;
            if (v2_0 == 0) {
                v2_1 = 0;
            } else {
                v2_1 = v2_0.getDuration();
            }
            if (v0_2 >= v2_1) {
                int v0_3 = oz4.d;
                if (v0_3 != 0) {
                    v1_0 = v0_3.getDuration();
                }
                v0_2 = (v1_0 + -2000);
            }
            int v1_1 = oz4.d;
            if (v1_1 != 0) {
                v1_1.seekTo(v0_2);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final boolean setListener$lambda$3(com.yunke.aioutbound.view.task.call.CallRecordActivity p4, int p5, android.view.View p6, android.view.MotionEvent p7)
    {
        float v0_0 = p7.getActionMasked();
        if (v0_0 == 0) {
            p4.wxDownRawX = p7.getRawX();
            p4.wxDownRawY = p7.getRawY();
            p4.wxDownX = p6.getX();
            p4.wxDownY = p6.getY();
            return 1;
        } else {
            if (v0_0 != 1) {
                if (v0_0 == 2) {
                    float v5_4;
                    float v5_3 = p6.getParent();
                    if (!(v5_3 instanceof android.view.ViewGroup)) {
                        v5_4 = 0;
                    } else {
                        v5_4 = ((android.view.ViewGroup) v5_3);
                    }
                    float v0_2;
                    if (v5_4 == 0) {
                        v0_2 = 0;
                    } else {
                        v0_2 = v5_4.getWidth();
                    }
                    float v5_5;
                    float v0_5 = ((float) kotlin.ranges.RangesKt.coerceAtLeast((v0_2 - p6.getWidth()), 0));
                    if (v5_4 == 0) {
                        v5_5 = 0;
                    } else {
                        v5_5 = v5_4.getHeight();
                    }
                    float v5_8 = ((float) kotlin.ranges.RangesKt.coerceAtLeast((v5_5 - p6.getHeight()), 0));
                    p6.setX(kotlin.ranges.RangesKt.coerceIn(((p7.getRawX() + p4.wxDownX) - p4.wxDownRawX), 0, v0_5));
                    p6.setY(kotlin.ranges.RangesKt.coerceIn(((p7.getRawY() + p4.wxDownY) - p4.wxDownRawY), 0, v5_8));
                    return 1;
                } else {
                    if (v0_0 != 3) {
                        return 0;
                    }
                }
            }
            if ((p7.getActionMasked() == 1) && ((Math.abs((p7.getRawX() - p4.wxDownRawX)) < ((float) p5)) && (Math.abs((p7.getRawY() - p4.wxDownRawY)) < ((float) p5)))) {
                p6.performClick();
                p4.onWeixinClick();
            }
            return 1;
        }
    }

    private static final boolean setListener$lambda$4(com.yunke.aioutbound.view.task.call.CallRecordActivity p5, int p6, android.view.View p7, android.view.MotionEvent p8)
    {
        float v0_0 = p8.getActionMasked();
        if (v0_0 == 0) {
            p5.wkDownRawX = p8.getRawX();
            p5.wkDownRawY = p8.getRawY();
            p5.wkDownX = p7.getX();
            p5.wkDownY = p7.getY();
            return 1;
        } else {
            int v2_0 = 0;
            if (v0_0 != 1) {
                if (v0_0 == 2) {
                    float v6_3 = p7.getParent();
                    if ((v6_3 instanceof android.view.ViewGroup)) {
                        v2_0 = ((android.view.ViewGroup) v6_3);
                    }
                    float v6_4;
                    if (v2_0 == 0) {
                        v6_4 = 0;
                    } else {
                        v6_4 = v2_0.getWidth();
                    }
                    float v0_3;
                    float v6_7 = ((float) kotlin.ranges.RangesKt.coerceAtLeast((v6_4 - p7.getWidth()), 0));
                    if (v2_0 == 0) {
                        v0_3 = 0;
                    } else {
                        v0_3 = v2_0.getHeight();
                    }
                    float v0_6 = ((float) kotlin.ranges.RangesKt.coerceAtLeast((v0_3 - p7.getHeight()), 0));
                    p7.setX(kotlin.ranges.RangesKt.coerceIn(((p8.getRawX() + p5.wkDownX) - p5.wkDownRawX), 0, v6_7));
                    p7.setY(kotlin.ranges.RangesKt.coerceIn(((p8.getRawY() + p5.wkDownY) - p5.wkDownRawY), 0, v0_6));
                    return 1;
                } else {
                    if (v0_0 != 3) {
                        return 0;
                    }
                }
            }
            if ((p8.getActionMasked() == 1) && ((Math.abs((p8.getRawX() - p5.wkDownRawX)) < ((float) p6)) && (Math.abs((p8.getRawY() - p5.wkDownRawY)) < ((float) p6)))) {
                p7.performClick();
                float v6_14 = p5.getContext();
                float v5_3 = p5.dbBean;
                if (v5_3 != 0) {
                    v2_0 = v5_3.getPhone();
                }
                v6_14.getClass();
                a75.n(v6_14, v2_0);
            }
            return 1;
        }
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.aioutbound.view.task.call.CallRecordActivity p4)
    {
        int v0_1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        v0_1.getClass();
        int v0_4 = nc4.c.c(v0_1);
        int v2_2 = ((android.media.AudioManager) v0_4.b);
        if (!v0_4.a) {
            if (v2_2 != 0) {
                v2_2.setMode(0);
            }
            if (v2_2 != 0) {
                v2_2.setSpeakerphoneOn(1);
            }
            if (v2_2 != 0) {
                v2_2.setBluetoothScoOn(0);
            }
        } else {
            if (v2_2 != 0) {
                v2_2.setMode(3);
            }
            if (v2_2 != 0) {
                v2_2.setSpeakerphoneOn(0);
            }
            if (v2_2 != 0) {
                v2_2.setBluetoothScoOn(0);
            }
        }
        boolean v1_2 = v0_4.a;
        v0_4.a = (v1_2 ^ 1);
        if (v1_2) {
            android.widget.ImageButton v4_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) p4.viewBinding());
            if (v4_2 != null) {
                android.widget.ImageButton v4_3 = v4_2.ibOnSpeakerphone;
                if (v4_3 != null) {
                    v4_3.setImageResource(com.yunke.module_call.R$mipmap.ic_calling_on_speakerphone);
                }
            }
        } else {
            android.widget.ImageButton v4_5 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) p4.viewBinding());
            if (v4_5 != null) {
                android.widget.ImageButton v4_6 = v4_5.ibOnSpeakerphone;
                if (v4_6 != null) {
                    v4_6.setImageResource(com.yunke.module_call.R$mipmap.ic_calling_on_speakerphone_p);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.call.CallRecordActivity p3, com.yunke.module_db.bean.CallRecordDbBean p4)
    {
        String v0 = p3.getTAG();
        v0.getClass();
        qq0.r("排查异常情况 path= ", p4.getPath(), v0);
        p3.dbBean = p4;
        p3.setChatData();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, java.util.List p1)
    {
        if (p1 != null) {
            try {
                p0.getMAdapter().setList(p1);
            } catch (Exception v0_2) {
                v0_2.printStackTrace();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.task.call.CallRecordActivity p9, java.util.List p10)
    {
        if ((p9.pendingTagPopup) && (!p9.isFinishing())) {
            p9.pendingTagPopup = 0;
            if ((((java.util.Collection) p10) != null) && (!((java.util.Collection) p10).isEmpty())) {
                int v5;
                Boolean v1_1 = p9.dbBean;
                if (v1_1 == null) {
                    v5 = 0;
                } else {
                    v5 = v1_1.getIntention();
                }
                int v6;
                Boolean v1_3 = p9.dbBean;
                if (v1_3 == null) {
                    v6 = 0;
                } else {
                    v6 = v1_3.getTipType();
                }
                com.yunke.aioutbound.view.task.call.CallTagSelectPopup v2_1 = new com.yunke.aioutbound.view.task.call.CallTagSelectPopup(p9, p10, v5, v6, new a50(p9, 2));
                kotlin.Unit v9_2 = new pd3();
                int v10_1 = Boolean.TRUE;
                v9_2.a = v10_1;
                v9_2.b = 0;
                v9_2.h = 0;
                v9_2.c = Boolean.FALSE;
                v9_2.d = v10_1;
                v9_2.e = 1;
                v9_2.f = 1;
                v9_2.g = 0;
                v2_1.a = v9_2;
                v2_1.n();
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2$0(com.yunke.aioutbound.view.task.call.CallRecordActivity p11, com.yunke.module_api.bean.SystemTagBean p12)
    {
        p12.getClass();
        kotlinx.coroutines.CoroutineDispatcher v0_2 = p11.getTAG();
        v0_2.getClass();
        s12.u("修改意向标签 tagName=", p12.getTagName(), " tagCode=", p12.getTagCode(), v0_2);
        com.yunke.aioutbound.view.task.call.CallRecordViewModel v4_1 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) p11.viewModel());
        if (v4_1 != null) {
            kotlinx.coroutines.CoroutineDispatcher v0_1;
            kotlinx.coroutines.CoroutineScope v11_1 = p11.dbBean;
            if (v11_1 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v11_1.getId();
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v4_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new v50(v0_1, v4_1, p12, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.task.call.CallRecordActivity p8, com.yunke.module_api.bean.SystemTagBean p9)
    {
        com.yunke.lib_common.util.CallTagI18n v0_0 = p8.dbBean;
        if (v0_0 != null) {
            int v1_1 = p9.getTagName();
            if (v1_1 == 0) {
                v1_1 = "";
            }
            v0_0.setIntention(v1_1);
        }
        com.yunke.lib_common.util.CallTagI18n v0_2 = p8.dbBean;
        if (v0_2 != null) {
            v0_2.setTipType(p9.getTagCode());
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v2 = p8.getToolBarView();
        if (v2 != null) {
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2, com.yunke.lib_common.util.CallTagI18n.INSTANCE.localize(p8, p9.getTagName()), 0, 0, 6, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.ivWorker;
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

    private final void setPlayProgress(int p4, int p5)
    {
        long v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v0_2 != 0) {
            long v0_6 = v0_2.progressBarCustom;
            if (v0_6 != 0) {
                v0_6.setProgress(p4);
            }
        }
        long v0_9 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v0_9 != 0) {
            long v0_1 = v0_9.progressBarCustom;
            if (v0_1 != 0) {
                v0_1.setMax(p5);
            }
        }
        String v5_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v5_2 != null) {
            String v5_3 = v5_2.tvStartTime;
            if (v5_3 != null) {
                v5_3.setText(com.yunke.lib_common.util.DateUtil.INSTANCE.timestampToString(((long) (p4 / 1000))));
            }
        }
        android.widget.TextView v4_4 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v4_4 != null) {
            android.widget.TextView v4_5 = v4_4.tvEndTime;
            if (v4_5 != null) {
                v4_5.setText(com.yunke.lib_common.util.DateUtil.INSTANCE.timestampToString(((long) this.endTime)));
            }
        }
        return;
    }

    private final void setupProgressListener()
    {
        try {
            this.runnable = new a0(this, 7);
            return;
        } catch (String v0_3) {
            v0_3.printStackTrace();
            String v3_1 = this.getTAG();
            v3_1.getClass();
            StringBuilder v1_2 = new StringBuilder("排查异常情况  setupProgressListener e=");
            v1_2.append(v0_3);
            com.yunke.lib_common.util.LogUtil.w(v3_1, v1_2.toString());
            return;
        }
    }

    private final void showIntentionTagDialog()
    {
        if (this.dbBean != null) {
            this.pendingTagPopup = 1;
            com.yunke.aioutbound.view.task.call.CallRecordViewModel v0_4 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
            if (v0_4 != null) {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_4, new u50(2, 0), new j0(v0_4, 16), 0, 0, 0, 0, 0, 124, 0);
            }
            return;
        } else {
            int v10_3 = this.getTAG();
            v10_3.getClass();
            com.yunke.lib_common.util.LogUtil.w(v10_3, "意向标签弹窗：记录未加载完成，忽略点击");
            return;
        }
    }

    private final void startPlay()
    {
        if (this.playUrl.length() <= 0) {
            androidx.lifecycle.MutableLiveData v0_8 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
            if (v0_8 != null) {
                androidx.lifecycle.MutableLiveData v0_9 = v0_8.getToastLd();
                if (v0_9 != null) {
                    v0_9.postValue(this.getString(com.yunke.lib_common.R$string.audio_file_not_found));
                }
            }
        } else {
            try {
                int v1_2 = this.getSystemService("audio");
                v1_2.getClass();
                int v1_3 = ((android.media.AudioManager) v1_2);
                v1_3.setMode(0);
                v1_3.setSpeakerphoneOn(1);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (int v1_5) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_5));
            }
            if (!oz4.e(this.playUrl, new z40(this, 1), new a50(this, 1))) {
                androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
                if (v0_5 != null) {
                    androidx.lifecycle.MutableLiveData v0_6 = v0_5.getToastLd();
                    if (v0_6 != null) {
                        v0_6.postValue(this.getString(com.yunke.lib_common.R$string.play_failed_retry));
                    }
                }
            }
        }
        return;
    }

    private static final kotlin.Unit startPlay$lambda$1(com.yunke.aioutbound.view.task.call.CallRecordActivity p2)
    {
        android.media.MediaPlayer v0_0 = p2.runnable;
        if (v0_0 != null) {
            p2.handler.post(v0_0);
        }
        p2.mMediaPlayer = oz4.d;
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit startPlay$lambda$2(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.ibPlay;
            if (v0_4 != null) {
                v0_4.setImageResource(ep3.ic_call_record_play);
                return kotlin.Unit.INSTANCE;
            }
        }
        return 0;
    }

    private final void startProgressUpdate()
    {
        Runnable v0 = this.runnable;
        if (v0 != null) {
            this.handler.postDelayed(v0, 450);
        }
        return;
    }

    private final void stopProgressUpdate()
    {
        Runnable v0 = this.runnable;
        if (v0 != null) {
            this.handler.removeCallbacks(v0);
        }
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.task.call.CallRecordActivity p0)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.startPlay$lambda$1(p0);
    }

    public static synthetic boolean u(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, int p1, android.view.View p2, android.view.MotionEvent p3)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setListener$lambda$4(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, com.yunke.module_api.bean.SystemTagBean p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setLiveDataListener$lambda$2$0(p0, p1);
    }

    public static synthetic kotlin.Unit w()
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setListener$lambda$1();
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setChatData$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, com.yunke.module_db.bean.CallRecordDbBean p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.task.call.CallRecordActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.call.CallRecordActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.task.call.CallRecordAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.module_base.vm.BaseViewModel v0_4 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1092616192);
        t50 v1_7 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v1_7 != null) {
            t50 v1_0 = v1_7.recyclerView;
            if (v1_0 != null) {
                ee.x(v0_4, 0, v0_4, 0, v1_0);
            }
        }
        com.yunke.module_base.vm.BaseViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText(this.title);
        }
        com.yunke.module_base.vm.BaseViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.task.call.CallRecordViewModel v2_2 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
        if (v2_2 != null) {
            long v3 = this.id;
            String v5 = this.taskId;
            String v6 = this.phone;
            String v7 = this.callActionId;
            v5.getClass();
            v6.getClass();
            v7.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v2_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new t50(v2_2, v3, v5, v6, v7, 0), 2, 0);
        }
        return;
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

    public void onDestroy()
    {
        super.onDestroy();
        int v0_2 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        v0_2.getClass();
        int v0_5 = ((android.media.AudioManager) nc4.c.c(v0_2).b);
        if (v0_5 != 0) {
            v0_5.setMode(0);
        }
        if (v0_5 != 0) {
            v0_5.setSpeakerphoneOn(0);
        }
        if (v0_5 != 0) {
            v0_5.setBluetoothScoOn(0);
        }
        oz4.j();
        this.runnable = 0;
        return;
    }

    public void onStop()
    {
        super.onStop();
        oz4.c();
        this.stopProgressUpdate();
        return;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 1));
        }
        int v2_2;
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        int v2_1 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        android.widget.ImageButton v3 = 0;
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.ibPlay;
        }
        int v2_5;
        v0_1.setOnTouchListener(v2_2, new z40(this, 0));
        int v2_4 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v2_4 == 0) {
            v2_5 = 0;
        } else {
            v2_5 = v2_4.ibReturnNow;
        }
        int v2_8;
        v0_1.setOnTouchListener(v2_5, new h2(23));
        int v2_7 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v2_7 == 0) {
            v2_8 = 0;
        } else {
            v2_8 = v2_7.ibFastForward;
        }
        v0_1.setOnTouchListener(v2_8, new h2(24));
        int v2_11 = android.view.ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
        android.widget.ImageView v4_7 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v4_7 != null) {
            android.widget.ImageView v4_8 = v4_7.ivWeixin;
            if (v4_8 != null) {
                v4_8.setOnTouchListener(new b50(this, v2_11, 0));
            }
        }
        int v2_16 = android.view.ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
        android.widget.ImageView v4_10 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v4_10 != null) {
            android.widget.ImageView v4_11 = v4_10.ivWorker;
            if (v4_11 != null) {
                v4_11.setOnTouchListener(new b50(this, v2_16, 1));
            }
        }
        z40 v1_2 = ((com.yunke.aioutbound.databinding.ActivityCallRecordBinding) this.viewBinding());
        if (v1_2 != null) {
            v3 = v1_2.ibOnSpeakerphone;
        }
        v0_1.setOnClickListener(v3, new z40(this, 2));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.b;
            if (v0_14 != null) {
                v0_14.observe(this, new z(7, new a50(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new z(7, new a50(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(7, new a50(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(7, new a50(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.task.call.CallRecordViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new z(7, new a50(this, 0)));
            }
        }
        return;
    }
}

package com.yunke.lib_call.activity;
public final class IdleActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static volatile com.yunke.lib_call.activity.IdleActivity E = None;
    public static volatile long F = 255;
    public long A;
    public com.yunke.module_base.view.dialog.MessageDialog B;
    public com.yunke.module_api.bean.AnalyzeBean C;
    public final java.util.ArrayList a;
    public final java.util.ArrayList b;
    public final java.util.ArrayList c;
    public final java.util.ArrayList d;
    public com.yunke.lib_call.window.idle.IdleDataAdapter e;
    public com.yunke.lib_call.window.idle.IdleTypeAdapter f;
    public com.yunke.lib_call.window.idle.IdleGroupAdapter g;
    public com.yunke.lib_call.window.idle.IdleGroupAdapter h;
    public String i;
    public final java.util.LinkedHashMap j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public String o;
    public final String p;
    public String q;
    public long r;
    public String s;
    public long t;
    public long u;
    public boolean v;
    public boolean w;
    public com.yunke.lib_call.postcall.reports.AnalyzeReporter x;
    public android.os.CountDownTimer y;
    public long z;

    public IdleActivity()
    {
        this.a = new java.util.ArrayList();
        this.b = new java.util.ArrayList();
        this.c = new java.util.ArrayList();
        this.d = new java.util.ArrayList();
        this.i = "";
        this.j = new java.util.LinkedHashMap();
        this.o = "";
        this.p = "";
        this.q = "";
        this.t = -1;
        this.z = -1;
        return;
    }

    public static String r(int p1)
    {
        if (p1 >= 10) {
            return String.valueOf(p1);
        } else {
            return ee.f(p1, "0");
        }
    }

    public static synthetic void v(com.yunke.lib_call.activity.IdleActivity p1, int p2)
    {
        int v2_2;
        if ((p2 & 1) == 0) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        p1.u(v2_2, 1);
        return;
    }

    public final void A()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_2 = this.d;
        java.util.ArrayList v2_1 = v1_2.size();
        int v3 = 0;
        int v4_2 = 0;
        while (v4_2 < v2_1) {
            kotlin.Unit v5_4 = v1_2.get(v4_2);
            v4_2++;
            if (((com.yunke.module_api.bean.CustomerGroupBean) v5_4).isSelected()) {
                v0_1.add(v5_4);
            }
        }
        if (!v0_1.isEmpty()) {
            java.util.ArrayList v2_0 = this.a;
            java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_0));
            int v4_1 = v2_0.size();
            while (v3 < v4_1) {
                kotlin.Unit v5_0 = v2_0.get(v3);
                v3++;
                kotlin.Unit v5_1 = ((com.yunke.lib_call.window.idle.IdleDataBean) v5_0);
                if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getTitle(), this.getContext().getString(com.yunke.lib_common.R$string.communication_phase))) {
                    v5_1.setContent(((com.yunke.module_api.bean.CustomerGroupBean) kotlin.collections.CollectionsKt.first(v0_1)).getName());
                    kotlin.Unit v5_2 = this.e;
                    if (v5_2 != null) {
                        v5_2.notifyDataSetChanged();
                    }
                }
                v1_1.add(kotlin.Unit.INSTANCE);
            }
        }
        return;
    }

    public final void B()
    {
        java.util.ArrayList v1 = this.a;
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1));
        int v2_1 = v1.size();
        int v3 = 0;
        while (v3 < v2_1) {
            kotlin.Unit v4_0 = v1.get(v3);
            v3++;
            kotlin.Unit v4_1 = ((com.yunke.lib_call.window.idle.IdleDataBean) v4_0);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_1.getTitle(), this.getContext().getString(com.yunke.lib_common.R$string.customer_time))) {
                v4_1.setContent(this.i);
                kotlin.Unit v4_2 = this.e;
                if (v4_2 != null) {
                    v4_2.notifyDataSetChanged();
                }
            }
            v0_1.add(kotlin.Unit.INSTANCE);
        }
        return;
    }

    public final void initData()
    {
        com.yunke.lib_call.activity.IdleActivity.E = this;
        g2.f0("IdleActivity initData", 1);
        this.e = new com.yunke.lib_call.window.idle.IdleDataAdapter(new cs2(this, 17));
        this.f = new com.yunke.lib_call.window.idle.IdleTypeAdapter(new fs2(this, 18));
        this.g = new com.yunke.lib_call.window.idle.IdleGroupAdapter(new xs3(this, 20));
        this.h = new com.yunke.lib_call.window.idle.IdleGroupAdapter(new cs1(this, 21));
        String v0_17 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v0_17 != null) {
            String v0_18 = v0_17.dataRv;
            if (v0_18 != null) {
                v0_18.setAdapter(this.e);
            }
        }
        String v0_20 = new androidx.recyclerview.widget.LinearLayoutManager(this.getContext());
        v0_20.setOrientation(0);
        com.yunke.lib_call.postcall.reports.AnalyzeReporter v2_14 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v2_14 != null) {
            com.yunke.lib_call.postcall.reports.AnalyzeReporter v2_15 = v2_14.typeRv;
            if (v2_15 != null) {
                v2_15.setLayoutManager(v0_20);
            }
        }
        String v0_23 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v0_23 != null) {
            String v0_24 = v0_23.typeRv;
            if (v0_24 != null) {
                v0_24.setAdapter(this.f);
            }
        }
        String v0_26 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v0_26 != null) {
            String v0_27 = v0_26.groupLayout;
            if (v0_27 != null) {
                String v0_28 = v0_27.groupRv;
                if (v0_28 != null) {
                    v0_28.setAdapter(this.g);
                }
            }
        }
        String v0_30 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v0_30 != null) {
            String v0_31 = v0_30.progressLayout;
            if (v0_31 != null) {
                String v0_32 = v0_31.groupRv;
                if (v0_32 != null) {
                    v0_32.setAdapter(this.h);
                }
            }
        }
        String v0_34 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v0_34 != null) {
            String v0_35 = v0_34.progressLayout;
            if (v0_35 != null) {
                String v0_36 = v0_35.tvGroup;
                if (v0_36 != null) {
                    v0_36.setText("选择沟通阶段");
                }
            }
        }
        String v0_39 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        com.yunke.lib_call.postcall.reports.AnalyzeReporter v2_1 = 0;
        if (v0_39 != null) {
            String v0_40 = v0_39.dateLayout;
            if (v0_40 != null) {
                String v0_41 = v0_40.wheelView;
                if (v0_41 != null) {
                    v0_41.h(y01.c(), 0, 0);
                }
            }
        }
        com.yunke.lib_call.postcall.reports.AnalyzeReporter v3_1 = this.getIntent().getLongExtra("intent_id", 0);
        this.r = v3_1;
        com.yunke.lib_call.activity.IdleActivity.F = v3_1;
        this.s = this.getIntent().getStringExtra("intent_bairong_request_id");
        String v0_5 = this.getIntent().getStringExtra("intent_report_id");
        if (v0_5 == null) {
            v0_5 = this.getIntent().getStringExtra("intent_report_id");
            if (v0_5 == null) {
                v0_5 = "";
            }
        }
        this.q = v0_5;
        if (v0_5.length() <= 0) {
            com.yunke.lib_call.postcall.reports.AnalyzeReporter v3_10;
            long v4_1 = this.r;
            com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
            com.yunke.lib_call.postcall.reports.AnalyzeReporter v3_6 = com.yunke.lib_call.postcall.DefaultDataReportService.n(v4_1);
            if (v3_6 != null) {
                v3_10 = ((com.yunke.lib_call.postcall.reports.AnalyzeReporter) com.yunke.lib_call.postcall.DefaultDataReportService.g.get(v3_6.a.getReportId()));
            } else {
                v3_10 = 0;
            }
            if (v3_10 == null) {
                v3_10 = com.yunke.lib_call.postcall.DefaultDataReportService.h;
                if ((v3_10 == null) || (v3_10.a != this.r)) {
                    this.x = v2_1;
                    com.yunke.lib_call.postcall.reports.AnalyzeReporter v2_3 = this.getTAG();
                    v2_3.getClass();
                    com.yunke.lib_call.postcall.reports.AnalyzeReporter v3_11 = this.x;
                    long v4_5 = this.r;
                    long v6_2 = new StringBuilder("IdleActivity 获取 Reporter runner=");
                    v6_2.append(v3_11);
                    v6_2.append(" dbId=");
                    v6_2.append(v4_5);
                    s12.y(v6_2, " reportId=", v0_5, v2_3);
                    if (this.x == null) {
                        com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
                        com.yunke.lib_call.postcall.reports.AnalyzeReporter v2_6 = com.yunke.lib_call.postcall.DefaultDataReportService.h;
                        if (v2_6 != null) {
                            v2_6.v = 0;
                        }
                        if (v0_5.length() > 0) {
                            com.yunke.lib_call.postcall.reports.AnalyzeReporter v2_10 = ((com.yunke.lib_call.postcall.reports.AnalyzeReporter) com.yunke.lib_call.postcall.DefaultDataReportService.g.get(v0_5));
                            if (v2_10 != null) {
                                v2_10.v = 0;
                            }
                            com.yunke.lib_call.postcall.DefaultDataReportService.p(v0_5);
                        }
                        String v0_9 = this.getTAG();
                        v0_9.getClass();
                        com.yunke.lib_common.util.LogUtil.w(v0_9, "mAnalyzeReporter 为 null（dbId 不匹配），已标记 Reporter.popupAlive=false，启动兜底超时");
                    }
                    String v0_11 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
                    if (v0_11 != null) {
                        v0_11.query(this.r);
                    }
                    return;
                }
            }
            v2_1 = v3_10;
        } else {
            com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
            v2_1 = com.yunke.lib_call.postcall.DefaultDataReportService.l(v0_5);
        }
    }

    public final void l()
    {
        int v0_0 = this.y;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.y = 0;
        return;
    }

    public final void m(String p7)
    {
        this.l();
        long v0 = this.t;
        boolean v2 = this.v;
        this.v = 0;
        this.u = 0;
        this.w = 0;
        this.t = 0;
        this.k = 1;
        if ((v0 <= 0) && (!v2)) {
            return;
        } else {
            String v6_1 = this.getTAG();
            v6_1.getClass();
            StringBuilder v3_2 = new StringBuilder("clearGapCountdownStateForIncomingPolicy reason=");
            v3_2.append(p7);
            v3_2.append(" prevSec=");
            v3_2.append(v0);
            v3_2.append(" prevPaused=");
            v3_2.append(v2);
            com.yunke.lib_common.util.LogUtil.w(v6_1, v3_2.toString());
            return;
        }
    }

    public final void n(android.widget.FrameLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5)
    {
        new com.yunke.lib_common.animation.AnimationUtil().endAnimation(this.getContext(), p5, com.yunke.module_base.R$anim.view_out_from_down, new hs1(p4));
        return;
    }

    public final String o(long p2)
    {
        int v0_2;
        if (g2.b.isEmpty()) {
            v0_2 = com.yunke.lib_common.R$string.idle_return_in_seconds;
        } else {
            v0_2 = com.yunke.lib_common.R$string.call_next;
        }
        String v1_1 = this.getContext().getString(v0_2, new Object[] {String.valueOf(p2)}));
        v1_1.getClass();
        return v1_1;
    }

    public final void onDestroy()
    {
        this.s("ACTIVITY_DESTROY");
        String v0_10 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_10 != null) {
            v0_10.cancelRetryAnalyze();
        }
        String v0_11 = this.x;
        if (v0_11 != null) {
            v0_11.v = 0;
        }
        String v0_3 = this.x;
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v2_2 = 0;
        if (v0_3 != null) {
            String v0_5 = v0_3.k;
            if (v0_5 != null) {
                if (v0_5.length() <= 0) {
                    v0_5 = 0;
                }
                if (v0_5 != null) {
                    com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
                    String v3_5 = ((com.yunke.lib_call.postcall.reports.AnalyzeReporter) com.yunke.lib_call.postcall.DefaultDataReportService.g.get(v0_5));
                    if (v3_5 != null) {
                        v3_5.v = 0;
                    }
                    com.yunke.lib_call.postcall.DefaultDataReportService.p(v0_5);
                }
            }
        }
        String v0_9;
        if (hy.g) {
            v0_9 = 0;
        } else {
            long v7_0 = this.t;
            String v0_8 = v7_0 cmp 0;
            if (v0_8 >= null) {
                if (v0_8 <= null) {
                } else {
                    v0_9 = Long.valueOf((v7_0 * 1000));
                }
            } else {
                v0_9 = Long.valueOf(-1);
            }
        }
        this.m("onDestroy");
        this.z = -1;
        if (com.yunke.lib_call.activity.IdleActivity.E == this) {
            com.yunke.lib_call.activity.IdleActivity.E = 0;
            com.yunke.lib_call.activity.IdleActivity.F = -1;
        }
        String v3_7 = this.getTAG();
        v3_7.getClass();
        com.yunke.lib_common.util.LogUtil.w(v3_7, "onDestroy 兜底补提交 putCallRecord（前置链路未走完）");
        com.yunke.lib_call.activity.IdleActivity.v(this, 3);
        String v3_9 = this.x;
        if (v3_9 != null) {
            v2_2 = v3_9.k;
        }
        if (v2_2 == null) {
            v2_2 = "";
        }
        if ((v0_9 == null) || (v2_2.length() <= 0)) {
            int v4_4 = 0;
        } else {
            int v4_2 = this.x;
            if ((v4_2 == 0) || (v4_2.u)) {
            } else {
                v4_4 = 1;
            }
        }
        if (v4_4 == 0) {
            if (v0_9 == null) {
                g2.f0("IdleActivity onDestroy 非接管路径", 0);
            } else {
                if (v0_9.longValue() > 0) {
                    g2.R(v0_9.longValue(), "挂机弹屏 onDestroy");
                }
                com.yunke.lib_common.livedata.KLiveData$StickyLiveData v2_6 = this.getTAG();
                v2_6.getClass();
                String v3_12 = new StringBuilder("挂机弹屏退出 → 通知任务详情页评估 B 倒计时 payloadMillis=");
                v3_12.append(v0_9);
                com.yunke.lib_common.util.LogUtil.w(v2_6, v3_12.toString());
                com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_idle_analyze_incomplete_exit").postLiveData(v0_9);
            }
        } else {
            g2.f0("IdleActivity onDestroy 分析中退出", 0);
            g2.h(v2_2, "分析中退出挂机弹屏", 1);
        }
        if (v4_4 == 0) {
            af2.f0("IdleActivity onDestroy 兜底", 0);
        }
        super.onDestroy();
        return;
    }

    public final void onResume()
    {
        super.onResume();
        com.yunke.lib_call.activity.IdleActivity.E = this;
        long v0_0 = this.z;
        if (v0_0 > 0) {
            this.z = -1;
            if ((!this.k) && (!this.v)) {
                if (!g2.o) {
                    android.widget.TextView v2_4 = ((android.os.SystemClock.elapsedRealtime() - this.A) / 1000);
                    if (v2_4 < v0_0) {
                        long v0_1 = (v0_0 - v2_4);
                        String v4_3 = this.getTAG();
                        v4_3.getClass();
                        StringBuilder v5_1 = new StringBuilder("onResume 恢复倒计时 remainSec=");
                        v5_1.append(v0_1);
                        v5_1.append("（后台经过 ");
                        v5_1.append(v2_4);
                        v5_1.append("s）");
                        com.yunke.lib_common.util.LogUtil.w(v4_3, v5_1.toString());
                        android.widget.TextView v2_10 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
                        if (v2_10 != null) {
                            android.widget.TextView v2_11 = v2_10.tvNext;
                            if (v2_11 != null) {
                                v2_11.setVisibility(0);
                            }
                        }
                        this.x(v0_1);
                    } else {
                        String v4_4 = this.getTAG();
                        v4_4.getClass();
                        StringBuilder v5_3 = new StringBuilder("onResume 倒计时在后台已归零（elapsed=");
                        v5_3.append(v2_4);
                        v5_3.append("s >= saved=");
                        v5_3.append(v0_0);
                        v5_3.append("s），直接触发 onCountDownFinished");
                        com.yunke.lib_common.util.LogUtil.w(v4_4, v5_3.toString());
                        this.t();
                        return;
                    }
                } else {
                    android.widget.TextView v2_14 = this.getTAG();
                    v2_14.getClass();
                    int v3_2 = new StringBuilder("onResume 倒计时暂存存在但任务已手动暂停，按手动暂停路径提交 savedSec=");
                    v3_2.append(v0_0);
                    com.yunke.lib_common.util.LogUtil.w(v2_14, v3_2.toString());
                    this.s("MANUAL_PAUSED_RESUME_SUBMIT");
                    com.yunke.lib_call.activity.IdleActivity.v(this, 3);
                    return;
                }
            }
        }
        return;
    }

    public final void onStop()
    {
        super.onStop();
        String v0_0 = this.getTAG();
        v0_0.getClass();
        ec4.p("页面 onStop()  isStopNext=", v0_0, this.k);
        String v0_4 = this.t;
        if ((v0_4 > 0) && ((!this.k) && ((!this.v) && (this.z <= 0)))) {
            this.z = v0_4;
            this.A = android.os.SystemClock.elapsedRealtime();
            this.l();
            String v0_2 = this.getTAG();
            v0_2.getClass();
            ec4.l(this.z, "onStop 暂存倒计时 remainSec=", "（CountDownTimer 后台不可靠，改由 onResume 接管）", v0_2);
        }
        com.yunke.lib_call.activity.IdleActivity.v(this, 2);
        return;
    }

    public final com.yunke.module_api.bean.CustomerGroupBean p()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v5_4 = this.c;
        int v1 = v5_4.size();
        int v2 = 0;
        while (v2 < v1) {
            Object v3 = v5_4.get(v2);
            v2++;
            if (((com.yunke.module_api.bean.CustomerGroupBean) v3).isSelected()) {
                v0_1.add(v3);
            }
        }
        if (v0_1.isEmpty()) {
            return 0;
        } else {
            return ((com.yunke.module_api.bean.CustomerGroupBean) kotlin.collections.CollectionsKt.first(v0_1));
        }
    }

    public final com.yunke.module_api.bean.SystemTagBean q()
    {
        java.util.ArrayList v1_3;
        java.util.ArrayList v0_0 = this.getTAG();
        v0_0.getClass();
        java.util.ArrayList v1_2 = this.C;
        if (v1_2 == null) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.getTipSuperNameOne();
        }
        int v3_0 = new StringBuilder("获取选择标签 AI分析意向=");
        v3_0.append(v1_3);
        com.yunke.lib_common.util.LogUtil.w(v0_0, v3_0.toString());
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = this.b;
        int v3_1 = v1_1.size();
        int v4_1 = 0;
        Object v5_0 = 0;
        while (v5_0 < v3_1) {
            boolean v6_4 = v1_1.get(v5_0);
            v5_0++;
            if (((com.yunke.module_api.bean.SystemTagBean) v6_4).isSelected()) {
                v0_2.add(v6_4);
            }
        }
        if (v0_2.isEmpty()) {
            java.util.ArrayList v0_4;
            java.util.ArrayList v0_3 = this.C;
            if (v0_3 == null) {
                v0_4 = 0;
            } else {
                v0_4 = v0_3.getTipSuperNameOne();
            }
            if (v0_4 != null) {
                java.util.ArrayList v0_6 = new java.util.ArrayList();
                int v3_3 = v1_1.size();
                while (v4_1 < v3_3) {
                    int v7_1;
                    Object v5_1 = v1_1.get(v4_1);
                    v4_1++;
                    boolean v6_2 = ((com.yunke.module_api.bean.SystemTagBean) v5_1).getTagName();
                    int v7_0 = this.C;
                    if (v7_0 == 0) {
                        v7_1 = 0;
                    } else {
                        v7_1 = v7_0.getTipSuperNameOne();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v6_2, v7_1)) {
                        v0_6.add(v5_1);
                    }
                }
                if (!v0_6.isEmpty()) {
                    return ((com.yunke.module_api.bean.SystemTagBean) kotlin.collections.CollectionsKt.first(v0_6));
                }
            }
            return 0;
        } else {
            return ((com.yunke.module_api.bean.SystemTagBean) kotlin.collections.CollectionsKt.first(v0_2));
        }
    }

    public final void s(String p4)
    {
        com.yunke.lib_call.window.idle.IdleViewModel v3_2 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v3_2 != null) {
            com.yunke.lib_call.window.idle.IdleViewModel.markCancelSource$default(v3_2, p4, 0, 2, 0);
        }
        return;
    }

    public final void setListener()
    {
        com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout v0_2 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v0_2 != null) {
            com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout v0_3 = v0_2.dateLayout;
            if (v0_3 != null) {
                com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout v0_4 = v0_3.wheelView;
                if (v0_4 != null) {
                    v0_4.setOnDatimeSelectedListener(new de(this, 9));
                }
            }
        }
        int v2_16;
        com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        int v2_10 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        android.widget.ImageView v3 = 0;
        if (v2_10 == 0) {
            v2_16 = 0;
        } else {
            v2_16 = v2_10.ibBack;
        }
        int v2_19;
        v0_1.setOnTouchListener(v2_16, new es1(this, 6));
        int v2_18 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v2_18 == 0) {
            v2_19 = 0;
        } else {
            v2_19 = v2_18.tvNext;
        }
        int v2_22;
        v0_1.setOnTouchListener(v2_19, new es1(this, 7));
        int v2_21 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v2_21 == 0) {
            v2_22 = 0;
        } else {
            v2_22 = v2_21.tvInterference;
        }
        int v2_25;
        v0_1.setOnTouchListener(v2_22, new es1(this, 8));
        int v2_24 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v2_24 == 0) {
            v2_25 = 0;
        } else {
            v2_25 = v2_24.tvSubmit;
        }
        es1 v1_31;
        v0_1.setOnTouchListener(v2_25, new es1(this, 9));
        es1 v1_30 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_30 == null) {
            v1_31 = 0;
        } else {
            v1_31 = v1_30.btSave;
        }
        es1 v1_35;
        v0_1.setOnTouchListener(v1_31, new es1(this, 10));
        es1 v1_33 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_33 == null) {
            v1_35 = 0;
        } else {
            es1 v1_34 = v1_33.groupLayout;
            if (v1_34 == null) {
            } else {
                v1_35 = v1_34.tvCancel;
            }
        }
        es1 v1_39;
        v0_1.setOnTouchListener(v1_35, new es1(this, 11));
        es1 v1_37 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_37 == null) {
            v1_39 = 0;
        } else {
            es1 v1_38 = v1_37.groupLayout;
            if (v1_38 == null) {
            } else {
                v1_39 = v1_38.tvConfirm;
            }
        }
        es1 v1_43;
        v0_1.setOnTouchListener(v1_39, new es1(this, 12));
        es1 v1_41 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_41 == null) {
            v1_43 = 0;
        } else {
            es1 v1_42 = v1_41.groupLayout;
            if (v1_42 == null) {
            } else {
                v1_43 = v1_42.rootView;
            }
        }
        es1 v1_3;
        v0_1.setOnClickListener(v1_43, new es1(this, 13));
        es1 v1_1 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_3 = 0;
        } else {
            es1 v1_2 = v1_1.progressLayout;
            if (v1_2 == null) {
            } else {
                v1_3 = v1_2.tvCancel;
            }
        }
        es1 v1_7;
        v0_1.setOnTouchListener(v1_3, new es1(this, 14));
        es1 v1_5 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_7 = 0;
        } else {
            es1 v1_6 = v1_5.progressLayout;
            if (v1_6 == null) {
            } else {
                v1_7 = v1_6.tvConfirm;
            }
        }
        es1 v1_11;
        v0_1.setOnTouchListener(v1_7, new es1(this, 0));
        es1 v1_9 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_9 == null) {
            v1_11 = 0;
        } else {
            es1 v1_10 = v1_9.progressLayout;
            if (v1_10 == null) {
            } else {
                v1_11 = v1_10.rootView;
            }
        }
        es1 v1_15;
        v0_1.setOnClickListener(v1_11, new es1(this, 1));
        es1 v1_13 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_13 == null) {
            v1_15 = 0;
        } else {
            es1 v1_14 = v1_13.dateLayout;
            if (v1_14 == null) {
            } else {
                v1_15 = v1_14.tvCancel;
            }
        }
        es1 v1_19;
        v0_1.setOnTouchListener(v1_15, new es1(this, 2));
        es1 v1_17 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_17 == null) {
            v1_19 = 0;
        } else {
            es1 v1_18 = v1_17.dateLayout;
            if (v1_18 == null) {
            } else {
                v1_19 = v1_18.tvConfirm;
            }
        }
        es1 v1_23;
        v0_1.setOnTouchListener(v1_19, new es1(this, 3));
        es1 v1_21 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_21 == null) {
            v1_23 = 0;
        } else {
            es1 v1_22 = v1_21.dateLayout;
            if (v1_22 == null) {
            } else {
                v1_23 = v1_22.rootView;
            }
        }
        v0_1.setOnClickListener(v1_23, new es1(this, 4));
        es1 v1_25 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_25 != null) {
            v3 = v1_25.ivWeixin;
        }
        v0_1.setOnClickListener(v3, new es1(this, 5));
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_19 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_19 != null) {
            androidx.lifecycle.MutableLiveData v0_29 = v0_19.getTypeListLd();
            if (v0_29 != null) {
                v0_29.observe(this, new z(27, new ds1(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_15 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_15 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_15.getGroupListLd();
            if (v0_17 != null) {
                v0_17.observe(this, new z(27, new ds1(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_20 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_20 != null) {
            androidx.lifecycle.MutableLiveData v0_21 = v0_20.getProgressLd();
            if (v0_21 != null) {
                v0_21.observe(this, new z(27, new ds1(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_23 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_23 != null) {
            androidx.lifecycle.MutableLiveData v0_24 = v0_23.getAnalyzeLd();
            if (v0_24 != null) {
                v0_24.observe(this, new z(27, new ds1(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_25 = this.x;
        if (v0_25 != null) {
            androidx.lifecycle.MutableLiveData v0_26 = v0_25.q;
            if (v0_26 != null) {
                v0_26.observe(this, new z(27, new ds1(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_27 = this.x;
        if (v0_27 != null) {
            androidx.lifecycle.MutableLiveData v0_28 = v0_27.r;
            if (v0_28 != null) {
                v0_28.observe(this, new z(27, new ds1(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_30 = this.x;
        if ((v0_30 != null) && (v0_30.u == 1)) {
            androidx.lifecycle.MutableLiveData v0_33 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
            if (v0_33 != null) {
                androidx.lifecycle.MutableLiveData v0_34 = v0_33.getDismissLoading();
                if (v0_34 != null) {
                    v0_34.postValue(0);
                }
            }
            androidx.lifecycle.MutableLiveData v0_35 = this.x;
            if (v0_35 != null) {
                androidx.lifecycle.MutableLiveData v0_36 = v0_35.q;
                if (v0_36 != null) {
                    androidx.lifecycle.MutableLiveData v0_38 = ((com.yunke.module_api.bean.AnalyzeBean) v0_36.getValue());
                    if (v0_38 != null) {
                        this.w(v0_38);
                    }
                }
            }
            this.startCountDown();
        }
        androidx.lifecycle.MutableLiveData v0_0 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = v0_0.getAnalyzeErrorLd();
            if (v0_1 != null) {
                v0_1.observe(this, new z(27, new ds1(this, 8)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_3 != null) {
            androidx.lifecycle.MutableLiveData v0_4 = v0_3.getBackLd();
            if (v0_4 != null) {
                v0_4.observe(this, new z(27, new ds1(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_6.getSaveLd();
            if (v0_7 != null) {
                v0_7.observe(this, new z(27, new ds1(this, 10)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.getCallRecordLd();
            if (v0_10 != null) {
                v0_10.observe(this, new z(27, new ds1(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.getCustomerLd();
            if (v0_13 != null) {
                v0_13.observe(this, new z(27, new ds1(this, 2)));
            }
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.Dispatchers.getMain(), 0, new js1(this, 0), 2, 0);
        return;
    }

    public final void startCountDown()
    {
        String v0_24 = tm2.m(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType());
        android.widget.TextView v2_7 = this.getTAG();
        v2_7.getClass();
        int v4_1 = g2.b.size();
        long v5_3 = new StringBuilder("获取到分析结果，开始倒数计时 dialTime=");
        v5_3.append(v0_24);
        v5_3.append(" sessionCallType=");
        v5_3.append(p70.j);
        v5_3.append(" taskSize=");
        v5_3.append(v4_1);
        com.yunke.lib_common.util.LogUtil.w(v2_7, v5_3.toString());
        if (!g2.o) {
            android.widget.TextView v2_4;
            int v3_2 = this.q;
            com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
            android.widget.TextView v2_3 = com.yunke.lib_call.postcall.DefaultDataReportService.m(v3_2);
            int v3_3 = 0;
            if (v2_3 == null) {
                v2_4 = 0;
            } else {
                v2_4 = v2_3.a;
            }
            long v5_4;
            int v4_2 = "";
            if (v2_4 == null) {
                long v5_5 = this.x;
                if (v5_5 == 0) {
                    v5_4 = 0;
                } else {
                    v5_4 = v5_5.d;
                    if ((v5_4 == 0) || (kotlin.text.StringsKt.isBlank(v5_4))) {
                    }
                }
                if (v5_4 == 0) {
                    v5_4 = "";
                }
            } else {
                v5_4 = v2_4.getTaskId();
                if (v5_4 == 0) {
                } else {
                    if (kotlin.text.StringsKt.isBlank(v5_4)) {
                        v5_4 = 0;
                    }
                    if (v5_4 == 0) {
                    }
                }
            }
            android.widget.TextView v2_5;
            if (v2_4 == null) {
                android.widget.TextView v2_6 = this.x;
                if (v2_6 == null) {
                    v2_5 = 0;
                } else {
                    v2_5 = v2_6.e;
                    if ((v2_5 == null) || (kotlin.text.StringsKt.isBlank(v2_5))) {
                    }
                }
                if (v2_5 != null) {
                    v4_2 = v2_5;
                } else {
                    android.widget.TextView v2_8 = this.p;
                    if (!kotlin.text.StringsKt.isBlank(v2_8)) {
                        v3_3 = v2_8;
                    }
                    if (v3_3 != 0) {
                        v4_2 = v3_3;
                    }
                }
            } else {
                v2_5 = v2_4.getTaskSubId();
                if (v2_5 == null) {
                } else {
                    if (kotlin.text.StringsKt.isBlank(v2_5)) {
                        v2_5 = 0;
                    }
                    if (v2_5 == null) {
                    }
                }
            }
            long v5_0 = 0;
            if ((v5_4.length() != 0) || (v4_2.length() != 0)) {
                android.widget.TextView v2_12 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
                if (v2_12 != null) {
                    android.widget.TextView v2_13 = v2_12.tvNext;
                    if (v2_13 != null) {
                        v2_13.setVisibility(0);
                    }
                }
                String v0_2 = kotlin.text.StringsKt.toLongOrNull(String.valueOf(v0_24));
                if (v0_2 != null) {
                    v5_0 = v0_2.longValue();
                }
                long v5_1 = (v5_0 / 1000);
                if (!this.w) {
                    this.k = 0;
                    this.x(v5_1);
                    return;
                } else {
                    this.v = 1;
                    this.u = v5_1;
                    this.k = 1;
                    String v0_4 = this.o(v5_1);
                    String v1_0 = this.B;
                    if (v1_0 != null) {
                        v1_0.setConfirm(v0_4);
                    }
                    String v1_2 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
                    if (v1_2 != null) {
                        String v1_3 = v1_2.tvNext;
                        if (v1_3 != null) {
                            v1_3.setText(v0_4);
                        }
                    }
                    String v10_1 = this.getTAG();
                    v10_1.getClass();
                    String v0_6 = new StringBuilder("间隙来电占住，暂不启动挂机弹屏倒计时 remainSec=");
                    v0_6.append(v5_1);
                    com.yunke.lib_common.util.LogUtil.w(v10_1, v0_6.toString());
                    return;
                }
            } else {
                this.m("non_task_keep_open");
                this.l();
                this.k = 1;
                this.t = 0;
                String v0_10 = this.getContext().getString(com.yunke.lib_common.R$string.close);
                v0_10.getClass();
                String v1_7 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
                if (v1_7 != null) {
                    String v1_8 = v1_7.tvNext;
                    if (v1_8 != null) {
                        v1_8.setVisibility(0);
                    }
                }
                String v1_10 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
                if (v1_10 != null) {
                    String v1_11 = v1_10.tvNext;
                    if (v1_11 != null) {
                        v1_11.setText(v0_10);
                    }
                }
                String v1_12 = this.B;
                if (v1_12 != null) {
                    v1_12.setConfirm(v0_10);
                }
                if (!this.n) {
                    this.n = 1;
                    String v0_12 = this.getTAG();
                    v0_12.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v0_12, "非任务挂机弹屏：跳过倒计时自动关页，后台提交 dismissUi=false");
                    this.s("NON_TASK_BG_SUBMIT");
                    this.u(1, 0);
                    return;
                } else {
                    String v10_2 = this.getTAG();
                    v10_2.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v10_2, "非任务挂机弹屏：后台提交已执行过，跳过重复 putCallRecord");
                    return;
                }
            }
        } else {
            String v0_15 = this.getTAG();
            v0_15.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_15, "手动暂停状态，挂机弹屏不继续倒计时，但仍提交数据触发加微链路");
            this.m("manual_paused_setCountDown");
            String v0_18 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v0_18 != null) {
                String v0_19 = v0_18.tvNext;
                if (v0_19 != null) {
                    v0_19.setVisibility(8);
                }
            }
            String v0_20 = this.B;
            if (v0_20 != null) {
                v0_20.setConfirm(this.getContext().getString(com.yunke.lib_common.R$string.cancel));
            }
            this.s("MANUAL_PAUSED_SUBMIT");
            com.yunke.lib_call.activity.IdleActivity.v(this, 3);
            return;
        }
    }

    public final void t()
    {
        this.l();
        this.t = 0;
        this.v = 0;
        this.u = 0;
        String v0_6 = this.o(0);
        String v1_15 = this.B;
        if (v1_15 != null) {
            v1_15.dismiss();
        }
        String v1_1 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v1_1 != null) {
            String v1_2 = v1_1.tvNext;
            if (v1_2 != null) {
                v1_2.setText(v0_6);
            }
        }
        this.s("AUTO_COUNTDOWN_NEXT");
        String v0_2 = g2.I();
        if (!g2.p) {
            if (!af2.R()) {
                if (v0_2 == null) {
                    g2.l("挂机弹屏倒计时归零，独占下一通控制权");
                } else {
                    String v1_6 = this.getTAG();
                    v1_6.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v1_6, "[挂机弹屏] 倒计时归零：检测到在飞续拨(delayJob active)，保留它作续拨兜底，不 cancelDelayJob / armImmediateNextDial");
                }
            } else {
                String v1_7 = this.getTAG();
                v1_7.getClass();
                com.yunke.lib_common.util.LogUtil.w(v1_7, "[挂机弹屏] 倒计时归零：加微/企微进行中(CallingService.mCallJob active)，保留加微链路独占，不抢权");
            }
        } else {
            String v1_8 = this.getTAG();
            v1_8.getClass();
            com.yunke.lib_common.util.LogUtil.w(v1_8, "[挂机弹屏] 倒计时归零：百融入会中，跳过 cancelDelayJob / armImmediateNextDial，让出入会链路独占");
        }
        if ((g2.p) || ((af2.R()) || ((g2.K()) || (v0_2 != null)))) {
            if (v0_2 == null) {
                if (g2.K()) {
                    String v0_4 = this.getTAG();
                    v0_4.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v0_4, "[挂机弹屏] 倒计时归零：已在拨号/通话中，跳过 armImmediateNextDial，避免 stale 标志污染下一通");
                }
            } else {
                String v0_5 = this.getTAG();
                v0_5.getClass();
                com.yunke.lib_common.util.LogUtil.w(v0_5, "[挂机弹屏] 倒计时归零：在飞续拨已按 dialTime 计时，跳过 armImmediateNextDial，避免把客户间隔压成硬底");
            }
        } else {
            g2.s = 1;
            com.yunke.lib_common.util.LogUtil.w("AITaskManage", "[AI队列] armImmediateNextDial 置位「立即拨下一通」 reason=挂机弹屏倒计时归零自动续拨");
        }
        com.yunke.lib_call.activity.IdleActivity.v(this, 3);
        return;
    }

    public final void u(boolean p8, boolean p9)
    {
        try {
            int v0_1 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.viewModel());
        } catch (int v0_3) {
            String v8_2 = v0_3;
            String v7_1 = this.getTAG();
            v7_1.getClass();
            ec4.w("putCallRecord error: ", v8_2.getMessage(), v7_1);
            return;
        }
        if (v0_1 != 0) {
            kotlinx.coroutines.CoroutineScope v1 = androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1);
            if (v1 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(v1, kotlinx.coroutines.Dispatchers.getMain(), 0, new is1(this, p8, p9, 0), 2, 0);
                return;
            }
        }
        return;
    }

    public final void w(com.yunke.module_api.bean.AnalyzeBean p19)
    {
        String v3_1;
        StringBuilder v2_3 = this.getTAG();
        v2_3.getClass();
        String v3_9 = new StringBuilder("设置AI分析结果数据 bean=");
        v3_9.append(p19);
        com.yunke.lib_common.util.LogUtil.w(v2_3, v3_9.toString());
        this.C = p19;
        if (p19 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p19.getTipSuperNameOne();
        }
        android.widget.LinearLayout v5_5 = this.b;
        java.util.Iterator v4_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v5_5));
        String v6_10 = v5_5.size();
        android.view.View v8_8 = 0;
        android.widget.TextView v9_4 = 0;
        while (v9_4 < v6_10) {
            android.widget.EditText v10_7 = v5_5.get(v9_4);
            v9_4++;
            int v11_3 = (v8_8 + 1);
            if (v8_8 < null) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            android.widget.EditText v10_8 = ((com.yunke.module_api.bean.SystemTagBean) v10_7);
            v10_8.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v10_8.getTagName(), v3_1));
            v4_5.add(kotlin.Unit.INSTANCE);
            v8_8 = v11_3;
        }
        String v3_3 = this.f;
        if (v3_3 != null) {
            v3_3.notifyDataSetChanged();
        }
        String v3_5 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
        if (v3_5 != null) {
            String v3_6 = v3_5.etSummary;
            if (v3_6 != null) {
                java.util.Iterator v4_6;
                if (p19 == null) {
                    v4_6 = 0;
                } else {
                    v4_6 = p19.getSummary();
                }
                v3_6.setText(v4_6);
            }
        }
        java.util.Iterator v4_7;
        if (p19 == null) {
            v4_7 = "";
        } else {
            v4_7 = p19.getNextContactTime();
            if (v4_7 == null) {
            }
        }
        java.util.Iterator v4_8;
        this.i = v4_7;
        this.B();
        if (p19 == null) {
            v4_8 = 0;
        } else {
            v4_8 = p19.getWechatNumber();
        }
        if ((v4_8 != null) && (v4_8.length() != 0)) {
            String v6_14 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v6_14 != null) {
                String v6_15 = v6_14.tvWechat;
                if (v6_15 != null) {
                    v6_15.setVisibility(0);
                }
            }
            String v6_17 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v6_17 != null) {
                String v6_18 = v6_17.tvWechat;
                if (v6_18 != null) {
                    v6_18.setText("微信：".concat(v4_8));
                }
            }
        } else {
            java.util.Iterator v4_12 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v4_12 != null) {
                java.util.Iterator v4_13 = v4_12.tvWechat;
                if (v4_13 != null) {
                    v4_13.setVisibility(8);
                }
            }
        }
        if (p19 != null) {
            String v6_19 = p19.getPlanCustomerGroupId();
            if (v6_19 != null) {
                String v6_20 = kotlin.text.StringsKt.toLongOrNull(v6_19);
                if (v6_20 != null) {
                    android.view.View v8_13 = v6_20.longValue();
                    android.widget.EditText v10_9 = this.c;
                    String v6_22 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v10_9));
                    int v11_0 = v10_9.size();
                    int v12_0 = 0;
                    int v13_0 = 0;
                    while (v13_0 < v11_0) {
                        com.yunke.module_api.bean.CustomerGroupBean v14_2 = v10_9.get(v13_0);
                        v13_0++;
                        int v15_1 = (v12_0 + 1);
                        if (v12_0 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        int v12_8;
                        com.yunke.module_api.bean.CustomerGroupBean v14_3 = ((com.yunke.module_api.bean.CustomerGroupBean) v14_2);
                        int v12_6 = v14_3.getId();
                        if ((v12_6 == 0) || (v8_13 != v12_6.longValue())) {
                            v12_8 = 0;
                        } else {
                            v12_8 = 1;
                        }
                        v14_3.setSelected(v12_8);
                        v6_22.add(kotlin.Unit.INSTANCE);
                        v12_0 = v15_1;
                    }
                    this.z();
                }
            }
        }
        if (p19 != null) {
            String v6_0 = p19.getSalesProgressId();
            if (v6_0 != null) {
                String v6_1 = kotlin.text.StringsKt.toLongOrNull(v6_0);
                if (v6_1 != null) {
                    android.view.View v8_0 = v6_1.longValue();
                    android.widget.EditText v10_0 = this.d;
                    String v6_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v10_0));
                    int v11_2 = v10_0.size();
                    int v12_1 = 0;
                    int v13_1 = 0;
                    while (v13_1 < v11_2) {
                        com.yunke.module_api.bean.CustomerGroupBean v14_0 = v10_0.get(v13_1);
                        v13_1++;
                        int v15_0 = (v12_1 + 1);
                        if (v12_1 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        int v12_4;
                        com.yunke.module_api.bean.CustomerGroupBean v14_1 = ((com.yunke.module_api.bean.CustomerGroupBean) v14_0);
                        int v12_2 = v14_1.getId();
                        if ((v12_2 == 0) || (v8_0 != v12_2.longValue())) {
                            v12_4 = 0;
                        } else {
                            v12_4 = 1;
                        }
                        v14_1.setSelected(v12_4);
                        v6_3.add(kotlin.Unit.INSTANCE);
                        v12_1 = v15_0;
                    }
                    this.A();
                }
            }
        }
        java.util.LinkedHashMap v1_1;
        if (p19 == null) {
            v1_1 = 0;
        } else {
            v1_1 = p19.getExtraInfo();
        }
        java.util.Iterator v4_0;
        if (v1_1 == null) {
            v4_0 = 0;
        } else {
            v4_0 = new java.util.LinkedHashMap();
            java.util.LinkedHashMap v1_3 = v1_1.entrySet().iterator();
            while (v1_3.hasNext()) {
                String v6_9 = ((java.util.Map$Entry) v1_3.next());
                if (!kotlin.text.StringsKt.isBlank(((String) v6_9.getKey()))) {
                    v4_0.put(v6_9.getKey(), v6_9.getValue());
                }
            }
        }
        if (v4_0 == null) {
            v4_0 = kotlin.collections.MapsKt.emptyMap();
        }
        if (!v4_0.isEmpty()) {
            java.util.LinkedHashMap v1_6 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v1_6 != null) {
                java.util.LinkedHashMap v1_7 = v1_6.extractInfoLayout;
                if (v1_7 != null) {
                    v1_7.setVisibility(0);
                }
            }
            java.util.LinkedHashMap v1_9 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v1_9 != null) {
                java.util.LinkedHashMap v1_10 = v1_9.extractInfoContainer;
                if (v1_10 != null) {
                    v1_10.removeAllViews();
                }
            }
            java.util.LinkedHashMap v1_11 = this.j;
            v1_11.clear();
            java.util.Iterator v4_3 = v4_0.entrySet().iterator();
            while (v4_3.hasNext()) {
                android.widget.LinearLayout v5_2 = ((java.util.Map$Entry) v4_3.next());
                String v6_6 = ((String) v5_2.getKey());
                android.widget.LinearLayout v5_4 = ((String) v5_2.getValue());
                if (v5_4 == null) {
                    v5_4 = "";
                }
                android.widget.EditText v10_3;
                v1_11.put(v6_6, v5_4);
                android.view.View v8_2 = android.view.LayoutInflater.from(this.getContext());
                android.widget.EditText v10_2 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
                if (v10_2 == null) {
                    v10_3 = 0;
                } else {
                    v10_3 = v10_2.extractInfoContainer;
                }
                android.view.View v8_3 = v8_2.inflate(com.yunke.module_call.R$layout.item_extract_info, v10_3, 0);
                android.widget.EditText v10_6 = ((android.widget.EditText) v8_3.findViewById(com.yunke.module_call.R$id.etValue));
                ((android.widget.TextView) v8_3.findViewById(com.yunke.module_call.R$id.tvLabel)).setText(v6_6);
                v10_6.setText(v5_4);
                v10_6.setOnFocusChangeListener(new fs1(this, v6_6, v10_6));
                android.widget.LinearLayout v5_9 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
                if (v5_9 != null) {
                    android.widget.LinearLayout v5_10 = v5_9.extractInfoContainer;
                    if (v5_10 != null) {
                        v5_10.addView(v8_3);
                    }
                }
            }
        } else {
            java.util.LinkedHashMap v1_13 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v1_13 != null) {
                java.util.LinkedHashMap v1_14 = v1_13.extractInfoLayout;
                if (v1_14 != null) {
                    v1_14.setVisibility(8);
                }
            }
        }
        String v0_1 = this.getTAG();
        v0_1.getClass();
        java.util.LinkedHashMap v1_16 = g2.b.isEmpty();
        StringBuilder v2_2 = new StringBuilder("挂机弹屏，判断是否还有需要执行的任务 isNull=");
        v2_2.append(v1_16);
        v2_2.append(" ");
        com.yunke.lib_common.util.LogUtil.w(v0_1, v2_2.toString());
        return;
    }

    public final void x(long p4)
    {
        this.t = p4;
        r80 v0_2 = this.o(p4);
        if (p4 != 0) {
            android.widget.TextView v1_5 = this.B;
            if (v1_5 != null) {
                v1_5.setConfirm(v0_2);
            }
            android.widget.TextView v1_1 = ((com.yunke.module_call.databinding.ActivityIdleBinding) this.viewBinding());
            if (v1_1 != null) {
                android.widget.TextView v1_2 = v1_1.tvNext;
                if (v1_2 != null) {
                    v1_2.setText(v0_2);
                }
            }
            this.l();
            this.y = new r80(this, (p4 * 1000)).start();
            return;
        } else {
            this.t();
            return;
        }
    }

    public final void y(String p2)
    {
        this.B = new com.yunke.module_base.view.dialog.MessageDialog(this).onShow().setContent(p2).setCancel(this.getString(com.yunke.lib_common.R$string.manual_submit)).setOnClickListener(new ks1(this));
        this.startCountDown();
        return;
    }

    public final void z()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_2 = this.c;
        java.util.ArrayList v2_1 = v1_2.size();
        int v3 = 0;
        int v4_2 = 0;
        while (v4_2 < v2_1) {
            kotlin.Unit v5_4 = v1_2.get(v4_2);
            v4_2++;
            if (((com.yunke.module_api.bean.CustomerGroupBean) v5_4).isSelected()) {
                v0_1.add(v5_4);
            }
        }
        if (!v0_1.isEmpty()) {
            java.util.ArrayList v2_0 = this.a;
            java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_0));
            int v4_1 = v2_0.size();
            while (v3 < v4_1) {
                kotlin.Unit v5_0 = v2_0.get(v3);
                v3++;
                kotlin.Unit v5_1 = ((com.yunke.lib_call.window.idle.IdleDataBean) v5_0);
                if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getTitle(), this.getContext().getString(com.yunke.lib_common.R$string.customer_minutes))) {
                    v5_1.setContent(((com.yunke.module_api.bean.CustomerGroupBean) kotlin.collections.CollectionsKt.first(v0_1)).getName());
                    kotlin.Unit v5_2 = this.e;
                    if (v5_2 != null) {
                        v5_2.notifyDataSetChanged();
                    }
                }
                v1_1.add(kotlin.Unit.INSTANCE);
            }
        }
        return;
    }
}

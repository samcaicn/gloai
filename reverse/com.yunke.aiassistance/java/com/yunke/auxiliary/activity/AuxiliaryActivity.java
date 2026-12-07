package com.yunke.auxiliary.activity;
public final class AuxiliaryActivity extends androidx.appcompat.app.AppCompatActivity {
    private final String TAG;
    private com.yunke.auxiliary.http.bean.CustomerBean customerBean;
    private boolean isSendEnd;
    private com.yunke.auxiliary.window.AuxiliaryAdapter mAdapter;
    private java.util.ArrayList mList;
    private String phone;
    private com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding viewBinding;

    public static synthetic kotlin.Unit $r8$lambda$MKnhLFiA0n36B9SQiDKF5-2LrJU(com.yunke.auxiliary.activity.AuxiliaryActivity p0)
    {
        return com.yunke.auxiliary.activity.AuxiliaryActivity.setListener$lambda$5(p0);
    }

    public static synthetic kotlin.Unit $r8$lambda$N6rRtgKZODV6GMdkehd0a3sfPO8(com.yunke.auxiliary.activity.AuxiliaryActivity p0)
    {
        return com.yunke.auxiliary.activity.AuxiliaryActivity.setListener$lambda$6(p0);
    }

    public static synthetic kotlin.Unit $r8$lambda$aCIKQmryTC7rnk9X0cuMLoRwyC4(com.yunke.auxiliary.activity.AuxiliaryActivity p0, com.yunke.auxiliary.bean.ChatBean p1)
    {
        return com.yunke.auxiliary.activity.AuxiliaryActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit $r8$lambda$naSf9x0ZLprWrFALmHmpukCdwb4()
    {
        return com.yunke.auxiliary.activity.AuxiliaryActivity.setListener$lambda$8();
    }

    public static synthetic kotlin.Unit $r8$lambda$x44twh8lNFhhlyUNJ0nY2guYHMU(com.yunke.auxiliary.activity.AuxiliaryActivity p0, com.yunke.auxiliary.http.bean.CustomerBean p1)
    {
        return com.yunke.auxiliary.activity.AuxiliaryActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public AuxiliaryActivity()
    {
        this.TAG = "AuxiliaryActivity";
        this.phone = "";
        this.isSendEnd = 1;
        return;
    }

    private final void initData()
    {
        this.mList = new java.util.ArrayList();
        androidx.recyclerview.widget.RecyclerView$Adapter v1_4 = this.mList;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
        this.mAdapter = new com.yunke.auxiliary.window.AuxiliaryAdapter(((java.util.List) v1_4));
        androidx.recyclerview.widget.RecyclerView$Adapter v1_1 = com.yunke.auxiliary.util.DisplayUtil.dip2px(((android.content.Context) this), 1090519040);
        int v2_1 = com.yunke.auxiliary.util.DisplayUtil.dip2px(((android.content.Context) this), 1084227584);
        androidx.recyclerview.widget.RecyclerView v0_3 = com.yunke.auxiliary.util.DisplayUtil.dip2px(((android.content.Context) this), 1093664768);
        androidx.recyclerview.widget.RecyclerView v3_1 = this.viewBinding;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v3_1 = 0;
        }
        v3_1.recyclerView.addItemDecoration(((androidx.recyclerview.widget.RecyclerView$ItemDecoration) new com.yunke.auxiliary.util.SpaceItemDecoration(v2_1, v1_1, v0_3, v1_1)));
        androidx.recyclerview.widget.RecyclerView v0_5 = this.viewBinding;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v0_5 = 0;
        }
        v0_5.recyclerView.setAdapter(((androidx.recyclerview.widget.RecyclerView$Adapter) this.mAdapter));
        androidx.recyclerview.widget.RecyclerView v0_7 = this.viewBinding;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v0_7 = 0;
        }
        v0_7.recyclerView.setItemAnimator(0);
        return;
    }

    private final void setListener()
    {
        android.view.View v0_0 = this.viewBinding;
        com.yunke.auxiliary.activity.AuxiliaryActivity$$ExternalSyntheticLambda4 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v0_0 = 0;
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v0_0.tvTitle), new com.yunke.auxiliary.activity.AuxiliaryActivity$$ExternalSyntheticLambda2(this));
        android.view.View v0_1 = this.viewBinding;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v0_1 = 0;
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v0_1.ibEdit), new com.yunke.auxiliary.activity.AuxiliaryActivity$$ExternalSyntheticLambda3(this));
        android.view.View v0_4 = this.viewBinding;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v1_0.ibHandUp), new com.yunke.auxiliary.activity.AuxiliaryActivity$$ExternalSyntheticLambda4());
        return;
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.auxiliary.activity.AuxiliaryActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.auxiliary.util.WindowManage.showFloat(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        p1.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$6(com.yunke.auxiliary.activity.AuxiliaryActivity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        if (p7.customerBean == null) {
            android.content.Context v2 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "getContext(...)");
            com.yunke.auxiliary.util.YunkeUtil.startLanTu$default(com.yunke.auxiliary.util.YunkeUtil.INSTANCE, v2, p7.phone, 0, 4, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$8()
    {
        kotlin.Unit v0_0 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.setAction("action_call_end");
        v1_1.setClass(com.yunke.auxiliary.AuxiliaryUtil.getContext(), com.yunke.auxiliary.service.CallingService);
        v0_0.startForegroundService(v1_1);
        return kotlin.Unit.INSTANCE;
    }

    private final void setLiveDataListener()
    {
        com.yunke.auxiliary.livedata.KLiveData.INSTANCE.with("event_customer_info").observe(((androidx.lifecycle.LifecycleOwner) this), ((androidx.lifecycle.Observer) new com.yunke.auxiliary.activity.AuxiliaryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.auxiliary.activity.AuxiliaryActivity$$ExternalSyntheticLambda0(this))));
        com.yunke.auxiliary.livedata.KLiveData.INSTANCE.with("event_chat_data").observe(((androidx.lifecycle.LifecycleOwner) this), ((androidx.lifecycle.Observer) new com.yunke.auxiliary.activity.AuxiliaryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.auxiliary.activity.AuxiliaryActivity$$ExternalSyntheticLambda1(this))));
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.auxiliary.activity.AuxiliaryActivity p2, com.yunke.auxiliary.http.bean.CustomerBean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (((CharSequence) p3.getId()).length() <= 0) {
            com.yunke.auxiliary.activity.AuxiliaryActivity.setNumber$default(p2, p3.getCellPhone(), 0, 2, 0);
        } else {
            p2.setNumber(p3.getCellPhone(), p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.auxiliary.activity.AuxiliaryActivity p1, com.yunke.auxiliary.bean.ChatBean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        p1.addChat(p2);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void setNumber$default(com.yunke.auxiliary.activity.AuxiliaryActivity p0, String p1, com.yunke.auxiliary.http.bean.CustomerBean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.setNumber(p1, p2);
        return;
    }

    public final void addChat(com.yunke.auxiliary.bean.ChatBean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "chatBean");
        com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding v2 = 0;
        int v7_0 = 0;
        if (p11.getType() != com.yunke.auxiliary.bean.ChatEnum.OTHER) {
            int v0_7;
            int v0_3 = this.mList;
            if (v0_3 == 0) {
                v0_7 = 0;
            } else {
                v0_7 = v0_3.size();
            }
            if (!this.isSendEnd) {
                StringBuilder v1_7 = this.mList;
                if (v1_7 != null) {
                    StringBuilder v1_8 = ((Iterable) v1_7);
                    java.util.List v5_5 = ((java.util.Collection) new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_8, 10)));
                    StringBuilder v1_9 = v1_8.iterator();
                    while (v1_9.hasNext()) {
                        kotlin.Unit v4_7 = v1_9.next();
                        int v6_4 = (v7_0 + 1);
                        if (v7_0 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        if (((com.yunke.auxiliary.bean.ChatBean) v4_7).getType() == com.yunke.auxiliary.bean.ChatEnum.ME) {
                            v0_7 = v7_0;
                        }
                        v5_5.add(kotlin.Unit.INSTANCE);
                        v7_0 = v6_4;
                    }
                }
                StringBuilder v1_10 = this.mList;
                if (v1_10 != null) {
                    ((com.yunke.auxiliary.bean.ChatBean) v1_10.get(v0_7)).setContent(new StringBuilder().append(((com.yunke.auxiliary.bean.ChatBean) v1_10.get(v0_7)).getContent()).append(p11.getContent()).toString());
                }
            } else {
                this.isSendEnd = 0;
                StringBuilder v1_16 = this.mList;
                if (v1_16 != null) {
                    v1_16.add(p11);
                }
                StringBuilder v1_17 = this.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_17, "TAG");
                com.yunke.auxiliary.util.LogUtil.w(v1_17, new StringBuilder().append(p11.getType()).append(" : ").append(p11.getContent()).toString());
            }
            if (v0_7 >= 0) {
                androidx.recyclerview.widget.RecyclerView v11_12 = this.mAdapter;
                if (v11_12 != null) {
                    v11_12.notifyItemInserted(v0_7);
                }
                androidx.recyclerview.widget.RecyclerView v11_13 = this.viewBinding;
                if (v11_13 != null) {
                    v2 = v11_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                }
                androidx.recyclerview.widget.RecyclerView v11_14 = v2.recyclerView;
                if (v11_14 != null) {
                    v11_14.scrollToPosition(v0_7);
                }
            }
        } else {
            int v0_1 = this.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v0_1, new StringBuilder().append(p11.getType()).append(" : ").append(p11.getContent()).toString());
            int v0_2 = this.mList;
            StringBuilder v1_5 = -1;
            if (v0_2 != 0) {
                int v0_4 = ((Iterable) v0_2);
                java.util.List v5_2 = ((java.util.Collection) new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_4, 10)));
                int v0_5 = v0_4.iterator();
                kotlin.Unit v4_1 = 0;
                while (v0_5.hasNext()) {
                    int v6_2 = v0_5.next();
                    com.yunke.auxiliary.bean.ChatEnum v8_2 = (v4_1 + 1);
                    if (v4_1 < null) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    int v6_3 = ((com.yunke.auxiliary.bean.ChatBean) v6_2);
                    if (v6_3.isNew()) {
                        v6_3.setNew(0);
                        v1_5 = v4_1;
                    }
                    v5_2.add(kotlin.Unit.INSTANCE);
                    v4_1 = v8_2;
                }
            }
            int v0_6 = this.mList;
            if (v0_6 != 0) {
                v0_6.add(p11);
            }
            androidx.recyclerview.widget.RecyclerView v11_1 = this.mList;
            if (v11_1 != null) {
                v7_0 = v11_1.size();
            }
            int v7_1 = (v7_0 - 1);
            if (v1_5 < null) {
                androidx.recyclerview.widget.RecyclerView v11_2 = this.mAdapter;
                if (v11_2 != null) {
                    v11_2.notifyItemInserted(v7_1);
                }
            } else {
                androidx.recyclerview.widget.RecyclerView v11_3 = this.mAdapter;
                if (v11_3 != null) {
                    v11_3.notifyItemRangeRemoved(v1_5, v7_1);
                }
            }
            androidx.recyclerview.widget.RecyclerView v11_4 = this.viewBinding;
            if (v11_4 != null) {
                v2 = v11_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            }
            androidx.recyclerview.widget.RecyclerView v11_5 = v2.recyclerView;
            if (v11_5 != null) {
                v11_5.scrollToPosition(v7_1);
                return;
            }
        }
        return;
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        android.view.View v1_4 = com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding.inflate(this.getLayoutInflater());
        this.viewBinding = v1_4;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v1_4 = 0;
        }
        this.setContentView(((android.view.View) v1_4.getRoot()));
        this.initData();
        this.setListener();
        this.setLiveDataListener();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public final void sendEnd()
    {
        this.isSendEnd = 1;
        return;
    }

    public final void setNumber(String p6, com.yunke.auxiliary.http.bean.CustomerBean p7)
    {
        this.phone = p6;
        this.customerBean = p7;
        android.widget.TextView v0_0 = this.viewBinding;
        com.yunke.auxiliary.databinding.ActivityAuxiliaryBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v0_0 = 0;
        }
        com.yunke.auxiliary.util.YunkeUtil v3_4;
        android.widget.TextView v0_3 = v0_0.tvName;
        if (p7 == 0) {
            v3_4 = com.yunke.auxiliary.util.YunkeUtil.INSTANCE.hidePhoneNumberSafe(p6);
        } else {
            com.yunke.auxiliary.util.YunkeUtil v3_0 = p7.getCustomerName();
            if ((v3_0 == null) || (((CharSequence) v3_0).length() <= 0)) {
            } else {
                v3_4 = com.yunke.auxiliary.util.YunkeUtil.INSTANCE.hidePhoneNumberSafe(p7.getCustomerName());
            }
        }
        v0_3.setText(((CharSequence) v3_4));
        android.widget.TextView v0_1 = this.viewBinding;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            v0_1 = 0;
        }
        v0_1.tvPhone.setText(((CharSequence) com.yunke.auxiliary.util.YunkeUtil.INSTANCE.hidePhoneNumberSafe(p6)));
        if (p7 != 0) {
            android.widget.ImageButton v6_3 = this.viewBinding;
            if (v6_3 != null) {
                v1 = v6_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            }
            v1.ibEdit.setImageResource(com.yunke.auxiliary.R$mipmap.iv_edit);
            return;
        } else {
            android.widget.ImageButton v6_5 = this.viewBinding;
            if (v6_5 != null) {
                v1 = v6_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            }
            v1.ibEdit.setImageResource(com.yunke.auxiliary.R$mipmap.iv_add);
            return;
        }
    }
}

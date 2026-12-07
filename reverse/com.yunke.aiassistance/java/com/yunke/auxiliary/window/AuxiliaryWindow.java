package com.yunke.auxiliary.window;
public final class AuxiliaryWindow extends com.yunke.auxiliary.window.BaseWindow {
    private boolean isSendEnd;
    private com.yunke.auxiliary.window.AuxiliaryAdapter mAdapter;
    private com.yunke.auxiliary.http.bean.CustomerBean mCurrCustomerBean;
    private java.util.ArrayList mList;
    private Runnable pendingUpdate;
    private String phone;
    private final android.os.Handler updateHandler;

    public static synthetic kotlin.Unit $r8$lambda$9em7i2aCRji-sH5o927SdhxwLmc()
    {
        return com.yunke.auxiliary.window.AuxiliaryWindow.setListener$lambda$8();
    }

    public static synthetic kotlin.Unit $r8$lambda$a5d1nV_Euv-0IyqqBAqBUU7kTeY()
    {
        return com.yunke.auxiliary.window.AuxiliaryWindow.setListener$lambda$12();
    }

    public static synthetic void $r8$lambda$mI1P5glmO5W8XoFiAmtGQwHINbs(androidx.recyclerview.widget.RecyclerView p0, int p1, com.yunke.auxiliary.window.AuxiliaryWindow p2)
    {
        com.yunke.auxiliary.window.AuxiliaryWindow.updateViewHolderDirectly$lambda$5(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit $r8$lambda$ma8myxt7dIqyrUPcCtQah2ecxIY(com.yunke.auxiliary.window.AuxiliaryWindow p0)
    {
        return com.yunke.auxiliary.window.AuxiliaryWindow.setListener$lambda$9(p0);
    }

    public AuxiliaryWindow(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.phone = "";
        super.isSendEnd = 1;
        super.updateHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private static final kotlin.Unit setListener$lambda$12()
    {
        kotlin.Unit v0_0 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.setAction("action_call_end");
        v1_1.setClass(v0_0, com.yunke.auxiliary.service.CallingService);
        v0_0.startForegroundService(v1_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$8()
    {
        com.yunke.auxiliary.util.WindowManage.showFloat(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        android.content.Intent v1_2 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getContext(...)");
        com.yunke.auxiliary.util.YunkeUtil.INSTANCE.setPopWindowShow(v1_2, 1);
        kotlin.Unit v0_1 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.setAction("action_asr_pause");
        v1_1.setClass(v0_1, com.yunke.auxiliary.service.CallingService);
        v0_1.startForegroundService(v1_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$9(com.yunke.auxiliary.window.AuxiliaryWindow p5)
    {
        android.content.Context v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        if (p5.mCurrCustomerBean == null) {
            v0_3 = 1;
        } else {
            v0_3 = 3;
        }
        android.content.Context v3 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "getContext(...)");
        com.yunke.auxiliary.util.YunkeUtil.INSTANCE.jumpToPCreateContactsActivity(v3, p5.phone, v0_3);
        com.yunke.auxiliary.util.WindowManage.showFloat(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        android.content.Context v0_1 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getContext(...)");
        com.yunke.auxiliary.util.YunkeUtil.INSTANCE.setPopWindowShow(v0_1, 1);
        return kotlin.Unit.INSTANCE;
    }

    private final void updateViewHolderDirectly(int p4, String p5)
    {
        long v0_1 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_1 != 0) {
            long v0_3 = v0_1.recyclerView;
            if (v0_3 != 0) {
                android.os.Handler v1_2 = v0_3.findViewHolderForAdapterPosition(p4);
                if ((v1_2 instanceof com.yunke.auxiliary.window.AuxiliaryAdapter$RightViewHolder)) {
                    ((com.yunke.auxiliary.window.AuxiliaryAdapter$RightViewHolder) v1_2).updateContent(p5);
                }
                com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda0 v5_1 = this.pendingUpdate;
                if (v5_1 != null) {
                    this.updateHandler.removeCallbacks(v5_1);
                }
                com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda0 v5_3 = new com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda0(v0_3, p4, this);
                this.pendingUpdate = v5_3;
                android.os.Handler v4_1 = this.updateHandler;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                v4_1.postDelayed(v5_3, 50);
            }
        }
        return;
    }

    private static final void updateViewHolderDirectly$lambda$5(androidx.recyclerview.widget.RecyclerView p3, int p4, com.yunke.auxiliary.window.AuxiliaryWindow p5)
    {
        int v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        androidx.recyclerview.widget.RecyclerView$ViewHolder v0_2 = p3.findViewHolderForAdapterPosition(p4);
        int v1_1 = p3.getLayoutManager();
        if (!(v1_1 instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
            v1_0 = 0;
        } else {
            v1_0 = ((androidx.recyclerview.widget.LinearLayoutManager) v1_1);
        }
        if ((v0_2 == null) || (v1_0 == 0)) {
            p3.scrollToPosition(p4);
            return;
        } else {
            v1_0.scrollToPositionWithOffset(p4, (((p3.getHeight() - com.yunke.auxiliary.util.DisplayUtil.getNavigationBarHeight(p5.getContext())) - p3.getPaddingBottom()) - v0_2.itemView.getHeight()));
            return;
        }
    }

    public final declared_synchronized void addChat(com.yunke.auxiliary.bean.ChatBean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "chatBean");
        int v3_0 = 0;
        if (p9.getType() != com.yunke.auxiliary.bean.ChatEnum.OTHER) {
            int v0_1;
            int v0_7 = this.mList;
            if (v0_7 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = v0_7.size();
            }
            if (!this.isSendEnd) {
                com.yunke.auxiliary.bean.ChatBean v1_2 = this.mList;
                if (v1_2 != null) {
                    com.yunke.auxiliary.bean.ChatBean v1_3 = ((Iterable) v1_2);
                    java.util.List v4_2 = ((java.util.Collection) new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_3, 10)));
                    com.yunke.auxiliary.bean.ChatBean v1_4 = v1_3.iterator();
                    while (v1_4.hasNext()) {
                        kotlin.Unit v2_5 = v1_4.next();
                        int v5_2 = (v3_0 + 1);
                        if (v3_0 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        if (((com.yunke.auxiliary.bean.ChatBean) v2_5).getType() == com.yunke.auxiliary.bean.ChatEnum.ME) {
                            v0_1 = v3_0;
                        }
                        v4_2.add(kotlin.Unit.INSTANCE);
                        v3_0 = v5_2;
                    }
                }
                com.yunke.auxiliary.bean.ChatBean v1_5 = this.mList;
                if (v1_5 != null) {
                    ((com.yunke.auxiliary.bean.ChatBean) v1_5.get(v0_1)).setContent(p9.getContent());
                }
                if (v0_1 >= 0) {
                    String v9_2 = p9.getContent();
                    if (v9_2 == null) {
                        v9_2 = "";
                    }
                    this.updateViewHolderDirectly(v0_1, v9_2);
                }
            } else {
                this.isSendEnd = 0;
                int v0_3 = this.mList;
                if (v0_3 != 0) {
                    v0_3.add(p9);
                }
                String v9_3 = this.mAdapter;
                if (v9_3 != null) {
                    v9_3.notifyDataSetChanged();
                }
            }
        } else {
            int v0_4 = this.mList;
            com.yunke.auxiliary.bean.ChatBean v1_0 = -1;
            if (v0_4 != 0) {
                int v0_5 = ((Iterable) v0_4);
                java.util.List v4_5 = ((java.util.Collection) new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_5, 10)));
                int v0_6 = v0_5.iterator();
                kotlin.Unit v2_1 = 0;
                while (v0_6.hasNext()) {
                    int v5_0 = v0_6.next();
                    com.yunke.auxiliary.bean.ChatEnum v6_0 = (v2_1 + 1);
                    if (v2_1 < null) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    int v5_1 = ((com.yunke.auxiliary.bean.ChatBean) v5_0);
                    if (v5_1.isNew()) {
                        v5_1.setNew(0);
                        v1_0 = v2_1;
                    }
                    v4_5.add(kotlin.Unit.INSTANCE);
                    v2_1 = v6_0;
                }
            }
            int v0_8 = this.mList;
            if (v0_8 != 0) {
                v0_8.add(p9);
            }
            String v9_4 = this.mList;
            if (v9_4 != null) {
                v3_0 = v9_4.size();
            }
            int v3_1 = (v3_0 - 1);
            if (v1_0 < null) {
                String v9_5 = this.mAdapter;
                if (v9_5 != null) {
                    v9_5.notifyItemInserted(v3_1);
                }
            } else {
                String v9_6 = this.mAdapter;
                if (v9_6 != null) {
                    v9_6.notifyItemRangeRemoved(v1_0, v3_1);
                }
            }
            String v9_8 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
            if (v9_8 != null) {
                String v9_9 = v9_8.recyclerView;
                if (v9_9 != null) {
                    v9_9.scrollToPosition(v3_1);
                }
            }
        }
        return;
    }

    public final java.util.List getChatList()
    {
        int v0_0 = this.mAdapter;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getMList();
        }
    }

    public final void hideInsufficientBalanceHint()
    {
        android.widget.LinearLayout v0_1 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.layoutPointsHint;
            if (v0_2 != null) {
                v0_2.setVisibility(8);
            }
        }
        return;
    }

    public void initData()
    {
        this.setWindow(com.yunke.auxiliary.util.WindowManage.fullScreen());
        this.mList = new java.util.ArrayList();
        int v1_6 = this.mList;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
        this.mAdapter = new com.yunke.auxiliary.window.AuxiliaryAdapter(((java.util.List) v1_6));
        androidx.recyclerview.widget.RecyclerView v0_3 = com.yunke.auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
        int v1_2 = com.yunke.auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        int v2_2 = com.yunke.auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1093664768);
        androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v3_2 != null) {
            androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.recyclerView;
            if (v3_3 != null) {
                v3_3.addItemDecoration(((androidx.recyclerview.widget.RecyclerView$ItemDecoration) new com.yunke.auxiliary.util.SpaceItemDecoration(v1_2, v0_3, v2_2, v0_3)));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_6 != null) {
            androidx.recyclerview.widget.RecyclerView v0_8 = v0_6.recyclerView;
            if (v0_8 != null) {
                v0_8.setAdapter(((androidx.recyclerview.widget.RecyclerView$Adapter) this.mAdapter));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_10 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_10 != null) {
            androidx.recyclerview.widget.RecyclerView v0_11 = v0_10.recyclerView;
            if (v0_11 != null) {
                v0_11.setItemAnimator(0);
            }
        }
        return;
    }

    public void onDismiss()
    {
        com.yunke.auxiliary.util.LogUtil.i(this.getTAG(), "onDismiss");
        Runnable v0_1 = this.pendingUpdate;
        if (v0_1 != null) {
            this.updateHandler.removeCallbacks(v0_1);
        }
        return;
    }

    public void onShow()
    {
        com.yunke.auxiliary.util.LogUtil.i(this.getTAG(), "onShow");
        return;
    }

    public final void sendEnd()
    {
        this.isSendEnd = 1;
        return;
    }

    public void setListener()
    {
        com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda3 v0_10;
        com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda3 v0_5 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        android.view.View v1_0 = 0;
        if (v0_5 == null) {
            v0_10 = 0;
        } else {
            v0_10 = v0_5.tvTitle;
        }
        com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda3 v0_3;
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v0_10), new com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda1());
        com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda3 v0_2 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.ibEdit;
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v0_3), new com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda2(this));
        com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda3 v0_7 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_7 != null) {
            v1_0 = v0_7.ibHandUp;
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v1_0), new com.yunke.auxiliary.window.AuxiliaryWindow$$ExternalSyntheticLambda3());
        return;
    }

    public final void setNumber(String p6, com.yunke.auxiliary.http.bean.CustomerBean p7)
    {
        CharSequence v0_3;
        this.phone = p6;
        this.mCurrCustomerBean = p7;
        CharSequence v1_4 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getContext(...)");
        com.yunke.auxiliary.util.PhoneGeoUtil.INSTANCE.ensurePhoneDb(v1_4);
        CharSequence v1_0 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getContext(...)");
        CharSequence v0_1 = com.yunke.auxiliary.util.PhoneGeoUtil.INSTANCE.getGeocodedLocationFor(v1_0, p6);
        android.widget.TextView v6_5 = com.yunke.auxiliary.util.YunkeUtil.INSTANCE.hidePhoneNumberSafe(p6);
        CharSequence v1_3 = ((CharSequence) v0_1);
        if (kotlin.text.StringsKt.isBlank(v1_3)) {
            v0_3 = v6_5;
        } else {
            v0_3 = new StringBuilder().append(v6_5).append("·").append(v0_1).toString();
        }
        int v2_6 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v2_6 != 0) {
            int v2_7 = v2_6.ibEdit;
            if (v2_7 != 0) {
                int v4;
                if (p7 == 0) {
                    v4 = com.yunke.auxiliary.R$mipmap.iv_add;
                } else {
                    v4 = com.yunke.auxiliary.R$mipmap.iv_edit;
                }
                v2_7.setImageResource(v4);
                v2_7.setVisibility(0);
            }
        }
        if ((p7 == 0) || (((CharSequence) p7.getCustomerName()).length() <= 0)) {
            int v7_2 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
            if (v7_2 != 0) {
                int v7_3 = v7_2.tvName;
                if (v7_3 != 0) {
                    v7_3.setText(((CharSequence) v6_5));
                }
            }
            if (kotlin.text.StringsKt.isBlank(v1_3)) {
                android.widget.TextView v6_9 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
                if (v6_9 != null) {
                    android.widget.TextView v6_10 = v6_9.tvPhone;
                    if (v6_10 != null) {
                        v6_10.setVisibility(8);
                    }
                }
            } else {
                android.widget.TextView v6_12 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
                if (v6_12 != null) {
                    android.widget.TextView v6_13 = v6_12.tvPhone;
                    if (v6_13 != null) {
                        v6_13.setText(v1_3);
                    }
                }
                android.widget.TextView v6_15 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
                if (v6_15 != null) {
                    android.widget.TextView v6_16 = v6_15.tvPhone;
                    if (v6_16 != null) {
                        v6_16.setVisibility(0);
                        return;
                    }
                }
            }
        } else {
            android.widget.TextView v6_18 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
            if (v6_18 != null) {
                android.widget.TextView v6_19 = v6_18.tvName;
                if (v6_19 != null) {
                    v6_19.setText(((CharSequence) p7.getCustomerName()));
                }
            }
            android.widget.TextView v6_21 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
            if (v6_21 != null) {
                android.widget.TextView v6_1 = v6_21.tvPhone;
                if (v6_1 != null) {
                    v6_1.setText(((CharSequence) v0_3));
                }
            }
            android.widget.TextView v6_3 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
            if (v6_3 != null) {
                android.widget.TextView v6_4 = v6_3.tvPhone;
                if (v6_4 != null) {
                    v6_4.setVisibility(0);
                    return;
                }
            }
        }
        return;
    }

    public final void setTime(long p3)
    {
        android.widget.TextView v0_1 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvCallingTime;
            if (v0_2 != null) {
                v0_2.setText(((CharSequence) com.yunke.auxiliary.util.DateUtil.INSTANCE.basketballSecondsTimeToString2(p3)));
            }
        }
        return;
    }

    public final void showInsufficientBalanceHint()
    {
        android.widget.LinearLayout v0_1 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.layoutPointsHint;
            if (v0_2 != null) {
                v0_2.setVisibility(0);
            }
        }
        return;
    }

    public final declared_synchronized void updateChatKeywords(String p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "keywords");
        String v0_1 = this.mList;
        if (v0_1 != null) {
            String v1_7;
            if (p7 != null) {
                v1_7 = p7;
            } else {
                v1_7 = "";
            }
            String v2_0 = kotlin.collections.CollectionsKt.getLastIndex(((java.util.List) v0_1));
            while (-1 < v2_0) {
                String v3_1 = v0_1.get(v2_0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "get(...)");
                String v3_2 = ((com.yunke.auxiliary.bean.ChatBean) v3_1);
                if ((v3_2.getType() != com.yunke.auxiliary.bean.ChatEnum.OTHER) || (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getItemId(), v1_7))) {
                    v2_0--;
                } else {
                    v3_2.setKeywords(p8);
                    String v0_4 = this.mAdapter;
                    if (v0_4 != null) {
                        v0_4.notifyItemChanged(v2_0, "keywords");
                    }
                    com.yunke.auxiliary.util.LogUtil.w(this.getTAG(), new StringBuilder().append("updateChatKeywords at position=").append(v2_0).append(" itemId=").append(p7).append(" keywords=").append(p8).toString());
                    return;
                }
            }
            String v7_3 = kotlin.collections.CollectionsKt.getLastIndex(((java.util.List) v0_1));
            while (-1 < v7_3) {
                String v1_0 = v0_1.get(v7_3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "get(...)");
                String v1_1 = ((com.yunke.auxiliary.bean.ChatBean) v1_0);
                if (v1_1.getType() != com.yunke.auxiliary.bean.ChatEnum.OTHER) {
                    v7_3--;
                } else {
                    v1_1.setKeywords(p8);
                    String v0_2 = this.mAdapter;
                    if (v0_2 != null) {
                        v0_2.notifyItemChanged(v7_3, "keywords");
                    }
                    com.yunke.auxiliary.util.LogUtil.w(this.getTAG(), new StringBuilder().append("updateChatKeywords fallback at position=").append(v7_3).append(" keywords=").append(p8).toString());
                    return;
                }
            }
            com.yunke.auxiliary.util.LogUtil.w(this.getTAG(), "updateChatKeywords: no OTHER item found");
            return;
        } else {
            return;
        }
    }
}

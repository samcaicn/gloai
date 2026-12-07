package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookLabelEditAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    public static final com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$Companion h = None;
    public static final int i = 0;
    private static final int j = 0;
    private static final int k = 0;
    private static final int l = 0;
    private static final int m = 0;
    private static final long n = 100;
    private static final long o = 400;
    private static long p;
    private android.content.Context a;
    private androidx.appcompat.app.AppCompatActivity b;
    private java.util.ArrayList c;
    private android.view.LayoutInflater d;
    private androidx.recyclerview.widget.RecyclerView e;
    private Boolean f;
    private java.util.HashMap g;

    static AddressBookLabelEditAdapter()
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.h = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$Companion(0);
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.i = 8;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j = 1;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.k = 2;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.l = 3;
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.m = 4;
        return;
    }

    public AddressBookLabelEditAdapter(androidx.appcompat.app.AppCompatActivity p2, java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.f = Boolean.FALSE;
        if (p3 == null) {
            p3 = new java.util.ArrayList();
        }
        this.c = p3;
        this.b = p2;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p0, com.yunke.repository.db.table.WechatFriendLabelCountModel p1, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder p2, android.view.View p3)
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.o(p0, p1, p2, p3);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p0, com.yunke.repository.db.table.WechatFriendLabelCountModel p1, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder p2, android.view.View p3)
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.m(p0, p1, p2, p3);
        return;
    }

    public static final synthetic int c(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p0, String p1)
    {
        return p0.getColor(p1);
    }

    public static final synthetic androidx.appcompat.app.AppCompatActivity d(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p0)
    {
        return p0.b;
    }

    public static final synthetic Boolean e(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p0)
    {
        return p0.f;
    }

    public static final synthetic int f()
    {
        return com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.k;
    }

    public static final synthetic int g()
    {
        return com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.l;
    }

    private final int getColor(String p2)
    {
        switch (p2.hashCode()) {
            case -734239628:
                if (p2.equals("yellow")) {
                    return 2131233102;
                } else {
                }
            case 112785:
                if (p2.equals("red")) {
                    return 2131233101;
                } else {
                }
            case 3027034:
                if (p2.equals("blue")) {
                    return 2131233099;
                } else {
                }
            case 98619139:
                p2.equals("green");
                break;
            default:
        }
        return 2131233100;
    }

    private final int getSelectedSize()
    {
        int v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        int v0_1 = v0_0.size();
        int v1 = 0;
        int v2 = 0;
        while (v1 < v0_1) {
            int v3_4 = this.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
            int v3_0 = v3_4.get(v1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mData!![i]");
            int v3_2 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v3_0).getItemType();
            if ((v3_2 != 0) && (v3_2.intValue() == com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j)) {
                v2++;
            }
            v1++;
        }
        return v2;
    }

    public static final synthetic int h()
    {
        return com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.m;
    }

    public static final synthetic int i()
    {
        return com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j;
    }

    private final android.widget.ImageView j(android.view.ViewGroup p8, android.view.View p9)
    {
        p9.destroyDrawingCache();
        p9.setDrawingCacheEnabled(1);
        android.widget.ImageView v1_1 = new android.widget.ImageView(p9.getContext());
        int v2_0 = android.graphics.Bitmap.createBitmap(p9.getDrawingCache());
        v1_1.setImageBitmap(v2_0);
        p9.setDrawingCacheEnabled(0);
        int v5_0 = new int[2];
        p9.getLocationOnScreen(v5_0);
        int v9_1 = new int[2];
        android.widget.FrameLayout$LayoutParams v4_1 = this.e;
        if (v4_1 != null) {
            v4_1.getLocationOnScreen(v9_1);
        }
        android.widget.FrameLayout$LayoutParams v4_3 = new android.widget.FrameLayout$LayoutParams(v2_0.getWidth(), v2_0.getHeight());
        v4_3.setMargins(v5_0[0], (v5_0[1] - v9_1[1]), 0, 0);
        p8.addView(v1_1, v4_3);
        return v1_1;
    }

    private final void k(com.yunke.repository.db.table.WechatFriendLabelCountModel p3)
    {
        if (this.g == null) {
            this.g = new java.util.HashMap();
        }
        java.util.HashMap v0_3 = this.g;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        v0_3.put(p3.getLabelName(), p3);
        return;
    }

    private final void l(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder p4, com.yunke.repository.db.table.WechatFriendLabelCountModel p5)
    {
        com.yunke.helper.ui.wxcontacts.adapter.a v1_3;
        p4.c().setText(String.valueOf(p5.getLabelCount()));
        p4.d().setText(p5.getLabelName());
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = p4.b();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, Boolean.FALSE)) {
            v1_3 = 0;
        } else {
            v1_3 = 8;
        }
        v0_1.setVisibility(v1_3);
        p4.a().setBackgroundResource(2131232939);
        p4.a().setOnClickListener(new com.yunke.helper.ui.wxcontacts.adapter.a(this, p5, p4));
        return;
    }

    private static final void m(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p2, com.yunke.repository.db.table.WechatFriendLabelCountModel p3, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$holder");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.f, Boolean.TRUE)) {
            Class v3_1 = p3.getLabelName();
            androidx.appcompat.app.AppCompatActivity v4_1 = p2.b;
            if (v4_1 != null) {
                android.content.Intent v5_2 = new android.content.Intent();
                String v0_0 = p2.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
                v5_2.setClass(v0_0, com.yunke.helper.service.WeChatFriendsSyncService);
                v4_1.startService(v5_2);
            }
            androidx.appcompat.app.AppCompatActivity v4_2 = p2.b;
            if (v4_2 != null) {
                android.content.Intent v5_5 = new android.content.Intent();
                v5_5.putExtra("type", 3);
                v5_5.putExtra("labelName", v3_1);
                androidx.appcompat.app.AppCompatActivity v2_1 = p2.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                v5_5.setClass(v2_1, com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity);
                v4_2.startActivity(v5_5);
            }
            return;
        } else {
            com.yunke.util.LogUtils.a.c("----添加星标");
            p3.setStartLabel(1);
            p2.k(p3).t(p4, p3);
            return;
        }
    }

    private final void n(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder p4, com.yunke.repository.db.table.WechatFriendLabelCountModel p5)
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$bindStarLabelCard$2 v1_3;
        p4.c().setText(String.valueOf(p5.getLabelCount()));
        p4.d().setText(p5.getLabelName());
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = p4.b();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, Boolean.FALSE)) {
            v1_3 = 0;
        } else {
            v1_3 = 8;
        }
        v0_1.setVisibility(v1_3);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, Boolean.TRUE)) {
            p4.a().setBackgroundResource(this.getColor(p5.getBackgroundColor()));
        } else {
            p4.a().setBackgroundResource(2131232942);
        }
        p4.a().setOnClickListener(new com.yunke.helper.ui.wxcontacts.adapter.b(this, p5, p4));
        p4.a().setOnLongClickListener(new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$bindStarLabelCard$2(this, p5, p4));
        return;
    }

    private static final void o(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p2, com.yunke.repository.db.table.WechatFriendLabelCountModel p3, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$holder");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.f, Boolean.TRUE)) {
            Class v3_1 = p3.getLabelName();
            androidx.appcompat.app.AppCompatActivity v4_1 = p2.b;
            if (v4_1 != null) {
                android.content.Intent v5_2 = new android.content.Intent();
                String v0_0 = p2.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
                v5_2.setClass(v0_0, com.yunke.helper.service.WeChatFriendsSyncService);
                v4_1.startService(v5_2);
            }
            androidx.appcompat.app.AppCompatActivity v4_2 = p2.b;
            if (v4_2 != null) {
                android.content.Intent v5_5 = new android.content.Intent();
                v5_5.putExtra("type", 3);
                v5_5.putExtra("labelName", v3_1);
                androidx.appcompat.app.AppCompatActivity v2_1 = p2.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                v5_5.setClass(v2_1, com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity);
                v4_2.startActivity(v5_5);
            }
            return;
        } else {
            com.yunke.util.LogUtils.a.c("----取消星标");
            p3.setStartLabel(0);
            p2.k(p3).w(p4, p3);
            return;
        }
    }

    private final int p()
    {
        int v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        int v0_1 = (v0_0.size() + -1);
        if (v0_1 >= 0) {
            while(true) {
                int v2 = (v0_1 - 1);
                int v3_4 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
                int v3_0 = v3_4.get(v0_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mData!![i]");
                int v3_2 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v3_0).getItemType();
                if ((v3_2 != 0) && (v3_2.intValue() == com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j)) {
                    break;
                }
                if (v2 >= 0) {
                    v0_1 = v2;
                }
            }
            return v0_1;
        }
        return -1;
    }

    private final int q()
    {
        int v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        int v0_1 = v0_0.size();
        int v1 = 0;
        while (v1 < v0_1) {
            int v2_4 = this.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
            int v2_0 = v2_4.get(v1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mData!![i]");
            int v2_2 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v2_0).getItemType();
            if ((v2_2 == 0) || (v2_2.intValue() != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.k)) {
                v1++;
            } else {
                return v1;
            }
        }
        return -1;
    }

    private final void s(int p3, int p4)
    {
        com.yunke.repository.db.table.WechatFriendLabelCountModel v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        com.yunke.repository.db.table.WechatFriendLabelCountModel v0_1 = v0_0.get(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mData!![starPos]");
        com.yunke.repository.db.table.WechatFriendLabelCountModel v0_2 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v0_1);
        java.util.ArrayList v1_2 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v1_2.remove(p3);
        java.util.ArrayList v1_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
        v1_0.add(p4, v0_2);
        this.notifyItemMoved(p3, p4);
        return;
    }

    private final void t(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder p9, com.yunke.repository.db.table.WechatFriendLabelCountModel p10)
    {
        int v1_0;
        int v0_0 = this.p();
        int v9_1 = p9.getAdapterPosition();
        int v1_3 = this.e;
        int v2_0 = 0;
        if (v1_3 == 0) {
            v1_0 = 0;
        } else {
            int v1_5 = v1_3.getLayoutManager();
            if (v1_5 == 0) {
            } else {
                v1_0 = v1_5.findViewByPosition(v0_0);
            }
        }
        android.view.View v3_2;
        android.view.View v3_0 = this.e;
        if (v3_0 == null) {
            v3_2 = 0;
        } else {
            android.view.View v3_1 = v3_0.getLayoutManager();
            if (v3_1 == null) {
            } else {
                v3_2 = v3_1.findViewByPosition(v9_1);
            }
        }
        int v4_1;
        int v4_0 = this.e;
        if (v4_0 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = Integer.valueOf(v4_0.indexOfChild(v1_0));
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
        if ((v4_1.intValue() < 0) || (v0_0 == -1)) {
            p10.setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j));
            if (v0_0 == -1) {
                v0_0 = 0;
            }
            this.s(v9_1, (v0_0 + 1));
            return;
        } else {
            int v4_5;
            int v4_4 = this.e;
            if (v4_4 == 0) {
                v4_5 = 0;
            } else {
                v4_5 = v4_4.getLayoutManager();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int v4_6 = ((androidx.recyclerview.widget.GridLayoutManager) v4_5);
            androidx.recyclerview.widget.RecyclerView$LayoutManager v5_2 = v4_6.getSpanCount();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            int v6_1 = (v1_0.getLeft() + v1_0.getWidth());
            int v1_4 = v1_0.getTop();
            if ((this.getSelectedSize() % v5_2) == 0) {
                androidx.recyclerview.widget.RecyclerView$LayoutManager v5_3 = this.e;
                if (v5_3 != null) {
                    androidx.recyclerview.widget.RecyclerView$LayoutManager v5_4 = v5_3.getLayoutManager();
                    if (v5_4 != null) {
                        v2_0 = v5_4.findViewByPosition((this.p() - (v4_6.getSpanCount() - 1)));
                    }
                }
                if (v2_0 != 0) {
                    v6_1 = v2_0.getLeft();
                    v1_4 = (v2_0.getTop() + v2_0.getHeight());
                }
            }
            p10.setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j));
            this.s(v9_1, (v0_0 + 1));
            if (v3_2 != null) {
                this.v(v3_2, v6_1, v1_4);
            }
            return;
        }
    }

    private final void v(android.view.View p12, int p13, int p14)
    {
        android.view.ViewGroup v0_1;
        android.view.ViewGroup v0_0 = this.e;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getParent();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.view.ViewGroup");
        android.view.ViewGroup v0_2 = ((android.view.ViewGroup) v0_1);
        android.widget.ImageView v1_1 = this.j(v0_2, p12);
        android.view.animation.TranslateAnimation v2_1 = new android.view.animation.TranslateAnimation(1, 0, 0, ((float) (p13 - p12.getLeft())), 1, 0, 0, ((float) (p14 - p12.getTop())));
        v2_1.setDuration(400);
        v2_1.setFillAfter(1);
        p12.setVisibility(4);
        v2_1.setAnimationListener(new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$startAnimation$1(v0_2, v1_1, p12));
        v1_1.startAnimation(v2_1);
        return;
    }

    private final void w(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder p10, com.yunke.repository.db.table.WechatFriendLabelCountModel p11)
    {
        int v1_0;
        int v0_0 = this.q();
        int v10_1 = p10.getAdapterPosition();
        int v1_3 = this.e;
        Integer v2 = 0;
        if (v1_3 == 0) {
            v1_0 = 0;
        } else {
            int v1_5 = v1_3.getLayoutManager();
            if (v1_5 == 0) {
            } else {
                v1_0 = v1_5.findViewByPosition(v0_0);
            }
        }
        android.view.View v3_2;
        android.view.View v3_0 = this.e;
        if (v3_0 == null) {
            v3_2 = 0;
        } else {
            android.view.View v3_1 = v3_0.getLayoutManager();
            if (v3_1 == null) {
            } else {
                v3_2 = v3_1.findViewByPosition(v10_1);
            }
        }
        int v4_1;
        int v4_0 = this.e;
        if (v4_0 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = Integer.valueOf(v4_0.indexOfChild(v1_0));
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
        if ((v4_1.intValue() < 0) || (v0_0 == -1)) {
            p11.setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.k));
            if (v0_0 == -1) {
                int v11_1 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_1);
                v0_0 = v11_1.size();
            }
            this.s(v10_1, (v0_0 - 1));
            return;
        } else {
            int v4_5;
            int v4_4 = this.e;
            if (v4_4 == 0) {
                v4_5 = 0;
            } else {
                v4_5 = v4_4.getLayoutManager();
            }
            int v5_2;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int v4_7 = ((androidx.recyclerview.widget.GridLayoutManager) v4_5).getSpanCount();
            if (v1_0 == 0) {
                v5_2 = 0;
            } else {
                v5_2 = Integer.valueOf(v1_0.getLeft());
            }
            Integer v7_0;
            if (v1_0 == 0) {
                v7_0 = 0;
            } else {
                v7_0 = Integer.valueOf(v1_0.getTop());
            }
            int v8_0 = this.getSelectedSize();
            if ((v7_0 != null) && ((v8_0 % v4_7) == 1)) {
                int v4_8 = v7_0.intValue();
                if (v1_0 != 0) {
                    v2 = Integer.valueOf(v1_0.getHeight());
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
                v7_0 = Integer.valueOf((v4_8 - v2.intValue()));
            }
            p11.setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.k));
            this.s(v10_1, (v0_0 - 1));
            if ((v3_2 != null) && ((v5_2 != 0) && (v7_0 != null))) {
                this.v(v3_2, v5_2.intValue(), v7_0.intValue());
            }
            return;
        }
    }

    public int getItemCount()
    {
        int v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        return v0_0.size();
    }

    public int getItemViewType(int p2)
    {
        java.util.ArrayList v0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
        int v2_4 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v0.get(p2)).getItemType();
        if (v2_4 == 0) {
            return 0;
        } else {
            return v2_4.intValue();
        }
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        String v0_2 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        int v4_5 = v0_2.get(p4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "mData!![position]");
        int v4_6 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v4_5);
        String v0_1 = p3.getItemViewType();
        if (v0_1 != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.l) {
            if (v0_1 != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.m) {
                if (v0_1 != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j) {
                    if (v0_1 == com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.k) {
                        this.l(((com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder) p3), v4_6);
                    }
                    return;
                } else {
                    this.n(((com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder) p3), v4_6);
                    return;
                }
            } else {
                ((com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelTitleViewHolder) p3).b().setText("自选标签");
                ((com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelTitleViewHolder) p3).a().setVisibility(4);
                return;
            }
        } else {
            ((com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelTitleViewHolder) p3).b().setText("我的标签");
            ((com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelTitleViewHolder) p3).a().setVisibility(0);
            return;
        }
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "parent");
        if (this.e == null) {
            this.e = ((androidx.recyclerview.widget.RecyclerView) p5);
        }
        String v0_15 = p5.getContext();
        this.a = v0_15;
        if (this.d == null) {
            this.d = android.view.LayoutInflater.from(v0_15);
        }
        int v6_1;
        if (p6 != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.l) {
            if (p6 != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.m) {
                if (p6 != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.j) {
                    if (p6 != com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.k) {
                        v6_1 = 0;
                    } else {
                        String v0_7 = this.d;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
                        android.view.View v5_1 = v0_7.inflate(2131559512, p5, 0);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mLayoutInflater!!.inflat…abel_card, parent, false)");
                        v6_1 = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder(v5_1);
                    }
                } else {
                    String v0_9 = this.d;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                    android.view.View v5_2 = v0_9.inflate(2131559514, p5, 0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "mLayoutInflater!!.inflat…tar_label, parent, false)");
                    v6_1 = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder(v5_2);
                }
            } else {
                String v0_12 = this.d;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_12);
                android.view.View v5_3 = v0_12.inflate(2131559513, p5, 0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "mLayoutInflater!!.inflat…bel_title, parent, false)");
                v6_1 = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelTitleViewHolder(v5_3);
            }
        } else {
            String v0_14 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_14);
            android.view.View v5_4 = v0_14.inflate(2131559513, p5, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "mLayoutInflater!!.inflat…bel_title, parent, false)");
            v6_1 = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelTitleViewHolder(v5_4);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
        return v6_1;
    }

    public final java.util.HashMap r()
    {
        if (this.g == null) {
            this.g = new java.util.HashMap();
        }
        java.util.HashMap v0_3 = this.g;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        return v0_3;
    }

    public final void u(boolean p1)
    {
        this.f = Boolean.valueOf(p1);
        this.notifyDataSetChanged();
        this.g = new java.util.HashMap();
        return;
    }
}

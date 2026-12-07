package com.yunke.helper.ui.tiktok.adapter;
public final class ChoosePositionLabelAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int $stable = 0;
    public static final com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter$Companion Companion = None;
    public static final int TYPE_MY = 1;
    public static final int TYPE_MY_CHANNEL = 3;
    public static final int TYPE_OTHER = 2;
    public static final int TYPE_OTHER_CHANNEL = 4;
    private final long SPACE_TIME;
    private boolean mIsEdit;
    private com.yunke.helper.ui.materialHome.listener.OnChannelDragListener onChannelDragListener;
    private long startTime;

    static ChoosePositionLabelAdapter()
    {
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter.Companion = new com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter$Companion(0);
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter.$stable = 8;
        return;
    }

    public ChoosePositionLabelAdapter(boolean p3)
    {
        super(0, 1, 0);
        super.mIsEdit = p3;
        super.addItemProvider(new com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyProvider());
        super.addItemProvider(new com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelOtherProvider());
        super.addItemProvider(new com.yunke.helper.ui.tiktok.adapter.MaterialPositionMyChannelProvider());
        super.addItemProvider(new com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelOtherChannelProvider());
        super.SPACE_TIME = 100;
        return;
    }

    public static synthetic boolean a(com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter p0, com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity p1, com.chad.library.adapter.base.viewholder.BaseViewHolder p2, android.view.View p3, android.view.MotionEvent p4)
    {
        return com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter.convert$lambda$0(p0, p1, p2, p3, p4);
    }

    private static final boolean convert$lambda$0(com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter p2, com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity p3, com.chad.library.adapter.base.viewholder.BaseViewHolder p4, android.view.View p5, android.view.MotionEvent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$holder");
        long v5_7 = p6.getAction();
        if (v5_7 == 0) {
            p2.startTime = System.currentTimeMillis();
        } else {
            if (v5_7 != 1) {
                if (v5_7 == 2) {
                    if ((!p2.mIsEdit) || ((System.currentTimeMillis() - p2.startTime) <= p2.SPACE_TIME)) {
                        return 0;
                    } else {
                        int v3_2 = p3.b();
                        if ((v3_2 == 0) || (v3_2.isSort() != 0)) {
                            com.yunke.helper.ui.materialHome.listener.OnChannelDragListener v2_1 = p2.onChannelDragListener;
                            if (v2_1 == null) {
                                return 0;
                            } else {
                                v2_1.d(p4);
                                return 0;
                            }
                        }
                    }
                } else {
                    if (v5_7 != 3) {
                        return 0;
                    }
                }
            }
            p2.startTime = 0;
        }
        return 0;
    }

    public final boolean canMove(int p3)
    {
        int v3_5 = ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) this.getData().get(p3)).b();
        int v0_1 = 0;
        if ((v3_5 != 0) && (v3_5.isSort() == 0)) {
            v0_1 = 1;
        }
        return (v0_1 ^ 1);
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        super.convert(p4, p5);
        androidx.constraintlayout.widget.ConstraintLayout v0_13 = p5.c();
        com.yunke.helper.ui.tiktok.adapter.a v1_0 = 1;
        if (v0_13 == 1) {
            int v5_1;
            if (this.mIsEdit) {
                v5_1 = "长按拖拽";
            } else {
                v5_1 = "";
            }
            int v5_6;
            p4.setText(2131365517, v5_1);
            android.widget.TextView v4_2 = ((android.widget.TextView) p4.getView(2131365296));
            v4_2.setVisibility(8);
            if (!this.mIsEdit) {
                v5_6 = androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100726);
            } else {
                v5_6 = androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100562);
            }
            v4_2.setTextColor(v5_6);
            return;
        } else {
            if (v0_13 == 3) {
                androidx.constraintlayout.widget.ConstraintLayout v0_5 = p5.b();
                if (((v0_5 == null) || (v0_5.isSort() != 0)) && (this.mIsEdit)) {
                    v1_0 = 0;
                }
                p4.setGone(2131363723, v1_0);
                p4.setGone(2131363532, this.mIsEdit);
                ((androidx.constraintlayout.widget.ConstraintLayout) p4.getView(2131363389)).setOnTouchListener(new com.yunke.helper.ui.tiktok.adapter.a(this, p5, p4));
                return;
            } else {
                if (v0_13 == 4) {
                    p4.setGone(2131363422, (this.mIsEdit ^ 1));
                    p4.setGone(2131363669, this.mIsEdit);
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p2));
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p2.get(p3)).c();
    }

    public final void setIsEdit(boolean p1)
    {
        this.mIsEdit = p1;
        this.notifyDataSetChanged();
        return;
    }

    public final void setOnChannelDragListener(com.yunke.helper.ui.materialHome.listener.OnChannelDragListener p1)
    {
        this.onChannelDragListener = p1;
        return;
    }
}

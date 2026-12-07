package com.yunke.helper.ui.home.adapter;
public final class AddressBookGroupAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable = 8;
    private boolean isSelect;
    private com.zhy.view.flowlayout.b mAdapter;

    static AddressBookGroupAdapter()
    {
        return;
    }

    public AddressBookGroupAdapter()
    {
        super(2131559509, 0, 2, 0);
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter p0)
    {
        return p0.getContext();
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p8, com.yunke.repository.db.table.WechatFriendInformationModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        String v1_0 = 1;
        p8.setGone(2131362078, (this.isSelect ^ 1));
        ((android.widget.CheckBox) p8.getView(2131362078)).setChecked(p9.getSelect());
        p8.setVisible(2131363808, p9.getTop());
        if (android.text.TextUtils.isEmpty(p9.getAvatarLocalPath())) {
            if (android.text.TextUtils.isEmpty(p9.getFriendHeaderUrl())) {
                p8.setImageResource(2131363452, 2131232545);
            } else {
                com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().x(2131232545))).O(p9.getFriendHeaderUrl()).p1(((android.widget.ImageView) p8.getView(2131363452)));
            }
        } else {
            com.bumptech.glide.b.F(this.getContext()).L(new java.io.File(p9.getAvatarLocalPath())).p1(((android.widget.ImageView) p8.getView(2131363452)));
        }
        if ((!android.text.TextUtils.isEmpty(p9.getFriendRemark())) || (!android.text.TextUtils.isEmpty(p9.getFriendNickName()))) {
            if ((p9.getFriendRemark() == null) || (android.text.TextUtils.isEmpty(p9.getFriendRemark()))) {
                com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_70 = p9.getFriendNickName();
            } else {
                v0_70 = p9.getFriendRemark();
            }
        } else {
            v0_70 = "昵称不存在";
        }
        p8.setText(2131365595, v0_70);
        if (p9.getFriendSex() != null) {
            com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_2;
            com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_72 = p9.getFriendSex();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_72);
            if (v0_72.intValue() <= 0) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
            p8.setVisible(2131363560, v0_2);
            com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_3 = p9.getFriendSex();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            if (v0_3.intValue() > 0) {
                com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_8;
                com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_6 = p9.getFriendSex();
                if ((v0_6 == null) || (v0_6.intValue() != 1)) {
                    v0_8 = 2131231445;
                } else {
                    v0_8 = 2131231444;
                }
                p8.setImageResource(2131363560, v0_8);
            }
        }
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_11;
        if (android.text.TextUtils.isEmpty(p9.getFriendPhone())) {
            v0_11 = 2131232071;
        } else {
            v0_11 = 2131232068;
        }
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_14;
        p8.setImageResource(2131363470, v0_11);
        if (android.text.TextUtils.isEmpty(p9.getFriendPhone())) {
            v0_14 = 2131232072;
        } else {
            v0_14 = 2131232070;
        }
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_18;
        p8.setImageResource(2131363627, v0_14);
        com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_15 = p9.getChannel();
        if ((v0_15 == null) || ((v0_15.intValue() != 2) || (p9.getFriendWxId() != null))) {
            v0_18 = 2131231196;
        } else {
            v0_18 = 2131231197;
        }
        p8.setImageResource(2131363831, v0_18);
        if ((p9.getFriendPhone() == null) || (android.text.TextUtils.isEmpty(p9.getFriendPhone()))) {
            p8.setImageResource(2131363839, 2131231200);
        } else {
            com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_23 = p9.getCompanyWechat();
            if ((v0_23 == null) || (v0_23.intValue() != 1)) {
                if ((v0_23 == null) || (v0_23.intValue() != 2)) {
                    p8.setImageResource(2131363839, 2131231199);
                } else {
                    p8.setImageResource(2131363839, 2131231200);
                }
            } else {
                p8.setImageResource(2131363839, 2131231198);
            }
        }
        int v3_4 = "暂无沟通";
        if (p9.getLocalCommunicationTime() == null) {
            p8.setText(2131365127, "暂无沟通");
        } else {
            com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_28 = p9.getCommunicationStatus();
            if ((v0_28 == null) || (v0_28.intValue() != 0)) {
                com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_36 = com.yunke.common.utils.e.n(p9.getLocalCommunicationTime());
                int v3_8 = new StringBuilder();
                v3_8.append(v0_36);
                v3_8.append("沟通");
                p8.setText(2131365127, v3_8.toString());
            } else {
                com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_30 = p9.getCommunicationStatus();
                if ((v0_30 == null) || (v0_30.intValue() != 0)) {
                    com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_32 = p9.getLocalCommunicationTime();
                    int v3_6 = new StringBuilder();
                    v3_6.append(v0_32);
                    v3_6.append("沟通");
                    v3_4 = v3_6.toString();
                }
                p8.setText(2131365127, v3_4);
            }
        }
        if ((p9.getSalesProgressStr() != null) && (!android.text.TextUtils.isEmpty(p9.getSalesProgressStr()))) {
            com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1 v0_42 = p9.getSalesProgressStr();
        } else {
            v0_42 = "暂无销售进度";
        }
        p8.setText(2131365941, v0_42);
        if ((p9.getLabelNames() != null) && (!android.text.TextUtils.isEmpty(p9.getLabelNames()))) {
            v1_0 = 0;
        }
        p8.setGone(2131362451, v1_0);
        if ((p9.getLabelNames() != null) && (!android.text.TextUtils.isEmpty(p9.getLabelNames()))) {
            String v1_1 = p9.getLabelNames();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            this.mAdapter = new com.yunke.helper.ui.home.adapter.AddressBookGroupAdapter$convert$1(kotlin.text.StringsKt.split$default(v1_1, new String[] {"，"}), 0, 0, 6, 0), this);
            ((com.zhy.view.flowlayout.TagFlowLayout) p8.getView(2131363246)).setAdapter(this.mAdapter);
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.db.table.WechatFriendInformationModel) p2));
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        this.notifyDataSetChanged();
        return;
    }
}

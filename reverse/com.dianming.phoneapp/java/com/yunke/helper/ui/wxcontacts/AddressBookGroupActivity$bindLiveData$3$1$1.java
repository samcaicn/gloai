package com.yunke.helper.ui.wxcontacts;
public final class AddressBookGroupActivity$bindLiveData$3$1$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressBookMoveLabelsDialogFragment$OnClickListener {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity a;

    AddressBookGroupActivity$bindLiveData$3$1$1(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "list");
        if (!p9.isEmpty()) {
            com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity v1_6 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(this.a);
            String v2_0 = new StringBuilder();
            v2_0.append("mModel  ");
            v2_0.append(v1_6);
            com.yunke.util.LogUtils.a.c(v2_0.toString());
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity v1_3 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(this.a).iterator();
            while (v1_3.hasNext()) {
                String v2_4 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v1_3.next());
                com.yunke.util.LogUtils v3_7 = v2_4.getFriendRemark();
                String v4_5 = "";
                if (v3_7 == null) {
                    v3_7 = "";
                }
                StringBuilder v5_8 = v2_4.getFriendNickName();
                if (v5_8 == null) {
                    v5_8 = "";
                }
                if (android.text.TextUtils.isEmpty(v3_7)) {
                    v3_7 = v5_8;
                }
                v0_2.add(v3_7);
                if (!android.text.TextUtils.isEmpty(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a))) {
                    com.yunke.util.LogUtils v3_11 = this.a;
                    StringBuilder v5_9 = v2_4.getLabelNames();
                    if (v5_9 != null) {
                        v4_5 = v5_9;
                    }
                    com.yunke.util.LogUtils v3_12 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.S(v3_11, v4_5, p9);
                    if (v3_12.isEmpty()) {
                        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).b(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a), v2_4.getUserWxId(), v2_4.getFriendWxId());
                    } else {
                        com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).o(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a), v3_12, v2_4.getUserWxId(), v2_4.getFriendWxId());
                        StringBuilder v5_2 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a);
                        String v6_2 = new StringBuilder();
                        v6_2.append("labelName:  ");
                        v6_2.append(v5_2);
                        v6_2.append("  newLabels ");
                        v6_2.append(v3_12);
                        com.yunke.util.LogUtils.a.c(v6_2.toString());
                    }
                    com.yunke.util.LogUtils v3_2 = this.a;
                    String v4_1 = v2_4.getLabelNames();
                    if (v4_1 == null) {
                        v4_1 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a);
                    }
                    v2_4.setLabelNames(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.O(v3_2, v4_1, p9, com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a)));
                    String v4_3 = v2_4.getLabelNames();
                    StringBuilder v5_7 = new StringBuilder();
                    v5_7.append("model.labelNames:  ");
                    v5_7.append(v4_3);
                    com.yunke.util.LogUtils.a.c(v5_7.toString());
                }
                v2_4.setUpdateTime(new java.util.Date());
            }
            com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity v1_4 = this.a;
            if (com.yunke.helper.task.m4.q3(v1_4, v0_2, p9, com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(v1_4))) {
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.V(this.a);
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).x(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(this.a));
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.T(this.a).clear();
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(this.a).clear();
            }
        }
        return;
    }
}

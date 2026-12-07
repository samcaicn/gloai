package com.yunke.helper.ui.wxcontacts;
public final class AddressBookGroupActivity$onClick$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment$OnClickListener {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity a;

    AddressBookGroupActivity$onClick$1(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "string");
        if (!android.text.TextUtils.isEmpty(p9)) {
            java.util.ArrayList v0_5 = new java.util.ArrayList();
            com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity v1_0 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(this.a).iterator();
            while (v1_0.hasNext()) {
                String v2_2 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v1_0.next());
                v2_2.setSelect(0);
                com.yunke.util.LogUtils v3_1 = v2_2.getLabelNames();
                String v4 = "";
                if (v3_1 == null) {
                    v3_1 = "";
                }
                if (!this.a.b0(v3_1, p9)) {
                    com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).a(p9, v2_2.getUserWxId(), v2_2.getFriendWxId());
                }
                if (!this.a.b0(v3_1, p9)) {
                    boolean v5_7 = new StringBuilder();
                    v5_7.append(v3_1);
                    v5_7.append("，");
                    v5_7.append(p9);
                    v3_1 = v5_7.toString();
                }
                v2_2.setLabelNames(v3_1);
                v2_2.setUpdateTime(new java.util.Date());
                com.yunke.util.LogUtils v3_5 = v2_2.getFriendRemark();
                if (v3_5 == null) {
                    v3_5 = "";
                }
                if (android.text.TextUtils.isEmpty(v3_5)) {
                    v3_5 = v2_2.getFriendNickName();
                    if (v3_5 != null) {
                        v4 = v3_5;
                    }
                }
                v0_5.add(v4);
                com.yunke.util.LogUtils.a.c(v2_2.toString());
            }
            if (com.yunke.helper.task.m4.p3(this.a, v0_5, p9)) {
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.V(this.a);
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.U(this.a).x(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(this.a));
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.T(this.a).clear();
                com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.R(this.a).clear();
            }
        }
        return;
    }
}

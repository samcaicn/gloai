package com.yunke.module_api.bean;
public final class CustomerCreateBeanKt {

    public static final String bindId(com.yunke.module_api.bean.CustomerTagBean p2)
    {
        p2.getClass();
        String v2_1 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {p2.getLabelId(), p2.getId()}))).iterator();
        while (v2_1.hasNext()) {
            String v0_1 = v2_1.next();
            boolean v1_1 = ((String) v0_1);
            if ((!v1_1) || (kotlin.text.StringsKt.isBlank(v1_1))) {
            }
            String v0_3 = ((String) v0_1);
            if (v0_3 != null) {
                return v0_3;
            } else {
                return "";
            }
        }
        v0_1 = 0;
    }

    public static final String cardName(com.yunke.module_api.bean.WechatFriendBean p4)
    {
        p4.getClass();
        String v4_5 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {p4.getFriendNickName(), p4.getFriendName(), p4.getFriendRemark(), p4.getFriendWxRemark(), p4.getFriendAlias()}))).iterator();
        while (v4_5.hasNext()) {
            String v0_2 = v4_5.next();
            boolean v1_1 = ((String) v0_2);
            if ((v1_1) && ((!kotlin.text.StringsKt.isBlank(v1_1)) && (!kotlin.text.StringsKt.v(v1_1, "null")))) {
            }
            String v0_3 = ((String) v0_2);
            if (v0_3 != null) {
                return v0_3;
            } else {
                return "";
            }
        }
        v0_2 = 0;
    }

    public static final String cardWxId(com.yunke.module_api.bean.WechatFriendBean p3)
    {
        p3.getClass();
        String v3_3 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {p3.getFriendWxId(), p3.getFriendId(), p3.getFriendAlias()}))).iterator();
        while (v3_3.hasNext()) {
            String v0_1 = v3_3.next();
            boolean v1_1 = ((String) v0_1);
            if ((v1_1) && ((!kotlin.text.StringsKt.isBlank(v1_1)) && (!kotlin.text.StringsKt.v(v1_1, "null")))) {
            }
            String v0_3 = ((String) v0_1);
            if (v0_3 != null) {
                return v0_3;
            } else {
                return "";
            }
        }
        v0_1 = 0;
    }
}

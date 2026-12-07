package com.yunke.helper.provider;
public final class ExternalTaskOrchestrator {
    public static final int a;

    static ExternalTaskOrchestrator()
    {
        return;
    }

    public ExternalTaskOrchestrator()
    {
        return;
    }

    private final android.os.Bundle a()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putInt("code", 0);
        v0_1.putString("message", "");
        v0_1.putBoolean("accepted", 1);
        return v0_1;
    }

    private final com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest b(android.os.Bundle p10)
    {
        String v2 = this.e(p10, "request_id");
        String v3 = this.e(p10, "cus_id");
        String v4 = this.e(p10, "platform_type");
        String v0_2 = p10.getString("wx_alias");
        if (v0_2 == null) {
            v0_2 = "";
        }
        String v6_1 = p10.getString("remark");
        if (v6_1 == null) {
            v6_1 = "";
        }
        String v7_1 = p10.getString("tags");
        if (v7_1 == null) {
            v7_1 = "";
        }
        String v8_1;
        String v10_1 = p10.getString("verification_message");
        if (v10_1 != null) {
            v8_1 = v10_1;
        } else {
            v8_1 = "";
        }
        return new com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest(v2, v3, v4, v0_2, v6_1, v7_1, v8_1);
    }

    private final java.util.List c(String p3)
    {
        try {
            java.util.List v3_1 = ((java.util.List) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.provider.ExternalTaskOrchestrator$parseMaterials$1().getType()));
        } catch (Exception) {
            throw new IllegalArgumentException("素材格式不正确");
        }
        if (v3_1 == null) {
            v3_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v3_1;
    }

    private final com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest d(android.os.Bundle p12)
    {
        String v2 = this.e(p12, "request_id");
        String v3 = this.e(p12, "cus_id");
        String v4 = this.e(p12, "platform_type");
        String v0_1 = p12.getString("key_material_json");
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v0_2;
        if (v0_1.length() != 0) {
            v0_2 = this.c(v0_1);
        } else {
            v0_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v5_1;
        java.util.List v10 = v0_2;
        String v0_4 = p12.getString("wx_alias");
        if (v0_4 != null) {
            v5_1 = v0_4;
        } else {
            v5_1 = "";
        }
        String v6;
        String v0_7 = p12.getString("remark");
        if (v0_7 != null) {
            v6 = v0_7;
        } else {
            v6 = "";
        }
        String v7;
        String v0_9 = p12.getString("tags");
        if (v0_9 != null) {
            v7 = v0_9;
        } else {
            v7 = "";
        }
        String v8_1;
        boolean v9 = p12.getBoolean("non_friend_add", 0);
        String v12_1 = p12.getString("verification_message");
        if (v12_1 != null) {
            v8_1 = v12_1;
        } else {
            v8_1 = "";
        }
        return new com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest(v2, v3, v4, v5_1, v6, v7, v8_1, v9, v10);
    }

    private final String e(android.os.Bundle p3, String p4)
    {
        IllegalArgumentException v3_1 = p3.getString(p4);
        if ((v3_1 == null) || (kotlin.text.StringsKt.isBlank(v3_1))) {
            v3_1 = 0;
        }
        if (v3_1 == null) {
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append(p4);
            v0_1.append(" 不能为空");
            throw new IllegalArgumentException(v0_1.toString());
        } else {
            return v3_1;
        }
    }

    public final android.os.Bundle f(android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "extras");
        com.yunke.helper.utils.JiKeDataUtils.a.k(this.b(p2));
        return this.a();
    }

    public final android.os.Bundle g(android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "extras");
        com.yunke.helper.utils.JiKeDataUtils.a.m(this.d(p2));
        return this.a();
    }
}

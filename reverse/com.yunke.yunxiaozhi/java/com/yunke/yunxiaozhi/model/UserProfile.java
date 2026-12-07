package com.yunke.yunxiaozhi.model;
public final class UserProfile {
    public final String avatarUrl;
    public final String company;
    public final String department;
    public final String email;
    public final String name;
    public final String phone;

    private UserProfile(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        this.name = com.yunke.yunxiaozhi.model.UserProfile.clean(p1);
        this.phone = com.yunke.yunxiaozhi.model.UserProfile.clean(p2);
        this.company = com.yunke.yunxiaozhi.model.UserProfile.clean(p3);
        this.department = com.yunke.yunxiaozhi.model.UserProfile.clean(p4);
        this.email = com.yunke.yunxiaozhi.model.UserProfile.clean(p5);
        this.avatarUrl = com.yunke.yunxiaozhi.model.UserProfile.clean(p6);
        return;
    }

    private static String clean(String p0)
    {
        String v0_1;
        if (p0 != null) {
            v0_1 = p0.trim();
        } else {
            v0_1 = "";
        }
        return v0_1;
    }

    private static varargs String firstNonEmpty(String[] p4)
    {
        int v1 = 0;
        while (v1 < p4.length) {
            String v2 = p4[v1];
            if ((v2 == null) || (v2.trim().isEmpty())) {
                v1++;
            } else {
                return v2.trim();
            }
        }
        return "";
    }

    public static com.yunke.yunxiaozhi.model.UserProfile fromResponse(org.json.JSONObject p11)
    {
        String v11_1;
        if (p11 != null) {
            v11_1 = p11.optJSONObject("data");
        } else {
            v11_1 = 0;
        }
        if (v11_1 != null) {
            com.yunke.yunxiaozhi.model.UserProfile v7 = new com.yunke.yunxiaozhi.model.UserProfile;
            String v1 = v11_1.optString("name");
            String v2_0 = new String[2];
            v2_0[0] = v11_1.optString("phone");
            v2_0[1] = v11_1.optString("telephone");
            String v2_1 = com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v2_0);
            String v3_5 = v11_1.optString("company");
            String v6_1 = v11_1.optString("department");
            String v8_1 = v11_1.optString("email");
            String[] v9_1 = new String[3];
            v9_1[0] = v11_1.optString("headUrl");
            v9_1[1] = v11_1.optString("headImgUrl");
            v9_1[2] = v11_1.optString("avatar");
            v7(v1, v2_1, v3_5, v6_1, v8_1, com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v9_1));
            return v7;
        } else {
            return com.yunke.yunxiaozhi.model.UserProfile.local("", "", "");
        }
    }

    public static com.yunke.yunxiaozhi.model.UserProfile local(String p8, String p9, String p10)
    {
        com.yunke.yunxiaozhi.model.UserProfile v7 = new com.yunke.yunxiaozhi.model.UserProfile;
        v7(p8, p9, p10, "", "", "");
        return v7;
    }

    public com.yunke.yunxiaozhi.model.UserProfile overlayBy(com.yunke.yunxiaozhi.model.UserProfile p11)
    {
        if (p11 != null) {
            com.yunke.yunxiaozhi.model.UserProfile v7 = new com.yunke.yunxiaozhi.model.UserProfile;
            String v1_1 = new String[2];
            v1_1[0] = p11.name;
            v1_1[1] = this.name;
            String v1_0 = com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v1_1);
            String v2_0 = new String[2];
            v2_0[0] = p11.phone;
            v2_0[1] = this.phone;
            String v2_1 = com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v2_0);
            String v5_2 = new String[2];
            v5_2[0] = p11.company;
            v5_2[1] = this.company;
            String v5_3 = com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v5_2);
            String v6_2 = new String[2];
            v6_2[0] = p11.department;
            v6_2[1] = this.department;
            String v6_3 = com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v6_2);
            String v8_2 = new String[2];
            v8_2[0] = p11.email;
            v8_2[1] = this.email;
            String v8_3 = com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v8_2);
            com.yunke.yunxiaozhi.model.UserProfile v0_1 = new String[2];
            v0_1[0] = p11.avatarUrl;
            v0_1[1] = this.avatarUrl;
            v7(v1_0, v2_1, v5_3, v6_3, v8_3, com.yunke.yunxiaozhi.model.UserProfile.firstNonEmpty(v0_1));
            return v7;
        } else {
            return this;
        }
    }
}

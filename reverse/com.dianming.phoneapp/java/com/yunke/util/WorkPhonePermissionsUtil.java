package com.yunke.util;
public final class WorkPhonePermissionsUtil {
    public static final com.yunke.util.WorkPhonePermissionsUtil a;

    static WorkPhonePermissionsUtil()
    {
        com.yunke.util.WorkPhonePermissionsUtil.a = new com.yunke.util.WorkPhonePermissionsUtil();
        return;
    }

    private WorkPhonePermissionsUtil()
    {
        return;
    }

    public final void a(android.content.Context p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        try {
            if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
                android.net.Uri v1_9 = com.yunke.util.TaskGlobalTimesManager.a;
                if (com.yunke.util.TaskGlobalTimesManager.p(v1_9, "work_phone_permission_bh_request", 300, 0, 4, 0)) {
                    com.yunke.util.j.a("当前工作手机-----", "请求白名单保活");
                    android.net.Uri v1_3 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
                    android.os.Bundle v2_1 = new android.os.Bundle();
                    v2_1.putString("packageName", com.blankj.utilcode.util.h.n());
                    p10.getContentResolver().call(v1_3, "setIgnoringBatteryOptimizations", 0, v2_1);
                    return;
                } else {
                    String v3_5 = (((long) 300) - v1_9.f("work_phone_permission_bh_request"));
                    android.content.ContentResolver v10_4 = new StringBuilder();
                    v10_4.append("距离上次请求不足5分钟，还需等待");
                    v10_4.append(v3_5);
                    v10_4.append(31186);
                    com.yunke.util.j.a("当前工作手机-----", v10_4.toString());
                    return;
                }
            } else {
                com.yunke.util.j.a("当前工作手机-----", "不是公版，不去申请");
                return;
            }
        } catch (Exception) {
            com.yunke.util.j.a("当前工作手机-----", "请求白名单保活失败");
            return;
        }
    }

    public final void b(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        try {
            com.yunke.util.LogUtils v0_6 = new android.content.Intent("com.yunke.enterprisep.grant.power");
            v0_6.setPackage("com.yunke.enterprisep.service");
            v0_6.putExtra("packageName", com.blankj.utilcode.util.h.n());
            v0_6.putExtra("classPath", com.yunke.util.WorkPhonePermissionsUtil$WorkPhonePermissionsUtilPageStr.a.a());
            v0_6.setFlags(268435456);
            p4.sendBroadcast(v0_6);
            com.yunke.util.LogUtils v0_3 = new StringBuilder();
            v0_3.append("--- requestOVPermissions()--");
            v0_3.append(com.blankj.utilcode.util.h.n());
            com.yunke.util.LogUtils.a.c(v0_3.toString());
            return;
        } catch (String v4_2) {
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("--");
            v1_6.append(com.blankj.utilcode.util.h.l());
            v1_6.append("-------MainService OV-1  授权异常");
            v1_6.append(v4_2.getMessage());
            com.yunke.util.LogUtils.a.c(v1_6.toString());
            return;
        }
    }

    public final void c(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            String v6_2 = p6.getContentResolver();
            com.yunke.util.LogUtils v0_6 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            String v2_4 = new android.os.Bundle();
            v2_4.putString("packageName", com.blankj.utilcode.util.h.n());
            v2_4.putString("className", com.yunke.util.WorkPhonePermissionsUtil$WorkPhonePermissionsUtilPageStr.a.a());
            v6_2.call(v0_6, "enableAccessibility", 0, v2_4);
            com.yunke.util.LogUtils v0_2 = new StringBuilder();
            v0_2.append("--- requestOVPermissions()--");
            v0_2.append(com.blankj.utilcode.util.h.n());
            com.yunke.util.LogUtils.a.c(v0_2.toString());
            return;
        } catch (String v6_3) {
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("--");
            v1_3.append(com.blankj.utilcode.util.h.l());
            v1_3.append("-------MainService OV-2  授权异常");
            v1_3.append(v6_3.getMessage());
            com.yunke.util.LogUtils.a.c(v1_3.toString());
            return;
        }
    }

    public final void d(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        try {
            com.yunke.util.LogUtils v0_6 = new android.content.Intent("com.yunke.enterprisep.grant.power");
            v0_6.setPackage("com.yunke.enterprisep.miui");
            v0_6.putExtra("packageName", com.blankj.utilcode.util.h.n());
            v0_6.putExtra("classPath", com.yunke.util.WorkPhonePermissionsUtil$WorkPhonePermissionsUtilPageStr.a.a());
            v0_6.setFlags(268435456);
            p4.sendBroadcast(v0_6);
            com.yunke.util.LogUtils v0_3 = new StringBuilder();
            v0_3.append("--- requestPermissions()--");
            v0_3.append(com.blankj.utilcode.util.h.n());
            com.yunke.util.LogUtils.a.c(v0_3.toString());
            return;
        } catch (String v4_2) {
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("---requestPermissions--");
            v1_6.append(com.blankj.utilcode.util.h.l());
            v1_6.append("---授权异常");
            v1_6.append(v4_2.getMessage());
            com.yunke.util.LogUtils.a.c(v1_6.toString());
            return;
        }
    }

    public final void e(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            com.yunke.util.LogUtils v6_2 = p6.getContentResolver();
            String v0_5 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
            android.os.Bundle v2_1 = new android.os.Bundle();
            v2_1.putString("packageName", com.blankj.utilcode.util.h.n());
            v2_1.putString("className", com.yunke.util.WorkPhonePermissionsUtil$WorkPhonePermissionsUtilPageStr.a.a());
            v6_2.call(v0_5, "enableAccessibility", 0, v2_1);
            String v0_2 = new StringBuilder();
            v0_2.append("--- requestWorkModelPermissions()--");
            v0_2.append(com.blankj.utilcode.util.h.n());
            com.yunke.util.LogUtils.a.c(v0_2.toString());
        } catch (Exception) {
        }
        return;
    }

    public final void f(android.content.Context p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "packageName");
        try {
            com.yunke.util.LogUtils v5_2 = p5.getContentResolver();
            String v1_2 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            android.os.Bundle v3_1 = new android.os.Bundle();
            v3_1.putString("packageName", p6);
            v5_2.call(v1_2, "delePackage", 0, v3_1);
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("--- workPhoneDeletePackage()--");
            v0_3.append(p6);
            com.yunke.util.LogUtils.a.c(v0_3.toString());
        } catch (Exception) {
        }
        return;
    }
}

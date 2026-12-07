package com.yunke.lib_call.earphone.hub;
public final class HubServer$binder$1 extends com.yunke.earphonehub.IEarphoneHub$Stub {
    final synthetic nr1 this$0;

    public HubServer$binder$1(nr1 p1)
    {
        this.this$0 = p1;
        return;
    }

    public void abandonButtonFocus(String p5)
    {
        kotlin.Unit v4_1 = this.this$0;
        try {
            String v5_1 = v4_1.o(p5);
        } catch (kotlin.Unit v4_4) {
            throw v4_4;
        } catch (kotlin.Unit v4_6) {
            String v5_5 = android.os.Binder.getCallingUid();
            String v0_1 = v4_6.getClass().getSimpleName();
            kotlin.Unit v4_2 = v4_6.getMessage();
            String v5_2 = ax3.t("abandonButtonFocus 异常 uid=", v5_5, ": ", v0_1, " ");
            v5_2.append(v4_2);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v5_2.toString());
            return;
        }
        if (v5_1 != null) {
            v4_1.a.a(v5_1.a);
        } else {
        }
        return;
    }

    public void closeAudioStream(String p4, int p5)
    {
        String v3_1 = this.this$0;
        try {
            String v4_2 = v3_1.o(p4);
        } catch (String v3_12) {
            throw v3_12;
        } catch (String v3_9) {
            String v4_4 = android.os.Binder.getCallingUid();
            StringBuilder v5_4 = v3_9.getClass().getSimpleName();
            String v3_10 = v3_9.getMessage();
            String v4_5 = ax3.t("closeAudioStream 异常 uid=", v4_4, ": ", v5_4, " ");
            v4_5.append(v3_10);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v4_5.toString());
            return;
        }
        if (v4_2 != null) {
            li v0_3 = ((li) v4_2.e.remove(Integer.valueOf(p5)));
            if (v0_3 != null) {
                String v3_3 = v3_1.a.d;
                v3_3.getClass();
                v3_3.d.remove(v0_3);
                v0_3.a();
                String v3_5 = v4_2.a();
                String v4_3 = com.yunke.earphonehub.RecordType.INSTANCE.name(p5);
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append(v3_5);
                v5_2.append(" 关闭");
                v5_2.append(v4_3);
                v5_2.append("音频流");
                nr1.h(v5_2.toString());
            } else {
            }
        } else {
        }
        return;
    }

    public void closeSession(String p5)
    {
        kotlin.Unit v4_1 = this.this$0;
        try {
            String v5_2 = v4_1.o(p5);
        } catch (kotlin.Unit v4_4) {
            throw v4_4;
        } catch (kotlin.Unit v4_5) {
            String v5_1 = android.os.Binder.getCallingUid();
            String v0_1 = v4_5.getClass().getSimpleName();
            kotlin.Unit v4_2 = v4_5.getMessage();
            String v5_3 = ax3.t("closeSession 异常 uid=", v5_1, ": ", v0_1, " ");
            v5_3.append(v4_2);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v5_3.toString());
            return;
        }
        if (v5_2 != null) {
            v4_1.i(v5_2, "客户端关闭会话", 0);
        }
        return;
    }

    public int getApiVersion()
    {
        return 1;
    }

    public com.yunke.earphonehub.HubAvailability getAvailability(String p6)
    {
        com.yunke.earphonehub.HubAvailability v5_1 = this.this$0;
        try {
            nr1.g(v5_1, p6);
            com.yunke.earphonehub.HubAvailability v5_4 = v5_1.a.f.c();
            return v5_4;
        } catch (com.yunke.earphonehub.HubAvailability v5_3) {
            throw v5_3;
        } catch (String v6_5) {
            String v0_2 = android.os.Binder.getCallingUid();
            String v1_1 = v6_5.getClass().getSimpleName();
            String v6_1 = v6_5.getMessage();
            String v0_0 = ax3.t("getAvailability 异常 uid=", v0_2, ": ", v1_1, " ");
            v0_0.append(v6_1);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v0_0.toString());
            return v5_4.p();
        }
    }

    public android.os.Bundle getCapabilities()
    {
        try {
            return nr1.b(this.this$0);
        } catch (android.os.Bundle v5_6) {
            throw v5_6;
        } catch (android.os.Bundle v5_7) {
            String v0_2 = android.os.Binder.getCallingUid();
            String v1_0 = v5_7.getClass().getSimpleName();
            android.os.Bundle v5_2 = v5_7.getMessage();
            String v0_0 = ax3.t("getCapabilities 异常 uid=", v0_2, ": ", v1_0, " ");
            v0_0.append(v5_2);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v0_0.toString());
            android.os.Bundle v5_5 = new android.os.Bundle;
            v5_5();
            return v5_5;
        }
    }

    public com.yunke.earphonehub.EarphoneState getState(String p5)
    {
        com.yunke.earphonehub.EarphoneState v4_1 = this.this$0;
        try {
            nr1.g(v4_1, p5);
            return v4_1.a.e();
        } catch (com.yunke.earphonehub.EarphoneState v4_7) {
            throw v4_7;
        } catch (com.yunke.earphonehub.EarphoneState v4_9) {
            String v5_3 = android.os.Binder.getCallingUid();
            String v0_1 = v4_9.getClass().getSimpleName();
            com.yunke.earphonehub.EarphoneState v4_2 = v4_9.getMessage();
            String v5_1 = ax3.t("getState 异常 uid=", v5_3, ": ", v0_1, " ");
            v5_1.append(v4_2);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v5_1.toString());
            return com.yunke.earphonehub.EarphoneState.Companion.getDISCONNECTED();
        }
    }

    public com.yunke.earphonehub.StreamResult openAudioStream(String p5, com.yunke.earphonehub.StreamSpec p6)
    {
        try {
            com.yunke.earphonehub.RequestResult v4_2 = nr1.d(this.this$0, p5, p6);
            return v4_2;
        } catch (com.yunke.earphonehub.RequestResult v4_4) {
            throw v4_4;
        } catch (com.yunke.earphonehub.StreamResult v5_5) {
            int v6_4 = android.os.Binder.getCallingUid();
            String v0_0 = v5_5.getClass().getSimpleName();
            com.yunke.earphonehub.StreamResult v5_1 = v5_5.getMessage();
            int v6_1 = ax3.t("openAudioStream 异常 uid=", v6_4, ": ", v0_0, " ");
            v6_1.append(v5_1);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v6_1.toString());
            return new com.yunke.earphonehub.StreamResult(nr1.c(v4_2), 0);
        }
    }

    public com.yunke.earphonehub.SessionResult openSession(String p2, int p3, String[] p4, com.yunke.earphonehub.IEarphoneHubCallback p5)
    {
        com.yunke.earphonehub.SessionResult v1_1 = this.this$0;
        try {
            if (p2 == 0) {
                p2 = "";
            }
        } catch (com.yunke.earphonehub.SessionResult v1_7) {
            throw v1_7;
        } catch (com.yunke.earphonehub.SessionResult v1_2) {
            int v2_1 = android.os.Binder.getCallingUid();
            String v3_2 = v1_2.getClass().getSimpleName();
            com.yunke.earphonehub.SessionResult v1_3 = v1_2.getMessage();
            int v2_2 = ax3.t("openSession 异常 uid=", v2_1, ": ", v3_2, " ");
            v2_2.append(v1_3);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v2_2.toString());
            return com.yunke.earphonehub.SessionResult.Companion.rejected(599);
        }
        java.util.Set v4_2;
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = kotlin.collections.ArraysKt.toSet(p4);
        }
        if (v4_2 == null) {
            v4_2 = kotlin.collections.SetsKt.emptySet();
        }
        return nr1.f(v1_1, p2, p3, v4_2, p5);
    }

    public void releaseRecording(String p5)
    {
        String v4_1 = this.this$0;
        try {
            String v5_3 = v4_1.o(p5);
            String v4_7 = v4_1.a;
        } catch (String v4_10) {
            throw v4_10;
        } catch (String v4_6) {
            String v5_4 = android.os.Binder.getCallingUid();
            StringBuilder v0_3 = v4_6.getClass().getSimpleName();
            String v4_8 = v4_6.getMessage();
            String v5_5 = ax3.t("releaseRecording 异常 uid=", v5_4, ": ", v0_3, " ");
            v5_5.append(v4_8);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v5_5.toString());
            return;
        }
        if (v5_3 != null) {
            StringBuilder v0_4 = v5_3.a;
            int v1_2 = v4_7.c.e(v0_4);
            v4_7.f(v0_4);
            if (v1_2 != 0) {
                String v4_2 = v5_3.a();
                String v5_2 = com.yunke.earphonehub.RecordType.INSTANCE.name(v1_2);
                StringBuilder v0_1 = new StringBuilder();
                v0_1.append(v4_2);
                v0_1.append(" 释放");
                v0_1.append(v5_2);
                v0_1.append("录音");
                nr1.h(v0_1.toString());
            }
        }
        return;
    }

    public com.yunke.earphonehub.RequestResult requestButtonFocus(String p6)
    {
        com.yunke.earphonehub.RequestResult v5_1 = this.this$0;
        try {
            String v6_1 = v5_1.o(p6);
        } catch (com.yunke.earphonehub.RequestResult v5_3) {
            throw v5_3;
        }
        if (v6_1 != null) {
            if (v6_1.c.contains("button")) {
                com.yunke.earphonehub.RequestResult v0_7 = v5_1.a;
                String v1_0 = v6_1.a;
                v0_7.getClass();
                v1_0.getClass();
                com.yunke.earphonehub.RequestResult v0_1 = ((com.yunke.earphonehub.RequestResult) v0_7.f.e(new u(11, v0_7, v1_0)));
                String v6_2 = v6_1.a();
                String v1_1 = nr1.j(v0_1);
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append(v6_2);
                v2_2.append(" 申请按键焦点 → ");
                v2_2.append(v1_1);
                nr1.h(v2_2.toString());
                return v0_1;
            } else {
                v5_1 = v5_1.n(401);
                return v5_1;
            }
        } else {
            v5_1 = v5_1.n(402);
            return v5_1;
        }
    }

    public com.yunke.earphonehub.RequestResult requestRecording(String p5, com.yunke.earphonehub.RecordOptions p6)
    {
        try {
            com.yunke.earphonehub.RequestResult v4_2 = nr1.e(this.this$0, p5, p6);
            return v4_2;
        } catch (com.yunke.earphonehub.RequestResult v4_4) {
            throw v4_4;
        } catch (String v5_3) {
            String v6_3 = android.os.Binder.getCallingUid();
            String v0_0 = v5_3.getClass().getSimpleName();
            String v5_1 = v5_3.getMessage();
            String v6_1 = ax3.t("requestRecording 异常 uid=", v6_3, ": ", v0_0, " ");
            v6_1.append(v5_1);
            com.yunke.lib_common.util.LogUtil.e("EarphoneHubSvc", v6_1.toString());
            return nr1.c(v4_2);
        }
    }
}

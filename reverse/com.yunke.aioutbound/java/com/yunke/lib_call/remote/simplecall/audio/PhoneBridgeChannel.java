package com.yunke.lib_call.remote.simplecall.audio;
public final class PhoneBridgeChannel implements x74 {
    public com.yunke.lib_call.manage.PBAudioManage a;
    public final com.yunke.lib_call.remote.simplecall.audio.PhoneBridgeChannel$emptyAudioListener$1 b;

    public PhoneBridgeChannel()
    {
        this.b = new com.yunke.lib_call.remote.simplecall.audio.PhoneBridgeChannel$emptyAudioListener$1();
        return;
    }

    public final void a(byte[] p1)
    {
        p1.getClass();
        com.yunke.lib_call.manage.PBAudioManage v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.sendAudioData(p1);
        }
        return;
    }

    public final void b(android.content.Context p3)
    {
        com.yunke.lib_call.manage.PBAudioManage v0_1 = new com.yunke.lib_call.manage.PBAudioManage();
        v0_1.a(p3, this.b);
        this.a = v0_1;
        return;
    }

    public final Object c(kotlin.coroutines.jvm.internal.ContinuationImpl p12)
    {
        Exception v0_3;
        if (!(p12 instanceof com.yunke.lib_call.remote.simplecall.audio.b)) {
            v0_3 = new com.yunke.lib_call.remote.simplecall.audio.b(this, p12);
        } else {
            v0_3 = ((com.yunke.lib_call.remote.simplecall.audio.b) p12);
            com.yunke.lib_call.manage.PBAudioManage v1_3 = ((com.yunke.lib_call.remote.simplecall.audio.b) p12).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.remote.simplecall.audio.b) p12).label = (v1_3 - -2147483648);
            }
        }
        com.yunke.lib_call.remote.simplecall.audio.b v8 = v0_3;
        String v12_1 = v8.result;
        Exception v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_call.manage.PBAudioManage v1_1 = v8.label;
        boolean v9 = 0;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(v12_1);
                com.yunke.lib_call.manage.PBAudioManage v1_2 = this.a;
                if (v1_2 != null) {
                    v8.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_2);
                    v8.label = 1;
                    v12_1 = v1_2.h(16000, 1, 16000, 16, 3, 3, v8);
                    if (v12_1 != v0_1) {
                        v9 = ((Boolean) v12_1).booleanValue();
                    } else {
                        return v0_1;
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("PhoneBridgeChannel", "start() 但 pbAudio 未初始化");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                if (v1_1 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        } catch (Exception v0_4) {
            ec4.w("PBAudioManage.startCustom 异常: ", v0_4.getMessage(), "PhoneBridgeChannel");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9);
    }

    public final void release()
    {
        com.yunke.lib_call.manage.PBAudioManage v0 = this.a;
        try {
            if (v0 != null) {
                this.a = 0;
                v0.j();
                v0.release();
            }
        } catch (Exception) {
        }
        return;
    }
}

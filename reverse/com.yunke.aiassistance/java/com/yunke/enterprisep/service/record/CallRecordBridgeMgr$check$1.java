package com.yunke.enterprisep.service.record;
public final class CallRecordBridgeMgr$check$1 implements com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback {
    final synthetic android.content.Context $context;

    CallRecordBridgeMgr$check$1(android.content.Context p1)
    {
        this.$context = p1;
        return;
    }

    public void onDelayTaskTriggered(String p3)
    {
        try {
            if (com.yunke.enterprisep.service.record.CallRecordBridgeMgr.access$getPhoneBridgeSdk$p() != null) {
                String v3_8 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.access$getPhoneBridgeSdk$p();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8);
                if (!v3_8.isConnected()) {
                    String v3_1 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.access$getPhoneBridgeSdk$p();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                    v3_1.bind();
                    com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "on check PhoneBridgeSdk try bind");
                } else {
                    com.yunke.phonebridge.sdk.PhoneBridgeSdk v1_0 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.access$getPhoneBridgeSdk$p();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
                    com.yunke.enterprisep.service.record.CallRecordBridgeMgr.access$applyModelChannelConfigOnce(com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE, v1_0);
                    com.elvishew.xlog.XLog$Log.e("CallRecordBridgeMgr", "on check PhoneBridgeSdk is connected");
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("CallRecordBridgeMgr", "on check PhoneBridgeSdk is null");
            }
        } catch (String v3_6) {
            com.yunke.enterprisep.service.record.CallRecordBridgeMgr.access$check(com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE, this.$context);
            throw v3_6;
        }
        com.yunke.enterprisep.service.record.CallRecordBridgeMgr.access$check(com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE, this.$context);
        return;
    }
}

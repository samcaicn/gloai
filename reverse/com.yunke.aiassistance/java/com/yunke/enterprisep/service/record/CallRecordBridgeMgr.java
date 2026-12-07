package com.yunke.enterprisep.service.record;
public final class CallRecordBridgeMgr {
    private static final long CHECK_INTERVAL_MS = 0;
    public static final int DEFAULT_SAMPLE_RATE_HZ = 8000;
    public static final com.yunke.enterprisep.service.record.CallRecordBridgeMgr INSTANCE = None;
    private static final String TAG = "CallRecordBridgeMgr";
    private static volatile boolean isRecording;
    private static boolean modelChannelConfigApplied;
    private static volatile com.yunke.phonebridge.sdk.PhoneBridgeSdk phoneBridgeSdk;

    static CallRecordBridgeMgr()
    {
        com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE = new com.yunke.enterprisep.service.record.CallRecordBridgeMgr();
        com.yunke.enterprisep.service.record.CallRecordBridgeMgr.CHECK_INTERVAL_MS = java.util.concurrent.TimeUnit.MINUTES.toMillis(5);
        return;
    }

    private CallRecordBridgeMgr()
    {
        return;
    }

    public static final synthetic void access$applyModelChannelConfigOnce(com.yunke.enterprisep.service.record.CallRecordBridgeMgr p0, com.yunke.phonebridge.sdk.PhoneBridgeSdk p1)
    {
        p0.applyModelChannelConfigOnce(p1);
        return;
    }

    public static final synthetic void access$check(com.yunke.enterprisep.service.record.CallRecordBridgeMgr p0, android.content.Context p1)
    {
        p0.check(p1);
        return;
    }

    public static final synthetic com.yunke.phonebridge.sdk.PhoneBridgeSdk access$getPhoneBridgeSdk$p()
    {
        return com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
    }

    private final void applyModelChannelConfigOnce(com.yunke.phonebridge.sdk.PhoneBridgeSdk p6)
    {
        if ((!com.yunke.enterprisep.service.record.CallRecordBridgeMgr.modelChannelConfigApplied) && (p6 != null)) {
            String v0_6 = ((java.util.Map) new java.util.LinkedHashMap());
            v0_6.put("BLK-AL80", Integer.valueOf(1));
            v0_6.put("BRE-AL80", Integer.valueOf(1));
            v0_6.put("BRE-AL80a", Integer.valueOf(1));
            v0_6.put("CHZ-AL00", Integer.valueOf(1));
            v0_6.put("TLR-AL00", Integer.valueOf(1));
            v0_6.put("TYR-AL00", Integer.valueOf(1));
            v0_6.put("PKQ110", Integer.valueOf(1));
            v0_6.put("PKA110", Integer.valueOf(2));
            v0_6.put("PJY110", Integer.valueOf(2));
            v0_6.put("PKD130", Integer.valueOf(2));
            v0_6.put("PKD110", Integer.valueOf(2));
            v0_6.put("PKP110", Integer.valueOf(2));
            v0_6.put("PKV110", Integer.valueOf(2));
            v0_6.put("PKW110", Integer.valueOf(2));
            v0_6.put("PLT120", Integer.valueOf(2));
            v0_6.put("PLT140", Integer.valueOf(2));
            v0_6.put("PMT110", Integer.valueOf(2));
            v0_6.put("PLN110", Integer.valueOf(2));
            v0_6.put("PKB110", Integer.valueOf(2));
            v0_6.put("PLE110", Integer.valueOf(2));
            v0_6.put("V2443A", Integer.valueOf(2));
            v0_6.put("V2531A", Integer.valueOf(2));
            v0_6.put("V2561A", Integer.valueOf(2));
            v0_6.put("2312DRAABC", Integer.valueOf(2));
            v0_6.put("24094RAD4C", Integer.valueOf(2));
            String v1_4 = v0_6.entrySet().iterator();
            while (v1_4.hasNext()) {
                int v3_4 = ((java.util.Map$Entry) v1_4.next());
                int v3_6 = ((Integer) v3_4.getValue());
                if (v3_6 != 0) {
                    p6.setModelChannelConfig(((String) v3_4.getKey()), ((Number) v3_6).intValue(), 1);
                }
            }
            com.yunke.enterprisep.service.record.CallRecordBridgeMgr.modelChannelConfigApplied = 1;
            com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", new StringBuilder("applyModelChannelConfigOnce: done, size=").append(v0_6.size()).toString());
            return;
        } else {
            return;
        }
    }

    private final void check(android.content.Context p5)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(p5, new StringBuilder("CallRecordBridgeMgr_").append(System.currentTimeMillis()).toString(), com.yunke.enterprisep.service.record.CallRecordBridgeMgr.CHECK_INTERVAL_MS, ((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback) new com.yunke.enterprisep.service.record.CallRecordBridgeMgr$check$1(p5)));
        return;
    }

    public final void destroy()
    {
        com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "destroy");
        if (com.yunke.enterprisep.service.record.CallRecordBridgeMgr.isRecording) {
            this.stopRecording();
        }
        com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk = 0;
        return;
    }

    public final declared_synchronized void init(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk == null) {
            com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk = com.yunke.phonebridge.sdk.PhoneBridgeSdk.getInstance(p3);
            com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "init: PhoneBridgeSdk created");
        }
        this.check(p3);
        return;
    }

    public final boolean isRecording()
    {
        return com.yunke.enterprisep.service.record.CallRecordBridgeMgr.isRecording;
    }

    public final boolean isSupportDevice()
    {
        if (com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk != null) {
            boolean v0_1;
            boolean v0_2 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            this.applyModelChannelConfigOnce(v0_2);
            boolean v0_5 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
            if (!v0_5) {
                v0_1 = 0;
            } else {
                v0_1 = Boolean.valueOf(v0_5.isSupportDevice());
            }
            com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", new StringBuilder("isSupportDevice: ").append(v0_1).toString());
            return kotlin.jvm.internal.Intrinsics.areEqual(v0_1, Boolean.valueOf(1));
        } else {
            return 0;
        }
    }

    public final void registerCallback(com.yunke.phonebridge.sdk.AudioDataListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        String v0_1 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
        if (v0_1 != null) {
            v0_1.registerCallback(p2);
        }
        com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "registerCallback: delegated to PhoneBridgeSdk");
        return;
    }

    public final boolean startRecording(int p2, int p3)
    {
        return this.startRecording(p2, p3, 8000);
    }

    public final boolean startRecording(int p7, int p8, int p9)
    {
        StringBuilder v1_0 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
        if (v1_0 != null) {
            if (!com.yunke.enterprisep.service.record.CallRecordBridgeMgr.isRecording) {
                if (v1_0.isConnected()) {
                    this.applyModelChannelConfigOnce(v1_0);
                    com.yunke.enterprisep.service.record.CallRecordBridgeMgr.isRecording = 1;
                    try {
                        v1_0.startPhoneBridge(p9, p7, p8);
                        com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", new StringBuilder("startRecording: started, sampleRate=").append(p9).append(" channelConfig=").append(p7).append(" audioSource=").append(p8).toString());
                        return 1;
                    } catch (String v7_5) {
                        com.yunke.enterprisep.service.record.CallRecordBridgeMgr.isRecording = 0;
                        com.elvishew.xlog.XLog$Log.e("CallRecordBridgeMgr", new StringBuilder("startRecording: exception=").append(v7_5.getMessage()).toString());
                        return 0;
                    }
                } else {
                    com.elvishew.xlog.XLog$Log.e("CallRecordBridgeMgr", "startRecording: phoneBridgeSdk not connected");
                    return 0;
                }
            } else {
                com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "startRecording: already recording, ignore duplicate");
                return 1;
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("CallRecordBridgeMgr", "startRecording: phoneBridgeSdk is null");
            return 0;
        }
    }

    public final void stopRecording()
    {
        if (com.yunke.enterprisep.service.record.CallRecordBridgeMgr.isRecording) {
            com.yunke.enterprisep.service.record.CallRecordBridgeMgr.isRecording = 0;
            com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "stopRecording: stopping");
            try {
                String v0_11 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
            } catch (String v0_4) {
                com.elvishew.xlog.XLog$Log.e("CallRecordBridgeMgr", new StringBuilder("stopRecording: stopPhoneBridge exception=").append(v0_4.getMessage()).toString());
                return;
            }
            if ((v0_11 != null) && (v0_11.isConnected() == 1)) {
                String v0_2 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
                if (v0_2 != null) {
                    v0_2.stopPhoneBridge();
                }
                com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "stopRecording: stopPhoneBridge done");
            }
            return;
        } else {
            com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "stopRecording: not recording, skip");
            return;
        }
    }

    public final void unregisterCallback(com.yunke.phonebridge.sdk.AudioDataListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        String v0_1 = com.yunke.enterprisep.service.record.CallRecordBridgeMgr.phoneBridgeSdk;
        if (v0_1 != null) {
            v0_1.unregisterCallback(p2);
        }
        com.elvishew.xlog.XLog$Log.d("CallRecordBridgeMgr", "unregisterCallback: delegated to PhoneBridgeSdk");
        return;
    }
}

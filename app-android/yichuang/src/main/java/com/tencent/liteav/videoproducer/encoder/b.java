package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class b implements Runnable {
    private final a a;

    private b(a aVar) {
        this.a = aVar;
    }

    public static Runnable a(a aVar) {
        return new b(aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0074, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r14 = this;
            com.tencent.liteav.videoproducer.encoder.a r0 = r14.a
            boolean r1 = com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig.isHWHevcEncodeAllowed()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto Ld
        La:
            r1 = 0
            goto L7f
        Ld:
            int r1 = com.tencent.liteav.base.system.LiteavSystemInfo.getSystemOSVersionInt()
            r4 = 21
            if (r1 >= r4) goto L16
            goto La
        L16:
            android.media.MediaCodecList r1 = new android.media.MediaCodecList
            r1.<init>(r2)
            android.media.MediaCodecInfo[] r1 = r1.getCodecInfos()
            int r4 = r1.length
            r5 = 0
        L21:
            if (r5 >= r4) goto L77
            r6 = r1[r5]
            boolean r7 = r6.isEncoder()
            if (r7 == 0) goto L74
            java.lang.String[] r7 = r6.getSupportedTypes()
            int r8 = r7.length
            r9 = 0
        L31:
            if (r9 >= r8) goto L74
            r10 = r7[r9]
            java.lang.String r11 = "video/hevc"
            boolean r11 = r10.contains(r11)
            if (r11 == 0) goto L71
            android.media.MediaCodecInfo$CodecCapabilities r7 = r6.getCapabilitiesForType(r10)
            if (r7 != 0) goto L44
            goto La
        L44:
            android.media.MediaCodecInfo$VideoCapabilities r7 = r7.getVideoCapabilities()
            if (r7 != 0) goto L4b
            goto La
        L4b:
            r8 = 1080(0x438, float:1.513E-42)
            r9 = 1920(0x780, float:2.69E-42)
            r11 = 4629137466983448576(0x403e000000000000, double:30.0)
            boolean r13 = r7.areSizeAndRateSupported(r8, r9, r11)
            if (r13 == 0) goto L74
            boolean r7 = r7.areSizeAndRateSupported(r9, r8, r11)
            if (r7 == 0) goto L74
            java.lang.String r1 = "EncodeAbilityProvider"
            java.lang.String r4 = "got hevc encoder:%s, type:%s"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = r6.getName()
            r5[r3] = r6
            r5[r2] = r10
            com.tencent.liteav.base.util.LiteavLog.i(r1, r4, r5)
            r1 = 1
            goto L7f
        L71:
            int r9 = r9 + 1
            goto L31
        L74:
            int r5 = r5 + 1
            goto L21
        L77:
            java.lang.String r1 = "EncodeAbilityProvider"
            java.lang.String r4 = "not got hevc encoder"
            com.tencent.liteav.base.util.LiteavLog.w(r1, r4)
            goto La
        L7f:
            com.tencent.liteav.base.storage.PersistStorage r4 = new com.tencent.liteav.base.storage.PersistStorage
            java.lang.String r5 = "com.liteav.storage.global"
            r4.<init>(r5)
            java.lang.String r5 = "Liteav.Video.android.local.encoder.enable.hw.hevc"
            r4.put(r5, r1)
            r4.commit()
            monitor-enter(r0)
            com.tencent.liteav.videoproducer.encoder.VideoEncoderDef$EncodeAbility r1 = r0.a     // Catch: java.lang.Throwable -> L9d
            boolean r4 = com.tencent.liteav.videoproducer.encoder.a.a()     // Catch: java.lang.Throwable -> L9d
            if (r4 == 0) goto L98
            goto L99
        L98:
            r2 = 0
        L99:
            r1.c = r2     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9d
            return
        L9d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9d
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.encoder.b.run():void");
    }
}

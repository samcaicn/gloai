package com.ss.bytertc.engine.e_;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RTCChannelState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private a a = a.CHANNEL_STATE_NONE;

    /* compiled from: RTCChannelState.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        CHANNEL_STATE_NONE,
        CHANNEL_STATE_JOIN_CHANNEL,
        CHANNEL_STATE_JOIN_CHANNEL_SUCCESS,
        CHANNEL_STATE_LEAVE_CHANNEL,
        CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public void a() {
        a(a.CHANNEL_STATE_JOIN_CHANNEL);
    }

    public void b() {
        a(a.CHANNEL_STATE_LEAVE_CHANNEL);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RTCChannelState.java */
    /* renamed from: com.ss.bytertc.engine.e_.e$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            a = iArr;
            try {
                iArr[a.CHANNEL_STATE_JOIN_CHANNEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.CHANNEL_STATE_JOIN_CHANNEL_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[a.CHANNEL_STATE_LEAVE_CHANNEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[a.CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private synchronized void a(a aVar) {
        int i = AnonymousClass1.a[aVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (this.a == a.CHANNEL_STATE_JOIN_CHANNEL) {
                    this.a = aVar;
                }
            } else if ((i == 3 || i == 4) && (this.a == a.CHANNEL_STATE_JOIN_CHANNEL || this.a == a.CHANNEL_STATE_JOIN_CHANNEL_SUCCESS)) {
                this.a = aVar;
            }
        } else if (this.a == a.CHANNEL_STATE_NONE || this.a == a.CHANNEL_STATE_LEAVE_CHANNEL || this.a == a.CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS) {
            this.a = aVar;
        }
    }

    public synchronized a c() {
        return this.a;
    }
}

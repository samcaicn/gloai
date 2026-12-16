package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.NumberInitializer;
import com.ss.avframework.livestreamv2.tinyjson.Serialized;

/* compiled from: KcpParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {

    @Serialized(name = "wnd_recv")
    public int a = Integer.MAX_VALUE;

    @Serialized(name = "wnd_send")
    public int b = Integer.MAX_VALUE;

    @Serialized(name = "mtu_size")
    public int c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "fast_ack")
    public int f811d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "bwinit")
    public int f812e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "bwmin")
    public int f813f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "window")
    public int f814g = Integer.MAX_VALUE;

    @Serialized(name = "probebw")
    public int h = Integer.MAX_VALUE;

    @Serialized(name = "preempt")
    public int i = Integer.MAX_VALUE;

    @Serialized(name = "jitter")
    public int j = Integer.MAX_VALUE;

    @Serialized(name = "timeout")
    public int k = Integer.MAX_VALUE;

    @Serialized(name = "retrans")
    public int l = Integer.MAX_VALUE;

    @Serialized(name = "report")
    public int m = Integer.MAX_VALUE;

    @Serialized(name = "lost")
    public double n = NumberInitializer.b;

    @Serialized(name = "fec")
    public int o = Integer.MAX_VALUE;

    @Serialized(name = "logmask")
    public int p = Integer.MAX_VALUE;
}

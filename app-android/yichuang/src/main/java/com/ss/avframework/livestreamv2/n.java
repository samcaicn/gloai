package com.ss.avframework.livestreamv2;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TransportSendStallStatics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class n {
    private long a = 0;
    private long b = 0;
    private long c = 0;

    /* renamed from: d, reason: collision with root package name */
    private long f872d = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f874f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f875g = 0;
    private int h = 0;
    private int i = 0;

    /* renamed from: e, reason: collision with root package name */
    private long f873e = 0;
    private int j = 0;

    public void a(n nVar) {
        if (nVar != null) {
            this.a += nVar.a;
            this.b += nVar.b;
            this.c += nVar.c;
            this.f872d += nVar.f872d;
            this.f874f += nVar.f874f;
            this.f875g += nVar.f875g;
            this.h += nVar.h;
            this.i += nVar.i;
            this.f873e += nVar.f873e;
            this.j += nVar.j;
        }
    }

    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("transport_send_audio_stall_time", this.c).put("transport_send_audio_stall_count", this.f874f).put("transport_send_video_stall_time", this.a).put("transport_send_video_stall_count", this.h).put("transport_pts_audio_stall_time", this.f872d).put("transport_pts_audio_stall_count", this.f875g).put("transport_pts_video_stall_time", this.b).put("transport_pts_video_stall_count", this.i).put("transport_reconnect_count", this.j).put("transport_reconnect_time", this.f873e);
        } catch (ArrayIndexOutOfBoundsException | JSONException unused) {
        }
    }

    public void a() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.f872d = 0L;
        this.f874f = 0;
        this.f875g = 0;
        this.h = 0;
        this.i = 0;
        this.f873e = 0L;
        this.j = 0;
    }
}

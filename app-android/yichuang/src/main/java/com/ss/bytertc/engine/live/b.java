package com.ss.bytertc.engine.live;

import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveTranscoding.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private String a;
    private String b = "";
    private int c = 0;

    /* renamed from: d, reason: collision with root package name */
    private d f1001d;

    /* renamed from: e, reason: collision with root package name */
    private C0046b f1002e;

    /* renamed from: f, reason: collision with root package name */
    private c f1003f;

    /* renamed from: g, reason: collision with root package name */
    private JSONObject f1004g;
    private String h;
    private String i;
    private JSONObject j;

    /* compiled from: LiveTranscoding.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        AAC_PROFILE_LC("LC"),
        AAC_PROFILE_MAIN("MAIN"),
        AAC_PROFILE_HEV1("HEv1"),
        AAC_PROFILE_HEV2("HEv2");


        /* renamed from: e, reason: collision with root package name */
        private String f1007e;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(String str) {
            this.f1007e = "LC";
            this.f1007e = str;
        }

        public String a() {
            return this.f1007e;
        }
    }

    /* compiled from: LiveTranscoding.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class d {
        private String a = "H264";
        private int b = 30;
        private int c = 60;

        /* renamed from: d, reason: collision with root package name */
        private boolean f1014d = true;

        /* renamed from: e, reason: collision with root package name */
        private int f1015e = 500000;

        /* renamed from: f, reason: collision with root package name */
        private int f1016f = MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL;

        /* renamed from: g, reason: collision with root package name */
        private int f1017g = MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK;

        public d a(String str) {
            this.a = str;
            return this;
        }

        public d a(int i) {
            this.b = i;
            return this;
        }

        public d b(int i) {
            this.c = i;
            return this;
        }

        public d a(boolean z) {
            this.f1014d = z;
            return this;
        }

        public d c(int i) {
            this.f1015e = i * 1000;
            return this;
        }

        public d d(int i) {
            this.f1016f = i;
            return this;
        }

        public d e(int i) {
            this.f1017g = i;
            return this;
        }
    }

    /* compiled from: LiveTranscoding.java */
    /* renamed from: com.ss.bytertc.engine.live.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0046b {
        private String a = "AAC";
        private int b = 16000;
        private int c = 44100;

        /* renamed from: d, reason: collision with root package name */
        private int f1008d = 1;

        /* renamed from: e, reason: collision with root package name */
        private String f1009e = a.AAC_PROFILE_LC.a();

        public C0046b a(String str) {
            this.a = str;
            return this;
        }

        public C0046b a(int i) {
            this.b = i * 1000;
            return this;
        }

        public C0046b b(int i) {
            this.c = i;
            return this;
        }

        public C0046b c(int i) {
            this.f1008d = i;
            return this;
        }

        public C0046b a(a aVar) {
            this.f1009e = aVar.a();
            return this;
        }
    }

    /* compiled from: LiveTranscoding.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class c {
        private C0047b[] a;
        private String b;
        private String c;

        /* compiled from: LiveTranscoding.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static class a {
            private ArrayList<C0047b> a;
            private String b = "";
            private String c = "#000000";

            public a a(C0047b c0047b) {
                if (this.a == null) {
                    this.a = new ArrayList<>();
                }
                this.a.add(c0047b);
                return this;
            }

            public a a(String str) {
                this.b = str;
                return this;
            }

            public a b(String str) {
                this.c = str;
                return this;
            }

            public c a() {
                c cVar = new c();
                ArrayList<C0047b> arrayList = this.a;
                if (arrayList != null) {
                    cVar.a = (C0047b[]) arrayList.toArray(new C0047b[arrayList.size()]);
                }
                cVar.b = this.b;
                cVar.c = this.c;
                return cVar;
            }
        }

        /* compiled from: LiveTranscoding.java */
        /* renamed from: com.ss.bytertc.engine.live.b$c$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static class C0047b {
            private String a;
            private String b;
            private double c;

            /* renamed from: d, reason: collision with root package name */
            private double f1010d;

            /* renamed from: e, reason: collision with root package name */
            private double f1011e;

            /* renamed from: f, reason: collision with root package name */
            private double f1012f;

            /* renamed from: g, reason: collision with root package name */
            private int f1013g;
            private double h;
            private int i;
            private int j;
            private boolean k = false;
            private boolean l = false;

            public C0047b a(String str) {
                this.a = str;
                return this;
            }

            public C0047b b(String str) {
                this.b = str;
                return this;
            }

            public C0047b a(int i) {
                this.f1013g = i;
                return this;
            }

            public C0047b a(double d2) {
                this.h = d2;
                return this;
            }

            public C0047b b(int i) {
                this.i = i;
                return this;
            }

            public C0047b c(int i) {
                this.j = i;
                return this;
            }

            public C0047b a(double d2, double d3) {
                this.c = d2;
                this.f1010d = d3;
                return this;
            }

            public C0047b b(double d2, double d3) {
                this.f1011e = d2;
                this.f1012f = d3;
                return this;
            }

            public C0047b a(boolean z) {
                this.k = z;
                return this;
            }
        }

        public String a() {
            return this.b;
        }

        public void a(String str) {
            this.b = str;
        }

        public String b() {
            return this.c;
        }

        public void b(String str) {
            this.c = str;
        }

        public String toString() {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Object jSONObject2 = new JSONObject();
            try {
                C0047b[] c0047bArr = this.a;
                if (c0047bArr != null) {
                    for (C0047b c0047b : c0047bArr) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("uid", c0047b.a);
                        jSONObject3.put("roomID", c0047b.b);
                        jSONObject3.put(TextureRenderKeys.KEY_IS_X, c0047b.c);
                        jSONObject3.put(TextureRenderKeys.KEY_IS_Y, c0047b.f1010d);
                        jSONObject3.put(DownloadFileUtils.MODE_WRITE, c0047b.f1011e);
                        jSONObject3.put("h", c0047b.f1012f);
                        jSONObject3.put("zorder", c0047b.f1013g);
                        jSONObject3.put(TextureRenderKeys.KEY_IS_ALPHA, c0047b.h);
                        jSONObject3.put("contentControl", c0047b.i);
                        jSONObject3.put("renderMode", c0047b.j);
                        jSONObject3.put("screen", c0047b.l);
                        jSONArray.put(jSONObject3);
                    }
                }
                jSONObject.put("canvas", jSONObject2);
                jSONObject.put("regions", jSONArray);
                jSONObject.put("app_data", this.b);
                return jSONObject.toString();
            } catch (JSONException e2) {
                com.ss.bytertc.engine.utils.c.a("LiveTranscoding", "create layout json message happen exception", e2);
                return null;
            }
        }
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.h = str;
    }

    public void c(String str) {
        this.b = str;
    }

    public void a(d dVar) {
        this.f1001d = dVar;
    }

    public void a(C0046b c0046b) {
        this.f1002e = c0046b;
    }

    public void a(c cVar) {
        this.f1003f = cVar;
    }

    public void a(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    public void a(int i) {
        this.c = i;
    }

    public d a() {
        return this.f1001d;
    }

    public C0046b b() {
        return this.f1002e;
    }

    public c c() {
        return this.f1003f;
    }

    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        try {
            jSONObject.put("codec", this.f1001d.a);
            jSONObject.put("fps", this.f1001d.b);
            jSONObject.put("gop", this.f1001d.c);
            jSONObject.put("lowLatency", this.f1001d.f1014d);
            jSONObject.put("bitRate", this.f1001d.f1015e);
            jSONObject.put("width", this.f1001d.f1016f);
            jSONObject.put("height", this.f1001d.f1017g);
            jSONObject2.put("codec", this.f1002e.a);
            jSONObject2.put("bitRate", this.f1002e.b);
            jSONObject2.put("sampleRate", this.f1002e.c);
            jSONObject2.put("channels", this.f1002e.f1008d);
            jSONObject2.put("profile", this.f1002e.f1009e);
            jSONObject4.put("bgnd", this.f1003f.c);
            if (this.f1003f.a != null) {
                c.C0047b[] c0047bArr = this.f1003f.a;
                int i = 0;
                for (int length = c0047bArr.length; i < length; length = length) {
                    c.C0047b c0047b = c0047bArr[i];
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("uid", c0047b.a);
                    jSONObject8.put("roomID", c0047b.b);
                    jSONObject8.put(TextureRenderKeys.KEY_IS_X, c0047b.c);
                    jSONObject8.put(TextureRenderKeys.KEY_IS_Y, c0047b.f1010d);
                    jSONObject8.put(DownloadFileUtils.MODE_WRITE, c0047b.f1011e);
                    jSONObject8.put("h", c0047b.f1012f);
                    jSONObject8.put("zorder", c0047b.f1013g);
                    jSONObject8.put(TextureRenderKeys.KEY_IS_ALPHA, c0047b.h);
                    jSONObject8.put("contentControl", c0047b.i);
                    jSONObject8.put("renderMode", c0047b.j);
                    jSONObject8.put("local_user", c0047b.k);
                    jSONObject8.put("screen", c0047b.l);
                    jSONArray.put(jSONObject8);
                    i++;
                    jSONObject = jSONObject;
                    c0047bArr = c0047bArr;
                }
            }
            jSONObject3.put("canvas", jSONObject4);
            jSONObject3.put("regions", jSONArray);
            jSONObject3.put("app_data", this.f1003f.b);
            jSONObject5.put("url", this.a);
            jSONObject6.put("transcode", jSONObject5);
            jSONObject6.put(MediaFormat.KEY_VIDEO, jSONObject);
            jSONObject6.put(MediaFormat.KEY_AUDIO, jSONObject2);
            jSONObject6.put("layout", jSONObject3);
            jSONObject6.put("advancedConfig", this.f1004g);
            Object obj = this.j;
            if (obj != null) {
                jSONObject6.put("authInfo", obj);
            }
            jSONObject7.put("mixingType", this.c);
            jSONObject7.put(DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "transcode");
            jSONObject7.put("roomId", this.h);
            jSONObject7.put("userId", this.i);
            jSONObject7.put(TextureRenderKeys.KEY_IS_ACTION, this.b);
            jSONObject7.put("transcodeMeta", jSONObject6);
            return jSONObject7;
        } catch (JSONException e2) {
            com.ss.bytertc.engine.utils.c.a("LiveTranscoding", "get json message happen exception", e2);
            return null;
        }
    }

    public static b e() {
        d dVar = new d();
        dVar.a("H264").a(30).b(60).c(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MDL_PROTOCOL_HANDLE).e(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK).d(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL).a(true);
        C0046b c0046b = new C0046b();
        c0046b.a("AAC").b(44100).c(1).a(16).a(a.AAC_PROFILE_LC);
        c.a aVar = new c.a();
        aVar.b("#000000").a("");
        b bVar = new b();
        bVar.a(c0046b);
        bVar.a(dVar);
        bVar.a(aVar.a());
        bVar.a((String) null);
        return bVar;
    }
}

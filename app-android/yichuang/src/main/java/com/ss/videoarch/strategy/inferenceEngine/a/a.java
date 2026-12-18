package com.ss.videoarch.strategy.inferenceEngine.a;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.strategy.b_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DynamicSRPredictEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private com.ss.videoarch.strategy.a b;
    private TextureRenderManager p;
    private int c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f1349d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f1350e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f1351f = 0;
    public Handler a = null;

    /* renamed from: g, reason: collision with root package name */
    private List<Integer> f1352g = new ArrayList();
    private int h = 5000;
    private int i = 1280;
    private int j = MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PREDICT_VIDEO_BITRATE;
    private int k = 0;
    private int l = 0;
    private boolean m = false;
    private final f n = new f();
    private List<VideoSurface> o = new CopyOnWriteArrayList();
    private int q = -1;
    private int r = -1;
    private double s = -1.0d;
    private double t = -1.0d;
    private long u = -1;
    private long v = -1;
    private long w = -1;
    private long x = -1;
    private int y = -1;
    private int z = -1;
    private double A = -1.0d;
    private double B = -1.0d;
    private long C = -1;
    private int D = -1;
    private int E = -1;
    private int F = 0;
    private int G = 0;
    private int H = 0;
    private List<Integer> I = new ArrayList();
    private int J = -1;

    public void a(com.ss.videoarch.strategy.a aVar) {
        com.ss.videoarch.strategy.a aVar2 = (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return;
        }
        this.b = aVar2;
        String str = (String) ZeusTransformUtils.preCheckCast(aVar2.a("SCREEN_RESOLTION", "{}"), String.class, "com.byted.broadcast.lite");
        Log.d("DynamicSRPredictEngine", "screenInfo: " + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.q = jSONObject.optInt("width");
                this.r = jSONObject.optInt("height");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        this.f1349d = ((Integer) ZeusTransformUtils.preCheckCast(this.b.a("live_stream_strategy_enable_sr_asyncinit", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f1350e = ((Integer) ZeusTransformUtils.preCheckCast(this.b.a("live_stream_strategy_enable_dynamic_sr", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        String str2 = (String) ZeusTransformUtils.preCheckCast(this.b.a("live_stream_strategy_sr_config", "{}"), String.class, "com.byted.broadcast.lite");
        Log.d("DynamicSRPredictEngine", "enable sr async init: " + this.f1349d + ", enable dynamic sr: " + this.f1350e + ", srConfig: " + str2);
        try {
            if (!TextUtils.isEmpty(str2)) {
                a(new JSONObject(str2));
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        if (this.f1349d == 1) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(this.b.a("live_stream_strategy_sr_kernal_bin_path", SchedulerSupport.NONE), String.class, "com.byted.broadcast.lite");
            Log.d("DynamicSRPredictEngine", "sr kernal bin path: " + str3);
            this.p = TextureRenderManager.getManager();
            a(this.k, str3, this.i, this.j, this.l);
        }
        this.m = true;
    }

    public void a(com.ss.videoarch.strategy.b_.a_.a aVar) {
        JSONObject jSONObject;
        if (aVar == null || (jSONObject = aVar.a) == null) {
            return;
        }
        try {
            if (jSONObject.has("BatchSettingsParams")) {
                String optString = jSONObject.optJSONObject("BatchSettingsParams").optJSONObject("live_stream_strategy_engine").optString("2");
                if (optString != null && optString.startsWith("\ufeff")) {
                    optString = optString.substring(1);
                }
                JSONObject optJSONObject = new JSONObject(optString).optJSONObject("SRConfig");
                if (optJSONObject != null) {
                    a(optJSONObject);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(boolean z) {
        if (this.J == 0 && z && this.D != 0 && !this.o.isEmpty()) {
            Iterator<VideoSurface> it = this.o.iterator();
            while (it.hasNext()) {
                VideoSurface videoSurface = (VideoSurface) ZeusTransformUtils.preCheckCast(it.next(), VideoSurface.class, "com.byted.broadcast.lite");
                if (videoSurface != null) {
                    Log.d("DynamicSRPredictEngine", "recover open sr mode");
                    videoSurface.setSuperResolutionMode(1);
                }
            }
        }
        this.J = z ? 1 : 0;
    }

    public void a(JSONObject jSONObject) {
        JSONArray optJSONArray;
        Log.d("DynamicSRPredictEngine", "parse dynamic sr config json: " + jSONObject);
        try {
            if (jSONObject.has("EnableSRAsyncInit")) {
                this.f1349d = jSONObject.optInt("EnableSRAsyncInit", 0);
            }
            if (this.f1349d == 1) {
                this.i = jSONObject.optInt("MaxTextureWidth", 1280);
                this.j = jSONObject.optInt("MaxTextureHeight", MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PREDICT_VIDEO_BITRATE);
                this.k = jSONObject.optInt("MaxAlgorithumType", 0);
                this.l = jSONObject.optInt("OpenMaliSync", 1);
            }
            if (jSONObject.has("EnableDynamicSRPredict")) {
                this.f1350e = jSONObject.optInt("EnableDynamicSRPredict", 0);
            }
            if (this.f1350e == 1) {
                this.c = jSONObject.optInt("EnableSRPredictAlgorithum", 0);
                this.s = jSONObject.optDouble("HighCpuRate", -1.0d);
                this.t = jSONObject.optDouble("LowCpuRate", -1.0d);
                this.u = jSONObject.optLong("HighAvaliableMem", -1L);
                this.v = jSONObject.optLong("LowAvaliableMem", -1L);
                this.w = jSONObject.optLong("HighTotalMem", -1L);
                this.x = jSONObject.optLong("LowTotalMem", -1L);
                this.y = jSONObject.optInt("HighBatteryLevel", -1);
                this.z = jSONObject.optInt("LowBatteryLevel", -1);
                this.A = jSONObject.optDouble("HighTemperature", -1.0d);
                this.B = jSONObject.optDouble("LowTemperature", -1.0d);
                if (jSONObject.has("PredictTimeList") && (optJSONArray = jSONObject.optJSONArray("PredictTimeList")) != null) {
                    if (!this.f1352g.isEmpty()) {
                        this.f1352g.clear();
                    }
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        this.f1352g.add(Integer.valueOf(optJSONArray.getInt(i)));
                    }
                }
                this.h = jSONObject.optInt("PredictMinInterval", 5000);
            }
            this.f1351f = jSONObject.optInt("ScreenResControl", 0);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void a(final int i, final String str, final int i2, final int i3, final int i4) {
        if (this.p == null) {
            Log.e("DynamicSRPredictEngine", "couldn't get rendererManager");
            return;
        }
        final EffectConfig effectConfig = new EffectConfig();
        effectConfig.setOpenSR(true);
        if (this.p.isEffectAvailable(effectConfig, 1)) {
            return;
        }
        this.n.a(new Runnable() { // from class: com.ss.videoarch.strategy.inferenceEngine.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                Bundle bundle = new Bundle();
                bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 5);
                bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
                bundle.putInt(TextureRenderKeys.KEY_SR_ALG_TYPE, i);
                bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_WIDTH, i2);
                bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_HEIGHT, i3);
                bundle.putString(TextureRenderKeys.KEY_KERNEL_BIN_PATH, str);
                bundle.putString(TextureRenderKeys.KEY_OCL_MODLE_NAME, "test");
                bundle.putString(TextureRenderKeys.KEY_DSP_MODLE_NAME, "test");
                bundle.putBoolean(TextureRenderKeys.KEY_SR_IS_MALI_SYNC, i4 == 1);
                VideoSurface genAvaiableSurface = a.this.p.genAvaiableSurface(effectConfig, 1);
                if (genAvaiableSurface != null) {
                    Log.d("DynamicSRPredictEngine", "init sr in strategy sdk");
                    genAvaiableSurface.setEffect(bundle);
                }
            }
        });
    }

    public void b(JSONObject jSONObject) {
        if (!this.m || this.f1350e == 0 || jSONObject == null) {
            return;
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.removeMessages(1025);
        }
        Object opt = jSONObject.opt("textureSurface");
        if (opt == null || !ZeusTransformUtils.instanceOf(opt, VideoSurface.class)) {
            return;
        }
        this.o.remove((VideoSurface) ZeusTransformUtils.preCheckCast(opt, VideoSurface.class, "com.byted.broadcast.lite"));
    }

    public void c(JSONObject jSONObject) {
        Log.d("DynamicSRPredictEngine", "enter triggerSRPredict, sessionInfo: " + jSONObject);
        if (this.f1350e == 0 || jSONObject == null || !this.m) {
            return;
        }
        this.E = this.D;
        this.I.clear();
        Handler handler = this.a;
        if (handler != null) {
            handler.removeMessages(1025);
        }
        Object opt = jSONObject.opt("textureSurface");
        if (opt != null && ZeusTransformUtils.instanceOf(opt, VideoSurface.class)) {
            this.o.add((VideoSurface) ZeusTransformUtils.preCheckCast(opt, VideoSurface.class, "com.byted.broadcast.lite"));
        }
        this.G = this.k;
        if (this.f1351f == 1) {
            if (this.q <= 0 || this.r <= 0) {
                String str = (String) ZeusTransformUtils.preCheckCast(this.b.a("SCREEN_RESOLTION", "{}"), String.class, "com.byted.broadcast.lite");
                Log.d("DynamicSRPredictEngine", "screenInfo: " + str);
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str);
                        this.q = jSONObject2.optInt("width");
                        this.r = jSONObject2.optInt("height");
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            if (this.q > 0 && this.r > 0) {
                int optInt = jSONObject.optInt("width");
                int optInt2 = jSONObject.optInt("height");
                if (optInt > 0 && optInt2 > 0) {
                    int i = this.k;
                    if (i == 0) {
                        if (optInt * 2 > this.q || optInt2 * 2 > this.r) {
                            this.D = 0;
                            Log.d("DynamicSRPredictEngine", "screen resolution not support open sr, close sr");
                            return;
                        }
                    } else if (i == 4 && ((optInt * 3) / 2 > this.q || (optInt2 * 3) / 2 > this.r)) {
                        this.D = 0;
                        Log.d("DynamicSRPredictEngine", "screen resolution not support open 1.5x, close sr");
                        return;
                    }
                }
            }
        }
        this.I.addAll(this.f1352g);
        if (!this.I.isEmpty()) {
            this.H = ((Integer) ZeusTransformUtils.preCheckCast(this.I.get(0), Integer.class, "com.byted.broadcast.lite")).intValue();
            this.I.remove(0);
        }
        Handler handler2 = this.a;
        if (handler2 != null) {
            if (this.H > 0) {
                this.D = 0;
            }
            handler2.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.inferenceEngine.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.b(true);
                }
            }, this.H * 1000);
        }
    }

    public void a(Handler handler) {
        this.a = handler;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enable_sr", this.D);
            jSONObject.put("sr_type", this.F);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public void b(boolean z) {
        c(z);
        if (this.I.isEmpty()) {
            return;
        }
        this.a.sendEmptyMessageDelayed(1025, ((Integer) ZeusTransformUtils.preCheckCast(this.I.get(0), Integer.class, "com.byted.broadcast.lite")).intValue() * 1000);
        this.I.remove(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a3, code lost:
    
        if (r18 < r26.s) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0150 A[Catch: JSONException -> 0x037d, TryCatch #0 {JSONException -> 0x037d, blocks: (B:31:0x00ba, B:33:0x00ce, B:35:0x00d9, B:36:0x00e0, B:38:0x00e6, B:39:0x00f2, B:41:0x0100, B:43:0x010b, B:44:0x0112, B:46:0x0118, B:47:0x0126, B:49:0x0132, B:51:0x013d, B:52:0x0144, B:54:0x0150, B:56:0x015b, B:62:0x0302, B:64:0x0336, B:65:0x033c, B:67:0x0342, B:74:0x0354, B:70:0x035e, B:77:0x0368, B:86:0x017d, B:88:0x0184, B:92:0x018c, B:97:0x019f, B:100:0x01c6, B:102:0x01d6, B:104:0x01dc, B:108:0x01e6, B:110:0x01ec, B:112:0x01f0, B:114:0x029f, B:116:0x02a7, B:117:0x02ad, B:119:0x02b3, B:122:0x02c6, B:125:0x02d1, B:128:0x02e1, B:133:0x01d0, B:135:0x01a5, B:137:0x01ab, B:141:0x01b5, B:143:0x01bb, B:145:0x01bf, B:151:0x0200, B:153:0x0210, B:155:0x0216, B:159:0x0220, B:161:0x0226, B:163:0x022a, B:166:0x020a, B:168:0x022e, B:172:0x023a, B:174:0x024a, B:176:0x0250, B:180:0x025a, B:182:0x0260, B:184:0x0264, B:187:0x0244, B:193:0x0270, B:195:0x0280, B:197:0x0286, B:201:0x0290, B:203:0x0296, B:205:0x029a, B:208:0x027a), top: B:30:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0336 A[Catch: JSONException -> 0x037d, TryCatch #0 {JSONException -> 0x037d, blocks: (B:31:0x00ba, B:33:0x00ce, B:35:0x00d9, B:36:0x00e0, B:38:0x00e6, B:39:0x00f2, B:41:0x0100, B:43:0x010b, B:44:0x0112, B:46:0x0118, B:47:0x0126, B:49:0x0132, B:51:0x013d, B:52:0x0144, B:54:0x0150, B:56:0x015b, B:62:0x0302, B:64:0x0336, B:65:0x033c, B:67:0x0342, B:74:0x0354, B:70:0x035e, B:77:0x0368, B:86:0x017d, B:88:0x0184, B:92:0x018c, B:97:0x019f, B:100:0x01c6, B:102:0x01d6, B:104:0x01dc, B:108:0x01e6, B:110:0x01ec, B:112:0x01f0, B:114:0x029f, B:116:0x02a7, B:117:0x02ad, B:119:0x02b3, B:122:0x02c6, B:125:0x02d1, B:128:0x02e1, B:133:0x01d0, B:135:0x01a5, B:137:0x01ab, B:141:0x01b5, B:143:0x01bb, B:145:0x01bf, B:151:0x0200, B:153:0x0210, B:155:0x0216, B:159:0x0220, B:161:0x0226, B:163:0x022a, B:166:0x020a, B:168:0x022e, B:172:0x023a, B:174:0x024a, B:176:0x0250, B:180:0x025a, B:182:0x0260, B:184:0x0264, B:187:0x0244, B:193:0x0270, B:195:0x0280, B:197:0x0286, B:201:0x0290, B:203:0x0296, B:205:0x029a, B:208:0x027a), top: B:30:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(boolean r27) {
        /*
            Method dump skipped, instructions count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.inferenceEngine.a.a.c(boolean):void");
    }
}

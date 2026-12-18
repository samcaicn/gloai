package com.lansosdk.svga;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.util.Log;
import com.lansosdk.svga.SVGAParser;
import com.lansosdk.svga.proto.AudioEntity;
import com.lansosdk.svga.proto.MovieEntity;
import com.lansosdk.svga.proto.MovieParams;
import com.lansosdk.svga.proto.SpriteEntity;
import com.meicam.sdk.NvsStreamingContext;
import glide.q_.b.c;
import glide.q_.b.d;
import glide.q_.b.h.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Ref;
import l.h;
import l.i.i;
import l.i.j;
import l.i.q;
import l.m.b.f;
import l.n.e;
import l.p.l;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoEntity.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SVGAVideoEntity {
    public final String a;
    public boolean b;
    public MovieEntity c;
    public c d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f2f;
    public List<g> g;
    public SoundPool h;
    public d.a i;
    public HashMap<String, Bitmap> j;
    public File k;
    public int l;
    public int m;
    public SVGAParser.d n;
    public l.m.a.a<h> o;

    /* compiled from: SVGAVideoEntity.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a implements d.a {
        public final /* synthetic */ l.m.a.a a;

        public a(SVGAVideoEntity sVGAVideoEntity, Ref.IntRef intRef, MovieEntity movieEntity, l.m.a.a aVar) {
            this.a = aVar;
        }
    }

    /* compiled from: SVGAVideoEntity.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b implements SoundPool.OnLoadCompleteListener {
        public final /* synthetic */ Ref.IntRef a;
        public final /* synthetic */ MovieEntity b;
        public final /* synthetic */ l.m.a.a c;

        public b(Ref.IntRef intRef, MovieEntity movieEntity, l.m.a.a aVar) {
            this.a = intRef;
            this.b = movieEntity;
            this.c = aVar;
        }

        @Override // android.media.SoundPool.OnLoadCompleteListener
        public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
            glide.q_.b.j.f.c_.a.e("SVGAParser", "pool_complete");
            Ref.IntRef intRef = this.a;
            int i3 = intRef.element + 1;
            intRef.element = i3;
            List<AudioEntity> list = this.b.audios;
            glide.b(list, "entity.audios");
            if (i3 >= list.size()) {
                this.c.invoke();
            }
        }
    }

    public SVGAVideoEntity(JSONObject jSONObject, File file, int i, int i2) {
        glide.f(jSONObject, "json");
        glide.f(file, "cacheDir");
        this.a = "SVGAVideoEntity";
        this.b = true;
        this.d = new c(0.0d, 0.0d, 0.0d, 0.0d);
        this.e = 15;
        this.g = i.d();
        i.d();
        this.j = new HashMap<>();
        this.m = i;
        this.l = i2;
        this.k = file;
        JSONObject optJSONObject = jSONObject.optJSONObject("movie");
        if (optJSONObject != null) {
            v(optJSONObject);
            try {
                q(jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
            t(jSONObject);
        }
    }

    public static final /* synthetic */ l.m.a.a a(SVGAVideoEntity sVGAVideoEntity) {
        l.m.a.a<h> aVar = sVGAVideoEntity.o;
        if (aVar != null) {
            return aVar;
        }
        glide.n("mCallback");
        throw null;
    }

    public final Bitmap b(String str) {
        return glide.q_.b.f.d_.a.a(str, this.m, this.l);
    }

    public final Bitmap c(byte[] bArr, String str) {
        Bitmap a2 = glide.q_.b.f.b_.a.a(bArr, this.m, this.l);
        return a2 != null ? a2 : b(str);
    }

    public final glide.q_.b.h.a d(AudioEntity audioEntity, HashMap<String, File> hashMap) {
        glide.q_.b.h.a aVar = new glide.q_.b.h.a(audioEntity);
        Integer num = audioEntity.startTime;
        double intValue = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.totalTime;
        double intValue2 = num2 != null ? num2.intValue() : 0;
        if (((int) intValue2) == 0) {
            return aVar;
        }
        SVGAParser.d dVar = this.n;
        if (dVar != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Map.Entry<String, File>> it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            dVar.a(arrayList);
            l.m.a.a<h> aVar2 = this.o;
            if (aVar2 != null) {
                aVar2.invoke();
                return aVar;
            }
            glide.n("mCallback");
            throw null;
        }
        File file = hashMap.get(audioEntity.audioKey);
        if (file != null) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                double available = fileInputStream.available();
                long j = (long) ((intValue / intValue2) * available);
                d dVar2 = d.d;
                if (dVar2.b()) {
                    Log.e("SVGA", "SVGASoundManager is not init");
                    aVar.b(Integer.valueOf(dVar2.c(this.i, fileInputStream.getFD(), j, (long) available, 1)));
                    h hVar = h.a;
                } else {
                    Log.e("SVGA", "SVGASoundManager is yet init");
                    SoundPool soundPool = this.h;
                    aVar.b(soundPool != null ? Integer.valueOf(soundPool.load(fileInputStream.getFD(), j, (long) available, 1)) : null);
                    Log.e("SVGA", "item.soundID:" + aVar.a());
                    SoundPool soundPool2 = this.h;
                    if (soundPool2 != null) {
                        Integer a2 = aVar.a();
                        if (a2 == null) {
                            glide.k();
                            throw null;
                        }
                        soundPool2.play(a2.intValue(), 1.0f, 1.0f, 1, 0, 1.0f);
                    }
                }
                l.l.a.a(fileInputStream, (Throwable) null);
            } finally {
            }
        }
        return aVar;
    }

    public final File e(File file, byte[] bArr) {
        file.createNewFile();
        new FileOutputStream(file).write(bArr);
        return file;
    }

    public final HashMap<String, File> f(MovieEntity movieEntity) {
        HashMap<String, byte[]> g = g(movieEntity);
        HashMap<String, File> hashMap = new HashMap<>();
        if (g.size() > 0) {
            for (Map.Entry<String, byte[]> entry : g.entrySet()) {
                File a2 = SVGACache.c.a(entry.getKey());
                String key = entry.getKey();
                File file = a2.exists() ? a2 : null;
                if (file != null) {
                    a2 = file;
                } else {
                    e(a2, entry.getValue());
                }
                hashMap.put(key, a2);
            }
        }
        return hashMap;
    }

    public final HashMap<String, byte[]> g(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        HashMap<String, byte[]> hashMap = new HashMap<>();
        Map<String, ByteString> map = movieEntity.images;
        if (map != null && (entrySet = map.entrySet()) != null) {
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                glide.b(byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List l = l.i.f.l(byteArray, new l.n.c(0, 3));
                    if (((Number) l.get(0)).byteValue() == 73 && ((Number) l.get(1)).byteValue() == 68 && ((Number) l.get(2)).byteValue() == 51) {
                        glide.b(str, "imageKey");
                        hashMap.put(str, byteArray);
                    } else if (((Number) l.get(0)).byteValue() == -1 && ((Number) l.get(1)).byteValue() == -5 && ((Number) l.get(2)).byteValue() == -108) {
                        glide.b(str, "imageKey");
                        hashMap.put(str, byteArray);
                    }
                }
            }
        }
        return hashMap;
    }

    public final String h(String str, String str2) {
        String str3 = this.k.getAbsolutePath() + "/" + str;
        String str4 = str3 + ".png";
        String str5 = this.k.getAbsolutePath() + "/" + str2 + ".png";
        return new File(str3).exists() ? str3 : new File(str4).exists() ? str4 : new File(str5).exists() ? str5 : "";
    }

    public final SoundPool i(MovieEntity movieEntity) {
        SoundPool soundPool;
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                SoundPool.Builder audioAttributes = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build());
                List<AudioEntity> list = movieEntity.audios;
                glide.b(list, "entity.audios");
                soundPool = audioAttributes.setMaxStreams(e.b(12, list.size())).build();
            } else {
                List<AudioEntity> list2 = movieEntity.audios;
                glide.b(list2, "entity.audios");
                soundPool = new SoundPool(e.b(12, list2.size()), 3, 0);
            }
            return soundPool;
        } catch (Exception e) {
            glide.q_.b.j.f.c_.a.d(this.a, e);
            return null;
        }
    }

    public final boolean j() {
        return this.b;
    }

    public final int k() {
        return this.e;
    }

    public final int l() {
        return this.f2f;
    }

    public final HashMap<String, Bitmap> m() {
        return this.j;
    }

    public final List<g> n() {
        return this.g;
    }

    public final c o() {
        return this.d;
    }

    public final void p(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        Map<String, ByteString> map = movieEntity.images;
        if (map == null || (entrySet = map.entrySet()) == null) {
            return;
        }
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
            glide.b(byteArray, "byteArray");
            if (byteArray.length >= 4) {
                List l = l.i.f.l(byteArray, new l.n.c(0, 3));
                if (((Number) l.get(0)).byteValue() != 73 || ((Number) l.get(1)).byteValue() != 68 || ((Number) l.get(2)).byteValue() != 51) {
                    String utf8 = ((ByteString) entry.getValue()).utf8();
                    glide.b(utf8, "entry.value.utf8()");
                    Object key = entry.getKey();
                    glide.b(key, "entry.key");
                    Bitmap c = c(byteArray, h(utf8, (String) key));
                    if (c != null) {
                        AbstractMap abstractMap = this.j;
                        Object key2 = entry.getKey();
                        glide.b(key2, "entry.key");
                        abstractMap.put(key2, c);
                    }
                }
            }
        }
    }

    public final void q(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("images");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            glide.b(keys, "imgJson.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                String obj = optJSONObject.get(next).toString();
                glide.b(next, "imgKey");
                String h = h(obj, next);
                if (h.length() == 0) {
                    return;
                }
                String g = l.g(next, ".matte", "", false, 4, (Object) null);
                Bitmap b2 = b(h);
                if (b2 != null) {
                    this.j.put(g, b2);
                }
            }
        }
    }

    public final void r(l.m.a.a<h> aVar, SVGAParser.d dVar) {
        glide.f(aVar, "callback");
        this.o = aVar;
        this.n = dVar;
        MovieEntity movieEntity = this.c;
        if (movieEntity == null) {
            if (aVar != null) {
                aVar.invoke();
                return;
            } else {
                glide.n("mCallback");
                throw null;
            }
        }
        if (movieEntity != null) {
            u(movieEntity, new l.m.a.a<h>() { // from class: com.lansosdk.svga.SVGAVideoEntity$prepare$1
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m1invoke();
                    return h.a;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m1invoke() {
                    SVGAVideoEntity.a(SVGAVideoEntity.this).invoke();
                }
            });
        } else {
            glide.k();
            throw null;
        }
    }

    public final void s(MovieEntity movieEntity) {
        List<g> d;
        List<SpriteEntity> list = movieEntity.sprites;
        if (list != null) {
            d = new ArrayList<>(j.h(list, 10));
            for (SpriteEntity spriteEntity : list) {
                glide.b(spriteEntity, "it");
                d.add(new g(spriteEntity));
            }
        } else {
            d = i.d();
        }
        this.g = d;
    }

    public final void t(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sprites");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new g(optJSONObject));
                }
            }
        }
        this.g = q.r(arrayList);
    }

    public final void u(MovieEntity movieEntity, l.m.a.a<h> aVar) {
        List<AudioEntity> list = movieEntity.audios;
        if (list != null && !list.isEmpty()) {
            x(movieEntity, aVar);
            HashMap<String, File> f2 = f(movieEntity);
            if (f2.size() == 0) {
                aVar.invoke();
                return;
            }
            List<AudioEntity> list2 = movieEntity.audios;
            ArrayList arrayList = new ArrayList(j.h(list2, 10));
            for (AudioEntity audioEntity : list2) {
                glide.b(audioEntity, "audio");
                arrayList.add(d(audioEntity, f2));
            }
            return;
        }
        aVar.invoke();
    }

    public final void v(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("viewBox");
        if (optJSONObject != null) {
            this.d = new c(0.0d, 0.0d, optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        this.e = jSONObject.optInt(NvsStreamingContext.COMPILE_FPS, 20);
        this.f2f = jSONObject.optInt("frames", 0);
    }

    public final void w(MovieParams movieParams) {
        Float f2 = movieParams.viewBoxWidth;
        this.d = new c(0.0d, 0.0d, f2 != null ? f2.floatValue() : 0.0f, movieParams.viewBoxHeight != null ? r0.floatValue() : 0.0f);
        Integer num = movieParams.fps;
        this.e = num != null ? num.intValue() : 20;
        Integer num2 = movieParams.frames;
        this.f2f = num2 != null ? num2.intValue() : 0;
    }

    public final void x(MovieEntity movieEntity, l.m.a.a<h> aVar) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        if (d.d.b()) {
            this.i = new a(this, intRef, movieEntity, aVar);
            return;
        }
        this.h = i(movieEntity);
        glide.q_.b.j.f.c_.a.e("SVGAParser", "pool_start");
        SoundPool soundPool = this.h;
        if (soundPool != null) {
            soundPool.setOnLoadCompleteListener(new b(intRef, movieEntity, aVar));
        }
    }

    public SVGAVideoEntity(MovieEntity movieEntity, File file, int i, int i2) {
        glide.f(movieEntity, "entity");
        glide.f(file, "cacheDir");
        this.a = "SVGAVideoEntity";
        this.b = true;
        this.d = new c(0.0d, 0.0d, 0.0d, 0.0d);
        this.e = 15;
        this.g = i.d();
        i.d();
        this.j = new HashMap<>();
        this.m = i;
        this.l = i2;
        this.k = file;
        this.c = movieEntity;
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            w(movieParams);
        }
        try {
            p(movieEntity);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        s(movieEntity);
    }
}

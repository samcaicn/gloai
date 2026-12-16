package com.ss.ugc.effectplatform.util;

import android.util.SparseArray;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

/* compiled from: GPUUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u00014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010+\u001a\u00020\u0011H\u0002J\u0018\u0010,\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010-\u001a\u00020\nH\u0002J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\nH\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\nJ\u0018\u0010/\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010-\u001a\u00020\nH\u0002J\u000e\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u000202J\u0018\u00103\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010-\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u0011\u0010\u0018\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000fR\u0011\u0010\u001c\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\fR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n #*\u0004\u0018\u00010\"0\"X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020 0%j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020 `&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b(\u0010\fR\u0011\u0010)\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b*\u0010\f¨\u00065"}, d2 = {"Lcom/ss/ugc/effectplatform/util/GPUUtils;", "", "()V", "DEVICEINFO_UNKNOWN", "", "alusOrThroughput", "", "getAlusOrThroughput", "()D", "glExtension", "", "getGlExtension", "()Ljava/lang/String;", "glVer", "getGlVer", "()I", "gpuInfo", "Lcom/ss/ugc/effectplatform/util/GPUUtils$GPUInfo;", "getGpuInfo", "()Lcom/ss/ugc/effectplatform/util/GPUUtils$GPUInfo;", "gpuInfo$delegate", "Lkotlin/Lazy;", "gpuInfoStr", "getGpuInfoStr", "maxFreq", "getMaxFreq", "minFreq", "getMinFreq", "renderer", "getRenderer", "sAdrenoGpuFreqMap", "Landroid/util/SparseArray;", "", "sAdrenoSerialPattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "sMaliGpuFreqMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "vendor", "getVendor", "version", "getVersion", "generateGPUInfo", "getAdrenoGpuFreq", DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "getAdrenoSerial", "getGpuMHz", "getGpuOpenGlVersion", "context", "Landroid/content/Context;", "getMaliGpuFreq", "GPUInfo", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class GPUUtils {
    public static final GPUUtils a = new GPUUtils();
    private static final HashMap<String, float[]> b;
    private static final SparseArray<float[]> c;

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f1195d;

    /* renamed from: e, reason: collision with root package name */
    private static final Lazy f1196e;

    private final a e() {
        return (a) ZeusTransformUtils.preCheckCast(f1196e.a(), a.class, "com.byted.broadcast.lite");
    }

    static {
        HashMap<String, float[]> hashMap = new HashMap<>();
        b = hashMap;
        SparseArray<float[]> sparseArray = new SparseArray<>();
        c = sparseArray;
        f1195d = Pattern.compile("\\d+$");
        f1196e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-g72", new float[]{850.0f, 850.0f, 27.2f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-g71", new float[]{850.0f, 850.0f, 27.2f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t880", new float[]{850.0f, 850.0f, 13.6f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t860", new float[]{650.0f, 650.0f, 10.4f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t760", new float[]{650.0f, 650.0f, 10.4f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-g51", new float[]{650.0f, 650.0f, 3.9f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t830", new float[]{650.0f, 650.0f, 2.6f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t820", new float[]{650.0f, 650.0f, 2.6f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t720", new float[]{650.0f, 650.0f, 5.2f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t470", new float[]{250.0f, 650.0f, 0.65f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t450", new float[]{270.0f, 650.0f, 5.2f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-t400", new float[]{210.0f, 500.0f, 2.0f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-400 mp", new float[]{210.0f, 500.0f, 2.0f});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("mali-450 mp", new float[]{210.0f, 500.0f, 2.6f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE, new float[]{200.0f, 245.0f, 8.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CHECK_INFO, new float[]{245.0f, 294.0f, 16.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_ID, new float[]{225.0f, 245.0f, 16.0f});
        sparseArray.put(220, new float[]{266.0f, 266.0f, 32.0f});
        sparseArray.put(225, new float[]{400.0f, 400.0f, 32.0f});
        sparseArray.put(302, new float[]{400.0f, 400.0f, 24.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_THRESHOLD, new float[]{400.0f, 400.0f, 24.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_RATIO, new float[]{400.0f, 450.0f, 24.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY, new float[]{400.0f, 400.0f, 24.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_STARTED_TIME, new float[]{500.0f, 500.0f, 24.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME, new float[]{450.0f, 450.0f, 96.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, new float[]{578.0f, 578.0f, 128.0f});
        sparseArray.put(405, new float[]{550.0f, 550.0f, 48.0f});
        sparseArray.put(418, new float[]{600.0f, 600.0f, 128.0f});
        sparseArray.put(420, new float[]{600.0f, 600.0f, 128.0f});
        sparseArray.put(430, new float[]{500.0f, 650.0f, 192.0f});
        sparseArray.put(505, new float[]{450.0f, 450.0f, 48.0f});
        sparseArray.put(506, new float[]{650.0f, 650.0f, 96.0f});
        sparseArray.put(508, new float[]{850.0f, 850.0f, 96.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, new float[]{600.0f, 600.0f, 128.0f});
        sparseArray.put(512, new float[]{600.0f, 850.0f, 128.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, new float[]{650.0f, 650.0f, 256.0f});
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, new float[]{710.0f, 710.0f, 256.0f});
    }

    private GPUUtils() {
    }

    public final String a() {
        return e().getA();
    }

    public final String b() {
        return e().getVersion();
    }

    public final String c() {
        return e().getVendor();
    }

    public final String d() {
        return e().getH();
    }

    /* compiled from: GPUUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/effectplatform/util/GPUUtils$GPUInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.util.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class c extends Lambda implements Function0<a> {
        public static final c a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return GPUUtils.a.f();
        }
    }

    private final int a(String str, String str2) {
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            return -1;
        }
        if (str != null) {
            String lowerCase = str.toLowerCase();
            kotlin.jvm.internal.l.b(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (kotlin.text.n.b(lowerCase, "mali", false, 2, (Object) null)) {
                return b(str, str2);
            }
            if (str != null) {
                String lowerCase2 = str.toLowerCase();
                kotlin.jvm.internal.l.b(lowerCase2, "(this as java.lang.String).toLowerCase()");
                if (kotlin.text.n.b(lowerCase2, "adreno", false, 2, (Object) null)) {
                    return c(str, str2);
                }
                return -1;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    private final int b(String str, String str2) {
        float[] fArr = b.get(str);
        if (fArr != null) {
            return (int) (kotlin.jvm.internal.l.a((Object) "min", (Object) str2) ? fArr[0] : fArr[1]);
        }
        return MediaPlayer.MEDIA_PLAYER_OPTION_SUB_FIRST_LOAD_TIME;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int c(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.util.GPUUtils.c(java.lang.String, java.lang.String):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GPUUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "s", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.util.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements FilenameFilter {
        public static final b a = new b();

        b() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String s) {
            kotlin.jvm.internal.l.b(file, "file");
            if (!file.isDirectory()) {
                return false;
            }
            kotlin.jvm.internal.l.b(s, "s");
            return kotlin.text.n.c((CharSequence) ZeusTransformUtils.preCheckCast(s, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("kgsl", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null);
        }
    }

    private final int b(String str) {
        Matcher matcher = f1195d.matcher((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        if (matcher.find()) {
            String serial = matcher.group(0);
            kotlin.jvm.internal.l.b(serial, "serial");
            if (((CharSequence) ZeusTransformUtils.preCheckCast(serial, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                return Integer.parseInt(serial);
            }
        }
        return -1;
    }

    public final double a(String renderer) {
        kotlin.jvm.internal.l.d(renderer, "renderer");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(renderer, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            float[] fArr = (float[]) null;
            String lowerCase = renderer.toLowerCase();
            kotlin.jvm.internal.l.b(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (kotlin.text.n.b(lowerCase, "mali", false, 2, (Object) null)) {
                fArr = b.get(renderer);
            } else {
                String lowerCase2 = renderer.toLowerCase();
                kotlin.jvm.internal.l.b(lowerCase2, "(this as java.lang.String).toLowerCase()");
                if (kotlin.text.n.c((CharSequence) ZeusTransformUtils.preCheckCast(lowerCase2, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("adreno", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    fArr = c.get(b(renderer));
                }
            }
            if (fArr != null) {
                return fArr[2];
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a f() {
        List a2;
        a aVar = new a();
        try {
            EGLUtils eGLUtils = new EGLUtils();
            eGLUtils.a(16, 16);
            GL10 f1193g = eGLUtils.getF1193g();
            if (f1193g != null) {
                String glGetString = f1193g.glGetString(7936);
                kotlin.jvm.internal.l.b(glGetString, "it.glGetString(GL10.GL_VENDOR)");
                aVar.c(glGetString);
                String glGetString2 = f1193g.glGetString(7938);
                kotlin.jvm.internal.l.b(glGetString2, "it.glGetString(GL10.GL_VERSION)");
                aVar.b(glGetString2);
                String glGetString3 = f1193g.glGetString(7937);
                kotlin.jvm.internal.l.b(glGetString3, "it.glGetString(GL10.GL_RENDERER)");
                aVar.a(glGetString3);
                String glGetString4 = f1193g.glGetString(7939);
                kotlin.jvm.internal.l.b(glGetString4, "it.glGetString(GL10.GL_EXTENSIONS)");
                aVar.d(glGetString4);
            }
            eGLUtils.b();
            String version = aVar.getVersion();
            if (kotlin.text.n.b(version, "OpenGL ES", false, 2, (Object) null)) {
                if (version == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String substring = version.substring(9);
                kotlin.jvm.internal.l.b(substring, "(this as java.lang.String).substring(startIndex)");
                if (substring == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                version = kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(substring, CharSequence.class, "com.byted.broadcast.lite")).toString();
                List<String> c2 = new Regex(" ").c((CharSequence) ZeusTransformUtils.preCheckCast(version, CharSequence.class, "com.byted.broadcast.lite"), 0);
                if (!c2.isEmpty()) {
                    ListIterator<String> listIterator = c2.listIterator(c2.size());
                    while (listIterator.hasPrevious()) {
                        if (!(((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(listIterator.previous(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite")).length() == 0)) {
                            a2 = kotlin.collections.s.d((Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite"), listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                a2 = kotlin.collections.s.a();
                Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    if (!(strArr.length == 0)) {
                        version = strArr[0];
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            aVar.b(version);
            aVar.a(a(aVar.getA(), "max"));
            aVar.b(a(aVar.getA(), "min"));
            aVar.a(a(aVar.getA()));
        } catch (Throwable th) {
            c.a.e.b.a(c.a.e.b.a, "GPUUtils", "get gpu info error:" + th.getMessage(), (Throwable) null, 4, (Object) null);
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GPUUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e¨\u0006%"}, d2 = {"Lcom/ss/ugc/effectplatform/util/GPUUtils$GPUInfo;", "", "()V", "alusOrThroughput", "", "getAlusOrThroughput", "()D", "setAlusOrThroughput", "(D)V", "glExtension", "", "getGlExtension", "()Ljava/lang/String;", "setGlExtension", "(Ljava/lang/String;)V", "glVer", "", "getGlVer", "()I", "setGlVer", "(I)V", "maxFreq", "getMaxFreq", "setMaxFreq", "minFreq", "getMinFreq", "setMinFreq", "renderer", "getRenderer", "setRenderer", "vendor", "getVendor", "setVendor", "version", "getVersion", "setVersion", "toString", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.util.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {

        /* renamed from: d, reason: collision with root package name and from toString */
        private int maxFreq;

        /* renamed from: e, reason: collision with root package name and from toString */
        private int minFreq;
        private String a = "unknown";

        /* renamed from: b, reason: from toString */
        private String version = "unknown";

        /* renamed from: c, reason: from toString */
        private String vendor = "unknown";

        /* renamed from: f, reason: collision with root package name and from toString */
        private int glVer = -1;

        /* renamed from: g, reason: collision with root package name and from toString */
        private double alusOrThroughput = -1.0d;
        private String h = "unknown";

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "<set-?>");
            this.a = str;
        }

        /* renamed from: b, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final void b(String str) {
            kotlin.jvm.internal.l.d(str, "<set-?>");
            this.version = str;
        }

        /* renamed from: c, reason: from getter */
        public final String getVendor() {
            return this.vendor;
        }

        public final void c(String str) {
            kotlin.jvm.internal.l.d(str, "<set-?>");
            this.vendor = str;
        }

        public final void a(int i) {
            this.maxFreq = i;
        }

        public final void b(int i) {
            this.minFreq = i;
        }

        public final void a(double d2) {
            this.alusOrThroughput = d2;
        }

        /* renamed from: d, reason: from getter */
        public final String getH() {
            return this.h;
        }

        public final void d(String str) {
            kotlin.jvm.internal.l.d(str, "<set-?>");
            this.h = str;
        }

        public String toString() {
            return "GPUInfo{renderer='" + this.a + "', version='" + this.version + "', vendor='" + this.vendor + "', maxFreq=" + this.maxFreq + ", minFreq=" + this.minFreq + ", glVer=" + this.glVer + ", alusOrThroughput=" + this.alusOrThroughput + "}";
        }
    }
}

package android.ss.com.vboost;

import android.content.Context;
import android.util.SparseArray;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;

/* compiled from: CapabilityScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f49a = "b";
    private static volatile long v;

    /* renamed from: b, reason: collision with root package name */
    private static final f f50b = f.LEVEL_9;

    /* renamed from: c, reason: collision with root package name */
    private static final f f51c = f.LEVEL_9;
    private static final f d = f.LEVEL_3;
    private static final f e = f.LEVEL_3;
    private static final f f = f.LEVEL_9;
    private static final f g = f.LEVEL_9;
    private static final f h = f.LEVEL_3;
    private static final f i = f.LEVEL_3;
    private static final f j = f.LEVEL_9;
    private static final f k = f.LEVEL_9;
    private static final f l = f.LEVEL_3;
    private static final f m = f.LEVEL_3;
    private static final f n = f.LEVEL_9;
    private static final f o = f.LEVEL_9;
    private static final f p = f.LEVEL_3;
    private static final f q = f.LEVEL_3;
    private static final f r = f.LEVEL_9;
    private static final f s = f.LEVEL_9;
    private static final f t = f.LEVEL_3;
    private static final f u = f.LEVEL_3;
    private static SparseArray<d> w = new SparseArray<>();

    public static void a(Context context) {
        android.ss.com.vboost.d.f.a().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public static void a(boolean z) {
        android.ss.com.vboost.d.f.a(z);
    }

    public static void a(HashSet<Integer> hashSet) {
        android.ss.com.vboost.d.f.a().a(hashSet);
    }

    public static int a(e eVar, int i2) {
        d dVar = new d(CapabilityType.PRESET_SCENE, eVar);
        dVar.f120c = i2;
        android.ss.com.vboost.d.f.a().a(dVar);
        return 1;
    }
}

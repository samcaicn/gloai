package com.bytedance.android.live.core.setting.v2.cache;

import com.bytedance.android.live.core.setting.v2.cache.ICacheManger;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f3519a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f3520b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f3521c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;

    static {
        int[] iArr = new int[ICacheManger.a.values().length];
        f3519a = iArr;
        iArr[ICacheManger.a.LOCAL_CACHE.ordinal()] = 1;
        iArr[ICacheManger.a.TRANSIENT.ordinal()] = 2;
        iArr[ICacheManger.a.STICKY.ordinal()] = 3;
        iArr[ICacheManger.a.OBJECT.ordinal()] = 4;
        int[] iArr2 = new int[ICacheManger.a.values().length];
        f3520b = iArr2;
        iArr2[ICacheManger.a.LOCAL_CACHE.ordinal()] = 1;
        iArr2[ICacheManger.a.TRANSIENT.ordinal()] = 2;
        iArr2[ICacheManger.a.STICKY.ordinal()] = 3;
        iArr2[ICacheManger.a.OBJECT.ordinal()] = 4;
        int[] iArr3 = new int[ICacheManger.a.values().length];
        f3521c = iArr3;
        iArr3[ICacheManger.a.STICKY.ordinal()] = 1;
        iArr3[ICacheManger.a.TRANSIENT.ordinal()] = 2;
        iArr3[ICacheManger.a.OBJECT.ordinal()] = 3;
        int[] iArr4 = new int[ICacheManger.b.values().length];
        d = iArr4;
        iArr4[ICacheManger.b.MINUS.ordinal()] = 1;
        iArr4[ICacheManger.b.PLUS.ordinal()] = 2;
        int[] iArr5 = new int[ICacheManger.b.values().length];
        e = iArr5;
        iArr5[ICacheManger.b.MINUS.ordinal()] = 1;
        iArr5[ICacheManger.b.PLUS.ordinal()] = 2;
        int[] iArr6 = new int[ICacheManger.b.values().length];
        f = iArr6;
        iArr6[ICacheManger.b.MINUS.ordinal()] = 1;
        iArr6[ICacheManger.b.PLUS.ordinal()] = 2;
    }
}

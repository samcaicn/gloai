package com.ss.ugc.effectplatform.algorithm;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ILibraryLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/ILibraryLoader;", "", "loadLibrary", "", "soName", "", "SoLibraryLoader", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.algorithm.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface ILibraryLoader {
    void a(String str);

    /* compiled from: ILibraryLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/ILibraryLoader$SoLibraryLoader;", "Lcom/ss/ugc/effectplatform/algorithm/ILibraryLoader;", "()V", "loadLibrary", "", "soName", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.algorithm.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a implements ILibraryLoader {
        public static final a a = new a();

        private a() {
        }

        @Override // com.ss.ugc.effectplatform.algorithm.ILibraryLoader
        public void a(String soName) {
            l.d(soName, "soName");
            System.loadLibrary(soName);
        }
    }
}

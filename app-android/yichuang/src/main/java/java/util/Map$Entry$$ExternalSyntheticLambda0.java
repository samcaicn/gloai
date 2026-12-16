package java.util;

import java.io.Serializable;
import java.util.Map;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final /* synthetic */ class Map$Entry$$ExternalSyntheticLambda0 implements Comparator, Serializable {
    public final /* synthetic */ Comparator f$0;

    public /* synthetic */ Map$Entry$$ExternalSyntheticLambda0(Comparator comparator) {
        this.f$0 = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        compare = this.f$0.compare(((Map.Entry) obj).getValue(), ((Map.Entry) obj2).getValue());
        return compare;
    }
}

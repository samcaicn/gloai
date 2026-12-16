package android.ss.com.vboost.c;

import android.ss.com.vboost.CapabilityType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Set;

/* compiled from: BaseCapabilityProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Set<CapabilityType> f88a = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Set<CapabilityType> set) {
        f88a.addAll((Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(CapabilityType capabilityType) {
        return f88a.contains(capabilityType);
    }
}

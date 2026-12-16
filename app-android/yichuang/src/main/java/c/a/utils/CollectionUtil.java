package c.a.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: CollectionUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004J\u0018\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0001J!\u0010\t\u001a\u00020\n\"\u0004\b\u0000\u0010\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u0002H\u000b\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0001J\u001c\u0010\u0010\u001a\u00020\n\"\u0004\b\u0000\u0010\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u0002H\u000b\u0018\u00010\u0004J\u0018\u0010\u0011\u001a\u00020\n2\u0010\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0013¨\u0006\u0014"}, d2 = {"Lbytekn/foundation/utils/CollectionUtil;", "", "()V", "convertListObjToStr", "", "", "list", "convertObjectToList", "obj", "isArrayEmpty", "", "T", "array", "", "([Ljava/lang/Object;)Z", "isCollection", "isListEmpty", "isMapEmpty", "map", "", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.g.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CollectionUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final CollectionUtil f283a = new CollectionUtil();

    private CollectionUtil() {
    }

    public final <T> boolean a(List<? extends T> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return list2 == null || list2.isEmpty();
    }

    public final boolean a(Map<?, ?> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        return map2 == null || map2.isEmpty();
    }
}

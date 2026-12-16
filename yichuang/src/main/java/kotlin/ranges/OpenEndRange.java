package kotlin.ranges;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Range.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\nH\u0016R\u0012\u0010\u0004\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\u000e"}, d2 = {"Lkotlin/ranges/OpenEndRange;", "T", "", "", "endExclusive", "getEndExclusive", "()Ljava/lang/Comparable;", "start", "getStart", "contains", "", "value", "(Ljava/lang/Comparable;)Z", "isEmpty", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface OpenEndRange<T extends Comparable<? super T>> {
    boolean contains(T value);

    T getEndExclusive();

    T getStart();

    boolean isEmpty();

    /* compiled from: Range.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class DefaultImpls {
        public static <T extends Comparable<? super T>> boolean contains(OpenEndRange<T> openEndRange, T t) {
            OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
            Comparable value = (Comparable) ZeusTransformUtils.wrapperContextForParams(t, Comparable.class, "com.byted.broadcast.lite");
            l.e(value, "value");
            return value.compareTo(openEndRange2.getStart()) >= 0 && value.compareTo(openEndRange2.getEndExclusive()) < 0;
        }

        public static <T extends Comparable<? super T>> boolean isEmpty(OpenEndRange<T> openEndRange) {
            OpenEndRange openEndRange2 = (OpenEndRange) ZeusTransformUtils.wrapperContextForParams(openEndRange, OpenEndRange.class, "com.byted.broadcast.lite");
            return openEndRange2.getStart().compareTo(openEndRange2.getEndExclusive()) >= 0;
        }
    }
}

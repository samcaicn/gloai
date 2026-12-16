package androidx.paging;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class PageResult<T> {
    static final int APPEND = 1;
    static final int INIT = 0;
    static final int PREPEND = 2;
    static final int TILE = 3;
    public final int leadingNulls;
    public final List<T> page;
    public final int positionOffset;
    public final int trailingNulls;
    private static final PageResult EMPTY_RESULT = new PageResult(Collections.emptyList(), 0);
    private static final PageResult INVALID_RESULT = new PageResult(Collections.emptyList(), 0);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class Receiver<T> {
        public abstract void onPageResult(int i, PageResult<T> pageResult);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    @interface ResultType {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> PageResult<T> getEmptyResult() {
        return EMPTY_RESULT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> PageResult<T> getInvalidResult() {
        return INVALID_RESULT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PageResult(List<T> list, int i, int i2, int i3) {
        this.page = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.leadingNulls = i;
        this.trailingNulls = i2;
        this.positionOffset = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PageResult(List<T> list, int i) {
        this.page = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.leadingNulls = 0;
        this.trailingNulls = 0;
        this.positionOffset = i;
    }

    public String toString() {
        return "Result " + this.leadingNulls + ", " + this.page + ", " + this.trailingNulls + ", offset " + this.positionOffset;
    }

    public boolean isInvalid() {
        return this == INVALID_RESULT;
    }
}

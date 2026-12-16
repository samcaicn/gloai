package android.net.connectivity.org.chromium.base.task;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public @interface TaskRunnerType {
    public static final int BASE = 0;
    public static final int SEQUENCED = 1;
    public static final int SINGLE_THREAD = 2;
}

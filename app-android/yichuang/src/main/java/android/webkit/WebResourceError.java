package android.webkit;

import android.annotation.SystemApi;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class WebResourceError {
    public abstract CharSequence getDescription();

    public abstract int getErrorCode();

    @SystemApi
    public WebResourceError() {
    }
}

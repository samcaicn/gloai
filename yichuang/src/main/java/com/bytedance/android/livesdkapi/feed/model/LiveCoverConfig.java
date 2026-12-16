package com.bytedance.android.livesdkapi.feed.model;

import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: OpenFeedParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/model/LiveCoverConfig;", "", "enableOperationLabel", "", "enableContentLabel", "enableCategoryLabel", "(ZZZ)V", "getEnableCategoryLabel", "()Z", "getEnableContentLabel", "getEnableOperationLabel", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveCoverConfig {
    private final boolean enableCategoryLabel;
    private final boolean enableContentLabel;
    private final boolean enableOperationLabel;

    public LiveCoverConfig() {
        this(false, false, false, 7, null);
    }

    public LiveCoverConfig(boolean z, boolean z2, boolean z3) {
        this.enableOperationLabel = z;
        this.enableContentLabel = z2;
        this.enableCategoryLabel = z3;
    }

    public /* synthetic */ LiveCoverConfig(boolean z, boolean z2, boolean z3, int i, g gVar) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3);
    }

    public boolean getEnableCategoryLabel() {
        return this.enableCategoryLabel;
    }

    public boolean getEnableContentLabel() {
        return this.enableContentLabel;
    }

    public boolean getEnableOperationLabel() {
        return this.enableOperationLabel;
    }
}

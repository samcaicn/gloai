package com.oplus.wrapper.app;

import android.app.StatsManager;
import android.content.Context;
import com.oplus.wrapper.util.StatsEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StatsManager {
    public static final int PULL_SUCCESS = getPullSuccess();
    private final android.app.StatsManager mStatsManager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface StatsPullAtomCallback {
        int onPullAtom(int i, List<StatsEvent> list);
    }

    public StatsManager(Context context) {
        this.mStatsManager = (android.app.StatsManager) context.getSystemService(android.app.StatsManager.class);
    }

    private static int getPullSuccess() {
        return 0;
    }

    public void setPullAtomCallback(int atomTag, PullAtomMetadata metadata, Executor executor, StatsPullAtomCallback callback) {
        this.mStatsManager.setPullAtomCallback(atomTag, metadata.getPullAtomMetadata(), executor, new StatsPullAtomCallbackImpl(callback));
    }

    public void clearPullAtomCallback(int atomTag) {
        this.mStatsManager.clearPullAtomCallback(atomTag);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class PullAtomMetadata {
        private final StatsManager.PullAtomMetadata mPullAtomMetadata;

        private PullAtomMetadata(StatsManager.PullAtomMetadata pullAtomMetadata) {
            this.mPullAtomMetadata = pullAtomMetadata;
        }

        public StatsManager.PullAtomMetadata getPullAtomMetadata() {
            return this.mPullAtomMetadata;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Builder {
            private final StatsManager.PullAtomMetadata.Builder mBuilder = new StatsManager.PullAtomMetadata.Builder();

            public Builder setCoolDownMillis(long coolDownMillis) {
                this.mBuilder.setCoolDownMillis(coolDownMillis);
                return this;
            }

            public Builder setTimeoutMillis(long timeoutMillis) {
                this.mBuilder.setTimeoutMillis(timeoutMillis);
                return this;
            }

            public Builder setAdditiveFields(int[] additiveFields) {
                this.mBuilder.setAdditiveFields(additiveFields);
                return this;
            }

            public PullAtomMetadata build() {
                return new PullAtomMetadata(this.mBuilder.build());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class StatsPullAtomCallbackImpl implements StatsManager.StatsPullAtomCallback {
        private final StatsPullAtomCallback mStatsPullAtomCallback;

        StatsPullAtomCallbackImpl(StatsPullAtomCallback callback) {
            this.mStatsPullAtomCallback = callback;
        }

        public int onPullAtom(int atomTag, List<android.util.StatsEvent> data) {
            List<StatsEvent> oplusData = new ArrayList<>(data.size());
            for (int i = 0; i < data.size(); i++) {
                oplusData.add(new StatsEvent(data.get(i)));
            }
            return this.mStatsPullAtomCallback.onPullAtom(atomTag, oplusData);
        }
    }
}

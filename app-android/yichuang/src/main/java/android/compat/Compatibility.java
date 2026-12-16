package android.compat;

import android.annotation.SystemApi;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class Compatibility {
    private static final BehaviorChangeDelegate DEFAULT_CALLBACKS = new BehaviorChangeDelegate() { // from class: android.compat.Compatibility.1
    };
    private static volatile BehaviorChangeDelegate sCallbacks = DEFAULT_CALLBACKS;

    private Compatibility() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void reportUnconditionalChange(long changeId) {
        sCallbacks.onChangeReported(changeId);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static boolean isChangeEnabled(long changeId) {
        return sCallbacks.isChangeEnabled(changeId);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setBehaviorChangeDelegate(BehaviorChangeDelegate callbacks) {
        sCallbacks = (BehaviorChangeDelegate) Objects.requireNonNull(callbacks);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void clearBehaviorChangeDelegate() {
        sCallbacks = DEFAULT_CALLBACKS;
    }

    public static BehaviorChangeDelegate getBehaviorChangeDelegate() {
        return sCallbacks;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void setOverrides(ChangeConfig overrides) {
        if (sCallbacks instanceof OverrideCallbacks) {
            throw new IllegalStateException("setOverrides has already been called!");
        }
        sCallbacks = new OverrideCallbacks(sCallbacks, overrides);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static void clearOverrides() {
        if (!(sCallbacks instanceof OverrideCallbacks)) {
            throw new IllegalStateException("No overrides set");
        }
        sCallbacks = ((OverrideCallbacks) sCallbacks).delegate;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface BehaviorChangeDelegate {
        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        default void onChangeReported(long changeId) {
            System.logW("No Compatibility callbacks set! Reporting change " + changeId);
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        default boolean isChangeEnabled(long changeId) {
            return true;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static final class ChangeConfig {
        private final Set<Long> disabled;
        private final Set<Long> enabled;

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public ChangeConfig(Set<Long> enabled, Set<Long> disabled) {
            this.enabled = (Set) Objects.requireNonNull(enabled);
            this.disabled = (Set) Objects.requireNonNull(disabled);
            if (enabled.contains(null)) {
                throw new NullPointerException();
            }
            if (disabled.contains(null)) {
                throw new NullPointerException();
            }
            Set<Long> intersection = new HashSet<>(enabled);
            intersection.retainAll(disabled);
            if (!intersection.isEmpty()) {
                throw new IllegalArgumentException("Cannot have changes " + intersection + " enabled and disabled!");
            }
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public boolean isEmpty() {
            return this.enabled.isEmpty() && this.disabled.isEmpty();
        }

        private static long[] toLongArray(Set<Long> values) {
            long[] result = new long[values.size()];
            int idx = 0;
            for (Long value : values) {
                result[idx] = value.longValue();
                idx++;
            }
            return result;
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public long[] getEnabledChangesArray() {
            return toLongArray(this.enabled);
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public long[] getDisabledChangesArray() {
            return toLongArray(this.disabled);
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Set<Long> getEnabledSet() {
            return Collections.unmodifiableSet(this.enabled);
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public Set<Long> getDisabledSet() {
            return Collections.unmodifiableSet(this.disabled);
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public boolean isForceEnabled(long changeId) {
            return this.enabled.contains(Long.valueOf(changeId));
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public boolean isForceDisabled(long changeId) {
            return this.disabled.contains(Long.valueOf(changeId));
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ChangeConfig)) {
                return false;
            }
            ChangeConfig that = (ChangeConfig) o;
            return this.enabled.equals(that.enabled) && this.disabled.equals(that.disabled);
        }

        public int hashCode() {
            return Objects.hash(this.enabled, this.disabled);
        }

        public String toString() {
            return "ChangeConfig{enabled=" + this.enabled + ", disabled=" + this.disabled + '}';
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static class OverrideCallbacks implements BehaviorChangeDelegate {
        private final ChangeConfig changeConfig;
        private final BehaviorChangeDelegate delegate;

        private OverrideCallbacks(BehaviorChangeDelegate delegate, ChangeConfig changeConfig) {
            this.delegate = (BehaviorChangeDelegate) Objects.requireNonNull(delegate);
            this.changeConfig = (ChangeConfig) Objects.requireNonNull(changeConfig);
        }

        @Override // android.compat.Compatibility.BehaviorChangeDelegate
        public boolean isChangeEnabled(long changeId) {
            if (this.changeConfig.isForceEnabled(changeId)) {
                return true;
            }
            if (this.changeConfig.isForceDisabled(changeId)) {
                return false;
            }
            return this.delegate.isChangeEnabled(changeId);
        }
    }
}

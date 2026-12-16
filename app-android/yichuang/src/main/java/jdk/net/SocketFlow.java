package jdk.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SocketFlow {
    private static final int ALREADY_CREATED_VALUE = 5;
    public static final int HIGH_PRIORITY = 2;
    private static final int IN_PROGRESS_VALUE = 6;
    public static final int NORMAL_PRIORITY = 1;
    private static final int NOT_CONNECTED_VALUE = 3;
    private static final int NOT_SUPPORTED_VALUE = 4;
    private static final int NO_PERMISSION_VALUE = 2;
    private static final int NO_STATUS_VALUE = 0;
    private static final int OK_VALUE = 1;
    private static final int OTHER_VALUE = 7;
    public static final int UNSET = -1;
    private int priority = 1;
    private long bandwidth = -1;
    private Status status = Status.NO_STATUS;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public enum Status {
        NO_STATUS(0),
        OK(1),
        NO_PERMISSION(2),
        NOT_CONNECTED(3),
        NOT_SUPPORTED(4),
        ALREADY_CREATED(5),
        IN_PROGRESS(6),
        OTHER(7);

        private final int value;

        Status(int value) {
            this.value = value;
        }

        static Status from(int value) {
            if (value == NO_STATUS.value) {
                return NO_STATUS;
            }
            if (value == OK.value) {
                return OK;
            }
            if (value == NO_PERMISSION.value) {
                return NO_PERMISSION;
            }
            if (value == NOT_CONNECTED.value) {
                return NOT_CONNECTED;
            }
            if (value == NOT_SUPPORTED.value) {
                return NOT_SUPPORTED;
            }
            if (value == ALREADY_CREATED.value) {
                return ALREADY_CREATED;
            }
            if (value == IN_PROGRESS.value) {
                return IN_PROGRESS;
            }
            if (value == OTHER.value) {
                return OTHER;
            }
            throw new InternalError("Unknown value: " + value);
        }
    }

    public static SocketFlow create() {
        return new SocketFlow();
    }

    private SocketFlow() {
    }

    public SocketFlow priority(int priority) {
        if (priority != 1 && priority != 2) {
            throw new IllegalArgumentException("invalid priority :" + priority);
        }
        this.priority = priority;
        return this;
    }

    public SocketFlow bandwidth(long bandwidth) {
        if (bandwidth < 0) {
            throw new IllegalArgumentException("invalid bandwidth: " + bandwidth);
        }
        this.bandwidth = bandwidth;
        return this;
    }

    public int priority() {
        return this.priority;
    }

    public long bandwidth() {
        return this.bandwidth;
    }

    public Status status() {
        return this.status;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void status(int status) {
        this.status = Status.from(status);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append(" [ priority=").append(priority()).append(", bandwidth=").append(bandwidth()).append(", status=").append((Object) status()).append(" ]");
        return sb.toString();
    }
}

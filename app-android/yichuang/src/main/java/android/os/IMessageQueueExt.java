package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IMessageQueueExt {
    default void queueIdleBegin() {
    }

    default void queueIdleEnd() {
    }

    default void checkBarrierPostThread(Message barrier, int token) {
    }

    default void briefDumpForBarrier(Message headMsg) {
    }

    default void checkBlockedBarrier(Message headMsg, int msgCount) {
    }

    default void checkMessageQueueQuitThread() {
    }
}

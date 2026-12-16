package sun.nio.ch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class AbstractPollArrayWrapper {
    static final short EVENT_OFFSET = 4;
    static final short FD_OFFSET = 0;
    static final short REVENT_OFFSET = 6;
    static final short SIZE_POLLFD = 8;
    protected AllocatedNativeObject pollArray;
    protected long pollArrayAddress;
    protected int totalChannels = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getEventOps(int i) {
        int offset = (i * 8) + 4;
        return this.pollArray.getShort(offset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getReventOps(int i) {
        int offset = (i * 8) + 6;
        return this.pollArray.getShort(offset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDescriptor(int i) {
        int offset = (i * 8) + 0;
        return this.pollArray.getInt(offset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putEventOps(int i, int event) {
        int offset = (i * 8) + 4;
        this.pollArray.putShort(offset, (short) event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putReventOps(int i, int revent) {
        int offset = (i * 8) + 6;
        this.pollArray.putShort(offset, (short) revent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putDescriptor(int i, int fd) {
        int offset = (i * 8) + 0;
        this.pollArray.putInt(offset, fd);
    }
}

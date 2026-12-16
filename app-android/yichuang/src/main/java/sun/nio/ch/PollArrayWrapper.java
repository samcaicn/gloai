package sun.nio.ch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class PollArrayWrapper extends AbstractPollArrayWrapper {
    int interruptFD;

    private static native void interrupt(int i);

    private native int poll0(long j, int i, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public PollArrayWrapper(int newSize) {
        this.pollArray = new AllocatedNativeObject((newSize + 1) * 8, false);
        this.pollArrayAddress = this.pollArray.address();
        this.totalChannels = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initInterrupt(int fd0, int fd1) {
        this.interruptFD = fd1;
        putDescriptor(0, fd0);
        putEventOps(0, Net.POLLIN);
        putReventOps(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void release(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void free() {
        this.pollArray.free();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addEntry(SelChImpl sc) {
        putDescriptor(this.totalChannels, IOUtil.fdVal(sc.getFD()));
        putEventOps(this.totalChannels, 0);
        putReventOps(this.totalChannels, 0);
        this.totalChannels++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void replaceEntry(PollArrayWrapper source, int sindex, PollArrayWrapper target, int tindex) {
        target.putDescriptor(tindex, source.getDescriptor(sindex));
        target.putEventOps(tindex, source.getEventOps(sindex));
        target.putReventOps(tindex, source.getReventOps(sindex));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void grow(int newSize) {
        PollArrayWrapper temp = new PollArrayWrapper(newSize);
        for (int i = 0; i < this.totalChannels; i++) {
            replaceEntry(this, i, temp, i);
        }
        this.pollArray.free();
        this.pollArray = temp.pollArray;
        this.pollArrayAddress = this.pollArray.address();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int poll(int numfds, int offset, long timeout) {
        return poll0(this.pollArrayAddress + (offset * 8), numfds, timeout);
    }

    public void interrupt() {
        interrupt(this.interruptFD);
    }
}

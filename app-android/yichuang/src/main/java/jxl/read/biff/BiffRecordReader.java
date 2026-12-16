package jxl.read.biff;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BiffRecordReader {
    private File file;
    private Record record;

    public BiffRecordReader(File file) {
        this.file = file;
    }

    public int getPos() {
        return (this.file.getPos() - this.record.getLength()) - 4;
    }

    public boolean hasNext() {
        return this.file.hasNext();
    }

    public Record next() {
        Record next = this.file.next();
        this.record = next;
        return next;
    }
}

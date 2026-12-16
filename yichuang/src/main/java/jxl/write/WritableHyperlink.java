package jxl.write;

import java.io.File;
import java.net.URL;
import jxl.Hyperlink;
import jxl.write.biff.HyperlinkRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class WritableHyperlink extends HyperlinkRecord implements Hyperlink {
    public WritableHyperlink(Hyperlink hyperlink, WritableSheet writableSheet) {
        super(hyperlink, writableSheet);
    }

    public void setDescription(String str) {
        super.setContents(str);
    }

    @Override // jxl.write.biff.HyperlinkRecord
    public void setFile(File file) {
        super.setFile(file);
    }

    @Override // jxl.write.biff.HyperlinkRecord
    public void setLocation(String str, WritableSheet writableSheet, int i2, int i3, int i4, int i5) {
        super.setLocation(str, writableSheet, i2, i3, i4, i5);
    }

    @Override // jxl.write.biff.HyperlinkRecord
    public void setURL(URL url) {
        super.setURL(url);
    }

    public WritableHyperlink(int i2, int i3, URL url) {
        this(i2, i3, i2, i3, url);
    }

    public WritableHyperlink(int i2, int i3, int i4, int i5, URL url) {
        this(i2, i3, i4, i5, url, (String) null);
    }

    public WritableHyperlink(int i2, int i3, int i4, int i5, URL url, String str) {
        super(i2, i3, i4, i5, url, str);
    }

    public WritableHyperlink(int i2, int i3, File file) {
        this(i2, i3, i2, i3, file, (String) null);
    }

    public WritableHyperlink(int i2, int i3, File file, String str) {
        this(i2, i3, i2, i3, file, str);
    }

    public WritableHyperlink(int i2, int i3, int i4, int i5, File file) {
        super(i2, i3, i4, i5, file, (String) null);
    }

    public WritableHyperlink(int i2, int i3, int i4, int i5, File file, String str) {
        super(i2, i3, i4, i5, file, str);
    }

    public WritableHyperlink(int i2, int i3, String str, WritableSheet writableSheet, int i4, int i5) {
        this(i2, i3, i2, i3, str, writableSheet, i4, i5, i4, i5);
    }

    public WritableHyperlink(int i2, int i3, int i4, int i5, String str, WritableSheet writableSheet, int i6, int i7, int i8, int i9) {
        super(i2, i3, i4, i5, str, writableSheet, i6, i7, i8, i9);
    }
}

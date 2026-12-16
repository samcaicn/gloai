package android.content.pm.parsing.component;

import android.os.Parcel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ParsedMainComponentExtImpl implements IParsedMainComponentExt {
    private int mOplusFlags;

    public ParsedMainComponentExtImpl(Object base) {
    }

    public void init(IParsedMainComponentExt otherExt) {
        this.mOplusFlags = otherExt.getFlags();
    }

    public void init(Parcel in) {
        this.mOplusFlags = in.readInt();
    }

    public void setFlags(int flags) {
        this.mOplusFlags = flags;
    }

    public int getFlags() {
        return this.mOplusFlags;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mOplusFlags);
    }
}

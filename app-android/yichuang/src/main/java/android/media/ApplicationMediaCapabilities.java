package android.media;

import android.annotation.NonNull;
import android.media.MediaFeature;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class ApplicationMediaCapabilities implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ApplicationMediaCapabilities> CREATOR = new Parcelable.Creator<ApplicationMediaCapabilities>() { // from class: android.media.ApplicationMediaCapabilities.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApplicationMediaCapabilities createFromParcel(Parcel parcel) {
            Builder builder = new Builder();
            int readInt = parcel.readInt();
            for (int i = 0; i < readInt; i++) {
                builder.addSupportedVideoMimeType(parcel.readString());
            }
            int readInt2 = parcel.readInt();
            for (int i2 = 0; i2 < readInt2; i2++) {
                builder.addUnsupportedVideoMimeType(parcel.readString());
            }
            int readInt3 = parcel.readInt();
            for (int i3 = 0; i3 < readInt3; i3++) {
                builder.addSupportedHdrType(parcel.readString());
            }
            int readInt4 = parcel.readInt();
            for (int i4 = 0; i4 < readInt4; i4++) {
                builder.addUnsupportedHdrType(parcel.readString());
            }
            builder.setSlowMotionSupported(parcel.readBoolean());
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApplicationMediaCapabilities[] newArray(int i) {
            return new ApplicationMediaCapabilities[i];
        }
    };
    private static final String TAG = "ApplicationMediaCapabilities";
    private boolean mIsSlowMotionSupported;
    private Set<String> mSupportedHdrTypes;
    private Set<String> mSupportedVideoMimeTypes;
    private Set<String> mUnsupportedHdrTypes;
    private Set<String> mUnsupportedVideoMimeTypes;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private ApplicationMediaCapabilities(Builder builder) {
        this.mSupportedVideoMimeTypes = new HashSet();
        this.mUnsupportedVideoMimeTypes = new HashSet();
        this.mSupportedHdrTypes = new HashSet();
        this.mUnsupportedHdrTypes = new HashSet();
        this.mIsSlowMotionSupported = false;
        this.mSupportedVideoMimeTypes.addAll(builder.getSupportedVideoMimeTypes());
        this.mUnsupportedVideoMimeTypes.addAll(builder.getUnsupportedVideoMimeTypes());
        this.mSupportedHdrTypes.addAll(builder.getSupportedHdrTypes());
        this.mUnsupportedHdrTypes.addAll(builder.getUnsupportedHdrTypes());
        this.mIsSlowMotionSupported = builder.mIsSlowMotionSupported;
    }

    public boolean isVideoMimeTypeSupported(@NonNull String str) {
        return this.mSupportedVideoMimeTypes.contains(str.toLowerCase());
    }

    public boolean isHdrTypeSupported(@NonNull String str) {
        return this.mSupportedHdrTypes.contains(str);
    }

    public boolean isFormatSpecified(@NonNull String str) {
        return this.mSupportedVideoMimeTypes.contains(str) || this.mUnsupportedVideoMimeTypes.contains(str) || this.mSupportedHdrTypes.contains(str) || this.mUnsupportedHdrTypes.contains(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeInt(this.mSupportedVideoMimeTypes.size());
        Iterator<String> it = this.mSupportedVideoMimeTypes.iterator();
        while (it.hasNext()) {
            parcel.writeString(it.next());
        }
        parcel.writeInt(this.mUnsupportedVideoMimeTypes.size());
        Iterator<String> it2 = this.mUnsupportedVideoMimeTypes.iterator();
        while (it2.hasNext()) {
            parcel.writeString(it2.next());
        }
        parcel.writeInt(this.mSupportedHdrTypes.size());
        Iterator<String> it3 = this.mSupportedHdrTypes.iterator();
        while (it3.hasNext()) {
            parcel.writeString(it3.next());
        }
        parcel.writeInt(this.mUnsupportedHdrTypes.size());
        Iterator<String> it4 = this.mUnsupportedHdrTypes.iterator();
        while (it4.hasNext()) {
            parcel.writeString(it4.next());
        }
        parcel.writeBoolean(this.mIsSlowMotionSupported);
    }

    public String toString() {
        return (((new String("Supported Video MimeTypes: " + this.mSupportedVideoMimeTypes.toString()) + "Unsupported Video MimeTypes: " + this.mUnsupportedVideoMimeTypes.toString()) + "Supported HDR types: " + this.mSupportedHdrTypes.toString()) + "Unsupported HDR types: " + this.mUnsupportedHdrTypes.toString()) + "Supported slow motion: " + this.mIsSlowMotionSupported;
    }

    @NonNull
    public List<String> getSupportedVideoMimeTypes() {
        return new ArrayList(this.mSupportedVideoMimeTypes);
    }

    @NonNull
    public List<String> getUnsupportedVideoMimeTypes() {
        return new ArrayList(this.mUnsupportedVideoMimeTypes);
    }

    @NonNull
    public List<String> getSupportedHdrTypes() {
        return new ArrayList(this.mSupportedHdrTypes);
    }

    @NonNull
    public List<String> getUnsupportedHdrTypes() {
        return new ArrayList(this.mUnsupportedHdrTypes);
    }

    public boolean isSlowMotionSupported() {
        return this.mIsSlowMotionSupported;
    }

    @NonNull
    public static ApplicationMediaCapabilities createFromXml(@NonNull XmlPullParser xmlPullParser) {
        Builder builder = new Builder();
        builder.parseXml(xmlPullParser);
        return builder.build();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class Builder {
        private Set<String> mSupportedVideoMimeTypes = new HashSet();
        private Set<String> mSupportedHdrTypes = new HashSet();
        private Set<String> mUnsupportedVideoMimeTypes = new HashSet();
        private Set<String> mUnsupportedHdrTypes = new HashSet();
        private boolean mIsSlowMotionSupported = false;
        private Map<String, Boolean> mFormatSupportedMap = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        public void parseXml(@NonNull XmlPullParser xmlPullParser) throws UnsupportedOperationException {
            if (xmlPullParser == null) {
                throw new IllegalArgumentException("XmlParser must not be null");
            }
            do {
                try {
                } catch (IOException unused) {
                    throw new UnsupportedOperationException("Unable to read xml file");
                } catch (XmlPullParserException unused2) {
                    throw new UnsupportedOperationException("Ill-formatted xml file");
                }
            } while (xmlPullParser.next() != 2);
            if (!xmlPullParser.getName().equals("media-capabilities")) {
                throw new UnsupportedOperationException("Invalid tag");
            }
            xmlPullParser.next();
            while (xmlPullParser.getEventType() != 3) {
                while (xmlPullParser.getEventType() != 2) {
                    if (xmlPullParser.getEventType() == 1) {
                        return;
                    } else {
                        xmlPullParser.next();
                    }
                }
                if (xmlPullParser.getName().equals("format")) {
                    parseFormatTag(xmlPullParser);
                    while (xmlPullParser.getEventType() != 3) {
                        xmlPullParser.next();
                    }
                    xmlPullParser.next();
                } else {
                    throw new UnsupportedOperationException("Invalid tag");
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00b7, code lost:
        
            if (r0.equals("HEVC") != false) goto L58;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void parseFormatTag(org.xmlpull.v1.XmlPullParser r7) {
            /*
                Method dump skipped, instructions count: 452
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: android.media.ApplicationMediaCapabilities.Builder.parseFormatTag(org.xmlpull.v1.XmlPullParser):void");
        }

        @NonNull
        public ApplicationMediaCapabilities build() {
            Log.d(ApplicationMediaCapabilities.TAG, "Building ApplicationMediaCapabilities with: (Supported HDR: " + this.mSupportedHdrTypes.toString() + " Unsupported HDR: " + this.mUnsupportedHdrTypes.toString() + ") (Supported Codec:  " + this.mSupportedVideoMimeTypes.toString() + " Unsupported Codec:" + this.mUnsupportedVideoMimeTypes.toString() + ") " + this.mIsSlowMotionSupported);
            if (!this.mSupportedHdrTypes.isEmpty() && !this.mSupportedVideoMimeTypes.contains("video/hevc")) {
                throw new UnsupportedOperationException("Only support HEVC mime type");
            }
            return new ApplicationMediaCapabilities(this);
        }

        @NonNull
        public Builder addSupportedVideoMimeType(@NonNull String str) {
            this.mSupportedVideoMimeTypes.add(str);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<String> getSupportedVideoMimeTypes() {
            return new ArrayList(this.mSupportedVideoMimeTypes);
        }

        private boolean isValidVideoCodecMimeType(@NonNull String str) {
            return str.equalsIgnoreCase("video/hevc") || str.equalsIgnoreCase("video/x-vnd.on2.vp9") || str.equalsIgnoreCase("video/av01");
        }

        @NonNull
        public Builder addUnsupportedVideoMimeType(@NonNull String str) {
            if (!isValidVideoCodecMimeType(str)) {
                throw new IllegalArgumentException("Invalid codec mime type: " + str);
            }
            this.mUnsupportedVideoMimeTypes.add(str);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<String> getUnsupportedVideoMimeTypes() {
            return new ArrayList(this.mUnsupportedVideoMimeTypes);
        }

        @NonNull
        public Builder addSupportedHdrType(@NonNull String str) {
            if (!isValidVideoCodecHdrType(str)) {
                throw new IllegalArgumentException("Invalid hdr type: " + str);
            }
            this.mSupportedHdrTypes.add(str);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<String> getSupportedHdrTypes() {
            return new ArrayList(this.mSupportedHdrTypes);
        }

        private boolean isValidVideoCodecHdrType(@NonNull String str) {
            return str.equals(MediaFeature.HdrType.DOLBY_VISION) || str.equals(MediaFeature.HdrType.HDR10) || str.equals(MediaFeature.HdrType.HDR10_PLUS) || str.equals(MediaFeature.HdrType.HLG);
        }

        @NonNull
        public Builder addUnsupportedHdrType(@NonNull String str) {
            if (!isValidVideoCodecHdrType(str)) {
                throw new IllegalArgumentException("Invalid hdr type: " + str);
            }
            this.mUnsupportedHdrTypes.add(str);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<String> getUnsupportedHdrTypes() {
            return new ArrayList(this.mUnsupportedHdrTypes);
        }

        @NonNull
        public Builder setSlowMotionSupported(boolean z) {
            this.mIsSlowMotionSupported = z;
            return this;
        }
    }
}

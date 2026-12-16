package android.util;

import java.io.BufferedReader;
import java.io.IOException;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class EventLogTags {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static class Description {
        public final String mName;
        public final int mTag;

        Description(int tag, String name) {
            this.mTag = tag;
            this.mName = name;
        }
    }

    public EventLogTags() throws IOException {
    }

    public EventLogTags(BufferedReader input) throws IOException {
    }

    public Description get(String name) {
        return null;
    }

    public Description get(int tag) {
        return null;
    }
}

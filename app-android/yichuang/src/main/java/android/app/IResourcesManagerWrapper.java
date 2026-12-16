package android.app;

import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.content.res.ResourcesKey;
import android.util.ArrayMap;
import android.util.IndentingPrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IResourcesManagerWrapper {
    default ArrayMap<ResourcesKey, WeakReference<ResourcesImpl>> getResourcesImplMap() {
        return null;
    }

    default ArrayList<WeakReference<Resources>> getResourceReferences() {
        return null;
    }

    default void dumpActivityResources(IndentingPrintWriter pw) {
    }
}

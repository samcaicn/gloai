package com.google.android.material.a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MotionSpec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    private final SimpleArrayMap<String, i> a = new SimpleArrayMap<>();

    public boolean a(String str) {
        return this.a.get(str) != null;
    }

    public i b(String str) {
        if (!a(str)) {
            throw new IllegalArgumentException();
        }
        return (i) ZeusTransformUtils.preCheckCast(this.a.get(str), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(String str, i iVar) {
        this.a.put(str, iVar);
    }

    public long a() {
        int size = this.a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.valueAt(i), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            j = Math.max(j, iVar.a() + iVar.b());
        }
        return j;
    }

    public static h a(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
            if (ZeusTransformUtils.instanceOf(loadAnimator, AnimatorSet.class)) {
                return a(((AnimatorSet) ZeusTransformUtils.preCheckCast(loadAnimator, AnimatorSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return a(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    private static h a(List<Animator> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        h hVar = new h();
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            a(hVar, (Animator) ZeusTransformUtils.preCheckCast(list2.get(i), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return hVar;
    }

    private static void a(h hVar, Animator animator) {
        if (ZeusTransformUtils.instanceOf(animator, ObjectAnimator.class)) {
            ObjectAnimator objectAnimator = (ObjectAnimator) ZeusTransformUtils.preCheckCast(animator, ObjectAnimator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hVar.a(objectAnimator.getPropertyName(), i.a((ValueAnimator) objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((h) ZeusTransformUtils.preCheckCast(obj, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.a + "}\n";
    }
}
